import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Iterator;

/*
 * Duplicate member names detected
 */
public final class bp
implements ActionListener {
    protected cr a;
    protected volatile cu a;
    protected volatile ir a;
    protected volatile bb a;

    public bp(cr cr2) {
        this.a = cr2;
    }

    public final void actionPerformed(ActionEvent serializable) {
        serializable = this.a.a.a.a;
        ((u)serializable).a.setEnabled(false);
        ((u)serializable).b.setEnabled(false);
        this.a.a.setEnabled(false);
        try {
            Object object = new ArrayList<fb>(3);
            for (fb fb2 : a.a.a.a) {
                Object object2 = (cc)this.a.a.a.a.a.a.a.get(fb2.a);
                if (object2 != null && ((cc)object2).a > 0) {
                    if (((cc)object2).a == 1) {
                        object2 = "You have already injected " + fb2 + " once. Do you want to inject again?";
                    } else if (((cc)object2).a == 2) {
                        object2 = "You have already injected " + fb2 + " twice. Do you want to inject again?";
                    } else {
                        if (((cc)object2).a == 25) {
                            this.a.a.a("Please, stop! I don't know what can happen...", "Please...");
                            return;
                        }
                        if (((cc)object2).a == 28) {
                            this.a.a.a("Are you shure?", "Too much");
                            return;
                        }
                        if (((cc)object2).a == 30) {
                            return;
                        }
                        if (((cc)object2).a == 32) {
                            this.a.a.a("Dude?", "Too much");
                            return;
                        }
                        if (((cc)object2).a == 35) {
                            this.a.a.a("Ok. Do whatever you want", "Toooo much");
                            return;
                        }
                        object2 = "You have already injected " + fb2 + " " + ((cc)object2).a + " times. Do you want to inject again?";
                    }
                    if (object2 == null) continue;
                    this.a.a.a((String)object2, "Warn", new bq((ArrayList)object, fb2), null);
                    continue;
                }
                ((ArrayList)object).add(fb2);
            }
            if (((ArrayList)object).size() > 0) {
                this.a((ArrayList)object, false);
                return;
            }
            this.a.a.setEnabled(false);
            this.a.a.a.a.a.setEnabled(true);
            ((u)serializable).b.setEnabled(true);
            object = this;
            new by((bp)object).start();
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            this.a.a.setEnabled(a.a());
            this.a.a.a.a.a.setEnabled(true);
            ((u)serializable).b.setEnabled(true);
            return;
        }
    }

    private void a(Iterator iterator, boolean bl) {
        if (!iterator.hasNext()) {
            return;
        }
        int n = ((fb)iterator.next()).a;
        u u2 = this.a.a.a.a;
        Object object = u2.a;
        Object object2 = (cc)((a)object).a.a.get(n);
        object = ((a)object).a.a(n);
        object = object != null ? ((fo)object).b : null;
        if (this.a == null) {
            this.a = u2.a.a("", "", 5, true);
            this.a.a().setDefaultCloseOperation(0);
            this.a.a().setAlwaysOnTop(true);
            this.a.a().setVisible(false);
            this.a.a().removeActionListener(this.a.a().getActionListeners()[0]);
            this.a.a().addActionListener(new br(this, iterator, bl));
        }
        object2 = new bs(this, (cc)object2, iterator, bl);
        this.a.a().setText("Starting...");
        this.a = new bu(u2, iterator, (cb)object2, bl, n, (String)object);
        this.a = new bw(this, u2, iterator, (cb)object2);
        this.a.start();
        this.a.start();
    }

    private void a(ArrayList object, boolean bl) {
        this.a = null;
        object = ((ArrayList)object).iterator();
        this.a((Iterator)object, bl);
    }

    static /* synthetic */ void a(bp bp2, Iterator iterator, boolean bl) {
        bp2.a(iterator, bl);
    }

    static /* synthetic */ void a(bp bp2, ArrayList arrayList) {
        bp2.a(arrayList, true);
    }
}
