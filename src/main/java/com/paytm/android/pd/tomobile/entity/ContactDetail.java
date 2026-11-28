package com.paytm.android.pd.tomobile.entity;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import easypay.manager.Constants;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.chat.moneytransfer.ReceiverUserState;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p497q7.SFMiYa;

/* JADX INFO: renamed from: com.paytm.android.pd.tomobile.entity.AAnYcst, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000O\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0003\b\u008a\u0001\n\u0002\u0018\u0002\n\u0002\b9\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002BË\u0001\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u001c\b\u0002\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u0007\u0012\u001c\b\u0002\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\u001c\b\u0002\u0010\u0010\u001a\u0016\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0006j\n\u0012\u0004\u0012\u00020\u000f\u0018\u0001`\u0007\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00132\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0096\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010\u001f\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\r¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010#\u001a\u00020\u00002\u0006\u0010!\u001a\u00020\r2\u0006\u0010\"\u001a\u00020\r¢\u0006\u0004\b#\u0010 J\r\u0010$\u001a\u00020\u0000¢\u0006\u0004\b$\u0010%J\u0012\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b&\u0010'J\u0012\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b(\u0010'J$\u0010)\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u0007HÆ\u0003¢\u0006\u0004\b)\u0010*J$\u0010+\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u0007HÆ\u0003¢\u0006\u0004\b+\u0010*J\u0012\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b,\u0010'J\u0012\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b-\u0010'J\u0012\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b.\u0010'J\u0010\u0010/\u001a\u00020\rHÆ\u0003¢\u0006\u0004\b/\u0010\u001cJ$\u00100\u001a\u0016\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0006j\n\u0012\u0004\u0012\u00020\u000f\u0018\u0001`\u0007HÆ\u0003¢\u0006\u0004\b0\u0010*J\u0012\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b1\u0010'J\u0012\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b2\u0010'J\u0012\u00103\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0004\b3\u00104JÔ\u0001\u0010$\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u001c\b\u0002\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u00072\u001c\b\u0002\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000e\u001a\u00020\r2\u001c\b\u0002\u0010\u0010\u001a\u0016\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0006j\n\u0012\u0004\u0012\u00020\u000f\u0018\u0001`\u00072\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÆ\u0001¢\u0006\u0004\b$\u00105J\u0010\u00106\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b6\u0010'R$\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u00107\u001a\u0004\b8\u0010'\"\u0004\b9\u0010:R$\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u00107\u001a\u0004\b;\u0010'\"\u0004\b<\u0010:R6\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010=\u001a\u0004\b>\u0010*\"\u0004\b?\u0010@R6\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010=\u001a\u0004\bA\u0010*\"\u0004\bB\u0010@R$\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u00107\u001a\u0004\bC\u0010'\"\u0004\bD\u0010:R$\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u00107\u001a\u0004\bE\u0010'\"\u0004\bF\u0010:R$\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u00107\u001a\u0004\bG\u0010'\"\u0004\bH\u0010:R\"\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010I\u001a\u0004\bJ\u0010\u001c\"\u0004\bK\u0010LR6\u0010\u0010\u001a\u0016\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0006j\n\u0012\u0004\u0012\u00020\u000f\u0018\u0001`\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010=\u001a\u0004\bM\u0010*\"\u0004\bN\u0010@R$\u0010\u0011\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u00107\u001a\u0004\bO\u0010'\"\u0004\bP\u0010:R$\u0010\u0012\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u00107\u001a\u0004\bQ\u0010'\"\u0004\bR\u0010:R$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010S\u001a\u0004\b\u0014\u00104\"\u0004\bT\u0010UR\"\u0010V\u001a\u00020\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bV\u0010X\"\u0004\bY\u0010ZR$\u0010[\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b[\u00107\u001a\u0004\b\\\u0010'\"\u0004\b]\u0010:R$\u0010^\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b^\u00107\u001a\u0004\b_\u0010'\"\u0004\b`\u0010:R$\u0010a\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\ba\u00107\u001a\u0004\bb\u0010'\"\u0004\bc\u0010:R$\u0010d\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bd\u00107\u001a\u0004\be\u0010'\"\u0004\bf\u0010:R$\u0010g\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bg\u00107\u001a\u0004\bh\u0010'\"\u0004\bi\u0010:R$\u0010j\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bj\u00107\u001a\u0004\bk\u0010'\"\u0004\bl\u0010:R$\u0010m\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bm\u00107\u001a\u0004\bn\u0010'\"\u0004\bo\u0010:R$\u0010p\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bp\u00107\u001a\u0004\bq\u0010'\"\u0004\br\u0010:R$\u0010s\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bs\u00107\u001a\u0004\bt\u0010'\"\u0004\bu\u0010:R$\u0010v\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bv\u00107\u001a\u0004\bw\u0010'\"\u0004\bx\u0010:R$\u0010y\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\by\u00107\u001a\u0004\bz\u0010'\"\u0004\b{\u0010:R$\u0010|\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b|\u00107\u001a\u0004\b}\u0010'\"\u0004\b~\u0010:R&\u0010\u007f\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0004\b\u007f\u00107\u001a\u0005\b\u0080\u0001\u0010'\"\u0005\b\u0081\u0001\u0010:R(\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0005\b\u0082\u0001\u00107\u001a\u0005\b\u0083\u0001\u0010'\"\u0005\b\u0084\u0001\u0010:R(\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0005\b\u0085\u0001\u00107\u001a\u0005\b\u0086\u0001\u0010'\"\u0005\b\u0087\u0001\u0010:R(\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0005\b\u0088\u0001\u00107\u001a\u0005\b\u0089\u0001\u0010'\"\u0005\b\u008a\u0001\u0010:R(\u0010\u008b\u0001\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0005\b\u008b\u0001\u00107\u001a\u0005\b\u008c\u0001\u0010'\"\u0005\b\u008d\u0001\u0010:R(\u0010\u008e\u0001\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0005\b\u008e\u0001\u00107\u001a\u0005\b\u008f\u0001\u0010'\"\u0005\b\u0090\u0001\u0010:R(\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0005\b\u0091\u0001\u00107\u001a\u0005\b\u0092\u0001\u0010'\"\u0005\b\u0093\u0001\u0010:R(\u0010\u0094\u0001\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0005\b\u0094\u0001\u00107\u001a\u0005\b\u0095\u0001\u0010'\"\u0005\b\u0096\u0001\u0010:R&\u0010\u0097\u0001\u001a\u00020\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0005\b\u0097\u0001\u0010W\u001a\u0005\b\u0097\u0001\u0010X\"\u0005\b\u0098\u0001\u0010ZR(\u0010\u0099\u0001\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0005\b\u0099\u0001\u00107\u001a\u0005\b\u009a\u0001\u0010'\"\u0005\b\u009b\u0001\u0010:R(\u0010\u009c\u0001\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0005\b\u009c\u0001\u00107\u001a\u0005\b\u009d\u0001\u0010'\"\u0005\b\u009e\u0001\u0010:R(\u0010\u009f\u0001\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0005\b\u009f\u0001\u00107\u001a\u0005\b \u0001\u0010'\"\u0005\b¡\u0001\u0010:R*\u0010£\u0001\u001a\u00030¢\u00018\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0006\b£\u0001\u0010¤\u0001\u001a\u0006\b¥\u0001\u0010¦\u0001\"\u0006\b§\u0001\u0010¨\u0001R&\u0010©\u0001\u001a\u00020\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0005\b©\u0001\u0010W\u001a\u0005\b©\u0001\u0010X\"\u0005\bª\u0001\u0010ZR&\u0010«\u0001\u001a\u00020\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0005\b«\u0001\u0010W\u001a\u0005\b«\u0001\u0010X\"\u0005\b¬\u0001\u0010ZR(\u0010\u00ad\u0001\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0005\b\u00ad\u0001\u00107\u001a\u0005\b®\u0001\u0010'\"\u0005\b¯\u0001\u0010:R(\u0010°\u0001\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0005\b°\u0001\u00107\u001a\u0005\b±\u0001\u0010'\"\u0005\b²\u0001\u0010:R(\u0010³\u0001\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0005\b³\u0001\u00107\u001a\u0005\b´\u0001\u0010'\"\u0005\bµ\u0001\u0010:R(\u0010¶\u0001\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0005\b¶\u0001\u00107\u001a\u0005\b·\u0001\u0010'\"\u0005\b¸\u0001\u0010:R&\u0010¹\u0001\u001a\u00020\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0005\b¹\u0001\u0010W\u001a\u0005\b¹\u0001\u0010X\"\u0005\bº\u0001\u0010ZR(\u0010»\u0001\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0005\b»\u0001\u00107\u001a\u0005\b¼\u0001\u0010'\"\u0005\b½\u0001\u0010:R(\u0010¾\u0001\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0005\b¾\u0001\u00107\u001a\u0005\b¿\u0001\u0010'\"\u0005\bÀ\u0001\u0010:R(\u0010Á\u0001\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0005\bÁ\u0001\u00107\u001a\u0005\bÂ\u0001\u0010'\"\u0005\bÃ\u0001\u0010:R(\u0010Ä\u0001\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0005\bÄ\u0001\u0010S\u001a\u0005\bÄ\u0001\u00104\"\u0005\bÅ\u0001\u0010UR(\u0010Æ\u0001\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0005\bÆ\u0001\u00107\u001a\u0005\bÇ\u0001\u0010'\"\u0005\bÈ\u0001\u0010:R(\u0010É\u0001\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0005\bÉ\u0001\u00107\u001a\u0005\bÊ\u0001\u0010'\"\u0005\bË\u0001\u0010:R(\u0010Ì\u0001\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0005\bÌ\u0001\u00107\u001a\u0005\bÍ\u0001\u0010'\"\u0005\bÎ\u0001\u0010:R(\u0010Ï\u0001\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0005\bÏ\u0001\u0010S\u001a\u0005\bÏ\u0001\u00104\"\u0005\bÐ\u0001\u0010UR)\u0010\u001d\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0017\n\u0005\b\u001d\u0010Ñ\u0001\u001a\u0006\bÒ\u0001\u0010Ó\u0001\"\u0006\bÔ\u0001\u0010Õ\u0001R)\u0010\u001e\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0017\n\u0005\b\u001e\u0010Ñ\u0001\u001a\u0006\bÖ\u0001\u0010Ó\u0001\"\u0006\b×\u0001\u0010Õ\u0001R)\u0010!\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0017\n\u0005\b!\u0010Ñ\u0001\u001a\u0006\bØ\u0001\u0010Ó\u0001\"\u0006\bÙ\u0001\u0010Õ\u0001R)\u0010\"\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0017\n\u0005\b\"\u0010Ñ\u0001\u001a\u0006\bÚ\u0001\u0010Ó\u0001\"\u0006\bÛ\u0001\u0010Õ\u0001R,\u0010Ý\u0001\u001a\u0005\u0018\u00010Ü\u00018\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0006\bÝ\u0001\u0010Þ\u0001\u001a\u0006\bß\u0001\u0010à\u0001\"\u0006\bá\u0001\u0010â\u0001R(\u0010ã\u0001\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0005\bã\u0001\u0010S\u001a\u0005\bä\u0001\u00104\"\u0005\bå\u0001\u0010UR(\u0010æ\u0001\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0005\bæ\u0001\u0010S\u001a\u0005\bç\u0001\u00104\"\u0005\bè\u0001\u0010UR(\u0010é\u0001\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0005\bé\u0001\u0010S\u001a\u0005\bê\u0001\u00104\"\u0005\bë\u0001\u0010U¨\u0006ì\u0001"}, d2 = {"Lcom/paytm/android/pd/tomobile/entity/AAnYcst;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "contactName", "contactNickName", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "allPhoneNumberList", "emailIdList", SDKConstants.KEY_MERCHANT_ID, "contactId", "primaryPhoneNumber", "", "contactType", "Lcom/paytm/android/pd/tomobile/entity/HicDZW;", "paymentInstrument", "paymentInstrumentId", "version", "", "isDirty", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/HashSet;Ljava/util/HashSet;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/HashSet;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "hashCode", "()I", "nameSearchStartIndex", "nameSearchEndIndex", "copyNameIndices", "(II)Lcom/paytm/android/pd/tomobile/entity/AAnYcst;", "numberSearchStartIndex", "numberSearchEndIndex", "copyNumberIndices", "copy", "()Lcom/paytm/android/pd/tomobile/entity/AAnYcst;", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/util/HashSet;", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "()Ljava/lang/Boolean;", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/HashSet;Ljava/util/HashSet;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/HashSet;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/paytm/android/pd/tomobile/entity/AAnYcst;", "toString", "Ljava/lang/String;", "getContactName", "setContactName", "(Ljava/lang/String;)V", "getContactNickName", "setContactNickName", "Ljava/util/HashSet;", "getAllPhoneNumberList", "setAllPhoneNumberList", "(Ljava/util/HashSet;)V", "getEmailIdList", "setEmailIdList", "getMerchantId", "setMerchantId", "getContactId", "setContactId", "getPrimaryPhoneNumber", "setPrimaryPhoneNumber", "I", "getContactType", "setContactType", "(I)V", "getPaymentInstrument", "setPaymentInstrument", "getPaymentInstrumentId", "setPaymentInstrumentId", "getVersion", "setVersion", "Ljava/lang/Boolean;", "setDirty", "(Ljava/lang/Boolean;)V", "isSelected", "Z", "()Z", "setSelected", "(Z)V", SFMiYa.KEY_CONTACT_IMAGEURL, "getImageUrl", "setImageUrl", "localImageUrl", "getLocalImageUrl", "setLocalImageUrl", "contactDisplayDetail", "getContactDisplayDetail", "setContactDisplayDetail", "contactStatus", "getContactStatus", "setContactStatus", "contactScore", "getContactScore", "setContactScore", "contactNewTime", "getContactNewTime", "setContactNewTime", "uId", "getUId", "setUId", "mode", "getMode", "setMode", "ifsc", "getIfsc", "setIfsc", "contactNewAddedTimeLocal", "getContactNewAddedTimeLocal", "setContactNewAddedTimeLocal", SFMiYa.KEY_CAMEL_CASE_CUSTOMER_ID, "getCustomerId", "setCustomerId", Constants.EVENTS_BANK_NAME, "getBankName", "setBankName", "bankAccount", "getBankAccount", "setBankAccount", "vpa", "getVpa", "setVpa", "accountRefId", "getAccountRefId", "setAccountRefId", "displayName", "getDisplayName", "setDisplayName", "lastTxnTimeStamp", "getLastTxnTimeStamp", "setLastTxnTimeStamp", "lastTxnAmount", "getLastTxnAmount", "setLastTxnAmount", "bankingName", "getBankingName", "setBankingName", "recentPaidAmount", "getRecentPaidAmount", "setRecentPaidAmount", "isPaytmUser", "setPaytmUser", "displayProfileHex", "getDisplayProfileHex", "setDisplayProfileHex", "localName", "getLocalName", "setLocalName", "displayImageUrl", "getDisplayImageUrl", "setDisplayImageUrl", "Lcom/paytm/android/pd/tomobile/entity/XbU7b;", "imageSource", "Lcom/paytm/android/pd/tomobile/entity/XbU7b;", "getImageSource", "()Lcom/paytm/android/pd/tomobile/entity/XbU7b;", "setImageSource", "(Lcom/paytm/android/pd/tomobile/entity/XbU7b;)V", "isPinned", "setPinned", "isNewTagVisible", "setNewTagVisible", "lastTxnHistoryMsg", "getLastTxnHistoryMsg", "setLastTxnHistoryMsg", "paymentInstrumentType", "getPaymentInstrumentType", "setPaymentInstrumentType", "vpaType", "getVpaType", "setVpaType", "mobileWithCountryCode", "getMobileWithCountryCode", "setMobileWithCountryCode", "isNewFlagVisible", "setNewFlagVisible", "cmId", "getCmId", "setCmId", "inputStringCheck", "getInputStringCheck", "setInputStringCheck", "instrumentImageUrl", "getInstrumentImageUrl", "setInstrumentImageUrl", "isEnteredMobileNo", "setEnteredMobileNo", "mccCode", "getMccCode", "setMccCode", "receiverType", "getReceiverType", "setReceiverType", "subText2", "getSubText2", "setSubText2", "isReceiverItem", "setReceiverItem", "Ljava/lang/Integer;", "getNameSearchStartIndex", "()Ljava/lang/Integer;", "setNameSearchStartIndex", "(Ljava/lang/Integer;)V", "getNameSearchEndIndex", "setNameSearchEndIndex", "getNumberSearchStartIndex", "setNumberSearchStartIndex", "getNumberSearchEndIndex", "setNumberSearchEndIndex", "Lnet/one97/paytm/common/entity/chat/moneytransfer/ReceiverUserState;", "receiverUserState", "Lnet/one97/paytm/common/entity/chat/moneytransfer/ReceiverUserState;", "getReceiverUserState", "()Lnet/one97/paytm/common/entity/chat/moneytransfer/ReceiverUserState;", "setReceiverUserState", "(Lnet/one97/paytm/common/entity/chat/moneytransfer/ReceiverUserState;)V", "showVerifiedTick", "getShowVerifiedTick", "setShowVerifiedTick", "showBusinessTag", "getShowBusinessTag", "setShowBusinessTag", "showContactDataInMapperResult", "getShowContactDataInMapperResult", "setShowContactDataInMapperResult", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ContactDetail extends IJRPaytmDataModel implements IJRDataModel {
    public static final int $stable = 8;

    @SerializedName("accountRefId")
    private String accountRefId;

    @SerializedName("allPhoneNumberList")
    private HashSet<String> allPhoneNumberList;

    @SerializedName("bankAccount")
    private String bankAccount;

    @SerializedName(Constants.EVENTS_BANK_NAME)
    private String bankName;

    @SerializedName("bankingName")
    private String bankingName;

    @SerializedName("cmId")
    private String cmId;

    @SerializedName("contactDisplayDetail")
    private String contactDisplayDetail;

    @SerializedName("contactId")
    private String contactId;

    @SerializedName("contactName")
    private String contactName;

    @SerializedName("contactNewAddedTimeLocal")
    private String contactNewAddedTimeLocal;

    @SerializedName("contactNewTime")
    private String contactNewTime;

    @SerializedName("contactNickName")
    private String contactNickName;

    @SerializedName("contactScore")
    private String contactScore;

    @SerializedName("contactStatus")
    private String contactStatus;

    @SerializedName("contactType")
    private int contactType;

    @SerializedName(SFMiYa.KEY_CAMEL_CASE_CUSTOMER_ID)
    private String customerId;

    @SerializedName("displayImageUrl")
    private String displayImageUrl;

    @SerializedName("displayName")
    private String displayName;

    @SerializedName("displayProfileHex")
    private String displayProfileHex;

    @SerializedName("emailIdList")
    private HashSet<String> emailIdList;

    @SerializedName("ifsc")
    private String ifsc;

    @SerializedName("imageSource")
    private XbU7b imageSource;

    @SerializedName(SFMiYa.KEY_CONTACT_IMAGEURL)
    private String imageUrl;

    @SerializedName("inputStringCheck")
    private String inputStringCheck;

    @SerializedName("instrumentImageUrl")
    private String instrumentImageUrl;

    @SerializedName("isDirty")
    private Boolean isDirty;

    @SerializedName("isEnteredMobileNo")
    private Boolean isEnteredMobileNo;

    @SerializedName("isNewFlagVisible")
    private boolean isNewFlagVisible;

    @SerializedName("isNewTagVisible")
    private boolean isNewTagVisible;

    @SerializedName("isPaytmUser")
    private boolean isPaytmUser;

    @SerializedName("isPinned")
    private boolean isPinned;

    @SerializedName("isReceiverItem")
    private Boolean isReceiverItem;

    @SerializedName("isSelected")
    private boolean isSelected;

    @SerializedName("lastTxnAmount")
    private String lastTxnAmount;

    @SerializedName("lastTxnHistoryMsg")
    private String lastTxnHistoryMsg;

    @SerializedName("lastTxnTimeStamp")
    private String lastTxnTimeStamp;

    @SerializedName("localImageUrl")
    private String localImageUrl;

    @SerializedName("localName")
    private String localName;

    @SerializedName("mccCode")
    private String mccCode;

    @SerializedName(SDKConstants.KEY_MERCHANT_ID)
    private String merchantId;

    @SerializedName("mobileWithCountryCode")
    private String mobileWithCountryCode;

    @SerializedName("mode")
    private String mode;

    @SerializedName("nameSearchEndIndex")
    private Integer nameSearchEndIndex;

    @SerializedName("nameSearchStartIndex")
    private Integer nameSearchStartIndex;

    @SerializedName("numberSearchEndIndex")
    private Integer numberSearchEndIndex;

    @SerializedName("numberSearchStartIndex")
    private Integer numberSearchStartIndex;

    @SerializedName("paymentInstrument")
    private HashSet<HicDZW> paymentInstrument;

    @SerializedName("paymentInstrumentId")
    private String paymentInstrumentId;

    @SerializedName("paymentInstrumentType")
    private String paymentInstrumentType;

    @SerializedName("primaryPhoneNumber")
    private String primaryPhoneNumber;

    @SerializedName("receiverType")
    private String receiverType;

    @SerializedName("receiverUserState")
    private ReceiverUserState receiverUserState;

    @SerializedName("recentPaidAmount")
    private String recentPaidAmount;

    @SerializedName("showBusinessTag")
    private Boolean showBusinessTag;

    @SerializedName("showContactDataInMapperResult")
    private Boolean showContactDataInMapperResult;

    @SerializedName("showVerifiedTick")
    private Boolean showVerifiedTick;

    @SerializedName("subText2")
    private String subText2;

    @SerializedName("uId")
    private String uId;

    @SerializedName("version")
    private String version;

    @SerializedName("vpa")
    private String vpa;

    @SerializedName("vpaType")
    private String vpaType;

    public ContactDetail() {
        this(null, null, null, null, null, null, null, 0, null, null, null, null, 4095, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ContactDetail copy$default(ContactDetail contactDetail, String str, String str2, HashSet hashSet, HashSet hashSet2, String str3, String str4, String str5, int i10, HashSet hashSet3, String str6, String str7, Boolean bool, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = contactDetail.contactName;
        }
        if ((i11 & 2) != 0) {
            str2 = contactDetail.contactNickName;
        }
        if ((i11 & 4) != 0) {
            hashSet = contactDetail.allPhoneNumberList;
        }
        if ((i11 & 8) != 0) {
            hashSet2 = contactDetail.emailIdList;
        }
        if ((i11 & 16) != 0) {
            str3 = contactDetail.merchantId;
        }
        if ((i11 & 32) != 0) {
            str4 = contactDetail.contactId;
        }
        if ((i11 & 64) != 0) {
            str5 = contactDetail.primaryPhoneNumber;
        }
        if ((i11 & 128) != 0) {
            i10 = contactDetail.contactType;
        }
        if ((i11 & 256) != 0) {
            hashSet3 = contactDetail.paymentInstrument;
        }
        if ((i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            str6 = contactDetail.paymentInstrumentId;
        }
        if ((i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
            str7 = contactDetail.version;
        }
        if ((i11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0) {
            bool = contactDetail.isDirty;
        }
        String str8 = str7;
        Boolean bool2 = bool;
        HashSet hashSet4 = hashSet3;
        String str9 = str6;
        String str10 = str5;
        int i12 = i10;
        String str11 = str3;
        String str12 = str4;
        return contactDetail.copy(str, str2, hashSet, hashSet2, str11, str12, str10, i12, hashSet4, str9, str8, bool2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getContactName() {
        return this.contactName;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getPaymentInstrumentId() {
        return this.paymentInstrumentId;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Boolean getIsDirty() {
        return this.isDirty;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getContactNickName() {
        return this.contactNickName;
    }

    public final HashSet<String> component3() {
        return this.allPhoneNumberList;
    }

    public final HashSet<String> component4() {
        return this.emailIdList;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getMerchantId() {
        return this.merchantId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getContactId() {
        return this.contactId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPrimaryPhoneNumber() {
        return this.primaryPhoneNumber;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getContactType() {
        return this.contactType;
    }

    public final HashSet<HicDZW> component9() {
        return this.paymentInstrument;
    }

    public final ContactDetail copy(String contactName, String contactNickName, HashSet<String> allPhoneNumberList, HashSet<String> emailIdList, String merchantId, String contactId, String primaryPhoneNumber, int contactType, HashSet<HicDZW> paymentInstrument, String paymentInstrumentId, String version, Boolean isDirty) {
        return new ContactDetail(contactName, contactNickName, allPhoneNumberList, emailIdList, merchantId, contactId, primaryPhoneNumber, contactType, paymentInstrument, paymentInstrumentId, version, isDirty);
    }

    public final ContactDetail copyNameIndices(int nameSearchStartIndex, int nameSearchEndIndex) {
        ContactDetail contactDetailCopy = copy();
        contactDetailCopy.nameSearchStartIndex = Integer.valueOf(nameSearchStartIndex);
        contactDetailCopy.nameSearchEndIndex = Integer.valueOf(nameSearchEndIndex);
        return contactDetailCopy;
    }

    public final ContactDetail copyNumberIndices(int numberSearchStartIndex, int numberSearchEndIndex) {
        ContactDetail contactDetailCopy = copy();
        contactDetailCopy.numberSearchStartIndex = Integer.valueOf(numberSearchStartIndex);
        contactDetailCopy.numberSearchEndIndex = Integer.valueOf(numberSearchEndIndex);
        return contactDetailCopy;
    }

    public boolean equals(Object other) {
        ContactDetail contactDetail = other instanceof ContactDetail ? (ContactDetail) other : null;
        if (contactDetail == null) {
            return false;
        }
        if (!TextUtils.isEmpty(this.contactName) && !TextUtils.isEmpty(this.primaryPhoneNumber)) {
            return StringsKt.equals(this.contactName, contactDetail.contactName, true) && StringsKt.equals(this.primaryPhoneNumber, contactDetail.primaryPhoneNumber, false);
        }
        if (TextUtils.isEmpty(this.contactId) || TextUtils.isEmpty(this.primaryPhoneNumber)) {
            return StringsKt.equals(contactDetail.contactId, this.contactId, false);
        }
        return StringsKt.equals(this.contactId, contactDetail.contactId, false) && StringsKt.equals(this.primaryPhoneNumber, contactDetail.primaryPhoneNumber, false);
    }

    public final String getAccountRefId() {
        return this.accountRefId;
    }

    public final HashSet<String> getAllPhoneNumberList() {
        return this.allPhoneNumberList;
    }

    public final String getBankAccount() {
        return this.bankAccount;
    }

    public final String getBankName() {
        return this.bankName;
    }

    public final String getBankingName() {
        return this.bankingName;
    }

    public final String getCmId() {
        return this.cmId;
    }

    public final String getContactDisplayDetail() {
        return this.contactDisplayDetail;
    }

    public final String getContactId() {
        return this.contactId;
    }

    public final String getContactName() {
        return this.contactName;
    }

    public final String getContactNewAddedTimeLocal() {
        return this.contactNewAddedTimeLocal;
    }

    public final String getContactNewTime() {
        return this.contactNewTime;
    }

    public final String getContactNickName() {
        return this.contactNickName;
    }

    public final String getContactScore() {
        return this.contactScore;
    }

    public final String getContactStatus() {
        return this.contactStatus;
    }

    public final int getContactType() {
        return this.contactType;
    }

    public final String getCustomerId() {
        return this.customerId;
    }

    public final String getDisplayImageUrl() {
        return this.displayImageUrl;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final String getDisplayProfileHex() {
        return this.displayProfileHex;
    }

    public final HashSet<String> getEmailIdList() {
        return this.emailIdList;
    }

    public final String getIfsc() {
        return this.ifsc;
    }

    public final XbU7b getImageSource() {
        return this.imageSource;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getInputStringCheck() {
        return this.inputStringCheck;
    }

    public final String getInstrumentImageUrl() {
        return this.instrumentImageUrl;
    }

    public final String getLastTxnAmount() {
        return this.lastTxnAmount;
    }

    public final String getLastTxnHistoryMsg() {
        return this.lastTxnHistoryMsg;
    }

    public final String getLastTxnTimeStamp() {
        return this.lastTxnTimeStamp;
    }

    public final String getLocalImageUrl() {
        return this.localImageUrl;
    }

    public final String getLocalName() {
        return this.localName;
    }

    public final String getMccCode() {
        return this.mccCode;
    }

    public final String getMerchantId() {
        return this.merchantId;
    }

    public final String getMobileWithCountryCode() {
        return this.mobileWithCountryCode;
    }

    public final String getMode() {
        return this.mode;
    }

    public final Integer getNameSearchEndIndex() {
        return this.nameSearchEndIndex;
    }

    public final Integer getNameSearchStartIndex() {
        return this.nameSearchStartIndex;
    }

    public final Integer getNumberSearchEndIndex() {
        return this.numberSearchEndIndex;
    }

    public final Integer getNumberSearchStartIndex() {
        return this.numberSearchStartIndex;
    }

    public final HashSet<HicDZW> getPaymentInstrument() {
        return this.paymentInstrument;
    }

    public final String getPaymentInstrumentId() {
        return this.paymentInstrumentId;
    }

    public final String getPaymentInstrumentType() {
        return this.paymentInstrumentType;
    }

    public final String getPrimaryPhoneNumber() {
        return this.primaryPhoneNumber;
    }

    public final String getReceiverType() {
        return this.receiverType;
    }

    public final ReceiverUserState getReceiverUserState() {
        return this.receiverUserState;
    }

    public final String getRecentPaidAmount() {
        return this.recentPaidAmount;
    }

    public final Boolean getShowBusinessTag() {
        return this.showBusinessTag;
    }

    public final Boolean getShowContactDataInMapperResult() {
        return this.showContactDataInMapperResult;
    }

    public final Boolean getShowVerifiedTick() {
        return this.showVerifiedTick;
    }

    public final String getSubText2() {
        return this.subText2;
    }

    public final String getUId() {
        return this.uId;
    }

    public final String getVersion() {
        return this.version;
    }

    public final String getVpa() {
        return this.vpa;
    }

    public final String getVpaType() {
        return this.vpaType;
    }

    public int hashCode() {
        if (!TextUtils.isEmpty(this.contactName) && !TextUtils.isEmpty(this.primaryPhoneNumber)) {
            String str = this.contactName;
            int iHashCode = str != null ? str.hashCode() : 0;
            String str2 = this.primaryPhoneNumber;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }
        if (!TextUtils.isEmpty(this.contactId) && !TextUtils.isEmpty(this.primaryPhoneNumber)) {
            String str3 = this.contactId;
            int iHashCode2 = str3 != null ? str3.hashCode() : 0;
            String str4 = this.primaryPhoneNumber;
            return iHashCode2 + (str4 != null ? str4.hashCode() : 0);
        }
        if (TextUtils.isEmpty(this.contactId)) {
            return super.hashCode();
        }
        String str5 = this.contactId;
        if (str5 != null) {
            return str5.hashCode();
        }
        return 0;
    }

    public final Boolean isDirty() {
        return this.isDirty;
    }

    /* JADX INFO: renamed from: isEnteredMobileNo, reason: from getter */
    public final Boolean getIsEnteredMobileNo() {
        return this.isEnteredMobileNo;
    }

    /* JADX INFO: renamed from: isNewFlagVisible, reason: from getter */
    public final boolean getIsNewFlagVisible() {
        return this.isNewFlagVisible;
    }

    /* JADX INFO: renamed from: isNewTagVisible, reason: from getter */
    public final boolean getIsNewTagVisible() {
        return this.isNewTagVisible;
    }

    /* JADX INFO: renamed from: isPaytmUser, reason: from getter */
    public final boolean getIsPaytmUser() {
        return this.isPaytmUser;
    }

    /* JADX INFO: renamed from: isPinned, reason: from getter */
    public final boolean getIsPinned() {
        return this.isPinned;
    }

    /* JADX INFO: renamed from: isReceiverItem, reason: from getter */
    public final Boolean getIsReceiverItem() {
        return this.isReceiverItem;
    }

    /* JADX INFO: renamed from: isSelected, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    public final void setAccountRefId(String str) {
        this.accountRefId = str;
    }

    public final void setAllPhoneNumberList(HashSet<String> hashSet) {
        this.allPhoneNumberList = hashSet;
    }

    public final void setBankAccount(String str) {
        this.bankAccount = str;
    }

    public final void setBankName(String str) {
        this.bankName = str;
    }

    public final void setBankingName(String str) {
        this.bankingName = str;
    }

    public final void setCmId(String str) {
        this.cmId = str;
    }

    public final void setContactDisplayDetail(String str) {
        this.contactDisplayDetail = str;
    }

    public final void setContactId(String str) {
        this.contactId = str;
    }

    public final void setContactName(String str) {
        this.contactName = str;
    }

    public final void setContactNewAddedTimeLocal(String str) {
        this.contactNewAddedTimeLocal = str;
    }

    public final void setContactNewTime(String str) {
        this.contactNewTime = str;
    }

    public final void setContactNickName(String str) {
        this.contactNickName = str;
    }

    public final void setContactScore(String str) {
        this.contactScore = str;
    }

    public final void setContactStatus(String str) {
        this.contactStatus = str;
    }

    public final void setContactType(int i10) {
        this.contactType = i10;
    }

    public final void setCustomerId(String str) {
        this.customerId = str;
    }

    public final void setDirty(Boolean bool) {
        this.isDirty = bool;
    }

    public final void setDisplayImageUrl(String str) {
        this.displayImageUrl = str;
    }

    public final void setDisplayName(String str) {
        this.displayName = str;
    }

    public final void setDisplayProfileHex(String str) {
        this.displayProfileHex = str;
    }

    public final void setEmailIdList(HashSet<String> hashSet) {
        this.emailIdList = hashSet;
    }

    public final void setEnteredMobileNo(Boolean bool) {
        this.isEnteredMobileNo = bool;
    }

    public final void setIfsc(String str) {
        this.ifsc = str;
    }

    public final void setImageSource(XbU7b xbU7b) {
        Intrinsics.checkNotNullParameter(xbU7b, "<set-?>");
        this.imageSource = xbU7b;
    }

    public final void setImageUrl(String str) {
        this.imageUrl = str;
    }

    public final void setInputStringCheck(String str) {
        this.inputStringCheck = str;
    }

    public final void setInstrumentImageUrl(String str) {
        this.instrumentImageUrl = str;
    }

    public final void setLastTxnAmount(String str) {
        this.lastTxnAmount = str;
    }

    public final void setLastTxnHistoryMsg(String str) {
        this.lastTxnHistoryMsg = str;
    }

    public final void setLastTxnTimeStamp(String str) {
        this.lastTxnTimeStamp = str;
    }

    public final void setLocalImageUrl(String str) {
        this.localImageUrl = str;
    }

    public final void setLocalName(String str) {
        this.localName = str;
    }

    public final void setMccCode(String str) {
        this.mccCode = str;
    }

    public final void setMerchantId(String str) {
        this.merchantId = str;
    }

    public final void setMobileWithCountryCode(String str) {
        this.mobileWithCountryCode = str;
    }

    public final void setMode(String str) {
        this.mode = str;
    }

    public final void setNameSearchEndIndex(Integer num) {
        this.nameSearchEndIndex = num;
    }

    public final void setNameSearchStartIndex(Integer num) {
        this.nameSearchStartIndex = num;
    }

    public final void setNewFlagVisible(boolean z10) {
        this.isNewFlagVisible = z10;
    }

    public final void setNewTagVisible(boolean z10) {
        this.isNewTagVisible = z10;
    }

    public final void setNumberSearchEndIndex(Integer num) {
        this.numberSearchEndIndex = num;
    }

    public final void setNumberSearchStartIndex(Integer num) {
        this.numberSearchStartIndex = num;
    }

    public final void setPaymentInstrument(HashSet<HicDZW> hashSet) {
        this.paymentInstrument = hashSet;
    }

    public final void setPaymentInstrumentId(String str) {
        this.paymentInstrumentId = str;
    }

    public final void setPaymentInstrumentType(String str) {
        this.paymentInstrumentType = str;
    }

    public final void setPaytmUser(boolean z10) {
        this.isPaytmUser = z10;
    }

    public final void setPinned(boolean z10) {
        this.isPinned = z10;
    }

    public final void setPrimaryPhoneNumber(String str) {
        this.primaryPhoneNumber = str;
    }

    public final void setReceiverItem(Boolean bool) {
        this.isReceiverItem = bool;
    }

    public final void setReceiverType(String str) {
        this.receiverType = str;
    }

    public final void setReceiverUserState(ReceiverUserState receiverUserState) {
        this.receiverUserState = receiverUserState;
    }

    public final void setRecentPaidAmount(String str) {
        this.recentPaidAmount = str;
    }

    public final void setSelected(boolean z10) {
        this.isSelected = z10;
    }

    public final void setShowBusinessTag(Boolean bool) {
        this.showBusinessTag = bool;
    }

    public final void setShowContactDataInMapperResult(Boolean bool) {
        this.showContactDataInMapperResult = bool;
    }

    public final void setShowVerifiedTick(Boolean bool) {
        this.showVerifiedTick = bool;
    }

    public final void setSubText2(String str) {
        this.subText2 = str;
    }

    public final void setUId(String str) {
        this.uId = str;
    }

    public final void setVersion(String str) {
        this.version = str;
    }

    public final void setVpa(String str) {
        this.vpa = str;
    }

    public final void setVpaType(String str) {
        this.vpaType = str;
    }

    public String toString() {
        return "ContactDetail(contactName=" + this.contactName + ", contactNickName=" + this.contactNickName + ", allPhoneNumberList=" + this.allPhoneNumberList + ", emailIdList=" + this.emailIdList + ", merchantId=" + this.merchantId + ", contactId=" + this.contactId + ", primaryPhoneNumber=" + this.primaryPhoneNumber + ", contactType=" + this.contactType + ", paymentInstrument=" + this.paymentInstrument + ", paymentInstrumentId=" + this.paymentInstrumentId + ", version=" + this.version + ", isDirty=" + this.isDirty + ")";
    }

    public /* synthetic */ ContactDetail(String str, String str2, HashSet hashSet, HashSet hashSet2, String str3, String str4, String str5, int i10, HashSet hashSet3, String str6, String str7, Boolean bool, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? new HashSet() : hashSet, (i11 & 8) != 0 ? new HashSet() : hashSet2, (i11 & 16) != 0 ? null : str3, (i11 & 32) != 0 ? null : str4, (i11 & 64) != 0 ? null : str5, (i11 & 128) != 0 ? 1 : i10, (i11 & 256) != 0 ? new HashSet() : hashSet3, (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str6, (i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? "-1" : str7, (i11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? Boolean.FALSE : bool);
    }

    public final ContactDetail copy() {
        ContactDetail contactDetail = new ContactDetail(null, null, null, null, null, null, null, 0, null, null, null, null, 4095, null);
        contactDetail.contactName = this.contactName;
        contactDetail.contactNickName = this.contactNickName;
        contactDetail.allPhoneNumberList = this.allPhoneNumberList;
        contactDetail.emailIdList = this.emailIdList;
        contactDetail.merchantId = this.merchantId;
        contactDetail.contactId = this.contactId;
        contactDetail.primaryPhoneNumber = this.primaryPhoneNumber;
        contactDetail.contactType = this.contactType;
        contactDetail.paymentInstrument = this.paymentInstrument;
        contactDetail.paymentInstrumentId = this.paymentInstrumentId;
        contactDetail.version = this.version;
        contactDetail.isDirty = this.isDirty;
        contactDetail.isSelected = this.isSelected;
        contactDetail.imageUrl = this.imageUrl;
        contactDetail.localImageUrl = this.localImageUrl;
        contactDetail.contactDisplayDetail = this.contactDisplayDetail;
        contactDetail.contactStatus = this.contactStatus;
        contactDetail.contactScore = this.contactScore;
        contactDetail.contactNewTime = this.contactNewTime;
        contactDetail.uId = this.uId;
        contactDetail.mode = this.mode;
        contactDetail.ifsc = this.ifsc;
        contactDetail.contactNewAddedTimeLocal = this.contactNewAddedTimeLocal;
        contactDetail.customerId = this.customerId;
        contactDetail.bankName = this.bankName;
        contactDetail.bankAccount = this.bankAccount;
        contactDetail.vpa = this.vpa;
        contactDetail.accountRefId = this.accountRefId;
        contactDetail.displayName = this.displayName;
        contactDetail.lastTxnTimeStamp = this.lastTxnTimeStamp;
        contactDetail.lastTxnAmount = this.lastTxnAmount;
        contactDetail.bankingName = this.bankingName;
        contactDetail.recentPaidAmount = this.recentPaidAmount;
        contactDetail.isPaytmUser = this.isPaytmUser;
        contactDetail.displayProfileHex = this.displayProfileHex;
        contactDetail.localName = this.localName;
        contactDetail.displayImageUrl = this.displayImageUrl;
        contactDetail.imageSource = this.imageSource;
        contactDetail.isPinned = this.isPinned;
        contactDetail.isNewTagVisible = this.isNewTagVisible;
        contactDetail.lastTxnHistoryMsg = this.lastTxnHistoryMsg;
        contactDetail.paymentInstrumentType = this.paymentInstrumentType;
        contactDetail.vpaType = this.vpaType;
        contactDetail.mobileWithCountryCode = this.mobileWithCountryCode;
        contactDetail.isNewFlagVisible = this.isNewFlagVisible;
        contactDetail.cmId = this.cmId;
        contactDetail.inputStringCheck = this.inputStringCheck;
        contactDetail.instrumentImageUrl = this.instrumentImageUrl;
        contactDetail.isEnteredMobileNo = this.isEnteredMobileNo;
        contactDetail.mccCode = this.mccCode;
        contactDetail.receiverType = this.receiverType;
        contactDetail.subText2 = this.subText2;
        contactDetail.isReceiverItem = this.isReceiverItem;
        contactDetail.nameSearchStartIndex = this.nameSearchStartIndex;
        contactDetail.nameSearchEndIndex = this.nameSearchEndIndex;
        contactDetail.numberSearchStartIndex = this.numberSearchStartIndex;
        contactDetail.numberSearchEndIndex = this.numberSearchEndIndex;
        contactDetail.receiverUserState = this.receiverUserState;
        contactDetail.showVerifiedTick = this.showVerifiedTick;
        contactDetail.showBusinessTag = this.showBusinessTag;
        contactDetail.showContactDataInMapperResult = this.showContactDataInMapperResult;
        return contactDetail;
    }

    public ContactDetail(String str, String str2, HashSet<String> hashSet, HashSet<String> hashSet2, String str3, String str4, String str5, int i10, HashSet<HicDZW> hashSet3, String str6, String str7, Boolean bool) {
        this.contactName = str;
        this.contactNickName = str2;
        this.allPhoneNumberList = hashSet;
        this.emailIdList = hashSet2;
        this.merchantId = str3;
        this.contactId = str4;
        this.primaryPhoneNumber = str5;
        this.contactType = i10;
        this.paymentInstrument = hashSet3;
        this.paymentInstrumentId = str6;
        this.version = str7;
        this.isDirty = bool;
        this.uId = str4 + str5;
        this.isPaytmUser = true;
        this.imageSource = XbU7b.NONE;
        this.isReceiverItem = Boolean.FALSE;
    }
}
