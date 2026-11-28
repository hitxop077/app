package com.paytmbank.walletnew;

import android.content.Context;
import android.content.DialogInterface;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.passbook.beans.CJRP2BStatus;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class SFbvWn {
    public final String aXYSYCVY;
    public final Context eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements HQRREN {
        public final /* synthetic */ MY3jR njNibPNp;

        public AAnYcst(MY3jR mY3jR) {
            this.njNibPNp = mY3jR;
        }

        @Override // com.paytmbank.walletnew.HQRREN
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onResponse(PBNetworkDataModel pBNetworkDataModel) {
            if (pBNetworkDataModel instanceof CJRP2BStatus) {
                this.njNibPNp.h50zL1N((CJRP2BStatus) pBNetworkDataModel);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements View.OnClickListener {
        public final /* synthetic */ BottomSheetDialog njNibPNp;

        public LNd998w(BottomSheetDialog bottomSheetDialog) {
            this.njNibPNp = bottomSheetDialog;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            Intrinsics.checkNotNullParameter(v10, "v");
            this.njNibPNp.dismiss();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void h50zL1N(CJRP2BStatus cJRP2BStatus);

        void zlPyDfl(PBNetworkCustomError pBNetworkCustomError);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements SKLHgO6 {
        public final /* synthetic */ MY3jR njNibPNp;

        public RFQ3AA8(MY3jR mY3jR) {
            this.njNibPNp = mY3jR;
        }

        @Override // com.paytmbank.walletnew.SKLHgO6
        public void onErrorResponse(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            this.njNibPNp.zlPyDfl(pBNetworkCustomError);
        }
    }

    public SFbvWn(Context mContext) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.eszJ2B0a = mContext;
        this.aXYSYCVY = "/com/paytmbank/walletnew/passbook";
    }

    public static final void zDWsfFRp(BottomSheetBehavior bottomSheetBehavior, DialogInterface dialogInterface) {
        bottomSheetBehavior.setState(4);
    }

    public final void aXYSYCVY(Spanned message, AppCompatActivity activity) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(activity, "activity");
        View viewInflate = activity.getLayoutInflater().inflate(UpCEL.wallet_pass_layout_passbook_preauth_overlay, (ViewGroup) null);
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(this.eszJ2B0a);
        bottomSheetDialog.setContentView(viewInflate);
        Object parent = viewInflate.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
        final BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from((View) parent);
        Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "from(...)");
        bottomSheetDialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.paytmbank.walletnew.LIN30P
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                SFbvWn.zDWsfFRp(bottomSheetBehaviorFrom, dialogInterface);
            }
        });
        bottomSheetBehaviorFrom.setState(3);
        bottomSheetDialog.show();
        TextView textView = (TextView) viewInflate.findViewById(IN53Wicu.added_msg);
        textView.setText(message);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        ((TextView) viewInflate.findViewById(IN53Wicu.passbooksendtobank_okgotit_tv)).setOnClickListener(new LNd998w(bottomSheetDialog));
    }

    public final void eLbhX59K(AppCompatActivity activity, MY3jR listener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(listener, "listener");
        U8IuGi0.eszJ2B0a.eszJ2B0a(activity, new AAnYcst(listener), new RFQ3AA8(listener));
    }

    public final void eszJ2B0a() {
        try {
            HashMap map = new HashMap();
            map.put("new_wallet_screen_type", CJRConstants.GTM_EVENT_NEW_PASSBOOK_SCREEN);
            map.put("vertical_name", "WALLET");
            LzJQZf.aXYSYCVY("new_wallet_passbook_date_selector_clicked", map, this.eszJ2B0a);
        } catch (Exception unused) {
        }
    }

    public final void ivfTYNl() {
        try {
            HashMap map = new HashMap();
            map.put("screenName", this.aXYSYCVY);
            map.put("vertical_name", "WALLET");
            LzJQZf.aXYSYCVY("wallet_passbook_date_selector_clicked", map, this.eszJ2B0a);
        } catch (Exception unused) {
        }
    }
}
