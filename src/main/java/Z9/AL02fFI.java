package Z9;

import com.android.volley.Response;
import kotlin.Result;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class AL02fFI implements Response.Listener {
    public final /* synthetic */ kotlinx.coroutines.VI3TfJlk njNibPNp;

    public AL02fFI(kotlinx.coroutines.VI3TfJlk vI3TfJlk) {
        this.njNibPNp = vI3TfJlk;
    }

    @Override // com.android.volley.Response.Listener
    public final void onResponse(Object obj) {
        if (this.njNibPNp.yxejkub()) {
            return;
        }
        this.njNibPNp.resumeWith(Result.m429constructorimpl(null));
    }
}
