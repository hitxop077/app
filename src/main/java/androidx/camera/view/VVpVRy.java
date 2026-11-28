package androidx.camera.view;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class VVpVRy extends androidx.lifecycle.EY5bX {
    public androidx.lifecycle.ZKBAd eszJ2B0a;

    public void eLbhX59K(androidx.lifecycle.ZKBAd zKBAd) {
        androidx.lifecycle.ZKBAd zKBAd2 = this.eszJ2B0a;
        if (zKBAd2 != null) {
            super.removeSource(zKBAd2);
        }
        this.eszJ2B0a = zKBAd;
        super.addSource(zKBAd, new androidx.lifecycle.RNKsLmd() { // from class: androidx.camera.view.Bv3FS
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                this.njNibPNp.setValue(obj);
            }
        });
    }

    @Override // androidx.lifecycle.ZKBAd
    public Object getValue() {
        androidx.lifecycle.ZKBAd zKBAd = this.eszJ2B0a;
        if (zKBAd == null) {
            return null;
        }
        return zKBAd.getValue();
    }
}
