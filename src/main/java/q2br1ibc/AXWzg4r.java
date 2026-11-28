package q2br1ibc;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class AXWzg4r extends NUIvmoc {

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends ViewOutlineProvider {
        public MY3jR() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            if (AXWzg4r.this.ivfTYNl.isEmpty()) {
                return;
            }
            outline.setPath(AXWzg4r.this.ivfTYNl);
        }
    }

    public AXWzg4r(View view) {
        q1ORKN(view);
    }

    private void q1ORKN(View view) {
        view.setOutlineProvider(new MY3jR());
    }

    @Override // q2br1ibc.NUIvmoc
    public void aXYSYCVY(View view) {
        view.setClipToOutline(!zPJpxWz());
        if (zPJpxWz()) {
            view.invalidate();
        } else {
            view.invalidateOutline();
        }
    }

    @Override // q2br1ibc.NUIvmoc
    public boolean zPJpxWz() {
        return this.eszJ2B0a;
    }
}
