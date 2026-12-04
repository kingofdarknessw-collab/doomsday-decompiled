/*
 * Duplicate member names detected
 */
final class fl {
    final long a;
    final int a;

    public fl(long l, int n) {
        this.a = l;
        this.a = n;
    }
}
