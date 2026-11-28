package net.one97.paytm.deeplink;

import Ic.DeeplinkInvocationConfig;
import Ic.InvokeItem;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.widget.Toast;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CJRVolley;
import com.paytm.network.utils.NetworkModule;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.walletnew.utilitycommon.HawkEyeUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.TransparentClearCacheRequestActivity;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.utils.PI2oT3rO;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class PaytmDebugDeeplinkHandler {
    public static final PaytmDebugDeeplinkHandler eszJ2B0a = new PaytmDebugDeeplinkHandler();
    public static final Lazy aXYSYCVY = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.deeplink.VX4rr
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PaytmDebugDeeplinkHandler.sMxPLer();
        }
    });
    public static final String eLbhX59K = "deeplink_invoke_id";
    public static final String zDWsfFRp = "deeplink_invoke_source";
    public static ExecutorService ivfTYNl = Executors.newSingleThreadExecutor();
    public static final String osx7Pl0E = "debugDeeplinkExecutions";
    public static final int dUI84 = 8;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public enum AAnYcst {
        STRING(0),
        BOOLEAN(1),
        NUMBER(2),
        JSON(3);

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final int type;

        AAnYcst(int i10) {
            this.type = i10;
        }

        public static EnumEntries<AAnYcst> getEntries() {
            return $ENTRIES;
        }

        public final int getType() {
            return this.type;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u001d\b\u0087\b\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0012¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u0018J\u001a\u0010\u001e\u001a\u00020\t2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u001aR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b#\u0010!\u001a\u0004\b$\u0010\u001aR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b%\u0010!\u001a\u0004\b&\u0010\u001aR\u001f\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b+\u0010!\u001a\u0004\b,\u0010\u001aR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b1\u0010!\u001a\u0004\b2\u0010\u001aR\u0017\u0010\f\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b7\u0010!\u001a\u0004\b8\u0010\u001a¨\u00069"}, d2 = {"Lnet/one97/paytm/deeplink/PaytmDebugDeeplinkHandler$DebuggingRequest;", "Landroid/os/Parcelable;", "", HawkEyeUtils.FUNCTION_NAME, "verticalID", "preferenceName", "", CJRConstants.KEY_KEYS, "source", "", "forceRefresh", "deeplink", "showDialog", "deeplinkId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;ZLjava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "njNibPNp", "Ljava/lang/String;", "zDWsfFRp", "vo5p9AUA", "rjljd6i", "gmzPK", "osx7Pl0E", "zYD7SXW6", "Ljava/util/List;", "ivfTYNl", "()Ljava/util/List;", "xINpNt2d", "oZ7qYn", "fdmP9GD", "Ljava/lang/Boolean;", "eLbhX59K", "()Ljava/lang/Boolean;", "vskcqLTQ", "eszJ2B0a", "pz7TsV", "Z", "dUI84", "()Z", "dNE3s", "aXYSYCVY", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class DebuggingRequest implements Parcelable {
        public static final Parcelable.Creator<DebuggingRequest> CREATOR = new MY3jR();
        public static final int i2VlO = 8;

        /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata and from toString */
        public final String deeplinkId;

        /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata and from toString */
        public final Boolean forceRefresh;

        /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata and from toString */
        public final String preferenceName;

        /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata and from toString */
        public final String functionName;

        /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata and from toString */
        public final boolean showDialog;

        /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata and from toString */
        public final String verticalID;

        /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata and from toString */
        public final String deeplink;

        /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata and from toString */
        public final String source;

        /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata and from toString */
        public final List keys;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
            public final DebuggingRequest[] newArray(int i10) {
                return new DebuggingRequest[i10];
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public final DebuggingRequest createFromParcel(Parcel parcel) {
                Boolean boolValueOf;
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                String string = parcel.readString();
                String string2 = parcel.readString();
                String string3 = parcel.readString();
                ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
                String string4 = parcel.readString();
                if (parcel.readInt() == 0) {
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
                }
                boolean z10 = true;
                String string5 = parcel.readString();
                if (parcel.readInt() == 0) {
                    z10 = false;
                }
                return new DebuggingRequest(string, string2, string3, arrayListCreateStringArrayList, string4, boolValueOf, string5, z10, parcel.readString());
            }
        }

        public DebuggingRequest(String functionName, String str, String str2, List list, String source, Boolean bool, String deeplink, boolean z10, String deeplinkId) {
            Intrinsics.checkNotNullParameter(functionName, "functionName");
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(deeplink, "deeplink");
            Intrinsics.checkNotNullParameter(deeplinkId, "deeplinkId");
            this.functionName = functionName;
            this.verticalID = str;
            this.preferenceName = str2;
            this.keys = list;
            this.source = source;
            this.forceRefresh = bool;
            this.deeplink = deeplink;
            this.showDialog = z10;
            this.deeplinkId = deeplinkId;
        }

        /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
        public final String getDeeplinkId() {
            return this.deeplinkId;
        }

        /* JADX INFO: renamed from: dUI84, reason: from getter */
        public final boolean getShowDialog() {
            return this.showDialog;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
        public final Boolean getForceRefresh() {
            return this.forceRefresh;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DebuggingRequest)) {
                return false;
            }
            DebuggingRequest debuggingRequest = (DebuggingRequest) other;
            return Intrinsics.areEqual(this.functionName, debuggingRequest.functionName) && Intrinsics.areEqual(this.verticalID, debuggingRequest.verticalID) && Intrinsics.areEqual(this.preferenceName, debuggingRequest.preferenceName) && Intrinsics.areEqual(this.keys, debuggingRequest.keys) && Intrinsics.areEqual(this.source, debuggingRequest.source) && Intrinsics.areEqual(this.forceRefresh, debuggingRequest.forceRefresh) && Intrinsics.areEqual(this.deeplink, debuggingRequest.deeplink) && this.showDialog == debuggingRequest.showDialog && Intrinsics.areEqual(this.deeplinkId, debuggingRequest.deeplinkId);
        }

        /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
        public final String getDeeplink() {
            return this.deeplink;
        }

        public int hashCode() {
            int iHashCode = this.functionName.hashCode() * 31;
            String str = this.verticalID;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.preferenceName;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            List list = this.keys;
            int iHashCode4 = (((iHashCode3 + (list == null ? 0 : list.hashCode())) * 31) + this.source.hashCode()) * 31;
            Boolean bool = this.forceRefresh;
            return ((((((iHashCode4 + (bool != null ? bool.hashCode() : 0)) * 31) + this.deeplink.hashCode()) * 31) + Boolean.hashCode(this.showDialog)) * 31) + this.deeplinkId.hashCode();
        }

        /* JADX INFO: renamed from: ivfTYNl, reason: from getter */
        public final List getKeys() {
            return this.keys;
        }

        /* JADX INFO: renamed from: oZ7qYn, reason: from getter */
        public final String getSource() {
            return this.source;
        }

        /* JADX INFO: renamed from: osx7Pl0E, reason: from getter */
        public final String getPreferenceName() {
            return this.preferenceName;
        }

        /* JADX INFO: renamed from: rjljd6i, reason: from getter */
        public final String getVerticalID() {
            return this.verticalID;
        }

        public String toString() {
            return "DebuggingRequest(functionName=" + this.functionName + ", verticalID=" + this.verticalID + ", preferenceName=" + this.preferenceName + ", keys=" + this.keys + ", source=" + this.source + ", forceRefresh=" + this.forceRefresh + ", deeplink=" + this.deeplink + ", showDialog=" + this.showDialog + ", deeplinkId=" + this.deeplinkId + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v0, types: [android.os.Parcel, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r3v13 */
        /* JADX WARN: Type inference failed for: r3v15 */
        /* JADX WARN: Type inference failed for: r3v9, types: [int] */
        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            ?? BooleanValue;
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.functionName);
            dest.writeString(this.verticalID);
            dest.writeString(this.preferenceName);
            dest.writeStringList(this.keys);
            dest.writeString(this.source);
            Boolean bool = this.forceRefresh;
            if (bool == null) {
                BooleanValue = 0;
            } else {
                dest.writeInt(1);
                BooleanValue = bool.booleanValue();
            }
            dest.writeInt(BooleanValue);
            dest.writeString(this.deeplink);
            dest.writeInt(this.showDialog ? 1 : 0);
            dest.writeString(this.deeplinkId);
        }

        /* JADX INFO: renamed from: zDWsfFRp, reason: from getter */
        public final String getFunctionName() {
            return this.functionName;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        REMOTE_CONFIG("remoteConfig"),
        FB_REALTIME("fbRealtime"),
        SILENT_PUSH("silentPush"),
        NOTIFICATION_RECEIVED("notificationReceived");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String value;

        MY3jR(String str) {
            this.value = str;
        }

        public static EnumEntries<MY3jR> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public enum RFQ3AA8 {
        STRING(0),
        INT(1),
        BOOLEAN(2),
        FLOAT(3),
        LONG(4),
        STRING_SET(5);

        private final int value;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        public static final MY3jR Companion = new MY3jR(null);

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR {
            public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final RFQ3AA8 eszJ2B0a(Integer num) {
                for (RFQ3AA8 rfq3aa8 : RFQ3AA8.values()) {
                    int value = rfq3aa8.getValue();
                    if (num != null && value == num.intValue()) {
                        return rfq3aa8;
                    }
                }
                return null;
            }

            public MY3jR() {
            }
        }

        RFQ3AA8(int i10) {
            this.value = i10;
        }

        public static EnumEntries<RFQ3AA8> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }
    }

    public static /* synthetic */ void aNB31q(PaytmDebugDeeplinkHandler paytmDebugDeeplinkHandler, Context context, String str, String str2, boolean z10, Function0 function0, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        boolean z11 = z10;
        if ((i10 & 16) != 0) {
            function0 = new Function0() { // from class: net.one97.paytm.deeplink.TPlO3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PaytmDebugDeeplinkHandler.fIz14cTt();
                }
            };
        }
        paytmDebugDeeplinkHandler.ydGaB1bU(context, str, str2, z11, function0);
    }

    public static /* synthetic */ void f4bPf(PaytmDebugDeeplinkHandler paytmDebugDeeplinkHandler, Context context, String str, HashMap map, Boolean bool, Boolean bool2, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        if ((i10 & 4) != 0) {
            map = null;
        }
        if ((i10 & 8) != 0) {
            bool = null;
        }
        if ((i10 & 16) != 0) {
            bool2 = null;
        }
        if ((i10 & 32) != 0) {
            str2 = null;
        }
        paytmDebugDeeplinkHandler.d3penA(context, str, map, bool, bool2, str2);
    }

    public static final Unit fIz14cTt() {
        return Unit.INSTANCE;
    }

    public static final void mTWLV(DebuggingRequest debuggingRequest, final Context context, Task task) {
        String strBsO5Vo;
        Intrinsics.checkNotNullParameter(task, "task");
        if (!task.jAM6dcNA()) {
            eszJ2B0a.myMyVU(context, "debugDeeplink", debuggingRequest.getDeeplink(), debuggingRequest.getDeeplinkId(), debuggingRequest.getSource(), debuggingRequest.getFunctionName(), "Unable to get automation Data", "Success");
            return;
        }
        String str = (String) task.uYRSwDm();
        if (debuggingRequest.getShowDialog() && (context instanceof Activity) && !((Activity) context).isFinishing()) {
            strBsO5Vo = C6.AAnYcst.aXYSYCVY.osx7Pl0E(context, CJRCommonNetworkCall.VerticalId.NOTIFICATION_SDK).bsO5Vo("PUSH_fcm_token_v4", null, false);
            final String str2 = "default installationID: " + str + " \n\nPushNotificationFCMToken: " + strBsO5Vo + "\n\nAutomation ID: " + p480pl.MY3jR.aXYSYCVY() + "\n";
            eszJ2B0a.ydGaB1bU(context, "Automation Data", str2, true, new Function0() { // from class: net.one97.paytm.deeplink.CuakH3s9
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PaytmDebugDeeplinkHandler.rJCQt16(context, str2);
                }
            });
        } else {
            strBsO5Vo = null;
        }
        PaytmDebugDeeplinkHandler paytmDebugDeeplinkHandler = eszJ2B0a;
        f4bPf(paytmDebugDeeplinkHandler, context, debuggingRequest.getDeeplink(), null, null, null, strBsO5Vo, 28, null);
        sgXstV(paytmDebugDeeplinkHandler, context, "debugDeeplink", debuggingRequest.getDeeplink(), debuggingRequest.getDeeplinkId(), debuggingRequest.getSource(), debuggingRequest.getFunctionName(), null, "Success", 64, null);
    }

    public static final void nyeBEo(String str, MY3jR mY3jR, Context context) {
        if (str == null || StringsKt.isBlank(str)) {
            return;
        }
        try {
            DeeplinkInvocationConfig deeplinkInvocationConfig = (DeeplinkInvocationConfig) eszJ2B0a.bsO5Vo().fromJson(str, DeeplinkInvocationConfig.class);
            Objects.toString(deeplinkInvocationConfig.getInvoke());
            List<InvokeItem> invoke = deeplinkInvocationConfig.getInvoke();
            if (invoke != null) {
                Iterator<T> it2 = invoke.iterator();
                while (it2.hasNext()) {
                    eszJ2B0a.fk0tr((InvokeItem) it2.next(), context, mY3jR);
                }
            }
        } catch (Exception e10) {
            e10.getMessage();
            sgXstV(eszJ2B0a, context, "debugDeeplink", str, null, mY3jR.getValue(), "invoke", e10.getMessage(), "Failure", 8, null);
        }
    }

    public static final Unit oyaOvpOs(Context context, String str) {
        Object systemService = ((Activity) context).getSystemService("clipboard");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText("installation_id", str));
        if (Build.VERSION.SDK_INT <= 32) {
            Toast.makeText(context, "Copied", 0).show();
        }
        return Unit.INSTANCE;
    }

    public static final Unit rJCQt16(Context context, String str) {
        Object systemService = ((Activity) context).getSystemService("clipboard");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText("data ", str));
        if (Build.VERSION.SDK_INT <= 32) {
            Toast.makeText(context, "Copied", 0).show();
        }
        return Unit.INSTANCE;
    }

    public static final void rtsRj(final Context context, DebuggingRequest debuggingRequest, Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (!task.jAM6dcNA()) {
            PaytmDebugDeeplinkHandler paytmDebugDeeplinkHandler = eszJ2B0a;
            f4bPf(paytmDebugDeeplinkHandler, context, debuggingRequest.getDeeplink(), null, null, null, "firebase : Unable to get Installation ID", 28, null);
            paytmDebugDeeplinkHandler.myMyVU(context, "debugDeeplink", debuggingRequest.getDeeplink(), debuggingRequest.getDeeplinkId(), debuggingRequest.getSource(), debuggingRequest.getFunctionName(), "Unable to get Installation ID", "Success");
            return;
        }
        final String str = (String) task.uYRSwDm();
        PaytmDebugDeeplinkHandler paytmDebugDeeplinkHandler2 = eszJ2B0a;
        f4bPf(paytmDebugDeeplinkHandler2, context, debuggingRequest.getDeeplink(), null, null, null, str, 28, null);
        if (debuggingRequest.getShowDialog() && (context instanceof Activity) && !((Activity) context).isFinishing()) {
            paytmDebugDeeplinkHandler2.ydGaB1bU(context, "Firebase Installation ID", "Firebase installation ID is\n" + str, true, new Function0() { // from class: net.one97.paytm.deeplink.Q5YIo
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PaytmDebugDeeplinkHandler.oyaOvpOs(context, str);
                }
            });
        }
        paytmDebugDeeplinkHandler2.myMyVU(context, "debugDeeplink", debuggingRequest.getDeeplink(), debuggingRequest.getDeeplinkId(), debuggingRequest.getSource(), debuggingRequest.getFunctionName(), str, "Success");
    }

    public static final Gson sMxPLer() {
        return new Gson();
    }

    public static final void sVizei(Function0 function0, DialogInterface dialogInterface, int i10) {
        function0.invoke();
        dialogInterface.dismiss();
    }

    public static /* synthetic */ void sgXstV(PaytmDebugDeeplinkHandler paytmDebugDeeplinkHandler, Context context, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            str3 = null;
        }
        if ((i10 & 64) != 0) {
            str6 = null;
        }
        paytmDebugDeeplinkHandler.myMyVU(context, str, str2, str3, str4, str5, str6, str7);
    }

    public final Gson bsO5Vo() {
        return (Gson) aXYSYCVY.getValue();
    }

    public final JmXmcSi c1pvtY(Context context, DeepLinkData deeplinkData) {
        String string;
        String string2;
        String queryParameter;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deeplinkData, "deeplinkData");
        try {
            DebuggingRequest debuggingRequestUYRSwDm = uYRSwDm(context, deeplinkData);
            if (debuggingRequestUYRSwDm == null) {
                return new JmXmcSi.MY3jR("PaytmDebug: Debugging request is null");
            }
            if (jdF33N(context, deeplinkData, debuggingRequestUYRSwDm.getFunctionName())) {
                return eImdmIyv(context, debuggingRequestUYRSwDm);
            }
            myMyVU(context, "debugDeeplink", debuggingRequestUYRSwDm.getDeeplink(), debuggingRequestUYRSwDm.getDeeplinkId(), debuggingRequestUYRSwDm.getSource(), debuggingRequestUYRSwDm.getFunctionName(), "deeplink not serviceable as triggered from external", "Failure");
            f4bPf(this, context, debuggingRequestUYRSwDm.getDeeplink(), null, null, null, "deeplink not serviceable as triggered from external", 28, null);
            return new JmXmcSi.MY3jR("PaytmDebug: Deeplink not Serviceable");
        } catch (Exception e10) {
            e10.getMessage();
            String strValueOf = String.valueOf(deeplinkData.getMDeepLinkUri());
            Bundle mBundle = deeplinkData.getMBundle();
            if (mBundle == null || (string = Integer.valueOf(mBundle.getInt(eLbhX59K)).toString()) == null) {
                string = "-1";
            }
            String str = string;
            Bundle mBundle2 = deeplinkData.getMBundle();
            if (mBundle2 == null || (string2 = mBundle2.getString(zDWsfFRp)) == null) {
                string2 = "";
            }
            String str2 = string2;
            Uri mDeepLinkUri = deeplinkData.getMDeepLinkUri();
            if (mDeepLinkUri == null || (queryParameter = mDeepLinkUri.getQueryParameter("func")) == null) {
                queryParameter = "Unknown Function";
            }
            myMyVU(context, "debugDeeplink", strValueOf, str, str2, queryParameter, e10.getMessage(), "Failure");
            f4bPf(this, context, String.valueOf(deeplinkData.getMDeepLinkUri()), null, null, Boolean.FALSE, e10.getMessage(), 12, null);
            return new JmXmcSi.MY3jR("PaytmDebug: Exception occurred " + e10.getMessage());
        }
    }

    public final void d3penA(Context context, String str, HashMap map, Boolean bool, Boolean bool2, String str2) {
        Intrinsics.checkNotNullParameter(context, "context");
        PI2oT3rO.AAnYcst aAnYcst = new PI2oT3rO.AAnYcst();
        aAnYcst.aXYSYCVY(str);
        PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
        n1vNRFSd.tV9jQB5("PaytmDebugDeeplinkHandler");
        n1vNRFSd.rE2D9ww(aAnYcst);
        if (map != null) {
            n1vNRFSd.cNOKsX(eszJ2B0a.bsO5Vo().toJson(map));
        }
        if (str2 != null) {
            n1vNRFSd.u4hrVG5i(str2);
        }
        if (bool2 != null) {
            n1vNRFSd.aB0u11(bool2.booleanValue() ? 1 : 0);
        }
        if (bool != null) {
            n1vNRFSd.sgCXktTD(bool.booleanValue() ? 1 : 0);
        }
        PI2oT3rO.RFQ3AA8 rfq3aa8 = PI2oT3rO.RFQ3AA8.DeepLinkLog;
        n1vNRFSd.xAepMXB(rfq3aa8.stringValue);
        PI2oT3rO.qLLw0g(n1vNRFSd, rfq3aa8.stringValue, context);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final JmXmcSi eImdmIyv(Context context, DebuggingRequest debuggingRequest) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(debuggingRequest, "debuggingRequest");
        Objects.toString(debuggingRequest);
        String functionName = debuggingRequest.getFunctionName();
        switch (functionName.hashCode()) {
            case -1978281638:
                if (functionName.equals("clearPreferenceCache")) {
                    new Jc.MY3jR(context, debuggingRequest).aXYSYCVY();
                    debuggingRequest.getFunctionName();
                    return JmXmcSi.AAnYcst.eszJ2B0a;
                }
                break;
            case -1845414442:
                if (functionName.equals("clearWebViewCache")) {
                    if (context instanceof Activity) {
                        uTIfLNK0((Activity) context, debuggingRequest);
                    } else {
                        TransparentClearCacheRequestActivity.INSTANCE.eszJ2B0a(context, debuggingRequest);
                        f4bPf(this, context, debuggingRequest.getDeeplink(), null, null, Boolean.FALSE, "Passed application context instead of activity context", 8, null);
                    }
                    debuggingRequest.getFunctionName();
                    return JmXmcSi.AAnYcst.eszJ2B0a;
                }
                break;
            case -1589866271:
                if (functionName.equals("clearNetworkCache")) {
                    q1ORKN(context, debuggingRequest);
                    debuggingRequest.getFunctionName();
                    return JmXmcSi.AAnYcst.eszJ2B0a;
                }
                break;
            case -983448867:
                if (functionName.equals("setPreference")) {
                    new Jc.RFQ3AA8(context, debuggingRequest).eszJ2B0a();
                    debuggingRequest.getFunctionName();
                    return JmXmcSi.AAnYcst.eszJ2B0a;
                }
                break;
            case 491617733:
                if (functionName.equals("logAutomationData")) {
                    yxejkub(context, debuggingRequest);
                    return JmXmcSi.AAnYcst.eszJ2B0a;
                }
                break;
            case 509127559:
                if (functionName.equals("refreshLocalisationCache")) {
                    if (context instanceof Activity) {
                        egsKh((Activity) context, debuggingRequest);
                    } else {
                        TransparentClearCacheRequestActivity.INSTANCE.eszJ2B0a(context, debuggingRequest);
                        f4bPf(this, context, debuggingRequest.getDeeplink(), null, null, Boolean.FALSE, "Passed application context instead of activity context", 8, null);
                    }
                    debuggingRequest.getFunctionName();
                    return JmXmcSi.AAnYcst.eszJ2B0a;
                }
                break;
            case 523337781:
                if (functionName.equals("logFbInstallationId")) {
                    jAM6dcNA(context, debuggingRequest);
                    return JmXmcSi.AAnYcst.eszJ2B0a;
                }
                break;
            case 1139052423:
                if (functionName.equals("refreshAppManager")) {
                    z3luKc(context, debuggingRequest);
                    return JmXmcSi.AAnYcst.eszJ2B0a;
                }
                break;
            case 1328318816:
                if (functionName.equals("viewPreference")) {
                    new Jc.N1vNRFSd(context, debuggingRequest).aXYSYCVY();
                    debuggingRequest.getFunctionName();
                    return JmXmcSi.AAnYcst.eszJ2B0a;
                }
                break;
            case 1489473446:
                if (functionName.equals("logConfig")) {
                    n84TFkA9(context, debuggingRequest);
                    return JmXmcSi.AAnYcst.eszJ2B0a;
                }
                break;
        }
        return new JmXmcSi.MY3jR("PaytmDebug: Not valid function name");
    }

    public final void eTQUrp(final Context context, final String str, final MY3jR source) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(source, "source");
        ivfTYNl.execute(new Runnable() { // from class: net.one97.paytm.deeplink.DrXCNOo9
            @Override // java.lang.Runnable
            public final void run() {
                PaytmDebugDeeplinkHandler.nyeBEo(str, source, context);
            }
        });
    }

    public final void egsKh(Activity context, DebuggingRequest clearRequest) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(clearRequest, "clearRequest");
        p503qe.HicDZW hicDZW = new p503qe.HicDZW(context, new p503qe.JQAVH() { // from class: net.one97.paytm.deeplink.ZnYtB8l
            @Override // p503qe.JQAVH
            public final void eszJ2B0a(boolean z10, boolean z11) {
                PaytmDebugDeeplinkHandler.ceTXybVl(z10, z11);
            }
        });
        hicDZW.gA0EO(clearRequest);
        hicDZW.egsKh(p497q7.BgOcqi.eLbhX59K(context));
        hicDZW.z3luKc(p497q7.BgOcqi.eLbhX59K(context), true);
        myMyVU(context, "debugDeeplink", clearRequest.getDeeplink(), clearRequest.getDeeplinkId(), clearRequest.getSource(), clearRequest.getFunctionName(), "Lang Code: " + p497q7.BgOcqi.eLbhX59K(context), "Success");
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0036  */
    public final void fk0tr(InvokeItem invokeItem, Context context, MY3jR source) {
        Intrinsics.checkNotNullParameter(invokeItem, "invokeItem");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(source, "source");
        String deeplink = invokeItem.getDeeplink();
        if (StringsKt.isBlank(deeplink)) {
            deeplink = null;
        } else {
            PaytmDebugDeeplinkHandler paytmDebugDeeplinkHandler = eszJ2B0a;
            if (!paytmDebugDeeplinkHandler.mK94T(invokeItem.getId(), context) || !paytmDebugDeeplinkHandler.gA0EO(context, invokeItem.getMinVer(), invokeItem.getMaxVer())) {
                deeplink = null;
            }
        }
        String str = deeplink;
        if (str == null) {
            invokeItem.getId();
            return;
        }
        invokeItem.getId();
        Bundle bundle = new Bundle();
        bundle.putInt(eLbhX59K, invokeItem.getId());
        bundle.putString(zDWsfFRp, source.getValue());
        Gyx10a.MY3jR.qLLw0g(Gyx10a.eszJ2B0a, context, str, bundle, null, 8, null);
        eszJ2B0a.m7KrVcu(context, invokeItem);
    }

    public final boolean gA0EO(Context context, Long l10, Long l11) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (l10 == null && l11 == null) {
            return true;
        }
        int iFIz14cTt = p497q7.Lx1jI.fIz14cTt(context);
        long j10 = iFIz14cTt;
        return (l10 != null ? l10.longValue() : (long) iFIz14cTt) <= j10 && j10 <= (l11 != null ? l11.longValue() : (long) iFIz14cTt);
    }

    public final void jAM6dcNA(final Context context, final DebuggingRequest debuggingRequest) {
        R.W7Cnq5.mTWLV().getId().addOnCompleteListener(new OnCompleteListener() { // from class: net.one97.paytm.deeplink.Db8eU7XV
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                PaytmDebugDeeplinkHandler.rtsRj(context, debuggingRequest, task);
            }
        });
    }

    public final boolean jdF33N(Context context, DeepLinkData deepLinkData, String str) {
        if (deepLinkData == null) {
            return false;
        }
        String str2 = (String) D4KLUvX.eszJ2B0a.eszJ2B0a().get(str);
        deepLinkData.getIsInternal();
        return (Intrinsics.areEqual(str2, p497q7.SFMiYa.URL_TYPE_INTERNAL) && deepLinkData.getIsInternal()) || Intrinsics.areEqual(str2, "external") || p480pl.MY3jR.oZ7qYn();
    }

    public final void m7KrVcu(Context context, InvokeItem invokeItem) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(invokeItem, "invokeItem");
        C6.AAnYcst aAnYcstEszJ2B0a = net.one97.paytm.utils.CPitRVD.eszJ2B0a.eszJ2B0a(context);
        String str = osx7Pl0E;
        LinkedList linkedList = (LinkedList) bsO5Vo().fromJson(aAnYcstEszJ2B0a.bsO5Vo(str, p497q7.SFMiYa.SMS_CONSENT_LIST_V2, false), new TypeToken<LinkedList<Integer>>() { // from class: net.one97.paytm.deeplink.PaytmDebugDeeplinkHandler$updateExecutionPref$type$1
        }.getType());
        if (linkedList == null) {
            linkedList = new LinkedList();
        }
        linkedList.add(Integer.valueOf(invokeItem.getId()));
        if (linkedList.size() > 50) {
        }
        aAnYcstEszJ2B0a.wtGiK9b(str, bsO5Vo().toJson(linkedList), false);
    }

    public final boolean mK94T(int i10, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String strBsO5Vo = net.one97.paytm.utils.CPitRVD.eszJ2B0a.eszJ2B0a(context).bsO5Vo(osx7Pl0E, p497q7.SFMiYa.SMS_CONSENT_LIST_V2, false);
        if (strBsO5Vo == null) {
            return true;
        }
        LinkedList linkedList = (LinkedList) eszJ2B0a.bsO5Vo().fromJson(strBsO5Vo, new TypeToken<LinkedList<Integer>>() { // from class: net.one97.paytm.deeplink.PaytmDebugDeeplinkHandler$invocationNotAlreadyHappened$1$type$1
        }.getType());
        Objects.toString(linkedList);
        return !linkedList.contains(Integer.valueOf(i10));
    }

    public final void myMyVU(Context context, String eventName, String deeplink, String str, String source, String action, String str2, String type) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(type, "type");
        Pair pair = TuplesKt.to("event_category", eventName);
        Pair pair2 = TuplesKt.to("event_action", action);
        Pair pair3 = TuplesKt.to("screenName", source);
        Pair pair4 = TuplesKt.to("event_label", str);
        Pair pair5 = TuplesKt.to("event_label2", deeplink);
        Pair pair6 = TuplesKt.to("event_label3", str2);
        Pair pair7 = TuplesKt.to("event_label4", type);
        String lowerCase = "VERTICAL_NAME".toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        net.one97.paytm.gtm.LNd998w.jwHWK("custom_event", MapsKt.mapOf(pair, pair2, pair3, pair4, pair5, pair6, pair7, TuplesKt.to(lowerCase, CJRCommonNetworkCall.VerticalId.JARVIS.value)), context);
    }

    public final void n84TFkA9(Context context, DebuggingRequest debuggingRequest) {
        StringBuilder sb2 = new StringBuilder("");
        GTMLoader gTMLoaderPGHyP = GTMLoader.pGHyP();
        List keys = debuggingRequest.getKeys();
        if (keys != null) {
            Iterator it2 = keys.iterator();
            while (it2.hasNext()) {
                List listSplit$default = StringsKt.split$default((CharSequence) it2.next(), new String[]{"|"}, false, 0, 6, (Object) null);
                if (listSplit$default.size() == 2) {
                    String str = (String) listSplit$default.get(0);
                    String str2 = (String) listSplit$default.get(1);
                    sb2.append(str);
                    sb2.append(" : ");
                    Integer intOrNull = StringsKt.toIntOrNull(str2);
                    int type = AAnYcst.STRING.getType();
                    if (intOrNull == null || intOrNull.intValue() != type) {
                        int type2 = AAnYcst.JSON.getType();
                        if (intOrNull == null || intOrNull.intValue() != type2) {
                            int type3 = AAnYcst.BOOLEAN.getType();
                            if (intOrNull != null && intOrNull.intValue() == type3) {
                                sb2.append(gTMLoaderPGHyP.mK94T(str, false) ? "true" : SDKConstants.FALSE);
                                sb2.append("\n");
                            } else {
                                int type4 = AAnYcst.NUMBER.getType();
                                if (intOrNull != null && intOrNull.intValue() == type4) {
                                    sb2.append(String.valueOf(gTMLoaderPGHyP.r5PETn(str, 0L)));
                                    sb2.append("\n");
                                } else {
                                    f4bPf(eszJ2B0a, context, debuggingRequest.getDeeplink(), null, null, null, "firebase : invalid data type passed in the deeplink", 28, null);
                                    Unit unit = Unit.INSTANCE;
                                }
                            }
                        }
                    }
                    sb2.append(gTMLoaderPGHyP.mO2eijT(str));
                    sb2.append("\n");
                }
            }
        }
        f4bPf(this, context, debuggingRequest.getDeeplink(), null, null, null, "Firebase Remote Config Data : " + ((Object) sb2), 28, null);
        if (debuggingRequest.getShowDialog() && (context instanceof Activity) && !((Activity) context).isFinishing()) {
            String string = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            aNB31q(this, context, "Firebase Remote Config Data", string, false, null, 16, null);
        }
        String deeplink = debuggingRequest.getDeeplink();
        String source = debuggingRequest.getSource();
        myMyVU(context, "debugDeeplink", deeplink, debuggingRequest.getDeeplinkId(), source, debuggingRequest.getFunctionName(), "Firebase Remote Config Data : " + ((Object) sb2), "Success");
    }

    public final void q1ORKN(Context context, DebuggingRequest clearRequest) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(clearRequest, "clearRequest");
        HashMap map = new HashMap();
        List keys = clearRequest.getKeys();
        if (keys == null || keys.isEmpty()) {
            clearRequest.getFunctionName();
            myMyVU(context, "debugDeeplink", clearRequest.getDeeplink(), clearRequest.getDeeplinkId(), clearRequest.getSource(), clearRequest.getFunctionName(), "keys are empty", "Failure");
            f4bPf(this, context, clearRequest.getDeeplink(), map, null, null, "keys are empty", 24, null);
            return;
        }
        Iterator it2 = clearRequest.getKeys().iterator();
        while (it2.hasNext()) {
            String strDecode = Uri.decode((String) it2.next());
            if (CJRVolley.getRequestQueue(context).getCache().get(strDecode) != null) {
                NetworkModule.clearCacheKey(context, strDecode);
                map.put(strDecode, Boolean.TRUE);
            } else {
                map.put(strDecode, Boolean.FALSE);
            }
        }
        f4bPf(this, context, clearRequest.getDeeplink(), map, null, null, null, 56, null);
        myMyVU(context, "debugDeeplink", clearRequest.getDeeplink(), clearRequest.getDeeplinkId(), clearRequest.getSource(), clearRequest.getFunctionName(), map.toString(), "Success");
    }

    public final boolean qLLw0g(Context context, DeepLinkData deepLinkData) {
        Uri mDeepLinkUri;
        Intrinsics.checkNotNullParameter(context, "context");
        return deepLinkData != null && (mDeepLinkUri = deepLinkData.getMDeepLinkUri()) != null && Intrinsics.areEqual(mDeepLinkUri.getHost(), "invoke") && Intrinsics.areEqual(mDeepLinkUri.getScheme(), "paytmmp") && wtGiK9b(mDeepLinkUri.getQueryParameter("func"));
    }

    public final void uTIfLNK0(Activity context, DebuggingRequest clearRequest) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(clearRequest, "clearRequest");
        UjGBKKw.qLLw0g().dUI84(context);
        sgXstV(this, context, "debugDeeplink", clearRequest.getDeeplink(), clearRequest.getDeeplinkId(), clearRequest.getSource(), clearRequest.getFunctionName(), null, "Success", 64, null);
        f4bPf(this, context, clearRequest.getDeeplink(), null, null, Boolean.TRUE, null, 40, null);
    }

    public final DebuggingRequest uYRSwDm(Context context, DeepLinkData deepLinkData) {
        String string;
        Uri mDeepLinkUri = deepLinkData.getMDeepLinkUri();
        if (mDeepLinkUri == null) {
            return null;
        }
        String queryParameter = mDeepLinkUri.getQueryParameter("func");
        if (!wtGiK9b(queryParameter)) {
            String string2 = mDeepLinkUri.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            Bundle mBundle = deepLinkData.getMBundle();
            String string3 = mBundle != null ? Integer.valueOf(mBundle.getInt(eLbhX59K)).toString() : null;
            Bundle mBundle2 = deepLinkData.getMBundle();
            myMyVU(context, "debugDeeplink", string2, string3, (mBundle2 == null || (string = mBundle2.getString(zDWsfFRp)) == null) ? "" : string, queryParameter == null ? "Unknown Function" : queryParameter, "Invalid debugging function", "Failure");
            f4bPf(this, context, mDeepLinkUri.toString(), null, null, null, "Invalid clear cache function", 28, null);
            return null;
        }
        String queryParameter2 = mDeepLinkUri.getQueryParameter(CJRConstants.KEY_KEYS);
        List listSplit$default = queryParameter2 != null ? StringsKt.split$default((CharSequence) queryParameter2, new char[]{','}, false, 0, 6, (Object) null) : null;
        Bundle mBundle3 = deepLinkData.getMBundle();
        String string4 = mBundle3 != null ? mBundle3.getString(zDWsfFRp) : null;
        String queryParameter3 = string4 == null ? mDeepLinkUri.getQueryParameter("source") : string4;
        if (queryParameter3 == null || queryParameter3.length() == 0) {
            String string5 = mDeepLinkUri.toString();
            Intrinsics.checkNotNullExpressionValue(string5, "toString(...)");
            Bundle mBundle4 = deepLinkData.getMBundle();
            myMyVU(context, "debugDeeplink", string5, mBundle4 != null ? Integer.valueOf(mBundle4.getInt(eLbhX59K)).toString() : null, "", queryParameter == null ? "Unknown Function" : queryParameter, "Invocation source is empty", "Failure");
            f4bPf(this, context, mDeepLinkUri.toString(), null, null, null, "deeplink source cannot be empty", 28, null);
            return null;
        }
        Bundle mBundle5 = deepLinkData.getMBundle();
        Integer numValueOf = mBundle5 != null ? Integer.valueOf(mBundle5.getInt(eLbhX59K)) : null;
        if (numValueOf == null) {
            String string6 = mDeepLinkUri.toString();
            Intrinsics.checkNotNullExpressionValue(string6, "toString(...)");
            sgXstV(this, context, "debugDeeplink", string6, null, queryParameter3, queryParameter == null ? "Unknown Function" : queryParameter, "deeplink config Id is null", "Failure", 8, null);
            f4bPf(this, context, mDeepLinkUri.toString(), null, null, null, "deeplinkId cannot be null", 28, null);
            return null;
        }
        String str = queryParameter3;
        String queryParameter4 = mDeepLinkUri.getQueryParameter(p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID);
        String queryParameter5 = mDeepLinkUri.getQueryParameter("prefName");
        String queryParameter6 = mDeepLinkUri.getQueryParameter("__forceRefresh");
        boolean z10 = queryParameter6 != null ? Boolean.parseBoolean(queryParameter6) : false;
        String queryParameter7 = mDeepLinkUri.getQueryParameter("showDialog");
        boolean z11 = queryParameter7 != null ? Boolean.parseBoolean(queryParameter7) : false;
        String str2 = queryParameter == null ? "" : queryParameter;
        Boolean boolValueOf = Boolean.valueOf(z10);
        String string7 = mDeepLinkUri.toString();
        Intrinsics.checkNotNullExpressionValue(string7, "toString(...)");
        return new DebuggingRequest(str2, queryParameter4, queryParameter5, listSplit$default, str, boolValueOf, string7, z11, numValueOf.toString());
    }

    public final boolean wtGiK9b(String str) {
        return D4KLUvX.eszJ2B0a.eszJ2B0a().containsKey(str);
    }

    public final void ydGaB1bU(Context context, String alertDialogTitle, String alertDialogMessage, boolean z10, final Function0 onPositiveButtonClick) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(alertDialogTitle, "alertDialogTitle");
        Intrinsics.checkNotNullParameter(alertDialogMessage, "alertDialogMessage");
        Intrinsics.checkNotNullParameter(onPositiveButtonClick, "onPositiveButtonClick");
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(alertDialogTitle);
        builder.setMessage(alertDialogMessage);
        builder.setPositiveButton(z10 ? "Copy" : p497q7.SFMiYa.EDIT_DONE, new DialogInterface.OnClickListener() { // from class: net.one97.paytm.deeplink.IJQvNt
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                PaytmDebugDeeplinkHandler.sVizei(onPositiveButtonClick, dialogInterface, i10);
            }
        });
        builder.create().show();
    }

    public final void yxejkub(final Context context, final DebuggingRequest debuggingRequest) {
        R.W7Cnq5.mTWLV().getId().addOnCompleteListener(new OnCompleteListener() { // from class: net.one97.paytm.deeplink.B7egvu
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                PaytmDebugDeeplinkHandler.mTWLV(debuggingRequest, context, task);
            }
        });
    }

    public final void z3luKc(Context context, DebuggingRequest debuggingRequest) {
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type net.one97.paytm.app.CJRJarvisApplication");
        ((CJRJarvisApplication) applicationContext).forceSyncAppManagerData();
        sgXstV(this, context, "debugDeeplink", debuggingRequest.getDeeplink(), debuggingRequest.getDeeplinkId(), debuggingRequest.getSource(), debuggingRequest.getFunctionName(), null, "Success", 64, null);
        f4bPf(this, context, debuggingRequest.getDeeplink(), null, null, null, "AppManager force key refresh triggered", 28, null);
    }

    public static final void ceTXybVl(boolean z10, boolean z11) {
    }
}
