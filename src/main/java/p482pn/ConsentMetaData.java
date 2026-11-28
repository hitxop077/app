package p482pn;

import android.content.Context;
import android.content.res.Resources;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.smssdk.GU39Hcg;
import net.one97.paytm.smssdk.RFQ3AA8;
import net.one97.paytm.smssdk.XbU7b;
import p497q7.SFMiYa;
import p542rn.AAnYcst;

/* JADX INFO: renamed from: pn.LNd998w, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b4\b\u0086\b\u0018\u00002\u00020\u0001B\u0091\u0002\b\u0000\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\f\u0012\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0015\u001a\u00020\f\u0012\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0010\u0012\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0010\u0012$\b\u0002\u0010\u001a\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00000\u0018j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0000`\u0019\u0012\b\b\u0002\u0010\u001b\u001a\u00020\f\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u001f\u0010 B\u0091\u0001\b\u0016\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u001f\u0010!B9\b\u0016\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\f\u0012\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u001f\u0010\"B\t\b\u0010¢\u0006\u0004\b\u001f\u0010#J\u0015\u0010&\u001a\u00020%2\u0006\u0010$\u001a\u00020\u0013¢\u0006\u0004\b&\u0010'J\u000f\u0010*\u001a\u00020\fH\u0000¢\u0006\u0004\b(\u0010)J\u000f\u0010,\u001a\u00020\fH\u0000¢\u0006\u0004\b+\u0010)J\u0017\u00101\u001a\u00020%2\u0006\u0010.\u001a\u00020-H\u0000¢\u0006\u0004\b/\u00100J\u0012\u00102\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b2\u00103J\u0012\u00104\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b4\u00103J\u0012\u00105\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b5\u00103J\u0012\u00106\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b6\u00103J\u0012\u00107\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b7\u00103J\u0012\u00108\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b8\u00103J\u0012\u00109\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b9\u00103J\u0012\u0010:\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b:\u00103J\u0012\u0010;\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b;\u00103J\u0010\u0010<\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b<\u0010)J\u0010\u0010=\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b=\u0010)J\u0010\u0010>\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b>\u0010)J\u0018\u0010?\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\b?\u0010@J\u0010\u0010C\u001a\u00020\u0013HÀ\u0003¢\u0006\u0004\bA\u0010BJ\u0010\u0010D\u001a\u00020\fHÆ\u0003¢\u0006\u0004\bD\u0010)J\u0018\u0010E\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\bE\u0010@J\u0018\u0010G\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0010HÀ\u0003¢\u0006\u0004\bF\u0010@J,\u0010J\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00000\u0018j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0000`\u0019HÀ\u0003¢\u0006\u0004\bH\u0010IJ\u0010\u0010L\u001a\u00020\fHÀ\u0003¢\u0006\u0004\bK\u0010)J\u0012\u0010O\u001a\u0004\u0018\u00010\u001cHÀ\u0003¢\u0006\u0004\bM\u0010NJ\u0012\u0010P\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bP\u00103J¬\u0002\u0010Q\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\f2\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00102\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\f2\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00102\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00102$\b\u0002\u0010\u001a\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00000\u0018j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0000`\u00192\b\b\u0002\u0010\u001b\u001a\u00020\f2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\bQ\u0010RJ\u0010\u0010S\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\bS\u00103J\u0010\u0010U\u001a\u00020THÖ\u0001¢\u0006\u0004\bU\u0010VJ\u001a\u0010Y\u001a\u00020\f2\b\u0010X\u001a\u0004\u0018\u00010WHÖ\u0003¢\u0006\u0004\bY\u0010ZR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010[\u001a\u0004\b\\\u00103\"\u0004\b]\u0010^R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010[\u001a\u0004\b_\u00103\"\u0004\b`\u0010^R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010[\u001a\u0004\ba\u00103\"\u0004\bb\u0010^R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010[\u001a\u0004\bc\u00103\"\u0004\bd\u0010^R$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010[\u001a\u0004\be\u00103\"\u0004\bf\u0010^R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010[\u001a\u0004\bg\u00103\"\u0004\bh\u0010^R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010[\u001a\u0004\bi\u00103\"\u0004\bj\u0010^R$\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010[\u001a\u0004\bk\u00103\"\u0004\bl\u0010^R$\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010[\u001a\u0004\bm\u00103\"\u0004\bn\u0010^R\u001a\u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010o\u001a\u0004\bp\u0010)R\u001a\u0010\u000e\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010o\u001a\u0004\bq\u0010)R\"\u0010\u000f\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010o\u001a\u0004\b\u000f\u0010)\"\u0004\br\u0010sR*\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010t\u001a\u0004\bu\u0010@\"\u0004\bv\u0010wR\"\u0010\u0014\u001a\u00020\u00138\u0000@\u0000X\u0081\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010x\u001a\u0004\by\u0010B\"\u0004\bz\u0010'R\"\u0010\u0015\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010o\u001a\u0004\b{\u0010)\"\u0004\b|\u0010sR*\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010t\u001a\u0004\b}\u0010@\"\u0004\b~\u0010wR+\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00108\u0000@\u0000X\u0081\u000e¢\u0006\u0013\n\u0004\b\u0017\u0010t\u001a\u0004\b\u007f\u0010@\"\u0005\b\u0080\u0001\u0010wR8\u0010\u001a\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00000\u0018j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0000`\u00198\u0000X\u0081\u0004¢\u0006\u000e\n\u0005\b\u001a\u0010\u0081\u0001\u001a\u0005\b\u0082\u0001\u0010IR$\u0010\u001b\u001a\u00020\f8\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0004\b\u001b\u0010o\u001a\u0005\b\u0083\u0001\u0010)\"\u0005\b\u0084\u0001\u0010sR(\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0000@\u0000X\u0081\u000e¢\u0006\u0016\n\u0005\b\u001d\u0010\u0085\u0001\u001a\u0005\b\u0086\u0001\u0010N\"\u0006\b\u0087\u0001\u0010\u0088\u0001R&\u0010\u001e\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0004\b\u001e\u0010[\u001a\u0005\b\u0089\u0001\u00103\"\u0005\b\u008a\u0001\u0010^¨\u0006\u008b\u0001"}, d2 = {"Lpn/LNd998w;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "seekTitle", "seekDescription", "seekButtonText", "seekImageUrl", "ackTitle", "ackDescription", "ackButtonText", "ackImageUrl", "consentKey", "", "immediatePriority", "ackDisplay", "isGlobalConsent", "", "Lpn/Lx1jI;", "pointers", "Lrn/AAnYcst;", "invocationSource", "frequencyCheck", "consentPrefArray", "consentsToDisplay", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "singleConsentMetaData", "askSMSReadPermission", "Lpn/MY3jR;", "accessibilityText", "screenName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZLjava/util/List;Lrn/AAnYcst;ZLjava/util/List;Ljava/util/List;Ljava/util/HashMap;ZLpn/MY3jR;Ljava/lang/String;)V", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZ)V", "(ZZLjava/util/List;Ljava/lang/String;)V", "()V", "source", "", "setSmsInvocationSource", "(Lrn/AAnYcst;)V", "isValidData$smssdk_release", "()Z", "isValidData", "isValidConsentPrefArray$smssdk_release", "isValidConsentPrefArray", "Landroid/content/Context;", "context", "setGlobalConsentResources$smssdk_release", "(Landroid/content/Context;)V", "setGlobalConsentResources", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "()Ljava/util/List;", "component14$smssdk_release", "()Lrn/AAnYcst;", "component14", "component15", "component16", "component17$smssdk_release", "component17", "component18$smssdk_release", "()Ljava/util/HashMap;", "component18", "component19$smssdk_release", "component19", "component20$smssdk_release", "()Lpn/MY3jR;", "component20", "component21", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZLjava/util/List;Lrn/AAnYcst;ZLjava/util/List;Ljava/util/List;Ljava/util/HashMap;ZLpn/MY3jR;Ljava/lang/String;)Lpn/LNd998w;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getSeekTitle", "setSeekTitle", "(Ljava/lang/String;)V", "getSeekDescription", "setSeekDescription", "getSeekButtonText", "setSeekButtonText", "getSeekImageUrl", "setSeekImageUrl", "getAckTitle", "setAckTitle", "getAckDescription", "setAckDescription", "getAckButtonText", "setAckButtonText", "getAckImageUrl", "setAckImageUrl", "getConsentKey", "setConsentKey", "Z", "getImmediatePriority", "getAckDisplay", "setGlobalConsent", "(Z)V", "Ljava/util/List;", "getPointers", "setPointers", "(Ljava/util/List;)V", "Lrn/AAnYcst;", "getInvocationSource$smssdk_release", "setInvocationSource$smssdk_release", "getFrequencyCheck", "setFrequencyCheck", "getConsentPrefArray", "setConsentPrefArray", "getConsentsToDisplay$smssdk_release", "setConsentsToDisplay$smssdk_release", "Ljava/util/HashMap;", "getSingleConsentMetaData$smssdk_release", "getAskSMSReadPermission$smssdk_release", "setAskSMSReadPermission$smssdk_release", "Lpn/MY3jR;", "getAccessibilityText$smssdk_release", "setAccessibilityText$smssdk_release", "(Lpn/MY3jR;)V", "getScreenName", "setScreenName", "smssdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ConsentMetaData extends IJRPaytmDataModel {

    @SerializedName("accessibilityText")
    private AccessibilityText accessibilityText;

    @SerializedName("ackButtonText")
    private String ackButtonText;

    @SerializedName("ackDescription")
    private String ackDescription;

    @SerializedName("ackDisplay")
    private final boolean ackDisplay;

    @SerializedName("ackImageUrl")
    private String ackImageUrl;

    @SerializedName("ackTitle")
    private String ackTitle;

    @SerializedName("askSMSReadPermission")
    private boolean askSMSReadPermission;

    @SerializedName("consentKey")
    private String consentKey;

    @SerializedName("consentPrefArray")
    private List<String> consentPrefArray;

    @SerializedName("consentsToDisplay")
    private List<String> consentsToDisplay;

    @SerializedName("frequencyCheck")
    @Expose(deserialize = false, serialize = false)
    private boolean frequencyCheck;

    @SerializedName("immediatePriority")
    private final boolean immediatePriority;

    @SerializedName("invocationSource")
    private AAnYcst invocationSource;

    @SerializedName("isGlobalConsent")
    private boolean isGlobalConsent;

    @SerializedName("pointers")
    private List<Lx1jI> pointers;

    @SerializedName("screenName")
    private String screenName;

    @SerializedName("seekButtonText")
    private String seekButtonText;

    @SerializedName("seekDescription")
    private String seekDescription;

    @SerializedName("seekImageUrl")
    private String seekImageUrl;

    @SerializedName("seekTitle")
    private String seekTitle;

    @SerializedName("singleConsentMetaData")
    private final HashMap<String, ConsentMetaData> singleConsentMetaData;

    public /* synthetic */ ConsentMetaData(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, boolean z10, boolean z11, boolean z12, List list, AAnYcst aAnYcst, boolean z13, List list2, List list3, HashMap map, boolean z14, AccessibilityText accessibilityText, String str10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, str7, str8, str9, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? false : z10, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? false : z11, z12, (i10 & 4096) != 0 ? null : list, (i10 & 8192) != 0 ? AAnYcst.DIRECT : aAnYcst, (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? true : z13, (32768 & i10) != 0 ? null : list2, (65536 & i10) != 0 ? null : list3, (131072 & i10) != 0 ? new HashMap(2) : map, (262144 & i10) != 0 ? false : z14, (524288 & i10) != 0 ? null : accessibilityText, (i10 & 1048576) != 0 ? null : str10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ConsentMetaData copy$default(ConsentMetaData consentMetaData, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, boolean z10, boolean z11, boolean z12, List list, AAnYcst aAnYcst, boolean z13, List list2, List list3, HashMap map, boolean z14, AccessibilityText accessibilityText, String str10, int i10, Object obj) {
        String str11;
        AccessibilityText accessibilityText2;
        String str12 = (i10 & 1) != 0 ? consentMetaData.seekTitle : str;
        String str13 = (i10 & 2) != 0 ? consentMetaData.seekDescription : str2;
        String str14 = (i10 & 4) != 0 ? consentMetaData.seekButtonText : str3;
        String str15 = (i10 & 8) != 0 ? consentMetaData.seekImageUrl : str4;
        String str16 = (i10 & 16) != 0 ? consentMetaData.ackTitle : str5;
        String str17 = (i10 & 32) != 0 ? consentMetaData.ackDescription : str6;
        String str18 = (i10 & 64) != 0 ? consentMetaData.ackButtonText : str7;
        String str19 = (i10 & 128) != 0 ? consentMetaData.ackImageUrl : str8;
        String str20 = (i10 & 256) != 0 ? consentMetaData.consentKey : str9;
        boolean z15 = (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? consentMetaData.immediatePriority : z10;
        boolean z16 = (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? consentMetaData.ackDisplay : z11;
        boolean z17 = (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? consentMetaData.isGlobalConsent : z12;
        List list4 = (i10 & 4096) != 0 ? consentMetaData.pointers : list;
        AAnYcst aAnYcst2 = (i10 & 8192) != 0 ? consentMetaData.invocationSource : aAnYcst;
        String str21 = str12;
        boolean z18 = (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? consentMetaData.frequencyCheck : z13;
        List list5 = (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? consentMetaData.consentPrefArray : list2;
        List list6 = (i10 & 65536) != 0 ? consentMetaData.consentsToDisplay : list3;
        HashMap map2 = (i10 & 131072) != 0 ? consentMetaData.singleConsentMetaData : map;
        boolean z19 = (i10 & 262144) != 0 ? consentMetaData.askSMSReadPermission : z14;
        AccessibilityText accessibilityText3 = (i10 & 524288) != 0 ? consentMetaData.accessibilityText : accessibilityText;
        if ((i10 & 1048576) != 0) {
            accessibilityText2 = accessibilityText3;
            str11 = consentMetaData.screenName;
        } else {
            str11 = str10;
            accessibilityText2 = accessibilityText3;
        }
        return consentMetaData.copy(str21, str13, str14, str15, str16, str17, str18, str19, str20, z15, z16, z17, list4, aAnYcst2, z18, list5, list6, map2, z19, accessibilityText2, str11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSeekTitle() {
        return this.seekTitle;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getImmediatePriority() {
        return this.immediatePriority;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getAckDisplay() {
        return this.ackDisplay;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getIsGlobalConsent() {
        return this.isGlobalConsent;
    }

    public final List<Lx1jI> component13() {
        return this.pointers;
    }

    /* JADX INFO: renamed from: component14$smssdk_release, reason: from getter */
    public final AAnYcst getInvocationSource() {
        return this.invocationSource;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final boolean getFrequencyCheck() {
        return this.frequencyCheck;
    }

    public final List<String> component16() {
        return this.consentPrefArray;
    }

    public final List<String> component17$smssdk_release() {
        return this.consentsToDisplay;
    }

    public final HashMap<String, ConsentMetaData> component18$smssdk_release() {
        return this.singleConsentMetaData;
    }

    /* JADX INFO: renamed from: component19$smssdk_release, reason: from getter */
    public final boolean getAskSMSReadPermission() {
        return this.askSMSReadPermission;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSeekDescription() {
        return this.seekDescription;
    }

    /* JADX INFO: renamed from: component20$smssdk_release, reason: from getter */
    public final AccessibilityText getAccessibilityText() {
        return this.accessibilityText;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getScreenName() {
        return this.screenName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSeekButtonText() {
        return this.seekButtonText;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSeekImageUrl() {
        return this.seekImageUrl;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAckTitle() {
        return this.ackTitle;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getAckDescription() {
        return this.ackDescription;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getAckButtonText() {
        return this.ackButtonText;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getAckImageUrl() {
        return this.ackImageUrl;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getConsentKey() {
        return this.consentKey;
    }

    public final ConsentMetaData copy(String seekTitle, String seekDescription, String seekButtonText, String seekImageUrl, String ackTitle, String ackDescription, String ackButtonText, String ackImageUrl, String consentKey, boolean immediatePriority, boolean ackDisplay, boolean isGlobalConsent, List<Lx1jI> pointers, AAnYcst invocationSource, boolean frequencyCheck, List<String> consentPrefArray, List<String> consentsToDisplay, HashMap<String, ConsentMetaData> singleConsentMetaData, boolean askSMSReadPermission, AccessibilityText accessibilityText, String screenName) {
        Intrinsics.checkNotNullParameter(invocationSource, "invocationSource");
        Intrinsics.checkNotNullParameter(singleConsentMetaData, "singleConsentMetaData");
        return new ConsentMetaData(seekTitle, seekDescription, seekButtonText, seekImageUrl, ackTitle, ackDescription, ackButtonText, ackImageUrl, consentKey, immediatePriority, ackDisplay, isGlobalConsent, pointers, invocationSource, frequencyCheck, consentPrefArray, consentsToDisplay, singleConsentMetaData, askSMSReadPermission, accessibilityText, screenName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConsentMetaData)) {
            return false;
        }
        ConsentMetaData consentMetaData = (ConsentMetaData) other;
        return Intrinsics.areEqual(this.seekTitle, consentMetaData.seekTitle) && Intrinsics.areEqual(this.seekDescription, consentMetaData.seekDescription) && Intrinsics.areEqual(this.seekButtonText, consentMetaData.seekButtonText) && Intrinsics.areEqual(this.seekImageUrl, consentMetaData.seekImageUrl) && Intrinsics.areEqual(this.ackTitle, consentMetaData.ackTitle) && Intrinsics.areEqual(this.ackDescription, consentMetaData.ackDescription) && Intrinsics.areEqual(this.ackButtonText, consentMetaData.ackButtonText) && Intrinsics.areEqual(this.ackImageUrl, consentMetaData.ackImageUrl) && Intrinsics.areEqual(this.consentKey, consentMetaData.consentKey) && this.immediatePriority == consentMetaData.immediatePriority && this.ackDisplay == consentMetaData.ackDisplay && this.isGlobalConsent == consentMetaData.isGlobalConsent && Intrinsics.areEqual(this.pointers, consentMetaData.pointers) && this.invocationSource == consentMetaData.invocationSource && this.frequencyCheck == consentMetaData.frequencyCheck && Intrinsics.areEqual(this.consentPrefArray, consentMetaData.consentPrefArray) && Intrinsics.areEqual(this.consentsToDisplay, consentMetaData.consentsToDisplay) && Intrinsics.areEqual(this.singleConsentMetaData, consentMetaData.singleConsentMetaData) && this.askSMSReadPermission == consentMetaData.askSMSReadPermission && Intrinsics.areEqual(this.accessibilityText, consentMetaData.accessibilityText) && Intrinsics.areEqual(this.screenName, consentMetaData.screenName);
    }

    public final AccessibilityText getAccessibilityText$smssdk_release() {
        return this.accessibilityText;
    }

    public final String getAckButtonText() {
        return this.ackButtonText;
    }

    public final String getAckDescription() {
        return this.ackDescription;
    }

    public final boolean getAckDisplay() {
        return this.ackDisplay;
    }

    public final String getAckImageUrl() {
        return this.ackImageUrl;
    }

    public final String getAckTitle() {
        return this.ackTitle;
    }

    public final boolean getAskSMSReadPermission$smssdk_release() {
        return this.askSMSReadPermission;
    }

    public final String getConsentKey() {
        return this.consentKey;
    }

    public final List<String> getConsentPrefArray() {
        return this.consentPrefArray;
    }

    public final List<String> getConsentsToDisplay$smssdk_release() {
        return this.consentsToDisplay;
    }

    public final boolean getFrequencyCheck() {
        return this.frequencyCheck;
    }

    public final boolean getImmediatePriority() {
        return this.immediatePriority;
    }

    public final AAnYcst getInvocationSource$smssdk_release() {
        return this.invocationSource;
    }

    public final List<Lx1jI> getPointers() {
        return this.pointers;
    }

    public final String getScreenName() {
        return this.screenName;
    }

    public final String getSeekButtonText() {
        return this.seekButtonText;
    }

    public final String getSeekDescription() {
        return this.seekDescription;
    }

    public final String getSeekImageUrl() {
        return this.seekImageUrl;
    }

    public final String getSeekTitle() {
        return this.seekTitle;
    }

    public final HashMap<String, ConsentMetaData> getSingleConsentMetaData$smssdk_release() {
        return this.singleConsentMetaData;
    }

    public int hashCode() {
        String str = this.seekTitle;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.seekDescription;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.seekButtonText;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.seekImageUrl;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.ackTitle;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.ackDescription;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.ackButtonText;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.ackImageUrl;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.consentKey;
        int iHashCode9 = (((((((iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31) + Boolean.hashCode(this.immediatePriority)) * 31) + Boolean.hashCode(this.ackDisplay)) * 31) + Boolean.hashCode(this.isGlobalConsent)) * 31;
        List<Lx1jI> list = this.pointers;
        int iHashCode10 = (((((iHashCode9 + (list == null ? 0 : list.hashCode())) * 31) + this.invocationSource.hashCode()) * 31) + Boolean.hashCode(this.frequencyCheck)) * 31;
        List<String> list2 = this.consentPrefArray;
        int iHashCode11 = (iHashCode10 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.consentsToDisplay;
        int iHashCode12 = (((((iHashCode11 + (list3 == null ? 0 : list3.hashCode())) * 31) + this.singleConsentMetaData.hashCode()) * 31) + Boolean.hashCode(this.askSMSReadPermission)) * 31;
        AccessibilityText accessibilityText = this.accessibilityText;
        int iHashCode13 = (iHashCode12 + (accessibilityText == null ? 0 : accessibilityText.hashCode())) * 31;
        String str10 = this.screenName;
        return iHashCode13 + (str10 != null ? str10.hashCode() : 0);
    }

    public final boolean isGlobalConsent() {
        return this.isGlobalConsent;
    }

    public final boolean isValidConsentPrefArray$smssdk_release() {
        List<String> list = this.consentPrefArray;
        if (list == null) {
            return true;
        }
        Iterator<T> it2 = list.iterator();
        while (it2.hasNext()) {
            if (!GU39Hcg.eszJ2B0a.contains((String) it2.next())) {
                return false;
            }
        }
        return true;
    }

    public final boolean isValidData$smssdk_release() {
        ArrayList<String> arrayListArrayListOf = CollectionsKt.arrayListOf(this.seekTitle, this.seekDescription, this.seekButtonText, this.seekImageUrl, this.consentKey);
        if (this.ackDisplay) {
            arrayListArrayListOf.add(this.ackTitle);
            arrayListArrayListOf.add(this.ackDescription);
            arrayListArrayListOf.add(this.ackButtonText);
            arrayListArrayListOf.add(this.ackImageUrl);
        }
        boolean z10 = false;
        if (arrayListArrayListOf == null || !arrayListArrayListOf.isEmpty()) {
            for (String str : arrayListArrayListOf) {
                if (str == null || str.length() == 0) {
                    z10 = true;
                    break;
                }
            }
        }
        return !z10;
    }

    public final void setAccessibilityText$smssdk_release(AccessibilityText accessibilityText) {
        this.accessibilityText = accessibilityText;
    }

    public final void setAckButtonText(String str) {
        this.ackButtonText = str;
    }

    public final void setAckDescription(String str) {
        this.ackDescription = str;
    }

    public final void setAckImageUrl(String str) {
        this.ackImageUrl = str;
    }

    public final void setAckTitle(String str) {
        this.ackTitle = str;
    }

    public final void setAskSMSReadPermission$smssdk_release(boolean z10) {
        this.askSMSReadPermission = z10;
    }

    public final void setConsentKey(String str) {
        this.consentKey = str;
    }

    public final void setConsentPrefArray(List<String> list) {
        this.consentPrefArray = list;
    }

    public final void setConsentsToDisplay$smssdk_release(List<String> list) {
        this.consentsToDisplay = list;
    }

    public final void setFrequencyCheck(boolean z10) {
        this.frequencyCheck = z10;
    }

    public final void setGlobalConsent(boolean z10) {
        this.isGlobalConsent = z10;
    }

    public final void setGlobalConsentResources$smssdk_release(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.seekTitle = context.getResources().getString(XbU7b.globalcombined_pre_consent_title);
        this.seekDescription = context.getResources().getString(XbU7b.globalcombined_pre_consent_footer);
        this.seekButtonText = context.getResources().getString(XbU7b.globalcombined_pre_consent_cta_text);
        this.seekImageUrl = "https://cdn3.iconfinder.com/data/icons/e-commerce-pt-1/96/credit_card_success_done-512.png";
        this.ackTitle = context.getResources().getString(XbU7b.global_post_consent_title);
        this.ackDescription = context.getResources().getString(XbU7b.global_post_consent_body);
        this.ackButtonText = context.getResources().getString(XbU7b.globalsms_post_consent_cta_text);
        this.ackImageUrl = "https://cdn3.iconfinder.com/data/icons/e-commerce-pt-1/96/credit_card_success_done-512.png";
        this.consentKey = "ocl.permission.universal.sms_read_consent";
        int i10 = RFQ3AA8.ic_ptr_sms;
        String string = context.getResources().getString(XbU7b.globalcombined_pre_consent_body_pointer1);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        Lx1jI lx1jI = new Lx1jI(i10, string);
        int i11 = RFQ3AA8.ic_ptr_whatsapp;
        String string2 = context.getResources().getString(XbU7b.globalcombined_pre_consent_body_pointer2);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        this.pointers = CollectionsKt.listOf((Object[]) new Lx1jI[]{lx1jI, new Lx1jI(i11, string2)});
        String string3 = context.getResources().getString(XbU7b.combined_talkback_heading);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        String string4 = context.getResources().getString(XbU7b.combined_talkback_body);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        String string5 = context.getResources().getString(XbU7b.combined_talkback_cancel_button);
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        Resources resources = context.getResources();
        int i12 = XbU7b.single_wa_talkback_post_consent_body;
        String string6 = resources.getString(i12);
        Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
        this.accessibilityText = new AccessibilityText(string3, string4, string5, string6);
        ConsentMetaData consentMetaData = new ConsentMetaData();
        consentMetaData.seekTitle = context.getResources().getString(XbU7b.globalsms_pre_consent_title);
        consentMetaData.seekDescription = context.getResources().getString(XbU7b.globalsms_pre_consent_footer);
        consentMetaData.seekButtonText = context.getResources().getString(XbU7b.globalsms_pre_consent_cta_text);
        int i13 = RFQ3AA8.ic_ptr_bill_reminder;
        String string7 = context.getResources().getString(XbU7b.globalsms_pre_consent_body_pointer1);
        Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
        Lx1jI lx1jI2 = new Lx1jI(i13, string7);
        int i14 = RFQ3AA8.ic_ptr_security;
        String string8 = context.getResources().getString(XbU7b.globalsms_pre_consent_body_pointer2);
        Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
        Lx1jI lx1jI3 = new Lx1jI(i14, string8);
        int i15 = RFQ3AA8.ic_ptr_no_personal_sms;
        String string9 = context.getResources().getString(XbU7b.globalsms_pre_consent_body_pointer3);
        Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
        Lx1jI lx1jI4 = new Lx1jI(i15, string9);
        int i16 = RFQ3AA8.ic_ptr_alert;
        String string10 = context.getResources().getString(XbU7b.globalsms_pre_consent_body_pointer4);
        Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
        consentMetaData.pointers = CollectionsKt.listOf((Object[]) new Lx1jI[]{lx1jI2, lx1jI3, lx1jI4, new Lx1jI(i16, string10)});
        consentMetaData.seekImageUrl = "single_consent_sms.zip";
        String string11 = context.getResources().getString(XbU7b.single_sms_talkback_heading);
        Intrinsics.checkNotNullExpressionValue(string11, "getString(...)");
        String string12 = context.getResources().getString(XbU7b.single_sms_talkback_body);
        Intrinsics.checkNotNullExpressionValue(string12, "getString(...)");
        String string13 = context.getResources().getString(XbU7b.single_sms_talkback_cancel_button);
        Intrinsics.checkNotNullExpressionValue(string13, "getString(...)");
        String string14 = context.getResources().getString(i12);
        Intrinsics.checkNotNullExpressionValue(string14, "getString(...)");
        consentMetaData.accessibilityText = new AccessibilityText(string11, string12, string13, string14);
        this.singleConsentMetaData.put("ocl.permission.universal.sms_read_consent", consentMetaData);
        ConsentMetaData consentMetaData2 = new ConsentMetaData();
        consentMetaData2.seekTitle = context.getResources().getString(XbU7b.globalwhatsapp_pre_consent_title);
        consentMetaData2.seekDescription = context.getResources().getString(XbU7b.globalwhatsapp_pre_consent_footer);
        consentMetaData2.seekButtonText = context.getResources().getString(XbU7b.globalwhatsapp_pre_consent_cta_text);
        String string15 = context.getResources().getString(XbU7b.globalwhatsapp_pre_consent_body_pointer1);
        Intrinsics.checkNotNullExpressionValue(string15, "getString(...)");
        Lx1jI lx1jI5 = new Lx1jI(i13, string15);
        String string16 = context.getResources().getString(XbU7b.globalwhatsapp_pre_consent_body_pointer2);
        Intrinsics.checkNotNullExpressionValue(string16, "getString(...)");
        Lx1jI lx1jI6 = new Lx1jI(i14, string16);
        int i17 = RFQ3AA8.ic_ptr_transaction;
        String string17 = context.getResources().getString(XbU7b.globalwhatsapp_pre_consent_body_pointer3);
        Intrinsics.checkNotNullExpressionValue(string17, "getString(...)");
        Lx1jI lx1jI7 = new Lx1jI(i17, string17);
        int i18 = RFQ3AA8.ic_ptr_offers;
        String string18 = context.getResources().getString(XbU7b.globalwhatsapp_pre_consent_body_pointer4);
        Intrinsics.checkNotNullExpressionValue(string18, "getString(...)");
        consentMetaData2.pointers = CollectionsKt.listOf((Object[]) new Lx1jI[]{lx1jI5, lx1jI6, lx1jI7, new Lx1jI(i18, string18)});
        consentMetaData2.seekImageUrl = "single_consent_whatsapp.zip";
        String string19 = context.getResources().getString(XbU7b.single_wa_talkback_heading);
        Intrinsics.checkNotNullExpressionValue(string19, "getString(...)");
        String string20 = context.getResources().getString(XbU7b.single_wa_talkback_body);
        Intrinsics.checkNotNullExpressionValue(string20, "getString(...)");
        String string21 = context.getResources().getString(XbU7b.single_wa_talkback_cancel_button);
        Intrinsics.checkNotNullExpressionValue(string21, "getString(...)");
        String string22 = context.getResources().getString(i12);
        Intrinsics.checkNotNullExpressionValue(string22, "getString(...)");
        consentMetaData2.accessibilityText = new AccessibilityText(string19, string20, string21, string22);
        this.singleConsentMetaData.put("ocl.permission.universal.whatsapp_consent", consentMetaData2);
    }

    public final void setInvocationSource$smssdk_release(AAnYcst aAnYcst) {
        Intrinsics.checkNotNullParameter(aAnYcst, "<set-?>");
        this.invocationSource = aAnYcst;
    }

    public final void setPointers(List<Lx1jI> list) {
        this.pointers = list;
    }

    public final void setScreenName(String str) {
        this.screenName = str;
    }

    public final void setSeekButtonText(String str) {
        this.seekButtonText = str;
    }

    public final void setSeekDescription(String str) {
        this.seekDescription = str;
    }

    public final void setSeekImageUrl(String str) {
        this.seekImageUrl = str;
    }

    public final void setSeekTitle(String str) {
        this.seekTitle = str;
    }

    public final void setSmsInvocationSource(AAnYcst source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.invocationSource = source;
        if (source == AAnYcst.DEEPLINK) {
            this.frequencyCheck = false;
        }
    }

    public String toString() {
        return "ConsentMetaData(seekTitle=" + this.seekTitle + ", seekDescription=" + this.seekDescription + ", seekButtonText=" + this.seekButtonText + ", seekImageUrl=" + this.seekImageUrl + ", ackTitle=" + this.ackTitle + ", ackDescription=" + this.ackDescription + ", ackButtonText=" + this.ackButtonText + ", ackImageUrl=" + this.ackImageUrl + ", consentKey=" + this.consentKey + ", immediatePriority=" + this.immediatePriority + ", ackDisplay=" + this.ackDisplay + ", isGlobalConsent=" + this.isGlobalConsent + ", pointers=" + this.pointers + ", invocationSource=" + this.invocationSource + ", frequencyCheck=" + this.frequencyCheck + ", consentPrefArray=" + this.consentPrefArray + ", consentsToDisplay=" + this.consentsToDisplay + ", singleConsentMetaData=" + this.singleConsentMetaData + ", askSMSReadPermission=" + this.askSMSReadPermission + ", accessibilityText=" + this.accessibilityText + ", screenName=" + this.screenName + ")";
    }

    public ConsentMetaData(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, boolean z10, boolean z11, boolean z12, List<Lx1jI> list, AAnYcst invocationSource, boolean z13, List<String> list2, List<String> list3, HashMap<String, ConsentMetaData> singleConsentMetaData, boolean z14, AccessibilityText accessibilityText, String str10) {
        Intrinsics.checkNotNullParameter(invocationSource, "invocationSource");
        Intrinsics.checkNotNullParameter(singleConsentMetaData, "singleConsentMetaData");
        this.seekTitle = str;
        this.seekDescription = str2;
        this.seekButtonText = str3;
        this.seekImageUrl = str4;
        this.ackTitle = str5;
        this.ackDescription = str6;
        this.ackButtonText = str7;
        this.ackImageUrl = str8;
        this.consentKey = str9;
        this.immediatePriority = z10;
        this.ackDisplay = z11;
        this.isGlobalConsent = z12;
        this.pointers = list;
        this.invocationSource = invocationSource;
        this.frequencyCheck = z13;
        this.consentPrefArray = list2;
        this.consentsToDisplay = list3;
        this.singleConsentMetaData = singleConsentMetaData;
        this.askSMSReadPermission = z14;
        this.accessibilityText = accessibilityText;
        this.screenName = str10;
    }

    public /* synthetic */ ConsentMetaData(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, boolean z10, boolean z11, boolean z12, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? null : str7, (i10 & 128) != 0 ? null : str8, (i10 & 256) != 0 ? null : str9, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? false : z10, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? false : z11, z12);
    }

    public ConsentMetaData(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, boolean z10, boolean z11, boolean z12) {
        this(str, str2, str3, str4, str5, str6, str7, str8, str9, z10, z11, z12, null, null, false, null, null, null, false, null, null, 2088960, null);
    }

    public /* synthetic */ ConsentMetaData(boolean z10, boolean z11, List list, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10, z11, (i10 & 4) != 0 ? null : list, (i10 & 8) != 0 ? null : str);
    }

    public ConsentMetaData(boolean z10, boolean z11, List<String> list, String str) {
        this(null, null, null, null, null, null, null, null, null, z10, true, z11, null, null, false, list, null, null, false, null, str, 1007616, null);
    }

    public ConsentMetaData() {
        this(false, false, null, null, 12, null);
    }
}
