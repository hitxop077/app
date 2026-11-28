package com.google.common.collect;

import java.io.Serializable;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MHwrO extends Wl27nX2 {
    private final QeEV5ji map;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends UhFXwfhx {
        final /* synthetic */ MHwrO this$0;
        final /* synthetic */ UhFXwfhx val$entryList;

        public AAnYcst(MHwrO mHwrO, UhFXwfhx uhFXwfhx) {
            this.val$entryList = uhFXwfhx;
            this.this$0 = mHwrO;
        }

        @Override // java.util.List
        public Object get(int i10) {
            return ((Map.Entry) this.val$entryList.get(i10)).getValue();
        }

        @Override // com.google.common.collect.Wl27nX2
        public boolean isPartialView() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.val$entryList.size();
        }

        @Override // com.google.common.collect.UhFXwfhx, com.google.common.collect.Wl27nX2
        public Object writeReplace() {
            return super.writeReplace();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends Acgsei {
        public final Acgsei njNibPNp;

        public MY3jR() {
            this.njNibPNp = MHwrO.this.map.entrySet().iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.njNibPNp.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            return ((Map.Entry) this.njNibPNp.next()).getValue();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 implements Serializable {
        private static final long serialVersionUID = 0;
        final QeEV5ji map;

        public RFQ3AA8(QeEV5ji qeEV5ji) {
            this.map = qeEV5ji;
        }

        public Object readResolve() {
            return this.map.values();
        }
    }

    public MHwrO(QeEV5ji qeEV5ji) {
        this.map = qeEV5ji;
    }

    @Override // com.google.common.collect.Wl27nX2
    public UhFXwfhx asList() {
        return new AAnYcst(this, this.map.entrySet().asList());
    }

    @Override // com.google.common.collect.Wl27nX2, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.QwG7ExJ
    public boolean contains(Object obj) {
        return obj != null && DfHk7.ivfTYNl(iterator(), obj);
    }

    @Override // com.google.common.collect.Wl27nX2
    public boolean isPartialView() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        return this.map.size();
    }

    @Override // com.google.common.collect.Wl27nX2
    public Object writeReplace() {
        return new RFQ3AA8(this.map);
    }

    @Override // com.google.common.collect.Wl27nX2, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Acgsei iterator() {
        return new MY3jR();
    }
}
