package net.one97.paytm.pluginupi.common.model.transaction;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import easypay.manager.Constants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.offline_pg.pgTransactionRequest.CJRPGTransactionRequestUtils;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.ViewHolderFactory;

/* JADX INFO: renamed from: net.one97.paytm.pluginupi.common.model.transaction.IMpOqqn, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001a\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b0\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\bP\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B©\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u0006\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 \u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0006\u0012\u001c\b\u0002\u0010&\u001a\u0016\u0012\u0004\u0012\u00020$\u0018\u00010#j\n\u0012\u0004\u0012\u00020$\u0018\u0001`%\u0012\u001c\b\u0002\u0010'\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010#j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`%\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010(\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010+\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b.\u0010/J\u0018\u00100\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b0\u00101J\u0012\u00102\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b2\u00103J\u0012\u00104\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b4\u00103J\u0012\u00105\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b5\u00103J\u0012\u00106\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b6\u00103J\u0012\u00107\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b7\u00103J\u0012\u00108\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b8\u00103J\u0012\u00109\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b9\u00103J\u0012\u0010:\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b:\u00103J\u0012\u0010;\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b;\u00103J\u0012\u0010<\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b<\u00103J\u0012\u0010=\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b=\u00103J\u0012\u0010>\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b>\u00103J\u0012\u0010?\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b?\u00103J\u0012\u0010@\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b@\u00103J\u0012\u0010A\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\bA\u00103J\u0012\u0010B\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\bB\u00103J\u0012\u0010C\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\bC\u00103J\u0012\u0010D\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\bD\u00103J\u0018\u0010E\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\bE\u00101J\u0012\u0010F\u001a\u0004\u0018\u00010\u001bHÆ\u0003¢\u0006\u0004\bF\u0010GJ\u0012\u0010H\u001a\u0004\u0018\u00010\u001dHÆ\u0003¢\u0006\u0004\bH\u0010IJ\u0010\u0010J\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\bJ\u00103J\u0012\u0010K\u001a\u0004\u0018\u00010 HÆ\u0003¢\u0006\u0004\bK\u0010LJ\u0012\u0010M\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\bM\u00103J$\u0010N\u001a\u0016\u0012\u0004\u0012\u00020$\u0018\u00010#j\n\u0012\u0004\u0012\u00020$\u0018\u0001`%HÆ\u0003¢\u0006\u0004\bN\u0010OJ$\u0010P\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010#j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`%HÆ\u0003¢\u0006\u0004\bP\u0010OJ\u0012\u0010Q\u001a\u0004\u0018\u00010(HÆ\u0003¢\u0006\u0004\bQ\u0010RJ\u0012\u0010S\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\bS\u00103J\u0012\u0010T\u001a\u0004\u0018\u00010+HÆ\u0003¢\u0006\u0004\bT\u0010UJ\u0012\u0010V\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\bV\u00103J²\u0003\u0010W\u001a\u00020\u00002\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00032\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\b\u0002\u0010\u001f\u001a\u00020\u00062\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00062\u001c\b\u0002\u0010&\u001a\u0016\u0012\u0004\u0012\u00020$\u0018\u00010#j\n\u0012\u0004\u0012\u00020$\u0018\u0001`%2\u001c\b\u0002\u0010'\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010#j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`%2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010(2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010,\u001a\u0004\u0018\u00010+2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\bW\u0010XJ\u0010\u0010Y\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\bY\u00103J\u0010\u0010Z\u001a\u00020(HÖ\u0001¢\u0006\u0004\bZ\u0010[J\u001a\u0010_\u001a\u00020^2\b\u0010]\u001a\u0004\u0018\u00010\\HÖ\u0003¢\u0006\u0004\b_\u0010`R\"\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010a\u001a\u0004\bb\u00101R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010c\u001a\u0004\bd\u00103\"\u0004\be\u0010fR$\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010c\u001a\u0004\bg\u00103\"\u0004\bh\u0010fR$\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010c\u001a\u0004\bi\u00103\"\u0004\bj\u0010fR$\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010c\u001a\u0004\bk\u00103\"\u0004\bl\u0010fR$\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010c\u001a\u0004\bm\u00103\"\u0004\bn\u0010fR$\u0010\f\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010c\u001a\u0004\bo\u00103\"\u0004\bp\u0010fR$\u0010\r\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010c\u001a\u0004\bq\u00103\"\u0004\br\u0010fR$\u0010\u000e\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010c\u001a\u0004\bs\u00103\"\u0004\bt\u0010fR$\u0010\u000f\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010c\u001a\u0004\bu\u00103\"\u0004\bv\u0010fR$\u0010\u0010\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010c\u001a\u0004\bw\u00103\"\u0004\bx\u0010fR$\u0010\u0011\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010c\u001a\u0004\by\u00103\"\u0004\bz\u0010fR$\u0010\u0012\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010c\u001a\u0004\b{\u00103\"\u0004\b|\u0010fR$\u0010\u0013\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010c\u001a\u0004\b}\u00103\"\u0004\b~\u0010fR%\u0010\u0014\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0013\n\u0004\b\u0014\u0010c\u001a\u0004\b\u007f\u00103\"\u0005\b\u0080\u0001\u0010fR&\u0010\u0015\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0004\b\u0015\u0010c\u001a\u0005\b\u0081\u0001\u00103\"\u0005\b\u0082\u0001\u0010fR&\u0010\u0016\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0004\b\u0016\u0010c\u001a\u0005\b\u0083\u0001\u00103\"\u0005\b\u0084\u0001\u0010fR&\u0010\u0017\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0004\b\u0017\u0010c\u001a\u0005\b\u0085\u0001\u00103\"\u0005\b\u0086\u0001\u0010fR&\u0010\u0018\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0004\b\u0018\u0010c\u001a\u0005\b\u0087\u0001\u00103\"\u0005\b\u0088\u0001\u0010fR-\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0004\b\u001a\u0010a\u001a\u0005\b\u0089\u0001\u00101\"\u0006\b\u008a\u0001\u0010\u008b\u0001R(\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b\u001c\u0010\u008c\u0001\u001a\u0005\b\u008d\u0001\u0010G\"\u0006\b\u008e\u0001\u0010\u008f\u0001R(\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b\u001e\u0010\u0090\u0001\u001a\u0005\b\u0091\u0001\u0010I\"\u0006\b\u0092\u0001\u0010\u0093\u0001R$\u0010\u001f\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0004\b\u001f\u0010c\u001a\u0005\b\u0094\u0001\u00103\"\u0005\b\u0095\u0001\u0010fR(\u0010!\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b!\u0010\u0096\u0001\u001a\u0005\b\u0097\u0001\u0010L\"\u0006\b\u0098\u0001\u0010\u0099\u0001R&\u0010\"\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0004\b\"\u0010c\u001a\u0005\b\u009a\u0001\u00103\"\u0005\b\u009b\u0001\u0010fR:\u0010&\u001a\u0016\u0012\u0004\u0012\u00020$\u0018\u00010#j\n\u0012\u0004\u0012\u00020$\u0018\u0001`%8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b&\u0010\u009c\u0001\u001a\u0005\b\u009d\u0001\u0010O\"\u0006\b\u009e\u0001\u0010\u009f\u0001R:\u0010'\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010#j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`%8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b'\u0010\u009c\u0001\u001a\u0005\b \u0001\u0010O\"\u0006\b¡\u0001\u0010\u009f\u0001R(\u0010)\u001a\u0004\u0018\u00010(8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b)\u0010¢\u0001\u001a\u0005\b£\u0001\u0010R\"\u0006\b¤\u0001\u0010¥\u0001R&\u0010*\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0004\b*\u0010c\u001a\u0005\b¦\u0001\u00103\"\u0005\b§\u0001\u0010fR(\u0010,\u001a\u0004\u0018\u00010+8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b,\u0010¨\u0001\u001a\u0005\b©\u0001\u0010U\"\u0006\bª\u0001\u0010«\u0001R&\u0010-\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0004\b-\u0010c\u001a\u0005\b¬\u0001\u00103\"\u0005\b\u00ad\u0001\u0010f¨\u0006®\u0001"}, d2 = {"Lnet/one97/paytm/pluginupi/common/model/transaction/IMpOqqn;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "", "", "Lnet/one97/paytm/pluginupi/common/model/transaction/Conditions;", "conditions", "", "vpaId", "bankAccountNumber", "maskedAccountNumber", p524r4.HicDZW.KEY_ACC_REF_ID, "pspName", "ifscCode", Constants.EVENTS_BANK_NAME, ScanNPayPaymentsConstants.KEY_PAYMENT_TYPE, SFConstants.UPI_LITE_BALANCE, CJRConstants.PASS_ACCT_TYPE, ViewHolderFactory.TYPE_TEXT_HEADER, "subHeading", "paymentInstrumentStatus", "mpinSet", "totalBalancePreExpansionDescription", "totalBalanceNarration", "totalBalance", "paymentMode", "Lnet/one97/paytm/pluginupi/common/model/transaction/MY3jR;", "totalBalanceDetails", "Lnet/one97/paytm/pluginupi/common/model/transaction/JQAVH;", "sourceDetailsDTO", "Lnet/one97/paytm/pluginupi/common/model/transaction/Lx1jI;", "sourceInfoMsgDTO", "sourcePaymentIdentifier", "Lnet/one97/paytm/pluginupi/common/model/transaction/U080F;", "sourceMetaDetails", "logoUrl", "Ljava/util/ArrayList;", "Lnet/one97/paytm/pluginupi/common/model/transaction/LNd998w;", "Lkotlin/collections/ArrayList;", CJRPGTransactionRequestUtils.PAYER_CREDS_ALLOWED, p497q7.SFMiYa.INTENT_OFFER_LIST, "", "originalIndexKey", "ruleCode", "Lnet/one97/paytm/pluginupi/common/model/transaction/SourceCTA;", "srcCta", "style", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lnet/one97/paytm/pluginupi/common/model/transaction/JQAVH;Lnet/one97/paytm/pluginupi/common/model/transaction/Lx1jI;Ljava/lang/String;Lnet/one97/paytm/pluginupi/common/model/transaction/U080F;Ljava/lang/String;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/lang/Integer;Ljava/lang/String;Lnet/one97/paytm/pluginupi/common/model/transaction/SourceCTA;Ljava/lang/String;)V", "component1", "()Ljava/util/List;", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "()Lnet/one97/paytm/pluginupi/common/model/transaction/JQAVH;", "component22", "()Lnet/one97/paytm/pluginupi/common/model/transaction/Lx1jI;", "component23", "component24", "()Lnet/one97/paytm/pluginupi/common/model/transaction/U080F;", "component25", "component26", "()Ljava/util/ArrayList;", "component27", "component28", "()Ljava/lang/Integer;", "component29", "component30", "()Lnet/one97/paytm/pluginupi/common/model/transaction/SourceCTA;", "component31", "copy", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lnet/one97/paytm/pluginupi/common/model/transaction/JQAVH;Lnet/one97/paytm/pluginupi/common/model/transaction/Lx1jI;Ljava/lang/String;Lnet/one97/paytm/pluginupi/common/model/transaction/U080F;Ljava/lang/String;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/lang/Integer;Ljava/lang/String;Lnet/one97/paytm/pluginupi/common/model/transaction/SourceCTA;Ljava/lang/String;)Lnet/one97/paytm/pluginupi/common/model/transaction/IMpOqqn;", "toString", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getConditions", "Ljava/lang/String;", "getVpaId", "setVpaId", "(Ljava/lang/String;)V", "getBankAccountNumber", "setBankAccountNumber", "getMaskedAccountNumber", "setMaskedAccountNumber", "getAccRefId", "setAccRefId", "getPspName", "setPspName", "getIfscCode", "setIfscCode", "getBankName", "setBankName", "getPaymentType", "setPaymentType", "getBalance", "setBalance", "getAccountType", "setAccountType", "getHeading", "setHeading", "getSubHeading", "setSubHeading", "getPaymentInstrumentStatus", "setPaymentInstrumentStatus", "getMpinSet", "setMpinSet", "getTotalBalancePreExpansionDescription", "setTotalBalancePreExpansionDescription", "getTotalBalanceNarration", "setTotalBalanceNarration", "getTotalBalance", "setTotalBalance", "getPaymentMode", "setPaymentMode", "getTotalBalanceDetails", "setTotalBalanceDetails", "(Ljava/util/List;)V", "Lnet/one97/paytm/pluginupi/common/model/transaction/JQAVH;", "getSourceDetailsDTO", "setSourceDetailsDTO", "(Lnet/one97/paytm/pluginupi/common/model/transaction/JQAVH;)V", "Lnet/one97/paytm/pluginupi/common/model/transaction/Lx1jI;", "getSourceInfoMsgDTO", "setSourceInfoMsgDTO", "(Lnet/one97/paytm/pluginupi/common/model/transaction/Lx1jI;)V", "getSourcePaymentIdentifier", "setSourcePaymentIdentifier", "Lnet/one97/paytm/pluginupi/common/model/transaction/U080F;", "getSourceMetaDetails", "setSourceMetaDetails", "(Lnet/one97/paytm/pluginupi/common/model/transaction/U080F;)V", "getLogoUrl", "setLogoUrl", "Ljava/util/ArrayList;", "getCredsAllowed", "setCredsAllowed", "(Ljava/util/ArrayList;)V", "getOffers", "setOffers", "Ljava/lang/Integer;", "getOriginalIndexKey", "setOriginalIndexKey", "(Ljava/lang/Integer;)V", "getRuleCode", "setRuleCode", "Lnet/one97/paytm/pluginupi/common/model/transaction/SourceCTA;", "getSrcCta", "setSrcCta", "(Lnet/one97/paytm/pluginupi/common/model/transaction/SourceCTA;)V", "getStyle", "setStyle", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SourcePayment extends net.one97.paytm.pluginupi.common.model.SFMiYa implements Cloneable {
    public static final int $stable = 8;

    @SerializedName(p524r4.HicDZW.KEY_ACC_REF_ID)
    private String accRefId;

    @SerializedName(CJRConstants.PASS_ACCT_TYPE)
    private String accountType;

    @SerializedName(SFConstants.UPI_LITE_BALANCE)
    private String balance;

    @SerializedName("bankAccountNumber")
    private String bankAccountNumber;

    @SerializedName(Constants.EVENTS_BANK_NAME)
    private String bankName;

    @SerializedName("condition")
    private final List<Conditions> conditions;

    @SerializedName(CJRPGTransactionRequestUtils.PAYER_CREDS_ALLOWED)
    private ArrayList<CredsAllowed> credsAllowed;

    @SerializedName(ViewHolderFactory.TYPE_TEXT_HEADER)
    private String heading;

    @SerializedName("ifscCode")
    private String ifscCode;

    @SerializedName("bankLogoUrl")
    private String logoUrl;

    @SerializedName("maskedAccountNumber")
    private String maskedAccountNumber;

    @SerializedName("mpinSet")
    private String mpinSet;

    @SerializedName(p497q7.SFMiYa.INTENT_OFFER_LIST)
    private ArrayList<String> offers;

    @SerializedName("priority")
    private Integer originalIndexKey;

    @SerializedName("paymentInstrumentStatus")
    private String paymentInstrumentStatus;

    @SerializedName("paymentMode")
    private String paymentMode;

    @SerializedName(ScanNPayPaymentsConstants.KEY_PAYMENT_TYPE)
    private String paymentType;

    @SerializedName("pspName")
    private String pspName;

    @SerializedName("ruleCode")
    private String ruleCode;

    @SerializedName("sourceDetails")
    private InstrumentDetailsDTO sourceDetailsDTO;

    @SerializedName("sourceInfoMessage")
    private InstrumentInfoDTO sourceInfoMsgDTO;

    @SerializedName("sourceMeta")
    private MetaDetails sourceMetaDetails;

    @SerializedName("sourcePaymentIdentifier")
    private String sourcePaymentIdentifier;

    @SerializedName("srcCta")
    private SourceCTA srcCta;

    @SerializedName("style")
    private String style;

    @SerializedName("subHeading")
    private String subHeading;

    @SerializedName("totalBalance")
    private String totalBalance;

    @SerializedName("totalBalanceDetails")
    private List<BalanceDetails> totalBalanceDetails;

    @SerializedName("totalBalanceNarration")
    private String totalBalanceNarration;

    @SerializedName("totalBalancePreExpansionDescription")
    private String totalBalancePreExpansionDescription;

    @SerializedName("vpaId")
    private String vpaId;

    public SourcePayment() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, IntCompanionObject.MAX_VALUE, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SourcePayment copy$default(SourcePayment sourcePayment, List list, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, List list2, InstrumentDetailsDTO instrumentDetailsDTO, InstrumentInfoDTO instrumentInfoDTO, String str19, MetaDetails metaDetails, String str20, ArrayList arrayList, ArrayList arrayList2, Integer num, String str21, SourceCTA sourceCTA, String str22, int i10, Object obj) {
        String str23;
        SourceCTA sourceCTA2;
        List list3 = (i10 & 1) != 0 ? sourcePayment.conditions : list;
        String str24 = (i10 & 2) != 0 ? sourcePayment.vpaId : str;
        String str25 = (i10 & 4) != 0 ? sourcePayment.bankAccountNumber : str2;
        String str26 = (i10 & 8) != 0 ? sourcePayment.maskedAccountNumber : str3;
        String str27 = (i10 & 16) != 0 ? sourcePayment.accRefId : str4;
        String str28 = (i10 & 32) != 0 ? sourcePayment.pspName : str5;
        String str29 = (i10 & 64) != 0 ? sourcePayment.ifscCode : str6;
        String str30 = (i10 & 128) != 0 ? sourcePayment.bankName : str7;
        String str31 = (i10 & 256) != 0 ? sourcePayment.paymentType : str8;
        String str32 = (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? sourcePayment.balance : str9;
        String str33 = (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? sourcePayment.accountType : str10;
        String str34 = (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? sourcePayment.heading : str11;
        String str35 = (i10 & 4096) != 0 ? sourcePayment.subHeading : str12;
        String str36 = (i10 & 8192) != 0 ? sourcePayment.paymentInstrumentStatus : str13;
        List list4 = list3;
        String str37 = (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? sourcePayment.mpinSet : str14;
        String str38 = (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? sourcePayment.totalBalancePreExpansionDescription : str15;
        String str39 = (i10 & 65536) != 0 ? sourcePayment.totalBalanceNarration : str16;
        String str40 = (i10 & 131072) != 0 ? sourcePayment.totalBalance : str17;
        String str41 = (i10 & 262144) != 0 ? sourcePayment.paymentMode : str18;
        List list5 = (i10 & 524288) != 0 ? sourcePayment.totalBalanceDetails : list2;
        InstrumentDetailsDTO instrumentDetailsDTO2 = (i10 & 1048576) != 0 ? sourcePayment.sourceDetailsDTO : instrumentDetailsDTO;
        InstrumentInfoDTO instrumentInfoDTO2 = (i10 & 2097152) != 0 ? sourcePayment.sourceInfoMsgDTO : instrumentInfoDTO;
        String str42 = (i10 & 4194304) != 0 ? sourcePayment.sourcePaymentIdentifier : str19;
        MetaDetails metaDetails2 = (i10 & 8388608) != 0 ? sourcePayment.sourceMetaDetails : metaDetails;
        String str43 = (i10 & 16777216) != 0 ? sourcePayment.logoUrl : str20;
        ArrayList arrayList3 = (i10 & 33554432) != 0 ? sourcePayment.credsAllowed : arrayList;
        ArrayList arrayList4 = (i10 & 67108864) != 0 ? sourcePayment.offers : arrayList2;
        Integer num2 = (i10 & 134217728) != 0 ? sourcePayment.originalIndexKey : num;
        String str44 = (i10 & 268435456) != 0 ? sourcePayment.ruleCode : str21;
        SourceCTA sourceCTA3 = (i10 & 536870912) != 0 ? sourcePayment.srcCta : sourceCTA;
        if ((i10 & 1073741824) != 0) {
            sourceCTA2 = sourceCTA3;
            str23 = sourcePayment.style;
        } else {
            str23 = str22;
            sourceCTA2 = sourceCTA3;
        }
        return sourcePayment.copy(list4, str24, str25, str26, str27, str28, str29, str30, str31, str32, str33, str34, str35, str36, str37, str38, str39, str40, str41, list5, instrumentDetailsDTO2, instrumentInfoDTO2, str42, metaDetails2, str43, arrayList3, arrayList4, num2, str44, sourceCTA2, str23);
    }

    public Object clone() {
        return super.clone();
    }

    public final List<Conditions> component1() {
        return this.conditions;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getBalance() {
        return this.balance;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getAccountType() {
        return this.accountType;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getSubHeading() {
        return this.subHeading;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getPaymentInstrumentStatus() {
        return this.paymentInstrumentStatus;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getMpinSet() {
        return this.mpinSet;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getTotalBalancePreExpansionDescription() {
        return this.totalBalancePreExpansionDescription;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getTotalBalanceNarration() {
        return this.totalBalanceNarration;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getTotalBalance() {
        return this.totalBalance;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getPaymentMode() {
        return this.paymentMode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getVpaId() {
        return this.vpaId;
    }

    public final List<BalanceDetails> component20() {
        return this.totalBalanceDetails;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final InstrumentDetailsDTO getSourceDetailsDTO() {
        return this.sourceDetailsDTO;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final InstrumentInfoDTO getSourceInfoMsgDTO() {
        return this.sourceInfoMsgDTO;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getSourcePaymentIdentifier() {
        return this.sourcePaymentIdentifier;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final MetaDetails getSourceMetaDetails() {
        return this.sourceMetaDetails;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final String getLogoUrl() {
        return this.logoUrl;
    }

    public final ArrayList<CredsAllowed> component26() {
        return this.credsAllowed;
    }

    public final ArrayList<String> component27() {
        return this.offers;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final Integer getOriginalIndexKey() {
        return this.originalIndexKey;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final String getRuleCode() {
        return this.ruleCode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBankAccountNumber() {
        return this.bankAccountNumber;
    }

    /* JADX INFO: renamed from: component30, reason: from getter */
    public final SourceCTA getSrcCta() {
        return this.srcCta;
    }

    /* JADX INFO: renamed from: component31, reason: from getter */
    public final String getStyle() {
        return this.style;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getMaskedAccountNumber() {
        return this.maskedAccountNumber;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAccRefId() {
        return this.accRefId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPspName() {
        return this.pspName;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getIfscCode() {
        return this.ifscCode;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getBankName() {
        return this.bankName;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getPaymentType() {
        return this.paymentType;
    }

    public final SourcePayment copy(List<Conditions> conditions, String vpaId, String bankAccountNumber, String maskedAccountNumber, String accRefId, String pspName, String ifscCode, String bankName, String paymentType, String balance, String accountType, String heading, String subHeading, String paymentInstrumentStatus, String mpinSet, String totalBalancePreExpansionDescription, String totalBalanceNarration, String totalBalance, String paymentMode, List<BalanceDetails> totalBalanceDetails, InstrumentDetailsDTO sourceDetailsDTO, InstrumentInfoDTO sourceInfoMsgDTO, String sourcePaymentIdentifier, MetaDetails sourceMetaDetails, String logoUrl, ArrayList<CredsAllowed> credsAllowed, ArrayList<String> offers, Integer originalIndexKey, String ruleCode, SourceCTA srcCta, String style) {
        Intrinsics.checkNotNullParameter(sourcePaymentIdentifier, "sourcePaymentIdentifier");
        return new SourcePayment(conditions, vpaId, bankAccountNumber, maskedAccountNumber, accRefId, pspName, ifscCode, bankName, paymentType, balance, accountType, heading, subHeading, paymentInstrumentStatus, mpinSet, totalBalancePreExpansionDescription, totalBalanceNarration, totalBalance, paymentMode, totalBalanceDetails, sourceDetailsDTO, sourceInfoMsgDTO, sourcePaymentIdentifier, sourceMetaDetails, logoUrl, credsAllowed, offers, originalIndexKey, ruleCode, srcCta, style);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SourcePayment)) {
            return false;
        }
        SourcePayment sourcePayment = (SourcePayment) other;
        return Intrinsics.areEqual(this.conditions, sourcePayment.conditions) && Intrinsics.areEqual(this.vpaId, sourcePayment.vpaId) && Intrinsics.areEqual(this.bankAccountNumber, sourcePayment.bankAccountNumber) && Intrinsics.areEqual(this.maskedAccountNumber, sourcePayment.maskedAccountNumber) && Intrinsics.areEqual(this.accRefId, sourcePayment.accRefId) && Intrinsics.areEqual(this.pspName, sourcePayment.pspName) && Intrinsics.areEqual(this.ifscCode, sourcePayment.ifscCode) && Intrinsics.areEqual(this.bankName, sourcePayment.bankName) && Intrinsics.areEqual(this.paymentType, sourcePayment.paymentType) && Intrinsics.areEqual(this.balance, sourcePayment.balance) && Intrinsics.areEqual(this.accountType, sourcePayment.accountType) && Intrinsics.areEqual(this.heading, sourcePayment.heading) && Intrinsics.areEqual(this.subHeading, sourcePayment.subHeading) && Intrinsics.areEqual(this.paymentInstrumentStatus, sourcePayment.paymentInstrumentStatus) && Intrinsics.areEqual(this.mpinSet, sourcePayment.mpinSet) && Intrinsics.areEqual(this.totalBalancePreExpansionDescription, sourcePayment.totalBalancePreExpansionDescription) && Intrinsics.areEqual(this.totalBalanceNarration, sourcePayment.totalBalanceNarration) && Intrinsics.areEqual(this.totalBalance, sourcePayment.totalBalance) && Intrinsics.areEqual(this.paymentMode, sourcePayment.paymentMode) && Intrinsics.areEqual(this.totalBalanceDetails, sourcePayment.totalBalanceDetails) && Intrinsics.areEqual(this.sourceDetailsDTO, sourcePayment.sourceDetailsDTO) && Intrinsics.areEqual(this.sourceInfoMsgDTO, sourcePayment.sourceInfoMsgDTO) && Intrinsics.areEqual(this.sourcePaymentIdentifier, sourcePayment.sourcePaymentIdentifier) && Intrinsics.areEqual(this.sourceMetaDetails, sourcePayment.sourceMetaDetails) && Intrinsics.areEqual(this.logoUrl, sourcePayment.logoUrl) && Intrinsics.areEqual(this.credsAllowed, sourcePayment.credsAllowed) && Intrinsics.areEqual(this.offers, sourcePayment.offers) && Intrinsics.areEqual(this.originalIndexKey, sourcePayment.originalIndexKey) && Intrinsics.areEqual(this.ruleCode, sourcePayment.ruleCode) && Intrinsics.areEqual(this.srcCta, sourcePayment.srcCta) && Intrinsics.areEqual(this.style, sourcePayment.style);
    }

    public final String getAccRefId() {
        return this.accRefId;
    }

    public final String getAccountType() {
        return this.accountType;
    }

    public final String getBalance() {
        return this.balance;
    }

    public final String getBankAccountNumber() {
        return this.bankAccountNumber;
    }

    public final String getBankName() {
        return this.bankName;
    }

    public final List<Conditions> getConditions() {
        return this.conditions;
    }

    public final ArrayList<CredsAllowed> getCredsAllowed() {
        return this.credsAllowed;
    }

    public final String getHeading() {
        return this.heading;
    }

    public final String getIfscCode() {
        return this.ifscCode;
    }

    public final String getLogoUrl() {
        return this.logoUrl;
    }

    public final String getMaskedAccountNumber() {
        return this.maskedAccountNumber;
    }

    public final String getMpinSet() {
        return this.mpinSet;
    }

    public final ArrayList<String> getOffers() {
        return this.offers;
    }

    public final Integer getOriginalIndexKey() {
        return this.originalIndexKey;
    }

    public final String getPaymentInstrumentStatus() {
        return this.paymentInstrumentStatus;
    }

    public final String getPaymentMode() {
        return this.paymentMode;
    }

    public final String getPaymentType() {
        return this.paymentType;
    }

    public final String getPspName() {
        return this.pspName;
    }

    public final String getRuleCode() {
        return this.ruleCode;
    }

    public final InstrumentDetailsDTO getSourceDetailsDTO() {
        return this.sourceDetailsDTO;
    }

    public final InstrumentInfoDTO getSourceInfoMsgDTO() {
        return this.sourceInfoMsgDTO;
    }

    public final MetaDetails getSourceMetaDetails() {
        return this.sourceMetaDetails;
    }

    public final String getSourcePaymentIdentifier() {
        return this.sourcePaymentIdentifier;
    }

    public final SourceCTA getSrcCta() {
        return this.srcCta;
    }

    public final String getStyle() {
        return this.style;
    }

    public final String getSubHeading() {
        return this.subHeading;
    }

    public final String getTotalBalance() {
        return this.totalBalance;
    }

    public final List<BalanceDetails> getTotalBalanceDetails() {
        return this.totalBalanceDetails;
    }

    public final String getTotalBalanceNarration() {
        return this.totalBalanceNarration;
    }

    public final String getTotalBalancePreExpansionDescription() {
        return this.totalBalancePreExpansionDescription;
    }

    public final String getVpaId() {
        return this.vpaId;
    }

    public int hashCode() {
        List<Conditions> list = this.conditions;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.vpaId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.bankAccountNumber;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.maskedAccountNumber;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.accRefId;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.pspName;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.ifscCode;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.bankName;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.paymentType;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.balance;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.accountType;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.heading;
        int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.subHeading;
        int iHashCode13 = (iHashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.paymentInstrumentStatus;
        int iHashCode14 = (iHashCode13 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.mpinSet;
        int iHashCode15 = (iHashCode14 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.totalBalancePreExpansionDescription;
        int iHashCode16 = (iHashCode15 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.totalBalanceNarration;
        int iHashCode17 = (iHashCode16 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.totalBalance;
        int iHashCode18 = (iHashCode17 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.paymentMode;
        int iHashCode19 = (iHashCode18 + (str18 == null ? 0 : str18.hashCode())) * 31;
        List<BalanceDetails> list2 = this.totalBalanceDetails;
        int iHashCode20 = (iHashCode19 + (list2 == null ? 0 : list2.hashCode())) * 31;
        InstrumentDetailsDTO instrumentDetailsDTO = this.sourceDetailsDTO;
        int iHashCode21 = (iHashCode20 + (instrumentDetailsDTO == null ? 0 : instrumentDetailsDTO.hashCode())) * 31;
        InstrumentInfoDTO instrumentInfoDTO = this.sourceInfoMsgDTO;
        int iHashCode22 = (((iHashCode21 + (instrumentInfoDTO == null ? 0 : instrumentInfoDTO.hashCode())) * 31) + this.sourcePaymentIdentifier.hashCode()) * 31;
        MetaDetails metaDetails = this.sourceMetaDetails;
        int iHashCode23 = (iHashCode22 + (metaDetails == null ? 0 : metaDetails.hashCode())) * 31;
        String str19 = this.logoUrl;
        int iHashCode24 = (iHashCode23 + (str19 == null ? 0 : str19.hashCode())) * 31;
        ArrayList<CredsAllowed> arrayList = this.credsAllowed;
        int iHashCode25 = (iHashCode24 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        ArrayList<String> arrayList2 = this.offers;
        int iHashCode26 = (iHashCode25 + (arrayList2 == null ? 0 : arrayList2.hashCode())) * 31;
        Integer num = this.originalIndexKey;
        int iHashCode27 = (iHashCode26 + (num == null ? 0 : num.hashCode())) * 31;
        String str20 = this.ruleCode;
        int iHashCode28 = (iHashCode27 + (str20 == null ? 0 : str20.hashCode())) * 31;
        SourceCTA sourceCTA = this.srcCta;
        int iHashCode29 = (iHashCode28 + (sourceCTA == null ? 0 : sourceCTA.hashCode())) * 31;
        String str21 = this.style;
        return iHashCode29 + (str21 != null ? str21.hashCode() : 0);
    }

    public final void setAccRefId(String str) {
        this.accRefId = str;
    }

    public final void setAccountType(String str) {
        this.accountType = str;
    }

    public final void setBalance(String str) {
        this.balance = str;
    }

    public final void setBankAccountNumber(String str) {
        this.bankAccountNumber = str;
    }

    public final void setBankName(String str) {
        this.bankName = str;
    }

    public final void setCredsAllowed(ArrayList<CredsAllowed> arrayList) {
        this.credsAllowed = arrayList;
    }

    public final void setHeading(String str) {
        this.heading = str;
    }

    public final void setIfscCode(String str) {
        this.ifscCode = str;
    }

    public final void setLogoUrl(String str) {
        this.logoUrl = str;
    }

    public final void setMaskedAccountNumber(String str) {
        this.maskedAccountNumber = str;
    }

    public final void setMpinSet(String str) {
        this.mpinSet = str;
    }

    public final void setOffers(ArrayList<String> arrayList) {
        this.offers = arrayList;
    }

    public final void setOriginalIndexKey(Integer num) {
        this.originalIndexKey = num;
    }

    public final void setPaymentInstrumentStatus(String str) {
        this.paymentInstrumentStatus = str;
    }

    public final void setPaymentMode(String str) {
        this.paymentMode = str;
    }

    public final void setPaymentType(String str) {
        this.paymentType = str;
    }

    public final void setPspName(String str) {
        this.pspName = str;
    }

    public final void setRuleCode(String str) {
        this.ruleCode = str;
    }

    public final void setSourceDetailsDTO(InstrumentDetailsDTO instrumentDetailsDTO) {
        this.sourceDetailsDTO = instrumentDetailsDTO;
    }

    public final void setSourceInfoMsgDTO(InstrumentInfoDTO instrumentInfoDTO) {
        this.sourceInfoMsgDTO = instrumentInfoDTO;
    }

    public final void setSourceMetaDetails(MetaDetails metaDetails) {
        this.sourceMetaDetails = metaDetails;
    }

    public final void setSourcePaymentIdentifier(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sourcePaymentIdentifier = str;
    }

    public final void setSrcCta(SourceCTA sourceCTA) {
        this.srcCta = sourceCTA;
    }

    public final void setStyle(String str) {
        this.style = str;
    }

    public final void setSubHeading(String str) {
        this.subHeading = str;
    }

    public final void setTotalBalance(String str) {
        this.totalBalance = str;
    }

    public final void setTotalBalanceDetails(List<BalanceDetails> list) {
        this.totalBalanceDetails = list;
    }

    public final void setTotalBalanceNarration(String str) {
        this.totalBalanceNarration = str;
    }

    public final void setTotalBalancePreExpansionDescription(String str) {
        this.totalBalancePreExpansionDescription = str;
    }

    public final void setVpaId(String str) {
        this.vpaId = str;
    }

    public String toString() {
        return "SourcePayment(conditions=" + this.conditions + ", vpaId=" + this.vpaId + ", bankAccountNumber=" + this.bankAccountNumber + ", maskedAccountNumber=" + this.maskedAccountNumber + ", accRefId=" + this.accRefId + ", pspName=" + this.pspName + ", ifscCode=" + this.ifscCode + ", bankName=" + this.bankName + ", paymentType=" + this.paymentType + ", balance=" + this.balance + ", accountType=" + this.accountType + ", heading=" + this.heading + ", subHeading=" + this.subHeading + ", paymentInstrumentStatus=" + this.paymentInstrumentStatus + ", mpinSet=" + this.mpinSet + ", totalBalancePreExpansionDescription=" + this.totalBalancePreExpansionDescription + ", totalBalanceNarration=" + this.totalBalanceNarration + ", totalBalance=" + this.totalBalance + ", paymentMode=" + this.paymentMode + ", totalBalanceDetails=" + this.totalBalanceDetails + ", sourceDetailsDTO=" + this.sourceDetailsDTO + ", sourceInfoMsgDTO=" + this.sourceInfoMsgDTO + ", sourcePaymentIdentifier=" + this.sourcePaymentIdentifier + ", sourceMetaDetails=" + this.sourceMetaDetails + ", logoUrl=" + this.logoUrl + ", credsAllowed=" + this.credsAllowed + ", offers=" + this.offers + ", originalIndexKey=" + this.originalIndexKey + ", ruleCode=" + this.ruleCode + ", srcCta=" + this.srcCta + ", style=" + this.style + ")";
    }

    public /* synthetic */ SourcePayment(List list, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, List list2, InstrumentDetailsDTO instrumentDetailsDTO, InstrumentInfoDTO instrumentInfoDTO, String str19, MetaDetails metaDetails, String str20, ArrayList arrayList, ArrayList arrayList2, Integer num, String str21, SourceCTA sourceCTA, String str22, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : list, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? null : str4, (i10 & 32) != 0 ? null : str5, (i10 & 64) != 0 ? null : str6, (i10 & 128) != 0 ? null : str7, (i10 & 256) != 0 ? null : str8, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str9, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str10, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str11, (i10 & 4096) != 0 ? null : str12, (i10 & 8192) != 0 ? "ENABLED" : str13, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : str14, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? null : str15, (i10 & 65536) != 0 ? null : str16, (i10 & 131072) != 0 ? null : str17, (i10 & 262144) != 0 ? null : str18, (i10 & 524288) != 0 ? null : list2, (i10 & 1048576) != 0 ? null : instrumentDetailsDTO, (i10 & 2097152) != 0 ? null : instrumentInfoDTO, (i10 & 4194304) != 0 ? "" : str19, (i10 & 8388608) != 0 ? null : metaDetails, (i10 & 16777216) != 0 ? null : str20, (i10 & 33554432) != 0 ? null : arrayList, (i10 & 67108864) != 0 ? null : arrayList2, (i10 & 134217728) != 0 ? null : num, (i10 & 268435456) != 0 ? null : str21, (i10 & 536870912) != 0 ? null : sourceCTA, (i10 & 1073741824) != 0 ? null : str22);
    }

    public SourcePayment(List<Conditions> list, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, List<BalanceDetails> list2, InstrumentDetailsDTO instrumentDetailsDTO, InstrumentInfoDTO instrumentInfoDTO, String sourcePaymentIdentifier, MetaDetails metaDetails, String str19, ArrayList<CredsAllowed> arrayList, ArrayList<String> arrayList2, Integer num, String str20, SourceCTA sourceCTA, String str21) {
        Intrinsics.checkNotNullParameter(sourcePaymentIdentifier, "sourcePaymentIdentifier");
        this.conditions = list;
        this.vpaId = str;
        this.bankAccountNumber = str2;
        this.maskedAccountNumber = str3;
        this.accRefId = str4;
        this.pspName = str5;
        this.ifscCode = str6;
        this.bankName = str7;
        this.paymentType = str8;
        this.balance = str9;
        this.accountType = str10;
        this.heading = str11;
        this.subHeading = str12;
        this.paymentInstrumentStatus = str13;
        this.mpinSet = str14;
        this.totalBalancePreExpansionDescription = str15;
        this.totalBalanceNarration = str16;
        this.totalBalance = str17;
        this.paymentMode = str18;
        this.totalBalanceDetails = list2;
        this.sourceDetailsDTO = instrumentDetailsDTO;
        this.sourceInfoMsgDTO = instrumentInfoDTO;
        this.sourcePaymentIdentifier = sourcePaymentIdentifier;
        this.sourceMetaDetails = metaDetails;
        this.logoUrl = str19;
        this.credsAllowed = arrayList;
        this.offers = arrayList2;
        this.originalIndexKey = num;
        this.ruleCode = str20;
        this.srcCta = sourceCTA;
        this.style = str21;
    }
}
