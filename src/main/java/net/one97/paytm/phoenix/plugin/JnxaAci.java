package net.one97.paytm.phoenix.plugin;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.phoenix.api.H5Event;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class JnxaAci extends net.one97.paytm.phoenix.core.AAnYcst {
    public ClipboardManager njNibPNp;

    public JnxaAci() {
        super("setClipboard", "getClipboard");
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        if (isValidParam(event)) {
            return mTWLV(event, getContainerActivity());
        }
        return false;
    }

    public final boolean mTWLV(H5Event h5Event, Activity activity) throws JSONException {
        ClipData.Item itemAt;
        CharSequence text = null;
        Object systemService = activity != null ? activity.getSystemService("clipboard") : null;
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        rJCQt16((ClipboardManager) systemService);
        String action$phoenix_release = h5Event.getAction$phoenix_release();
        if (Intrinsics.areEqual(action$phoenix_release, "setClipboard")) {
            JSONObject params = h5Event.getParams();
            String strOptString = params != null ? params.optString("text") : null;
            if (strOptString == null || strOptString.length() == 0) {
                net.one97.paytm.phoenix.core.AAnYcst.sendError$default(this, h5Event, Fi.AAnYcst.INVALID_PARAM, null, 4, null);
                return false;
            }
            try {
                yxejkub().setPrimaryClip(ClipData.newPlainText(null, strOptString));
                addDataInResult("success", Boolean.TRUE);
                net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event, null, true, 2, null);
                return true;
            } catch (Exception e10) {
                net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.aXYSYCVY("PaytmClipboardPlugin", String.valueOf(e10.getMessage()));
                logException(e10);
            }
        } else {
            if (!Intrinsics.areEqual(action$phoenix_release, "getClipboard")) {
                return false;
            }
            try {
                ClipData primaryClip = yxejkub().getPrimaryClip();
                if (primaryClip != null && (itemAt = primaryClip.getItemAt(0)) != null) {
                    text = itemAt.getText();
                }
                addDataInResult("text", String.valueOf(text));
                net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event, null, true, 2, null);
                return true;
            } catch (Exception e11) {
                net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.aXYSYCVY("PaytmClipboardPlugin", String.valueOf(e11.getMessage()));
                logException(e11);
            }
        }
        return false;
    }

    public final void rJCQt16(ClipboardManager clipboardManager) {
        Intrinsics.checkNotNullParameter(clipboardManager, "<set-?>");
        this.njNibPNp = clipboardManager;
    }

    public final ClipboardManager yxejkub() {
        ClipboardManager clipboardManager = this.njNibPNp;
        if (clipboardManager != null) {
            return clipboardManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("clipboard");
        return null;
    }
}
