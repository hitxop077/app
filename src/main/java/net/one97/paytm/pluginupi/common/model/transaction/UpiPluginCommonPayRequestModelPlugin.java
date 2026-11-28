package net.one97.paytm.pluginupi.common.model.transaction;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.wallet.CJRQRScanResultModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.nativesdk.transcation.PayUtility;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\bD\n\u0002\u0010\u0000\n\u0002\bv\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B¡\u0005\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u00120\b\u0002\u0010\u001a\u001a*\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0018j\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u0001`\u0019\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u00101\u001a\u0004\u0018\u000100\u0012\n\b\u0002\u00103\u001a\u0004\u0018\u000102\u0012\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u00105\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u00106\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u00107\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u00108\u001a\u00020\u0014\u0012\n\b\u0002\u00109\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010:\u001a\u00020\u0014\u0012\n\b\u0002\u0010;\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010<\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010=\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010>\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b?\u0010@J\u001d\u0010F\u001a\u00020E2\u0006\u0010B\u001a\u00020A2\u0006\u0010D\u001a\u00020C¢\u0006\u0004\bF\u0010GJ\r\u0010H\u001a\u00020C¢\u0006\u0004\bH\u0010IJ\u0012\u0010J\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\bJ\u0010KJ\u0012\u0010L\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\bL\u0010KJ\u0012\u0010M\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\bM\u0010KJ\u0012\u0010N\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\bN\u0010KJ\u0012\u0010O\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\bO\u0010KJ\u0012\u0010P\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\bP\u0010KJ\u0012\u0010Q\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\bQ\u0010KJ\u0012\u0010R\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\bR\u0010KJ\u0012\u0010S\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\bS\u0010KJ\u0012\u0010T\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\bT\u0010KJ\u0012\u0010U\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\bU\u0010VJ\u0012\u0010W\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\bW\u0010KJ\u0012\u0010X\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\bX\u0010KJ\u0012\u0010Y\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\bY\u0010KJ\u0012\u0010Z\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\bZ\u0010KJ\u0010\u0010[\u001a\u00020\u0014HÆ\u0003¢\u0006\u0004\b[\u0010\\J\u0012\u0010]\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b]\u0010KJ\u0012\u0010^\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b^\u0010KJ8\u0010_\u001a*\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0018j\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u0001`\u0019HÆ\u0003¢\u0006\u0004\b_\u0010`J\u0012\u0010a\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\ba\u0010KJ\u0012\u0010b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\bb\u0010KJ\u0012\u0010c\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\bc\u0010KJ\u0012\u0010d\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\bd\u0010KJ\u0012\u0010e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\be\u0010KJ\u0012\u0010f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\bf\u0010KJ\u0012\u0010g\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\bg\u0010KJ\u0012\u0010h\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\bh\u0010KJ\u0012\u0010i\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\bi\u0010KJ\u0012\u0010j\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0004\bj\u0010kJ\u0012\u0010l\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\bl\u0010KJ\u0012\u0010m\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\bm\u0010KJ\u0012\u0010n\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\bn\u0010KJ\u0012\u0010o\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\bo\u0010KJ\u0012\u0010p\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\bp\u0010KJ\u0012\u0010q\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\bq\u0010KJ\u0012\u0010r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\br\u0010KJ\u0012\u0010s\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\bs\u0010KJ\u0012\u0010t\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\bt\u0010KJ\u0012\u0010u\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0004\bu\u0010kJ\u0012\u0010v\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\bv\u0010KJ\u0012\u0010w\u001a\u0004\u0018\u000100HÆ\u0003¢\u0006\u0004\bw\u0010xJ\u0012\u0010y\u001a\u0004\u0018\u000102HÆ\u0003¢\u0006\u0004\by\u0010zJ\u0012\u0010{\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0004\b{\u0010kJ\u0012\u0010|\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b|\u0010KJ\u0012\u0010}\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0004\b}\u0010kJ\u0012\u0010~\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b~\u0010KJ\u0010\u0010\u007f\u001a\u00020\u0014HÆ\u0003¢\u0006\u0004\b\u007f\u0010\\J\u0014\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0005\b\u0080\u0001\u0010KJ\u0012\u0010\u0081\u0001\u001a\u00020\u0014HÆ\u0003¢\u0006\u0005\b\u0081\u0001\u0010\\J\u0014\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0005\b\u0082\u0001\u0010KJ\u0014\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0005\b\u0083\u0001\u0010KJ\u0014\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0005\b\u0084\u0001\u0010KJ\u0014\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0005\b\u0085\u0001\u0010KJ¯\u0005\u0010\u0086\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00142\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u000320\b\u0002\u0010\u001a\u001a*\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0018j\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u0001`\u00192\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u00101\u001a\u0004\u0018\u0001002\n\b\u0002\u00103\u001a\u0004\u0018\u0001022\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u00105\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u00106\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u00107\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u00108\u001a\u00020\u00142\n\b\u0002\u00109\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010:\u001a\u00020\u00142\n\b\u0002\u0010;\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010<\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010=\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J\u0012\u0010\u0088\u0001\u001a\u00020\u0003HÖ\u0001¢\u0006\u0005\b\u0088\u0001\u0010KJ\u0012\u0010\u0089\u0001\u001a\u00020CHÖ\u0001¢\u0006\u0005\b\u0089\u0001\u0010IJ\u001f\u0010\u008c\u0001\u001a\u00020\u00142\n\u0010\u008b\u0001\u001a\u0005\u0018\u00010\u008a\u0001HÖ\u0003¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001R(\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u0004\u0010\u008e\u0001\u001a\u0005\b\u008f\u0001\u0010K\"\u0006\b\u0090\u0001\u0010\u0091\u0001R(\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u0005\u0010\u008e\u0001\u001a\u0005\b\u0092\u0001\u0010K\"\u0006\b\u0093\u0001\u0010\u0091\u0001R(\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u0006\u0010\u008e\u0001\u001a\u0005\b\u0094\u0001\u0010K\"\u0006\b\u0095\u0001\u0010\u0091\u0001R(\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u0007\u0010\u008e\u0001\u001a\u0005\b\u0096\u0001\u0010K\"\u0006\b\u0097\u0001\u0010\u0091\u0001R(\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\b\u0010\u008e\u0001\u001a\u0005\b\u0098\u0001\u0010K\"\u0006\b\u0099\u0001\u0010\u0091\u0001R(\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\t\u0010\u008e\u0001\u001a\u0005\b\u009a\u0001\u0010K\"\u0006\b\u009b\u0001\u0010\u0091\u0001R(\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\n\u0010\u008e\u0001\u001a\u0005\b\u009c\u0001\u0010K\"\u0006\b\u009d\u0001\u0010\u0091\u0001R(\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u000b\u0010\u008e\u0001\u001a\u0005\b\u009e\u0001\u0010K\"\u0006\b\u009f\u0001\u0010\u0091\u0001R(\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\f\u0010\u008e\u0001\u001a\u0005\b \u0001\u0010K\"\u0006\b¡\u0001\u0010\u0091\u0001R(\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\r\u0010\u008e\u0001\u001a\u0005\b¢\u0001\u0010K\"\u0006\b£\u0001\u0010\u0091\u0001R(\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u000f\u0010¤\u0001\u001a\u0005\b¥\u0001\u0010V\"\u0006\b¦\u0001\u0010§\u0001R(\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u0010\u0010\u008e\u0001\u001a\u0005\b¨\u0001\u0010K\"\u0006\b©\u0001\u0010\u0091\u0001R(\u0010\u0011\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u0011\u0010\u008e\u0001\u001a\u0005\bª\u0001\u0010K\"\u0006\b«\u0001\u0010\u0091\u0001R(\u0010\u0012\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u0012\u0010\u008e\u0001\u001a\u0005\b¬\u0001\u0010K\"\u0006\b\u00ad\u0001\u0010\u0091\u0001R(\u0010\u0013\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u0013\u0010\u008e\u0001\u001a\u0005\b®\u0001\u0010K\"\u0006\b¯\u0001\u0010\u0091\u0001R%\u0010\u0015\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0015\u0010°\u0001\u001a\u0004\b\u0015\u0010\\\"\u0006\b±\u0001\u0010²\u0001R(\u0010\u0016\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u0016\u0010\u008e\u0001\u001a\u0005\b³\u0001\u0010K\"\u0006\b´\u0001\u0010\u0091\u0001R(\u0010\u0017\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u0017\u0010\u008e\u0001\u001a\u0005\bµ\u0001\u0010K\"\u0006\b¶\u0001\u0010\u0091\u0001RN\u0010\u001a\u001a*\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0018j\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u0001`\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u001a\u0010·\u0001\u001a\u0005\b¸\u0001\u0010`\"\u0006\b¹\u0001\u0010º\u0001R(\u0010\u001b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u001b\u0010\u008e\u0001\u001a\u0005\b»\u0001\u0010K\"\u0006\b¼\u0001\u0010\u0091\u0001R(\u0010\u001c\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u001c\u0010\u008e\u0001\u001a\u0005\b½\u0001\u0010K\"\u0006\b¾\u0001\u0010\u0091\u0001R(\u0010\u001d\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u001d\u0010\u008e\u0001\u001a\u0005\b¿\u0001\u0010K\"\u0006\bÀ\u0001\u0010\u0091\u0001R(\u0010\u001e\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u001e\u0010\u008e\u0001\u001a\u0005\bÁ\u0001\u0010K\"\u0006\bÂ\u0001\u0010\u0091\u0001R(\u0010\u001f\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u001f\u0010\u008e\u0001\u001a\u0005\bÃ\u0001\u0010K\"\u0006\bÄ\u0001\u0010\u0091\u0001R(\u0010 \u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b \u0010\u008e\u0001\u001a\u0005\bÅ\u0001\u0010K\"\u0006\bÆ\u0001\u0010\u0091\u0001R(\u0010!\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b!\u0010\u008e\u0001\u001a\u0005\bÇ\u0001\u0010K\"\u0006\bÈ\u0001\u0010\u0091\u0001R(\u0010\"\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\"\u0010\u008e\u0001\u001a\u0005\bÉ\u0001\u0010K\"\u0006\bÊ\u0001\u0010\u0091\u0001R(\u0010#\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b#\u0010\u008e\u0001\u001a\u0005\bË\u0001\u0010K\"\u0006\bÌ\u0001\u0010\u0091\u0001R'\u0010$\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b$\u0010Í\u0001\u001a\u0004\b$\u0010k\"\u0006\bÎ\u0001\u0010Ï\u0001R(\u0010%\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b%\u0010\u008e\u0001\u001a\u0005\bÐ\u0001\u0010K\"\u0006\bÑ\u0001\u0010\u0091\u0001R(\u0010&\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b&\u0010\u008e\u0001\u001a\u0005\bÒ\u0001\u0010K\"\u0006\bÓ\u0001\u0010\u0091\u0001R(\u0010'\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b'\u0010\u008e\u0001\u001a\u0005\bÔ\u0001\u0010K\"\u0006\bÕ\u0001\u0010\u0091\u0001R(\u0010(\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b(\u0010\u008e\u0001\u001a\u0005\bÖ\u0001\u0010K\"\u0006\b×\u0001\u0010\u0091\u0001R(\u0010)\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b)\u0010\u008e\u0001\u001a\u0005\bØ\u0001\u0010K\"\u0006\bÙ\u0001\u0010\u0091\u0001R(\u0010*\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b*\u0010\u008e\u0001\u001a\u0005\bÚ\u0001\u0010K\"\u0006\bÛ\u0001\u0010\u0091\u0001R(\u0010+\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b+\u0010\u008e\u0001\u001a\u0005\bÜ\u0001\u0010K\"\u0006\bÝ\u0001\u0010\u0091\u0001R(\u0010,\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b,\u0010\u008e\u0001\u001a\u0005\bÞ\u0001\u0010K\"\u0006\bß\u0001\u0010\u0091\u0001R(\u0010-\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b-\u0010\u008e\u0001\u001a\u0005\bà\u0001\u0010K\"\u0006\bá\u0001\u0010\u0091\u0001R'\u0010.\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b.\u0010Í\u0001\u001a\u0004\b.\u0010k\"\u0006\bâ\u0001\u0010Ï\u0001R(\u0010/\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b/\u0010\u008e\u0001\u001a\u0005\bã\u0001\u0010K\"\u0006\bä\u0001\u0010\u0091\u0001R(\u00101\u001a\u0004\u0018\u0001008\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b1\u0010å\u0001\u001a\u0005\bæ\u0001\u0010x\"\u0006\bç\u0001\u0010è\u0001R(\u00103\u001a\u0004\u0018\u0001028\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b3\u0010é\u0001\u001a\u0005\bê\u0001\u0010z\"\u0006\bë\u0001\u0010ì\u0001R'\u00104\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b4\u0010Í\u0001\u001a\u0004\b4\u0010k\"\u0006\bí\u0001\u0010Ï\u0001R(\u00105\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b5\u0010\u008e\u0001\u001a\u0005\bî\u0001\u0010K\"\u0006\bï\u0001\u0010\u0091\u0001R(\u00106\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b6\u0010Í\u0001\u001a\u0005\bð\u0001\u0010k\"\u0006\bñ\u0001\u0010Ï\u0001R(\u00107\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b7\u0010\u008e\u0001\u001a\u0005\bò\u0001\u0010K\"\u0006\bó\u0001\u0010\u0091\u0001R%\u00108\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b8\u0010°\u0001\u001a\u0004\b8\u0010\\\"\u0006\bô\u0001\u0010²\u0001R(\u00109\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b9\u0010\u008e\u0001\u001a\u0005\bõ\u0001\u0010K\"\u0006\bö\u0001\u0010\u0091\u0001R%\u0010:\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b:\u0010°\u0001\u001a\u0004\b:\u0010\\\"\u0006\b÷\u0001\u0010²\u0001R(\u0010;\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b;\u0010\u008e\u0001\u001a\u0005\bø\u0001\u0010K\"\u0006\bù\u0001\u0010\u0091\u0001R(\u0010<\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b<\u0010\u008e\u0001\u001a\u0005\bú\u0001\u0010K\"\u0006\bû\u0001\u0010\u0091\u0001R(\u0010=\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b=\u0010\u008e\u0001\u001a\u0005\bü\u0001\u0010K\"\u0006\bý\u0001\u0010\u0091\u0001R(\u0010>\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b>\u0010\u008e\u0001\u001a\u0005\bþ\u0001\u0010K\"\u0006\bÿ\u0001\u0010\u0091\u0001¨\u0006\u0080\u0002"}, d2 = {"Lnet/one97/paytm/pluginupi/common/model/transaction/UpiPluginCommonPayRequestModelPlugin;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "Landroid/os/Parcelable;", "", "mTxnId", "payerAccRefId", "mPin", "bioCred", "payeeVa", "payerVa", "mAmount", "mNote", "payeeName", "mcc", "Lnet/one97/paytm/pluginupi/common/model/transaction/GMtmhHQ;", "commonPayParams", "mobNoForCommonPay", "refId", "refUrl", "minAmountDeeplink", "", "isFromDeeplink", "apiTag", "screenName", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "extendedInfo", "umn", "cmId", "txnType", "payMode", "payerMobileNo", PayUtility.LRN, "payeeMobileNo", CJRQRScanResultModel.KEY_PAYEE_TYPE, "arqc", "isSecurityShieldAcquired", "lastSecurityShieldUpdateTime", "initiationMode", "data", "globalAddressType", PayUtility.CURRENCY, "themeId", "refPayeeVpa", "riskDeviceId", "receiverType", "isIntentRetryFlow", "txnSubType", "Lnet/one97/paytm/pluginupi/common/model/transaction/UpiPluginInternationalTxnReqDetails;", "intlTxnReqDetails", "Lnet/one97/paytm/pluginupi/common/model/transaction/Qq2TyU2J;", "invoiceDetails", "isSelfTransfer", "payeeAccRefId", "onusMerchant", "pspName", "isPaytmMerchant", "originalLiteBalance", "isMandateAFA", "purpose", "mid", "payerName", "delegationType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/pluginupi/common/model/transaction/GMtmhHQ;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/util/HashMap;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Lnet/one97/paytm/pluginupi/common/model/transaction/UpiPluginInternationalTxnReqDetails;Lnet/one97/paytm/pluginupi/common/model/transaction/Qq2TyU2J;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "()Lnet/one97/paytm/pluginupi/common/model/transaction/GMtmhHQ;", "component12", "component13", "component14", "component15", "component16", "()Z", "component17", "component18", "component19", "()Ljava/util/HashMap;", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "()Ljava/lang/Boolean;", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "component37", "component38", "component39", "component40", "component41", "()Lnet/one97/paytm/pluginupi/common/model/transaction/UpiPluginInternationalTxnReqDetails;", "component42", "()Lnet/one97/paytm/pluginupi/common/model/transaction/Qq2TyU2J;", "component43", "component44", "component45", "component46", "component47", "component48", "component49", "component50", "component51", "component52", "component53", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/pluginupi/common/model/transaction/GMtmhHQ;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/util/HashMap;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Lnet/one97/paytm/pluginupi/common/model/transaction/UpiPluginInternationalTxnReqDetails;Lnet/one97/paytm/pluginupi/common/model/transaction/Qq2TyU2J;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lnet/one97/paytm/pluginupi/common/model/transaction/UpiPluginCommonPayRequestModelPlugin;", "toString", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getMTxnId", "setMTxnId", "(Ljava/lang/String;)V", "getPayerAccRefId", "setPayerAccRefId", "getMPin", "setMPin", "getBioCred", "setBioCred", "getPayeeVa", "setPayeeVa", "getPayerVa", "setPayerVa", "getMAmount", "setMAmount", "getMNote", "setMNote", "getPayeeName", "setPayeeName", "getMcc", "setMcc", "Lnet/one97/paytm/pluginupi/common/model/transaction/GMtmhHQ;", "getCommonPayParams", "setCommonPayParams", "(Lnet/one97/paytm/pluginupi/common/model/transaction/GMtmhHQ;)V", "getMobNoForCommonPay", "setMobNoForCommonPay", "getRefId", "setRefId", "getRefUrl", "setRefUrl", "getMinAmountDeeplink", "setMinAmountDeeplink", "Z", "setFromDeeplink", "(Z)V", "getApiTag", "setApiTag", "getScreenName", "setScreenName", "Ljava/util/HashMap;", "getExtendedInfo", "setExtendedInfo", "(Ljava/util/HashMap;)V", "getUmn", "setUmn", "getCmId", "setCmId", "getTxnType", "setTxnType", "getPayMode", "setPayMode", "getPayerMobileNo", "setPayerMobileNo", "getLrn", "setLrn", "getPayeeMobileNo", "setPayeeMobileNo", "getPayeeType", "setPayeeType", "getArqc", "setArqc", "Ljava/lang/Boolean;", "setSecurityShieldAcquired", "(Ljava/lang/Boolean;)V", "getLastSecurityShieldUpdateTime", "setLastSecurityShieldUpdateTime", "getInitiationMode", "setInitiationMode", "getData", "setData", "getGlobalAddressType", "setGlobalAddressType", "getCurrency", "setCurrency", "getThemeId", "setThemeId", "getRefPayeeVpa", "setRefPayeeVpa", "getRiskDeviceId", "setRiskDeviceId", "getReceiverType", "setReceiverType", "setIntentRetryFlow", "getTxnSubType", "setTxnSubType", "Lnet/one97/paytm/pluginupi/common/model/transaction/UpiPluginInternationalTxnReqDetails;", "getIntlTxnReqDetails", "setIntlTxnReqDetails", "(Lnet/one97/paytm/pluginupi/common/model/transaction/UpiPluginInternationalTxnReqDetails;)V", "Lnet/one97/paytm/pluginupi/common/model/transaction/Qq2TyU2J;", "getInvoiceDetails", "setInvoiceDetails", "(Lnet/one97/paytm/pluginupi/common/model/transaction/Qq2TyU2J;)V", "setSelfTransfer", "getPayeeAccRefId", "setPayeeAccRefId", "getOnusMerchant", "setOnusMerchant", "getPspName", "setPspName", "setPaytmMerchant", "getOriginalLiteBalance", "setOriginalLiteBalance", "setMandateAFA", "getPurpose", "setPurpose", "getMid", "setMid", "getPayerName", "setPayerName", "getDelegationType", "setDelegationType", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UpiPluginCommonPayRequestModelPlugin extends net.one97.paytm.pluginupi.common.model.SFMiYa implements Parcelable {
    public static final int $stable = 8;
    public static final Parcelable.Creator<UpiPluginCommonPayRequestModelPlugin> CREATOR = new MY3jR();
    private String apiTag;
    private String arqc;
    private String bioCred;
    private String cmId;
    private GMtmhHQ commonPayParams;
    private String currency;
    private String data;
    private String delegationType;
    private HashMap<String, String> extendedInfo;
    private String globalAddressType;
    private String initiationMode;

    @SerializedName("intlTxnReqDetails")
    private UpiPluginInternationalTxnReqDetails intlTxnReqDetails;

    @SerializedName("invoice")
    private UpiPluginInvoiceDetails invoiceDetails;
    private boolean isFromDeeplink;
    private Boolean isIntentRetryFlow;
    private boolean isMandateAFA;
    private boolean isPaytmMerchant;
    private Boolean isSecurityShieldAcquired;
    private Boolean isSelfTransfer;
    private String lastSecurityShieldUpdateTime;
    private String lrn;
    private String mAmount;
    private String mNote;
    private String mPin;
    private String mTxnId;
    private String mcc;
    private String mid;
    private String minAmountDeeplink;
    private String mobNoForCommonPay;
    private Boolean onusMerchant;
    private String originalLiteBalance;
    private String payMode;
    private String payeeAccRefId;
    private String payeeMobileNo;
    private String payeeName;
    private String payeeType;
    private String payeeVa;
    private String payerAccRefId;
    private String payerMobileNo;
    private String payerName;
    private String payerVa;
    private String pspName;
    private String purpose;
    private String receiverType;
    private String refId;
    private String refPayeeVpa;
    private String refUrl;
    private String riskDeviceId;
    private String screenName;
    private String themeId;

    @SerializedName("txnSubType")
    private String txnSubType;
    private String txnType;
    private String umn;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final UpiPluginCommonPayRequestModelPlugin[] newArray(int i10) {
            return new UpiPluginCommonPayRequestModelPlugin[i10];
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final UpiPluginCommonPayRequestModelPlugin createFromParcel(Parcel parcel) {
            HashMap map;
            UpiPluginInternationalTxnReqDetails upiPluginInternationalTxnReqDetailsCreateFromParcel;
            Object objValueOf;
            Object objValueOf2;
            Boolean boolValueOf;
            Boolean boolValueOf2;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            String string7 = parcel.readString();
            String string8 = parcel.readString();
            String string9 = parcel.readString();
            String string10 = parcel.readString();
            GMtmhHQ gMtmhHQ = (GMtmhHQ) parcel.readSerializable();
            String string11 = parcel.readString();
            String string12 = parcel.readString();
            String string13 = parcel.readString();
            String string14 = parcel.readString();
            boolean z10 = true;
            if (parcel.readInt() == 0) {
                z10 = false;
            }
            String string15 = parcel.readString();
            String string16 = parcel.readString();
            if (parcel.readInt() == 0) {
                upiPluginInternationalTxnReqDetailsCreateFromParcel = null;
                map = null;
            } else {
                int i10 = parcel.readInt();
                map = new HashMap(i10);
                int i11 = 0;
                while (i11 != i10) {
                    map.put(parcel.readString(), parcel.readString());
                    i11++;
                    i10 = i10;
                }
                upiPluginInternationalTxnReqDetailsCreateFromParcel = null;
            }
            String string17 = parcel.readString();
            String string18 = parcel.readString();
            String string19 = parcel.readString();
            String string20 = parcel.readString();
            String string21 = parcel.readString();
            String string22 = parcel.readString();
            String string23 = parcel.readString();
            String string24 = parcel.readString();
            String string25 = parcel.readString();
            if (parcel.readInt() == 0) {
                objValueOf = upiPluginInternationalTxnReqDetailsCreateFromParcel;
            } else {
                objValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            String string26 = parcel.readString();
            Boolean bool = objValueOf;
            String string27 = parcel.readString();
            String string28 = parcel.readString();
            String string29 = parcel.readString();
            String string30 = parcel.readString();
            String string31 = parcel.readString();
            String string32 = parcel.readString();
            String string33 = parcel.readString();
            String string34 = parcel.readString();
            if (parcel.readInt() == 0) {
                objValueOf2 = upiPluginInternationalTxnReqDetailsCreateFromParcel;
            } else {
                objValueOf2 = Boolean.valueOf(parcel.readInt() != 0);
            }
            String string35 = parcel.readString();
            if (parcel.readInt() != 0) {
                upiPluginInternationalTxnReqDetailsCreateFromParcel = UpiPluginInternationalTxnReqDetails.CREATOR.createFromParcel(parcel);
            }
            UpiPluginInternationalTxnReqDetails upiPluginInternationalTxnReqDetails = upiPluginInternationalTxnReqDetailsCreateFromParcel;
            UpiPluginInvoiceDetails upiPluginInvoiceDetails = (UpiPluginInvoiceDetails) parcel.readSerializable();
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            String string36 = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf2 = null;
            } else {
                boolValueOf2 = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new UpiPluginCommonPayRequestModelPlugin(string, string2, string3, string4, string5, string6, string7, string8, string9, string10, gMtmhHQ, string11, string12, string13, string14, z10, string15, string16, map, string17, string18, string19, string20, string21, string22, string23, string24, string25, bool, string26, string27, string28, string29, string30, string31, string32, string33, string34, objValueOf2, string35, upiPluginInternationalTxnReqDetails, upiPluginInvoiceDetails, boolValueOf, string36, boolValueOf2, parcel.readString(), parcel.readInt() != 0, parcel.readString(), parcel.readInt() != 0, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }
    }

    public /* synthetic */ UpiPluginCommonPayRequestModelPlugin(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, GMtmhHQ gMtmhHQ, String str11, String str12, String str13, String str14, boolean z10, String str15, String str16, HashMap map, String str17, String str18, String str19, String str20, String str21, String str22, String str23, String str24, String str25, Boolean bool, String str26, String str27, String str28, String str29, String str30, String str31, String str32, String str33, String str34, Boolean bool2, String str35, UpiPluginInternationalTxnReqDetails upiPluginInternationalTxnReqDetails, UpiPluginInvoiceDetails upiPluginInvoiceDetails, Boolean bool3, String str36, Boolean bool4, String str37, boolean z11, String str38, boolean z12, String str39, String str40, String str41, String str42, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? null : str7, (i10 & 128) != 0 ? null : str8, (i10 & 256) != 0 ? null : str9, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str10, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : gMtmhHQ, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str11, (i10 & 4096) != 0 ? null : str12, (i10 & 8192) != 0 ? null : str13, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : str14, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? false : z10, (i10 & 65536) != 0 ? null : str15, (i10 & 131072) != 0 ? null : str16, (i10 & 262144) != 0 ? null : map, (i10 & 524288) != 0 ? null : str17, (i10 & 1048576) != 0 ? null : str18, (i10 & 2097152) != 0 ? null : str19, (i10 & 4194304) != 0 ? null : str20, (i10 & 8388608) != 0 ? null : str21, (i10 & 16777216) != 0 ? null : str22, (i10 & 33554432) != 0 ? null : str23, (i10 & 67108864) != 0 ? null : str24, (i10 & 134217728) != 0 ? null : str25, (i10 & 268435456) != 0 ? null : bool, (i10 & 536870912) != 0 ? null : str26, (i10 & 1073741824) != 0 ? null : str27, (i10 & Integer.MIN_VALUE) != 0 ? null : str28, (i11 & 1) != 0 ? null : str29, (i11 & 2) != 0 ? null : str30, (i11 & 4) != 0 ? null : str31, (i11 & 8) != 0 ? null : str32, (i11 & 16) != 0 ? null : str33, (i11 & 32) != 0 ? null : str34, (i11 & 64) != 0 ? null : bool2, (i11 & 128) != 0 ? null : str35, (i11 & 256) != 0 ? null : upiPluginInternationalTxnReqDetails, (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : upiPluginInvoiceDetails, (i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : bool3, (i11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str36, (i11 & 4096) != 0 ? null : bool4, (i11 & 8192) != 0 ? null : str37, (i11 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? false : z11, (i11 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? null : str38, (i11 & 65536) == 0 ? z12 : false, (i11 & 131072) != 0 ? null : str39, (i11 & 262144) != 0 ? null : str40, (i11 & 524288) != 0 ? null : str41, (i11 & 1048576) != 0 ? null : str42);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMTxnId() {
        return this.mTxnId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getMcc() {
        return this.mcc;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final GMtmhHQ getCommonPayParams() {
        return this.commonPayParams;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getMobNoForCommonPay() {
        return this.mobNoForCommonPay;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getRefId() {
        return this.refId;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getRefUrl() {
        return this.refUrl;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getMinAmountDeeplink() {
        return this.minAmountDeeplink;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final boolean getIsFromDeeplink() {
        return this.isFromDeeplink;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getApiTag() {
        return this.apiTag;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getScreenName() {
        return this.screenName;
    }

    public final HashMap<String, String> component19() {
        return this.extendedInfo;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPayerAccRefId() {
        return this.payerAccRefId;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getUmn() {
        return this.umn;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getCmId() {
        return this.cmId;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getTxnType() {
        return this.txnType;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getPayMode() {
        return this.payMode;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final String getPayerMobileNo() {
        return this.payerMobileNo;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final String getLrn() {
        return this.lrn;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final String getPayeeMobileNo() {
        return this.payeeMobileNo;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final String getPayeeType() {
        return this.payeeType;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final String getArqc() {
        return this.arqc;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final Boolean getIsSecurityShieldAcquired() {
        return this.isSecurityShieldAcquired;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMPin() {
        return this.mPin;
    }

    /* JADX INFO: renamed from: component30, reason: from getter */
    public final String getLastSecurityShieldUpdateTime() {
        return this.lastSecurityShieldUpdateTime;
    }

    /* JADX INFO: renamed from: component31, reason: from getter */
    public final String getInitiationMode() {
        return this.initiationMode;
    }

    /* JADX INFO: renamed from: component32, reason: from getter */
    public final String getData() {
        return this.data;
    }

    /* JADX INFO: renamed from: component33, reason: from getter */
    public final String getGlobalAddressType() {
        return this.globalAddressType;
    }

    /* JADX INFO: renamed from: component34, reason: from getter */
    public final String getCurrency() {
        return this.currency;
    }

    /* JADX INFO: renamed from: component35, reason: from getter */
    public final String getThemeId() {
        return this.themeId;
    }

    /* JADX INFO: renamed from: component36, reason: from getter */
    public final String getRefPayeeVpa() {
        return this.refPayeeVpa;
    }

    /* JADX INFO: renamed from: component37, reason: from getter */
    public final String getRiskDeviceId() {
        return this.riskDeviceId;
    }

    /* JADX INFO: renamed from: component38, reason: from getter */
    public final String getReceiverType() {
        return this.receiverType;
    }

    /* JADX INFO: renamed from: component39, reason: from getter */
    public final Boolean getIsIntentRetryFlow() {
        return this.isIntentRetryFlow;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBioCred() {
        return this.bioCred;
    }

    /* JADX INFO: renamed from: component40, reason: from getter */
    public final String getTxnSubType() {
        return this.txnSubType;
    }

    /* JADX INFO: renamed from: component41, reason: from getter */
    public final UpiPluginInternationalTxnReqDetails getIntlTxnReqDetails() {
        return this.intlTxnReqDetails;
    }

    /* JADX INFO: renamed from: component42, reason: from getter */
    public final UpiPluginInvoiceDetails getInvoiceDetails() {
        return this.invoiceDetails;
    }

    /* JADX INFO: renamed from: component43, reason: from getter */
    public final Boolean getIsSelfTransfer() {
        return this.isSelfTransfer;
    }

    /* JADX INFO: renamed from: component44, reason: from getter */
    public final String getPayeeAccRefId() {
        return this.payeeAccRefId;
    }

    /* JADX INFO: renamed from: component45, reason: from getter */
    public final Boolean getOnusMerchant() {
        return this.onusMerchant;
    }

    /* JADX INFO: renamed from: component46, reason: from getter */
    public final String getPspName() {
        return this.pspName;
    }

    /* JADX INFO: renamed from: component47, reason: from getter */
    public final boolean getIsPaytmMerchant() {
        return this.isPaytmMerchant;
    }

    /* JADX INFO: renamed from: component48, reason: from getter */
    public final String getOriginalLiteBalance() {
        return this.originalLiteBalance;
    }

    /* JADX INFO: renamed from: component49, reason: from getter */
    public final boolean getIsMandateAFA() {
        return this.isMandateAFA;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPayeeVa() {
        return this.payeeVa;
    }

    /* JADX INFO: renamed from: component50, reason: from getter */
    public final String getPurpose() {
        return this.purpose;
    }

    /* JADX INFO: renamed from: component51, reason: from getter */
    public final String getMid() {
        return this.mid;
    }

    /* JADX INFO: renamed from: component52, reason: from getter */
    public final String getPayerName() {
        return this.payerName;
    }

    /* JADX INFO: renamed from: component53, reason: from getter */
    public final String getDelegationType() {
        return this.delegationType;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPayerVa() {
        return this.payerVa;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getMAmount() {
        return this.mAmount;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getMNote() {
        return this.mNote;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getPayeeName() {
        return this.payeeName;
    }

    public final UpiPluginCommonPayRequestModelPlugin copy(String mTxnId, String payerAccRefId, String mPin, String bioCred, String payeeVa, String payerVa, String mAmount, String mNote, String payeeName, String mcc, GMtmhHQ commonPayParams, String mobNoForCommonPay, String refId, String refUrl, String minAmountDeeplink, boolean isFromDeeplink, String apiTag, String screenName, HashMap<String, String> extendedInfo, String umn, String cmId, String txnType, String payMode, String payerMobileNo, String lrn, String payeeMobileNo, String payeeType, String arqc, Boolean isSecurityShieldAcquired, String lastSecurityShieldUpdateTime, String initiationMode, String data, String globalAddressType, String currency, String themeId, String refPayeeVpa, String riskDeviceId, String receiverType, Boolean isIntentRetryFlow, String txnSubType, UpiPluginInternationalTxnReqDetails intlTxnReqDetails, UpiPluginInvoiceDetails invoiceDetails, Boolean isSelfTransfer, String payeeAccRefId, Boolean onusMerchant, String pspName, boolean isPaytmMerchant, String originalLiteBalance, boolean isMandateAFA, String purpose, String mid, String payerName, String delegationType) {
        return new UpiPluginCommonPayRequestModelPlugin(mTxnId, payerAccRefId, mPin, bioCred, payeeVa, payerVa, mAmount, mNote, payeeName, mcc, commonPayParams, mobNoForCommonPay, refId, refUrl, minAmountDeeplink, isFromDeeplink, apiTag, screenName, extendedInfo, umn, cmId, txnType, payMode, payerMobileNo, lrn, payeeMobileNo, payeeType, arqc, isSecurityShieldAcquired, lastSecurityShieldUpdateTime, initiationMode, data, globalAddressType, currency, themeId, refPayeeVpa, riskDeviceId, receiverType, isIntentRetryFlow, txnSubType, intlTxnReqDetails, invoiceDetails, isSelfTransfer, payeeAccRefId, onusMerchant, pspName, isPaytmMerchant, originalLiteBalance, isMandateAFA, purpose, mid, payerName, delegationType);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpiPluginCommonPayRequestModelPlugin)) {
            return false;
        }
        UpiPluginCommonPayRequestModelPlugin upiPluginCommonPayRequestModelPlugin = (UpiPluginCommonPayRequestModelPlugin) other;
        return Intrinsics.areEqual(this.mTxnId, upiPluginCommonPayRequestModelPlugin.mTxnId) && Intrinsics.areEqual(this.payerAccRefId, upiPluginCommonPayRequestModelPlugin.payerAccRefId) && Intrinsics.areEqual(this.mPin, upiPluginCommonPayRequestModelPlugin.mPin) && Intrinsics.areEqual(this.bioCred, upiPluginCommonPayRequestModelPlugin.bioCred) && Intrinsics.areEqual(this.payeeVa, upiPluginCommonPayRequestModelPlugin.payeeVa) && Intrinsics.areEqual(this.payerVa, upiPluginCommonPayRequestModelPlugin.payerVa) && Intrinsics.areEqual(this.mAmount, upiPluginCommonPayRequestModelPlugin.mAmount) && Intrinsics.areEqual(this.mNote, upiPluginCommonPayRequestModelPlugin.mNote) && Intrinsics.areEqual(this.payeeName, upiPluginCommonPayRequestModelPlugin.payeeName) && Intrinsics.areEqual(this.mcc, upiPluginCommonPayRequestModelPlugin.mcc) && Intrinsics.areEqual(this.commonPayParams, upiPluginCommonPayRequestModelPlugin.commonPayParams) && Intrinsics.areEqual(this.mobNoForCommonPay, upiPluginCommonPayRequestModelPlugin.mobNoForCommonPay) && Intrinsics.areEqual(this.refId, upiPluginCommonPayRequestModelPlugin.refId) && Intrinsics.areEqual(this.refUrl, upiPluginCommonPayRequestModelPlugin.refUrl) && Intrinsics.areEqual(this.minAmountDeeplink, upiPluginCommonPayRequestModelPlugin.minAmountDeeplink) && this.isFromDeeplink == upiPluginCommonPayRequestModelPlugin.isFromDeeplink && Intrinsics.areEqual(this.apiTag, upiPluginCommonPayRequestModelPlugin.apiTag) && Intrinsics.areEqual(this.screenName, upiPluginCommonPayRequestModelPlugin.screenName) && Intrinsics.areEqual(this.extendedInfo, upiPluginCommonPayRequestModelPlugin.extendedInfo) && Intrinsics.areEqual(this.umn, upiPluginCommonPayRequestModelPlugin.umn) && Intrinsics.areEqual(this.cmId, upiPluginCommonPayRequestModelPlugin.cmId) && Intrinsics.areEqual(this.txnType, upiPluginCommonPayRequestModelPlugin.txnType) && Intrinsics.areEqual(this.payMode, upiPluginCommonPayRequestModelPlugin.payMode) && Intrinsics.areEqual(this.payerMobileNo, upiPluginCommonPayRequestModelPlugin.payerMobileNo) && Intrinsics.areEqual(this.lrn, upiPluginCommonPayRequestModelPlugin.lrn) && Intrinsics.areEqual(this.payeeMobileNo, upiPluginCommonPayRequestModelPlugin.payeeMobileNo) && Intrinsics.areEqual(this.payeeType, upiPluginCommonPayRequestModelPlugin.payeeType) && Intrinsics.areEqual(this.arqc, upiPluginCommonPayRequestModelPlugin.arqc) && Intrinsics.areEqual(this.isSecurityShieldAcquired, upiPluginCommonPayRequestModelPlugin.isSecurityShieldAcquired) && Intrinsics.areEqual(this.lastSecurityShieldUpdateTime, upiPluginCommonPayRequestModelPlugin.lastSecurityShieldUpdateTime) && Intrinsics.areEqual(this.initiationMode, upiPluginCommonPayRequestModelPlugin.initiationMode) && Intrinsics.areEqual(this.data, upiPluginCommonPayRequestModelPlugin.data) && Intrinsics.areEqual(this.globalAddressType, upiPluginCommonPayRequestModelPlugin.globalAddressType) && Intrinsics.areEqual(this.currency, upiPluginCommonPayRequestModelPlugin.currency) && Intrinsics.areEqual(this.themeId, upiPluginCommonPayRequestModelPlugin.themeId) && Intrinsics.areEqual(this.refPayeeVpa, upiPluginCommonPayRequestModelPlugin.refPayeeVpa) && Intrinsics.areEqual(this.riskDeviceId, upiPluginCommonPayRequestModelPlugin.riskDeviceId) && Intrinsics.areEqual(this.receiverType, upiPluginCommonPayRequestModelPlugin.receiverType) && Intrinsics.areEqual(this.isIntentRetryFlow, upiPluginCommonPayRequestModelPlugin.isIntentRetryFlow) && Intrinsics.areEqual(this.txnSubType, upiPluginCommonPayRequestModelPlugin.txnSubType) && Intrinsics.areEqual(this.intlTxnReqDetails, upiPluginCommonPayRequestModelPlugin.intlTxnReqDetails) && Intrinsics.areEqual(this.invoiceDetails, upiPluginCommonPayRequestModelPlugin.invoiceDetails) && Intrinsics.areEqual(this.isSelfTransfer, upiPluginCommonPayRequestModelPlugin.isSelfTransfer) && Intrinsics.areEqual(this.payeeAccRefId, upiPluginCommonPayRequestModelPlugin.payeeAccRefId) && Intrinsics.areEqual(this.onusMerchant, upiPluginCommonPayRequestModelPlugin.onusMerchant) && Intrinsics.areEqual(this.pspName, upiPluginCommonPayRequestModelPlugin.pspName) && this.isPaytmMerchant == upiPluginCommonPayRequestModelPlugin.isPaytmMerchant && Intrinsics.areEqual(this.originalLiteBalance, upiPluginCommonPayRequestModelPlugin.originalLiteBalance) && this.isMandateAFA == upiPluginCommonPayRequestModelPlugin.isMandateAFA && Intrinsics.areEqual(this.purpose, upiPluginCommonPayRequestModelPlugin.purpose) && Intrinsics.areEqual(this.mid, upiPluginCommonPayRequestModelPlugin.mid) && Intrinsics.areEqual(this.payerName, upiPluginCommonPayRequestModelPlugin.payerName) && Intrinsics.areEqual(this.delegationType, upiPluginCommonPayRequestModelPlugin.delegationType);
    }

    public final String getApiTag() {
        return this.apiTag;
    }

    public final String getArqc() {
        return this.arqc;
    }

    public final String getBioCred() {
        return this.bioCred;
    }

    public final String getCmId() {
        return this.cmId;
    }

    public final GMtmhHQ getCommonPayParams() {
        return this.commonPayParams;
    }

    public final String getCurrency() {
        return this.currency;
    }

    public final String getData() {
        return this.data;
    }

    public final String getDelegationType() {
        return this.delegationType;
    }

    public final HashMap<String, String> getExtendedInfo() {
        return this.extendedInfo;
    }

    public final String getGlobalAddressType() {
        return this.globalAddressType;
    }

    public final String getInitiationMode() {
        return this.initiationMode;
    }

    public final UpiPluginInternationalTxnReqDetails getIntlTxnReqDetails() {
        return this.intlTxnReqDetails;
    }

    public final UpiPluginInvoiceDetails getInvoiceDetails() {
        return this.invoiceDetails;
    }

    public final String getLastSecurityShieldUpdateTime() {
        return this.lastSecurityShieldUpdateTime;
    }

    public final String getLrn() {
        return this.lrn;
    }

    public final String getMAmount() {
        return this.mAmount;
    }

    public final String getMNote() {
        return this.mNote;
    }

    public final String getMPin() {
        return this.mPin;
    }

    public final String getMTxnId() {
        return this.mTxnId;
    }

    public final String getMcc() {
        return this.mcc;
    }

    public final String getMid() {
        return this.mid;
    }

    public final String getMinAmountDeeplink() {
        return this.minAmountDeeplink;
    }

    public final String getMobNoForCommonPay() {
        return this.mobNoForCommonPay;
    }

    public final Boolean getOnusMerchant() {
        return this.onusMerchant;
    }

    public final String getOriginalLiteBalance() {
        return this.originalLiteBalance;
    }

    public final String getPayMode() {
        return this.payMode;
    }

    public final String getPayeeAccRefId() {
        return this.payeeAccRefId;
    }

    public final String getPayeeMobileNo() {
        return this.payeeMobileNo;
    }

    public final String getPayeeName() {
        return this.payeeName;
    }

    public final String getPayeeType() {
        return this.payeeType;
    }

    public final String getPayeeVa() {
        return this.payeeVa;
    }

    public final String getPayerAccRefId() {
        return this.payerAccRefId;
    }

    public final String getPayerMobileNo() {
        return this.payerMobileNo;
    }

    public final String getPayerName() {
        return this.payerName;
    }

    public final String getPayerVa() {
        return this.payerVa;
    }

    public final String getPspName() {
        return this.pspName;
    }

    public final String getPurpose() {
        return this.purpose;
    }

    public final String getReceiverType() {
        return this.receiverType;
    }

    public final String getRefId() {
        return this.refId;
    }

    public final String getRefPayeeVpa() {
        return this.refPayeeVpa;
    }

    public final String getRefUrl() {
        return this.refUrl;
    }

    public final String getRiskDeviceId() {
        return this.riskDeviceId;
    }

    public final String getScreenName() {
        return this.screenName;
    }

    public final String getThemeId() {
        return this.themeId;
    }

    public final String getTxnSubType() {
        return this.txnSubType;
    }

    public final String getTxnType() {
        return this.txnType;
    }

    public final String getUmn() {
        return this.umn;
    }

    public int hashCode() {
        String str = this.mTxnId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.payerAccRefId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.mPin;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.bioCred;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.payeeVa;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.payerVa;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.mAmount;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.mNote;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.payeeName;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.mcc;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        GMtmhHQ gMtmhHQ = this.commonPayParams;
        int iHashCode11 = (iHashCode10 + (gMtmhHQ == null ? 0 : gMtmhHQ.hashCode())) * 31;
        String str11 = this.mobNoForCommonPay;
        int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.refId;
        int iHashCode13 = (iHashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.refUrl;
        int iHashCode14 = (iHashCode13 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.minAmountDeeplink;
        int iHashCode15 = (((iHashCode14 + (str14 == null ? 0 : str14.hashCode())) * 31) + Boolean.hashCode(this.isFromDeeplink)) * 31;
        String str15 = this.apiTag;
        int iHashCode16 = (iHashCode15 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.screenName;
        int iHashCode17 = (iHashCode16 + (str16 == null ? 0 : str16.hashCode())) * 31;
        HashMap<String, String> map = this.extendedInfo;
        int iHashCode18 = (iHashCode17 + (map == null ? 0 : map.hashCode())) * 31;
        String str17 = this.umn;
        int iHashCode19 = (iHashCode18 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.cmId;
        int iHashCode20 = (iHashCode19 + (str18 == null ? 0 : str18.hashCode())) * 31;
        String str19 = this.txnType;
        int iHashCode21 = (iHashCode20 + (str19 == null ? 0 : str19.hashCode())) * 31;
        String str20 = this.payMode;
        int iHashCode22 = (iHashCode21 + (str20 == null ? 0 : str20.hashCode())) * 31;
        String str21 = this.payerMobileNo;
        int iHashCode23 = (iHashCode22 + (str21 == null ? 0 : str21.hashCode())) * 31;
        String str22 = this.lrn;
        int iHashCode24 = (iHashCode23 + (str22 == null ? 0 : str22.hashCode())) * 31;
        String str23 = this.payeeMobileNo;
        int iHashCode25 = (iHashCode24 + (str23 == null ? 0 : str23.hashCode())) * 31;
        String str24 = this.payeeType;
        int iHashCode26 = (iHashCode25 + (str24 == null ? 0 : str24.hashCode())) * 31;
        String str25 = this.arqc;
        int iHashCode27 = (iHashCode26 + (str25 == null ? 0 : str25.hashCode())) * 31;
        Boolean bool = this.isSecurityShieldAcquired;
        int iHashCode28 = (iHashCode27 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str26 = this.lastSecurityShieldUpdateTime;
        int iHashCode29 = (iHashCode28 + (str26 == null ? 0 : str26.hashCode())) * 31;
        String str27 = this.initiationMode;
        int iHashCode30 = (iHashCode29 + (str27 == null ? 0 : str27.hashCode())) * 31;
        String str28 = this.data;
        int iHashCode31 = (iHashCode30 + (str28 == null ? 0 : str28.hashCode())) * 31;
        String str29 = this.globalAddressType;
        int iHashCode32 = (iHashCode31 + (str29 == null ? 0 : str29.hashCode())) * 31;
        String str30 = this.currency;
        int iHashCode33 = (iHashCode32 + (str30 == null ? 0 : str30.hashCode())) * 31;
        String str31 = this.themeId;
        int iHashCode34 = (iHashCode33 + (str31 == null ? 0 : str31.hashCode())) * 31;
        String str32 = this.refPayeeVpa;
        int iHashCode35 = (iHashCode34 + (str32 == null ? 0 : str32.hashCode())) * 31;
        String str33 = this.riskDeviceId;
        int iHashCode36 = (iHashCode35 + (str33 == null ? 0 : str33.hashCode())) * 31;
        String str34 = this.receiverType;
        int iHashCode37 = (iHashCode36 + (str34 == null ? 0 : str34.hashCode())) * 31;
        Boolean bool2 = this.isIntentRetryFlow;
        int iHashCode38 = (iHashCode37 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str35 = this.txnSubType;
        int iHashCode39 = (iHashCode38 + (str35 == null ? 0 : str35.hashCode())) * 31;
        UpiPluginInternationalTxnReqDetails upiPluginInternationalTxnReqDetails = this.intlTxnReqDetails;
        int iHashCode40 = (iHashCode39 + (upiPluginInternationalTxnReqDetails == null ? 0 : upiPluginInternationalTxnReqDetails.hashCode())) * 31;
        UpiPluginInvoiceDetails upiPluginInvoiceDetails = this.invoiceDetails;
        int iHashCode41 = (iHashCode40 + (upiPluginInvoiceDetails == null ? 0 : upiPluginInvoiceDetails.hashCode())) * 31;
        Boolean bool3 = this.isSelfTransfer;
        int iHashCode42 = (iHashCode41 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        String str36 = this.payeeAccRefId;
        int iHashCode43 = (iHashCode42 + (str36 == null ? 0 : str36.hashCode())) * 31;
        Boolean bool4 = this.onusMerchant;
        int iHashCode44 = (iHashCode43 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        String str37 = this.pspName;
        int iHashCode45 = (((iHashCode44 + (str37 == null ? 0 : str37.hashCode())) * 31) + Boolean.hashCode(this.isPaytmMerchant)) * 31;
        String str38 = this.originalLiteBalance;
        int iHashCode46 = (((iHashCode45 + (str38 == null ? 0 : str38.hashCode())) * 31) + Boolean.hashCode(this.isMandateAFA)) * 31;
        String str39 = this.purpose;
        int iHashCode47 = (iHashCode46 + (str39 == null ? 0 : str39.hashCode())) * 31;
        String str40 = this.mid;
        int iHashCode48 = (iHashCode47 + (str40 == null ? 0 : str40.hashCode())) * 31;
        String str41 = this.payerName;
        int iHashCode49 = (iHashCode48 + (str41 == null ? 0 : str41.hashCode())) * 31;
        String str42 = this.delegationType;
        return iHashCode49 + (str42 != null ? str42.hashCode() : 0);
    }

    public final boolean isFromDeeplink() {
        return this.isFromDeeplink;
    }

    public final Boolean isIntentRetryFlow() {
        return this.isIntentRetryFlow;
    }

    public final boolean isMandateAFA() {
        return this.isMandateAFA;
    }

    public final boolean isPaytmMerchant() {
        return this.isPaytmMerchant;
    }

    public final Boolean isSecurityShieldAcquired() {
        return this.isSecurityShieldAcquired;
    }

    public final Boolean isSelfTransfer() {
        return this.isSelfTransfer;
    }

    public final void setApiTag(String str) {
        this.apiTag = str;
    }

    public final void setArqc(String str) {
        this.arqc = str;
    }

    public final void setBioCred(String str) {
        this.bioCred = str;
    }

    public final void setCmId(String str) {
        this.cmId = str;
    }

    public final void setCommonPayParams(GMtmhHQ gMtmhHQ) {
        this.commonPayParams = gMtmhHQ;
    }

    public final void setCurrency(String str) {
        this.currency = str;
    }

    public final void setData(String str) {
        this.data = str;
    }

    public final void setDelegationType(String str) {
        this.delegationType = str;
    }

    public final void setExtendedInfo(HashMap<String, String> map) {
        this.extendedInfo = map;
    }

    public final void setFromDeeplink(boolean z10) {
        this.isFromDeeplink = z10;
    }

    public final void setGlobalAddressType(String str) {
        this.globalAddressType = str;
    }

    public final void setInitiationMode(String str) {
        this.initiationMode = str;
    }

    public final void setIntentRetryFlow(Boolean bool) {
        this.isIntentRetryFlow = bool;
    }

    public final void setIntlTxnReqDetails(UpiPluginInternationalTxnReqDetails upiPluginInternationalTxnReqDetails) {
        this.intlTxnReqDetails = upiPluginInternationalTxnReqDetails;
    }

    public final void setInvoiceDetails(UpiPluginInvoiceDetails upiPluginInvoiceDetails) {
        this.invoiceDetails = upiPluginInvoiceDetails;
    }

    public final void setLastSecurityShieldUpdateTime(String str) {
        this.lastSecurityShieldUpdateTime = str;
    }

    public final void setLrn(String str) {
        this.lrn = str;
    }

    public final void setMAmount(String str) {
        this.mAmount = str;
    }

    public final void setMNote(String str) {
        this.mNote = str;
    }

    public final void setMPin(String str) {
        this.mPin = str;
    }

    public final void setMTxnId(String str) {
        this.mTxnId = str;
    }

    public final void setMandateAFA(boolean z10) {
        this.isMandateAFA = z10;
    }

    public final void setMcc(String str) {
        this.mcc = str;
    }

    public final void setMid(String str) {
        this.mid = str;
    }

    public final void setMinAmountDeeplink(String str) {
        this.minAmountDeeplink = str;
    }

    public final void setMobNoForCommonPay(String str) {
        this.mobNoForCommonPay = str;
    }

    public final void setOnusMerchant(Boolean bool) {
        this.onusMerchant = bool;
    }

    public final void setOriginalLiteBalance(String str) {
        this.originalLiteBalance = str;
    }

    public final void setPayMode(String str) {
        this.payMode = str;
    }

    public final void setPayeeAccRefId(String str) {
        this.payeeAccRefId = str;
    }

    public final void setPayeeMobileNo(String str) {
        this.payeeMobileNo = str;
    }

    public final void setPayeeName(String str) {
        this.payeeName = str;
    }

    public final void setPayeeType(String str) {
        this.payeeType = str;
    }

    public final void setPayeeVa(String str) {
        this.payeeVa = str;
    }

    public final void setPayerAccRefId(String str) {
        this.payerAccRefId = str;
    }

    public final void setPayerMobileNo(String str) {
        this.payerMobileNo = str;
    }

    public final void setPayerName(String str) {
        this.payerName = str;
    }

    public final void setPayerVa(String str) {
        this.payerVa = str;
    }

    public final void setPaytmMerchant(boolean z10) {
        this.isPaytmMerchant = z10;
    }

    public final void setPspName(String str) {
        this.pspName = str;
    }

    public final void setPurpose(String str) {
        this.purpose = str;
    }

    public final void setReceiverType(String str) {
        this.receiverType = str;
    }

    public final void setRefId(String str) {
        this.refId = str;
    }

    public final void setRefPayeeVpa(String str) {
        this.refPayeeVpa = str;
    }

    public final void setRefUrl(String str) {
        this.refUrl = str;
    }

    public final void setRiskDeviceId(String str) {
        this.riskDeviceId = str;
    }

    public final void setScreenName(String str) {
        this.screenName = str;
    }

    public final void setSecurityShieldAcquired(Boolean bool) {
        this.isSecurityShieldAcquired = bool;
    }

    public final void setSelfTransfer(Boolean bool) {
        this.isSelfTransfer = bool;
    }

    public final void setThemeId(String str) {
        this.themeId = str;
    }

    public final void setTxnSubType(String str) {
        this.txnSubType = str;
    }

    public final void setTxnType(String str) {
        this.txnType = str;
    }

    public final void setUmn(String str) {
        this.umn = str;
    }

    public String toString() {
        return "UpiPluginCommonPayRequestModelPlugin(mTxnId=" + this.mTxnId + ", payerAccRefId=" + this.payerAccRefId + ", mPin=" + this.mPin + ", bioCred=" + this.bioCred + ", payeeVa=" + this.payeeVa + ", payerVa=" + this.payerVa + ", mAmount=" + this.mAmount + ", mNote=" + this.mNote + ", payeeName=" + this.payeeName + ", mcc=" + this.mcc + ", commonPayParams=" + this.commonPayParams + ", mobNoForCommonPay=" + this.mobNoForCommonPay + ", refId=" + this.refId + ", refUrl=" + this.refUrl + ", minAmountDeeplink=" + this.minAmountDeeplink + ", isFromDeeplink=" + this.isFromDeeplink + ", apiTag=" + this.apiTag + ", screenName=" + this.screenName + ", extendedInfo=" + this.extendedInfo + ", umn=" + this.umn + ", cmId=" + this.cmId + ", txnType=" + this.txnType + ", payMode=" + this.payMode + ", payerMobileNo=" + this.payerMobileNo + ", lrn=" + this.lrn + ", payeeMobileNo=" + this.payeeMobileNo + ", payeeType=" + this.payeeType + ", arqc=" + this.arqc + ", isSecurityShieldAcquired=" + this.isSecurityShieldAcquired + ", lastSecurityShieldUpdateTime=" + this.lastSecurityShieldUpdateTime + ", initiationMode=" + this.initiationMode + ", data=" + this.data + ", globalAddressType=" + this.globalAddressType + ", currency=" + this.currency + ", themeId=" + this.themeId + ", refPayeeVpa=" + this.refPayeeVpa + ", riskDeviceId=" + this.riskDeviceId + ", receiverType=" + this.receiverType + ", isIntentRetryFlow=" + this.isIntentRetryFlow + ", txnSubType=" + this.txnSubType + ", intlTxnReqDetails=" + this.intlTxnReqDetails + ", invoiceDetails=" + this.invoiceDetails + ", isSelfTransfer=" + this.isSelfTransfer + ", payeeAccRefId=" + this.payeeAccRefId + ", onusMerchant=" + this.onusMerchant + ", pspName=" + this.pspName + ", isPaytmMerchant=" + this.isPaytmMerchant + ", originalLiteBalance=" + this.originalLiteBalance + ", isMandateAFA=" + this.isMandateAFA + ", purpose=" + this.purpose + ", mid=" + this.mid + ", payerName=" + this.payerName + ", delegationType=" + this.delegationType + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.mTxnId);
        dest.writeString(this.payerAccRefId);
        dest.writeString(this.mPin);
        dest.writeString(this.bioCred);
        dest.writeString(this.payeeVa);
        dest.writeString(this.payerVa);
        dest.writeString(this.mAmount);
        dest.writeString(this.mNote);
        dest.writeString(this.payeeName);
        dest.writeString(this.mcc);
        dest.writeSerializable(this.commonPayParams);
        dest.writeString(this.mobNoForCommonPay);
        dest.writeString(this.refId);
        dest.writeString(this.refUrl);
        dest.writeString(this.minAmountDeeplink);
        dest.writeInt(this.isFromDeeplink ? 1 : 0);
        dest.writeString(this.apiTag);
        dest.writeString(this.screenName);
        HashMap<String, String> map = this.extendedInfo;
        if (map == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(map.size());
            for (Map.Entry<String, String> entry : map.entrySet()) {
                dest.writeString(entry.getKey());
                dest.writeString(entry.getValue());
            }
        }
        dest.writeString(this.umn);
        dest.writeString(this.cmId);
        dest.writeString(this.txnType);
        dest.writeString(this.payMode);
        dest.writeString(this.payerMobileNo);
        dest.writeString(this.lrn);
        dest.writeString(this.payeeMobileNo);
        dest.writeString(this.payeeType);
        dest.writeString(this.arqc);
        Boolean bool = this.isSecurityShieldAcquired;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.lastSecurityShieldUpdateTime);
        dest.writeString(this.initiationMode);
        dest.writeString(this.data);
        dest.writeString(this.globalAddressType);
        dest.writeString(this.currency);
        dest.writeString(this.themeId);
        dest.writeString(this.refPayeeVpa);
        dest.writeString(this.riskDeviceId);
        dest.writeString(this.receiverType);
        Boolean bool2 = this.isIntentRetryFlow;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.txnSubType);
        UpiPluginInternationalTxnReqDetails upiPluginInternationalTxnReqDetails = this.intlTxnReqDetails;
        if (upiPluginInternationalTxnReqDetails == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            upiPluginInternationalTxnReqDetails.writeToParcel(dest, flags);
        }
        dest.writeSerializable(this.invoiceDetails);
        Boolean bool3 = this.isSelfTransfer;
        if (bool3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.payeeAccRefId);
        Boolean bool4 = this.onusMerchant;
        if (bool4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool4.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.pspName);
        dest.writeInt(this.isPaytmMerchant ? 1 : 0);
        dest.writeString(this.originalLiteBalance);
        dest.writeInt(this.isMandateAFA ? 1 : 0);
        dest.writeString(this.purpose);
        dest.writeString(this.mid);
        dest.writeString(this.payerName);
        dest.writeString(this.delegationType);
    }

    public UpiPluginCommonPayRequestModelPlugin(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, GMtmhHQ gMtmhHQ, String str11, String str12, String str13, String str14, boolean z10, String str15, String str16, HashMap<String, String> map, String str17, String str18, String str19, String str20, String str21, String str22, String str23, String str24, String str25, Boolean bool, String str26, String str27, String str28, String str29, String str30, String str31, String str32, String str33, String str34, Boolean bool2, String str35, UpiPluginInternationalTxnReqDetails upiPluginInternationalTxnReqDetails, UpiPluginInvoiceDetails upiPluginInvoiceDetails, Boolean bool3, String str36, Boolean bool4, String str37, boolean z11, String str38, boolean z12, String str39, String str40, String str41, String str42) {
        this.mTxnId = str;
        this.payerAccRefId = str2;
        this.mPin = str3;
        this.bioCred = str4;
        this.payeeVa = str5;
        this.payerVa = str6;
        this.mAmount = str7;
        this.mNote = str8;
        this.payeeName = str9;
        this.mcc = str10;
        this.commonPayParams = gMtmhHQ;
        this.mobNoForCommonPay = str11;
        this.refId = str12;
        this.refUrl = str13;
        this.minAmountDeeplink = str14;
        this.isFromDeeplink = z10;
        this.apiTag = str15;
        this.screenName = str16;
        this.extendedInfo = map;
        this.umn = str17;
        this.cmId = str18;
        this.txnType = str19;
        this.payMode = str20;
        this.payerMobileNo = str21;
        this.lrn = str22;
        this.payeeMobileNo = str23;
        this.payeeType = str24;
        this.arqc = str25;
        this.isSecurityShieldAcquired = bool;
        this.lastSecurityShieldUpdateTime = str26;
        this.initiationMode = str27;
        this.data = str28;
        this.globalAddressType = str29;
        this.currency = str30;
        this.themeId = str31;
        this.refPayeeVpa = str32;
        this.riskDeviceId = str33;
        this.receiverType = str34;
        this.isIntentRetryFlow = bool2;
        this.txnSubType = str35;
        this.intlTxnReqDetails = upiPluginInternationalTxnReqDetails;
        this.invoiceDetails = upiPluginInvoiceDetails;
        this.isSelfTransfer = bool3;
        this.payeeAccRefId = str36;
        this.onusMerchant = bool4;
        this.pspName = str37;
        this.isPaytmMerchant = z11;
        this.originalLiteBalance = str38;
        this.isMandateAFA = z12;
        this.purpose = str39;
        this.mid = str40;
        this.payerName = str41;
        this.delegationType = str42;
    }
}
