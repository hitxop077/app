package sfw1o;

import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Bv3FS;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class RFQ3AA8 implements Bv3FS {
    public final Status njNibPNp;
    public final GoogleSignInAccount vo5p9AUA;

    public RFQ3AA8(GoogleSignInAccount googleSignInAccount, Status status) {
        this.vo5p9AUA = googleSignInAccount;
        this.njNibPNp = status;
    }

    public GoogleSignInAccount eszJ2B0a() {
        return this.vo5p9AUA;
    }

    @Override // com.google.android.gms.common.api.Bv3FS
    public Status ivfTYNl() {
        return this.njNibPNp;
    }
}
