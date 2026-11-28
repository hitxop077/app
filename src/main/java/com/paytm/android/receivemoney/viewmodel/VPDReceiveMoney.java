package com.paytm.android.receivemoney.viewmodel;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import androidx.lifecycle.CuakH3s9;
import com.paytm.android.pd.base.viewmodel.VPDBaseLegacyViewModel;
import com.paytm.android.receivemoney.VVpVRy;
import com.paytm.network.utils.RedirectTrail;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;
import kotlinx.coroutines.VX4rr;
import kotlinx.coroutines.ZTkvew3;
import kotlinx.coroutines.flow.CWlPQz9u;
import kotlinx.coroutines.flow.FsJiNjAN;
import kotlinx.coroutines.flow.ItX6BnZf;
import kotlinx.coroutines.flow.JQAVH;
import kotlinx.coroutines.flow.Lx1jI;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.storefront.mapper.SFAsyncDataSourceManager;
import net.one97.storefront.modal.SanitizedResponseModel;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.Properties;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.SFConstants;
import p021ai.protectt.app.security.attestation.RkpDetection;
import p497q7.Kuh1mAB7;
import p497q7.SFMiYa;
import p524r4.HicDZW;
import p760z3.O5Z56VT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000à\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 «\u00012\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002¬\u0001B5\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0001\u0010\n\u001a\u00020\t\u0012\b\b\u0001\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0019\u001a\u00020\u00102\u0016\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u00160\u0015j\b\u0012\u0004\u0012\u00020\u0016`\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001b\u001a\u00020\u00102\u0016\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u00160\u0015j\b\u0012\u0004\u0012\u00020\u0016`\u0017H\u0002¢\u0006\u0004\b\u001b\u0010\u001aJ/\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u001c2\u0016\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u00160\u0015j\b\u0012\u0004\u0012\u00020\u0016`\u0017H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ \u0010$\u001a\u00020\u00102\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"H\u0082@¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020\u00102\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0010H\u0002¢\u0006\u0004\b*\u0010\u0014J'\u0010-\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\"2\u0006\u0010+\u001a\u00020\u000e2\u0006\u0010,\u001a\u00020\u000eH\u0002¢\u0006\u0004\b-\u0010.J\u0015\u00101\u001a\u00020\u00102\u0006\u00100\u001a\u00020/¢\u0006\u0004\b1\u00102J\u001d\u00104\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\"2\u0006\u00100\u001a\u000203¢\u0006\u0004\b4\u00105J\u0015\u00107\u001a\u00020\u00102\u0006\u00100\u001a\u000206¢\u0006\u0004\b7\u00108J\u0015\u0010:\u001a\u00020\u00102\u0006\u00100\u001a\u000209¢\u0006\u0004\b:\u0010;J\"\u0010>\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\"2\b\b\u0002\u0010=\u001a\u00020<H\u0086@¢\u0006\u0004\b>\u0010?J\u0015\u0010@\u001a\u00020\u00102\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b@\u0010)J\u0015\u0010C\u001a\u00020\u00102\u0006\u0010B\u001a\u00020A¢\u0006\u0004\bC\u0010DJ\r\u0010E\u001a\u00020\u0010¢\u0006\u0004\bE\u0010\u0014J\u0015\u0010G\u001a\u00020\u00102\u0006\u0010F\u001a\u00020<¢\u0006\u0004\bG\u0010HJ+\u0010N\u001a\u00020\u00102\u0006\u0010I\u001a\u00020\"2\u0006\u0010J\u001a\u00020\u000e2\f\u0010M\u001a\b\u0012\u0004\u0012\u00020L0K¢\u0006\u0004\bN\u0010OJ%\u0010T\u001a\u00020\u00102\u0006\u0010Q\u001a\u00020P2\u000e\b\u0002\u0010S\u001a\b\u0012\u0004\u0012\u00020\u000e0R¢\u0006\u0004\bT\u0010UJ\r\u0010V\u001a\u00020\u0010¢\u0006\u0004\bV\u0010\u0014J\r\u0010W\u001a\u00020\u0010¢\u0006\u0004\bW\u0010\u0014J\r\u0010X\u001a\u00020\u0010¢\u0006\u0004\bX\u0010\u0014J\r\u0010Y\u001a\u00020\u0010¢\u0006\u0004\bY\u0010\u0014J\r\u0010Z\u001a\u00020\u0010¢\u0006\u0004\bZ\u0010\u0014J\r\u0010[\u001a\u00020\u0010¢\u0006\u0004\b[\u0010\u0014J\r\u0010\\\u001a\u00020\u0010¢\u0006\u0004\b\\\u0010\u0014J\r\u0010]\u001a\u00020\u0010¢\u0006\u0004\b]\u0010\u0014J\r\u0010^\u001a\u00020\u0010¢\u0006\u0004\b^\u0010\u0014J\r\u0010_\u001a\u00020\u0010¢\u0006\u0004\b_\u0010\u0014J\r\u0010`\u001a\u00020\u0010¢\u0006\u0004\b`\u0010\u0014J\u0017\u0010c\u001a\u00020\u00102\b\u0010b\u001a\u0004\u0018\u00010a¢\u0006\u0004\bc\u0010dJ\u0017\u0010e\u001a\u00020\u00102\b\u0010b\u001a\u0004\u0018\u00010a¢\u0006\u0004\be\u0010dJ\u0015\u0010g\u001a\u00020\u00102\u0006\u0010f\u001a\u00020\u000e¢\u0006\u0004\bg\u0010\u0012J\u0015\u0010i\u001a\u00020\u00102\u0006\u0010h\u001a\u00020\u000e¢\u0006\u0004\bi\u0010\u0012J\r\u0010j\u001a\u00020\u0010¢\u0006\u0004\bj\u0010\u0014J\r\u0010k\u001a\u00020\u0010¢\u0006\u0004\bk\u0010\u0014J\u0018\u0010l\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\"H\u0086@¢\u0006\u0004\bl\u0010mR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\bn\u0010o\u001a\u0004\bp\u0010qR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\br\u0010s\u001a\u0004\bt\u0010uR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\bv\u0010w\u001a\u0004\bx\u0010yR\u0014\u0010\u000b\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bz\u0010wR\u0016\u0010}\u001a\u0004\u0018\u00010\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b{\u0010|R\u0017\u0010\u0080\u0001\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b~\u0010\u007fR3\u0010\u0089\u0001\u001a\f\u0012\u0005\u0012\u00030\u0082\u0001\u0018\u00010\u0081\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0083\u0001\u0010\u0084\u0001\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001\"\u0006\b\u0087\u0001\u0010\u0088\u0001R\u0018\u0010\u008b\u0001\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008a\u0001\u0010|R\u001e\u0010\u008f\u0001\u001a\t\u0012\u0004\u0012\u00020/0\u008c\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R$\u0010\u0093\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00160\u0090\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R\u0018\u0010\u0095\u0001\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0094\u0001\u0010|R#\u0010\u009b\u0001\u001a\t\u0012\u0004\u0012\u00020<0\u0096\u00018\u0006¢\u0006\u0010\n\u0006\b\u0097\u0001\u0010\u0098\u0001\u001a\u0006\b\u0099\u0001\u0010\u009a\u0001R\u001e\u0010\u009d\u0001\u001a\t\u0012\u0004\u0012\u0002090\u0096\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u0098\u0001R#\u0010£\u0001\u001a\t\u0012\u0004\u0012\u0002090\u009e\u00018\u0006¢\u0006\u0010\n\u0006\b\u009f\u0001\u0010 \u0001\u001a\u0006\b¡\u0001\u0010¢\u0001R\u001e\u0010¥\u0001\u001a\t\u0012\u0004\u0012\u0002060\u0096\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¤\u0001\u0010\u0098\u0001R#\u0010¨\u0001\u001a\t\u0012\u0004\u0012\u0002060\u009e\u00018\u0006¢\u0006\u0010\n\u0006\b¦\u0001\u0010 \u0001\u001a\u0006\b§\u0001\u0010¢\u0001R\u001e\u0010ª\u0001\u001a\t\u0012\u0004\u0012\u00020\u000e0\u0096\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b©\u0001\u0010\u0098\u0001¨\u0006\u00ad\u0001"}, d2 = {"Lcom/paytm/android/receivemoney/viewmodel/VPDReceiveMoney;", "Lcom/paytm/android/pd/base/viewmodel/VPDBaseLegacyViewModel;", "LF4/AAnYcst;", "LO3/RFQ3AA8;", "communicator", "Lcom/paytm/android/pd/common/manager/utility/MY3jR;", "utility", "LG3/MY3jR;", "analyticsManager", "Lkotlinx/coroutines/UjGBKKw;", "ioDispatcher", "defaultDispatcher", "<init>", "(LO3/RFQ3AA8;Lcom/paytm/android/pd/common/manager/utility/MY3jR;LG3/MY3jR;Lkotlinx/coroutines/UjGBKKw;Lkotlinx/coroutines/UjGBKKw;)V", "", "message", "", "eeGvX4e", "(Ljava/lang/String;)V", "zqwV0", "()V", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", SFAsyncDataSourceManager.DESTINATION_VIEWS, "kwniG", "(Ljava/util/ArrayList;)V", "gUh8W", "Lnet/one97/storefront/modal/sfcommon/View;", SFConstants.VIEW, "eGN7m5", "(Lnet/one97/storefront/modal/sfcommon/View;Ljava/util/ArrayList;)V", "LD4/AAnYcst$AAnYcst;", "result", "Landroid/app/Activity;", "activity", "kYt7w", "(LD4/AAnYcst$AAnYcst;Landroid/app/Activity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LD4/RFQ3AA8;", "pdProfileQRData", "ytuWpJ", "(LD4/RFQ3AA8;)V", "pYrsb", "customMessage", "flowName", "jcL6PiUV", "(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;)V", "LD4/W7Cnq5;", "data", "t6NhO2", "(LD4/W7Cnq5;)V", "Lnet/one97/storefront/modal/SanitizedResponseModel;", "aJzbOa5L", "(Landroid/app/Activity;Lnet/one97/storefront/modal/SanitizedResponseModel;)V", "LD4/XbU7b;", "j7Fl83", "(LD4/XbU7b;)V", "LD4/N1vNRFSd;", "xtQACAHT", "(LD4/N1vNRFSd;)V", "", "isForcedUpdate", "cS1hSU", "(Landroid/app/Activity;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mtvoSHYx", "Landroid/content/Context;", "context", "lJEvO", "(Landroid/content/Context;)V", "uGNMI", "isLoading", "ygu2r", "(Z)V", "activityContext", HicDZW.KEY_ACC_REF_ID, "Lby9d0b1/AAnYcst;", "Landroid/content/Intent;", "launchForSetPinResult", "o8XBpFs", "(Landroid/app/Activity;Ljava/lang/String;Lby9d0b1/AAnYcst;)V", "LG3/LNd998w;", "eventAction", "", "eventLabels", "lRish", "(LG3/LNd998w;[Ljava/lang/String;)V", "rOicYIrx", "lLajV96G", "zY0gbzI", "dQccS3", "znIff", "kHUok5hr", "xaBTL6e", "bbHLTg0", "fxjjp3L", "lAA5v0F", "mO2eijT", "LD4/LNd998w;", "ctaData", "aaT6EaG", "(LD4/LNd998w;)V", "rGuJugJ", "screenName", "mbqfW", "amount", "mpAwBV", "p5ixf7A", "mnnFu", "ahxwvx7", "(Landroid/app/Activity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fdmP9GD", "Lcom/paytm/android/pd/common/manager/utility/MY3jR;", "rJZoEBN", "()Lcom/paytm/android/pd/common/manager/utility/MY3jR;", "vskcqLTQ", "LG3/MY3jR;", "getAnalyticsManager", "()LG3/MY3jR;", "pz7TsV", "Lkotlinx/coroutines/UjGBKKw;", "getIoDispatcher", "()Lkotlinx/coroutines/UjGBKKw;", "dNE3s", "i2VlO", "Ljava/lang/String;", RkpDetection.RKP_TAG, "zigsCJW", "Z", "screenLoadEventEmitted", "Lkotlinx/coroutines/ZTkvew3;", "LD4/AAnYcst;", "ca3iT", "Lkotlinx/coroutines/ZTkvew3;", "getDeferredProfileQRDataResult", "()Lkotlinx/coroutines/ZTkvew3;", "setDeferredProfileQRDataResult", "(Lkotlinx/coroutines/ZTkvew3;)V", "deferredProfileQRDataResult", "bBHqyf", "defaultBankName", "Lkotlinx/coroutines/channels/W7Cnq5;", "xnFvJEz", "Lkotlinx/coroutines/channels/W7Cnq5;", "receiveMoneyEvents", "", "cOkM2", "Ljava/util/Map;", "sfDataMap", "sRtu3PUY", "pulseScreenName", "Lkotlinx/coroutines/flow/ItX6BnZf;", "ytgMq", "Lkotlinx/coroutines/flow/ItX6BnZf;", "hOufK", "()Lkotlinx/coroutines/flow/ItX6BnZf;", "profileDataLoadedFlow", "lw3QOa", "_profileDateStateFlow", "Lkotlinx/coroutines/flow/CWlPQz9u;", "qLTwSRg", "Lkotlinx/coroutines/flow/CWlPQz9u;", "m8rcW6", "()Lkotlinx/coroutines/flow/CWlPQz9u;", "profileDataStateFlow", "kEFka3", "_qrDataStateFlow", "nhkrxQ", "nTsRtF9", "qrDataStateFlow", "gzG2nSGx", "_transactionId", "aunfN", "MY3jR", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VPDReceiveMoney extends VPDBaseLegacyViewModel<F4.AAnYcst> {
    public static final int lxTJQA = 8;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public String defaultBankName;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public final Map sfDataMap;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public ZTkvew3 deferredProfileQRDataResult;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public final UjGBKKw defaultDispatcher;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final com.paytm.android.pd.common.manager.utility.MY3jR utility;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public final ItX6BnZf _transactionId;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public final String TAG;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public final ItX6BnZf _qrDataStateFlow;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public final ItX6BnZf _profileDateStateFlow;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public final CWlPQz9u qrDataStateFlow;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public final UjGBKKw ioDispatcher;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public final CWlPQz9u profileDataStateFlow;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public String pulseScreenName;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final G3.MY3jR analyticsManager;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public final kotlinx.coroutines.channels.W7Cnq5 receiveMoneyEvents;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public final ItX6BnZf profileDataLoadedFlow;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public boolean screenLoadEventEmitted;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        int label;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPDReceiveMoney.this.new AAnYcst(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0 && i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            while (!VPDReceiveMoney.this.receiveMoneyEvents.isEmpty()) {
                kotlinx.coroutines.channels.W7Cnq5 w7Cnq5 = VPDReceiveMoney.this.receiveMoneyEvents;
                this.label = 1;
                if (w7Cnq5.sMxPLer(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements JQAVH {
            public final /* synthetic */ VPDReceiveMoney njNibPNp;

            public MY3jR(VPDReceiveMoney vPDReceiveMoney) {
                this.njNibPNp = vPDReceiveMoney;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public final Object emit(D4.W7Cnq5 w7Cnq5, Continuation continuation) {
                Object value;
                D4.XbU7b xbU7b = (D4.XbU7b) this.njNibPNp.getQrDataStateFlow().getValue();
                D4.XbU7b xbU7bAXYSYCVY = D4.XbU7b.aXYSYCVY(xbU7b, false, null, null, null, null, false, false, false, false, false, D4.MY3jR.copy$default(xbU7b.dUI84(), null, null, null, null, "", false, 47, null), null, null, null, w7Cnq5, null, null, 0L, null, false, false, false, null, null, false, 33537023, null);
                ItX6BnZf itX6BnZf = this.njNibPNp._qrDataStateFlow;
                do {
                    value = itX6BnZf.getValue();
                } while (!itX6BnZf.compareAndSet(value, xbU7bAXYSYCVY));
                Object objAXYSYCVY = VX4rr.aXYSYCVY(4000L, continuation);
                return objAXYSYCVY == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAXYSYCVY : Unit.INSTANCE;
            }
        }

        public GU39Hcg(Continuation<? super GU39Hcg> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPDReceiveMoney.this.new GU39Hcg(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.HicDZW hicDZWUYRSwDm = Lx1jI.uYRSwDm(VPDReceiveMoney.this.receiveMoneyEvents);
                MY3jR mY3jR = new MY3jR(VPDReceiveMoney.this);
                this.label = 1;
                if (hicDZWUYRSwDm.collect(mY3jR, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((GU39Hcg) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ Activity $activity;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(Activity activity, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$activity = activity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPDReceiveMoney.this.new LNd998w(this.$activity, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            VPDReceiveMoney.this.eeGvX4e("Fetching profile qr data");
            O3.RFQ3AA8 communicator = VPDReceiveMoney.this.getCommunicator();
            Activity activity = this.$activity;
            this.label = 1;
            Object objOG3PNj = communicator.oG3PNj(activity, this);
            return objOG3PNj == coroutine_suspended ? coroutine_suspended : objOG3PNj;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super D4.AAnYcst> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public N1vNRFSd(Continuation<? super N1vNRFSd> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VPDReceiveMoney.this.kYt7w(null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VPDReceiveMoney.this.cS1hSU(null, false, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {
        final /* synthetic */ Activity $activity;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(Activity activity, Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
            this.$activity = activity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPDReceiveMoney.this.new W7Cnq5(this.$activity, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            O3.RFQ3AA8 communicator = VPDReceiveMoney.this.getCommunicator();
            Activity activity = this.$activity;
            this.label = 1;
            Object objU4hrVG5i = communicator.u4hrVG5i(activity, this);
            return objU4hrVG5i == coroutine_suspended ? coroutine_suspended : objU4hrVG5i;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super String> continuation) {
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        final /* synthetic */ Activity $activity;
        final /* synthetic */ D4.RFQ3AA8 $data;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR {
            public final int eszJ2B0a = 12;
            public final int aXYSYCVY = 43;
            public final int eLbhX59K = 30;

            public final int aXYSYCVY() {
                return this.aXYSYCVY;
            }

            public final int eLbhX59K() {
                return this.eLbhX59K;
            }

            public final int eszJ2B0a() {
                return this.eszJ2B0a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(D4.RFQ3AA8 rfq3aa8, Activity activity, Continuation<? super XbU7b> continuation) {
            super(2, continuation);
            this.$data = rfq3aa8;
            this.$activity = activity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPDReceiveMoney.this.new XbU7b(this.$data, this.$activity, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int iUYRSwDm;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            boolean zEImdmIyv = ((D4.XbU7b) VPDReceiveMoney.this.getQrDataStateFlow().getValue()).eImdmIyv();
            int iOZ7qYn = VPDReceiveMoney.this.getUtility().oZ7qYn();
            if (zEImdmIyv) {
                MY3jR mY3jR = new MY3jR();
                int iUYRSwDm2 = VPDReceiveMoney.this.getUtility().uYRSwDm(mY3jR.eszJ2B0a());
                int iUYRSwDm3 = VPDReceiveMoney.this.getUtility().uYRSwDm(mY3jR.aXYSYCVY());
                iUYRSwDm = VPDReceiveMoney.this.getUtility().uYRSwDm(mY3jR.eLbhX59K());
                iOZ7qYn = (iOZ7qYn - iUYRSwDm2) - iUYRSwDm3;
            } else {
                iUYRSwDm = VPDReceiveMoney.this.getUtility().uYRSwDm(VVpVRy.eszJ2B0a.eszJ2B0a());
            }
            int i11 = iOZ7qYn - iUYRSwDm;
            VPDReceiveMoney.this.eeGvX4e("QR Size in pixels: " + i11);
            com.paytm.android.pd.common.manager.utility.MY3jR utility = VPDReceiveMoney.this.getUtility();
            String primaryVpaQrCodeImage = this.$data.getPrimaryVpaQrCodeImage();
            Activity activity = this.$activity;
            this.label = 1;
            Object objJAM6dcNA = utility.jAM6dcNA(primaryVpaQrCodeImage, activity, i11, this);
            return objJAM6dcNA == coroutine_suspended ? coroutine_suspended : objJAM6dcNA;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Bitmap> continuation) {
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VPDReceiveMoney(O3.RFQ3AA8 communicator, com.paytm.android.pd.common.manager.utility.MY3jR utility, G3.MY3jR analyticsManager, UjGBKKw ioDispatcher, UjGBKKw defaultDispatcher) {
        super(communicator);
        Intrinsics.checkNotNullParameter(communicator, "communicator");
        Intrinsics.checkNotNullParameter(utility, "utility");
        Intrinsics.checkNotNullParameter(analyticsManager, "analyticsManager");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        Intrinsics.checkNotNullParameter(defaultDispatcher, "defaultDispatcher");
        this.utility = utility;
        this.analyticsManager = analyticsManager;
        this.ioDispatcher = ioDispatcher;
        this.defaultDispatcher = defaultDispatcher;
        this.TAG = Reflection.getOrCreateKotlinClass(VPDReceiveMoney.class).getSimpleName();
        this.defaultBankName = "";
        this.receiveMoneyEvents = kotlinx.coroutines.channels.JQAVH.aXYSYCVY(IntCompanionObject.MAX_VALUE, null, null, 6, null);
        this.sfDataMap = new LinkedHashMap();
        this.pulseScreenName = "mt_p2p_receive_money";
        this.profileDataLoadedFlow = FsJiNjAN.eszJ2B0a(Boolean.FALSE);
        ItX6BnZf itX6BnZfEszJ2B0a = FsJiNjAN.eszJ2B0a(new D4.N1vNRFSd(null, null, null, false, null, null, false, false, false, 511, null));
        this._profileDateStateFlow = itX6BnZfEszJ2B0a;
        this.profileDataStateFlow = Lx1jI.aXYSYCVY(itX6BnZfEszJ2B0a);
        boolean z10 = false;
        String str = null;
        boolean z11 = false;
        ItX6BnZf itX6BnZfEszJ2B0a2 = FsJiNjAN.eszJ2B0a(new D4.XbU7b(z10, null, null, str, null, z11, false, false, false, false, null, null, null, null, null, null, null, 0L, null, false, false, false, null, null, false, 33554431, null));
        this._qrDataStateFlow = itX6BnZfEszJ2B0a2;
        this.qrDataStateFlow = Lx1jI.aXYSYCVY(itX6BnZfEszJ2B0a2);
        this._transactionId = FsJiNjAN.eszJ2B0a("-1");
        zqwV0();
    }

    public static /* synthetic */ void vtWRdB6(VPDReceiveMoney vPDReceiveMoney, G3.LNd998w lNd998w, String[] strArr, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            strArr = new String[0];
        }
        vPDReceiveMoney.lRish(lNd998w, strArr);
    }

    public final void aJzbOa5L(Activity activity, SanitizedResponseModel data) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(data, "data");
        ArrayList arrayList = new ArrayList();
        for (View view : data.getRvWidgets()) {
            try {
                if (!Intrinsics.areEqual(view.getType(), "custom") || O5Z56VT6.eszJ2B0a(view)) {
                    eeGvX4e("other views without type == custom from store front");
                    arrayList.add(view);
                } else {
                    Properties properties = view.getProperties();
                    String customType = properties != null ? properties.getCustomType() : null;
                    if (customType != null) {
                        int iHashCode = customType.hashCode();
                        if (iHashCode != 333554456) {
                            if (iHashCode != 350392966) {
                                if (iHashCode == 1482732856 && customType.equals("user_profile_details")) {
                                    gUh8W(arrayList);
                                }
                            } else if (customType.equals("recent_txn")) {
                                eGN7m5(view, arrayList);
                            }
                        } else if (customType.equals("user_qr_details")) {
                            kwniG(arrayList);
                        }
                    }
                    eeGvX4e("other views from store front");
                    arrayList.add(view);
                }
            } catch (Exception e10) {
                jcL6PiUV(activity, "error in processing store front data due to " + e10.getMessage(), "setStoreFrontData");
                Ac.HicDZW.zDWsfFRp(new Throwable("VPDReceiveMoney SF Process Error: " + Kuh1mAB7.eszJ2B0a(e10)));
            }
        }
        data.setRenderList(arrayList);
    }

    public final void aaT6EaG(D4.LNd998w ctaData) {
        if (ctaData == null || ctaData.getTag().length() == 0) {
            return;
        }
        G3.LNd998w lNd998w = G3.LNd998w.RECEIVE_MONEY_NOTE_STRIP_IMPRESSION;
        eeGvX4e(lNd998w + " event fire");
        lRish(lNd998w, new String[]{ctaData.getTag(), ctaData.getTitle(), ctaData.getCtaText(), ctaData.getCampaignId()});
    }

    public final Object ahxwvx7(Activity activity, Continuation continuation) {
        Object objCS1hSU = cS1hSU(activity, true, continuation);
        return objCS1hSU == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCS1hSU : Unit.INSTANCE;
    }

    public final void bbHLTg0() {
        vtWRdB6(this, G3.LNd998w.RECEIVE_MONEY_ADD_BANK_CLICKED, null, 2, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00a5, code lost:
    
        if (r13.kYt7w((D4.AAnYcst.C0027AAnYcst) r14, r12, r0) == r1) goto L41;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object cS1hSU(android.app.Activity r12, boolean r13, kotlin.coroutines.Continuation r14) {
        /*
            Method dump skipped, instruction units count: 227
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.receivemoney.viewmodel.VPDReceiveMoney.cS1hSU(android.app.Activity, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void dQccS3() {
        lRish(G3.LNd998w.RECEIVE_MONEY_SHARE_CTA_CLICKED, new String[]{"", "", "", "thin_qr"});
    }

    public final void eGN7m5(View view, ArrayList views) {
        Object obj;
        eeGvX4e("got recent txn from store front");
        if (this.sfDataMap.containsKey("recent_txn")) {
            views.add(MapsKt.getValue(this.sfDataMap, "recent_txn"));
            return;
        }
        List<Item> items = view.getItems();
        Intrinsics.checkNotNullExpressionValue(items, "getItems(...)");
        Iterator<T> it2 = items.iterator();
        while (true) {
            obj = null;
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            SFJsonObject customProperties = ((Item) next).getCustomProperties();
            if (Intrinsics.areEqual(customProperties != null ? customProperties.getString("custom_type") : null, "recent_txn_item")) {
                obj = next;
                break;
            }
        }
        Item item = (Item) obj;
        if (item != null) {
            String str = item.getmName();
            if (str == null) {
                str = "";
            }
            String url = item.getUrl();
            D4.GU39Hcg gU39Hcg = new D4.GU39Hcg(str, url != null ? url : "", this._transactionId);
            this.sfDataMap.put("recent_txn", gU39Hcg);
            views.add(gU39Hcg);
        }
    }

    public final void fxjjp3L() {
        lRish(G3.LNd998w.RECEIVE_MONEY_COPY_CLICKED, new String[]{"", "", "", "thin_qr"});
    }

    public final void gUh8W(ArrayList views) {
        eeGvX4e("got user profile details from store front");
        views.add((D4.N1vNRFSd) this.profileDataStateFlow.getValue());
    }

    /* JADX INFO: renamed from: hOufK, reason: from getter */
    public final ItX6BnZf getProfileDataLoadedFlow() {
        return this.profileDataLoadedFlow;
    }

    public final void j7Fl83(D4.XbU7b data) {
        Object value;
        Intrinsics.checkNotNullParameter(data, "data");
        ItX6BnZf itX6BnZf = this._qrDataStateFlow;
        do {
            value = itX6BnZf.getValue();
        } while (!itX6BnZf.compareAndSet(value, data));
    }

    public final void jcL6PiUV(Activity activity, String customMessage, String flowName) {
        if (activity.isDestroyed() || activity.isFinishing()) {
            return;
        }
        O3.RFQ3AA8.MY3jR.aXYSYCVY(getCommunicator(), activity, customMessage, "FPDReceiveMoney", flowName, null, 16, null);
    }

    public final void kHUok5hr() {
        vtWRdB6(this, G3.LNd998w.RECEIVE_MONEY_BACK_CLICKED, null, 2, null);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object kYt7w(D4.AAnYcst.C0027AAnYcst c0027AAnYcst, Activity activity, Continuation continuation) {
        N1vNRFSd n1vNRFSd;
        VPDReceiveMoney vPDReceiveMoney;
        ZTkvew3 zTkvew3AXYSYCVY;
        D4.RFQ3AA8 rfq3aa8;
        VPDReceiveMoney vPDReceiveMoney2;
        Bitmap bitmap;
        Object objRjljd6i;
        Bitmap bitmap2;
        D4.RFQ3AA8 rfq3aa9;
        Activity activity2 = activity;
        if (continuation instanceof N1vNRFSd) {
            n1vNRFSd = (N1vNRFSd) continuation;
            int i10 = n1vNRFSd.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                n1vNRFSd.label = i10 - Integer.MIN_VALUE;
            } else {
                n1vNRFSd = new N1vNRFSd(continuation);
            }
        } else {
            n1vNRFSd = new N1vNRFSd(continuation);
        }
        Object obj = n1vNRFSd.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = n1vNRFSd.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            eeGvX4e("getProfileQRData success -> profile data " + c0027AAnYcst.eszJ2B0a());
            try {
                D4.RFQ3AA8 rfq3aa8EszJ2B0a = c0027AAnYcst.eszJ2B0a();
                zTkvew3AXYSYCVY = kotlinx.coroutines.Lx1jI.aXYSYCVY(CuakH3s9.eszJ2B0a(this), null, null, new W7Cnq5(activity2, null), 3, null);
                ZTkvew3 zTkvew3AXYSYCVY2 = kotlinx.coroutines.Lx1jI.aXYSYCVY(CuakH3s9.eszJ2B0a(this), this.defaultDispatcher, null, new XbU7b(rfq3aa8EszJ2B0a, activity2, null), 2, null);
                n1vNRFSd.L$0 = this;
                n1vNRFSd.L$1 = activity2;
                n1vNRFSd.L$2 = zTkvew3AXYSYCVY;
                n1vNRFSd.L$3 = rfq3aa8EszJ2B0a;
                n1vNRFSd.label = 1;
                Object objRjljd6i2 = zTkvew3AXYSYCVY2.rjljd6i(n1vNRFSd);
                if (objRjljd6i2 != coroutine_suspended) {
                    rfq3aa8 = rfq3aa8EszJ2B0a;
                    obj = objRjljd6i2;
                    vPDReceiveMoney2 = this;
                    bitmap = (Bitmap) obj;
                    n1vNRFSd.L$0 = vPDReceiveMoney2;
                    n1vNRFSd.L$1 = activity2;
                    n1vNRFSd.L$2 = rfq3aa8;
                    n1vNRFSd.L$3 = bitmap;
                    n1vNRFSd.label = 2;
                    objRjljd6i = zTkvew3AXYSYCVY.rjljd6i(n1vNRFSd);
                    if (objRjljd6i != coroutine_suspended) {
                        bitmap2 = bitmap;
                        obj = objRjljd6i;
                        rfq3aa9 = rfq3aa8;
                        vPDReceiveMoney = vPDReceiveMoney2;
                        D4.RFQ3AA8 rfq3aa8Copy = rfq3aa9.copy((29695 & 1) != 0 ? rfq3aa9.isUpiUser : null, (29695 & 2) != 0 ? rfq3aa9.isLinkBankAccount : null, (29695 & 4) != 0 ? rfq3aa9.primaryVpa : null, (29695 & 8) != 0 ? rfq3aa9.primaryBankName : null, (29695 & 16) != 0 ? rfq3aa9.primaryBankLogo : null, (29695 & 32) != 0 ? rfq3aa9.primaryVpaQrCodeImage : null, (29695 & 64) != 0 ? rfq3aa9.primaryBankMaskedAccountNumber : null, (29695 & 128) != 0 ? rfq3aa9.cmID : null, (29695 & 256) != 0 ? rfq3aa9.isMpinSet : null, (29695 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? rfq3aa9.isRetry : null, (29695 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? rfq3aa9.qrCodeImage : bitmap2, (29695 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? rfq3aa9.userName : (String) obj, (29695 & 4096) != 0 ? rfq3aa9.avtarUrl : null, (29695 & 8192) != 0 ? rfq3aa9.defaultBankAccRefId : null, (29695 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? rfq3aa9.showAvatarTooltip : false);
                        vPDReceiveMoney.ytuWpJ(rfq3aa8Copy);
                        vPDReceiveMoney.mtvoSHYx(rfq3aa8Copy);
                        vPDReceiveMoney.eeGvX4e("getProfileQRData success -> profile data with username " + rfq3aa8Copy);
                        vPDReceiveMoney.profileDataLoadedFlow.setValue(Boxing.boxBoolean(true));
                    }
                }
                return coroutine_suspended;
            } catch (Exception e10) {
                e = e10;
                vPDReceiveMoney = this;
                vPDReceiveMoney.jcL6PiUV(activity2, "error in generating profile qr due to " + e.getMessage(), "handleGetProfileDataSuccess");
                vPDReceiveMoney.eeGvX4e("Error in handleGetProfileDataSuccess: " + e.getMessage());
                return Unit.INSTANCE;
            }
        }
        if (i11 == 1) {
            D4.RFQ3AA8 rfq3aa10 = (D4.RFQ3AA8) n1vNRFSd.L$3;
            ZTkvew3 zTkvew3 = (ZTkvew3) n1vNRFSd.L$2;
            Activity activity3 = (Activity) n1vNRFSd.L$1;
            vPDReceiveMoney2 = (VPDReceiveMoney) n1vNRFSd.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                rfq3aa8 = rfq3aa10;
                activity2 = activity3;
                zTkvew3AXYSYCVY = zTkvew3;
                try {
                    bitmap = (Bitmap) obj;
                    n1vNRFSd.L$0 = vPDReceiveMoney2;
                    n1vNRFSd.L$1 = activity2;
                    n1vNRFSd.L$2 = rfq3aa8;
                    n1vNRFSd.L$3 = bitmap;
                    n1vNRFSd.label = 2;
                    objRjljd6i = zTkvew3AXYSYCVY.rjljd6i(n1vNRFSd);
                    if (objRjljd6i != coroutine_suspended) {
                        bitmap2 = bitmap;
                        obj = objRjljd6i;
                        rfq3aa9 = rfq3aa8;
                        vPDReceiveMoney = vPDReceiveMoney2;
                        D4.RFQ3AA8 rfq3aa8Copy2 = rfq3aa9.copy((29695 & 1) != 0 ? rfq3aa9.isUpiUser : null, (29695 & 2) != 0 ? rfq3aa9.isLinkBankAccount : null, (29695 & 4) != 0 ? rfq3aa9.primaryVpa : null, (29695 & 8) != 0 ? rfq3aa9.primaryBankName : null, (29695 & 16) != 0 ? rfq3aa9.primaryBankLogo : null, (29695 & 32) != 0 ? rfq3aa9.primaryVpaQrCodeImage : null, (29695 & 64) != 0 ? rfq3aa9.primaryBankMaskedAccountNumber : null, (29695 & 128) != 0 ? rfq3aa9.cmID : null, (29695 & 256) != 0 ? rfq3aa9.isMpinSet : null, (29695 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? rfq3aa9.isRetry : null, (29695 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? rfq3aa9.qrCodeImage : bitmap2, (29695 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? rfq3aa9.userName : (String) obj, (29695 & 4096) != 0 ? rfq3aa9.avtarUrl : null, (29695 & 8192) != 0 ? rfq3aa9.defaultBankAccRefId : null, (29695 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? rfq3aa9.showAvatarTooltip : false);
                        vPDReceiveMoney.ytuWpJ(rfq3aa8Copy2);
                        vPDReceiveMoney.mtvoSHYx(rfq3aa8Copy2);
                        vPDReceiveMoney.eeGvX4e("getProfileQRData success -> profile data with username " + rfq3aa8Copy2);
                        vPDReceiveMoney.profileDataLoadedFlow.setValue(Boxing.boxBoolean(true));
                    }
                    return coroutine_suspended;
                } catch (Exception e11) {
                    e = e11;
                    vPDReceiveMoney = vPDReceiveMoney2;
                    vPDReceiveMoney.jcL6PiUV(activity2, "error in generating profile qr due to " + e.getMessage(), "handleGetProfileDataSuccess");
                    vPDReceiveMoney.eeGvX4e("Error in handleGetProfileDataSuccess: " + e.getMessage());
                    return Unit.INSTANCE;
                }
            } catch (Exception e12) {
                e = e12;
                activity2 = activity3;
                vPDReceiveMoney = vPDReceiveMoney2;
                vPDReceiveMoney.jcL6PiUV(activity2, "error in generating profile qr due to " + e.getMessage(), "handleGetProfileDataSuccess");
                vPDReceiveMoney.eeGvX4e("Error in handleGetProfileDataSuccess: " + e.getMessage());
                return Unit.INSTANCE;
            }
        }
        if (i11 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Bitmap bitmap3 = (Bitmap) n1vNRFSd.L$3;
        D4.RFQ3AA8 rfq3aa11 = (D4.RFQ3AA8) n1vNRFSd.L$2;
        Activity activity4 = (Activity) n1vNRFSd.L$1;
        vPDReceiveMoney = (VPDReceiveMoney) n1vNRFSd.L$0;
        try {
            ResultKt.throwOnFailure(obj);
            bitmap2 = bitmap3;
            rfq3aa9 = rfq3aa11;
            activity2 = activity4;
            try {
                D4.RFQ3AA8 rfq3aa8Copy3 = rfq3aa9.copy((29695 & 1) != 0 ? rfq3aa9.isUpiUser : null, (29695 & 2) != 0 ? rfq3aa9.isLinkBankAccount : null, (29695 & 4) != 0 ? rfq3aa9.primaryVpa : null, (29695 & 8) != 0 ? rfq3aa9.primaryBankName : null, (29695 & 16) != 0 ? rfq3aa9.primaryBankLogo : null, (29695 & 32) != 0 ? rfq3aa9.primaryVpaQrCodeImage : null, (29695 & 64) != 0 ? rfq3aa9.primaryBankMaskedAccountNumber : null, (29695 & 128) != 0 ? rfq3aa9.cmID : null, (29695 & 256) != 0 ? rfq3aa9.isMpinSet : null, (29695 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? rfq3aa9.isRetry : null, (29695 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? rfq3aa9.qrCodeImage : bitmap2, (29695 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? rfq3aa9.userName : (String) obj, (29695 & 4096) != 0 ? rfq3aa9.avtarUrl : null, (29695 & 8192) != 0 ? rfq3aa9.defaultBankAccRefId : null, (29695 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? rfq3aa9.showAvatarTooltip : false);
                vPDReceiveMoney.ytuWpJ(rfq3aa8Copy3);
                vPDReceiveMoney.mtvoSHYx(rfq3aa8Copy3);
                vPDReceiveMoney.eeGvX4e("getProfileQRData success -> profile data with username " + rfq3aa8Copy3);
                vPDReceiveMoney.profileDataLoadedFlow.setValue(Boxing.boxBoolean(true));
            } catch (Exception e13) {
                e = e13;
                vPDReceiveMoney.jcL6PiUV(activity2, "error in generating profile qr due to " + e.getMessage(), "handleGetProfileDataSuccess");
                vPDReceiveMoney.eeGvX4e("Error in handleGetProfileDataSuccess: " + e.getMessage());
            }
        } catch (Exception e14) {
            e = e14;
            activity2 = activity4;
            vPDReceiveMoney.jcL6PiUV(activity2, "error in generating profile qr due to " + e.getMessage(), "handleGetProfileDataSuccess");
            vPDReceiveMoney.eeGvX4e("Error in handleGetProfileDataSuccess: " + e.getMessage());
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    public final void kwniG(ArrayList views) {
        eeGvX4e("got user qr details from store front");
        views.add(this.qrDataStateFlow.getValue());
    }

    public final void lAA5v0F() {
        vtWRdB6(this, G3.LNd998w.RECEIVE_MONEY_MONEY_RECEIVED_ANIMATION_PLAYED, null, 2, null);
    }

    public final void lJEvO(Context context) {
        Object value;
        Intrinsics.checkNotNullParameter(context, "context");
        String strNZaGFW = getCommunicator().nZaGFW(context);
        D4.N1vNRFSd n1vNRFSd = (D4.N1vNRFSd) this.profileDataStateFlow.getValue();
        ItX6BnZf itX6BnZf = this._profileDateStateFlow;
        do {
            value = itX6BnZf.getValue();
        } while (!itX6BnZf.compareAndSet(value, D4.N1vNRFSd.copy$default(n1vNRFSd, null, strNZaGFW == null ? "" : strNZaGFW, null, false, null, null, false, false, false, 509, null)));
    }

    public final void lLajV96G() {
        lRish(G3.LNd998w.RECEIVE_MONEY_PROFILE_PIC_BUTTON_CLICKED, new String[]{((D4.N1vNRFSd) this.profileDataStateFlow.getValue()).getAvatarUrl().length() == 0 ? "profile_picture_empty" : "profile_picture_shown"});
    }

    public final void lRish(G3.LNd998w eventAction, String[] eventLabels) {
        Intrinsics.checkNotNullParameter(eventAction, "eventAction");
        Intrinsics.checkNotNullParameter(eventLabels, "eventLabels");
        G3.MY3jR.zDWsfFRp(this.analyticsManager, "receive_money", eventAction.getValue(), this.pulseScreenName, eventLabels, null, 16, null);
    }

    /* JADX INFO: renamed from: m8rcW6, reason: from getter */
    public final CWlPQz9u getProfileDataStateFlow() {
        return this.profileDataStateFlow;
    }

    public final void mO2eijT() {
        vtWRdB6(this, G3.LNd998w.RECEIVE_MONEY_MONEY_AVATAR_TOOLTIP_IMPRESSION, null, 2, null);
    }

    public final void mbqfW(String screenName) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        if (screenName.length() > 0) {
            this.pulseScreenName = screenName;
        }
    }

    public final void mnnFu() {
        Object value;
        Object value2;
        ItX6BnZf itX6BnZf = this._profileDateStateFlow;
        do {
            value = itX6BnZf.getValue();
        } while (!itX6BnZf.compareAndSet(value, new D4.N1vNRFSd(null, null, null, false, null, null, false, false, false, 511, null)));
        ItX6BnZf itX6BnZf2 = this._qrDataStateFlow;
        do {
            value2 = itX6BnZf2.getValue();
        } while (!itX6BnZf2.compareAndSet(value2, new D4.XbU7b(false, null, null, null, null, false, false, false, false, false, null, null, null, null, null, null, null, 0L, null, false, false, false, null, null, false, 33554431, null)));
    }

    public final void mpAwBV(String amount) {
        Intrinsics.checkNotNullParameter(amount, "amount");
        D4.XbU7b xbU7b = (D4.XbU7b) this.qrDataStateFlow.getValue();
        D4.MY3jR mY3jRCopy$default = D4.MY3jR.copy$default(xbU7b.dUI84(), null, null, null, null, amount, false, 15, null);
        ItX6BnZf itX6BnZf = this._qrDataStateFlow;
        while (true) {
            Object value = itX6BnZf.getValue();
            ItX6BnZf itX6BnZf2 = itX6BnZf;
            D4.XbU7b xbU7b2 = xbU7b;
            if (itX6BnZf2.compareAndSet(value, D4.XbU7b.aXYSYCVY(xbU7b2, false, null, null, null, null, false, false, false, false, false, mY3jRCopy$default, null, null, null, new D4.W7Cnq5(null, null, null, null, 15, null), null, null, 0L, null, false, false, false, null, null, false, 33537023, null))) {
                return;
            }
            itX6BnZf = itX6BnZf2;
            xbU7b = xbU7b2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0142  */
    public final void mtvoSHYx(D4.RFQ3AA8 pdProfileQRData) {
        boolean z10;
        D4.XbU7b xbU7bAXYSYCVY;
        Object value;
        Intrinsics.checkNotNullParameter(pdProfileQRData, "pdProfileQRData");
        String primaryBankMaskedAccountNumber = pdProfileQRData.getPrimaryBankMaskedAccountNumber();
        if (primaryBankMaskedAccountNumber == null) {
            primaryBankMaskedAccountNumber = "";
        }
        String strTakeLast = StringsKt.takeLast(primaryBankMaskedAccountNumber, 4);
        String str = null;
        if (primaryBankMaskedAccountNumber.length() <= 0) {
            strTakeLast = null;
        }
        String primaryBankName = pdProfileQRData.getPrimaryBankName();
        if (primaryBankName != null && primaryBankName.length() > 0) {
            if (primaryBankName.length() > 50) {
                primaryBankName = StringsKt.take(primaryBankName, 47) + SFMiYa.ELLIPSIZE;
            }
            str = primaryBankName;
            if (strTakeLast != null) {
                String str2 = str + " - " + strTakeLast;
                if (str2 != null) {
                    str = str2;
                }
            }
        }
        if (str == null) {
            str = "";
        }
        eeGvX4e("finalBankName: " + str);
        this.defaultBankName = str;
        eeGvX4e("isRetry: " + pdProfileQRData.isRetry());
        if (Intrinsics.areEqual(pdProfileQRData.isRetry(), Boolean.TRUE)) {
            xbU7bAXYSYCVY = D4.XbU7b.aXYSYCVY((D4.XbU7b) this.qrDataStateFlow.getValue(), false, null, null, null, null, false, false, false, false, false, null, null, null, null, null, null, null, 0L, null, false, true, false, null, null, false, 30408703, null);
        } else {
            D4.XbU7b xbU7b = (D4.XbU7b) this.qrDataStateFlow.getValue();
            Bitmap qrCodeImage = pdProfileQRData.getQrCodeImage();
            String str3 = this.defaultBankName;
            String primaryBankLogo = pdProfileQRData.getPrimaryBankLogo();
            Boolean boolIsMpinSet = pdProfileQRData.isMpinSet();
            boolean zBooleanValue = boolIsMpinSet != null ? boolIsMpinSet.booleanValue() : false;
            String defaultBankAccRefId = pdProfileQRData.getDefaultBankAccRefId();
            D4.MY3jR mY3jR = new D4.MY3jR(defaultBankAccRefId == null ? "" : defaultBankAccRefId, str3, primaryBankLogo, Boolean.valueOf(zBooleanValue), "", false);
            D4.W7Cnq5 w7Cnq5 = new D4.W7Cnq5(null, null, null, null, 15, null);
            Boolean boolIsUpiUser = pdProfileQRData.isUpiUser();
            if (boolIsUpiUser != null ? boolIsUpiUser.booleanValue() : false) {
                if (str.length() > 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            xbU7bAXYSYCVY = D4.XbU7b.aXYSYCVY(xbU7b, false, null, null, null, qrCodeImage, false, false, false, false, false, mY3jR, null, null, null, w7Cnq5, null, null, 0L, null, z10, false, false, null, null, false, 29866991, null);
        }
        ItX6BnZf itX6BnZf = this._qrDataStateFlow;
        do {
            value = itX6BnZf.getValue();
        } while (!itX6BnZf.compareAndSet(value, xbU7bAXYSYCVY));
    }

    /* JADX INFO: renamed from: nTsRtF9, reason: from getter */
    public final CWlPQz9u getQrDataStateFlow() {
        return this.qrDataStateFlow;
    }

    public final void o8XBpFs(Activity activityContext, String accRefId, by9d0b1.AAnYcst launchForSetPinResult) {
        Intrinsics.checkNotNullParameter(activityContext, "activityContext");
        Intrinsics.checkNotNullParameter(accRefId, "accRefId");
        Intrinsics.checkNotNullParameter(launchForSetPinResult, "launchForSetPinResult");
        if (accRefId.length() == 0) {
            return;
        }
        lRish(G3.LNd998w.RECEIVE_MONEY_CHECK_BALANCE_CLICKED, new String[]{"set_pin", "", "", "thin_qr"});
        getCommunicator().bzHsCEa(activityContext, accRefId, launchForSetPinResult);
    }

    public final void p5ixf7A() {
        Object value;
        D4.XbU7b xbU7b = (D4.XbU7b) this.qrDataStateFlow.getValue();
        D4.MY3jR mY3jRCopy$default = D4.MY3jR.copy$default(xbU7b.dUI84(), null, null, null, null, null, false, 15, null);
        ItX6BnZf itX6BnZf = this._qrDataStateFlow;
        do {
            value = itX6BnZf.getValue();
        } while (!itX6BnZf.compareAndSet(value, D4.XbU7b.aXYSYCVY(xbU7b, false, null, null, null, null, false, false, false, false, false, mY3jRCopy$default, null, null, null, null, null, null, 0L, null, false, false, false, null, null, false, 33553407, null)));
    }

    public final void pYrsb() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new AAnYcst(null), 3, null);
    }

    public final void rGuJugJ(D4.LNd998w ctaData) {
        if (ctaData == null || ctaData.getTag().length() == 0) {
            return;
        }
        G3.LNd998w lNd998w = G3.LNd998w.RECEIVE_MONEY_NOTE_STRIP_CTA_CLICK;
        eeGvX4e(lNd998w + " event fire");
        lRish(lNd998w, new String[]{ctaData.getTag(), ctaData.getTitle(), ctaData.getCtaText(), ctaData.getCampaignId()});
    }

    /* JADX INFO: renamed from: rJZoEBN, reason: from getter */
    public final com.paytm.android.pd.common.manager.utility.MY3jR getUtility() {
        return this.utility;
    }

    public final void rOicYIrx() {
        if (this.screenLoadEventEmitted) {
            return;
        }
        String str = ((D4.N1vNRFSd) this.profileDataStateFlow.getValue()).getAvatarUrl().length() == 0 ? "profile_picture_empty" : "profile_picture_shown";
        lRish(G3.LNd998w.RECEIVE_MONEY_LOADED, this.defaultBankName.length() > 0 ? new String[]{str, "", "", "thin_qr"} : new String[]{str, "no_banks_linked", "", "thin_qr"});
        this.screenLoadEventEmitted = true;
    }

    public final void t6NhO2(D4.W7Cnq5 data) {
        Object value;
        Intrinsics.checkNotNullParameter(data, "data");
        this.receiveMoneyEvents.eLbhX59K(data);
        ItX6BnZf itX6BnZf = this._transactionId;
        do {
            value = itX6BnZf.getValue();
        } while (!itX6BnZf.compareAndSet(value, data.getUid()));
        eeGvX4e("enqueued ReceiveMoneyData event: " + data);
    }

    public final void uGNMI() {
        pYrsb();
    }

    public final void xaBTL6e() {
        lRish(G3.LNd998w.RECEIVE_MONEY_MENU_CLICKED, new String[]{"", "", "", "thin_qr"});
    }

    public final void xtQACAHT(D4.N1vNRFSd data) {
        Object value;
        Intrinsics.checkNotNullParameter(data, "data");
        ItX6BnZf itX6BnZf = this._profileDateStateFlow;
        do {
            value = itX6BnZf.getValue();
        } while (!itX6BnZf.compareAndSet(value, data));
    }

    public final void ygu2r(boolean isLoading) {
        Object value;
        D4.XbU7b xbU7b = (D4.XbU7b) this.qrDataStateFlow.getValue();
        D4.MY3jR mY3jRCopy$default = D4.MY3jR.copy$default(xbU7b.dUI84(), null, null, null, null, null, isLoading, 31, null);
        ItX6BnZf itX6BnZf = this._qrDataStateFlow;
        do {
            value = itX6BnZf.getValue();
        } while (!itX6BnZf.compareAndSet(value, D4.XbU7b.aXYSYCVY(xbU7b, false, null, null, null, null, false, false, false, false, false, mY3jRCopy$default, null, null, null, new D4.W7Cnq5(null, null, null, null, 15, null), null, null, 0L, null, false, false, false, null, null, false, 33537023, null)));
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0026  */
    public final void ytuWpJ(D4.RFQ3AA8 pdProfileQRData) {
        boolean z10;
        Object value;
        Boolean boolIsUpiUser = pdProfileQRData.isUpiUser();
        if (boolIsUpiUser != null ? boolIsUpiUser.booleanValue() : false) {
            String primaryBankName = pdProfileQRData.getPrimaryBankName();
            if (primaryBankName == null || primaryBankName.length() == 0) {
                z10 = false;
            } else {
                z10 = true;
            }
        } else {
            z10 = false;
        }
        D4.N1vNRFSd n1vNRFSd = (D4.N1vNRFSd) this.profileDataStateFlow.getValue();
        String userName = pdProfileQRData.getUserName();
        String str = userName == null ? "" : userName;
        String avtarUrl = pdProfileQRData.getAvtarUrl();
        String str2 = avtarUrl == null ? "" : avtarUrl;
        String primaryVpa = pdProfileQRData.getPrimaryVpa();
        D4.N1vNRFSd n1vNRFSdCopy$default = D4.N1vNRFSd.copy$default(n1vNRFSd, str, str2, primaryVpa == null ? "" : primaryVpa, false, null, null, false, z10, pdProfileQRData.getShowAvatarTooltip(), 56, null);
        ItX6BnZf itX6BnZf = this._profileDateStateFlow;
        do {
            value = itX6BnZf.getValue();
        } while (!itX6BnZf.compareAndSet(value, n1vNRFSdCopy$default));
    }

    public final void zY0gbzI() {
        lRish(G3.LNd998w.RECEIVE_MONEY_CHANGED_DEFAULT_BANK_CLICKED, new String[]{"", "", "", "thin_qr"});
    }

    public final void znIff() {
        vtWRdB6(this, G3.LNd998w.RECEIVE_MONEY_ADD_QR_TO_CTA_CLICKED, null, 2, null);
    }

    public final void zqwV0() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new GU39Hcg(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void eeGvX4e(String message) {
    }
}
