package net.one97.paytm.nativesdk.linkPayments.models;

import android.os.Bundle;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.ConvenienceFeeController;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.Utils.AmountFormatUtils;
import net.one97.paytm.nativesdk.common.model.BaseDataModel;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000I\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0003\b\u009e\u0001\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B¥\u0004\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0001\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u000e\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010#\u001a\u00020\u000e\u0012\b\b\u0002\u0010$\u001a\u00020%\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010'\u001a\u00020\u000e\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010)\u001a\u00020\u000e\u0012\b\b\u0002\u0010*\u001a\u00020\u000e\u0012\b\b\u0002\u0010+\u001a\u00020\u000e\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010.\u001a\u0004\u0018\u00010/\u0012\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u00101\u001a\u00020\u000e\u0012\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u00104\u001a\u0004\u0018\u000105\u0012\n\b\u0002\u00106\u001a\u0004\u0018\u000107\u0012\b\b\u0002\u00108\u001a\u00020\u000e¢\u0006\u0004\b9\u0010:J\t\u0010\u009d\u0001\u001a\u0004\u0018\u00010\u0003J\t\u0010\u009e\u0001\u001a\u0004\u0018\u00010\u0003J\t\u0010\u009f\u0001\u001a\u0004\u0018\u00010\u0003J\t\u0010 \u0001\u001a\u0004\u0018\u00010\u0003J\t\u0010¡\u0001\u001a\u0004\u0018\u00010\u0003J\f\u0010¢\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010£\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010¤\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010¥\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010¦\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010§\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010¨\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010©\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010ª\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010«\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\n\u0010¬\u0001\u001a\u00020\u000eHÆ\u0003J\f\u0010\u00ad\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\n\u0010®\u0001\u001a\u00020\u000eHÆ\u0003J\n\u0010¯\u0001\u001a\u00020\u000eHÆ\u0003J\f\u0010°\u0001\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\f\u0010±\u0001\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\n\u0010²\u0001\u001a\u00020\u000eHÆ\u0003J\f\u0010³\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010´\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\n\u0010µ\u0001\u001a\u00020\u000eHÆ\u0003J\n\u0010¶\u0001\u001a\u00020\u000eHÆ\u0003J\n\u0010·\u0001\u001a\u00020\u000eHÆ\u0003J\f\u0010¸\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010¹\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\n\u0010º\u0001\u001a\u00020\u000eHÆ\u0003J\f\u0010»\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\n\u0010¼\u0001\u001a\u00020\u000eHÆ\u0003J\f\u0010½\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010¾\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010¿\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\n\u0010À\u0001\u001a\u00020\u000eHÆ\u0003J\n\u0010Á\u0001\u001a\u00020%HÆ\u0003J\f\u0010Â\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\n\u0010Ã\u0001\u001a\u00020\u000eHÆ\u0003J\f\u0010Ä\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\n\u0010Å\u0001\u001a\u00020\u000eHÆ\u0003J\n\u0010Æ\u0001\u001a\u00020\u000eHÆ\u0003J\n\u0010Ç\u0001\u001a\u00020\u000eHÆ\u0003J\f\u0010È\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010É\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0012\u0010Ê\u0001\u001a\u0004\u0018\u00010/HÆ\u0003¢\u0006\u0003\u0010\u0088\u0001J\f\u0010Ë\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\n\u0010Ì\u0001\u001a\u00020\u000eHÆ\u0003J\f\u0010Í\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010Î\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010Ï\u0001\u001a\u0004\u0018\u000105HÆ\u0003J\u0012\u0010Ð\u0001\u001a\u0004\u0018\u000107HÆ\u0003¢\u0006\u0003\u0010\u0098\u0001J\n\u0010Ñ\u0001\u001a\u00020\u000eHÆ\u0003J®\u0004\u0010Ò\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u000e2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u000e2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u000e2\b\b\u0002\u0010\u0019\u001a\u00020\u000e2\b\b\u0002\u0010\u001a\u001a\u00020\u000e2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u001d\u001a\u00020\u000e2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u001f\u001a\u00020\u000e2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010#\u001a\u00020\u000e2\b\b\u0002\u0010$\u001a\u00020%2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010'\u001a\u00020\u000e2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010)\u001a\u00020\u000e2\b\b\u0002\u0010*\u001a\u00020\u000e2\b\b\u0002\u0010+\u001a\u00020\u000e2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010.\u001a\u0004\u0018\u00010/2\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u00101\u001a\u00020\u000e2\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u00104\u001a\u0004\u0018\u0001052\n\b\u0002\u00106\u001a\u0004\u0018\u0001072\b\b\u0002\u00108\u001a\u00020\u000eHÆ\u0001¢\u0006\u0003\u0010Ó\u0001J\u0016\u0010Ô\u0001\u001a\u00020\u000e2\n\u0010Õ\u0001\u001a\u0005\u0018\u00010Ö\u0001HÖ\u0003J\n\u0010×\u0001\u001a\u00020/HÖ\u0001J\n\u0010Ø\u0001\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010<\"\u0004\b@\u0010>R \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010<\"\u0004\bB\u0010>R \u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010<\"\u0004\bD\u0010>R \u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010<\"\u0004\bF\u0010>R \u0010\b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010<\"\u0004\bH\u0010>R \u0010\t\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010<\"\u0004\bJ\u0010>R \u0010\n\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bK\u0010<\"\u0004\bL\u0010>R \u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010<\"\u0004\bN\u0010>R \u0010\f\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bO\u0010<\"\u0004\bP\u0010>R\u001e\u0010\r\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010Q\"\u0004\bR\u0010SR \u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bT\u0010<\"\u0004\bU\u0010>R\u001e\u0010\u0010\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010Q\"\u0004\bV\u0010SR\u001e\u0010\u0011\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010Q\"\u0004\bW\u0010SR \u0010\u0012\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R \u0010\u0013\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R\u001e\u0010\u0015\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010Q\"\u0004\b`\u0010SR \u0010\u0016\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\ba\u0010<\"\u0004\bb\u0010>R \u0010\u0017\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bc\u0010<\"\u0004\bd\u0010>R\u001e\u0010\u0018\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010Q\"\u0004\be\u0010SR\u001e\u0010\u0019\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010Q\"\u0004\bf\u0010SR\u001e\u0010\u001a\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010Q\"\u0004\bg\u0010SR \u0010\u001b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bh\u0010<\"\u0004\bi\u0010>R \u0010\u001c\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bj\u0010<\"\u0004\bk\u0010>R\u001e\u0010\u001d\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010Q\"\u0004\bl\u0010SR \u0010\u001e\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bm\u0010<\"\u0004\bn\u0010>R\u001e\u0010\u001f\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010Q\"\u0004\bo\u0010SR \u0010 \u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bp\u0010<\"\u0004\bq\u0010>R \u0010!\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\br\u0010<\"\u0004\bs\u0010>R \u0010\"\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bt\u0010<\"\u0004\bu\u0010>R\u001e\u0010#\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010Q\"\u0004\bv\u0010SR\u001e\u0010$\u001a\u00020%8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bw\u0010x\"\u0004\by\u0010zR \u0010&\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b{\u0010<\"\u0004\b|\u0010>R\u001e\u0010'\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010Q\"\u0004\b}\u0010SR \u0010(\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b~\u0010<\"\u0004\b\u007f\u0010>R\u001f\u0010)\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u000f\n\u0000\u001a\u0004\b)\u0010Q\"\u0005\b\u0080\u0001\u0010SR\u001f\u0010*\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u000f\n\u0000\u001a\u0004\b*\u0010Q\"\u0005\b\u0081\u0001\u0010SR\u001f\u0010+\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u000f\n\u0000\u001a\u0004\b+\u0010Q\"\u0005\b\u0082\u0001\u0010SR\"\u0010,\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0083\u0001\u0010<\"\u0005\b\u0084\u0001\u0010>R\"\u0010-\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0085\u0001\u0010<\"\u0005\b\u0086\u0001\u0010>R'\u0010.\u001a\u0004\u0018\u00010/8\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0003\u0010\u008b\u0001\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001\"\u0006\b\u0089\u0001\u0010\u008a\u0001R\"\u00100\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008c\u0001\u0010<\"\u0005\b\u008d\u0001\u0010>R\u001f\u00101\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u000f\n\u0000\u001a\u0004\b1\u0010Q\"\u0005\b\u008e\u0001\u0010SR\"\u00102\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008f\u0001\u0010<\"\u0005\b\u0090\u0001\u0010>R\"\u00103\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0091\u0001\u0010<\"\u0005\b\u0092\u0001\u0010>R$\u00104\u001a\u0004\u0018\u0001058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001\"\u0006\b\u0095\u0001\u0010\u0096\u0001R'\u00106\u001a\u0004\u0018\u0001078\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0003\u0010\u009b\u0001\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001\"\u0006\b\u0099\u0001\u0010\u009a\u0001R\u001f\u00108\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u000f\n\u0000\u001a\u0004\b8\u0010Q\"\u0005\b\u009c\u0001\u0010S¨\u0006Ù\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/linkPayments/models/P2MPostPaymentDataModel;", "Lnet/one97/paytm/nativesdk/common/model/BaseDataModel;", "via", "", "phoneNumber", "name", "verifiedName", "amount", "comment", "paymentMode", ScanNPayPaymentsConstants.KEY_TAGLINE, "orderId", "mid", "isOfflinePG", "", "merchantLogo", "isBackPressOfflinePG", "isUpi", "response", "sbBundle", "Landroid/os/Bundle;", "isFromMobileNumber", "qrScanTime", "suggestedInstrument", "isFromRecent", "isSingleApi", "isLinkBasedPayment", "pageLoadType", "pageLoadTime", "isAmountAlreadyPresent", SFMiYa.SP_SCAN_RESULT, "isStaticQrCode", "usedInstrument", "lastUsedPayMode", AddMoneyConstants.KEY_UID, "isPcf", "pcfAmount", "", "additionalInfo", "isEmi", "emiMessage", "isFromAppEvoke", "isFromChat", "isFromDeeplink", SDKConstants.PAYER_VPA, SDKConstants.PAYEE_VPA, "launchFrom", "", "payResponse", "isAutoFlashTxn", "provider", "deductedFromText", "txnInfo", "Lnet/one97/paytm/nativesdk/linkPayments/models/P2MTxnInfo;", "txnStartTimestamp", "", "isShowCode", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;ZZLnet/one97/paytm/nativesdk/common/model/BaseDataModel;Landroid/os/Bundle;ZLjava/lang/String;Ljava/lang/String;ZZZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZDLjava/lang/String;ZLjava/lang/String;ZZZLjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lnet/one97/paytm/nativesdk/linkPayments/models/P2MTxnInfo;Ljava/lang/Long;Z)V", "getVia", "()Ljava/lang/String;", "setVia", "(Ljava/lang/String;)V", "getPhoneNumber", "setPhoneNumber", "getName", "setName", "getVerifiedName", "setVerifiedName", "getAmount", "setAmount", "getComment", "setComment", "getPaymentMode", "setPaymentMode", "getTagline", "setTagline", "getOrderId", "setOrderId", "getMid", "setMid", "()Z", "setOfflinePG", "(Z)V", "getMerchantLogo", "setMerchantLogo", "setBackPressOfflinePG", "setUpi", "getResponse", "()Lnet/one97/paytm/nativesdk/common/model/BaseDataModel;", "setResponse", "(Lnet/one97/paytm/nativesdk/common/model/BaseDataModel;)V", "getSbBundle", "()Landroid/os/Bundle;", "setSbBundle", "(Landroid/os/Bundle;)V", "setFromMobileNumber", "getQrScanTime", "setQrScanTime", "getSuggestedInstrument", "setSuggestedInstrument", "setFromRecent", "setSingleApi", "setLinkBasedPayment", "getPageLoadType", "setPageLoadType", "getPageLoadTime", "setPageLoadTime", "setAmountAlreadyPresent", "getScanResult", "setScanResult", "setStaticQrCode", "getUsedInstrument", "setUsedInstrument", "getLastUsedPayMode", "setLastUsedPayMode", "getUid", "setUid", "setPcf", "getPcfAmount", "()D", "setPcfAmount", "(D)V", "getAdditionalInfo", "setAdditionalInfo", "setEmi", "getEmiMessage", "setEmiMessage", "setFromAppEvoke", "setFromChat", "setFromDeeplink", "getPayerVpa", "setPayerVpa", "getPayeeVpa", "setPayeeVpa", "getLaunchFrom", "()Ljava/lang/Integer;", "setLaunchFrom", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getPayResponse", "setPayResponse", "setAutoFlashTxn", "getProvider", "setProvider", "getDeductedFromText", "setDeductedFromText", "getTxnInfo", "()Lnet/one97/paytm/nativesdk/linkPayments/models/P2MTxnInfo;", "setTxnInfo", "(Lnet/one97/paytm/nativesdk/linkPayments/models/P2MTxnInfo;)V", "getTxnStartTimestamp", "()Ljava/lang/Long;", "setTxnStartTimestamp", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "setShowCode", "getMID", "getOrderID", "getTxnAmount", "getMerchantDisplayName", "getPayMode", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "component37", "component38", "component39", "component40", "component41", "component42", "component43", "component44", "component45", "component46", "component47", "component48", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;ZZLnet/one97/paytm/nativesdk/common/model/BaseDataModel;Landroid/os/Bundle;ZLjava/lang/String;Ljava/lang/String;ZZZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZDLjava/lang/String;ZLjava/lang/String;ZZZLjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lnet/one97/paytm/nativesdk/linkPayments/models/P2MTxnInfo;Ljava/lang/Long;Z)Lnet/one97/paytm/nativesdk/linkPayments/models/P2MPostPaymentDataModel;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class P2MPostPaymentDataModel extends BaseDataModel {
    public static final int $stable = 8;

    @SerializedName("additionalInfo")
    private String additionalInfo;

    @SerializedName("amount")
    private String amount;

    @SerializedName("comment")
    private String comment;

    @SerializedName("deductedFromText")
    private String deductedFromText;

    @SerializedName("emiMessage")
    private String emiMessage;

    @SerializedName("isAmountAlreadyPresent")
    private boolean isAmountAlreadyPresent;

    @SerializedName("isAutoFlashTxn")
    private boolean isAutoFlashTxn;

    @SerializedName("isBackPressOfflinePG")
    private boolean isBackPressOfflinePG;

    @SerializedName("isEmi")
    private boolean isEmi;

    @SerializedName("isFromAppEvoke")
    private boolean isFromAppEvoke;

    @SerializedName("isFromChat")
    private boolean isFromChat;

    @SerializedName("isFromDeeplink")
    private boolean isFromDeeplink;

    @SerializedName("isFromMobileNumber")
    private boolean isFromMobileNumber;

    @SerializedName("isFromRecent")
    private boolean isFromRecent;

    @SerializedName("isLinkBasedPayment")
    private boolean isLinkBasedPayment;

    @SerializedName("isOfflinePG")
    private boolean isOfflinePG;

    @SerializedName("isPcf")
    private boolean isPcf;

    @SerializedName("isShowCode")
    private boolean isShowCode;

    @SerializedName("isSingleApi")
    private boolean isSingleApi;

    @SerializedName("isStaticQrCode")
    private boolean isStaticQrCode;

    @SerializedName("isUpi")
    private boolean isUpi;

    @SerializedName("lastUsedPayMode")
    private String lastUsedPayMode;

    @SerializedName("launchFrom")
    private Integer launchFrom;

    @SerializedName("merchantLogo")
    private String merchantLogo;

    @SerializedName("mid")
    private String mid;

    @SerializedName("name")
    private String name;

    @SerializedName("orderId")
    private String orderId;

    @SerializedName("pageLoadTime")
    private String pageLoadTime;

    @SerializedName("pageLoadType")
    private String pageLoadType;

    @SerializedName("payResponse")
    private String payResponse;

    @SerializedName(SDKConstants.PAYEE_VPA)
    private String payeeVpa;

    @SerializedName(SDKConstants.PAYER_VPA)
    private String payerVpa;

    @SerializedName("paymentMode")
    private String paymentMode;

    @SerializedName("pcfAmount")
    private double pcfAmount;

    @SerializedName("phoneNumber")
    private String phoneNumber;

    @SerializedName("provider")
    private String provider;

    @SerializedName("qrScanTime")
    private String qrScanTime;

    @SerializedName("response")
    private BaseDataModel response;

    @SerializedName("sbBundle")
    private Bundle sbBundle;

    @SerializedName(SFMiYa.SP_SCAN_RESULT)
    private String scanResult;

    @SerializedName("suggestedInstrument")
    private String suggestedInstrument;

    @SerializedName(ScanNPayPaymentsConstants.KEY_TAGLINE)
    private String tagline;

    @SerializedName("txnInfo")
    private P2MTxnInfo txnInfo;

    @SerializedName("txnStartTimestamp")
    private Long txnStartTimestamp;

    @SerializedName(AddMoneyConstants.KEY_UID)
    private String uid;

    @SerializedName("usedInstrument")
    private String usedInstrument;

    @SerializedName("verifiedName")
    private String verifiedName;

    @SerializedName("via")
    private String via;

    public P2MPostPaymentDataModel() {
        this(null, null, null, null, null, null, null, null, null, null, false, null, false, false, null, null, false, null, null, false, false, false, null, null, false, null, false, null, null, null, false, 0.0d, null, false, null, false, false, false, null, null, null, null, false, null, null, null, null, false, -1, 65535, null);
    }

    public static /* synthetic */ P2MPostPaymentDataModel copy$default(P2MPostPaymentDataModel p2MPostPaymentDataModel, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, boolean z10, String str11, boolean z11, boolean z12, BaseDataModel baseDataModel, Bundle bundle, boolean z13, String str12, String str13, boolean z14, boolean z15, boolean z16, String str14, String str15, boolean z17, String str16, boolean z18, String str17, String str18, String str19, boolean z19, double d10, String str20, boolean z20, String str21, boolean z21, boolean z22, boolean z23, String str22, String str23, Integer num, String str24, boolean z24, String str25, String str26, P2MTxnInfo p2MTxnInfo, Long l10, boolean z25, int i10, int i11, Object obj) {
        String str27 = (i10 & 1) != 0 ? p2MPostPaymentDataModel.via : str;
        return p2MPostPaymentDataModel.copy(str27, (i10 & 2) != 0 ? p2MPostPaymentDataModel.phoneNumber : str2, (i10 & 4) != 0 ? p2MPostPaymentDataModel.name : str3, (i10 & 8) != 0 ? p2MPostPaymentDataModel.verifiedName : str4, (i10 & 16) != 0 ? p2MPostPaymentDataModel.amount : str5, (i10 & 32) != 0 ? p2MPostPaymentDataModel.comment : str6, (i10 & 64) != 0 ? p2MPostPaymentDataModel.paymentMode : str7, (i10 & 128) != 0 ? p2MPostPaymentDataModel.tagline : str8, (i10 & 256) != 0 ? p2MPostPaymentDataModel.orderId : str9, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? p2MPostPaymentDataModel.mid : str10, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? p2MPostPaymentDataModel.isOfflinePG : z10, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? p2MPostPaymentDataModel.merchantLogo : str11, (i10 & 4096) != 0 ? p2MPostPaymentDataModel.isBackPressOfflinePG : z11, (i10 & 8192) != 0 ? p2MPostPaymentDataModel.isUpi : z12, (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? p2MPostPaymentDataModel.response : baseDataModel, (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? p2MPostPaymentDataModel.sbBundle : bundle, (i10 & 65536) != 0 ? p2MPostPaymentDataModel.isFromMobileNumber : z13, (i10 & 131072) != 0 ? p2MPostPaymentDataModel.qrScanTime : str12, (i10 & 262144) != 0 ? p2MPostPaymentDataModel.suggestedInstrument : str13, (i10 & 524288) != 0 ? p2MPostPaymentDataModel.isFromRecent : z14, (i10 & 1048576) != 0 ? p2MPostPaymentDataModel.isSingleApi : z15, (i10 & 2097152) != 0 ? p2MPostPaymentDataModel.isLinkBasedPayment : z16, (i10 & 4194304) != 0 ? p2MPostPaymentDataModel.pageLoadType : str14, (i10 & 8388608) != 0 ? p2MPostPaymentDataModel.pageLoadTime : str15, (i10 & 16777216) != 0 ? p2MPostPaymentDataModel.isAmountAlreadyPresent : z17, (i10 & 33554432) != 0 ? p2MPostPaymentDataModel.scanResult : str16, (i10 & 67108864) != 0 ? p2MPostPaymentDataModel.isStaticQrCode : z18, (i10 & 134217728) != 0 ? p2MPostPaymentDataModel.usedInstrument : str17, (i10 & 268435456) != 0 ? p2MPostPaymentDataModel.lastUsedPayMode : str18, (i10 & 536870912) != 0 ? p2MPostPaymentDataModel.uid : str19, (i10 & 1073741824) != 0 ? p2MPostPaymentDataModel.isPcf : z19, (i10 & Integer.MIN_VALUE) != 0 ? p2MPostPaymentDataModel.pcfAmount : d10, (i11 & 1) != 0 ? p2MPostPaymentDataModel.additionalInfo : str20, (i11 & 2) != 0 ? p2MPostPaymentDataModel.isEmi : z20, (i11 & 4) != 0 ? p2MPostPaymentDataModel.emiMessage : str21, (i11 & 8) != 0 ? p2MPostPaymentDataModel.isFromAppEvoke : z21, (i11 & 16) != 0 ? p2MPostPaymentDataModel.isFromChat : z22, (i11 & 32) != 0 ? p2MPostPaymentDataModel.isFromDeeplink : z23, (i11 & 64) != 0 ? p2MPostPaymentDataModel.payerVpa : str22, (i11 & 128) != 0 ? p2MPostPaymentDataModel.payeeVpa : str23, (i11 & 256) != 0 ? p2MPostPaymentDataModel.launchFrom : num, (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? p2MPostPaymentDataModel.payResponse : str24, (i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? p2MPostPaymentDataModel.isAutoFlashTxn : z24, (i11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? p2MPostPaymentDataModel.provider : str25, (i11 & 4096) != 0 ? p2MPostPaymentDataModel.deductedFromText : str26, (i11 & 8192) != 0 ? p2MPostPaymentDataModel.txnInfo : p2MTxnInfo, (i11 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? p2MPostPaymentDataModel.txnStartTimestamp : l10, (i11 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? p2MPostPaymentDataModel.isShowCode : z25);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getVia() {
        return this.via;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getMid() {
        return this.mid;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getIsOfflinePG() {
        return this.isOfflinePG;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getMerchantLogo() {
        return this.merchantLogo;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getIsBackPressOfflinePG() {
        return this.isBackPressOfflinePG;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getIsUpi() {
        return this.isUpi;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final BaseDataModel getResponse() {
        return this.response;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Bundle getSbBundle() {
        return this.sbBundle;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final boolean getIsFromMobileNumber() {
        return this.isFromMobileNumber;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getQrScanTime() {
        return this.qrScanTime;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getSuggestedInstrument() {
        return this.suggestedInstrument;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final boolean getIsFromRecent() {
        return this.isFromRecent;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final boolean getIsSingleApi() {
        return this.isSingleApi;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final boolean getIsLinkBasedPayment() {
        return this.isLinkBasedPayment;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getPageLoadType() {
        return this.pageLoadType;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final String getPageLoadTime() {
        return this.pageLoadTime;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final boolean getIsAmountAlreadyPresent() {
        return this.isAmountAlreadyPresent;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final String getScanResult() {
        return this.scanResult;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final boolean getIsStaticQrCode() {
        return this.isStaticQrCode;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final String getUsedInstrument() {
        return this.usedInstrument;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final String getLastUsedPayMode() {
        return this.lastUsedPayMode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component30, reason: from getter */
    public final String getUid() {
        return this.uid;
    }

    /* JADX INFO: renamed from: component31, reason: from getter */
    public final boolean getIsPcf() {
        return this.isPcf;
    }

    /* JADX INFO: renamed from: component32, reason: from getter */
    public final double getPcfAmount() {
        return this.pcfAmount;
    }

    /* JADX INFO: renamed from: component33, reason: from getter */
    public final String getAdditionalInfo() {
        return this.additionalInfo;
    }

    /* JADX INFO: renamed from: component34, reason: from getter */
    public final boolean getIsEmi() {
        return this.isEmi;
    }

    /* JADX INFO: renamed from: component35, reason: from getter */
    public final String getEmiMessage() {
        return this.emiMessage;
    }

    /* JADX INFO: renamed from: component36, reason: from getter */
    public final boolean getIsFromAppEvoke() {
        return this.isFromAppEvoke;
    }

    /* JADX INFO: renamed from: component37, reason: from getter */
    public final boolean getIsFromChat() {
        return this.isFromChat;
    }

    /* JADX INFO: renamed from: component38, reason: from getter */
    public final boolean getIsFromDeeplink() {
        return this.isFromDeeplink;
    }

    /* JADX INFO: renamed from: component39, reason: from getter */
    public final String getPayerVpa() {
        return this.payerVpa;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getVerifiedName() {
        return this.verifiedName;
    }

    /* JADX INFO: renamed from: component40, reason: from getter */
    public final String getPayeeVpa() {
        return this.payeeVpa;
    }

    /* JADX INFO: renamed from: component41, reason: from getter */
    public final Integer getLaunchFrom() {
        return this.launchFrom;
    }

    /* JADX INFO: renamed from: component42, reason: from getter */
    public final String getPayResponse() {
        return this.payResponse;
    }

    /* JADX INFO: renamed from: component43, reason: from getter */
    public final boolean getIsAutoFlashTxn() {
        return this.isAutoFlashTxn;
    }

    /* JADX INFO: renamed from: component44, reason: from getter */
    public final String getProvider() {
        return this.provider;
    }

    /* JADX INFO: renamed from: component45, reason: from getter */
    public final String getDeductedFromText() {
        return this.deductedFromText;
    }

    /* JADX INFO: renamed from: component46, reason: from getter */
    public final P2MTxnInfo getTxnInfo() {
        return this.txnInfo;
    }

    /* JADX INFO: renamed from: component47, reason: from getter */
    public final Long getTxnStartTimestamp() {
        return this.txnStartTimestamp;
    }

    /* JADX INFO: renamed from: component48, reason: from getter */
    public final boolean getIsShowCode() {
        return this.isShowCode;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getComment() {
        return this.comment;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPaymentMode() {
        return this.paymentMode;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getTagline() {
        return this.tagline;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    public final P2MPostPaymentDataModel copy(String via, String phoneNumber, String name, String verifiedName, String amount, String comment, String paymentMode, String tagline, String orderId, String mid, boolean isOfflinePG, String merchantLogo, boolean isBackPressOfflinePG, boolean isUpi, BaseDataModel response, Bundle sbBundle, boolean isFromMobileNumber, String qrScanTime, String suggestedInstrument, boolean isFromRecent, boolean isSingleApi, boolean isLinkBasedPayment, String pageLoadType, String pageLoadTime, boolean isAmountAlreadyPresent, String scanResult, boolean isStaticQrCode, String usedInstrument, String lastUsedPayMode, String uid, boolean isPcf, double pcfAmount, String additionalInfo, boolean isEmi, String emiMessage, boolean isFromAppEvoke, boolean isFromChat, boolean isFromDeeplink, String payerVpa, String payeeVpa, Integer launchFrom, String payResponse, boolean isAutoFlashTxn, String provider, String deductedFromText, P2MTxnInfo txnInfo, Long txnStartTimestamp, boolean isShowCode) {
        return new P2MPostPaymentDataModel(via, phoneNumber, name, verifiedName, amount, comment, paymentMode, tagline, orderId, mid, isOfflinePG, merchantLogo, isBackPressOfflinePG, isUpi, response, sbBundle, isFromMobileNumber, qrScanTime, suggestedInstrument, isFromRecent, isSingleApi, isLinkBasedPayment, pageLoadType, pageLoadTime, isAmountAlreadyPresent, scanResult, isStaticQrCode, usedInstrument, lastUsedPayMode, uid, isPcf, pcfAmount, additionalInfo, isEmi, emiMessage, isFromAppEvoke, isFromChat, isFromDeeplink, payerVpa, payeeVpa, launchFrom, payResponse, isAutoFlashTxn, provider, deductedFromText, txnInfo, txnStartTimestamp, isShowCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof P2MPostPaymentDataModel)) {
            return false;
        }
        P2MPostPaymentDataModel p2MPostPaymentDataModel = (P2MPostPaymentDataModel) other;
        return Intrinsics.areEqual(this.via, p2MPostPaymentDataModel.via) && Intrinsics.areEqual(this.phoneNumber, p2MPostPaymentDataModel.phoneNumber) && Intrinsics.areEqual(this.name, p2MPostPaymentDataModel.name) && Intrinsics.areEqual(this.verifiedName, p2MPostPaymentDataModel.verifiedName) && Intrinsics.areEqual(this.amount, p2MPostPaymentDataModel.amount) && Intrinsics.areEqual(this.comment, p2MPostPaymentDataModel.comment) && Intrinsics.areEqual(this.paymentMode, p2MPostPaymentDataModel.paymentMode) && Intrinsics.areEqual(this.tagline, p2MPostPaymentDataModel.tagline) && Intrinsics.areEqual(this.orderId, p2MPostPaymentDataModel.orderId) && Intrinsics.areEqual(this.mid, p2MPostPaymentDataModel.mid) && this.isOfflinePG == p2MPostPaymentDataModel.isOfflinePG && Intrinsics.areEqual(this.merchantLogo, p2MPostPaymentDataModel.merchantLogo) && this.isBackPressOfflinePG == p2MPostPaymentDataModel.isBackPressOfflinePG && this.isUpi == p2MPostPaymentDataModel.isUpi && Intrinsics.areEqual(this.response, p2MPostPaymentDataModel.response) && Intrinsics.areEqual(this.sbBundle, p2MPostPaymentDataModel.sbBundle) && this.isFromMobileNumber == p2MPostPaymentDataModel.isFromMobileNumber && Intrinsics.areEqual(this.qrScanTime, p2MPostPaymentDataModel.qrScanTime) && Intrinsics.areEqual(this.suggestedInstrument, p2MPostPaymentDataModel.suggestedInstrument) && this.isFromRecent == p2MPostPaymentDataModel.isFromRecent && this.isSingleApi == p2MPostPaymentDataModel.isSingleApi && this.isLinkBasedPayment == p2MPostPaymentDataModel.isLinkBasedPayment && Intrinsics.areEqual(this.pageLoadType, p2MPostPaymentDataModel.pageLoadType) && Intrinsics.areEqual(this.pageLoadTime, p2MPostPaymentDataModel.pageLoadTime) && this.isAmountAlreadyPresent == p2MPostPaymentDataModel.isAmountAlreadyPresent && Intrinsics.areEqual(this.scanResult, p2MPostPaymentDataModel.scanResult) && this.isStaticQrCode == p2MPostPaymentDataModel.isStaticQrCode && Intrinsics.areEqual(this.usedInstrument, p2MPostPaymentDataModel.usedInstrument) && Intrinsics.areEqual(this.lastUsedPayMode, p2MPostPaymentDataModel.lastUsedPayMode) && Intrinsics.areEqual(this.uid, p2MPostPaymentDataModel.uid) && this.isPcf == p2MPostPaymentDataModel.isPcf && Double.compare(this.pcfAmount, p2MPostPaymentDataModel.pcfAmount) == 0 && Intrinsics.areEqual(this.additionalInfo, p2MPostPaymentDataModel.additionalInfo) && this.isEmi == p2MPostPaymentDataModel.isEmi && Intrinsics.areEqual(this.emiMessage, p2MPostPaymentDataModel.emiMessage) && this.isFromAppEvoke == p2MPostPaymentDataModel.isFromAppEvoke && this.isFromChat == p2MPostPaymentDataModel.isFromChat && this.isFromDeeplink == p2MPostPaymentDataModel.isFromDeeplink && Intrinsics.areEqual(this.payerVpa, p2MPostPaymentDataModel.payerVpa) && Intrinsics.areEqual(this.payeeVpa, p2MPostPaymentDataModel.payeeVpa) && Intrinsics.areEqual(this.launchFrom, p2MPostPaymentDataModel.launchFrom) && Intrinsics.areEqual(this.payResponse, p2MPostPaymentDataModel.payResponse) && this.isAutoFlashTxn == p2MPostPaymentDataModel.isAutoFlashTxn && Intrinsics.areEqual(this.provider, p2MPostPaymentDataModel.provider) && Intrinsics.areEqual(this.deductedFromText, p2MPostPaymentDataModel.deductedFromText) && Intrinsics.areEqual(this.txnInfo, p2MPostPaymentDataModel.txnInfo) && Intrinsics.areEqual(this.txnStartTimestamp, p2MPostPaymentDataModel.txnStartTimestamp) && this.isShowCode == p2MPostPaymentDataModel.isShowCode;
    }

    public final String getAdditionalInfo() {
        return this.additionalInfo;
    }

    public final String getAmount() {
        return this.amount;
    }

    public final String getComment() {
        return this.comment;
    }

    public final String getDeductedFromText() {
        return this.deductedFromText;
    }

    public final String getEmiMessage() {
        return this.emiMessage;
    }

    public final String getLastUsedPayMode() {
        return this.lastUsedPayMode;
    }

    public final Integer getLaunchFrom() {
        return this.launchFrom;
    }

    public final String getMID() {
        P2MTxnInfo p2MTxnInfo = this.txnInfo;
        String mId = p2MTxnInfo != null ? p2MTxnInfo.getMId() : null;
        if (mId == null || mId.length() == 0) {
            return this.mid;
        }
        P2MTxnInfo p2MTxnInfo2 = this.txnInfo;
        if (p2MTxnInfo2 != null) {
            return p2MTxnInfo2.getMId();
        }
        return null;
    }

    public final String getMerchantDisplayName() {
        String str = this.name;
        return (str == null || StringsKt.isBlank(str)) ? MerchantBL.getMerchantInstance().getMerchantName() : this.name;
    }

    public final String getMerchantLogo() {
        return this.merchantLogo;
    }

    public final String getMid() {
        return this.mid;
    }

    public final String getName() {
        return this.name;
    }

    public final String getOrderID() {
        P2MTxnInfo p2MTxnInfo = this.txnInfo;
        String orderId = p2MTxnInfo != null ? p2MTxnInfo.getOrderId() : null;
        if (orderId == null || orderId.length() == 0) {
            return MerchantBL.getMerchantInstance().getOrderId();
        }
        P2MTxnInfo p2MTxnInfo2 = this.txnInfo;
        if (p2MTxnInfo2 != null) {
            return p2MTxnInfo2.getOrderId();
        }
        return null;
    }

    public final String getOrderId() {
        return this.orderId;
    }

    public final String getPageLoadTime() {
        return this.pageLoadTime;
    }

    public final String getPageLoadType() {
        return this.pageLoadType;
    }

    public final String getPayMode() {
        P2MTxnInfo p2MTxnInfo = this.txnInfo;
        String payMode = p2MTxnInfo != null ? p2MTxnInfo.getPayMode() : null;
        if (payMode == null || payMode.length() == 0) {
            return this.paymentMode;
        }
        P2MTxnInfo p2MTxnInfo2 = this.txnInfo;
        if (p2MTxnInfo2 != null) {
            return p2MTxnInfo2.getPayMode();
        }
        return null;
    }

    public final String getPayResponse() {
        return this.payResponse;
    }

    public final String getPayeeVpa() {
        return this.payeeVpa;
    }

    public final String getPayerVpa() {
        return this.payerVpa;
    }

    public final String getPaymentMode() {
        return this.paymentMode;
    }

    public final double getPcfAmount() {
        return this.pcfAmount;
    }

    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    public final String getProvider() {
        return this.provider;
    }

    public final String getQrScanTime() {
        return this.qrScanTime;
    }

    public final BaseDataModel getResponse() {
        return this.response;
    }

    public final Bundle getSbBundle() {
        return this.sbBundle;
    }

    public final String getScanResult() {
        return this.scanResult;
    }

    public final String getSuggestedInstrument() {
        return this.suggestedInstrument;
    }

    public final String getTagline() {
        return this.tagline;
    }

    public final String getTxnAmount() {
        P2MTxnInfo p2MTxnInfo;
        if (ConvenienceFeeController.INSTANCE.getInstance().isConvenienceFeeEnabled() && (p2MTxnInfo = this.txnInfo) != null) {
            double d10 = AmountFormatUtils.parseDouble(p2MTxnInfo != null ? p2MTxnInfo.getTxnAmount() : null);
            P2MTxnInfo p2MTxnInfo2 = this.txnInfo;
            p2MTxnInfo.setTxnAmount(String.valueOf(d10 + AmountFormatUtils.parseDouble(p2MTxnInfo2 != null ? p2MTxnInfo2.getChargeAmount() : null)));
        }
        P2MTxnInfo p2MTxnInfo3 = this.txnInfo;
        String txnAmount = p2MTxnInfo3 != null ? p2MTxnInfo3.getTxnAmount() : null;
        if (txnAmount == null || txnAmount.length() == 0) {
            return this.amount;
        }
        P2MTxnInfo p2MTxnInfo4 = this.txnInfo;
        if (p2MTxnInfo4 != null) {
            return p2MTxnInfo4.getTxnAmount();
        }
        return null;
    }

    public final P2MTxnInfo getTxnInfo() {
        return this.txnInfo;
    }

    public final Long getTxnStartTimestamp() {
        return this.txnStartTimestamp;
    }

    public final String getUid() {
        return this.uid;
    }

    public final String getUsedInstrument() {
        return this.usedInstrument;
    }

    public final String getVerifiedName() {
        return this.verifiedName;
    }

    public final String getVia() {
        return this.via;
    }

    public int hashCode() {
        String str = this.via;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.phoneNumber;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.name;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.verifiedName;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.amount;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.comment;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.paymentMode;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.tagline;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.orderId;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.mid;
        int iHashCode10 = (((iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31) + Boolean.hashCode(this.isOfflinePG)) * 31;
        String str11 = this.merchantLogo;
        int iHashCode11 = (((((iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31) + Boolean.hashCode(this.isBackPressOfflinePG)) * 31) + Boolean.hashCode(this.isUpi)) * 31;
        BaseDataModel baseDataModel = this.response;
        int iHashCode12 = (iHashCode11 + (baseDataModel == null ? 0 : baseDataModel.hashCode())) * 31;
        Bundle bundle = this.sbBundle;
        int iHashCode13 = (((iHashCode12 + (bundle == null ? 0 : bundle.hashCode())) * 31) + Boolean.hashCode(this.isFromMobileNumber)) * 31;
        String str12 = this.qrScanTime;
        int iHashCode14 = (iHashCode13 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.suggestedInstrument;
        int iHashCode15 = (((((((iHashCode14 + (str13 == null ? 0 : str13.hashCode())) * 31) + Boolean.hashCode(this.isFromRecent)) * 31) + Boolean.hashCode(this.isSingleApi)) * 31) + Boolean.hashCode(this.isLinkBasedPayment)) * 31;
        String str14 = this.pageLoadType;
        int iHashCode16 = (iHashCode15 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.pageLoadTime;
        int iHashCode17 = (((iHashCode16 + (str15 == null ? 0 : str15.hashCode())) * 31) + Boolean.hashCode(this.isAmountAlreadyPresent)) * 31;
        String str16 = this.scanResult;
        int iHashCode18 = (((iHashCode17 + (str16 == null ? 0 : str16.hashCode())) * 31) + Boolean.hashCode(this.isStaticQrCode)) * 31;
        String str17 = this.usedInstrument;
        int iHashCode19 = (iHashCode18 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.lastUsedPayMode;
        int iHashCode20 = (iHashCode19 + (str18 == null ? 0 : str18.hashCode())) * 31;
        String str19 = this.uid;
        int iHashCode21 = (((((iHashCode20 + (str19 == null ? 0 : str19.hashCode())) * 31) + Boolean.hashCode(this.isPcf)) * 31) + Double.hashCode(this.pcfAmount)) * 31;
        String str20 = this.additionalInfo;
        int iHashCode22 = (((iHashCode21 + (str20 == null ? 0 : str20.hashCode())) * 31) + Boolean.hashCode(this.isEmi)) * 31;
        String str21 = this.emiMessage;
        int iHashCode23 = (((((((iHashCode22 + (str21 == null ? 0 : str21.hashCode())) * 31) + Boolean.hashCode(this.isFromAppEvoke)) * 31) + Boolean.hashCode(this.isFromChat)) * 31) + Boolean.hashCode(this.isFromDeeplink)) * 31;
        String str22 = this.payerVpa;
        int iHashCode24 = (iHashCode23 + (str22 == null ? 0 : str22.hashCode())) * 31;
        String str23 = this.payeeVpa;
        int iHashCode25 = (iHashCode24 + (str23 == null ? 0 : str23.hashCode())) * 31;
        Integer num = this.launchFrom;
        int iHashCode26 = (iHashCode25 + (num == null ? 0 : num.hashCode())) * 31;
        String str24 = this.payResponse;
        int iHashCode27 = (((iHashCode26 + (str24 == null ? 0 : str24.hashCode())) * 31) + Boolean.hashCode(this.isAutoFlashTxn)) * 31;
        String str25 = this.provider;
        int iHashCode28 = (iHashCode27 + (str25 == null ? 0 : str25.hashCode())) * 31;
        String str26 = this.deductedFromText;
        int iHashCode29 = (iHashCode28 + (str26 == null ? 0 : str26.hashCode())) * 31;
        P2MTxnInfo p2MTxnInfo = this.txnInfo;
        int iHashCode30 = (iHashCode29 + (p2MTxnInfo == null ? 0 : p2MTxnInfo.hashCode())) * 31;
        Long l10 = this.txnStartTimestamp;
        return ((iHashCode30 + (l10 != null ? l10.hashCode() : 0)) * 31) + Boolean.hashCode(this.isShowCode);
    }

    public final boolean isAmountAlreadyPresent() {
        return this.isAmountAlreadyPresent;
    }

    public final boolean isAutoFlashTxn() {
        return this.isAutoFlashTxn;
    }

    public final boolean isBackPressOfflinePG() {
        return this.isBackPressOfflinePG;
    }

    public final boolean isEmi() {
        return this.isEmi;
    }

    public final boolean isFromAppEvoke() {
        return this.isFromAppEvoke;
    }

    public final boolean isFromChat() {
        return this.isFromChat;
    }

    public final boolean isFromDeeplink() {
        return this.isFromDeeplink;
    }

    public final boolean isFromMobileNumber() {
        return this.isFromMobileNumber;
    }

    public final boolean isFromRecent() {
        return this.isFromRecent;
    }

    public final boolean isLinkBasedPayment() {
        return this.isLinkBasedPayment;
    }

    public final boolean isOfflinePG() {
        return this.isOfflinePG;
    }

    public final boolean isPcf() {
        return this.isPcf;
    }

    public final boolean isShowCode() {
        return this.isShowCode;
    }

    public final boolean isSingleApi() {
        return this.isSingleApi;
    }

    public final boolean isStaticQrCode() {
        return this.isStaticQrCode;
    }

    public final boolean isUpi() {
        return this.isUpi;
    }

    public final void setAdditionalInfo(String str) {
        this.additionalInfo = str;
    }

    public final void setAmount(String str) {
        this.amount = str;
    }

    public final void setAmountAlreadyPresent(boolean z10) {
        this.isAmountAlreadyPresent = z10;
    }

    public final void setAutoFlashTxn(boolean z10) {
        this.isAutoFlashTxn = z10;
    }

    public final void setBackPressOfflinePG(boolean z10) {
        this.isBackPressOfflinePG = z10;
    }

    public final void setComment(String str) {
        this.comment = str;
    }

    public final void setDeductedFromText(String str) {
        this.deductedFromText = str;
    }

    public final void setEmi(boolean z10) {
        this.isEmi = z10;
    }

    public final void setEmiMessage(String str) {
        this.emiMessage = str;
    }

    public final void setFromAppEvoke(boolean z10) {
        this.isFromAppEvoke = z10;
    }

    public final void setFromChat(boolean z10) {
        this.isFromChat = z10;
    }

    public final void setFromDeeplink(boolean z10) {
        this.isFromDeeplink = z10;
    }

    public final void setFromMobileNumber(boolean z10) {
        this.isFromMobileNumber = z10;
    }

    public final void setFromRecent(boolean z10) {
        this.isFromRecent = z10;
    }

    public final void setLastUsedPayMode(String str) {
        this.lastUsedPayMode = str;
    }

    public final void setLaunchFrom(Integer num) {
        this.launchFrom = num;
    }

    public final void setLinkBasedPayment(boolean z10) {
        this.isLinkBasedPayment = z10;
    }

    public final void setMerchantLogo(String str) {
        this.merchantLogo = str;
    }

    public final void setMid(String str) {
        this.mid = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setOfflinePG(boolean z10) {
        this.isOfflinePG = z10;
    }

    public final void setOrderId(String str) {
        this.orderId = str;
    }

    public final void setPageLoadTime(String str) {
        this.pageLoadTime = str;
    }

    public final void setPageLoadType(String str) {
        this.pageLoadType = str;
    }

    public final void setPayResponse(String str) {
        this.payResponse = str;
    }

    public final void setPayeeVpa(String str) {
        this.payeeVpa = str;
    }

    public final void setPayerVpa(String str) {
        this.payerVpa = str;
    }

    public final void setPaymentMode(String str) {
        this.paymentMode = str;
    }

    public final void setPcf(boolean z10) {
        this.isPcf = z10;
    }

    public final void setPcfAmount(double d10) {
        this.pcfAmount = d10;
    }

    public final void setPhoneNumber(String str) {
        this.phoneNumber = str;
    }

    public final void setProvider(String str) {
        this.provider = str;
    }

    public final void setQrScanTime(String str) {
        this.qrScanTime = str;
    }

    public final void setResponse(BaseDataModel baseDataModel) {
        this.response = baseDataModel;
    }

    public final void setSbBundle(Bundle bundle) {
        this.sbBundle = bundle;
    }

    public final void setScanResult(String str) {
        this.scanResult = str;
    }

    public final void setShowCode(boolean z10) {
        this.isShowCode = z10;
    }

    public final void setSingleApi(boolean z10) {
        this.isSingleApi = z10;
    }

    public final void setStaticQrCode(boolean z10) {
        this.isStaticQrCode = z10;
    }

    public final void setSuggestedInstrument(String str) {
        this.suggestedInstrument = str;
    }

    public final void setTagline(String str) {
        this.tagline = str;
    }

    public final void setTxnInfo(P2MTxnInfo p2MTxnInfo) {
        this.txnInfo = p2MTxnInfo;
    }

    public final void setTxnStartTimestamp(Long l10) {
        this.txnStartTimestamp = l10;
    }

    public final void setUid(String str) {
        this.uid = str;
    }

    public final void setUpi(boolean z10) {
        this.isUpi = z10;
    }

    public final void setUsedInstrument(String str) {
        this.usedInstrument = str;
    }

    public final void setVerifiedName(String str) {
        this.verifiedName = str;
    }

    public final void setVia(String str) {
        this.via = str;
    }

    public String toString() {
        return "P2MPostPaymentDataModel(via=" + this.via + ", phoneNumber=" + this.phoneNumber + ", name=" + this.name + ", verifiedName=" + this.verifiedName + ", amount=" + this.amount + ", comment=" + this.comment + ", paymentMode=" + this.paymentMode + ", tagline=" + this.tagline + ", orderId=" + this.orderId + ", mid=" + this.mid + ", isOfflinePG=" + this.isOfflinePG + ", merchantLogo=" + this.merchantLogo + ", isBackPressOfflinePG=" + this.isBackPressOfflinePG + ", isUpi=" + this.isUpi + ", response=" + this.response + ", sbBundle=" + this.sbBundle + ", isFromMobileNumber=" + this.isFromMobileNumber + ", qrScanTime=" + this.qrScanTime + ", suggestedInstrument=" + this.suggestedInstrument + ", isFromRecent=" + this.isFromRecent + ", isSingleApi=" + this.isSingleApi + ", isLinkBasedPayment=" + this.isLinkBasedPayment + ", pageLoadType=" + this.pageLoadType + ", pageLoadTime=" + this.pageLoadTime + ", isAmountAlreadyPresent=" + this.isAmountAlreadyPresent + ", scanResult=" + this.scanResult + ", isStaticQrCode=" + this.isStaticQrCode + ", usedInstrument=" + this.usedInstrument + ", lastUsedPayMode=" + this.lastUsedPayMode + ", uid=" + this.uid + ", isPcf=" + this.isPcf + ", pcfAmount=" + this.pcfAmount + ", additionalInfo=" + this.additionalInfo + ", isEmi=" + this.isEmi + ", emiMessage=" + this.emiMessage + ", isFromAppEvoke=" + this.isFromAppEvoke + ", isFromChat=" + this.isFromChat + ", isFromDeeplink=" + this.isFromDeeplink + ", payerVpa=" + this.payerVpa + ", payeeVpa=" + this.payeeVpa + ", launchFrom=" + this.launchFrom + ", payResponse=" + this.payResponse + ", isAutoFlashTxn=" + this.isAutoFlashTxn + ", provider=" + this.provider + ", deductedFromText=" + this.deductedFromText + ", txnInfo=" + this.txnInfo + ", txnStartTimestamp=" + this.txnStartTimestamp + ", isShowCode=" + this.isShowCode + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ P2MPostPaymentDataModel(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, boolean z10, String str11, boolean z11, boolean z12, BaseDataModel baseDataModel, Bundle bundle, boolean z13, String str12, String str13, boolean z14, boolean z15, boolean z16, String str14, String str15, boolean z17, String str16, boolean z18, String str17, String str18, String str19, boolean z19, double d10, String str20, boolean z20, String str21, boolean z21, boolean z22, boolean z23, String str22, String str23, Integer num, String str24, boolean z24, String str25, String str26, P2MTxnInfo p2MTxnInfo, Long l10, boolean z25, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        String str27 = (i10 & 1) != 0 ? null : str;
        this(str27, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? null : str7, (i10 & 128) != 0 ? null : str8, (i10 & 256) != 0 ? null : str9, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str10, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? false : z10, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str11, (i10 & 4096) != 0 ? false : z11, (i10 & 8192) != 0 ? false : z12, (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : baseDataModel, (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? null : bundle, (i10 & 65536) != 0 ? false : z13, (i10 & 131072) != 0 ? null : str12, (i10 & 262144) != 0 ? null : str13, (i10 & 524288) != 0 ? false : z14, (i10 & 1048576) != 0 ? false : z15, (i10 & 2097152) != 0 ? false : z16, (i10 & 4194304) != 0 ? null : str14, (i10 & 8388608) != 0 ? null : str15, (i10 & 16777216) != 0 ? false : z17, (i10 & 33554432) != 0 ? null : str16, (i10 & 67108864) != 0 ? false : z18, (i10 & 134217728) != 0 ? null : str17, (i10 & 268435456) != 0 ? null : str18, (i10 & 536870912) != 0 ? null : str19, (i10 & 1073741824) != 0 ? false : z19, (i10 & Integer.MIN_VALUE) != 0 ? 0.0d : d10, (i11 & 1) != 0 ? null : str20, (i11 & 2) != 0 ? false : z20, (i11 & 4) != 0 ? null : str21, (i11 & 8) != 0 ? false : z21, (i11 & 16) != 0 ? false : z22, (i11 & 32) != 0 ? false : z23, (i11 & 64) != 0 ? null : str22, (i11 & 128) != 0 ? null : str23, (i11 & 256) != 0 ? null : num, (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str24, (i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? false : z24, (i11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str25, (i11 & 4096) != 0 ? null : str26, (i11 & 8192) != 0 ? null : p2MTxnInfo, (i11 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : l10, (i11 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? false : z25);
    }

    public P2MPostPaymentDataModel(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, boolean z10, String str11, boolean z11, boolean z12, BaseDataModel baseDataModel, Bundle bundle, boolean z13, String str12, String str13, boolean z14, boolean z15, boolean z16, String str14, String str15, boolean z17, String str16, boolean z18, String str17, String str18, String str19, boolean z19, double d10, String str20, boolean z20, String str21, boolean z21, boolean z22, boolean z23, String str22, String str23, Integer num, String str24, boolean z24, String str25, String str26, P2MTxnInfo p2MTxnInfo, Long l10, boolean z25) {
        this.via = str;
        this.phoneNumber = str2;
        this.name = str3;
        this.verifiedName = str4;
        this.amount = str5;
        this.comment = str6;
        this.paymentMode = str7;
        this.tagline = str8;
        this.orderId = str9;
        this.mid = str10;
        this.isOfflinePG = z10;
        this.merchantLogo = str11;
        this.isBackPressOfflinePG = z11;
        this.isUpi = z12;
        this.response = baseDataModel;
        this.sbBundle = bundle;
        this.isFromMobileNumber = z13;
        this.qrScanTime = str12;
        this.suggestedInstrument = str13;
        this.isFromRecent = z14;
        this.isSingleApi = z15;
        this.isLinkBasedPayment = z16;
        this.pageLoadType = str14;
        this.pageLoadTime = str15;
        this.isAmountAlreadyPresent = z17;
        this.scanResult = str16;
        this.isStaticQrCode = z18;
        this.usedInstrument = str17;
        this.lastUsedPayMode = str18;
        this.uid = str19;
        this.isPcf = z19;
        this.pcfAmount = d10;
        this.additionalInfo = str20;
        this.isEmi = z20;
        this.emiMessage = str21;
        this.isFromAppEvoke = z21;
        this.isFromChat = z22;
        this.isFromDeeplink = z23;
        this.payerVpa = str22;
        this.payeeVpa = str23;
        this.launchFrom = num;
        this.payResponse = str24;
        this.isAutoFlashTxn = z24;
        this.provider = str25;
        this.deductedFromText = str26;
        this.txnInfo = p2MTxnInfo;
        this.txnStartTimestamp = l10;
        this.isShowCode = z25;
    }
}
