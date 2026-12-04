final class bv
implements Runnable {
    private final /* synthetic */ u a;

    bv(u u2) {
        this.a = u2;
    }

    public final void run() {
        this.a.a.setEnabled(this.a.a.getText().length() > 0);
        this.a.b.setEnabled(this.a.a.getText().length() > 0);
        this.a.a.a.a.a.setEnabled(a.a());
    }
}
