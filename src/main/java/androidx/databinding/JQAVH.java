package androidx.databinding;

import java.io.Serializable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class JQAVH extends AAnYcst implements Serializable {
    static final long serialVersionUID = 1;
    private Object mValue;

    public JQAVH(Object obj) {
        this.mValue = obj;
    }

    public Object get() {
        return this.mValue;
    }

    public void set(Object obj) {
        if (obj != this.mValue) {
            this.mValue = obj;
            notifyChange();
        }
    }

    public JQAVH() {
    }

    public JQAVH(HicDZW... hicDZWArr) {
        super(hicDZWArr);
    }
}
