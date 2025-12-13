package thesis.memoryleak;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class LeakDemo {
    public static void main(String[] args) {
        String companyName = "CompanyA";
        LeakTask task = new LeakTask(companyName);
        Thread leakyThread = new Thread(task, String.format("LeakyThread-%s", companyName));
        leakyThread.start();
    }

    private static record Company(String name) {
    }

    private static class ScriptRunner {
        private final int scriptId;

        public ScriptRunner(int scriptId) {
            this.scriptId = scriptId;
        }
    }

    private static class LeakTask implements Runnable {
        private static final int ONE_MB = 1024 * 1024;
        private final Company company;

        LeakTask(String companyName) {
            this.company = new Company(companyName);
        }

        @Override
        public void run() {
            frame1();
        }

        private void frame1() {
            ScriptRunner frame1Runner = new ScriptRunner(1);
            frame2();
        }

        private void frame2() {
            ScriptRunner frame2Runner = new ScriptRunner(2);
            List<byte[]> leak = new ArrayList<>();
            while (true) {
                byte[] batch = new byte[ONE_MB];
                leak.add(batch);
                System.out.printf(
                        "%s (company=%s) leak size: %d MB%n",
                        Thread.currentThread().getName(),
                        this.company.name(),
                        leak.size()
                );
                try {
                    Thread.sleep(Duration.ofSeconds(1));
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        }
    }
}
