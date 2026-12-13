package iscot.server;

public class ModifiedCountdownLatch {
    private int count;

    public ModifiedCountdownLatch(int count) {
        this.count = count;
    }

    public synchronized void countdown() {
        count--;
        if(count == 0) {
            notifyAll();
        }
    }

    public synchronized void await(int waitPeriod) throws InterruptedException {
        long deadline = System.currentTimeMillis() + waitPeriod;

        while(count > 0) {
            long remaining = deadline - System.currentTimeMillis();
            if(remaining <= 0) {
                return;
            }
            wait(remaining);
        }
    }

}
