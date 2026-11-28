package u0o4ehiy;

import android.graphics.Bitmap;
import com.google.android.gms.cast.framework.media.widget.ExpandedControllerActivity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class GU39Hcg implements tawlm.MY3jR {
    public final /* synthetic */ ExpandedControllerActivity eszJ2B0a;

    public GU39Hcg(ExpandedControllerActivity expandedControllerActivity) {
        this.eszJ2B0a = expandedControllerActivity;
    }

    @Override // tawlm.MY3jR
    public final void eszJ2B0a(Bitmap bitmap) {
        if (bitmap != null) {
            if (this.eszJ2B0a.vzUOf != null) {
                this.eszJ2B0a.vzUOf.setVisibility(8);
            }
            if (this.eszJ2B0a.tEbMphw != null) {
                this.eszJ2B0a.tEbMphw.setVisibility(0);
                this.eszJ2B0a.tEbMphw.setImageBitmap(bitmap);
            }
        }
    }
}
