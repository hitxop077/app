package com.paytm.sprint.sdk.sdui.engine;

import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.Map;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000_\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0003\b\u0080\u0001\b\u0087\b\u0018\u00002\u00020\u0001Bý\u0004\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010#\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010(\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010*\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010,\u001a\u00020\u0003\u0012\b\b\u0002\u0010-\u001a\u00020\u0003\u0012\b\b\u0002\u0010.\u001a\u00020\u0003\u0012\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u00100\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u00101\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u00102\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u00104\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u00105\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u00106\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u00107\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u00108\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u00109\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010:\u001a\u00020\u0003\u0012\n\b\u0002\u0010;\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010<\u001a\u00020\u0003\u0012\n\b\u0002\u0010=\u001a\u0004\u0018\u00010>\u0012\b\b\u0002\u0010?\u001a\u00020\u0003\u0012\u0016\b\u0002\u0010@\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0018\u00010A¢\u0006\u0004\bB\u0010CJ\n\u0010\u0086\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010\u0087\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010\u0088\u0001\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0089\u0001\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010IJ\u0011\u0010\u008a\u0001\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010IJ\u0011\u0010\u008b\u0001\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010MJ\f\u0010\u008c\u0001\u001a\u0004\u0018\u00010\fHÆ\u0003J\u0011\u0010\u008d\u0001\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010MJ\f\u0010\u008e\u0001\u001a\u0004\u0018\u00010\fHÆ\u0003J\u0011\u0010\u008f\u0001\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010MJ\f\u0010\u0090\u0001\u001a\u0004\u0018\u00010\fHÆ\u0003J\u0011\u0010\u0091\u0001\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010MJ\f\u0010\u0092\u0001\u001a\u0004\u0018\u00010\fHÆ\u0003J\u0011\u0010\u0093\u0001\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010MJ\f\u0010\u0094\u0001\u001a\u0004\u0018\u00010\fHÆ\u0003J\u0011\u0010\u0095\u0001\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010MJ\u0011\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010IJ\f\u0010\u0097\u0001\u001a\u0004\u0018\u00010\u0018HÆ\u0003J\f\u0010\u0098\u0001\u001a\u0004\u0018\u00010\u0018HÆ\u0003J\f\u0010\u0099\u0001\u001a\u0004\u0018\u00010\fHÆ\u0003J\f\u0010\u009a\u0001\u001a\u0004\u0018\u00010\u001cHÆ\u0003J\u0011\u0010\u009b\u0001\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010MJ\u0011\u0010\u009c\u0001\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010MJ\u0011\u0010\u009d\u0001\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010MJ\u0011\u0010\u009e\u0001\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010MJ\u0011\u0010\u009f\u0001\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010MJ\f\u0010 \u0001\u001a\u0004\u0018\u00010#HÆ\u0003J\f\u0010¡\u0001\u001a\u0004\u0018\u00010\fHÆ\u0003J\u0011\u0010¢\u0001\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010IJ\f\u0010£\u0001\u001a\u0004\u0018\u00010\fHÆ\u0003J\f\u0010¤\u0001\u001a\u0004\u0018\u00010(HÆ\u0003J\f\u0010¥\u0001\u001a\u0004\u0018\u00010*HÆ\u0003J\u0011\u0010¦\u0001\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010IJ\n\u0010§\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010¨\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010©\u0001\u001a\u00020\u0003HÆ\u0003J\u0011\u0010ª\u0001\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010MJ\f\u0010«\u0001\u001a\u0004\u0018\u00010\fHÆ\u0003J\u0011\u0010¬\u0001\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010MJ\f\u0010\u00ad\u0001\u001a\u0004\u0018\u00010\fHÆ\u0003J\u0011\u0010®\u0001\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010IJ\f\u0010¯\u0001\u001a\u0004\u0018\u00010\fHÆ\u0003J\u0011\u0010°\u0001\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010IJ\f\u0010±\u0001\u001a\u0004\u0018\u00010\fHÆ\u0003J\u0011\u0010²\u0001\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010IJ\f\u0010³\u0001\u001a\u0004\u0018\u00010\fHÆ\u0003J\f\u0010´\u0001\u001a\u0004\u0018\u00010\fHÆ\u0003J\n\u0010µ\u0001\u001a\u00020\u0003HÆ\u0003J\u0011\u0010¶\u0001\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010IJ\n\u0010·\u0001\u001a\u00020\u0003HÆ\u0003J\f\u0010¸\u0001\u001a\u0004\u0018\u00010>HÆ\u0003J\n\u0010¹\u0001\u001a\u00020\u0003HÆ\u0003J\u0018\u0010º\u0001\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0018\u00010AHÆ\u0003J\u0086\u0005\u0010»\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010#2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010(2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010*2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010,\u001a\u00020\u00032\b\b\u0002\u0010-\u001a\u00020\u00032\b\b\u0002\u0010.\u001a\u00020\u00032\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\n2\n\b\u0002\u00100\u001a\u0004\u0018\u00010\f2\n\b\u0002\u00101\u001a\u0004\u0018\u00010\n2\n\b\u0002\u00102\u001a\u0004\u0018\u00010\f2\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u00104\u001a\u0004\u0018\u00010\f2\n\b\u0002\u00105\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u00106\u001a\u0004\u0018\u00010\f2\n\b\u0002\u00107\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u00108\u001a\u0004\u0018\u00010\f2\n\b\u0002\u00109\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010:\u001a\u00020\u00032\n\b\u0002\u0010;\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010<\u001a\u00020\u00032\n\b\u0002\u0010=\u001a\u0004\u0018\u00010>2\b\b\u0002\u0010?\u001a\u00020\u00032\u0016\b\u0002\u0010@\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0018\u00010AHÆ\u0001¢\u0006\u0003\u0010¼\u0001J\u0015\u0010½\u0001\u001a\u00020\u00032\t\u0010¾\u0001\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\n\u0010¿\u0001\u001a\u00020\nHÖ\u0001J\n\u0010À\u0001\u001a\u00020\fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bD\u0010ER\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bF\u0010ER\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bG\u0010ER\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010J\u001a\u0004\bH\u0010IR\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010J\u001a\u0004\bK\u0010IR\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010N\u001a\u0004\bL\u0010MR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\bO\u0010PR\u0015\u0010\r\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010N\u001a\u0004\bQ\u0010MR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\bR\u0010PR\u0015\u0010\u000f\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010N\u001a\u0004\bS\u0010MR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\bT\u0010PR\u0015\u0010\u0011\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010N\u001a\u0004\bU\u0010MR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\bV\u0010PR\u0015\u0010\u0013\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010N\u001a\u0004\bW\u0010MR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\bX\u0010PR\u0015\u0010\u0015\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010N\u001a\u0004\bY\u0010MR\u0015\u0010\u0016\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010J\u001a\u0004\bZ\u0010IR\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\b\n\u0000\u001a\u0004\b[\u0010\\R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\b\n\u0000\u001a\u0004\b]\u0010\\R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b^\u0010PR\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u001c¢\u0006\b\n\u0000\u001a\u0004\b_\u0010`R\u0015\u0010\u001d\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010N\u001a\u0004\ba\u0010MR\u0015\u0010\u001e\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010N\u001a\u0004\bb\u0010MR\u0015\u0010\u001f\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010N\u001a\u0004\bc\u0010MR\u0015\u0010 \u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010N\u001a\u0004\bd\u0010MR\u0015\u0010!\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010N\u001a\u0004\be\u0010MR\u0013\u0010\"\u001a\u0004\u0018\u00010#¢\u0006\b\n\u0000\u001a\u0004\bf\u0010gR\u0013\u0010$\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\bh\u0010PR\u0015\u0010%\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010J\u001a\u0004\bi\u0010IR\u0013\u0010&\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\bj\u0010PR\u0013\u0010'\u001a\u0004\u0018\u00010(¢\u0006\b\n\u0000\u001a\u0004\bk\u0010lR\u0013\u0010)\u001a\u0004\u0018\u00010*¢\u0006\b\n\u0000\u001a\u0004\bm\u0010nR\u0015\u0010+\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010J\u001a\u0004\bo\u0010IR\u0011\u0010,\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bp\u0010ER\u0011\u0010-\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bq\u0010ER\u0011\u0010.\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\br\u0010ER\u0015\u0010/\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010N\u001a\u0004\bs\u0010MR\u0013\u00100\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\bt\u0010PR\u0015\u00101\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010N\u001a\u0004\bu\u0010MR\u0013\u00102\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\bv\u0010PR\u0015\u00103\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010J\u001a\u0004\bw\u0010IR\u0013\u00104\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\bx\u0010PR\u0015\u00105\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010J\u001a\u0004\by\u0010IR\u0013\u00106\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\bz\u0010PR\u0015\u00107\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010J\u001a\u0004\b{\u0010IR\u0013\u00108\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b|\u0010PR\u0013\u00109\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b}\u0010PR\u0011\u0010:\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b~\u0010ER\u0015\u0010;\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010J\u001a\u0004\b\u007f\u0010IR\u0012\u0010<\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0080\u0001\u0010ER\u0015\u0010=\u001a\u0004\u0018\u00010>¢\u0006\n\n\u0000\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001R\u0012\u0010?\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0083\u0001\u0010ER!\u0010@\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0018\u00010A¢\u0006\n\n\u0000\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001¨\u0006Á\u0001"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;", "", "fillMaxWidth", "", "fillMaxHeight", "fillMaxSize", "widthPercent", "", "heightPercent", p497q7.SFMiYa.WIDTH, "", "widthBind", "", "height", "heightBind", "maxHeight", "maxHeightBind", "minHeight", "minHeightBind", "defaultMinHeight", "defaultMinHeightBind", "size", "weight", "padding", "Lcom/paytm/sprint/sdk/sdui/engine/PaddingValues;", "margin", "background", "gradient", "Lcom/paytm/sprint/sdk/sdui/engine/GradientValues;", "cornerRadius", "cornerRadiusTopStart", "cornerRadiusTopEnd", "cornerRadiusBottomStart", "cornerRadiusBottomEnd", "border", "Lcom/paytm/sprint/sdk/sdui/engine/BorderValues;", "clickId", "alpha", "alphaBind", "shadow", "Lcom/paytm/sprint/sdk/sdui/engine/ShadowValues;", "materialStyle", "Lcom/paytm/sprint/sdk/sdui/engine/MaterialStyle;", "aspectRatio", "wrapContentWidth", "wrapContentHeight", "wrapContentSize", "offsetX", "offsetXBind", "offsetY", "offsetYBind", "rotate", "rotateBind", "scaleX", "scaleXBind", "scaleY", "scaleYBind", "align", "matchParentSize", "zIndex", "clipToBounds", "pressFeedback", "Lcom/paytm/sprint/sdk/sdui/engine/PressFeedbackValues;", "hasTemplatePlaceholders", "bindings", "", "<init>", "(ZZZLjava/lang/Float;Ljava/lang/Float;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Float;Lcom/paytm/sprint/sdk/sdui/engine/PaddingValues;Lcom/paytm/sprint/sdk/sdui/engine/PaddingValues;Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/engine/GradientValues;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/paytm/sprint/sdk/sdui/engine/BorderValues;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/engine/ShadowValues;Lcom/paytm/sprint/sdk/sdui/engine/MaterialStyle;Ljava/lang/Float;ZZZLjava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Float;ZLcom/paytm/sprint/sdk/sdui/engine/PressFeedbackValues;ZLjava/util/Map;)V", "getFillMaxWidth", "()Z", "getFillMaxHeight", "getFillMaxSize", "getWidthPercent", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getHeightPercent", "getWidth", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getWidthBind", "()Ljava/lang/String;", "getHeight", "getHeightBind", "getMaxHeight", "getMaxHeightBind", "getMinHeight", "getMinHeightBind", "getDefaultMinHeight", "getDefaultMinHeightBind", "getSize", "getWeight", "getPadding", "()Lcom/paytm/sprint/sdk/sdui/engine/PaddingValues;", "getMargin", "getBackground", "getGradient", "()Lcom/paytm/sprint/sdk/sdui/engine/GradientValues;", "getCornerRadius", "getCornerRadiusTopStart", "getCornerRadiusTopEnd", "getCornerRadiusBottomStart", "getCornerRadiusBottomEnd", "getBorder", "()Lcom/paytm/sprint/sdk/sdui/engine/BorderValues;", "getClickId", "getAlpha", "getAlphaBind", "getShadow", "()Lcom/paytm/sprint/sdk/sdui/engine/ShadowValues;", "getMaterialStyle", "()Lcom/paytm/sprint/sdk/sdui/engine/MaterialStyle;", "getAspectRatio", "getWrapContentWidth", "getWrapContentHeight", "getWrapContentSize", "getOffsetX", "getOffsetXBind", "getOffsetY", "getOffsetYBind", "getRotate", "getRotateBind", "getScaleX", "getScaleXBind", "getScaleY", "getScaleYBind", "getAlign", "getMatchParentSize", "getZIndex", "getClipToBounds", "getPressFeedback", "()Lcom/paytm/sprint/sdk/sdui/engine/PressFeedbackValues;", "getHasTemplatePlaceholders", "getBindings", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "component37", "component38", "component39", "component40", "component41", "component42", "component43", "component44", "component45", "component46", "component47", "component48", "component49", "component50", "component51", "component52", "component53", "copy", "(ZZZLjava/lang/Float;Ljava/lang/Float;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Float;Lcom/paytm/sprint/sdk/sdui/engine/PaddingValues;Lcom/paytm/sprint/sdk/sdui/engine/PaddingValues;Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/engine/GradientValues;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/paytm/sprint/sdk/sdui/engine/BorderValues;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/engine/ShadowValues;Lcom/paytm/sprint/sdk/sdui/engine/MaterialStyle;Ljava/lang/Float;ZZZLjava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Float;ZLcom/paytm/sprint/sdk/sdui/engine/PressFeedbackValues;ZLjava/util/Map;)Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ComponentModifier {
    public static final int $stable = 0;
    private final String align;
    private final Float alpha;
    private final String alphaBind;
    private final Float aspectRatio;
    private final String background;
    private final Map<String, String> bindings;
    private final BorderValues border;
    private final String clickId;
    private final boolean clipToBounds;
    private final Integer cornerRadius;
    private final Integer cornerRadiusBottomEnd;
    private final Integer cornerRadiusBottomStart;
    private final Integer cornerRadiusTopEnd;
    private final Integer cornerRadiusTopStart;
    private final Integer defaultMinHeight;
    private final String defaultMinHeightBind;
    private final boolean fillMaxHeight;
    private final boolean fillMaxSize;
    private final boolean fillMaxWidth;
    private final GradientValues gradient;
    private final boolean hasTemplatePlaceholders;
    private final Integer height;
    private final String heightBind;
    private final Float heightPercent;
    private final PaddingValues margin;
    private final boolean matchParentSize;
    private final MaterialStyle materialStyle;
    private final Integer maxHeight;
    private final String maxHeightBind;
    private final Integer minHeight;
    private final String minHeightBind;
    private final Integer offsetX;
    private final String offsetXBind;
    private final Integer offsetY;
    private final String offsetYBind;
    private final PaddingValues padding;
    private final PressFeedbackValues pressFeedback;
    private final Float rotate;
    private final String rotateBind;
    private final Float scaleX;
    private final String scaleXBind;
    private final Float scaleY;
    private final String scaleYBind;
    private final ShadowValues shadow;
    private final Integer size;
    private final Float weight;
    private final Integer width;
    private final String widthBind;
    private final Float widthPercent;
    private final boolean wrapContentHeight;
    private final boolean wrapContentSize;
    private final boolean wrapContentWidth;
    private final Float zIndex;

    public ComponentModifier() {
        this(false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, false, null, false, null, -1, 2097151, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getFillMaxWidth() {
        return this.fillMaxWidth;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Integer getMaxHeight() {
        return this.maxHeight;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getMaxHeightBind() {
        return this.maxHeightBind;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Integer getMinHeight() {
        return this.minHeight;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getMinHeightBind() {
        return this.minHeightBind;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Integer getDefaultMinHeight() {
        return this.defaultMinHeight;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getDefaultMinHeightBind() {
        return this.defaultMinHeightBind;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Integer getSize() {
        return this.size;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final Float getWeight() {
        return this.weight;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final PaddingValues getPadding() {
        return this.padding;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final PaddingValues getMargin() {
        return this.margin;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getFillMaxHeight() {
        return this.fillMaxHeight;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getBackground() {
        return this.background;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final GradientValues getGradient() {
        return this.gradient;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final Integer getCornerRadius() {
        return this.cornerRadius;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final Integer getCornerRadiusTopStart() {
        return this.cornerRadiusTopStart;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final Integer getCornerRadiusTopEnd() {
        return this.cornerRadiusTopEnd;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final Integer getCornerRadiusBottomStart() {
        return this.cornerRadiusBottomStart;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final Integer getCornerRadiusBottomEnd() {
        return this.cornerRadiusBottomEnd;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final BorderValues getBorder() {
        return this.border;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final String getClickId() {
        return this.clickId;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final Float getAlpha() {
        return this.alpha;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getFillMaxSize() {
        return this.fillMaxSize;
    }

    /* JADX INFO: renamed from: component30, reason: from getter */
    public final String getAlphaBind() {
        return this.alphaBind;
    }

    /* JADX INFO: renamed from: component31, reason: from getter */
    public final ShadowValues getShadow() {
        return this.shadow;
    }

    /* JADX INFO: renamed from: component32, reason: from getter */
    public final MaterialStyle getMaterialStyle() {
        return this.materialStyle;
    }

    /* JADX INFO: renamed from: component33, reason: from getter */
    public final Float getAspectRatio() {
        return this.aspectRatio;
    }

    /* JADX INFO: renamed from: component34, reason: from getter */
    public final boolean getWrapContentWidth() {
        return this.wrapContentWidth;
    }

    /* JADX INFO: renamed from: component35, reason: from getter */
    public final boolean getWrapContentHeight() {
        return this.wrapContentHeight;
    }

    /* JADX INFO: renamed from: component36, reason: from getter */
    public final boolean getWrapContentSize() {
        return this.wrapContentSize;
    }

    /* JADX INFO: renamed from: component37, reason: from getter */
    public final Integer getOffsetX() {
        return this.offsetX;
    }

    /* JADX INFO: renamed from: component38, reason: from getter */
    public final String getOffsetXBind() {
        return this.offsetXBind;
    }

    /* JADX INFO: renamed from: component39, reason: from getter */
    public final Integer getOffsetY() {
        return this.offsetY;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Float getWidthPercent() {
        return this.widthPercent;
    }

    /* JADX INFO: renamed from: component40, reason: from getter */
    public final String getOffsetYBind() {
        return this.offsetYBind;
    }

    /* JADX INFO: renamed from: component41, reason: from getter */
    public final Float getRotate() {
        return this.rotate;
    }

    /* JADX INFO: renamed from: component42, reason: from getter */
    public final String getRotateBind() {
        return this.rotateBind;
    }

    /* JADX INFO: renamed from: component43, reason: from getter */
    public final Float getScaleX() {
        return this.scaleX;
    }

    /* JADX INFO: renamed from: component44, reason: from getter */
    public final String getScaleXBind() {
        return this.scaleXBind;
    }

    /* JADX INFO: renamed from: component45, reason: from getter */
    public final Float getScaleY() {
        return this.scaleY;
    }

    /* JADX INFO: renamed from: component46, reason: from getter */
    public final String getScaleYBind() {
        return this.scaleYBind;
    }

    /* JADX INFO: renamed from: component47, reason: from getter */
    public final String getAlign() {
        return this.align;
    }

    /* JADX INFO: renamed from: component48, reason: from getter */
    public final boolean getMatchParentSize() {
        return this.matchParentSize;
    }

    /* JADX INFO: renamed from: component49, reason: from getter */
    public final Float getZIndex() {
        return this.zIndex;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Float getHeightPercent() {
        return this.heightPercent;
    }

    /* JADX INFO: renamed from: component50, reason: from getter */
    public final boolean getClipToBounds() {
        return this.clipToBounds;
    }

    /* JADX INFO: renamed from: component51, reason: from getter */
    public final PressFeedbackValues getPressFeedback() {
        return this.pressFeedback;
    }

    /* JADX INFO: renamed from: component52, reason: from getter */
    public final boolean getHasTemplatePlaceholders() {
        return this.hasTemplatePlaceholders;
    }

    public final Map<String, String> component53() {
        return this.bindings;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getWidthBind() {
        return this.widthBind;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Integer getHeight() {
        return this.height;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getHeightBind() {
        return this.heightBind;
    }

    public final ComponentModifier copy(boolean fillMaxWidth, boolean fillMaxHeight, boolean fillMaxSize, Float widthPercent, Float heightPercent, Integer width, String widthBind, Integer height, String heightBind, Integer maxHeight, String maxHeightBind, Integer minHeight, String minHeightBind, Integer defaultMinHeight, String defaultMinHeightBind, Integer size, Float weight, PaddingValues padding, PaddingValues margin, String background, GradientValues gradient, Integer cornerRadius, Integer cornerRadiusTopStart, Integer cornerRadiusTopEnd, Integer cornerRadiusBottomStart, Integer cornerRadiusBottomEnd, BorderValues border, String clickId, Float alpha, String alphaBind, ShadowValues shadow, MaterialStyle materialStyle, Float aspectRatio, boolean wrapContentWidth, boolean wrapContentHeight, boolean wrapContentSize, Integer offsetX, String offsetXBind, Integer offsetY, String offsetYBind, Float rotate, String rotateBind, Float scaleX, String scaleXBind, Float scaleY, String scaleYBind, String align, boolean matchParentSize, Float zIndex, boolean clipToBounds, PressFeedbackValues pressFeedback, boolean hasTemplatePlaceholders, Map<String, String> bindings) {
        return new ComponentModifier(fillMaxWidth, fillMaxHeight, fillMaxSize, widthPercent, heightPercent, width, widthBind, height, heightBind, maxHeight, maxHeightBind, minHeight, minHeightBind, defaultMinHeight, defaultMinHeightBind, size, weight, padding, margin, background, gradient, cornerRadius, cornerRadiusTopStart, cornerRadiusTopEnd, cornerRadiusBottomStart, cornerRadiusBottomEnd, border, clickId, alpha, alphaBind, shadow, materialStyle, aspectRatio, wrapContentWidth, wrapContentHeight, wrapContentSize, offsetX, offsetXBind, offsetY, offsetYBind, rotate, rotateBind, scaleX, scaleXBind, scaleY, scaleYBind, align, matchParentSize, zIndex, clipToBounds, pressFeedback, hasTemplatePlaceholders, bindings);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ComponentModifier)) {
            return false;
        }
        ComponentModifier componentModifier = (ComponentModifier) other;
        return this.fillMaxWidth == componentModifier.fillMaxWidth && this.fillMaxHeight == componentModifier.fillMaxHeight && this.fillMaxSize == componentModifier.fillMaxSize && Intrinsics.areEqual((Object) this.widthPercent, (Object) componentModifier.widthPercent) && Intrinsics.areEqual((Object) this.heightPercent, (Object) componentModifier.heightPercent) && Intrinsics.areEqual(this.width, componentModifier.width) && Intrinsics.areEqual(this.widthBind, componentModifier.widthBind) && Intrinsics.areEqual(this.height, componentModifier.height) && Intrinsics.areEqual(this.heightBind, componentModifier.heightBind) && Intrinsics.areEqual(this.maxHeight, componentModifier.maxHeight) && Intrinsics.areEqual(this.maxHeightBind, componentModifier.maxHeightBind) && Intrinsics.areEqual(this.minHeight, componentModifier.minHeight) && Intrinsics.areEqual(this.minHeightBind, componentModifier.minHeightBind) && Intrinsics.areEqual(this.defaultMinHeight, componentModifier.defaultMinHeight) && Intrinsics.areEqual(this.defaultMinHeightBind, componentModifier.defaultMinHeightBind) && Intrinsics.areEqual(this.size, componentModifier.size) && Intrinsics.areEqual((Object) this.weight, (Object) componentModifier.weight) && Intrinsics.areEqual(this.padding, componentModifier.padding) && Intrinsics.areEqual(this.margin, componentModifier.margin) && Intrinsics.areEqual(this.background, componentModifier.background) && Intrinsics.areEqual(this.gradient, componentModifier.gradient) && Intrinsics.areEqual(this.cornerRadius, componentModifier.cornerRadius) && Intrinsics.areEqual(this.cornerRadiusTopStart, componentModifier.cornerRadiusTopStart) && Intrinsics.areEqual(this.cornerRadiusTopEnd, componentModifier.cornerRadiusTopEnd) && Intrinsics.areEqual(this.cornerRadiusBottomStart, componentModifier.cornerRadiusBottomStart) && Intrinsics.areEqual(this.cornerRadiusBottomEnd, componentModifier.cornerRadiusBottomEnd) && Intrinsics.areEqual(this.border, componentModifier.border) && Intrinsics.areEqual(this.clickId, componentModifier.clickId) && Intrinsics.areEqual((Object) this.alpha, (Object) componentModifier.alpha) && Intrinsics.areEqual(this.alphaBind, componentModifier.alphaBind) && Intrinsics.areEqual(this.shadow, componentModifier.shadow) && Intrinsics.areEqual(this.materialStyle, componentModifier.materialStyle) && Intrinsics.areEqual((Object) this.aspectRatio, (Object) componentModifier.aspectRatio) && this.wrapContentWidth == componentModifier.wrapContentWidth && this.wrapContentHeight == componentModifier.wrapContentHeight && this.wrapContentSize == componentModifier.wrapContentSize && Intrinsics.areEqual(this.offsetX, componentModifier.offsetX) && Intrinsics.areEqual(this.offsetXBind, componentModifier.offsetXBind) && Intrinsics.areEqual(this.offsetY, componentModifier.offsetY) && Intrinsics.areEqual(this.offsetYBind, componentModifier.offsetYBind) && Intrinsics.areEqual((Object) this.rotate, (Object) componentModifier.rotate) && Intrinsics.areEqual(this.rotateBind, componentModifier.rotateBind) && Intrinsics.areEqual((Object) this.scaleX, (Object) componentModifier.scaleX) && Intrinsics.areEqual(this.scaleXBind, componentModifier.scaleXBind) && Intrinsics.areEqual((Object) this.scaleY, (Object) componentModifier.scaleY) && Intrinsics.areEqual(this.scaleYBind, componentModifier.scaleYBind) && Intrinsics.areEqual(this.align, componentModifier.align) && this.matchParentSize == componentModifier.matchParentSize && Intrinsics.areEqual((Object) this.zIndex, (Object) componentModifier.zIndex) && this.clipToBounds == componentModifier.clipToBounds && Intrinsics.areEqual(this.pressFeedback, componentModifier.pressFeedback) && this.hasTemplatePlaceholders == componentModifier.hasTemplatePlaceholders && Intrinsics.areEqual(this.bindings, componentModifier.bindings);
    }

    public final String getAlign() {
        return this.align;
    }

    public final Float getAlpha() {
        return this.alpha;
    }

    public final String getAlphaBind() {
        return this.alphaBind;
    }

    public final Float getAspectRatio() {
        return this.aspectRatio;
    }

    public final String getBackground() {
        return this.background;
    }

    public final Map<String, String> getBindings() {
        return this.bindings;
    }

    public final BorderValues getBorder() {
        return this.border;
    }

    public final String getClickId() {
        return this.clickId;
    }

    public final boolean getClipToBounds() {
        return this.clipToBounds;
    }

    public final Integer getCornerRadius() {
        return this.cornerRadius;
    }

    public final Integer getCornerRadiusBottomEnd() {
        return this.cornerRadiusBottomEnd;
    }

    public final Integer getCornerRadiusBottomStart() {
        return this.cornerRadiusBottomStart;
    }

    public final Integer getCornerRadiusTopEnd() {
        return this.cornerRadiusTopEnd;
    }

    public final Integer getCornerRadiusTopStart() {
        return this.cornerRadiusTopStart;
    }

    public final Integer getDefaultMinHeight() {
        return this.defaultMinHeight;
    }

    public final String getDefaultMinHeightBind() {
        return this.defaultMinHeightBind;
    }

    public final boolean getFillMaxHeight() {
        return this.fillMaxHeight;
    }

    public final boolean getFillMaxSize() {
        return this.fillMaxSize;
    }

    public final boolean getFillMaxWidth() {
        return this.fillMaxWidth;
    }

    public final GradientValues getGradient() {
        return this.gradient;
    }

    public final boolean getHasTemplatePlaceholders() {
        return this.hasTemplatePlaceholders;
    }

    public final Integer getHeight() {
        return this.height;
    }

    public final String getHeightBind() {
        return this.heightBind;
    }

    public final Float getHeightPercent() {
        return this.heightPercent;
    }

    public final PaddingValues getMargin() {
        return this.margin;
    }

    public final boolean getMatchParentSize() {
        return this.matchParentSize;
    }

    public final MaterialStyle getMaterialStyle() {
        return this.materialStyle;
    }

    public final Integer getMaxHeight() {
        return this.maxHeight;
    }

    public final String getMaxHeightBind() {
        return this.maxHeightBind;
    }

    public final Integer getMinHeight() {
        return this.minHeight;
    }

    public final String getMinHeightBind() {
        return this.minHeightBind;
    }

    public final Integer getOffsetX() {
        return this.offsetX;
    }

    public final String getOffsetXBind() {
        return this.offsetXBind;
    }

    public final Integer getOffsetY() {
        return this.offsetY;
    }

    public final String getOffsetYBind() {
        return this.offsetYBind;
    }

    public final PaddingValues getPadding() {
        return this.padding;
    }

    public final PressFeedbackValues getPressFeedback() {
        return this.pressFeedback;
    }

    public final Float getRotate() {
        return this.rotate;
    }

    public final String getRotateBind() {
        return this.rotateBind;
    }

    public final Float getScaleX() {
        return this.scaleX;
    }

    public final String getScaleXBind() {
        return this.scaleXBind;
    }

    public final Float getScaleY() {
        return this.scaleY;
    }

    public final String getScaleYBind() {
        return this.scaleYBind;
    }

    public final ShadowValues getShadow() {
        return this.shadow;
    }

    public final Integer getSize() {
        return this.size;
    }

    public final Float getWeight() {
        return this.weight;
    }

    public final Integer getWidth() {
        return this.width;
    }

    public final String getWidthBind() {
        return this.widthBind;
    }

    public final Float getWidthPercent() {
        return this.widthPercent;
    }

    public final boolean getWrapContentHeight() {
        return this.wrapContentHeight;
    }

    public final boolean getWrapContentSize() {
        return this.wrapContentSize;
    }

    public final boolean getWrapContentWidth() {
        return this.wrapContentWidth;
    }

    public final Float getZIndex() {
        return this.zIndex;
    }

    public int hashCode() {
        int iHashCode = ((((Boolean.hashCode(this.fillMaxWidth) * 31) + Boolean.hashCode(this.fillMaxHeight)) * 31) + Boolean.hashCode(this.fillMaxSize)) * 31;
        Float f10 = this.widthPercent;
        int iHashCode2 = (iHashCode + (f10 == null ? 0 : f10.hashCode())) * 31;
        Float f11 = this.heightPercent;
        int iHashCode3 = (iHashCode2 + (f11 == null ? 0 : f11.hashCode())) * 31;
        Integer num = this.width;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.widthBind;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.height;
        int iHashCode6 = (iHashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.heightBind;
        int iHashCode7 = (iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num3 = this.maxHeight;
        int iHashCode8 = (iHashCode7 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str3 = this.maxHeightBind;
        int iHashCode9 = (iHashCode8 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num4 = this.minHeight;
        int iHashCode10 = (iHashCode9 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str4 = this.minHeightBind;
        int iHashCode11 = (iHashCode10 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num5 = this.defaultMinHeight;
        int iHashCode12 = (iHashCode11 + (num5 == null ? 0 : num5.hashCode())) * 31;
        String str5 = this.defaultMinHeightBind;
        int iHashCode13 = (iHashCode12 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num6 = this.size;
        int iHashCode14 = (iHashCode13 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Float f12 = this.weight;
        int iHashCode15 = (iHashCode14 + (f12 == null ? 0 : f12.hashCode())) * 31;
        PaddingValues paddingValues = this.padding;
        int iHashCode16 = (iHashCode15 + (paddingValues == null ? 0 : paddingValues.hashCode())) * 31;
        PaddingValues paddingValues2 = this.margin;
        int iHashCode17 = (iHashCode16 + (paddingValues2 == null ? 0 : paddingValues2.hashCode())) * 31;
        String str6 = this.background;
        int iHashCode18 = (iHashCode17 + (str6 == null ? 0 : str6.hashCode())) * 31;
        GradientValues gradientValues = this.gradient;
        int iHashCode19 = (iHashCode18 + (gradientValues == null ? 0 : gradientValues.hashCode())) * 31;
        Integer num7 = this.cornerRadius;
        int iHashCode20 = (iHashCode19 + (num7 == null ? 0 : num7.hashCode())) * 31;
        Integer num8 = this.cornerRadiusTopStart;
        int iHashCode21 = (iHashCode20 + (num8 == null ? 0 : num8.hashCode())) * 31;
        Integer num9 = this.cornerRadiusTopEnd;
        int iHashCode22 = (iHashCode21 + (num9 == null ? 0 : num9.hashCode())) * 31;
        Integer num10 = this.cornerRadiusBottomStart;
        int iHashCode23 = (iHashCode22 + (num10 == null ? 0 : num10.hashCode())) * 31;
        Integer num11 = this.cornerRadiusBottomEnd;
        int iHashCode24 = (iHashCode23 + (num11 == null ? 0 : num11.hashCode())) * 31;
        BorderValues borderValues = this.border;
        int iHashCode25 = (iHashCode24 + (borderValues == null ? 0 : borderValues.hashCode())) * 31;
        String str7 = this.clickId;
        int iHashCode26 = (iHashCode25 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Float f13 = this.alpha;
        int iHashCode27 = (iHashCode26 + (f13 == null ? 0 : f13.hashCode())) * 31;
        String str8 = this.alphaBind;
        int iHashCode28 = (iHashCode27 + (str8 == null ? 0 : str8.hashCode())) * 31;
        ShadowValues shadowValues = this.shadow;
        int iHashCode29 = (iHashCode28 + (shadowValues == null ? 0 : shadowValues.hashCode())) * 31;
        MaterialStyle materialStyle = this.materialStyle;
        int iHashCode30 = (iHashCode29 + (materialStyle == null ? 0 : materialStyle.hashCode())) * 31;
        Float f14 = this.aspectRatio;
        int iHashCode31 = (((((((iHashCode30 + (f14 == null ? 0 : f14.hashCode())) * 31) + Boolean.hashCode(this.wrapContentWidth)) * 31) + Boolean.hashCode(this.wrapContentHeight)) * 31) + Boolean.hashCode(this.wrapContentSize)) * 31;
        Integer num12 = this.offsetX;
        int iHashCode32 = (iHashCode31 + (num12 == null ? 0 : num12.hashCode())) * 31;
        String str9 = this.offsetXBind;
        int iHashCode33 = (iHashCode32 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Integer num13 = this.offsetY;
        int iHashCode34 = (iHashCode33 + (num13 == null ? 0 : num13.hashCode())) * 31;
        String str10 = this.offsetYBind;
        int iHashCode35 = (iHashCode34 + (str10 == null ? 0 : str10.hashCode())) * 31;
        Float f15 = this.rotate;
        int iHashCode36 = (iHashCode35 + (f15 == null ? 0 : f15.hashCode())) * 31;
        String str11 = this.rotateBind;
        int iHashCode37 = (iHashCode36 + (str11 == null ? 0 : str11.hashCode())) * 31;
        Float f16 = this.scaleX;
        int iHashCode38 = (iHashCode37 + (f16 == null ? 0 : f16.hashCode())) * 31;
        String str12 = this.scaleXBind;
        int iHashCode39 = (iHashCode38 + (str12 == null ? 0 : str12.hashCode())) * 31;
        Float f17 = this.scaleY;
        int iHashCode40 = (iHashCode39 + (f17 == null ? 0 : f17.hashCode())) * 31;
        String str13 = this.scaleYBind;
        int iHashCode41 = (iHashCode40 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.align;
        int iHashCode42 = (((iHashCode41 + (str14 == null ? 0 : str14.hashCode())) * 31) + Boolean.hashCode(this.matchParentSize)) * 31;
        Float f18 = this.zIndex;
        int iHashCode43 = (((iHashCode42 + (f18 == null ? 0 : f18.hashCode())) * 31) + Boolean.hashCode(this.clipToBounds)) * 31;
        PressFeedbackValues pressFeedbackValues = this.pressFeedback;
        int iHashCode44 = (((iHashCode43 + (pressFeedbackValues == null ? 0 : pressFeedbackValues.hashCode())) * 31) + Boolean.hashCode(this.hasTemplatePlaceholders)) * 31;
        Map<String, String> map = this.bindings;
        return iHashCode44 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        return "ComponentModifier(fillMaxWidth=" + this.fillMaxWidth + ", fillMaxHeight=" + this.fillMaxHeight + ", fillMaxSize=" + this.fillMaxSize + ", widthPercent=" + this.widthPercent + ", heightPercent=" + this.heightPercent + ", width=" + this.width + ", widthBind=" + this.widthBind + ", height=" + this.height + ", heightBind=" + this.heightBind + ", maxHeight=" + this.maxHeight + ", maxHeightBind=" + this.maxHeightBind + ", minHeight=" + this.minHeight + ", minHeightBind=" + this.minHeightBind + ", defaultMinHeight=" + this.defaultMinHeight + ", defaultMinHeightBind=" + this.defaultMinHeightBind + ", size=" + this.size + ", weight=" + this.weight + ", padding=" + this.padding + ", margin=" + this.margin + ", background=" + this.background + ", gradient=" + this.gradient + ", cornerRadius=" + this.cornerRadius + ", cornerRadiusTopStart=" + this.cornerRadiusTopStart + ", cornerRadiusTopEnd=" + this.cornerRadiusTopEnd + ", cornerRadiusBottomStart=" + this.cornerRadiusBottomStart + ", cornerRadiusBottomEnd=" + this.cornerRadiusBottomEnd + ", border=" + this.border + ", clickId=" + this.clickId + ", alpha=" + this.alpha + ", alphaBind=" + this.alphaBind + ", shadow=" + this.shadow + ", materialStyle=" + this.materialStyle + ", aspectRatio=" + this.aspectRatio + ", wrapContentWidth=" + this.wrapContentWidth + ", wrapContentHeight=" + this.wrapContentHeight + ", wrapContentSize=" + this.wrapContentSize + ", offsetX=" + this.offsetX + ", offsetXBind=" + this.offsetXBind + ", offsetY=" + this.offsetY + ", offsetYBind=" + this.offsetYBind + ", rotate=" + this.rotate + ", rotateBind=" + this.rotateBind + ", scaleX=" + this.scaleX + ", scaleXBind=" + this.scaleXBind + ", scaleY=" + this.scaleY + ", scaleYBind=" + this.scaleYBind + ", align=" + this.align + ", matchParentSize=" + this.matchParentSize + ", zIndex=" + this.zIndex + ", clipToBounds=" + this.clipToBounds + ", pressFeedback=" + this.pressFeedback + ", hasTemplatePlaceholders=" + this.hasTemplatePlaceholders + ", bindings=" + this.bindings + ")";
    }

    public ComponentModifier(boolean z10, boolean z11, boolean z12, Float f10, Float f11, Integer num, String str, Integer num2, String str2, Integer num3, String str3, Integer num4, String str4, Integer num5, String str5, Integer num6, Float f12, PaddingValues paddingValues, PaddingValues paddingValues2, String str6, GradientValues gradientValues, Integer num7, Integer num8, Integer num9, Integer num10, Integer num11, BorderValues borderValues, String str7, Float f13, String str8, ShadowValues shadowValues, MaterialStyle materialStyle, Float f14, boolean z13, boolean z14, boolean z15, Integer num12, String str9, Integer num13, String str10, Float f15, String str11, Float f16, String str12, Float f17, String str13, String str14, boolean z16, Float f18, boolean z17, PressFeedbackValues pressFeedbackValues, boolean z18, Map<String, String> map) {
        this.fillMaxWidth = z10;
        this.fillMaxHeight = z11;
        this.fillMaxSize = z12;
        this.widthPercent = f10;
        this.heightPercent = f11;
        this.width = num;
        this.widthBind = str;
        this.height = num2;
        this.heightBind = str2;
        this.maxHeight = num3;
        this.maxHeightBind = str3;
        this.minHeight = num4;
        this.minHeightBind = str4;
        this.defaultMinHeight = num5;
        this.defaultMinHeightBind = str5;
        this.size = num6;
        this.weight = f12;
        this.padding = paddingValues;
        this.margin = paddingValues2;
        this.background = str6;
        this.gradient = gradientValues;
        this.cornerRadius = num7;
        this.cornerRadiusTopStart = num8;
        this.cornerRadiusTopEnd = num9;
        this.cornerRadiusBottomStart = num10;
        this.cornerRadiusBottomEnd = num11;
        this.border = borderValues;
        this.clickId = str7;
        this.alpha = f13;
        this.alphaBind = str8;
        this.shadow = shadowValues;
        this.materialStyle = materialStyle;
        this.aspectRatio = f14;
        this.wrapContentWidth = z13;
        this.wrapContentHeight = z14;
        this.wrapContentSize = z15;
        this.offsetX = num12;
        this.offsetXBind = str9;
        this.offsetY = num13;
        this.offsetYBind = str10;
        this.rotate = f15;
        this.rotateBind = str11;
        this.scaleX = f16;
        this.scaleXBind = str12;
        this.scaleY = f17;
        this.scaleYBind = str13;
        this.align = str14;
        this.matchParentSize = z16;
        this.zIndex = f18;
        this.clipToBounds = z17;
        this.pressFeedback = pressFeedbackValues;
        this.hasTemplatePlaceholders = z18;
        this.bindings = map;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ComponentModifier(boolean z10, boolean z11, boolean z12, Float f10, Float f11, Integer num, String str, Integer num2, String str2, Integer num3, String str3, Integer num4, String str4, Integer num5, String str5, Integer num6, Float f12, PaddingValues paddingValues, PaddingValues paddingValues2, String str6, GradientValues gradientValues, Integer num7, Integer num8, Integer num9, Integer num10, Integer num11, BorderValues borderValues, String str7, Float f13, String str8, ShadowValues shadowValues, MaterialStyle materialStyle, Float f14, boolean z13, boolean z14, boolean z15, Integer num12, String str9, Integer num13, String str10, Float f15, String str11, Float f16, String str12, Float f17, String str13, String str14, boolean z16, Float f18, boolean z17, PressFeedbackValues pressFeedbackValues, boolean z18, Map map, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        boolean z19 = (i10 & 1) != 0 ? false : z10;
        this(z19, (i10 & 2) != 0 ? false : z11, (i10 & 4) != 0 ? false : z12, (i10 & 8) != 0 ? null : f10, (i10 & 16) != 0 ? null : f11, (i10 & 32) != 0 ? null : num, (i10 & 64) != 0 ? null : str, (i10 & 128) != 0 ? null : num2, (i10 & 256) != 0 ? null : str2, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : num3, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str3, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : num4, (i10 & 4096) != 0 ? null : str4, (i10 & 8192) != 0 ? null : num5, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : str5, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? null : num6, (i10 & 65536) != 0 ? null : f12, (i10 & 131072) != 0 ? null : paddingValues, (i10 & 262144) != 0 ? null : paddingValues2, (i10 & 524288) != 0 ? null : str6, (i10 & 1048576) != 0 ? null : gradientValues, (i10 & 2097152) != 0 ? null : num7, (i10 & 4194304) != 0 ? null : num8, (i10 & 8388608) != 0 ? null : num9, (i10 & 16777216) != 0 ? null : num10, (i10 & 33554432) != 0 ? null : num11, (i10 & 67108864) != 0 ? null : borderValues, (i10 & 134217728) != 0 ? null : str7, (i10 & 268435456) != 0 ? null : f13, (i10 & 536870912) != 0 ? null : str8, (i10 & 1073741824) != 0 ? null : shadowValues, (i10 & Integer.MIN_VALUE) != 0 ? null : materialStyle, (i11 & 1) != 0 ? null : f14, (i11 & 2) != 0 ? false : z13, (i11 & 4) != 0 ? false : z14, (i11 & 8) != 0 ? false : z15, (i11 & 16) != 0 ? null : num12, (i11 & 32) != 0 ? null : str9, (i11 & 64) != 0 ? null : num13, (i11 & 128) != 0 ? null : str10, (i11 & 256) != 0 ? null : f15, (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str11, (i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : f16, (i11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str12, (i11 & 4096) != 0 ? null : f17, (i11 & 8192) != 0 ? null : str13, (i11 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : str14, (i11 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? false : z16, (i11 & 65536) != 0 ? null : f18, (i11 & 131072) != 0 ? false : z17, (i11 & 262144) != 0 ? null : pressFeedbackValues, (i11 & 524288) != 0 ? false : z18, (i11 & 1048576) != 0 ? null : map);
    }
}
