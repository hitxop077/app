package net.one97.paytm.nativesdk.Utils;

import Jq.nWf.npHpAFFKC;
import android.text.TextUtils;
import android.util.Pair;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.model.NetworkResponse;
import easypay.manager.Constants;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.ExtensionsKt;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.app.PaytmSDKCallbackListener;
import net.one97.paytm.nativesdk.common.model.CJPayMethodResponse;
import net.one97.paytm.nativesdk.common.model.SubscriptionDetailsInfo;
import net.one97.paytm.nativesdk.instruments.PaytmBaseView;
import net.one97.paytm.passbook.tags.v3.TxnTagBottomSheetV3;
import net.one97.storefront.modal.sfcommon.Item;
import org.json.JSONObject;
import p012a8.QSF.unxpZGuGQEiNMG;
import p021ai.protectt.app.security.attestation.RkpDetection;
import p176fn.XDu.zkhTrzmEWKTQ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\r\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u0005H\u0007J<\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u0005H\u0007JZ\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005H\u0007Jd\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005H\u0007Jn\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005H\u0007J\u0082\u0001\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005H\u0007J\u0096\u0001\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005H\u0007J2\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u0005H\u0007JF\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u0005H\u0007J2\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u0005H\u0007Jn\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005H\u0007Jd\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005H\u0007Jd\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005H\u0007JP\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010 \u001a\u0004\u0018\u00010\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u00052\b\u0010!\u001a\u0004\u0018\u00010\u0005H\u0007Jd\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005H\u0007JP\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005H\u0007JF\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u0005H\u0007JN\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u00052\u0006\u0010%\u001a\u00020&H\u0007J2\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u0005H\u0007J(\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u0005H\u0007J2\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005H\u0007JP\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00072\b\u0010+\u001a\u0004\u0018\u00010\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010 \u001a\u0004\u0018\u00010\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u00052\b\u0010!\u001a\u0004\u0018\u00010\u0005H\u0007J2\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00072\b\u0010+\u001a\u0004\u0018\u00010\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0005H\u0007J<\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00072\b\u0010+\u001a\u0004\u0018\u00010\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010 \u001a\u0004\u0018\u00010\u0005H\u0007J(\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u0005H\u0007J2\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005H\u0007J(\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u0005H\u0007J\u001c\u00100\u001a\u0002012\u0012\u00102\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000103H\u0007J(\u00104\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005H\u0007J\u001e\u00105\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0005H\u0007J<\u00106\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001032\b\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u00107\u001a\u0004\u0018\u00010\u00052\b\u00108\u001a\u0004\u0018\u00010\u00052\b\u00109\u001a\u0004\u0018\u00010\u0005H\u0007J\u001e\u0010:\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0005H\u0007JF\u0010;\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005H\u0007J\u001c\u0010<\u001a\u0002012\b\u0010\r\u001a\u0004\u0018\u00010\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005H\u0007J\u0012\u0010=\u001a\u0002012\b\u0010\b\u001a\u0004\u0018\u00010\u0005H\u0007J\u001c\u0010=\u001a\u0002012\b\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005H\u0007J\b\u0010>\u001a\u00020\u0005H\u0007J\u0010\u0010?\u001a\u00020\u00052\u0006\u0010@\u001a\u00020AH\u0007J&\u0010B\u001a\u0002012\b\u0010C\u001a\u0004\u0018\u00010D2\b\u0010E\u001a\u0004\u0018\u00010F2\b\u0010G\u001a\u0004\u0018\u00010\u0005H\u0007J\u001c\u0010H\u001a\u0002012\u0012\u0010I\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0007H\u0007J\u001c\u0010J\u001a\u0002012\u0012\u0010I\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0007H\u0007J\u001c\u0010K\u001a\u0002012\b\u0010L\u001a\u0004\u0018\u00010\u00052\b\u0010M\u001a\u0004\u0018\u00010\u0005H\u0007J\u001c\u0010N\u001a\u00020\u00052\u0012\u0010I\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0007H\u0002J\u008a\u0001\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u00052\b\u0010O\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006P"}, d2 = {"Lnet/one97/paytm/nativesdk/Utils/AnalyticsEventUtils;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "getGenericEventParams", "", "eventAction", "eventLabel", "eventLabel2", "verticalName", TxnTagBottomSheetV3.EVENT_CATEGORY, "eventLabel3", "eventLabel4", "eventLabel5", "eventLabel6", "eventValue1", "eventValue2", "eventValue3", "eventLabel7", "eventLabel8", "eventLabel9", "getGenericSubsEventParams", "screenName", "bankSelected", "authMode", "getVisaEventParams", "getItineraryEventsParams", "getUPIonboardingEventsParams", "getCancelPaymentRetentionEventsParams", "getSavedCardDeleteFeedbackEvents", "eventLabel1", "vertical", "getGenericEventUPIIntent", "getParamsForWallet", "getGenericEventUPI", "isOffus", "", "getGenericEventNB", "getAllInOneEventParams", "getGenericEventParamsForRupayCreditUpi", "setDeleteCardFeedbackEvents", "eventScreen", "setCOFTGenericEvents", "setCOFTGenericEventsWithLabel", "getEventParams", "getAllInOneEventParamsBO", "setSubscriptionEventParams", "", "mapSubsEvent", "", "getPostpaidOnBoardingEventParams", "getDeviceBindingEventParams", "getNativeOtpEventParams", SDKConstants.KEY_ISSUER_BANK, Constants.EXTRA_BANK_SCHEME, "cardType", "getEventParamsForGeoLocation", "getGenericEventForDowntime", "sendViewDetailExpandedEvent", "sendGaPostpaidOnBoardingEvents", "getGAFlowType", "getTransactionAmountSlab", "amount", "", "sendApiErrorGAEvent", "networkCustomError", "Lcom/paytm/network/model/NetworkCustomError;", "apiResponseError", "Lcom/paytm/network/model/IJRPaytmDataModel;", "requestUrl", "sendGaEvents", "eventmap", "sendGaTransactionEvent", "dropBreadCrumbs", Item.KEY_TAG, "msg", "convertToStringEvent", "eventValue4", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AnalyticsEventUtils {
    public static final int $stable = 0;
    public static final AnalyticsEventUtils INSTANCE = new AnalyticsEventUtils();
    private static final String TAG = "AnalyticsEventUtils";

    private AnalyticsEventUtils() {
    }

    private final String convertToStringEvent(Map<String, ? extends Object> eventmap) {
        try {
            StringBuilder sb2 = new StringBuilder("{");
            for (String str : eventmap.keySet()) {
                sb2.append(str);
                sb2.append(": ");
                sb2.append(eventmap.get(str));
                sb2.append("\n");
            }
            sb2.append("}\n");
            String string = sb2.toString();
            Intrinsics.checkNotNull(string);
            return string;
        } catch (Exception unused) {
            return "";
        }
    }

    @JvmStatic
    public static final void dropBreadCrumbs(String tag, String msg) {
        PaytmSDKCallbackListener callbackListener = PaytmSDK.getCallbackListener();
        if (callbackListener != null) {
            callbackListener.logCrashAnalytics(tag, msg);
        }
    }

    @JvmStatic
    public static final Map<String, Object> getAllInOneEventParams(String eventAction, String eventLabel2) {
        return getEventParams(eventAction, eventLabel2);
    }

    @JvmStatic
    public static final Map<String, Object> getAllInOneEventParamsBO(String eventAction, String eventLabel2) {
        HashMap map = new HashMap();
        if (MerchantBL.getMerchantInstance().isOffus()) {
            map.put("screenName", SDKConstants.GA_SCREEN_PAYMENT_GATEWAY_OFFUS);
        } else {
            map.put("screenName", SDKConstants.GA_SCREEN_PAYMENT_GATEWAY);
        }
        map.put("event_category", SDKConstants.AI_BO_CATEGORY);
        map.put("vertical_name", DirectPaymentBL.getInstance().getVerticalName());
        if (!TextUtils.isEmpty(eventAction)) {
            Intrinsics.checkNotNull(eventAction);
            map.put("event_action", eventAction);
        }
        String orderId = MerchantBL.getMerchantInstance().getOrderId();
        if (orderId != null && orderId.length() != 0) {
            map.put("event_label", MerchantBL.getMerchantInstance().getOrderId());
        }
        if (!TextUtils.isEmpty(eventLabel2)) {
            Intrinsics.checkNotNull(eventLabel2);
            map.put("event_label2", eventLabel2);
        }
        String mid = MerchantBL.getMerchantInstance().getMid();
        if (mid != null && mid.length() != 0) {
            map.put("event_label3", MerchantBL.getMerchantInstance().getMid());
        }
        if (DirectPaymentBL.getInstance().isSubsCriptionFlow()) {
            setSubscriptionEventParams(map);
        }
        return map;
    }

    @JvmStatic
    public static final Map<String, Object> getCancelPaymentRetentionEventsParams(String eventCategory, String eventAction, String eventLabel, String eventLabel2, String eventLabel3, String eventLabel4, String eventLabel5, String eventLabel6) {
        Map<String, Object> mutableMap = MapsKt.toMutableMap(getGenericEventParams(eventCategory, eventAction, eventLabel, eventLabel2, eventLabel3, eventLabel4, eventLabel5, eventLabel6));
        if (eventCategory == null) {
            eventCategory = "";
        }
        mutableMap.put("event_category", eventCategory);
        return mutableMap;
    }

    @JvmStatic
    public static final Map<String, Object> getDeviceBindingEventParams(String eventAction) {
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(eventAction)) {
            Intrinsics.checkNotNull(eventAction);
            map.put("event_action", eventAction);
        }
        map.put("event_label", DirectPaymentBL.getInstance().getCustomerId());
        map.put("event_label2", MerchantBL.getMerchantInstance().getOrderId());
        map.put("event_label3", SDKConstants.OS_TYPE);
        map.put("event_label4", MerchantBL.getMerchantInstance().getMid());
        map.put("vertical_name", DirectPaymentBL.getInstance().getVerticalName());
        return map;
    }

    @JvmStatic
    public static final Map<String, Object> getEventParams(String eventAction, String eventLabel2) {
        HashMap map = new HashMap();
        if (MerchantBL.getMerchantInstance().isOffus()) {
            map.put("screenName", SDKConstants.GA_SCREEN_PAYMENT_GATEWAY_OFFUS);
            map.put("event_category", SDKConstants.ALL_IN_ONE_SDK);
        } else {
            map.put("screenName", SDKConstants.GA_SCREEN_PAYMENT_GATEWAY);
            map.put("event_category", "payment_gateway");
        }
        map.put("vertical_name", DirectPaymentBL.getInstance().getVerticalName());
        if (!TextUtils.isEmpty(eventAction)) {
            Intrinsics.checkNotNull(eventAction);
            map.put("event_action", eventAction);
        }
        String orderId = MerchantBL.getMerchantInstance().getOrderId();
        if (orderId != null && orderId.length() != 0) {
            map.put("event_label", MerchantBL.getMerchantInstance().getOrderId());
        }
        if (!TextUtils.isEmpty(eventLabel2)) {
            Intrinsics.checkNotNull(eventLabel2);
            map.put("event_label2", eventLabel2);
        }
        String mid = MerchantBL.getMerchantInstance().getMid();
        if (mid != null && mid.length() != 0) {
            map.put("event_label3", MerchantBL.getMerchantInstance().getMid());
        }
        if (DirectPaymentBL.getInstance().isSubsCriptionFlow()) {
            setSubscriptionEventParams(map);
        }
        return map;
    }

    @JvmStatic
    public static final String getGAFlowType() {
        if (SDKUtility.isAppInvokeFlow()) {
            return SDKConstants.GA_APP_INVOKE;
        }
        return DirectPaymentBL.getInstance().isNativeJsonRequestSupported() ? SDKConstants.GA_NATIVE_PLUS : SDKConstants.GA_NATIVE;
    }

    @JvmStatic
    public static final Map<String, Object> getGenericEventForDowntime(String eventLabel, String eventLabel2, String eventLabel3, String eventLabel4, String eventLabel6) {
        HashMap map = new HashMap();
        if (MerchantBL.getMerchantInstance().isOffus()) {
            map.put("screenName", SDKConstants.GA_SCREEN_PAYMENT_GATEWAY_OFFUS);
        } else {
            map.put("screenName", SDKConstants.GA_SCREEN_PAYMENT_GATEWAY);
        }
        map.put("event_category", "payment_gateway");
        map.put("event_action", SDKConstants.KEY_USER_EVENT_ACTION);
        if (!TextUtils.isEmpty(eventLabel)) {
            Intrinsics.checkNotNull(eventLabel);
            map.put("event_label", eventLabel);
        }
        if (!TextUtils.isEmpty(eventLabel2)) {
            Intrinsics.checkNotNull(eventLabel2);
            map.put("event_label2", eventLabel2);
        }
        if (!TextUtils.isEmpty(eventLabel3)) {
            Intrinsics.checkNotNull(eventLabel3);
            map.put("event_label3", eventLabel3);
        }
        if (!TextUtils.isEmpty(eventLabel4)) {
            Intrinsics.checkNotNull(eventLabel4);
            map.put("event_label4", eventLabel4);
        }
        if (!TextUtils.isEmpty(eventLabel6)) {
            Intrinsics.checkNotNull(eventLabel6);
            map.put("event_label6", eventLabel6);
        }
        return map;
    }

    @JvmStatic
    public static final Map<String, Object> getGenericEventNB(String eventCategory, String eventAction, String eventLabel2) {
        HashMap map = new HashMap();
        if (MerchantBL.getMerchantInstance().isOffus()) {
            map.put("screenName", SDKConstants.GA_SCREEN_PAYMENT_GATEWAY_OFFUS);
        } else {
            map.put("screenName", SDKConstants.GA_SCREEN_PAYMENT_GATEWAY);
        }
        if (eventCategory == null) {
            eventCategory = "";
        }
        map.put("event_category", eventCategory);
        map.put("event_label3", "transaction_status");
        map.put("vertical_name", DirectPaymentBL.getInstance().getVerticalName());
        if (!TextUtils.isEmpty(eventAction)) {
            Intrinsics.checkNotNull(eventAction);
            map.put("event_action", eventAction);
        }
        String orderId = MerchantBL.getMerchantInstance().getOrderId();
        if (orderId != null && orderId.length() != 0) {
            map.put("event_label", MerchantBL.getMerchantInstance().getOrderId());
        }
        if (!TextUtils.isEmpty(eventLabel2)) {
            Intrinsics.checkNotNull(eventLabel2);
            map.put("event_label2", eventLabel2);
        }
        if (DirectPaymentBL.getInstance().isSubsCriptionFlow()) {
            setSubscriptionEventParams(map);
        }
        return map;
    }

    @JvmStatic
    public static final Map<String, Object> getGenericEventParams(String eventAction, String eventLabel, String eventLabel2) {
        HashMap map = new HashMap();
        if (MerchantBL.getMerchantInstance().isOffus()) {
            map.put("screenName", SDKConstants.GA_SCREEN_PAYMENT_GATEWAY_OFFUS);
            map.put("event_category", SDKConstants.ALL_IN_ONE_SDK);
        } else {
            map.put("screenName", SDKConstants.GA_SCREEN_PAYMENT_GATEWAY);
            map.put("event_category", "payment_gateway");
        }
        map.put("vertical_name", DirectPaymentBL.getInstance().getVerticalName());
        if (!TextUtils.isEmpty(eventAction)) {
            Intrinsics.checkNotNull(eventAction);
            map.put("event_action", eventAction);
        }
        if (!TextUtils.isEmpty(eventLabel)) {
            Intrinsics.checkNotNull(eventLabel);
            map.put("event_label", eventLabel);
        }
        if (!TextUtils.isEmpty(eventLabel2)) {
            Intrinsics.checkNotNull(eventLabel2);
            map.put("event_label2", eventLabel2);
        }
        if (DirectPaymentBL.getInstance().isSubsCriptionFlow()) {
            setSubscriptionEventParams(map);
        }
        return map;
    }

    @JvmStatic
    public static final Map<String, Object> getGenericEventParamsForRupayCreditUpi(String eventAction, String eventLabel, String eventLabel6) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (DirectPaymentBL.getInstance().isSubsCriptionFlow()) {
            setSubscriptionEventParams(linkedHashMap);
        }
        if (MerchantBL.getMerchantInstance().isOffus()) {
            linkedHashMap.put("screenName", SDKConstants.GA_SCREEN_PAYMENT_GATEWAY_OFFUS);
            linkedHashMap.put("event_category", SDKConstants.ALL_IN_ONE_SDK);
        } else {
            linkedHashMap.put("screenName", SDKConstants.GA_SCREEN_PAYMENT_GATEWAY);
            linkedHashMap.put("event_category", "payment_gateway");
        }
        linkedHashMap.put("vertical_name", DirectPaymentBL.getInstance().getVerticalName());
        if (!TextUtils.isEmpty(eventAction)) {
            Intrinsics.checkNotNull(eventAction);
            linkedHashMap.put("event_action", eventAction);
        }
        if (!TextUtils.isEmpty(eventLabel)) {
            Intrinsics.checkNotNull(eventLabel);
            linkedHashMap.put("event_label", eventLabel);
        }
        if (!TextUtils.isEmpty(eventLabel6)) {
            Intrinsics.checkNotNull(eventLabel6);
            linkedHashMap.put("event_label6", eventLabel6);
        }
        return linkedHashMap;
    }

    @JvmStatic
    public static final Map<String, Object> getGenericEventUPI(String eventCategory, String eventAction, String eventLabel, String eventLabel2, String eventLabel3) {
        HashMap map = new HashMap();
        if (MerchantBL.getMerchantInstance().isOffus()) {
            map.put("screenName", SDKConstants.GA_SCREEN_PAYMENT_GATEWAY_OFFUS);
        } else {
            map.put("screenName", SDKConstants.GA_SCREEN_PAYMENT_GATEWAY);
        }
        if (eventCategory == null) {
            eventCategory = "";
        }
        map.put("event_category", eventCategory);
        map.put("vertical_name", DirectPaymentBL.getInstance().getVerticalName());
        if (!TextUtils.isEmpty(eventAction)) {
            Intrinsics.checkNotNull(eventAction);
            map.put("event_action", eventAction);
        }
        if (!TextUtils.isEmpty(eventLabel)) {
            Intrinsics.checkNotNull(eventLabel);
            map.put("event_label", eventLabel);
        }
        if (!TextUtils.isEmpty(eventLabel2)) {
            Intrinsics.checkNotNull(eventLabel2);
            map.put("event_label2", eventLabel2);
        }
        if (!TextUtils.isEmpty(eventLabel3)) {
            Intrinsics.checkNotNull(eventLabel3);
            map.put("event_label3", eventLabel3);
        }
        if (DirectPaymentBL.getInstance().isSubsCriptionFlow()) {
            setSubscriptionEventParams(map);
        }
        return map;
    }

    @JvmStatic
    public static final Map<String, Object> getGenericEventUPIIntent(String eventCategory, String eventAction, String eventLabel, String eventLabel2, String eventLabel3, String eventLabel4, String eventLabel5, String eventLabel6) {
        Map<String, Object> mutableMap = MapsKt.toMutableMap(getGenericEventParams("", eventAction, eventLabel, eventLabel2, eventLabel3, eventLabel4, eventLabel5, eventLabel6));
        if (eventCategory == null) {
            eventCategory = "";
        }
        mutableMap.put("event_category", eventCategory);
        return mutableMap;
    }

    @JvmStatic
    public static final Map<String, Object> getGenericSubsEventParams(String eventCategory, String eventLabel, String screenName) {
        HashMap map = new HashMap();
        if (MerchantBL.getMerchantInstance().isOffus()) {
            map.put("screenName", SDKConstants.GA_SCREEN_PAYMENT_GATEWAY_OFFUS);
            map.put("event_category", SDKConstants.ALL_IN_ONE_SDK);
        } else {
            map.put("screenName", SDKConstants.GA_SCREEN_PAYMENT_GATEWAY);
            map.put("event_category", "payment_gateway");
        }
        map.put("vertical_name", DirectPaymentBL.getInstance().getVerticalName());
        if (!TextUtils.isEmpty(eventCategory)) {
            Intrinsics.checkNotNull(eventCategory);
            map.put("event_category", eventCategory);
        }
        if (!TextUtils.isEmpty(eventLabel)) {
            Intrinsics.checkNotNull(eventLabel);
            map.put("event_label", eventLabel);
        }
        if (!TextUtils.isEmpty(screenName)) {
            Intrinsics.checkNotNull(screenName);
            map.put("screenName", screenName);
        }
        if (DirectPaymentBL.getInstance().isSubsCriptionFlow()) {
            setSubscriptionEventParams(map);
        }
        return map;
    }

    @JvmStatic
    public static final Map<String, Object> getItineraryEventsParams(String verticalName, String eventAction, String eventLabel, String eventLabel2, String eventLabel3, String eventLabel4, String eventLabel5, String eventLabel6, String eventValue1) {
        Map<String, Object> mutableMap = MapsKt.toMutableMap(getGenericEventParams(verticalName, eventAction, eventLabel, eventLabel2, eventLabel3, eventLabel4, eventLabel5, eventLabel6));
        if (!TextUtils.isEmpty(eventValue1)) {
            Intrinsics.checkNotNull(eventValue1);
            mutableMap.put(SDKConstants.EVENT_KEY_EVENT_VALUE_1, eventValue1);
        }
        return mutableMap;
    }

    @JvmStatic
    public static final Map<String, Object> getNativeOtpEventParams(String eventAction, String issuerBank, String cardScheme, String cardType) {
        HashMap map = new HashMap();
        map.put("vertical_name", DirectPaymentBL.getInstance().getVerticalName());
        if (!TextUtils.isEmpty(eventAction)) {
            Intrinsics.checkNotNull(eventAction);
            map.put("event_action", eventAction);
        }
        map.put("event_category", SDKConstants.GA_NATIVE_OTP_EVENT_CATEGORY);
        if (issuerBank == null) {
            issuerBank = "";
        }
        map.put("event_label", issuerBank);
        if (cardScheme == null) {
            cardScheme = "";
        }
        map.put("event_label2", cardScheme);
        if (cardType == null) {
            cardType = "";
        }
        map.put("event_label3", cardType);
        map.put("event_label5", MerchantBL.getMerchantInstance().getOrderId());
        return map;
    }

    @JvmStatic
    public static final Map<String, Object> getPostpaidOnBoardingEventParams(String eventAction, String eventLabel4) {
        HashMap map = new HashMap();
        if (MerchantBL.getMerchantInstance().isOffus()) {
            map.put("screenName", SDKConstants.GA_SCREEN_PAYMENT_GATEWAY_OFFUS);
        } else {
            map.put("screenName", SDKConstants.GA_SCREEN_PAYMENT_GATEWAY);
        }
        map.put("event_category", SDKConstants.GA_POSTPAID_SIGNUP);
        map.put("vertical_name", DirectPaymentBL.getInstance().getVerticalName());
        if (!TextUtils.isEmpty(eventAction)) {
            Intrinsics.checkNotNull(eventAction);
            map.put("event_action", eventAction);
        }
        map.put("event_label", DirectPaymentBL.getInstance().getCustomerId());
        map.put("event_label2", MerchantBL.getMerchantInstance().getOrderId());
        map.put("event_label3", SDKConstants.OS_TYPE);
        if (TextUtils.isEmpty(eventLabel4)) {
            map.put("event_label4", MerchantBL.getMerchantInstance().getMid());
            return map;
        }
        Intrinsics.checkNotNull(eventLabel4);
        map.put("event_label4", eventLabel4);
        return map;
    }

    @JvmStatic
    public static final Map<String, Object> getSavedCardDeleteFeedbackEvents(String screenName, String eventCategory, String eventAction, String eventLabel1, String eventLabel2, String vertical) {
        return setDeleteCardFeedbackEvents(screenName, eventCategory, eventAction, eventLabel1, eventLabel2, vertical);
    }

    @JvmStatic
    public static final String getTransactionAmountSlab(double amount) {
        if (amount < 101.0d) {
            return "less than 100";
        }
        if (amount < 501.0d) {
            return "101 to 500";
        }
        if (amount < 1001.0d) {
            return "501 to 1000";
        }
        if (amount < 5001.0d) {
            return "1001 to 5000";
        }
        if (amount < 10001.0d) {
            return "5001 to 10000";
        }
        return amount > 10000.0d ? "greater than 10000" : "";
    }

    @JvmStatic
    public static final Map<String, Object> getUPIonboardingEventsParams(String eventCategory, String eventAction, String eventLabel, String eventLabel2, String eventLabel3, String eventLabel4, String eventLabel5, String eventLabel6) {
        Map<String, Object> mutableMap = MapsKt.toMutableMap(getGenericEventParams("", eventAction, eventLabel, eventLabel2, eventLabel3, eventLabel4, eventLabel5, eventLabel6));
        if (eventCategory == null) {
            eventCategory = "";
        }
        mutableMap.put("event_category", eventCategory);
        return mutableMap;
    }

    @JvmStatic
    public static final Map<String, Object> getVisaEventParams(String eventAction, String eventLabel, String eventLabel2) {
        return getGenericEventParams(SDKConstants.VSC, "", eventAction, eventLabel, eventLabel2, MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId());
    }

    @JvmStatic
    public static final void sendGaEvents(Map<String, ? extends Object> eventmap) {
        Intrinsics.checkNotNullParameter(eventmap, "eventmap");
        PaytmSDKCallbackListener callbackListener = PaytmSDK.getCallbackListener();
        if (callbackListener != null) {
            callbackListener.performGAOperation(eventmap);
        }
        LogUtility.e("BATCH", INSTANCE.convertToStringEvent(eventmap));
    }

    @JvmStatic
    public static final void sendGaPostpaidOnBoardingEvents(String eventAction) {
        sendGaPostpaidOnBoardingEvents(eventAction, null);
    }

    @JvmStatic
    public static final void sendGaTransactionEvent(Map<String, ? extends Object> eventmap) {
        Intrinsics.checkNotNullParameter(eventmap, "eventmap");
        if (MerchantBL.getMerchantInstance().ismWebAppInvoke()) {
            return;
        }
        sendGaEvents(eventmap);
    }

    @JvmStatic
    public static final void sendViewDetailExpandedEvent(String eventLabel3, String eventLabel4) {
        HashMap map = new HashMap();
        if (MerchantBL.getMerchantInstance().isOffus()) {
            map.put("screenName", SDKConstants.GA_SCREEN_PAYMENT_GATEWAY_OFFUS);
            map.put("event_category", SDKConstants.ALL_IN_ONE_SDK);
        } else {
            map.put("screenName", SDKConstants.GA_SCREEN_PAYMENT_GATEWAY);
            map.put("event_category", "payment_gateway");
        }
        map.put("vertical_name", DirectPaymentBL.getInstance().getVerticalName());
        map.put("event_action", SDKConstants.GA_VIEW_DETAILS_EXPANDED_EVENT);
        String mid = MerchantBL.getMerchantInstance().getMid();
        if (mid != null && mid.length() != 0) {
            map.put("event_label6", MerchantBL.getMerchantInstance().getMid());
        }
        if (DirectPaymentBL.getInstance().isSubsCriptionFlow()) {
            map.put(SDKConstants.EVENT_KEY_EVENT_VALUE_1, SDKConstants.GA_FLOWTYPE_SUBSCRIPTION);
        } else {
            map.put(SDKConstants.EVENT_KEY_EVENT_VALUE_1, SDKConstants.GA_FLOWTYPE_ONE_TIME);
        }
        map.put("event_label2", SDKConstants.PG_GA_EVENT_DISABLED);
        map.put("event_label", SDKConstants.PG_GA_EVENT_PAYMENT_INSTRUMENT_SELECTION);
        if (!TextUtils.isEmpty(eventLabel3)) {
            Intrinsics.checkNotNull(eventLabel3);
            map.put("event_label3", eventLabel3);
        }
        if (!TextUtils.isEmpty(eventLabel4)) {
            Intrinsics.checkNotNull(eventLabel4);
            map.put("event_label4", eventLabel4);
        }
        sendGaEvents(map);
    }

    @JvmStatic
    public static final Map<String, Object> setCOFTGenericEvents(String eventScreen, String eventCategory, String eventAction) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!TextUtils.isEmpty(eventScreen)) {
            Intrinsics.checkNotNull(eventScreen);
            linkedHashMap.put("screenName", eventScreen);
        }
        if (!TextUtils.isEmpty(eventCategory)) {
            Intrinsics.checkNotNull(eventCategory);
            linkedHashMap.put("event_category", eventCategory);
        }
        if (!TextUtils.isEmpty(eventAction)) {
            Intrinsics.checkNotNull(eventAction);
            linkedHashMap.put("event_action", eventAction);
        }
        linkedHashMap.put("vertical_name", DirectPaymentBL.getInstance().getVerticalName());
        return linkedHashMap;
    }

    @JvmStatic
    public static final Map<String, Object> setCOFTGenericEventsWithLabel(String eventScreen, String eventCategory, String eventAction, String eventLabel1) {
        Map<String, Object> mutableMap = MapsKt.toMutableMap(setCOFTGenericEvents(eventScreen, eventCategory, eventAction));
        if (!TextUtils.isEmpty(eventLabel1)) {
            Intrinsics.checkNotNull(eventLabel1);
            mutableMap.put("event_label", eventLabel1);
        }
        return mutableMap;
    }

    @JvmStatic
    public static final Map<String, Object> setDeleteCardFeedbackEvents(String eventScreen, String eventCategory, String eventAction, String eventLabel1, String eventLabel2, String vertical) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!TextUtils.isEmpty(eventScreen)) {
            Intrinsics.checkNotNull(eventScreen);
            linkedHashMap.put("screenName", eventScreen);
        }
        if (!TextUtils.isEmpty(eventCategory)) {
            Intrinsics.checkNotNull(eventCategory);
            linkedHashMap.put("event_category", eventCategory);
        }
        if (!TextUtils.isEmpty(eventAction)) {
            Intrinsics.checkNotNull(eventAction);
            linkedHashMap.put("event_action", eventAction);
        }
        if (!TextUtils.isEmpty(eventLabel1)) {
            Intrinsics.checkNotNull(eventLabel1);
            linkedHashMap.put(SDKConstants.EVENT_KEY_EVENT_LABEL1, eventLabel1);
        }
        if (!TextUtils.isEmpty(eventLabel2)) {
            Intrinsics.checkNotNull(eventLabel2);
            linkedHashMap.put("event_label2", eventLabel2);
        }
        if (!TextUtils.isEmpty(vertical)) {
            Intrinsics.checkNotNull(vertical);
            linkedHashMap.put("vertical_name", vertical);
        }
        return linkedHashMap;
    }

    @JvmStatic
    public static final void setSubscriptionEventParams(Map<String, Object> mapSubsEvent) {
        SubscriptionDetailsInfo subscriptionDetailsInfo;
        Intrinsics.checkNotNullParameter(mapSubsEvent, "mapSubsEvent");
        CJPayMethodResponse cjPayMethodResponse = DirectPaymentBL.getInstance().getCjPayMethodResponse();
        if (cjPayMethodResponse == null || cjPayMethodResponse.getBody() == null || (subscriptionDetailsInfo = cjPayMethodResponse.getBody().getSubscriptionDetailsInfo()) == null) {
            return;
        }
        MerchantBL merchantInstance = MerchantBL.getMerchantInstance();
        mapSubsEvent.put(SDKConstants.GA_SUBS_ID, subscriptionDetailsInfo.getSubsId());
        mapSubsEvent.put(SDKConstants.GA_SUBS_MID, merchantInstance.getMid());
        mapSubsEvent.put(SDKConstants.GA_SUBS_OID, merchantInstance.getOrderId());
        mapSubsEvent.put("DateTime", Long.valueOf(System.currentTimeMillis()));
        if (DirectPaymentBL.getInstance().getPaytmBaseView() != null) {
            mapSubsEvent.put(SDKConstants.GA_SUBS_PAY_MODE_SELECTED, DirectPaymentBL.getInstance().getPaytmBaseView().getClass().getSimpleName());
        }
        mapSubsEvent.put("default_paymode", DirectPaymentBL.getInstance().getDefaultInstrumentOnPriority());
    }

    @JvmStatic
    public static final Map<String, Object> getEventParamsForGeoLocation(String eventAction) {
        HashMap map = new HashMap();
        if (MerchantBL.getMerchantInstance().isOffus()) {
            map.put("screenName", SDKConstants.GA_SCREEN_PAYMENT_GATEWAY_OFFUS);
            map.put("event_category", SDKConstants.ALL_IN_ONE_SDK);
        } else {
            map.put("screenName", SDKConstants.GA_SCREEN_PAYMENT_GATEWAY);
            map.put("event_category", zkhTrzmEWKTQ.HoHANOEoBCgdQMG);
        }
        map.put("vertical_name", DirectPaymentBL.getInstance().getVerticalName());
        if (!TextUtils.isEmpty(eventAction)) {
            Intrinsics.checkNotNull(eventAction);
            map.put("event_action", eventAction);
        }
        String customerId = DirectPaymentBL.getInstance().getCustomerId();
        if (customerId != null && customerId.length() != 0) {
            map.put("event_label", DirectPaymentBL.getInstance().getCustomerId());
        }
        String orderId = MerchantBL.getMerchantInstance().getOrderId();
        if (orderId != null && orderId.length() != 0) {
            map.put("event_label2", MerchantBL.getMerchantInstance().getOrderId());
        }
        map.put("event_label3", SDKConstants.OS_TYPE);
        String mid = MerchantBL.getMerchantInstance().getMid();
        if (mid != null && mid.length() != 0) {
            map.put("event_label4", MerchantBL.getMerchantInstance().getMid());
        }
        return map;
    }

    @JvmStatic
    public static final Map<String, Object> getParamsForWallet(String eventAction, String eventLabel, String eventLabel2, String eventLabel3, String eventLabel4, String eventLabel5) {
        HashMap map = new HashMap();
        if (MerchantBL.getMerchantInstance().isOffus()) {
            map.put("screenName", SDKConstants.GA_SCREEN_PAYMENT_GATEWAY_OFFUS);
            map.put("event_category", SDKConstants.ALL_IN_ONE_SDK);
        } else {
            map.put("screenName", SDKConstants.GA_SCREEN_PAYMENT_GATEWAY);
            map.put("event_category", "payment_gateway");
        }
        map.put("vertical_name", DirectPaymentBL.getInstance().getVerticalName());
        if (!TextUtils.isEmpty(eventAction)) {
            Intrinsics.checkNotNull(eventAction);
            map.put(unxpZGuGQEiNMG.oVbxwQ, eventAction);
        }
        if (!TextUtils.isEmpty(eventLabel)) {
            Intrinsics.checkNotNull(eventLabel);
            map.put("event_label", eventLabel);
        }
        if (!TextUtils.isEmpty(eventLabel2)) {
            Intrinsics.checkNotNull(eventLabel2);
            map.put("event_label2", eventLabel2);
        }
        if (!TextUtils.isEmpty(eventLabel3)) {
            Intrinsics.checkNotNull(eventLabel3);
            map.put("event_label3", eventLabel3);
        }
        if (!TextUtils.isEmpty(eventLabel4)) {
            Intrinsics.checkNotNull(eventLabel4);
            map.put("event_label4", eventLabel4);
        }
        if (!TextUtils.isEmpty(eventLabel5)) {
            Intrinsics.checkNotNull(eventLabel5);
            map.put("event_label5", eventLabel5);
        }
        if (DirectPaymentBL.getInstance().isSubsCriptionFlow()) {
            setSubscriptionEventParams(map);
        }
        return map;
    }

    @JvmStatic
    public static final void sendApiErrorGAEvent(NetworkCustomError networkCustomError, IJRPaytmDataModel apiResponseError, String requestUrl) {
        String strValueOf;
        String strValueOf2;
        NetworkResponse networkResponse;
        NetworkResponse networkResponse2;
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(ExtensionsKt.serializeToMap(apiResponseError)).optJSONObject(SDKConstants.BODY);
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optJSONObject(npHpAFFKC.AHYojqqPm) : null;
            if (jSONObjectOptJSONObject2 != null) {
                strValueOf = jSONObjectOptJSONObject2.optString(SDKConstants.GA_KEY_RESULT_CODE);
                strValueOf2 = jSONObjectOptJSONObject2.optString(SDKConstants.RESULT_MSG);
            } else {
                strValueOf = "";
                strValueOf2 = "";
            }
            if (TextUtils.isEmpty(strValueOf)) {
                strValueOf = String.valueOf((networkCustomError == null || (networkResponse2 = networkCustomError.networkResponse) == null) ? null : Integer.valueOf(networkResponse2.statusCode));
            }
            String str = strValueOf;
            if (TextUtils.isEmpty(strValueOf2)) {
                strValueOf2 = String.valueOf((networkCustomError == null || (networkResponse = networkCustomError.networkResponse) == null) ? null : networkResponse.data);
            }
            String str2 = strValueOf2;
            PaytmBaseView paytmBaseView = null;
            String strSubstringBefore = requestUrl != null ? StringsKt.substringBefore(requestUrl, "?", requestUrl) : null;
            Pair<PaytmBaseView, String> pair = DirectPaymentBL.getInstance().getPaymentOptionChangedHashMap().get(SDKConstants.DESTINATION_PAYMENT_INSTRUMENT);
            if (pair != null) {
                paytmBaseView = (PaytmBaseView) pair.first;
            }
            sendGaEvents(getGenericEventParams("", SDKConstants.GA_KEY_API_ERROR, strSubstringBefore, PaymentModeUtils.getPaymentInstrumentType(paytmBaseView), str, str2, "", MerchantBL.getMerchantInstance().getMid()));
        } catch (Exception e10) {
            LogUtility.printStackTrace(TAG, e10);
        }
    }

    @JvmStatic
    public static final void sendGaPostpaidOnBoardingEvents(String eventAction, String eventLabel4) {
        if (DirectPaymentBL.getInstance().isPostpaidOnBoardingFlow() || Intrinsics.areEqual(eventAction, SDKConstants.GA_POSTPAID_LINK_SHOWN)) {
            sendGaEvents(getPostpaidOnBoardingEventParams(eventAction, eventLabel4));
        }
    }

    @JvmStatic
    public static final Map<String, Object> getGenericEventParams(String verticalName, String eventAction, String eventLabel, String eventLabel2) {
        HashMap map = new HashMap();
        if (MerchantBL.getMerchantInstance().isOffus()) {
            map.put("screenName", SDKConstants.GA_SCREEN_PAYMENT_GATEWAY_OFFUS);
            map.put("event_category", SDKConstants.ALL_IN_ONE_SDK);
        } else {
            map.put("screenName", SDKConstants.GA_SCREEN_PAYMENT_GATEWAY);
            map.put("event_category", "payment_gateway");
        }
        map.put("vertical_name", DirectPaymentBL.getInstance().getVerticalName());
        if (!TextUtils.isEmpty(eventAction)) {
            Intrinsics.checkNotNull(eventAction);
            map.put("event_action", eventAction);
        }
        if (!TextUtils.isEmpty(eventLabel)) {
            Intrinsics.checkNotNull(eventLabel);
            map.put("event_label", eventLabel);
        }
        if (!TextUtils.isEmpty(eventLabel2)) {
            Intrinsics.checkNotNull(eventLabel2);
            map.put("event_label2", eventLabel2);
        }
        if (DirectPaymentBL.getInstance().isSubsCriptionFlow()) {
            setSubscriptionEventParams(map);
        }
        return map;
    }

    @JvmStatic
    public static final Map<String, Object> getGenericEventUPI(String eventCategory, String eventAction, String eventLabel, String eventLabel2, String eventLabel3, boolean isOffus) {
        String str;
        HashMap map = new HashMap();
        if (isOffus) {
            map.put("screenName", SDKConstants.GA_SCREEN_PAYMENT_GATEWAY_OFFUS);
            str = SDKConstants.GA_OFFUS;
        } else {
            map.put("screenName", SDKConstants.GA_SCREEN_PAYMENT_GATEWAY);
            str = SDKConstants.GA_ONUS;
        }
        if (eventCategory == null) {
            eventCategory = "";
        }
        map.put("event_category", eventCategory);
        map.put("vertical_name", DirectPaymentBL.getInstance().getVerticalName());
        if (!TextUtils.isEmpty(eventAction)) {
            Intrinsics.checkNotNull(eventAction);
            map.put("event_action", eventAction);
        }
        if (!TextUtils.isEmpty(eventLabel)) {
            Intrinsics.checkNotNull(eventLabel);
            map.put("event_label", eventLabel);
        }
        if (!TextUtils.isEmpty(eventLabel2)) {
            Intrinsics.checkNotNull(eventLabel2);
            map.put("event_label2", eventLabel2);
        }
        if (!TextUtils.isEmpty(eventLabel3)) {
            Intrinsics.checkNotNull(eventLabel3);
            map.put("event_label3", eventLabel3);
        }
        if (!TextUtils.isEmpty(str)) {
            map.put("event_label6", str);
        }
        if (DirectPaymentBL.getInstance().isSubsCriptionFlow()) {
            setSubscriptionEventParams(map);
        }
        return map;
    }

    @JvmStatic
    public static final Map<String, Object> getGenericSubsEventParams(String eventCategory, String eventLabel, String screenName, String bankSelected, String authMode) {
        HashMap map = new HashMap();
        if (MerchantBL.getMerchantInstance().isOffus()) {
            map.put("screenName", SDKConstants.GA_SCREEN_PAYMENT_GATEWAY_OFFUS);
            map.put("event_category", SDKConstants.ALL_IN_ONE_SDK);
        } else {
            map.put("screenName", SDKConstants.GA_SCREEN_PAYMENT_GATEWAY);
            map.put("event_category", "payment_gateway");
        }
        map.put("vertical_name", DirectPaymentBL.getInstance().getVerticalName());
        if (!TextUtils.isEmpty(eventCategory)) {
            Intrinsics.checkNotNull(eventCategory);
            map.put("event_category", eventCategory);
        }
        if (!TextUtils.isEmpty(eventLabel)) {
            Intrinsics.checkNotNull(eventLabel);
            map.put("event_label", eventLabel);
        }
        if (!TextUtils.isEmpty(screenName)) {
            Intrinsics.checkNotNull(screenName);
            map.put("screenName", screenName);
        }
        if (DirectPaymentBL.getInstance().isSubsCriptionFlow()) {
            setSubscriptionEventParams(map);
        }
        if (bankSelected == null) {
            bankSelected = "";
        }
        map.put(Ac.RFQ3AA8.GTM_EVENT_ACTION_BANK_SELECTED, bankSelected);
        if (authMode == null) {
            authMode = "";
        }
        map.put("auth_mode", authMode);
        return map;
    }

    @JvmStatic
    public static final Map<String, Object> getEventParams(String eventAction, String eventLabel2, String eventLabel4) {
        HashMap map = new HashMap();
        if (MerchantBL.getMerchantInstance().isOffus()) {
            map.put("screenName", SDKConstants.GA_SCREEN_PAYMENT_GATEWAY_OFFUS);
            map.put("event_category", SDKConstants.ALL_IN_ONE_SDK);
        } else {
            map.put("screenName", SDKConstants.GA_SCREEN_PAYMENT_GATEWAY);
            map.put("event_category", "payment_gateway");
        }
        map.put("vertical_name", DirectPaymentBL.getInstance().getVerticalName());
        if (!TextUtils.isEmpty(eventAction)) {
            Intrinsics.checkNotNull(eventAction);
            map.put("event_action", eventAction);
        }
        String orderId = MerchantBL.getMerchantInstance().getOrderId();
        if (orderId != null && orderId.length() != 0) {
            map.put("event_label", MerchantBL.getMerchantInstance().getOrderId());
        }
        if (!TextUtils.isEmpty(eventLabel2)) {
            Intrinsics.checkNotNull(eventLabel2);
            map.put("event_label2", eventLabel2);
        }
        String mid = MerchantBL.getMerchantInstance().getMid();
        if (mid != null && mid.length() != 0) {
            map.put("event_label3", MerchantBL.getMerchantInstance().getMid());
        }
        if (!TextUtils.isEmpty(eventLabel4)) {
            Intrinsics.checkNotNull(eventLabel4);
            map.put("event_label4", eventLabel4);
        }
        return map;
    }

    @JvmStatic
    public static final Map<String, Object> getGenericEventParams(String eventCategory, String verticalName, String eventAction, String eventLabel, String eventLabel2, String eventLabel3, String eventLabel4) {
        HashMap map = new HashMap();
        if (MerchantBL.getMerchantInstance().isOffus()) {
            map.put("screenName", SDKConstants.GA_SCREEN_PAYMENT_GATEWAY_OFFUS);
            map.put("event_category", SDKConstants.ALL_IN_ONE_SDK);
        } else {
            map.put("screenName", SDKConstants.GA_SCREEN_PAYMENT_GATEWAY);
            map.put("event_category", "payment_gateway");
        }
        if (!TextUtils.isEmpty(verticalName)) {
            Intrinsics.checkNotNull(verticalName);
            map.put("screenName", verticalName);
        }
        if (!TextUtils.isEmpty(eventCategory)) {
            Intrinsics.checkNotNull(eventCategory);
            map.put("event_category", eventCategory);
        }
        map.put("vertical_name", "payment_gateway");
        if (!TextUtils.isEmpty(eventAction)) {
            Intrinsics.checkNotNull(eventAction);
            map.put("event_action", eventAction);
        }
        if (!TextUtils.isEmpty(eventLabel)) {
            Intrinsics.checkNotNull(eventLabel);
            map.put("event_label", eventLabel);
        }
        if (!TextUtils.isEmpty(eventLabel2)) {
            Intrinsics.checkNotNull(eventLabel2);
            map.put("event_label2", eventLabel2);
        }
        if (!TextUtils.isEmpty(eventLabel3)) {
            Intrinsics.checkNotNull(eventLabel3);
            map.put("event_label3", eventLabel3);
        }
        if (!TextUtils.isEmpty(eventLabel4)) {
            Intrinsics.checkNotNull(eventLabel4);
            map.put("event_label4", eventLabel4);
        }
        if (DirectPaymentBL.getInstance().isSubsCriptionFlow()) {
            setSubscriptionEventParams(map);
        }
        return map;
    }

    @JvmStatic
    public static final Map<String, Object> getGenericEventParams(String verticalName, String eventAction, String eventLabel, String eventLabel2, String eventLabel3, String eventLabel4, String eventLabel5, String eventLabel6) {
        HashMap map = new HashMap();
        if (MerchantBL.getMerchantInstance().isOffus()) {
            map.put("screenName", SDKConstants.GA_SCREEN_PAYMENT_GATEWAY_OFFUS);
            map.put("event_category", SDKConstants.ALL_IN_ONE_SDK);
        } else {
            map.put("screenName", SDKConstants.GA_SCREEN_PAYMENT_GATEWAY);
            map.put("event_category", "payment_gateway");
        }
        map.put("vertical_name", DirectPaymentBL.getInstance().getVerticalName());
        if (!TextUtils.isEmpty(eventAction)) {
            Intrinsics.checkNotNull(eventAction);
            map.put("event_action", eventAction);
        }
        if (!TextUtils.isEmpty(eventLabel)) {
            Intrinsics.checkNotNull(eventLabel);
            map.put("event_label", eventLabel);
        }
        if (!TextUtils.isEmpty(eventLabel2)) {
            Intrinsics.checkNotNull(eventLabel2);
            map.put("event_label2", eventLabel2);
        }
        if (!TextUtils.isEmpty(eventLabel3)) {
            Intrinsics.checkNotNull(eventLabel3);
            map.put("event_label3", eventLabel3);
        }
        if (!TextUtils.isEmpty(eventLabel4)) {
            Intrinsics.checkNotNull(eventLabel4);
            map.put("event_label4", eventLabel4);
        }
        if (!TextUtils.isEmpty(eventLabel5)) {
            Intrinsics.checkNotNull(eventLabel5);
            map.put("event_label5", eventLabel5);
        }
        if (!TextUtils.isEmpty(eventLabel6)) {
            Intrinsics.checkNotNull(eventLabel6);
            map.put("event_label6", eventLabel6);
        }
        if (DirectPaymentBL.getInstance().isSubsCriptionFlow()) {
            setSubscriptionEventParams(map);
        }
        return map;
    }

    @JvmStatic
    public static final Map<String, Object> getGenericEventParams(String verticalName, String eventAction, String eventLabel, String eventLabel2, String eventLabel3, String eventLabel4, String eventLabel5, String eventLabel6, String eventValue1) {
        Map<String, Object> mutableMap = MapsKt.toMutableMap(getGenericEventParams(verticalName, eventAction, eventLabel, eventLabel2, eventLabel3, eventLabel4, eventLabel5, eventLabel6));
        if (!TextUtils.isEmpty(eventValue1)) {
            Intrinsics.checkNotNull(eventValue1);
            mutableMap.put(SDKConstants.EVENT_KEY_EVENT_VALUE_1, eventValue1);
        }
        return mutableMap;
    }

    @JvmStatic
    public static final Map<String, Object> getGenericEventParams(String verticalName, String eventAction, String eventLabel, String eventLabel2, String eventLabel3, String eventLabel4, String eventLabel5, String eventLabel6, String eventValue1, String eventValue2, String eventValue3) {
        Map<String, Object> mutableMap = MapsKt.toMutableMap(getGenericEventParams(verticalName, eventAction, eventLabel, eventLabel2, eventLabel3, eventLabel4, eventLabel5, eventLabel6));
        if (!TextUtils.isEmpty(eventValue1)) {
            Intrinsics.checkNotNull(eventValue1);
            mutableMap.put(SDKConstants.EVENT_KEY_EVENT_VALUE_1, eventValue1);
        }
        if (!TextUtils.isEmpty(eventValue2)) {
            Intrinsics.checkNotNull(eventValue2);
            mutableMap.put(SDKConstants.EVENT_KEY_EVENT_VALUE_2, eventValue2);
        }
        if (!TextUtils.isEmpty(eventValue3)) {
            Intrinsics.checkNotNull(eventValue3);
            mutableMap.put(SDKConstants.EVENT_KEY_EVENT_VALUE_3, eventValue3);
        }
        return mutableMap;
    }

    @JvmStatic
    public static final Map<String, Object> getGenericEventParams(String verticalName, String eventAction, String eventLabel, String eventLabel2, String eventLabel3, String eventLabel4, String eventLabel5, String eventLabel6, String eventLabel7, String eventLabel8, String eventLabel9, String eventValue1, String eventValue2) {
        HashMap map = new HashMap();
        if (MerchantBL.getMerchantInstance().isOffus()) {
            map.put("screenName", SDKConstants.GA_SCREEN_PAYMENT_GATEWAY_OFFUS);
            map.put("event_category", SDKConstants.ALL_IN_ONE_SDK);
        } else {
            map.put("screenName", SDKConstants.GA_SCREEN_PAYMENT_GATEWAY);
            map.put("event_category", "payment_gateway");
        }
        map.put("vertical_name", DirectPaymentBL.getInstance().getVerticalName());
        if (!TextUtils.isEmpty(eventAction)) {
            Intrinsics.checkNotNull(eventAction);
            map.put("event_action", eventAction);
        }
        if (!TextUtils.isEmpty(eventLabel)) {
            Intrinsics.checkNotNull(eventLabel);
            map.put("event_label", eventLabel);
        }
        if (!TextUtils.isEmpty(eventLabel2)) {
            Intrinsics.checkNotNull(eventLabel2);
            map.put("event_label2", eventLabel2);
        }
        if (!TextUtils.isEmpty(eventLabel3)) {
            Intrinsics.checkNotNull(eventLabel3);
            map.put("event_label3", eventLabel3);
        }
        if (!TextUtils.isEmpty(eventLabel4)) {
            Intrinsics.checkNotNull(eventLabel4);
            map.put("event_label4", eventLabel4);
        }
        if (!TextUtils.isEmpty(eventLabel5)) {
            Intrinsics.checkNotNull(eventLabel5);
            map.put("event_label5", eventLabel5);
        }
        if (!TextUtils.isEmpty(eventLabel6)) {
            Intrinsics.checkNotNull(eventLabel6);
            map.put("event_label6", eventLabel6);
        }
        if (!TextUtils.isEmpty(eventLabel7)) {
            Intrinsics.checkNotNull(eventLabel7);
            map.put("event_label7", eventLabel7);
        }
        if (!TextUtils.isEmpty(eventLabel8)) {
            Intrinsics.checkNotNull(eventLabel8);
            map.put("event_label8", eventLabel8);
        }
        if (!TextUtils.isEmpty(eventLabel9)) {
            Intrinsics.checkNotNull(eventLabel9);
            map.put("event_label9", eventLabel9);
        }
        if (!TextUtils.isEmpty(eventValue1)) {
            Intrinsics.checkNotNull(eventValue1);
            map.put(SDKConstants.EVENT_KEY_EVENT_VALUE_1, eventValue1);
        }
        if (!TextUtils.isEmpty(eventValue2)) {
            Intrinsics.checkNotNull(eventValue2);
            map.put(SDKConstants.EVENT_KEY_EVENT_VALUE_2, eventValue2);
        }
        if (DirectPaymentBL.getInstance().isSubsCriptionFlow()) {
            setSubscriptionEventParams(map);
        }
        return map;
    }

    public final Map<String, Object> getGenericEventParams(String verticalName, String eventAction, String eventLabel, String eventLabel2, String eventLabel3, String eventLabel4, String eventLabel5, String eventLabel6, String eventValue1, String eventValue2, String eventValue3, String eventValue4) {
        Map<String, Object> mutableMap = MapsKt.toMutableMap(getGenericEventParams(verticalName, eventAction, eventLabel, eventLabel2, eventLabel3, eventLabel4, eventLabel5, eventLabel6, eventValue1, eventValue2, eventValue3));
        if (!TextUtils.isEmpty(eventValue4)) {
            Intrinsics.checkNotNull(eventValue4);
            mutableMap.put(SDKConstants.EVENT_KEY_EVENT_VALUE_4, eventValue4);
        }
        return mutableMap;
    }
}
