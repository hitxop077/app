package net.one97.paytm.upi.transaction.h5;

import android.content.Intent;
import android.os.Bundle;
import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.dynamic.module.mall.communicator.h5.H5BroadcastPlugin;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0015¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, d2 = {"Lnet/one97/paytm/upi/transaction/h5/MtEbdH5HandlerActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "<init>", "()V", "", "result", "", "kbvYIwF", "(Ljava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Intent;", SDKConstants.PUSH_FROM_INTENT, "z4RQA", "(Landroid/content/Intent;)V", "njNibPNp", "Ljava/lang/String;", RkpDetection.RKP_TAG, "MY3jR", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MtEbdH5HandlerActivity extends PaytmActivity {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final String TAG = "MtEbdH5HandlerActivity";

    /* JADX INFO: renamed from: net.one97.paytm.upi.transaction.h5.MtEbdH5HandlerActivity$MY3jR, reason: from toString */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u000e\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u0004¨\u0006\u000f"}, d2 = {"Lnet/one97/paytm/upi/transaction/h5/MtEbdH5HandlerActivity$MY3jR;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "eszJ2B0a", "Ljava/lang/String;", "data", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class EventData {

        /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata and from toString */
        @SerializedName("data")
        private final String data;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof EventData) && Intrinsics.areEqual(this.data, ((EventData) other).data);
        }

        /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
        public final String getData() {
            return this.data;
        }

        public int hashCode() {
            return this.data.hashCode();
        }

        public String toString() {
            return "EventData(data=" + this.data + ")";
        }
    }

    private final void kbvYIwF(String result) {
        O0DWnU.eszJ2B0a(this.TAG, "sendResultBack: " + result);
        Intent intent = new Intent();
        if (result != null) {
            intent.putExtra("intent_extra_ifsc_code", result);
        }
        setResult(-1, intent);
        finish();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        z4RQA(intent);
    }

    public final void z4RQA(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        O0DWnU.eszJ2B0a(this.TAG, "inside performAction intent: " + intent.getData());
        if (intent.hasExtra(H5BroadcastPlugin.KEY_EVENT_DATA)) {
            EventData eventData = (EventData) intent.getParcelableExtra(H5BroadcastPlugin.KEY_EVENT_DATA, EventData.class);
            kbvYIwF(eventData != null ? eventData.getData() : null);
        }
    }
}
