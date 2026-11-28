package p655vf;

import android.view.View;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class MY3jR implements View.OnClickListener {
    public final InterfaceC2296MY3jR njNibPNp;
    public final int vo5p9AUA;

    /* JADX INFO: renamed from: vf.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public interface InterfaceC2296MY3jR {
        void _internalCallbackOnClick(int i10, View view);
    }

    public MY3jR(InterfaceC2296MY3jR interfaceC2296MY3jR, int i10) {
        this.njNibPNp = interfaceC2296MY3jR;
        this.vo5p9AUA = i10;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.njNibPNp._internalCallbackOnClick(this.vo5p9AUA, view);
    }
}
