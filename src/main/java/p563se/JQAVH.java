package p563se;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.LayoutInflater;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class JQAVH extends ContextWrapper {
    public AXWzg4r aXYSYCVY;
    public U080F eLbhX59K;
    public Lx1jI eszJ2B0a;

    public JQAVH(Context context, U080F u080f, AXWzg4r aXWzg4r) {
        super(new RFQ3AA8(context, u080f));
        this.aXYSYCVY = aXWzg4r;
        this.eLbhX59K = u080f;
    }

    public static JQAVH eszJ2B0a(Context context, N1vNRFSd n1vNRFSd, AXWzg4r aXWzg4r) {
        return new JQAVH(context, new U080F(context.getResources(), n1vNRFSd), aXWzg4r);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return super.getSystemService(str);
        }
        if (this.eszJ2B0a == null) {
            this.eszJ2B0a = new Lx1jI(LayoutInflater.from(getBaseContext()), this, this.aXYSYCVY, true);
        }
        return this.eszJ2B0a;
    }
}
