package com.google.android.gms.auth.api.signin;

import a4dh7ol.Lx1jI;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.google.android.gms.tasks.Task;
import f5zilcb.VVpVRy;
import sfw1o.AAnYcst;
import sfw1o.RFQ3AA8;
import vdo29.SFMiYa;
import vdo29.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class MY3jR {
    public static AAnYcst aXYSYCVY(Context context, GoogleSignInOptions googleSignInOptions) {
        return new AAnYcst(context, (GoogleSignInOptions) VVpVRy.uTIfLNK0(googleSignInOptions));
    }

    public static GoogleSignInAccount eLbhX59K(Context context) {
        return U080F.aXYSYCVY(context).eszJ2B0a();
    }

    public static AAnYcst eszJ2B0a(Activity activity, GoogleSignInOptions googleSignInOptions) {
        return new AAnYcst(activity, (GoogleSignInOptions) VVpVRy.uTIfLNK0(googleSignInOptions));
    }

    public static Task zDWsfFRp(Intent intent) {
        RFQ3AA8 rfq3aa8ZDWsfFRp = SFMiYa.zDWsfFRp(intent);
        GoogleSignInAccount googleSignInAccountEszJ2B0a = rfq3aa8ZDWsfFRp.eszJ2B0a();
        return (!rfq3aa8ZDWsfFRp.ivfTYNl().zlPyDfl() || googleSignInAccountEszJ2B0a == null) ? Lx1jI.ivfTYNl(f5zilcb.MY3jR.eszJ2B0a(rfq3aa8ZDWsfFRp.ivfTYNl())) : Lx1jI.osx7Pl0E(googleSignInAccountEszJ2B0a);
    }
}
