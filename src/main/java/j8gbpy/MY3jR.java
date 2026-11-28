package j8gbpy;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class MY3jR extends AAnYcst {
    public HashMap xINpNt2d = new HashMap();

    public boolean contains(Object obj) {
        return this.xINpNt2d.containsKey(obj);
    }

    @Override // j8gbpy.AAnYcst
    public AAnYcst.RFQ3AA8 eLbhX59K(Object obj) {
        return (AAnYcst.RFQ3AA8) this.xINpNt2d.get(obj);
    }

    @Override // j8gbpy.AAnYcst
    public Object q1ORKN(Object obj) {
        Object objQ1ORKN = super.q1ORKN(obj);
        this.xINpNt2d.remove(obj);
        return objQ1ORKN;
    }

    @Override // j8gbpy.AAnYcst
    public Object qLLw0g(Object obj, Object obj2) {
        AAnYcst.RFQ3AA8 rfq3aa8ELbhX59K = eLbhX59K(obj);
        if (rfq3aa8ELbhX59K != null) {
            return rfq3aa8ELbhX59K.vo5p9AUA;
        }
        this.xINpNt2d.put(obj, dUI84(obj, obj2));
        return null;
    }

    public Map.Entry yxejkub(Object obj) {
        if (contains(obj)) {
            return ((AAnYcst.RFQ3AA8) this.xINpNt2d.get(obj)).zYD7SXW6;
        }
        return null;
    }
}
