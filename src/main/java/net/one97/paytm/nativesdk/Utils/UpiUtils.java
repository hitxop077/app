package net.one97.paytm.nativesdk.Utils;

import Jk.lHPv.dmEsJK;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.google.gson.Gson;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import n6gcj6.sMYe.vCeOCsg;
import net.one97.paytm.common.entity.wallet.CJRQRScanResultModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.ExtensionsKt;
import net.one97.paytm.nativesdk.Gtm.NativeSdkGtmLoader;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.app.PaytmSDKCallbackListener;
import net.one97.paytm.nativesdk.app.UpiPushCallbackListener;
import net.one97.paytm.nativesdk.common.helpers.GTMLoader;
import net.one97.paytm.nativesdk.common.model.ApplyPromoRequest;
import net.one97.paytm.nativesdk.common.model.Body;
import net.one97.paytm.nativesdk.common.model.CJPayMethodResponse;
import net.one97.paytm.nativesdk.common.model.ExtendedInfo;
import net.one97.paytm.nativesdk.common.model.GroupedMerchantPayOption;
import net.one97.paytm.nativesdk.common.model.IsDisabled;
import net.one97.paytm.nativesdk.common.model.Limits;
import net.one97.paytm.nativesdk.common.model.MerchantDetails;
import net.one97.paytm.nativesdk.common.model.MerchantPayOption;
import net.one97.paytm.nativesdk.common.model.PaymentIntent;
import net.one97.paytm.nativesdk.common.model.PaymentModes;
import net.one97.paytm.nativesdk.common.model.SenderInfo;
import net.one97.paytm.nativesdk.common.model.SubscriptionDetailsInfo;
import net.one97.paytm.nativesdk.common.model.TransactionMatrixValue;
import net.one97.paytm.nativesdk.common.model.UpiCombinationResponse;
import net.one97.paytm.nativesdk.common.theme.SafeColors;
import net.one97.paytm.nativesdk.emiSubvention.EMIConstants;
import net.one97.paytm.nativesdk.flux.PGUpiEventFluxSubscriberImpl;
import net.one97.paytm.nativesdk.instruments.upi_wallet.model.LRNDetail;
import net.one97.paytm.nativesdk.instruments.upicollect.models.UpiDeeplinkResponse;
import net.one97.paytm.nativesdk.instruments.upicollect.models.UpiOptionsModel;
import net.one97.paytm.nativesdk.instruments.upipush.model.BankHealth;
import net.one97.paytm.nativesdk.instruments.upipush.model.BankMetaData;
import net.one97.paytm.nativesdk.instruments.upipush.model.CredsAllowed;
import net.one97.paytm.nativesdk.instruments.upipush.model.LastUsedUpi;
import net.one97.paytm.nativesdk.instruments.upipush.model.MetaData;
import net.one97.paytm.nativesdk.instruments.upipush.model.ProfileData;
import net.one97.paytm.nativesdk.instruments.upipush.model.ResponseDetails;
import net.one97.paytm.nativesdk.instruments.upipush.model.SourceDetails;
import net.one97.paytm.nativesdk.instruments.upipush.model.SourceInfoMessage;
import net.one97.paytm.nativesdk.instruments.upipush.model.SourceMeta;
import net.one97.paytm.nativesdk.instruments.upipush.model.UpiProfile;
import net.one97.paytm.nativesdk.instruments.upipush.model.VpaBankAccountDetail;
import net.one97.paytm.nativesdk.instruments.upipush.pojo.BankAccountDetails;
import net.one97.paytm.nativesdk.instruments.upipush.pojo.UpiProfileDefaultBank;
import net.one97.paytm.nativesdk.instruments.upipush.upiUtility.LastUpiTxnHelper;
import net.one97.paytm.nativesdk.orflow.promo.PromoHelper;
import net.one97.paytm.nativesdk.paymethods.model.BottomSheet;
import net.one97.paytm.nativesdk.paymethods.model.Message;
import net.one97.paytm.nativesdk.paymethods.model.UpiCheckStatusResponse;
import net.one97.paytm.nativesdk.paymethods.model.processtransaction.DeeplinkInfo;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.storefront.utils.SFConstants;
import org.json.JSONObject;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000è\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bH\u0007J\u0010\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bH\u0007J\u001c\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0007J.\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\bH\u0007J\u001c\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0007J\u0014\u0010\u0011\u001a\u0004\u0018\u00010\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005H\u0007J\b\u0010\u0013\u001a\u00020\u0014H\u0007J\u0012\u0010\u0015\u001a\u00020\u00142\b\u0010\f\u001a\u0004\u0018\u00010\tH\u0007J\u0012\u0010\u0016\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\tH\u0007J\u0012\u0010\u0018\u001a\u00020\u00142\b\u0010\u0019\u001a\u0004\u0018\u00010\u0005H\u0007J\u0012\u0010\u001a\u001a\u00020\u00142\b\u0010\u001b\u001a\u0004\u0018\u00010\u0005H\u0007J\"\u0010\u001c\u001a\u00020\u00142\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0005H\u0002JV\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!2\b\u0010\"\u001a\u0004\u0018\u00010\t2\b\u0010#\u001a\u0004\u0018\u00010\u00052\b\u0010$\u001a\u0004\u0018\u00010\u00052\u0006\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u00052\b\u0010(\u001a\u0004\u0018\u00010\u00052\b\u0010)\u001a\u0004\u0018\u00010\u0005H\u0007JB\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!2\b\u0010\"\u001a\u0004\u0018\u00010\t2\b\u0010#\u001a\u0004\u0018\u00010\u00052\b\u0010$\u001a\u0004\u0018\u00010\u00052\b\u0010*\u001a\u0004\u0018\u00010\u00052\u0006\u0010+\u001a\u00020\u0014H\u0007Jh\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!2\b\u0010\"\u001a\u0004\u0018\u00010\t2\b\u0010#\u001a\u0004\u0018\u00010\u00052\b\u0010$\u001a\u0004\u0018\u00010\u00052\b\u0010*\u001a\u0004\u0018\u00010\u00052\u0006\u0010%\u001a\u00020&2\u0006\u0010,\u001a\u00020\u00052\b\u0010'\u001a\u0004\u0018\u00010\u00052\b\u0010(\u001a\u0004\u0018\u00010\u00052\b\u0010)\u001a\u0004\u0018\u00010\u0005H\u0007J\u001a\u0010-\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\b\u0010.\u001a\u0004\u0018\u00010\u0005H\u0007J\u001a\u0010/\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\tH\u0007J\b\u00100\u001a\u00020\u0005H\u0007J\u0010\u00101\u001a\u00020\u00052\u0006\u00102\u001a\u00020\u0005H\u0007J\u0016\u00103\u001a\b\u0012\u0004\u0012\u0002040\b2\u0006\u0010 \u001a\u00020!H\u0007J\u001e\u00103\u001a\b\u0012\u0004\u0012\u0002040\b2\u0006\u0010 \u001a\u00020!2\u0006\u00105\u001a\u00020\u0005H\u0007J&\u00106\u001a\u0002072\u0006\u00108\u001a\u00020\u00052\u0014\u00109\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u000207\u0018\u00010:H\u0002J\"\u0010;\u001a\u00020\u00052\b\u0010<\u001a\u0004\u0018\u00010=2\u0006\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020AH\u0007J\"\u0010B\u001a\u00020C2\b\u0010<\u001a\u0004\u0018\u00010=2\u0006\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020AH\u0002J\u0018\u0010D\u001a\u00020\u00052\u0006\u0010 \u001a\u00020!2\u0006\u0010E\u001a\u00020\tH\u0007J\u0018\u0010F\u001a\u00020\u00052\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\tH\u0007J\u0018\u0010G\u001a\u00020\u00052\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\tH\u0007J\u0018\u0010H\u001a\u00020\u00052\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\tH\u0007J$\u0010I\u001a\u00020\u00052\b\u0010 \u001a\u0004\u0018\u00010!2\u0006\u0010\u0016\u001a\u00020\u00142\b\u0010J\u001a\u0004\u0018\u00010\u0005H\u0007J\u0018\u0010K\u001a\u0002072\u0006\u0010 \u001a\u00020!2\u0006\u0010\u0016\u001a\u00020\u0014H\u0007J\u0010\u0010L\u001a\u00020\u00052\u0006\u0010M\u001a\u00020\u0005H\u0007J\b\u0010N\u001a\u00020\u0005H\u0007J\u0012\u0010O\u001a\u00020\u00052\b\u00102\u001a\u0004\u0018\u00010PH\u0007J\b\u0010Q\u001a\u00020\u0014H\u0007J\b\u0010R\u001a\u00020\u0014H\u0007J\u0012\u0010S\u001a\u00020\u00142\b\u0010T\u001a\u0004\u0018\u00010UH\u0007J\u0018\u0010V\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\b\u0010W\u001a\u0004\u0018\u00010\u0005H\u0002J\u0012\u0010X\u001a\u00020\u00142\b\u0010W\u001a\u0004\u0018\u00010\u0005H\u0002J\b\u0010Y\u001a\u00020\u0014H\u0007J\u0018\u0010Z\u001a\u00020\u00142\u0006\u0010[\u001a\u00020\t2\u0006\u0010\\\u001a\u00020\u0005H\u0007J\u0010\u0010]\u001a\u0002072\u0006\u0010^\u001a\u00020\u0005H\u0002J\u0018\u0010_\u001a\u00020\u00142\u0006\u0010[\u001a\u00020\t2\u0006\u0010T\u001a\u00020UH\u0007J\u0012\u0010`\u001a\u00020\u00142\b\u0010[\u001a\u0004\u0018\u00010\tH\u0007J\u0012\u0010a\u001a\u00020\u00142\b\u00102\u001a\u0004\u0018\u00010PH\u0007J\u0010\u0010b\u001a\u00020&2\u0006\u0010+\u001a\u00020\u0014H\u0002J\b\u0010c\u001a\u00020\u0014H\u0002J\b\u0010d\u001a\u00020\u0014H\u0007J\b\u0010e\u001a\u00020\u0014H\u0007J\b\u0010f\u001a\u00020\u0014H\u0007J\u0012\u0010g\u001a\u00020h2\b\u0010i\u001a\u0004\u0018\u00010\tH\u0007J\u0012\u0010j\u001a\u00020\t2\b\u0010i\u001a\u0004\u0018\u00010hH\u0007J*\u0010k\u001a\u00020\u00142\b\u0010l\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010m\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010n\u001a\u0004\u0018\u00010\u0005H\u0007J\u001a\u0010o\u001a\u0004\u0018\u00010\t2\u0006\u0010l\u001a\u00020\u00052\u0006\u0010 \u001a\u00020!H\u0007J\b\u0010p\u001a\u00020\u0014H\u0007J\b\u0010q\u001a\u00020\u0014H\u0007J\b\u0010r\u001a\u00020\u0014H\u0007J\u0012\u0010s\u001a\u0004\u0018\u00010t2\u0006\u0010 \u001a\u00020!H\u0007J\u001a\u0010u\u001a\u0004\u0018\u00010v2\u0006\u0010 \u001a\u00020!2\u0006\u0010w\u001a\u00020\tH\u0007J\u0010\u0010x\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020\tH\u0007J\u0010\u00101\u001a\u00020\u00052\u0006\u0010y\u001a\u00020PH\u0007J\u0012\u0010z\u001a\u00020\u001f2\b\u0010{\u001a\u0004\u0018\u00010|H\u0007J\u0019\u0010}\u001a\u00020\u001f2\u0006\u0010~\u001a\u00020\t2\u0007\u0010\u007f\u001a\u00030\u0080\u0001H\u0007J\u001f\u0010\u0081\u0001\u001a\u00020\u001f2\t\u0010\u007f\u001a\u0005\u0018\u00010\u0080\u00012\t\b\u0002\u0010\u0082\u0001\u001a\u00020\u0014H\u0007J\u001b\u0010\u0083\u0001\u001a\u0002072\u0007\u0010\u0084\u0001\u001a\u00020\t2\u0007\u0010\u0085\u0001\u001a\u00020\tH\u0002J*\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010m\u001a\u0004\u0018\u00010\u00052\u000b\b\u0002\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u0014H\u0007¢\u0006\u0003\u0010\u0088\u0001J\u0013\u0010\u0089\u0001\u001a\u00020\u00052\b\u0010\"\u001a\u0004\u0018\u00010\tH\u0007J\u0019\u0010\u008a\u0001\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010#\u001a\u00020\u0005H\u0007J\u0011\u0010\u008b\u0001\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\u0005H\u0002J\u001c\u0010\u008c\u0001\u001a\u00020\u001f2\u0007\u0010\u008d\u0001\u001a\u00020\u00052\b\u0010\"\u001a\u0004\u0018\u00010\tH\u0002J\u0012\u0010\u008e\u0001\u001a\u00020\u00142\u0007\u0010\u008f\u0001\u001a\u00020\u0014H\u0007J \u0010\u0090\u0001\u001a\u0004\u0018\u00010\u00052\b\u0010\"\u001a\u0004\u0018\u00010\t2\t\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u0005H\u0007J\u0014\u0010\u0092\u0001\u001a\u00030\u0093\u00012\b\u0010\"\u001a\u0004\u0018\u00010\tH\u0007JN\u0010\u0094\u0001\u001a\u0005\u0018\u00010\u0095\u00012\u0006\u0010 \u001a\u00020!2\u0007\u0010\u0096\u0001\u001a\u00020\t2\t\u0010\u0097\u0001\u001a\u0004\u0018\u00010\u00052\t\u0010\u0098\u0001\u001a\u0004\u0018\u00010\u00052\t\u0010\u0099\u0001\u001a\u0004\u0018\u00010\u00052\u0006\u0010'\u001a\u00020\u00052\u0006\u0010+\u001a\u00020\u0014H\u0007J[\u0010\u009a\u0001\u001a\u0005\u0018\u00010\u0095\u00012\u0006\u0010 \u001a\u00020!2\t\u0010\u009b\u0001\u001a\u0004\u0018\u00010\u00052\t\u0010\u009c\u0001\u001a\u0004\u0018\u00010\u00052\t\u0010\u0097\u0001\u001a\u0004\u0018\u00010\u00052\u0007\u0010\u009d\u0001\u001a\u00020\u00052\t\u0010\u009e\u0001\u001a\u0004\u0018\u00010\u00052\b\u0010'\u001a\u0004\u0018\u00010\u00052\u0006\u0010%\u001a\u00020&H\u0007J9\u0010\u009f\u0001\u001a\u0005\u0018\u00010\u0095\u00012\u0006\u0010 \u001a\u00020!2\u0007\u0010\u0096\u0001\u001a\u00020\t2\t\u0010 \u0001\u001a\u0004\u0018\u00010\u00052\u0007\u0010\u0098\u0001\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u0005H\u0007J\u001d\u0010¡\u0001\u001a\u00020&2\n\u0010¢\u0001\u001a\u0005\u0018\u00010£\u00012\u0006\u0010+\u001a\u00020\u0014H\u0007J'\u0010¤\u0001\u001a \u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050¥\u0001j\u000f\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005`¦\u0001H\u0007J\u001e\u0010§\u0001\u001a\u0004\u0018\u00010\u00052\b\u0010 \u001a\u0004\u0018\u00010!2\u0007\u0010.\u001a\u00030£\u0001H\u0007J\u001c\u0010¨\u0001\u001a\u00030©\u00012\b\u0010¢\u0001\u001a\u00030£\u00012\u0006\u0010\"\u001a\u00020\tH\u0002J\u001f\u0010ª\u0001\u001a\u0004\u0018\u00010\u00052\b\u0010¢\u0001\u001a\u00030£\u00012\b\u0010«\u0001\u001a\u00030¬\u0001H\u0007J\u001a\u0010\u00ad\u0001\u001a\u00020\u00142\b\u0010¢\u0001\u001a\u00030£\u00012\u0007\u0010$\u001a\u00030©\u0001J\u0017\u0010®\u0001\u001a\u0005\u0018\u00010¯\u00012\t\u0010°\u0001\u001a\u0004\u0018\u00010\u0001H\u0007J$\u0010±\u0001\u001a\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050²\u00012\n\u0010°\u0001\u001a\u0005\u0018\u00010³\u0001R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006´\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/Utils/UpiUtils;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "subscriptionMaxAmount", "getAllVpas", "", "Lnet/one97/paytm/nativesdk/instruments/upipush/model/VpaBankAccountDetail;", "getAllUnFilteredVpas", "filterVpas", "vpas", "filterVpasOrFlow", "disabledUpiSubMode", "sortVpas", "vpaBankAccountDetails", "getRegisteredVpa", "enteredVpa", "isPPBBankUpiAvailable", "", "isUPIMpinSet", "isCCUpi", "vpaDetails", "getCcOnUpiAllowed", "availableFlowType", "isAllowed", "eligibilityItem", "checkEligibility", "eligibilityList", "startUpiPush", "", "context", "Landroid/content/Context;", SDKConstants.UPI_LITE_VPA_DETAIL, "type", "txnAmount", "merchantDetails", "Lnet/one97/paytm/nativesdk/common/model/MerchantDetails;", SDKConstants.SEQUENCE_NUMBER, "note", SDKConstants.PG_BIO_AUTH_REF, "paymentFlow", "isAddNPayConvertConsentChecked", "upiFlow", "startMTIntentFlow", "deeplink", "setUpiMPin", "getUpiSequenceNo", "getUpiEvent", SDKConstants.PG_PAY_OPTION, "getUpiAppsInstalled", "Lnet/one97/paytm/nativesdk/instruments/upicollect/models/UpiOptionsModel;", "deepLink", "getSortingIndexForPackage", "", "packageName", "upiAppsOrderMap", "", "getApplicationLabel", "applicationInfo", "Landroid/content/pm/ApplicationInfo;", "resolveInfo", "Landroid/content/pm/ResolveInfo;", "packageManager", "Landroid/content/pm/PackageManager;", "getApplicationIcon", "Landroid/graphics/drawable/Drawable;", "getTitleForSavedVpa", "vpaBankAccountDetail", "getUpiTitleFirstLine", "getUpiTitleSecondLine", "getSavedVpaAccountSubtitle", "getUpiBalanceText", SFConstants.UPI_LITE_BALANCE, "getBalanceTextColor", "getUpiSubPaymentType", "gaPaymentMethod", "getUpiInstrumentCount", "countUPIPayOption", "Lnet/one97/paytm/nativesdk/common/model/MerchantPayOption;", "isNumericVPADisabled", "isShowAllLinkedBankAccountsEnabled", "isTpvCashierAccountConstraintActive", ScanNPayPaymentsConstants.BODY, "Lnet/one97/paytm/nativesdk/common/model/Body;", "parsePayerAccountNumbers", "payerAccountNumbers", "hasPayerAccountNumbersConstraint", "shouldShowAllLinkedBankAccountsForTpv", "maskedAccountSuffixMatches", "vpa", "accountNumber", "visibleDigitCountInLastFour", "maskedAccount", "isVpaEligibleForTpv", "isVpaTpvNotApplicable", "isPayOptionUPIBankAccountsNull", "getMerchantDetails", "isSubScriptionMaxAmount", "checkIfAddMoneyVpaExist", "checkIfMerchantPayVpaExist", "isUpiLiteEligible", "convertVpaPojo", "Lnet/one97/paytm/nativesdk/instruments/upipush/pojo/UpiProfileDefaultBank;", "bankAccountDetail", "convertPojoToVpa", "isToShowUpiConsent", SDKConstants.KEY_BANK_CODE, CJRConstants.PASS_ACCT_TYPE, "paymentModeType", "isToShowUpiPayOption", "isToShowUpiOnboardingView", "isToShowUpiNewBankOnBoardingView", "isUpiProfileCreated", "getUPIHealth", "Lnet/one97/paytm/nativesdk/instruments/upipush/model/MetaData;", "getBankHealth", "Lnet/one97/paytm/nativesdk/instruments/upipush/model/BankHealth;", "accountDetail", "isPPBLVpa", "payOptions", "parseUpiProfile", "upiCombinationResponse", "Lnet/one97/paytm/nativesdk/common/model/UpiCombinationResponse;", "parseLiteDetails", "bankDetail", "upiProfile", "Lnet/one97/paytm/nativesdk/instruments/upipush/model/UpiProfile;", "setLiteAndUpiProfile", "lastUsedFilteringRequired", "compareUpiBankAccountsByEligibility", p497q7.SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "b", "getSubModeForORUpi", PayUtility.IS_UPI_CREDIT_LINE, "(Ljava/lang/String;Ljava/lang/Boolean;)Ljava/lang/String;", "getUpiGaPaymethodType", "proceedWithUPIOnboarding", "sendUpiOnBoardingEvent", "sendUpiClDIsabledEvent", "disableReason", "isTPVAccountExist", "isVpaAccountAvailable", "checkForBioAuth", "amount", "buildUpiPaymentOption", "Lnet/one97/paytm/nativesdk/common/model/ApplyPromoRequest$PaymentOption;", "fetchCommonPayJson", "Lorg/json/JSONObject;", "vpaBankDetail", p497q7.SFMiYa.DEEP_LINK_URL, "mPin", "bioAuthCred", "fetchLitePayJson", PayUtility.LRN, SDKConstants.PAYER_VPA, "liteBalance", "arqc", "fetchMandatePayJson", "deeplinkUrl", "getMerchantDetail", "deeplinkUri", "Landroid/net/Uri;", "getExtendInfoForUpi", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "getMandatePayNote", "getNetAmountForCommonPayRequest", "", "getNetAmountForUPIIntent", EMIConstants.PAYMENT_INTENT, "Lnet/one97/paytm/nativesdk/common/model/PaymentIntent;", "isConvFeeAppliedOnUPI", "getDeeplinkInfo", "Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/DeeplinkInfo;", "response", "getUpiCheckStatusBottomSheetErrors", "Landroid/util/Pair;", "Lnet/one97/paytm/nativesdk/paymethods/model/UpiCheckStatusResponse;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpiUtils {
    private static final String TAG = "UpiUtils";
    public static final UpiUtils INSTANCE = new UpiUtils();
    private static String subscriptionMaxAmount = "";
    public static final int $stable = 8;

    private UpiUtils() {
    }

    @JvmStatic
    public static final ApplyPromoRequest.PaymentOption buildUpiPaymentOption(VpaBankAccountDetail vpaDetail) {
        String vpaId;
        ApplyPromoRequest.PaymentOption paymentOption = new ApplyPromoRequest.PaymentOption();
        paymentOption.setTransactionAmount(String.valueOf(PaymentCalcUtils.getDiffAmount()));
        paymentOption.setPayMethod("UPI");
        if (vpaDetail == null || (vpaId = vpaDetail.getVpaId()) == null) {
            vpaId = "";
        }
        paymentOption.setVpa(vpaId);
        paymentOption.setApplySubvention(false);
        paymentOption.setApplyBankOffer(OfferPromoUtils.applyBankOffer());
        return paymentOption;
    }

    private final boolean checkEligibility(List<String> eligibilityList, String eligibilityItem) {
        return (eligibilityList == null || eligibilityItem == null || !eligibilityList.contains(eligibilityItem)) ? false : true;
    }

    @JvmStatic
    public static final String checkForBioAuth(VpaBankAccountDetail vpaDetail, String amount) {
        Limits limits;
        SourceMeta sourceMeta;
        String bioAuthRef = (vpaDetail == null || (sourceMeta = vpaDetail.getSourceMeta()) == null) ? null : sourceMeta.getBioAuthRef();
        Double upiBioAuthMax = (vpaDetail == null || (limits = vpaDetail.getLimits()) == null) ? null : limits.getUpiBioAuthMax();
        if (bioAuthRef == null || DirectPaymentBL.getInstance().isSubsCriptionFlow() || TextUtils.isEmpty(bioAuthRef) || upiBioAuthMax == null || AmountFormatUtils.parseDouble(amount) > upiBioAuthMax.doubleValue()) {
            return null;
        }
        return bioAuthRef;
    }

    @JvmStatic
    public static final boolean checkIfAddMoneyVpaExist() {
        Body body;
        GroupedMerchantPayOption addMoneyPayOption;
        UpiProfile upiProfile;
        ResponseDetails respDetails;
        ProfileData profileDetail;
        CJPayMethodResponse cjPayMethodResponse = DirectPaymentBL.getInstance().getCjPayMethodResponse();
        return ((cjPayMethodResponse == null || (body = cjPayMethodResponse.getBody()) == null || (addMoneyPayOption = body.getAddMoneyPayOption()) == null || (upiProfile = addMoneyPayOption.getUpiProfile()) == null || (respDetails = upiProfile.getRespDetails()) == null || (profileDetail = respDetails.getProfileDetail()) == null) ? null : profileDetail.getBankAccounts()) != null;
    }

    @JvmStatic
    public static final boolean checkIfMerchantPayVpaExist() {
        Body body;
        GroupedMerchantPayOption merchantPayOption;
        UpiProfile upiProfile;
        ResponseDetails respDetails;
        ProfileData profileDetail;
        CJPayMethodResponse cjPayMethodResponse = DirectPaymentBL.getInstance().getCjPayMethodResponse();
        return ((cjPayMethodResponse == null || (body = cjPayMethodResponse.getBody()) == null || (merchantPayOption = body.getMerchantPayOption()) == null || (upiProfile = merchantPayOption.getUpiProfile()) == null || (respDetails = upiProfile.getRespDetails()) == null || (profileDetail = respDetails.getProfileDetail()) == null) ? null : profileDetail.getBankAccounts()) != null;
    }

    private final int compareUpiBankAccountsByEligibility(VpaBankAccountDetail a10, VpaBankAccountDetail b10) {
        if (!a10.getTpvNotApplicable() && b10.getTpvNotApplicable()) {
            return -1;
        }
        if (a10.getTpvNotApplicable() && !b10.getTpvNotApplicable()) {
            return 1;
        }
        if (Intrinsics.areEqual(a10.getPaymentInstrumentStatus(), SDKConstants.UPI_DISABLED) || !Intrinsics.areEqual(b10.getPaymentInstrumentStatus(), SDKConstants.UPI_DISABLED)) {
            return (!Intrinsics.areEqual(a10.getPaymentInstrumentStatus(), SDKConstants.UPI_DISABLED) || Intrinsics.areEqual(b10.getPaymentInstrumentStatus(), SDKConstants.UPI_DISABLED)) ? 0 : 1;
        }
        return -1;
    }

    @JvmStatic
    public static final VpaBankAccountDetail convertPojoToVpa(UpiProfileDefaultBank bankAccountDetail) {
        BankAccountDetails.BankAccount debitBank;
        List<BankAccountDetails.BankAccountCredentials> child;
        VpaBankAccountDetail vpaBankAccountDetail = new VpaBankAccountDetail(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, null, null, null, null, null, IntCompanionObject.MAX_VALUE, null);
        vpaBankAccountDetail.setVpaId(bankAccountDetail != null ? bankAccountDetail.getVirtualAddress() : null);
        if (bankAccountDetail != null && (debitBank = bankAccountDetail.getDebitBank()) != null) {
            vpaBankAccountDetail.setAccountType(debitBank.getAccountType());
            vpaBankAccountDetail.setAccRefId(debitBank.getAccRefId());
            vpaBankAccountDetail.setBank(debitBank.getBankName());
            vpaBankAccountDetail.setBankLogoUrl(debitBank.getbankLogoUrl());
            ArrayList arrayList = new ArrayList();
            BankAccountDetails.CredsAllowed credsAllowed = debitBank.getCredsAllowed();
            if (credsAllowed != null && (child = credsAllowed.getChild()) != null) {
                for (BankAccountDetails.BankAccountCredentials bankAccountCredentials : child) {
                    if (bankAccountCredentials != null) {
                        arrayList.add(new CredsAllowed(bankAccountCredentials.getDLength(), bankAccountCredentials.getCredsAllowedSubType(), bankAccountCredentials.getCredsAllowedType(), bankAccountCredentials.getCredsAllowedDLength(), bankAccountCredentials.getCredsAllowedDType()));
                    }
                }
            }
            vpaBankAccountDetail.setCredsAllowed(arrayList);
            vpaBankAccountDetail.setMaskedAccountNumber(debitBank.getAccount());
            vpaBankAccountDetail.setIfsc(debitBank.getIfsc());
            Object mbeba = debitBank.getMbeba();
            if (mbeba != null) {
                vpaBankAccountDetail.setMpinSet(mbeba.toString());
            }
            vpaBankAccountDetail.setName(debitBank.getCustomerName());
        }
        return vpaBankAccountDetail;
    }

    @JvmStatic
    public static final UpiProfileDefaultBank convertVpaPojo(VpaBankAccountDetail bankAccountDetail) {
        UpiProfileDefaultBank upiProfileDefaultBank = new UpiProfileDefaultBank();
        upiProfileDefaultBank.setVirtualAddress(bankAccountDetail != null ? bankAccountDetail.getVpaId() : null);
        upiProfileDefaultBank.setPspName(bankAccountDetail != null ? bankAccountDetail.getPspName() : null);
        if (bankAccountDetail != null) {
            BankAccountDetails.BankAccount bankAccount = new BankAccountDetails.BankAccount();
            bankAccount.setAccount(bankAccountDetail.getMaskedAccountNumber());
            bankAccount.setBankName(bankAccountDetail.getBank());
            bankAccount.setIfsc(bankAccountDetail.getIfsc());
            bankAccount.setAccountType(bankAccountDetail.getAccountType());
            bankAccount.setAccRefId(bankAccountDetail.getAccRefId());
            bankAccount.setMbeba(bankAccountDetail.getMpinSet());
            String name = bankAccountDetail.getName();
            if (name == null) {
                name = p497q7.SFMiYa.KEY_VALUE_SIGN_UP_STATE;
            }
            bankAccount.setCustomerName(name);
            List<CredsAllowed> credsAllowed = bankAccountDetail.getCredsAllowed();
            if (credsAllowed != null) {
                ArrayList arrayList = new ArrayList();
                for (CredsAllowed credsAllowed2 : credsAllowed) {
                    if (credsAllowed2 != null) {
                        arrayList.add(new BankAccountDetails.BankAccountCredentials(credsAllowed2.getCredsAllowedSubType(), credsAllowed2.getDLength(), credsAllowed2.getCredsAllowedDLength(), credsAllowed2.getCredsAllowedType(), credsAllowed2.getCredsAllowedDType(), credsAllowed2.getCredsAllowedDTypeNotSafe()));
                    }
                }
                bankAccount.setBankCredsAllowed(arrayList);
            }
            upiProfileDefaultBank.setDebitBank(bankAccount);
        }
        return upiProfileDefaultBank;
    }

    @JvmStatic
    public static final String countUPIPayOption(MerchantPayOption payOption) {
        int i10;
        int i11;
        ArrayList<PaymentModes> otherOptions;
        IsDisabled isDisabled;
        UpiProfile upiProfile;
        ResponseDetails respDetails;
        ProfileData profileDetail;
        List<VpaBankAccountDetail> bankAccounts;
        int i12 = 0;
        if (isPayOptionUPIBankAccountsNull(payOption) || payOption == null || (upiProfile = payOption.getUpiProfile()) == null || (respDetails = upiProfile.getRespDetails()) == null || (profileDetail = respDetails.getProfileDetail()) == null || (bankAccounts = profileDetail.getBankAccounts()) == null) {
            i10 = 0;
            i11 = 0;
        } else {
            i10 = 0;
            i11 = 0;
            for (VpaBankAccountDetail vpaBankAccountDetail : bankAccounts) {
                if (isCCUpi(vpaBankAccountDetail)) {
                    i10++;
                } else if (!PaymentModeUtils.isPPBLActiveAsPayMode() || !Objects.equals(vpaBankAccountDetail.getPgBankCode(), "PAYTM")) {
                    i11++;
                }
            }
        }
        GroupedMerchantPayOption groupedMerchantPayOption = payOption instanceof GroupedMerchantPayOption ? (GroupedMerchantPayOption) payOption : null;
        if (groupedMerchantPayOption != null && (otherOptions = groupedMerchantPayOption.getOtherOptions()) != null) {
            for (PaymentModes paymentModes : otherOptions) {
                if (StringsKt.equals(paymentModes.getPaymentMode(), "UPI_LITE", true) && (isDisabled = paymentModes.getIsDisabled()) != null && isDisabled.getStatus()) {
                    i12++;
                }
            }
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(i12);
        sb2.append(i10);
        sb2.append(i11);
        return sb2.toString();
    }

    @JvmStatic
    public static final JSONObject fetchCommonPayJson(Context context, VpaBankAccountDetail vpaBankDetail, String deepLinkUrl, String mPin, String bioAuthCred, String seqNo, boolean isAddNPayConvertConsentChecked) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(vpaBankDetail, "vpaBankDetail");
        Intrinsics.checkNotNullParameter(seqNo, "seqNo");
        try {
            Uri uri = Uri.parse(deepLinkUrl);
            UpiUtils upiUtils = INSTANCE;
            Intrinsics.checkNotNull(uri);
            double netAmountForCommonPayRequest = upiUtils.getNetAmountForCommonPayRequest(uri, vpaBankDetail);
            String queryParameter = uri.getQueryParameter("tr");
            MerchantDetails merchantDetail = getMerchantDetail(uri, isAddNPayConvertConsentChecked);
            JSONObject jSONObject = new JSONObject();
            if (bioAuthCred == null || bioAuthCred.length() <= 0) {
                jSONObject.put("mPin", mPin);
            } else {
                jSONObject.put(SDKConstants.PG_BIO_AUTH_CRED, bioAuthCred);
            }
            jSONObject.put("txnId", seqNo);
            jSONObject.put("data", deepLinkUrl);
            jSONObject.put("riskDeviceId", p497q7.LNd998w.rrOpSI(context));
            jSONObject.put("payerMobileNumber", DeviceInfoUtils.getMobile(context));
            jSONObject.put("payerVa", vpaBankDetail.getVpaId());
            jSONObject.put("payerName", vpaBankDetail.getName());
            jSONObject.put("amount", AmountFormatUtils.priceWithoutComma(netAmountForCommonPayRequest));
            jSONObject.put(CJRQRScanResultModel.KEY_PAYEE_TYPE, "ENTITY");
            jSONObject.put("refId", queryParameter);
            jSONObject.put("txnType", "payPGMerchantRequest");
            jSONObject.put("initiationMode", "00");
            jSONObject.put("payerAccRefId", vpaBankDetail.getAccRefId());
            jSONObject.put(SDKConstants.KEY_MERCHANT_ID, MerchantBL.getMerchantInstance().getMid());
            jSONObject.put("payeeName", merchantDetail.getMerchantName());
            jSONObject.put("payeeVa", merchantDetail.getMerchantVpa());
            jSONObject.put("payeeMcc", merchantDetail.getMcc());
            jSONObject.put("onusMerchant", "true");
            jSONObject.put("channelCode", merchantDetail.getOnus().booleanValue() ? "ONLINE_ONUS_NATIVE" : "ONLINE_3P_NATIVE");
            jSONObject.put("isConvFeeApplied", upiUtils.isConvFeeAppliedOnUPI(uri, netAmountForCommonPayRequest));
            SourceMeta sourceMeta = vpaBankDetail.getSourceMeta();
            jSONObject.put("purpose", sourceMeta != null ? sourceMeta.getPurposeCode() : null);
            jSONObject.put("circleType", vpaBankDetail.getAccountType());
            SourceMeta sourceMeta2 = vpaBankDetail.getSourceMeta();
            jSONObject.put("isPostpaidUser", sourceMeta2 != null ? sourceMeta2.isPostpaidUser() : false);
            return jSONObject;
        } catch (Exception e10) {
            e10.printStackTrace();
            e10.getMessage();
            return null;
        }
    }

    @JvmStatic
    public static final JSONObject fetchLitePayJson(Context context, String lrn, String payerVpa, String deepLinkUrl, String liteBalance, String arqc, String seqNo, MerchantDetails merchantDetails) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(liteBalance, "liteBalance");
        Intrinsics.checkNotNullParameter(merchantDetails, "merchantDetails");
        try {
            Uri uri = Uri.parse(deepLinkUrl);
            String queryParameter = uri.getQueryParameter("tr");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("arqc", arqc);
            jSONObject.put("txnId", seqNo);
            jSONObject.put("payerMobileNo", DeviceInfoUtils.getMobile(context));
            jSONObject.put(SDKConstants.PAYER_VPA, payerVpa);
            jSONObject.put("amount", AmountFormatUtils.priceWithoutComma(AmountFormatUtils.parseDouble(uri.getQueryParameter("am"))));
            jSONObject.put(CJRQRScanResultModel.KEY_PAYEE_TYPE, "ENTITY");
            jSONObject.put("refId", queryParameter);
            jSONObject.put("txnType", "payPGMerchantRequest");
            jSONObject.put("initiationMode", "00");
            jSONObject.put(SDKConstants.KEY_MERCHANT_ID, MerchantBL.getMerchantInstance().getMid());
            jSONObject.put("payMode", "ONLINE");
            jSONObject.put(PayUtility.LRN, lrn);
            jSONObject.put("liteBalance", AmountFormatUtils.priceWithoutComma(AmountFormatUtils.parseDouble(liteBalance)));
            jSONObject.put("merchantOrderId", MerchantBL.getMerchantInstance().getOrderId());
            jSONObject.put("payeeName", merchantDetails.getMerchantName());
            jSONObject.put(SDKConstants.PAYEE_VPA, merchantDetails.getMerchantVpa());
            jSONObject.put("payeeMcc", merchantDetails.getMcc());
            jSONObject.put("onusMerchant", "true");
            jSONObject.put("channelCode", merchantDetails.getOnus().booleanValue() ? "ONLINE_ONUS_NATIVE" : "ONLINE_3P_NATIVE");
            return jSONObject;
        } catch (Exception e10) {
            e10.printStackTrace();
            e10.getMessage();
            return null;
        }
    }

    @JvmStatic
    public static final List<VpaBankAccountDetail> filterVpas(List<VpaBankAccountDetail> vpas) {
        Intrinsics.checkNotNullParameter(vpas, "vpas");
        ArrayList arrayList = new ArrayList();
        for (VpaBankAccountDetail vpaBankAccountDetail : vpas) {
            if (StringsKt.equals("Y", vpaBankAccountDetail.getMpinSet(), true) || DirectPaymentBL.getInstance().getSetPinMtactivityResultLauncher() != null) {
                arrayList.add(vpaBankAccountDetail);
            }
        }
        return arrayList;
    }

    @JvmStatic
    public static final List<VpaBankAccountDetail> filterVpasOrFlow(List<VpaBankAccountDetail> vpas, List<String> disabledUpiSubMode) {
        if (disabledUpiSubMode == null) {
            return vpas == null ? CollectionsKt.emptyList() : vpas;
        }
        if (vpas == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : vpas) {
            VpaBankAccountDetail vpaBankAccountDetail = (VpaBankAccountDetail) obj;
            if (!CollectionsKt.contains(disabledUpiSubMode, getSubModeForORUpi(vpaBankAccountDetail.getAccountType(), vpaBankAccountDetail.isUpiCreditLine()))) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x007e  */
    @JvmStatic
    public static final List<VpaBankAccountDetail> getAllUnFilteredVpas() {
        CJPayMethodResponse cjPayMethodResponse;
        Body body;
        GroupedMerchantPayOption merchantPayOption;
        UpiProfile upiProfile;
        ResponseDetails respDetails;
        ProfileData profileDetail;
        List<VpaBankAccountDetail> bankAccounts;
        Body body2;
        GroupedMerchantPayOption addMoneyPayOption;
        UpiProfile upiProfile2;
        ResponseDetails respDetails2;
        ProfileData profileDetail2;
        try {
            if (PaymentModeUtils.isUpiPushEnabledOnMerchant()) {
                if (StringsKt.equals("ADDANDPAY", DirectPaymentBL.getInstance().getSelectedPaymentMode(), true) && checkIfAddMoneyVpaExist()) {
                    CJPayMethodResponse cjPayMethodResponse2 = DirectPaymentBL.getInstance().getCjPayMethodResponse();
                    if (cjPayMethodResponse2 == null || (body2 = cjPayMethodResponse2.getBody()) == null || (addMoneyPayOption = body2.getAddMoneyPayOption()) == null || (upiProfile2 = addMoneyPayOption.getUpiProfile()) == null || (respDetails2 = upiProfile2.getRespDetails()) == null || (profileDetail2 = respDetails2.getProfileDetail()) == null) {
                        bankAccounts = null;
                    } else {
                        bankAccounts = profileDetail2.getBankAccounts();
                    }
                } else if (!checkIfMerchantPayVpaExist() || (cjPayMethodResponse = DirectPaymentBL.getInstance().getCjPayMethodResponse()) == null || (body = cjPayMethodResponse.getBody()) == null || (merchantPayOption = body.getMerchantPayOption()) == null || (upiProfile = merchantPayOption.getUpiProfile()) == null || (respDetails = upiProfile.getRespDetails()) == null || (profileDetail = respDetails.getProfileDetail()) == null) {
                    bankAccounts = null;
                } else {
                    bankAccounts = profileDetail.getBankAccounts();
                }
                if (bankAccounts != null && !bankAccounts.isEmpty()) {
                    return bankAccounts;
                }
            }
            return null;
        } catch (Exception unused) {
            LogUtility.d(TAG, "Vpas not present");
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x007e  */
    @JvmStatic
    public static final List<VpaBankAccountDetail> getAllVpas() {
        List<VpaBankAccountDetail> bankAccounts;
        CJPayMethodResponse cjPayMethodResponse;
        Body body;
        GroupedMerchantPayOption merchantPayOption;
        UpiProfile upiProfile;
        ResponseDetails respDetails;
        ProfileData profileDetail;
        CJPayMethodResponse cjPayMethodResponse2;
        Body body2;
        GroupedMerchantPayOption addMoneyPayOption;
        UpiProfile upiProfile2;
        ResponseDetails respDetails2;
        ProfileData profileDetail2;
        try {
            if (!PaymentModeUtils.isUpiPushEnabledOnMerchant()) {
                bankAccounts = null;
            } else if (StringsKt.equals("ADDANDPAY", DirectPaymentBL.getInstance().getSelectedPaymentMode(), true)) {
                if (!checkIfAddMoneyVpaExist() || (cjPayMethodResponse2 = DirectPaymentBL.getInstance().getCjPayMethodResponse()) == null || (body2 = cjPayMethodResponse2.getBody()) == null || (addMoneyPayOption = body2.getAddMoneyPayOption()) == null || (upiProfile2 = addMoneyPayOption.getUpiProfile()) == null || (respDetails2 = upiProfile2.getRespDetails()) == null || (profileDetail2 = respDetails2.getProfileDetail()) == null) {
                    bankAccounts = null;
                } else {
                    bankAccounts = profileDetail2.getBankAccounts();
                }
            } else if (!checkIfMerchantPayVpaExist() || (cjPayMethodResponse = DirectPaymentBL.getInstance().getCjPayMethodResponse()) == null || (body = cjPayMethodResponse.getBody()) == null || (merchantPayOption = body.getMerchantPayOption()) == null || (upiProfile = merchantPayOption.getUpiProfile()) == null || (respDetails = upiProfile.getRespDetails()) == null || (profileDetail = respDetails.getProfileDetail()) == null) {
                bankAccounts = null;
            } else {
                bankAccounts = profileDetail.getBankAccounts();
            }
            if (bankAccounts != null && !bankAccounts.isEmpty()) {
                return filterVpas(bankAccounts);
            }
            return null;
        } catch (Exception unused) {
            LogUtility.d(TAG, "Vpas not present");
            return null;
        }
    }

    private final Drawable getApplicationIcon(ApplicationInfo applicationInfo, ResolveInfo resolveInfo, PackageManager packageManager) {
        Drawable drawableLoadIcon;
        if (applicationInfo != null) {
            try {
                drawableLoadIcon = packageManager.getApplicationIcon(resolveInfo.activityInfo.packageName);
            } catch (Exception unused) {
                drawableLoadIcon = resolveInfo.loadIcon(packageManager);
            }
            if (drawableLoadIcon != null) {
                return drawableLoadIcon;
            }
        }
        Drawable drawableLoadIcon2 = resolveInfo.loadIcon(packageManager);
        Intrinsics.checkNotNullExpressionValue(drawableLoadIcon2, "loadIcon(...)");
        return drawableLoadIcon2;
    }

    @JvmStatic
    public static final String getApplicationLabel(ApplicationInfo applicationInfo, ResolveInfo resolveInfo, PackageManager packageManager) {
        String string;
        Intrinsics.checkNotNullParameter(resolveInfo, "resolveInfo");
        Intrinsics.checkNotNullParameter(packageManager, "packageManager");
        return (applicationInfo == null || (string = packageManager.getApplicationLabel(applicationInfo).toString()) == null) ? resolveInfo.loadLabel(packageManager).toString() : string;
    }

    @JvmStatic
    public static final int getBalanceTextColor(Context context, boolean isCCUpi) {
        Intrinsics.checkNotNullParameter(context, "context");
        return isCCUpi ? SafeColors.color(context, Kc.AAnYcst.textNeutralStrong, R.color.pg_text_neutral_strong) : SafeColors.color(context, Kc.AAnYcst.textNeutralMedium, R.color.pg_text_neutral_medium);
    }

    @JvmStatic
    public static final BankHealth getBankHealth(Context context, VpaBankAccountDetail accountDetail) {
        BankHealth bankHealth;
        String string;
        BankHealth bankHealth2;
        String category;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(accountDetail, "accountDetail");
        MetaData uPIHealth = getUPIHealth(context);
        if (Intrinsics.areEqual(accountDetail.isUpiCreditLine(), Boolean.TRUE) && accountDetail.getMccNotAllowed()) {
            bankHealth = new BankHealth("RED", context.getString(R.string.pg_upi_creditline_mcc_not_allowed), null);
        } else if (Intrinsics.areEqual(accountDetail.getPaymentInstrumentStatus(), SDKConstants.UPI_DISABLED)) {
            SourceInfoMessage sourceInfoMessage = accountDetail.getSourceInfoMessage();
            if (sourceInfoMessage == null || (string = sourceInfoMessage.getMessage()) == null) {
                string = context.getString(R.string.pg_upi_disabled_error_message);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            bankHealth = new BankHealth("RED", string, null);
        } else {
            bankHealth = null;
        }
        if (uPIHealth != null && uPIHealth.getNpciHealthCategory() != null) {
            if (StringsKt.equals(uPIHealth.getNpciHealthCategory(), "RED", true)) {
                bankHealth = new BankHealth(uPIHealth.getNpciHealthCategory(), uPIHealth.getNpciHealthMsg(), null);
                if (TextUtils.isEmpty(ExtensionsKt.getSafeString(bankHealth.getDisplayMsgRegional(), bankHealth.getDisplayMsg()))) {
                    bankHealth.setDisplayMsgRegional(context.getString(R.string.pg_upi_health_red_msg));
                }
            } else if (StringsKt.equals(uPIHealth.getNpciHealthCategory(), "YELLOW", true)) {
                BankMetaData bankMetaData = accountDetail.getBankMetaData();
                if (bankMetaData == null || (bankHealth2 = bankMetaData.getBankHealth()) == null || (category = bankHealth2.getCategory()) == null || !StringsKt.equals(category, "RED", true)) {
                    bankHealth = new BankHealth(uPIHealth.getNpciHealthCategory(), uPIHealth.getNpciHealthMsg(), null);
                    if (TextUtils.isEmpty(ExtensionsKt.getSafeString(bankHealth.getDisplayMsgRegional(), bankHealth.getDisplayMsg()))) {
                        bankHealth.setDisplayMsgRegional(context.getString(R.string.pg_upi_health_yellow_msg));
                    }
                } else {
                    BankMetaData bankMetaData2 = accountDetail.getBankMetaData();
                    bankHealth = bankMetaData2 != null ? bankMetaData2.getBankHealth() : null;
                    if (TextUtils.isEmpty(ExtensionsKt.getSafeString(bankHealth != null ? bankHealth.getDisplayMsgRegional() : null, bankHealth != null ? bankHealth.getDisplayMsg() : null)) && bankHealth != null) {
                        bankHealth.setDisplayMsgRegional(context.getString(R.string.pg_bank_health_red_msg));
                    }
                }
            }
        }
        if (bankHealth != null) {
            return bankHealth;
        }
        BankMetaData bankMetaData3 = accountDetail.getBankMetaData();
        BankHealth bankHealth3 = bankMetaData3 != null ? bankMetaData3.getBankHealth() : null;
        if (bankHealth3 != null && TextUtils.isEmpty(ExtensionsKt.getSafeString(bankHealth3.getDisplayMsgRegional(), bankHealth3.getDisplayMsg()))) {
            if (StringsKt.equals(bankHealth3.getCategory(), "RED", true)) {
                bankHealth3.setDisplayMsgRegional(context.getString(R.string.pg_bank_health_red_msg));
                return bankHealth3;
            }
            if (StringsKt.equals(bankHealth3.getCategory(), "YELLOW", true)) {
                bankHealth3.setDisplayMsgRegional(context.getString(R.string.pg_bank_health_yellow_msg));
            }
        }
        return bankHealth3;
    }

    @JvmStatic
    public static final boolean getCcOnUpiAllowed(String availableFlowType) {
        CJPayMethodResponse cjPayMethodResponse = DirectPaymentBL.getInstance().getCjPayMethodResponse();
        if (cjPayMethodResponse == null) {
            return false;
        }
        try {
            Body body = cjPayMethodResponse.getBody();
            if (body != null) {
                Boolean ccOnUPIAllowedForAddNPay = (StringsKt.equals("ADDANDPAY", availableFlowType, true) && DirectPaymentBL.getInstance().isPaytmWalletChecked()) ? body.getCcOnUPIAllowedForAddNPay() : body.getCcOnUPIAllowed();
                if (ccOnUPIAllowedForAddNPay != null) {
                    return ccOnUPIAllowedForAddNPay.booleanValue();
                }
            }
            return false;
        } catch (Exception e10) {
            LogUtility.printStackTrace(TAG, e10);
            return false;
        }
    }

    @JvmStatic
    public static final DeeplinkInfo getDeeplinkInfo(Object response) {
        if (response instanceof DeeplinkInfo) {
            return (DeeplinkInfo) response;
        }
        if (!(response instanceof UpiDeeplinkResponse)) {
            return null;
        }
        UpiDeeplinkResponse upiDeeplinkResponse = (UpiDeeplinkResponse) response;
        return new DeeplinkInfo(upiDeeplinkResponse.getBody().getDeeplink(), upiDeeplinkResponse.getBody().getOrderId(), upiDeeplinkResponse.getBody().getTransId(), upiDeeplinkResponse.getBody().getCashierRequestId());
    }

    @JvmStatic
    public static final HashMap<String, String> getExtendInfoForUpi() {
        HashMap<String, String> map = new HashMap<>();
        map.put("pgMID", MerchantBL.getMerchantInstance().getMid());
        map.put("omsOrderID", MerchantBL.getMerchantInstance().getOrderId());
        map.put("merchantVerified", String.valueOf(MerchantBL.getMerchantInstance().isMerchantVerified()));
        map.put("merchantGenre", MerchantBL.getMerchantInstance().getMerchantType() == SDKConstants.MerchantType.O ? "OFFLINE" : "ONLINE");
        return map;
    }

    @JvmStatic
    public static final String getMandatePayNote(Context context, Uri deeplink) {
        String queryParameter;
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        if (!DirectPaymentBL.getInstance().isSubsCriptionFlow() || (queryParameter = deeplink.getQueryParameter("fam")) == null || context == null) {
            return null;
        }
        return context.getString(R.string.pg_mpin_mandate_pay_note, AmountFormatUtils.priceWithDecimal(AmountFormatUtils.parseDouble(queryParameter)));
    }

    @JvmStatic
    public static final MerchantDetails getMerchantDetail(Uri deeplinkUri, boolean isAddNPayConvertConsentChecked) {
        MerchantDetails merchantDetails;
        if (DirectPaymentBL.getInstance().isWalletChecked() && StringsKt.equals("ADDANDPAY", DirectPaymentBL.getInstance().getPaymentFlowAvailable(), true)) {
            merchantDetails = DirectPaymentBL.getInstance().getAddNPayMerchantDetails();
        } else {
            merchantDetails = (!isAddNPayConvertConsentChecked || DirectPaymentBL.getInstance().getAddNPayMerchantDetails() == null) ? DirectPaymentBL.getInstance().getMerchantDetails() : DirectPaymentBL.getInstance().getAddNPayMerchantDetails();
        }
        if (merchantDetails == null) {
            merchantDetails = new MerchantDetails();
        }
        merchantDetails.setMerchantName(deeplinkUri != null ? deeplinkUri.getQueryParameter("pn") : null);
        merchantDetails.setMerchantVpa(deeplinkUri != null ? deeplinkUri.getQueryParameter("pa") : null);
        merchantDetails.setMcc(deeplinkUri != null ? deeplinkUri.getQueryParameter("mc") : null);
        return merchantDetails;
    }

    private final MerchantDetails getMerchantDetails(boolean isAddNPayConvertConsentChecked) {
        if (DirectPaymentBL.getInstance().isWalletChecked() && StringsKt.equals("ADDANDPAY", DirectPaymentBL.getInstance().getPaymentFlowAvailable(), true)) {
            MerchantDetails addNPayMerchantDetails = DirectPaymentBL.getInstance().getAddNPayMerchantDetails();
            return addNPayMerchantDetails == null ? new MerchantDetails() : addNPayMerchantDetails;
        }
        if (!isAddNPayConvertConsentChecked || DirectPaymentBL.getInstance().getAddNPayMerchantDetails() == null) {
            MerchantDetails merchantDetails = DirectPaymentBL.getInstance().getMerchantDetails();
            return merchantDetails == null ? new MerchantDetails() : merchantDetails;
        }
        MerchantDetails addNPayMerchantDetails2 = DirectPaymentBL.getInstance().getAddNPayMerchantDetails();
        Intrinsics.checkNotNull(addNPayMerchantDetails2);
        return addNPayMerchantDetails2;
    }

    private final double getNetAmountForCommonPayRequest(Uri deeplinkUri, VpaBankAccountDetail vpaDetail) {
        List listSplit$default;
        Object next;
        List listSplit$default2;
        String str;
        double d10 = AmountFormatUtils.parseDouble(deeplinkUri.getQueryParameter("am"));
        if (!Intrinsics.areEqual(vpaDetail.isUpiCreditLine(), Boolean.TRUE) && !Intrinsics.areEqual("CREDIT", vpaDetail.getAccountType())) {
            return d10;
        }
        String queryParameter = deeplinkUri.getQueryParameter("split");
        Double doubleOrNull = null;
        if (queryParameter != null && (listSplit$default = StringsKt.split$default((CharSequence) queryParameter, new String[]{"|"}, false, 0, 6, (Object) null)) != null) {
            Iterator it2 = listSplit$default.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!StringsKt.contains$default((CharSequence) next, (CharSequence) "CCONFEE", false, 2, (Object) null));
            String str2 = (String) next;
            if (str2 != null && (listSplit$default2 = StringsKt.split$default((CharSequence) str2, new String[]{p497q7.SFMiYa.COLON}, false, 0, 6, (Object) null)) != null) {
                if (listSplit$default2.size() != 2 || StringsKt.isBlank((CharSequence) listSplit$default2.get(1))) {
                    listSplit$default2 = null;
                }
                if (listSplit$default2 != null && (str = (String) listSplit$default2.get(1)) != null) {
                    doubleOrNull = StringsKt.toDoubleOrNull(str);
                }
            }
        }
        return doubleOrNull != null ? d10 + doubleOrNull.doubleValue() : d10;
    }

    @JvmStatic
    public static final String getNetAmountForUPIIntent(Uri deeplinkUri, PaymentIntent paymentIntent) {
        List listSplit$default;
        Object next;
        List listSplit$default2;
        String str;
        Intrinsics.checkNotNullParameter(deeplinkUri, "deeplinkUri");
        Intrinsics.checkNotNullParameter(paymentIntent, "paymentIntent");
        String queryParameter = deeplinkUri.getQueryParameter("am");
        Double doubleOrNull = null;
        if (queryParameter == null) {
            return null;
        }
        if (paymentIntent.isUpiCreditLine() || Intrinsics.areEqual("CREDIT", paymentIntent.getAccountType())) {
            String queryParameter2 = deeplinkUri.getQueryParameter("split");
            if (queryParameter2 != null && (listSplit$default = StringsKt.split$default((CharSequence) queryParameter2, new String[]{"|"}, false, 0, 6, (Object) null)) != null) {
                Iterator it2 = listSplit$default.iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (!StringsKt.contains$default((CharSequence) next, (CharSequence) "CCONFEE", false, 2, (Object) null));
                String str2 = (String) next;
                if (str2 != null && (listSplit$default2 = StringsKt.split$default((CharSequence) str2, new String[]{p497q7.SFMiYa.COLON}, false, 0, 6, (Object) null)) != null) {
                    if (listSplit$default2.size() != 2 || StringsKt.isBlank((CharSequence) listSplit$default2.get(1))) {
                        listSplit$default2 = null;
                    }
                    if (listSplit$default2 != null && (str = (String) listSplit$default2.get(1)) != null) {
                        doubleOrNull = StringsKt.toDoubleOrNull(str);
                    }
                }
            }
            Double doubleOrNull2 = StringsKt.toDoubleOrNull(queryParameter);
            if (doubleOrNull2 != null && doubleOrNull != null) {
                return String.valueOf(doubleOrNull2.doubleValue() + doubleOrNull.doubleValue());
            }
        }
        return queryParameter;
    }

    @JvmStatic
    public static final VpaBankAccountDetail getRegisteredVpa(String enteredVpa) {
        List<VpaBankAccountDetail> allVpas = getAllVpas();
        Object obj = null;
        if (allVpas == null || TextUtils.isEmpty(enteredVpa)) {
            return null;
        }
        for (Object obj2 : allVpas) {
            Intrinsics.checkNotNull(enteredVpa);
            if (StringsKt.equals(StringsKt.trim((CharSequence) enteredVpa).toString(), ((VpaBankAccountDetail) obj2).getVpaId(), true)) {
                obj = obj2;
                break;
            }
        }
        return (VpaBankAccountDetail) obj;
    }

    @JvmStatic
    public static final String getSavedVpaAccountSubtitle(Context context, VpaBankAccountDetail vpaDetail) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(vpaDetail, "vpaDetail");
        String accountType = vpaDetail.getAccountType();
        String string = accountType != null ? StringsKt.trim((CharSequence) accountType).toString() : null;
        List listSplit$default = StringsKt.split$default((CharSequence) (string == null ? "" : string), new String[]{" "}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listSplit$default) {
            if (!StringsKt.isBlank((String) obj)) {
                arrayList.add(obj);
            }
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(arrayList, " ", null, null, 0, null, new Function1() { // from class: net.one97.paytm.nativesdk.Utils.LksRT6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return UpiUtils.getSavedVpaAccountSubtitle$lambda$17((String) obj2);
            }
        }, 30, null);
        String maskedAccountNumber = vpaDetail.getMaskedAccountNumber();
        String strTakeLast = maskedAccountNumber != null ? StringsKt.takeLast(maskedAccountNumber, 4) : null;
        if (strTakeLast == null) {
            strTakeLast = "";
        }
        if (StringsKt.isBlank(strJoinToString$default) && StringsKt.isBlank(strTakeLast)) {
            return "";
        }
        String string2 = context.getString(R.string.pg_saved_vpa_account_type_number, strJoinToString$default, strTakeLast);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        return string2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence getSavedVpaAccountSubtitle$lambda$17(String word) {
        Intrinsics.checkNotNullParameter(word, "word");
        String lowerCase = word.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (lowerCase.length() <= 0) {
            return lowerCase;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append((Object) CharsKt.titlecase(lowerCase.charAt(0)));
        String strSubstring = lowerCase.substring(1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        sb2.append(strSubstring);
        return sb2.toString();
    }

    private final int getSortingIndexForPackage(String packageName, Map<String, Integer> upiAppsOrderMap) {
        if (StringsKt.contains$default((CharSequence) packageName, (CharSequence) "net.one97.paytm", false, 2, (Object) null)) {
            return IntCompanionObject.MAX_VALUE;
        }
        if (StringsKt.contains$default((CharSequence) packageName, (CharSequence) "in.org.npci", false, 2, (Object) null) && MerchantBL.getMerchantInstance().getPromoteBhimFlag()) {
            return 2147483646;
        }
        if (upiAppsOrderMap != null && !upiAppsOrderMap.isEmpty()) {
            for (Map.Entry<String, Integer> entry : upiAppsOrderMap.entrySet()) {
                String key = entry.getKey();
                int iIntValue = entry.getValue().intValue();
                if (StringsKt.contains$default((CharSequence) packageName, (CharSequence) key, false, 2, (Object) null)) {
                    return iIntValue;
                }
            }
        }
        return 0;
    }

    @JvmStatic
    public static final String getSubModeForORUpi(String accountType, Boolean isUpiCreditLine) {
        if (Intrinsics.areEqual(accountType, "CREDIT")) {
            return "UPI_CC";
        }
        if (Intrinsics.areEqual(accountType, SDKConstants.UPI_LITE_ACCOUNT_TYPE)) {
            return "UPI_LITE";
        }
        if (Intrinsics.areEqual(isUpiCreditLine, Boolean.TRUE)) {
            return SDKConstants.UPI_CREDITLINE;
        }
        return Intrinsics.areEqual(accountType, SDKConstants.SAVINGS) ? SDKConstants.UPI_SAVINGS : accountType;
    }

    public static /* synthetic */ String getSubModeForORUpi$default(String str, Boolean bool, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        if ((i10 & 2) != 0) {
            bool = null;
        }
        return getSubModeForORUpi(str, bool);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0077  */
    @JvmStatic
    public static final String getTitleForSavedVpa(Context context, VpaBankAccountDetail vpaBankAccountDetail) {
        String strTakeLast;
        String str;
        String strTakeLast2;
        String strTakeLast3;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(vpaBankAccountDetail, "vpaBankAccountDetail");
        String str2 = "";
        if (isCCUpi(vpaBankAccountDetail)) {
            int i10 = R.string.pg_saved_vpa_credit_card_title;
            String safeString = ExtensionsKt.getSafeString(vpaBankAccountDetail.getBankRegional(), vpaBankAccountDetail.getBank());
            String maskedAccountNumber = vpaBankAccountDetail.getMaskedAccountNumber();
            if (maskedAccountNumber != null && (strTakeLast3 = StringsKt.takeLast(maskedAccountNumber, 2)) != null) {
                str2 = strTakeLast3;
            }
            String string = context.getString(i10, safeString, str2);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        if (!Intrinsics.areEqual(vpaBankAccountDetail.isUpiCreditLine(), Boolean.TRUE)) {
            int i11 = R.string.pg_saved_vpa_title;
            String safeString2 = ExtensionsKt.getSafeString(vpaBankAccountDetail.getBankRegional(), vpaBankAccountDetail.getBank());
            String maskedAccountNumber2 = vpaBankAccountDetail.getMaskedAccountNumber();
            if (maskedAccountNumber2 != null && (strTakeLast = StringsKt.takeLast(maskedAccountNumber2, 4)) != null) {
                str2 = strTakeLast;
            }
            String string2 = context.getString(i11, safeString2, str2);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        }
        if (vpaBankAccountDetail.getBankRegional() != null) {
            String bankRegional = vpaBankAccountDetail.getBankRegional();
            Intrinsics.checkNotNull(bankRegional);
            if (StringsKt.contains$default((CharSequence) bankRegional, (CharSequence) SDKConstants.CREDIT_LINE, false, 2, (Object) null)) {
                str = "";
            } else {
                str = vpaBankAccountDetail.getBankRegional() + " Credit Line";
            }
        } else {
            str = "";
        }
        int i12 = R.string.pg_saved_vpa_title;
        String safeString3 = ExtensionsKt.getSafeString(str, vpaBankAccountDetail.getBank());
        String maskedAccountNumber3 = vpaBankAccountDetail.getMaskedAccountNumber();
        if (maskedAccountNumber3 != null && (strTakeLast2 = StringsKt.takeLast(maskedAccountNumber3, 4)) != null) {
            str2 = strTakeLast2;
        }
        String string3 = context.getString(i12, safeString3, str2);
        Intrinsics.checkNotNull(string3);
        return string3;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003e  */
    @JvmStatic
    public static final MetaData getUPIHealth(Context context) {
        Body body;
        GroupedMerchantPayOption merchantPayOption;
        UpiProfile upiProfile;
        ResponseDetails respDetails;
        MetaData metaDetails;
        Body body2;
        GroupedMerchantPayOption addMoneyPayOption;
        UpiProfile upiProfile2;
        ResponseDetails respDetails2;
        Intrinsics.checkNotNullParameter(context, "context");
        if (StringsKt.equals("ADDANDPAY", DirectPaymentBL.getInstance().getSelectedPaymentMode(), true)) {
            CJPayMethodResponse cjPayMethodResponse = DirectPaymentBL.getInstance().getCjPayMethodResponse();
            if (cjPayMethodResponse == null || (body2 = cjPayMethodResponse.getBody()) == null || (addMoneyPayOption = body2.getAddMoneyPayOption()) == null || (upiProfile2 = addMoneyPayOption.getUpiProfile()) == null || (respDetails2 = upiProfile2.getRespDetails()) == null) {
                metaDetails = null;
            } else {
                metaDetails = respDetails2.getMetaDetails();
            }
        } else {
            CJPayMethodResponse cjPayMethodResponse2 = DirectPaymentBL.getInstance().getCjPayMethodResponse();
            if (cjPayMethodResponse2 == null || (body = cjPayMethodResponse2.getBody()) == null || (merchantPayOption = body.getMerchantPayOption()) == null || (upiProfile = merchantPayOption.getUpiProfile()) == null || (respDetails = upiProfile.getRespDetails()) == null) {
                metaDetails = null;
            } else {
                metaDetails = respDetails.getMetaDetails();
            }
        }
        if (TextUtils.isEmpty(metaDetails != null ? metaDetails.getNpciHealthMsg() : null)) {
            if (!StringsKt.equals(metaDetails != null ? metaDetails.getNpciHealthCategory() : null, "RED", true)) {
                if (StringsKt.equals(metaDetails != null ? metaDetails.getNpciHealthCategory() : null, "YELLOW", true) && metaDetails != null) {
                    metaDetails.setNpciHealthMsg(context.getString(R.string.pg_upi_health_yellow_msg));
                }
            } else if (metaDetails != null) {
                metaDetails.setNpciHealthMsg(context.getString(R.string.pg_upi_health_red_msg));
                return metaDetails;
            }
        }
        return metaDetails;
    }

    @JvmStatic
    public static final List<UpiOptionsModel> getUpiAppsInstalled(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            String string = ((!DirectPaymentBL.getInstance().isSubsCriptionFlow() || StringsKt.equals("ADDANDPAY", DirectPaymentBL.getInstance().getSelectedPaymentMode(), true)) ? new Uri.Builder().scheme("upi").authority("pay").build() : new Uri.Builder().scheme("upi").authority("mandate").build()).toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return getUpiAppsInstalled(context, string);
        } catch (Exception e10) {
            LogUtility.printStackTrace(TAG, e10);
            return CollectionsKt.emptyList();
        }
    }

    @JvmStatic
    public static final String getUpiBalanceText(Context context, boolean isCCUpi, String balance) {
        if (context == null || balance == null) {
            return "";
        }
        if (isCCUpi) {
            String string = context.getString(R.string.pg_nativesdk_available_limit, balance);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        String string2 = context.getString(R.string.pg_nativesdk_balance, balance);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        return string2;
    }

    @JvmStatic
    public static final String getUpiEvent(String payOption) {
        MerchantPayOption merchantPayMethod;
        String upiEvent;
        String upiEvent2;
        Intrinsics.checkNotNullParameter(payOption, "payOption");
        try {
            if (!StringsKt.equals(payOption, "ADD_MONEY", true)) {
                return (!StringsKt.equals(payOption, "MERCHANT", true) || (merchantPayMethod = DirectPaymentBL.getInstance().getMerchantPayMethod()) == null || (upiEvent = getUpiEvent(merchantPayMethod)) == null) ? "-1" : upiEvent;
            }
            MerchantPayOption addMoneyPayMethod = DirectPaymentBL.getInstance().getAddMoneyPayMethod();
            return (addMoneyPayMethod == null || (upiEvent2 = getUpiEvent(addMoneyPayMethod)) == null) ? "-1" : upiEvent2;
        } catch (Exception unused) {
        }
    }

    @JvmStatic
    public static final String getUpiGaPaymethodType(VpaBankAccountDetail vpaDetail) {
        SourceMeta sourceMeta;
        if (isCCUpi(vpaDetail)) {
            return SDKConstants.GA_KEY_UPI_CC;
        }
        if (Intrinsics.areEqual(vpaDetail != null ? vpaDetail.getPaymentMode() : null, SDKConstants.KEY_UPI_CIRCLE)) {
            return SDKConstants.GA_KEY_UPI_CIRCLE;
        }
        if (vpaDetail == null || (sourceMeta = vpaDetail.getSourceMeta()) == null || !sourceMeta.isPostpaidUser()) {
            return vpaDetail != null ? Intrinsics.areEqual(vpaDetail.isUpiCreditLine(), Boolean.TRUE) : false ? SDKConstants.GA_KEY_UPI_CL : SDKConstants.GA_KEY_UPI;
        }
        return SDKConstants.GA_KEY_UPI_POSTPAID;
    }

    @JvmStatic
    public static final String getUpiInstrumentCount() {
        return PaymentCalcUtils.getFlowTypeWallet().equals("ADDANDPAY") ? countUPIPayOption(DirectPaymentBL.getInstance().getAddMoneyPayMethod()) : countUPIPayOption(DirectPaymentBL.getInstance().getMerchantPayMethod());
    }

    @JvmStatic
    public static final String getUpiSequenceNo() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String strReplace$default = StringsKt.replace$default(string, Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER, "", false, 4, (Object) null);
        int length = strReplace$default.length();
        if (length < 32) {
            int i10 = 32 - length;
            int i11 = 1;
            if (1 <= i10) {
                while (true) {
                    strReplace$default = strReplace$default + ((char) (i11 + 97));
                    if (i11 == i10) {
                        break;
                    }
                    i11++;
                }
            }
        } else {
            strReplace$default = strReplace$default.substring(0, 32);
            Intrinsics.checkNotNullExpressionValue(strReplace$default, "substring(...)");
        }
        return "PTM" + strReplace$default;
    }

    @JvmStatic
    public static final String getUpiSubPaymentType(String gaPaymentMethod) {
        Intrinsics.checkNotNullParameter(gaPaymentMethod, "gaPaymentMethod");
        if (StringsKt.equals(gaPaymentMethod, SDKConstants.GA_KEY_UPI, true)) {
            return SDKConstants.GA_KEY_UPI_SAVINGS;
        }
        if (StringsKt.equals(gaPaymentMethod, SDKConstants.GA_KEY_UPI_CC, true)) {
            return SDKConstants.GA_KEY_UPI_CC_1;
        }
        return StringsKt.equals(gaPaymentMethod, SDKConstants.GA_KEY_UPI_WALLET, true) ? "upi_lite" : gaPaymentMethod;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0076  */
    @JvmStatic
    public static final String getUpiTitleFirstLine(Context context, VpaBankAccountDetail vpaDetail) {
        String str;
        String strTakeLast;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(vpaDetail, "vpaDetail");
        String str2 = "";
        if (isCCUpi(vpaDetail)) {
            int i10 = R.string.pg_saved_vpa_credit_card_title;
            String safeString = ExtensionsKt.getSafeString(vpaDetail.getBankRegional(), vpaDetail.getBank());
            String maskedAccountNumber = vpaDetail.getMaskedAccountNumber();
            if (maskedAccountNumber != null && (strTakeLast = StringsKt.takeLast(maskedAccountNumber, 2)) != null) {
                str2 = strTakeLast;
            }
            String string = context.getString(i10, safeString, str2);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        if (!Intrinsics.areEqual(vpaDetail.isUpiCreditLine(), Boolean.TRUE)) {
            String safeString2 = ExtensionsKt.getSafeString(vpaDetail.getBankRegional(), vpaDetail.getBank());
            return safeString2 == null ? "" : safeString2;
        }
        if (vpaDetail.getBankRegional() != null) {
            String bankRegional = vpaDetail.getBankRegional();
            Intrinsics.checkNotNull(bankRegional);
            if (StringsKt.contains$default((CharSequence) bankRegional, (CharSequence) SDKConstants.CREDIT_LINE, false, 2, (Object) null)) {
                str = "";
            } else {
                str = vpaDetail.getBankRegional() + " Credit Line";
            }
        } else {
            str = "";
        }
        String safeString3 = ExtensionsKt.getSafeString(str, vpaDetail.getBank());
        return safeString3 == null ? "" : safeString3;
    }

    @JvmStatic
    public static final String getUpiTitleSecondLine(Context context, VpaBankAccountDetail vpaDetail) {
        String strTakeLast;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(vpaDetail, "vpaDetail");
        String str = "";
        if (isCCUpi(vpaDetail)) {
            return "";
        }
        int i10 = R.string.pg_saved_vpa_masked_account_number;
        String maskedAccountNumber = vpaDetail.getMaskedAccountNumber();
        if (maskedAccountNumber != null && (strTakeLast = StringsKt.takeLast(maskedAccountNumber, 4)) != null) {
            str = strTakeLast;
        }
        String string = context.getString(i10, str);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    private final boolean hasPayerAccountNumbersConstraint(String payerAccountNumbers) {
        List<String> payerAccountNumbers2 = parsePayerAccountNumbers(payerAccountNumbers);
        if ((payerAccountNumbers2 instanceof Collection) && payerAccountNumbers2.isEmpty()) {
            return false;
        }
        Iterator<T> it2 = payerAccountNumbers2.iterator();
        while (it2.hasNext()) {
            if (INSTANCE.visibleDigitCountInLastFour((String) it2.next()) > 0) {
                return true;
            }
        }
        return false;
    }

    @JvmStatic
    public static final boolean isAllowed(String eligibilityItem) {
        Body body;
        CJPayMethodResponse cjPayMethodResponse = DirectPaymentBL.getInstance().getCjPayMethodResponse();
        if (cjPayMethodResponse == null || (body = cjPayMethodResponse.getBody()) == null) {
            return false;
        }
        if ((DirectPaymentBL.getInstance().isPaytmWalletChecked() && body.getUpiSubTypeMerchantEligibilityAddnPay() == null) || body.getUpiSubTypeMerchantEligibility() == null) {
            return true;
        }
        UpiUtils upiUtils = INSTANCE;
        return upiUtils.checkEligibility(body.getUpiSubTypeMerchantEligibilityAddnPay(), eligibilityItem) || upiUtils.checkEligibility(body.getUpiSubTypeMerchantEligibility(), eligibilityItem);
    }

    @JvmStatic
    public static final boolean isCCUpi(VpaBankAccountDetail vpaDetails) {
        String accountType;
        if (vpaDetails == null || (accountType = vpaDetails.getAccountType()) == null) {
            accountType = "";
        }
        return StringsKt.equals("CREDIT", accountType, true);
    }

    @JvmStatic
    public static final boolean isNumericVPADisabled() {
        HashMap<String, String> merchantStaticConfigInfo = MerchantBL.getMerchantInstance().getMerchantStaticConfigInfo();
        boolean z10 = merchantStaticConfigInfo != null && merchantStaticConfigInfo.containsKey(SDKConstants.KEY_DISABLE_UPI_COLLECT_NUMERIC_ID) && StringsKt.equals("Y", merchantStaticConfigInfo.get(SDKConstants.KEY_DISABLE_UPI_COLLECT_NUMERIC_ID), true);
        if (z10 || !DirectPaymentBL.getInstance().isSubsCriptionFlow()) {
            return z10;
        }
        return merchantStaticConfigInfo == null || !merchantStaticConfigInfo.containsKey(SDKConstants.KEY_UI_SUBS_VPA_VALIDATE_VIA_NUMERICID) || StringsKt.equals(SDKConstants.FALSE, merchantStaticConfigInfo.get(SDKConstants.KEY_UI_SUBS_VPA_VALIDATE_VIA_NUMERICID), true);
    }

    @JvmStatic
    public static final boolean isPPBBankUpiAvailable() {
        List<VpaBankAccountDetail> allUnFilteredVpas;
        if (!DirectPaymentBL.getInstance().isPPBUpiFlag() || (allUnFilteredVpas = getAllUnFilteredVpas()) == null) {
            return false;
        }
        try {
            List<VpaBankAccountDetail> list = allUnFilteredVpas;
            if ((list instanceof Collection) && list.isEmpty()) {
                return false;
            }
            for (VpaBankAccountDetail vpaBankAccountDetail : list) {
                String bank = vpaBankAccountDetail.getBank();
                if (bank != null && StringsKt.contains$default((CharSequence) bank, (CharSequence) "Paytm", false, 2, (Object) null) && StringsKt.equals("Y", vpaBankAccountDetail.getMpinSet(), true)) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    @JvmStatic
    public static final boolean isPPBLVpa(VpaBankAccountDetail vpaDetail) {
        Intrinsics.checkNotNullParameter(vpaDetail, "vpaDetail");
        return StringsKt.equals("Paytm Payments Bank", vpaDetail.getBank(), true);
    }

    @JvmStatic
    public static final boolean isPayOptionUPIBankAccountsNull(MerchantPayOption payOption) {
        UpiProfile upiProfile;
        ResponseDetails respDetails;
        ProfileData profileDetail;
        List<VpaBankAccountDetail> bankAccounts;
        ResponseDetails respDetails2;
        ProfileData profileDetail2;
        ResponseDetails respDetails3;
        if (payOption != null && payOption.getUpiProfile() != null) {
            UpiProfile upiProfile2 = payOption.getUpiProfile();
            List<VpaBankAccountDetail> bankAccounts2 = null;
            if ((upiProfile2 != null ? upiProfile2.getRespDetails() : null) != null) {
                UpiProfile upiProfile3 = payOption.getUpiProfile();
                if (((upiProfile3 == null || (respDetails3 = upiProfile3.getRespDetails()) == null) ? null : respDetails3.getProfileDetail()) != null) {
                    UpiProfile upiProfile4 = payOption.getUpiProfile();
                    if (upiProfile4 != null && (respDetails2 = upiProfile4.getRespDetails()) != null && (profileDetail2 = respDetails2.getProfileDetail()) != null) {
                        bankAccounts2 = profileDetail2.getBankAccounts();
                    }
                    if (bankAccounts2 != null && (upiProfile = payOption.getUpiProfile()) != null && (respDetails = upiProfile.getRespDetails()) != null && (profileDetail = respDetails.getProfileDetail()) != null && (bankAccounts = profileDetail.getBankAccounts()) != null && (!bankAccounts.isEmpty())) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    @JvmStatic
    public static final boolean isShowAllLinkedBankAccountsEnabled() {
        HashMap<String, String> merchantStaticConfigInfo = MerchantBL.getMerchantInstance().getMerchantStaticConfigInfo();
        if (merchantStaticConfigInfo == null || !merchantStaticConfigInfo.containsKey(SDKConstants.KEY_NATIVE_CHECKOUT_SHOW_ALL_LINKED_BANK_ACCOUNTS)) {
            return false;
        }
        String str = merchantStaticConfigInfo.get(SDKConstants.KEY_NATIVE_CHECKOUT_SHOW_ALL_LINKED_BANK_ACCOUNTS);
        return StringsKt.equals("true", str, true) || StringsKt.equals("Y", str, true);
    }

    private final boolean isSubScriptionMaxAmount() {
        Body body;
        SubscriptionDetailsInfo subscriptionDetailsInfo;
        CJPayMethodResponse cjPayMethodResponse = DirectPaymentBL.getInstance().getCjPayMethodResponse();
        if (cjPayMethodResponse == null || (body = cjPayMethodResponse.getBody()) == null || (subscriptionDetailsInfo = body.getSubscriptionDetailsInfo()) == null || TextUtils.isEmpty(subscriptionDetailsInfo.getSubsMaxAmount())) {
            return false;
        }
        String subsMaxAmount = subscriptionDetailsInfo.getSubsMaxAmount();
        if (subsMaxAmount == null) {
            subsMaxAmount = "";
        }
        subscriptionMaxAmount = subsMaxAmount;
        return true;
    }

    @JvmStatic
    public static final boolean isTPVAccountExist(boolean isVpaAccountAvailable) {
        CJPayMethodResponse cjPayMethodResponse;
        Body body;
        String payerAccountNumbers;
        Body body2;
        String cashierAccountNumber;
        if (!isVpaAccountAvailable) {
            return false;
        }
        CJPayMethodResponse cjPayMethodResponse2 = DirectPaymentBL.getInstance().getCjPayMethodResponse();
        return ((cjPayMethodResponse2 == null || (body2 = cjPayMethodResponse2.getBody()) == null || (cashierAccountNumber = body2.getCashierAccountNumber()) == null || !(StringsKt.isBlank(cashierAccountNumber) ^ true)) && ((cjPayMethodResponse = DirectPaymentBL.getInstance().getCjPayMethodResponse()) == null || (body = cjPayMethodResponse.getBody()) == null || (payerAccountNumbers = body.getPayerAccountNumbers()) == null || !(StringsKt.isBlank(payerAccountNumbers) ^ true))) ? false : true;
    }

    @JvmStatic
    public static final boolean isToShowUpiConsent(String str) {
        return isToShowUpiConsent$default(str, null, null, 6, null);
    }

    public static /* synthetic */ boolean isToShowUpiConsent$default(String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = SDKConstants.SAVINGS;
        }
        if ((i10 & 4) != 0) {
            str3 = "DEBIT_CARD";
        }
        return isToShowUpiConsent(str, str2, str3);
    }

    @JvmStatic
    public static final boolean isToShowUpiNewBankOnBoardingView() {
        Body body;
        GroupedMerchantPayOption merchantPayOption;
        UpiProfile upiProfile;
        Body body2;
        GroupedMerchantPayOption merchantPayOption2;
        UpiProfile upiProfile2;
        Body body3;
        GroupedMerchantPayOption addMoneyPayOption;
        UpiProfile upiProfile3;
        Body body4;
        GroupedMerchantPayOption addMoneyPayOption2;
        UpiProfile upiProfile4;
        if (PaymentModeUtils.isUpiPushEnabled() && (DirectPaymentBL.getInstance().getUpiOnBoardingActivityResultLauncher() != null || PromoHelper.INSTANCE.getInstance().getOrFlowUpiOnboardingResultListener() != null)) {
            if (StringsKt.equals("ADDANDPAY", DirectPaymentBL.getInstance().getSelectedPaymentMode(), true)) {
                CJPayMethodResponse cjPayMethodResponse = DirectPaymentBL.getInstance().getCjPayMethodResponse();
                if ((cjPayMethodResponse == null || (body4 = cjPayMethodResponse.getBody()) == null || (addMoneyPayOption2 = body4.getAddMoneyPayOption()) == null || (upiProfile4 = addMoneyPayOption2.getUpiProfile()) == null) ? false : Intrinsics.areEqual(upiProfile4.getUpiOnboarding(), Boolean.FALSE)) {
                    CJPayMethodResponse cjPayMethodResponse2 = DirectPaymentBL.getInstance().getCjPayMethodResponse();
                    if ((cjPayMethodResponse2 == null || (body3 = cjPayMethodResponse2.getBody()) == null || (addMoneyPayOption = body3.getAddMoneyPayOption()) == null || (upiProfile3 = addMoneyPayOption.getUpiProfile()) == null) ? false : Intrinsics.areEqual(upiProfile3.getOnboardNewUPIBankAcct(), Boolean.TRUE)) {
                        return true;
                    }
                }
                return false;
            }
            CJPayMethodResponse cjPayMethodResponse3 = DirectPaymentBL.getInstance().getCjPayMethodResponse();
            if ((cjPayMethodResponse3 == null || (body2 = cjPayMethodResponse3.getBody()) == null || (merchantPayOption2 = body2.getMerchantPayOption()) == null || (upiProfile2 = merchantPayOption2.getUpiProfile()) == null) ? false : Intrinsics.areEqual(upiProfile2.getUpiOnboarding(), Boolean.FALSE)) {
                CJPayMethodResponse cjPayMethodResponse4 = DirectPaymentBL.getInstance().getCjPayMethodResponse();
                if ((cjPayMethodResponse4 == null || (body = cjPayMethodResponse4.getBody()) == null || (merchantPayOption = body.getMerchantPayOption()) == null || (upiProfile = merchantPayOption.getUpiProfile()) == null) ? false : Intrinsics.areEqual(upiProfile.getOnboardNewUPIBankAcct(), Boolean.TRUE)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0055  */
    @JvmStatic
    public static final boolean isToShowUpiOnboardingView() {
        Body body;
        GroupedMerchantPayOption merchantPayOption;
        UpiProfile upiProfile;
        boolean zAreEqual;
        Body body2;
        GroupedMerchantPayOption addMoneyPayOption;
        UpiProfile upiProfile2;
        if (PaymentModeUtils.isUpiPushEnabled() && (DirectPaymentBL.getInstance().getUpiOnBoardingActivityResultLauncher() != null || PromoHelper.INSTANCE.getInstance().getOrFlowUpiOnboardingResultListener() != null)) {
            if (StringsKt.equals("ADDANDPAY", DirectPaymentBL.getInstance().getSelectedPaymentMode(), true)) {
                CJPayMethodResponse cjPayMethodResponse = DirectPaymentBL.getInstance().getCjPayMethodResponse();
                if (cjPayMethodResponse == null || (body2 = cjPayMethodResponse.getBody()) == null || (addMoneyPayOption = body2.getAddMoneyPayOption()) == null || (upiProfile2 = addMoneyPayOption.getUpiProfile()) == null) {
                    zAreEqual = false;
                } else {
                    zAreEqual = Intrinsics.areEqual(upiProfile2.getUpiOnboarding(), Boolean.TRUE);
                }
            } else {
                CJPayMethodResponse cjPayMethodResponse2 = DirectPaymentBL.getInstance().getCjPayMethodResponse();
                if (cjPayMethodResponse2 == null || (body = cjPayMethodResponse2.getBody()) == null || (merchantPayOption = body.getMerchantPayOption()) == null || (upiProfile = merchantPayOption.getUpiProfile()) == null) {
                    zAreEqual = false;
                } else {
                    zAreEqual = Intrinsics.areEqual(upiProfile.getUpiOnboarding(), Boolean.TRUE);
                }
            }
            if (zAreEqual) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0049  */
    @JvmStatic
    public static final VpaBankAccountDetail isToShowUpiPayOption(String bankCode, Context context) {
        Body body;
        GroupedMerchantPayOption merchantPayOption;
        UpiProfile upiProfile;
        ResponseDetails respDetails;
        ProfileData profileDetail;
        List<VpaBankAccountDetail> bankAccounts;
        VpaBankAccountDetail vpaBankAccountDetail;
        String category;
        Body body2;
        GroupedMerchantPayOption addMoneyPayOption;
        UpiProfile upiProfile2;
        ResponseDetails respDetails2;
        ProfileData profileDetail2;
        Intrinsics.checkNotNullParameter(bankCode, "bankCode");
        Intrinsics.checkNotNullParameter(context, "context");
        if (StringsKt.equals("ADDANDPAY", DirectPaymentBL.getInstance().getSelectedPaymentMode(), true)) {
            CJPayMethodResponse cjPayMethodResponse = DirectPaymentBL.getInstance().getCjPayMethodResponse();
            if (cjPayMethodResponse == null || (body2 = cjPayMethodResponse.getBody()) == null || (addMoneyPayOption = body2.getAddMoneyPayOption()) == null || (upiProfile2 = addMoneyPayOption.getUpiProfile()) == null || (respDetails2 = upiProfile2.getRespDetails()) == null || (profileDetail2 = respDetails2.getProfileDetail()) == null) {
                bankAccounts = null;
            } else {
                bankAccounts = profileDetail2.getBankAccounts();
            }
        } else {
            CJPayMethodResponse cjPayMethodResponse2 = DirectPaymentBL.getInstance().getCjPayMethodResponse();
            if (cjPayMethodResponse2 == null || (body = cjPayMethodResponse2.getBody()) == null || (merchantPayOption = body.getMerchantPayOption()) == null || (upiProfile = merchantPayOption.getUpiProfile()) == null || (respDetails = upiProfile.getRespDetails()) == null || (profileDetail = respDetails.getProfileDetail()) == null) {
                bankAccounts = null;
            } else {
                bankAccounts = profileDetail.getBankAccounts();
            }
        }
        if (bankAccounts != null) {
            vpaBankAccountDetail = null;
            for (VpaBankAccountDetail vpaBankAccountDetail2 : bankAccounts) {
                if (StringsKt.equals(bankCode, vpaBankAccountDetail2.getPgBankCode(), true)) {
                    vpaBankAccountDetail = vpaBankAccountDetail2;
                }
            }
        } else {
            vpaBankAccountDetail = null;
        }
        if (vpaBankAccountDetail == null) {
            return null;
        }
        BankHealth bankHealth = getBankHealth(context, vpaBankAccountDetail);
        if (bankHealth != null && (category = bankHealth.getCategory()) != null && StringsKt.equals(category, "RED", true)) {
            return null;
        }
        if (!(MerchantBL.getMerchantInstance().getMerchantStaticConfigInfo().containsKey(SDKConstants.KEY_DISABLE_UPI_ENCOURAGEMENT) && Intrinsics.areEqual(MerchantBL.getMerchantInstance().getMerchantStaticConfigInfo().get(SDKConstants.KEY_DISABLE_UPI_ENCOURAGEMENT), "Y")) && StringsKt.equals(vpaBankAccountDetail.getMpinSet(), "Y", true)) {
            return vpaBankAccountDetail;
        }
        return null;
    }

    @JvmStatic
    public static final boolean isTpvCashierAccountConstraintActive(Body body) {
        if (body == null) {
            return false;
        }
        if (INSTANCE.hasPayerAccountNumbersConstraint(body.getPayerAccountNumbers())) {
            return true;
        }
        if (!TextUtils.isEmpty(body.getCashierAccountNumber())) {
            String cashierAccountNumber = body.getCashierAccountNumber();
            if ((cashierAccountNumber != null ? cashierAccountNumber.length() : 0) >= 4) {
                return true;
            }
        }
        return false;
    }

    @JvmStatic
    public static final boolean isUPIMpinSet(VpaBankAccountDetail vpas) {
        return StringsKt.equals("Y", vpas != null ? vpas.getMpinSet() : null, true);
    }

    @JvmStatic
    public static final boolean isUpiLiteEligible() {
        Body body;
        CJPayMethodResponse cjPayMethodResponse = DirectPaymentBL.getInstance().getCjPayMethodResponse();
        if (cjPayMethodResponse == null || (body = cjPayMethodResponse.getBody()) == null) {
            return false;
        }
        return body.isUpiLiteEligible();
    }

    @JvmStatic
    public static final boolean isUpiProfileCreated() {
        Body body;
        GroupedMerchantPayOption merchantPayOption;
        UpiProfile upiProfile;
        CJPayMethodResponse cjPayMethodResponse = DirectPaymentBL.getInstance().getCjPayMethodResponse();
        return !((cjPayMethodResponse == null || (body = cjPayMethodResponse.getBody()) == null || (merchantPayOption = body.getMerchantPayOption()) == null || (upiProfile = merchantPayOption.getUpiProfile()) == null) ? false : Intrinsics.areEqual(upiProfile.getUpiOnboarding(), Boolean.TRUE));
    }

    @JvmStatic
    public static final boolean isVpaEligibleForTpv(VpaBankAccountDetail vpa, Body body) {
        Intrinsics.checkNotNullParameter(vpa, "vpa");
        Intrinsics.checkNotNullParameter(body, "body");
        UpiUtils upiUtils = INSTANCE;
        List<String> payerAccountNumbers = upiUtils.parsePayerAccountNumbers(body.getPayerAccountNumbers());
        if (!upiUtils.hasPayerAccountNumbersConstraint(body.getPayerAccountNumbers())) {
            if (!TextUtils.isEmpty(body.getCashierAccountNumber())) {
                String cashierAccountNumber = body.getCashierAccountNumber();
                if ((cashierAccountNumber != null ? cashierAccountNumber.length() : 0) >= 4) {
                    String cashierAccountNumber2 = body.getCashierAccountNumber();
                    Intrinsics.checkNotNull(cashierAccountNumber2);
                    return maskedAccountSuffixMatches(vpa, cashierAccountNumber2);
                }
            }
            return true;
        }
        List<String> list = payerAccountNumbers;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it2 = list.iterator();
        while (it2.hasNext()) {
            if (maskedAccountSuffixMatches(vpa, (String) it2.next())) {
                return true;
            }
        }
        return false;
    }

    @JvmStatic
    public static final boolean isVpaTpvNotApplicable(VpaBankAccountDetail vpa) {
        return vpa != null && vpa.getTpvNotApplicable();
    }

    @JvmStatic
    public static final boolean maskedAccountSuffixMatches(VpaBankAccountDetail vpa, String accountNumber) {
        Intrinsics.checkNotNullParameter(vpa, "vpa");
        Intrinsics.checkNotNullParameter(accountNumber, "accountNumber");
        String maskedAccountNumber = vpa.getMaskedAccountNumber();
        if (maskedAccountNumber == null || accountNumber.length() == 0) {
            return false;
        }
        UpiUtils upiUtils = INSTANCE;
        int iVisibleDigitCountInLastFour = upiUtils.visibleDigitCountInLastFour(maskedAccountNumber);
        int iVisibleDigitCountInLastFour2 = upiUtils.visibleDigitCountInLastFour(accountNumber);
        if (iVisibleDigitCountInLastFour == 0 || iVisibleDigitCountInLastFour != iVisibleDigitCountInLastFour2) {
            return false;
        }
        return StringsKt.equals(StringsKt.takeLast(maskedAccountNumber, iVisibleDigitCountInLastFour), StringsKt.takeLast(accountNumber, iVisibleDigitCountInLastFour2), true);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0054  */
    @JvmStatic
    public static final void parseLiteDetails(VpaBankAccountDetail bankDetail, UpiProfile upiProfile) {
        List arrayList;
        Intrinsics.checkNotNullParameter(bankDetail, "bankDetail");
        Intrinsics.checkNotNullParameter(upiProfile, "upiProfile");
        List<CredsAllowed> credsAllowed = bankDetail.getCredsAllowed();
        if (credsAllowed != null) {
            ArrayList arrayList2 = new ArrayList();
            for (CredsAllowed credsAllowed2 : credsAllowed) {
                net.one97.paytm.nativesdk.instruments.upi_wallet.model.CredsAllowed credsAllowed3 = credsAllowed2 != null ? new net.one97.paytm.nativesdk.instruments.upi_wallet.model.CredsAllowed(credsAllowed2.getDLength(), credsAllowed2.getCredsAllowedSubType(), credsAllowed2.getCredsAllowedType(), credsAllowed2.getCredsAllowedDLength(), credsAllowed2.getCredsAllowedDType()) : null;
                if (credsAllowed3 != null) {
                    arrayList2.add(credsAllowed3);
                }
            }
            arrayList = CollectionsKt.toMutableList((Collection) arrayList2);
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
        } else {
            arrayList = new ArrayList();
        }
        List list = arrayList;
        SourceMeta sourceMeta = bankDetail.getSourceMeta();
        String lrn = sourceMeta != null ? sourceMeta.getLrn() : null;
        String accRefId = bankDetail.getAccRefId();
        Double perTxnLimit = bankDetail.getPerTxnLimit();
        String string = perTxnLimit != null ? perTxnLimit.toString() : null;
        String bankLogoUrl = bankDetail.getBankLogoUrl();
        SourceDetails sourceDetails = bankDetail.getSourceDetails();
        upiProfile.setLrnDetails(new LRNDetail(lrn, accRefId, null, string, list, bankLogoUrl, sourceDetails != null ? sourceDetails.getTitle() : null, null, bankDetail.getVpaId(), bankDetail));
    }

    private final List<String> parsePayerAccountNumbers(String payerAccountNumbers) {
        if (payerAccountNumbers == null || StringsKt.isBlank(payerAccountNumbers)) {
            return CollectionsKt.emptyList();
        }
        List listSplit$default = StringsKt.split$default((CharSequence) payerAccountNumbers, new String[]{"|"}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
        Iterator it2 = listSplit$default.iterator();
        while (it2.hasNext()) {
            arrayList.add(StringsKt.trim((CharSequence) it2.next()).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    @JvmStatic
    public static final void parseUpiProfile(UpiCombinationResponse upiCombinationResponse) {
        String str;
        SourceMeta sourceMeta;
        SourceMeta sourceMeta2;
        HashSet<String> notAllowedMCC;
        HashSet<String> allowedMCC;
        SourceMeta sourceMeta3;
        HashSet<String> allowedMCC2;
        TransactionMatrixValue transactionMatrixValue;
        ExtendedInfo extendedInfo;
        TransactionMatrixValue transactionMatrixValue2;
        TransactionMatrixValue transactionMatrixValue3;
        Limits limits;
        SourceInfoMessage sourceInfoMessage;
        if (upiCombinationResponse != null) {
            Boolean bool = Boolean.FALSE;
            UpiProfile upiProfile = new UpiProfile(null, bool, bool, null, null, null, 32, null);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            Objects.toString(upiCombinationResponse.getSourcePaymentInstrumentList());
            List<VpaBankAccountDetail> sourcePaymentInstrumentList = upiCombinationResponse.getSourcePaymentInstrumentList();
            int i10 = 0;
            if (sourcePaymentInstrumentList != null) {
                String message = "";
                int i11 = 0;
                for (VpaBankAccountDetail vpaBankAccountDetail : sourcePaymentInstrumentList) {
                    SenderInfo senderInfo = upiCombinationResponse.getSenderInfo();
                    vpaBankAccountDetail.setName(senderInfo != null ? senderInfo.getName() : null);
                    SourceMeta sourceMeta4 = vpaBankAccountDetail.getSourceMeta();
                    vpaBankAccountDetail.setUpiCreditLine(sourceMeta4 != null ? Boolean.valueOf(sourceMeta4.isUpiCreditLine()) : null);
                    if (Intrinsics.areEqual(vpaBankAccountDetail.getPaymentInstrumentStatus(), SDKConstants.UPI_DISABLED)) {
                        i11++;
                        if (message.length() == 0 && ((sourceInfoMessage = vpaBankAccountDetail.getSourceInfoMessage()) == null || (message = sourceInfoMessage.getMessage()) == null)) {
                            message = "";
                        }
                    }
                    HashMap<String, List<TransactionMatrixValue>> transactionMatrix = upiCombinationResponse.getTransactionMatrix();
                    List<TransactionMatrixValue> list = transactionMatrix != null ? transactionMatrix.get(vpaBankAccountDetail.getSourcePaymentIdentifier()) : null;
                    vpaBankAccountDetail.setPerTxnLimit((list == null || (transactionMatrixValue3 = list.get(0)) == null || (limits = transactionMatrixValue3.getLimits()) == null) ? null : limits.getUpiMaxLimit());
                    vpaBankAccountDetail.setLimits((list == null || (transactionMatrixValue2 = list.get(0)) == null) ? null : transactionMatrixValue2.getLimits());
                    vpaBankAccountDetail.setBin((list == null || (transactionMatrixValue = list.get(0)) == null || (extendedInfo = transactionMatrixValue.getExtendedInfo()) == null) ? null : extendedInfo.getBin());
                    if (Intrinsics.areEqual(vpaBankAccountDetail.getAccountType(), SDKConstants.UPI_LITE_ACCOUNT_TYPE)) {
                        if (MerchantBL.getMerchantInstance().isUpiLiteEligible()) {
                            parseLiteDetails(vpaBankAccountDetail, upiProfile);
                        }
                    } else if (Intrinsics.areEqual(vpaBankAccountDetail.getPaymentType(), "UPI_NEW_BANK_ACCOUNT_ADDITION")) {
                        upiProfile.setOnboardNewUPIBankAcct(Boolean.TRUE);
                    } else if (Intrinsics.areEqual(vpaBankAccountDetail.getPaymentType(), "UPI_ONBOARDING")) {
                        upiProfile.setUpiOnboarding(Boolean.TRUE);
                    } else if (Intrinsics.areEqual(vpaBankAccountDetail.getPaymentMode(), SDKConstants.KEY_UPI_CIRCLE)) {
                        arrayList2.add(vpaBankAccountDetail);
                    } else if (Intrinsics.areEqual(vpaBankAccountDetail.isUpiCreditLine(), Boolean.TRUE)) {
                        String mcc = MerchantBL.getMerchantInstance().getMcc();
                        if (mcc == null) {
                            UpiUtils upiUtils = INSTANCE;
                            vpaBankAccountDetail.setMccNotAllowed(true);
                            vpaBankAccountDetail.setPaymentInstrumentStatus(SDKConstants.UPI_DISABLED);
                            upiUtils.sendUpiClDIsabledEvent("Merchant MCC Not received", vpaBankAccountDetail);
                        } else if (DirectPaymentBL.getInstance().isToCreateOrderPaytmSdk() && (((sourceMeta = vpaBankAccountDetail.getSourceMeta()) != null && (allowedMCC = sourceMeta.getAllowedMCC()) != null && (!allowedMCC.isEmpty()) && ((sourceMeta3 = vpaBankAccountDetail.getSourceMeta()) == null || (allowedMCC2 = sourceMeta3.getAllowedMCC()) == null || !allowedMCC2.contains(mcc))) || ((sourceMeta2 = vpaBankAccountDetail.getSourceMeta()) != null && (notAllowedMCC = sourceMeta2.getNotAllowedMCC()) != null && notAllowedMCC.contains(mcc)))) {
                            vpaBankAccountDetail.setMccNotAllowed(true);
                            vpaBankAccountDetail.setPaymentInstrumentStatus(SDKConstants.UPI_DISABLED);
                            INSTANCE.sendUpiClDIsabledEvent("Merchant MCC Not Supported", vpaBankAccountDetail);
                        }
                        arrayList.add(vpaBankAccountDetail);
                    } else {
                        arrayList.add(vpaBankAccountDetail);
                    }
                }
                i10 = i11;
                str = message;
            } else {
                str = "";
            }
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", "combination_UPI_profile_fetch", "Y", "", String.valueOf(i10), str, null, MerchantBL.getMerchantInstance().getMid(), DirectPaymentBL.getInstance().isSubsCriptionFlow() ? SDKConstants.GA_FLOWTYPE_SUBSCRIPTION : SDKConstants.GA_FLOWTYPE_ONE_TIME));
            if (arrayList.size() > 1) {
                CollectionsKt.sortWith(arrayList, new Comparator() { // from class: net.one97.paytm.nativesdk.Utils.UpiUtils$parseUpiProfile$lambda$45$$inlined$sortBy$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t10, T t11) {
                        return ComparisonsKt.compareValues(((VpaBankAccountDetail) t10).getPriority(), ((VpaBankAccountDetail) t11).getPriority());
                    }
                });
            }
            upiProfile.setRespDetails(new ResponseDetails(new ProfileData(arrayList), null));
            upiProfile.setCircleDetails(arrayList2);
            arrayList2.toString();
            DirectPaymentBL.getInstance().setUpiProfile(upiProfile);
        }
    }

    @JvmStatic
    public static final void proceedWithUPIOnboarding(Context context, String type) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(type, "type");
        UpiPushCallbackListener upiCallBackListener = PaytmSDK.getUpiCallBackListener();
        if (upiCallBackListener != null) {
            INSTANCE.sendUpiOnBoardingEvent(type);
            new PGUpiEventFluxSubscriberImpl(new UpiUtils$proceedWithUPIOnboarding$1$upiIntentEventListener$1(context)).subscribe();
            upiCallBackListener.startUpiOnBoarding(context, type);
        }
    }

    private final void sendUpiClDIsabledEvent(String disableReason, VpaBankAccountDetail vpaDetail) {
        String accountType;
        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", "upi_cl_disabled", (vpaDetail == null || (accountType = vpaDetail.getAccountType()) == null || !StringsKt.contains$default((CharSequence) accountType, (CharSequence) "CREDITLINE", false, 2, (Object) null)) ? "Interest Bearing" : "Non-Interest Bearing", disableReason, MerchantBL.getMerchantInstance().getMcc(), vpaDetail != null ? vpaDetail.getBank() : null, "", MerchantBL.getMerchantInstance().getMid(), DirectPaymentBL.getInstance().isSubsCriptionFlow() ? SDKConstants.GA_FLOWTYPE_SUBSCRIPTION : SDKConstants.GA_FLOWTYPE_ONE_TIME));
    }

    private final void sendUpiOnBoardingEvent(String type) {
        String str;
        String str2 = MerchantBL.getMerchantInstance().isOffus() ? SDKConstants.GA_OFFUS : SDKConstants.GA_ONUS;
        boolean zIsUpiProfileCreated = isUpiProfileCreated();
        String str3 = SDKConstants.GA_UPI_CC_ONBOARDING;
        if (zIsUpiProfileCreated) {
            str = MerchantBL.getMerchantInstance().isOffus() ? SDKConstants.ALL_IN_ONE_SDK : "payment_gateway";
            String orderId = MerchantBL.getMerchantInstance().getOrderId();
            String amount = MerchantBL.getMerchantInstance().getAmount();
            String mid = MerchantBL.getMerchantInstance().getMid();
            if (Intrinsics.areEqual(type, "UPI")) {
                str3 = SDKConstants.GA_UPI_ONBOARDING;
            }
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getUPIonboardingEventsParams(str, SDKConstants.UPI_ADD_NEW_ACCOUNT_EXISTING_USER, orderId, amount, mid, str3, "", str2));
            return;
        }
        str = MerchantBL.getMerchantInstance().isOffus() ? SDKConstants.ALL_IN_ONE_SDK : "payment_gateway";
        String orderId2 = MerchantBL.getMerchantInstance().getOrderId();
        String amount2 = MerchantBL.getMerchantInstance().getAmount();
        String mid2 = MerchantBL.getMerchantInstance().getMid();
        if (Intrinsics.areEqual(type, "UPI")) {
            str3 = SDKConstants.GA_UPI_ONBOARDING;
        }
        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getUPIonboardingEventsParams(str, SDKConstants.UPI_ADD_ACCOUNT_AND_PAY, orderId2, amount2, mid2, str3, "", str2));
    }

    @JvmStatic
    public static final void setLiteAndUpiProfile(UpiProfile upiProfile, boolean lastUsedFilteringRequired) {
        ArrayList<PaymentModes> otherOptions;
        ArrayList<PaymentModes> paymentModes;
        ProfileData profileDetail;
        List<VpaBankAccountDetail> bankAccounts;
        List<VpaBankAccountDetail> listSortedWith;
        if (upiProfile != null) {
            CJPayMethodResponse cjPayMethodResponse = DirectPaymentBL.getInstance().getCjPayMethodResponse();
            if ((cjPayMethodResponse != null ? cjPayMethodResponse.getBody() : null) == null) {
                return;
            }
            CJPayMethodResponse cjPayMethodResponse2 = DirectPaymentBL.getInstance().getCjPayMethodResponse();
            Intrinsics.checkNotNull(cjPayMethodResponse2);
            Body body = cjPayMethodResponse2.getBody();
            Intrinsics.checkNotNull(body);
            GroupedMerchantPayOption merchantPayOption = body.getMerchantPayOption();
            GroupedMerchantPayOption groupedMerchantPayOption = body.getGroupedMerchantPayOption();
            ResponseDetails respDetails = upiProfile.getRespDetails();
            if (respDetails != null && (profileDetail = respDetails.getProfileDetail()) != null && (bankAccounts = profileDetail.getBankAccounts()) != null) {
                if (shouldShowAllLinkedBankAccountsForTpv()) {
                    for (VpaBankAccountDetail vpaBankAccountDetail : bankAccounts) {
                        vpaBankAccountDetail.setTpvNotApplicable(!isVpaEligibleForTpv(vpaBankAccountDetail, body));
                    }
                } else {
                    UpiUtils upiUtils = INSTANCE;
                    if (upiUtils.hasPayerAccountNumbersConstraint(body.getPayerAccountNumbers()) && !GTMLoader.getBoolean(SDKConstants.KEY_TPV_CASHIER_ACCOUNT_FILTERING_DISABLED, false)) {
                        List<String> payerAccountNumbers = upiUtils.parsePayerAccountNumbers(body.getPayerAccountNumbers());
                        ArrayList arrayList = new ArrayList();
                        for (String str : payerAccountNumbers) {
                            for (VpaBankAccountDetail vpaBankAccountDetail2 : bankAccounts) {
                                if (maskedAccountSuffixMatches(vpaBankAccountDetail2, str)) {
                                    arrayList.add(vpaBankAccountDetail2);
                                }
                            }
                        }
                        ResponseDetails respDetails2 = upiProfile.getRespDetails();
                        Intrinsics.checkNotNull(respDetails2);
                        ProfileData profileDetail2 = respDetails2.getProfileDetail();
                        Intrinsics.checkNotNull(profileDetail2);
                        profileDetail2.setBankAccounts(arrayList);
                    } else if (!TextUtils.isEmpty(body.getCashierAccountNumber())) {
                        String cashierAccountNumber = body.getCashierAccountNumber();
                        Intrinsics.checkNotNull(cashierAccountNumber);
                        if (cashierAccountNumber.length() >= 4 && !GTMLoader.getBoolean(SDKConstants.KEY_TPV_CASHIER_ACCOUNT_FILTERING_DISABLED, false)) {
                            ArrayList arrayList2 = new ArrayList();
                            for (Object obj : bankAccounts) {
                                String cashierAccountNumber2 = body.getCashierAccountNumber();
                                Intrinsics.checkNotNull(cashierAccountNumber2);
                                if (maskedAccountSuffixMatches((VpaBankAccountDetail) obj, cashierAccountNumber2)) {
                                    arrayList2.add(obj);
                                }
                            }
                            ResponseDetails respDetails3 = upiProfile.getRespDetails();
                            Intrinsics.checkNotNull(respDetails3);
                            ProfileData profileDetail3 = respDetails3.getProfileDetail();
                            Intrinsics.checkNotNull(profileDetail3);
                            profileDetail3.setBankAccounts(arrayList2);
                        }
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                ResponseDetails respDetails4 = upiProfile.getRespDetails();
                Intrinsics.checkNotNull(respDetails4);
                ProfileData profileDetail4 = respDetails4.getProfileDetail();
                Intrinsics.checkNotNull(profileDetail4);
                List<VpaBankAccountDetail> bankAccounts2 = profileDetail4.getBankAccounts();
                Intrinsics.checkNotNull(bankAccounts2);
                for (VpaBankAccountDetail vpaBankAccountDetail3 : bankAccounts2) {
                    if (!Intrinsics.areEqual(vpaBankAccountDetail3.getAccountType(), "CREDIT")) {
                        SourceMeta sourceMeta = vpaBankAccountDetail3.getSourceMeta();
                        if (sourceMeta == null || !sourceMeta.isUpiCreditLine()) {
                            arrayList3.add(vpaBankAccountDetail3);
                        } else if (isAllowed(SDKConstants.UPI_CREDITLINE)) {
                            arrayList3.add(vpaBankAccountDetail3);
                        } else {
                            String accountType = vpaBankAccountDetail3.getAccountType();
                            if (accountType == null || !StringsKt.contains$default((CharSequence) accountType, (CharSequence) "CREDITLINE", false, 2, (Object) null)) {
                                arrayList3.add(vpaBankAccountDetail3);
                                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", "upi_cl_displayed", "Interest Bearing", "", MerchantBL.getMerchantInstance().getMcc(), "", "", MerchantBL.getMerchantInstance().getMid(), DirectPaymentBL.getInstance().isSubsCriptionFlow() ? SDKConstants.GA_FLOWTYPE_SUBSCRIPTION : SDKConstants.GA_FLOWTYPE_ONE_TIME));
                            }
                        }
                    } else if (getCcOnUpiAllowed(DirectPaymentBL.getInstance().getPaymentFlowAvailable())) {
                        arrayList3.add(vpaBankAccountDetail3);
                    }
                }
                ResponseDetails respDetails5 = upiProfile.getRespDetails();
                Intrinsics.checkNotNull(respDetails5);
                ProfileData profileDetail5 = respDetails5.getProfileDetail();
                Intrinsics.checkNotNull(profileDetail5);
                if (GTMLoader.getBoolean(SDKConstants.KEY_USE_LAST_USED_UPI_FILTER, true) && lastUsedFilteringRequired) {
                    final LastUsedUpi lastUsedUpi = LastUpiTxnHelper.INSTANCE.getLastUsedUpi();
                    final Function2 function2 = new Function2() { // from class: net.one97.paytm.nativesdk.Utils.JmXmcSi
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return Integer.valueOf(UpiUtils.setLiteAndUpiProfile$lambda$57$lambda$53(lastUsedUpi, (VpaBankAccountDetail) obj2, (VpaBankAccountDetail) obj3));
                        }
                    };
                    listSortedWith = CollectionsKt.sortedWith(arrayList3, new Comparator() { // from class: net.one97.paytm.nativesdk.Utils.Jg4Z0Io9
                        @Override // java.util.Comparator
                        public final int compare(Object obj2, Object obj3) {
                            return UpiUtils.setLiteAndUpiProfile$lambda$57$lambda$54(function2, obj2, obj3);
                        }
                    });
                } else {
                    final Function2 function3 = new Function2() { // from class: net.one97.paytm.nativesdk.Utils.XR9Xco
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return Integer.valueOf(UpiUtils.setLiteAndUpiProfile$lambda$57$lambda$55((VpaBankAccountDetail) obj2, (VpaBankAccountDetail) obj3));
                        }
                    };
                    listSortedWith = CollectionsKt.sortedWith(arrayList3, new Comparator() { // from class: net.one97.paytm.nativesdk.Utils.H8UuVVi
                        @Override // java.util.Comparator
                        public final int compare(Object obj2, Object obj3) {
                            return UpiUtils.setLiteAndUpiProfile$lambda$57$lambda$56(function3, obj2, obj3);
                        }
                    });
                }
                profileDetail5.setBankAccounts(listSortedWith);
            }
            if (merchantPayOption != null) {
                merchantPayOption.setUpiProfile(upiProfile);
            }
            if (groupedMerchantPayOption != null) {
                groupedMerchantPayOption.setUpiProfile(upiProfile);
            }
            LRNDetail lrnDetails = upiProfile.getLrnDetails();
            if (lrnDetails != null) {
                PaymentModes paymentModes2 = new PaymentModes();
                paymentModes2.setPaymentMode("UPI_LITE");
                paymentModes2.setLrnDetails(lrnDetails);
                paymentModes2.setDisplayName(lrnDetails.getTitle());
                if (merchantPayOption != null && (paymentModes = merchantPayOption.getPaymentModes()) != null) {
                    paymentModes.add(paymentModes2);
                }
                if (groupedMerchantPayOption == null || (otherOptions = groupedMerchantPayOption.getOtherOptions()) == null) {
                    return;
                }
                otherOptions.add(paymentModes2);
            }
        }
    }

    public static /* synthetic */ void setLiteAndUpiProfile$default(UpiProfile upiProfile, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        setLiteAndUpiProfile(upiProfile, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int setLiteAndUpiProfile$lambda$57$lambda$53(LastUsedUpi lastUsedUpi, VpaBankAccountDetail vpaBankAccountDetail, VpaBankAccountDetail vpaBankAccountDetail2) {
        LastUpiTxnHelper lastUpiTxnHelper = LastUpiTxnHelper.INSTANCE;
        if (lastUpiTxnHelper.checkIfLastUsedUpi(lastUsedUpi, vpaBankAccountDetail)) {
            return -1;
        }
        if (lastUpiTxnHelper.checkIfLastUsedUpi(lastUsedUpi, vpaBankAccountDetail2)) {
            return 1;
        }
        UpiUtils upiUtils = INSTANCE;
        Intrinsics.checkNotNull(vpaBankAccountDetail);
        Intrinsics.checkNotNull(vpaBankAccountDetail2);
        return upiUtils.compareUpiBankAccountsByEligibility(vpaBankAccountDetail, vpaBankAccountDetail2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int setLiteAndUpiProfile$lambda$57$lambda$54(Function2 function2, Object obj, Object obj2) {
        return ((Number) function2.invoke(obj, obj2)).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int setLiteAndUpiProfile$lambda$57$lambda$55(VpaBankAccountDetail vpaBankAccountDetail, VpaBankAccountDetail vpaBankAccountDetail2) {
        UpiUtils upiUtils = INSTANCE;
        Intrinsics.checkNotNull(vpaBankAccountDetail);
        Intrinsics.checkNotNull(vpaBankAccountDetail2);
        return upiUtils.compareUpiBankAccountsByEligibility(vpaBankAccountDetail, vpaBankAccountDetail2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int setLiteAndUpiProfile$lambda$57$lambda$56(Function2 function2, Object obj, Object obj2) {
        return ((Number) function2.invoke(obj, obj2)).intValue();
    }

    @JvmStatic
    public static final void setUpiMPin(Context context, VpaBankAccountDetail vpaDetail) {
        String accRefId;
        Intrinsics.checkNotNullParameter(context, "context");
        UpiPushCallbackListener upiCallBackListener = PaytmSDK.getUpiCallBackListener();
        if (upiCallBackListener != null) {
            Activity activity = (Activity) context;
            if (vpaDetail == null || (accRefId = vpaDetail.getAccRefId()) == null) {
                accRefId = "";
            }
            upiCallBackListener.setUpiPin(activity, accRefId, SDKConstants.REQUEST_CODE_UPI_SET_PIN, "PG");
        }
    }

    @JvmStatic
    public static final List<VpaBankAccountDetail> sortVpas(List<VpaBankAccountDetail> vpaBankAccountDetails) {
        String upiAccountNumber;
        Intrinsics.checkNotNullParameter(vpaBankAccountDetails, "vpaBankAccountDetails");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        String priorityUpiAccount = DirectPaymentBL.getInstance().getPriorityUpiAccount();
        for (VpaBankAccountDetail vpaBankAccountDetail : vpaBankAccountDetails) {
            if (isCCUpi(vpaBankAccountDetail)) {
                if (StringsKt.equals("Y", vpaBankAccountDetail.getMpinSet(), true)) {
                    arrayList2.add(vpaBankAccountDetail);
                } else {
                    arrayList3.add(vpaBankAccountDetail);
                }
            } else if (StringsKt.equals("Y", vpaBankAccountDetail.getMpinSet(), true)) {
                arrayList4.add(vpaBankAccountDetail);
            } else {
                arrayList5.add(vpaBankAccountDetail);
            }
            if (priorityUpiAccount == null || priorityUpiAccount.length() == 0 || (upiAccountNumber = DirectPaymentBL.getInstance().formatUpiAccountNumber(vpaBankAccountDetail.getMaskedAccountNumber())) == null || !StringsKt.equals(upiAccountNumber, priorityUpiAccount, true) || !GTMLoader.getBoolean(SDKConstants.GTM_PG_PRIORITISE_SETTLEMENT_ACCOUNT, false) || !StringsKt.equals("Y", vpaBankAccountDetail.getMpinSet(), true)) {
                arrayList7.add(vpaBankAccountDetail);
            } else {
                arrayList6.add(vpaBankAccountDetail);
            }
        }
        if (!arrayList6.isEmpty()) {
            arrayList.addAll(arrayList6);
            arrayList.addAll(arrayList7);
            return arrayList;
        }
        HashMap<String, String> merchantStaticConfigInfo = MerchantBL.getMerchantInstance().getMerchantStaticConfigInfo();
        if (!merchantStaticConfigInfo.containsKey(SDKConstants.PRIORITISE_UPI_CC_ON_CHECKOUT) || !StringsKt.equals("Y", merchantStaticConfigInfo.get(SDKConstants.PRIORITISE_UPI_CC_ON_CHECKOUT), true)) {
            return arrayList7;
        }
        arrayList.addAll(arrayList2);
        arrayList.addAll(arrayList4);
        arrayList.addAll(arrayList3);
        arrayList.addAll(arrayList5);
        return arrayList;
    }

    @JvmStatic
    public static final void startMTIntentFlow(Context context, String deeplink) {
        Intrinsics.checkNotNullParameter(context, "context");
        UpiPushCallbackListener upiCallBackListener = PaytmSDK.getUpiCallBackListener();
        if (upiCallBackListener != null) {
            upiCallBackListener.openMTUPIIntentFlow(context, deeplink);
        }
    }

    @JvmStatic
    public static final void startUpiPush(Context context, VpaBankAccountDetail vpaDetail, String type, String txnAmount, MerchantDetails merchantDetails, String seqNo, String note, String bioAuthRef) {
        Intrinsics.checkNotNullParameter(merchantDetails, "merchantDetails");
        if (!INSTANCE.isSubScriptionMaxAmount() || StringsKt.equals("ADDANDPAY", DirectPaymentBL.getInstance().getSelectedPaymentMode(), true)) {
            startUpiPush(context, vpaDetail, type, DirectPaymentBL.getInstance().isNeedToAddOneRupee() ? String.valueOf(PaymentCalcUtils.getDiffAmount()) : txnAmount, null, merchantDetails, SDKConstants.KEY_P2M_PAYMENTS, seqNo, null, bioAuthRef);
        } else {
            startUpiPush(context, vpaDetail, type, subscriptionMaxAmount, null, merchantDetails, SDKConstants.KEY_AUTOMATIC_PAYMENT, seqNo, note, bioAuthRef);
        }
    }

    private final int visibleDigitCountInLastFour(String maskedAccount) {
        String strTakeLast = StringsKt.takeLast(maskedAccount, 4);
        int i10 = 0;
        for (int i11 = 0; i11 < strTakeLast.length(); i11++) {
            char cCharAt = strTakeLast.charAt(i11);
            if (cCharAt != 'X' && cCharAt != 'x') {
                i10++;
            }
        }
        return i10;
    }

    public final Pair<String, String> getUpiCheckStatusBottomSheetErrors(UpiCheckStatusResponse response) {
        String str;
        String str2 = "";
        if ((response != null ? response.getBottomSheet() : null) != null) {
            BottomSheet bottomSheet = response.getBottomSheet();
            Intrinsics.checkNotNull(bottomSheet);
            if (bottomSheet.getMessage() != null) {
                BottomSheet bottomSheet2 = response.getBottomSheet();
                Intrinsics.checkNotNull(bottomSheet2);
                Message message = bottomSheet2.getMessage();
                Intrinsics.checkNotNull(message);
                String title = message.getTitle() != null ? message.getTitle() : "";
                List<String> subTitle = message.getSubTitle();
                if (subTitle != null && !subTitle.isEmpty() && (str = subTitle.get(0)) != null) {
                    str2 = str;
                }
                Pair<String, String> pairCreate = Pair.create(title, str2);
                Intrinsics.checkNotNullExpressionValue(pairCreate, "create(...)");
                return pairCreate;
            }
        }
        Pair<String, String> pairCreate2 = Pair.create("", "");
        Intrinsics.checkNotNullExpressionValue(pairCreate2, "create(...)");
        return pairCreate2;
    }

    public final boolean isConvFeeAppliedOnUPI(Uri deeplinkUri, double txnAmount) {
        Intrinsics.checkNotNullParameter(deeplinkUri, "deeplinkUri");
        String queryParameter = deeplinkUri.getQueryParameter("am");
        Double doubleOrNull = queryParameter != null ? StringsKt.toDoubleOrNull(queryParameter) : null;
        return doubleOrNull != null && txnAmount > doubleOrNull.doubleValue();
    }

    @JvmStatic
    public static final JSONObject fetchMandatePayJson(Context context, VpaBankAccountDetail vpaBankDetail, String deeplinkUrl, String mPin, String seqNo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(vpaBankDetail, "vpaBankDetail");
        Intrinsics.checkNotNullParameter(mPin, "mPin");
        Intrinsics.checkNotNullParameter(seqNo, "seqNo");
        try {
            Uri uri = Uri.parse(deeplinkUrl);
            MerchantDetails merchantDetail = getMerchantDetail(uri, false);
            UpiUtils upiUtils = INSTANCE;
            Intrinsics.checkNotNull(uri);
            double netAmountForCommonPayRequest = upiUtils.getNetAmountForCommonPayRequest(uri, vpaBankDetail);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(p524r4.HicDZW.KEY_ACC_REF_ID, vpaBankDetail.getAccRefId());
            jSONObject.put("amount", AmountFormatUtils.priceWithoutComma(netAmountForCommonPayRequest));
            jSONObject.put("data", deeplinkUrl + "&onusMerchant=true");
            jSONObject.put(CJRConstants.APP, "net.one97.paytm");
            jSONObject.put("deviceId", p497q7.LNd998w.rrOpSI(context));
            jSONObject.put("frequencyPattern", uri.getQueryParameter("recur"));
            jSONObject.put("frequencyRule", uri.getQueryParameter("recurvalue"));
            jSONObject.put("frequencyType", uri.getQueryParameter("recurtype"));
            jSONObject.put("initiationMode", uri.getQueryParameter(dmEsJK.AdjogAHArO));
            jSONObject.put("mpin", mPin);
            jSONObject.put("payerVa", vpaBankDetail.getVpaId());
            jSONObject.put(SDKConstants.SEQUENCE_NUMBER, seqNo);
            jSONObject.put("refId", uri.getQueryParameter("tr"));
            jSONObject.put("purpose", uri.getQueryParameter("purpose"));
            jSONObject.put("validityEndDate", uri.getQueryParameter("validityend"));
            jSONObject.put("validityStartDate", uri.getQueryParameter("validitystart"));
            jSONObject.put("amountRule", uri.getQueryParameter("amrule"));
            jSONObject.put("mandateName", uri.getQueryParameter("mn"));
            jSONObject.put("payeeName", uri.getQueryParameter("pn"));
            jSONObject.put("payeeVa", uri.getQueryParameter("pa"));
            jSONObject.put("payeeMcc", uri.getQueryParameter("mc"));
            jSONObject.put("channelCode", merchantDetail.getOnus().booleanValue() ? "ONLINE_ONUS_NATIVE" : "ONLINE_3P_NATIVE");
            return jSONObject;
        } catch (Exception e10) {
            e10.printStackTrace();
            e10.getMessage();
            return null;
        }
    }

    @JvmStatic
    public static final boolean isToShowUpiConsent(String str, String str2) {
        return isToShowUpiConsent$default(str, str2, null, 4, null);
    }

    @JvmStatic
    public static final boolean shouldShowAllLinkedBankAccountsForTpv() {
        CJPayMethodResponse cjPayMethodResponse;
        Body body;
        if (GTMLoader.getBoolean(vCeOCsg.ULPhNIBfJBNJb, false) || !isShowAllLinkedBankAccountsEnabled() || (cjPayMethodResponse = DirectPaymentBL.getInstance().getCjPayMethodResponse()) == null || (body = cjPayMethodResponse.getBody()) == null) {
            return false;
        }
        return isTpvCashierAccountConstraintActive(body);
    }

    @JvmStatic
    public static final boolean isToShowUpiConsent(String bankCode, String accountType, String paymentModeType) {
        Body body;
        GroupedMerchantPayOption merchantPayOption;
        UpiProfile upiProfile;
        ResponseDetails respDetails;
        ProfileData profileDetail;
        Body body2;
        GroupedMerchantPayOption addMoneyPayOption;
        UpiProfile upiProfile2;
        ResponseDetails respDetails2;
        ProfileData profileDetail2;
        if (TextUtils.isEmpty(bankCode)) {
            return false;
        }
        List<VpaBankAccountDetail> bankAccounts = null;
        if (StringsKt.equals("ADDANDPAY", DirectPaymentBL.getInstance().getSelectedPaymentMode(), true)) {
            CJPayMethodResponse cjPayMethodResponse = DirectPaymentBL.getInstance().getCjPayMethodResponse();
            if (cjPayMethodResponse != null && (body2 = cjPayMethodResponse.getBody()) != null && (addMoneyPayOption = body2.getAddMoneyPayOption()) != null && (upiProfile2 = addMoneyPayOption.getUpiProfile()) != null && (respDetails2 = upiProfile2.getRespDetails()) != null && (profileDetail2 = respDetails2.getProfileDetail()) != null) {
                bankAccounts = profileDetail2.getBankAccounts();
            }
        } else {
            CJPayMethodResponse cjPayMethodResponse2 = DirectPaymentBL.getInstance().getCjPayMethodResponse();
            if (cjPayMethodResponse2 != null && (body = cjPayMethodResponse2.getBody()) != null && (merchantPayOption = body.getMerchantPayOption()) != null && (upiProfile = merchantPayOption.getUpiProfile()) != null && (respDetails = upiProfile.getRespDetails()) != null && (profileDetail = respDetails.getProfileDetail()) != null) {
                bankAccounts = profileDetail.getBankAccounts();
            }
        }
        if (bankAccounts == null) {
            return false;
        }
        for (VpaBankAccountDetail vpaBankAccountDetail : bankAccounts) {
            if (!Intrinsics.areEqual(paymentModeType, "DEBIT_CARD")) {
                if (StringsKt.equals(bankCode, vpaBankAccountDetail.getPgBankCode(), true) && Intrinsics.areEqual(vpaBankAccountDetail.getAccountType(), accountType)) {
                    return false;
                }
            } else if (StringsKt.equals(bankCode, vpaBankAccountDetail.getPgBankCode(), true)) {
                return false;
            }
        }
        return true;
    }

    @JvmStatic
    public static final String getUpiEvent(MerchantPayOption payOptions) {
        Integer numValueOf;
        ProfileData profileDetail;
        List<VpaBankAccountDetail> bankAccounts;
        Intrinsics.checkNotNullParameter(payOptions, "payOptions");
        try {
            StringBuilder sb2 = new StringBuilder();
            ResponseDetails respDetails = payOptions.getUpiProfile().getRespDetails();
            if (respDetails == null || (profileDetail = respDetails.getProfileDetail()) == null || (bankAccounts = profileDetail.getBankAccounts()) == null) {
                numValueOf = null;
            } else {
                Iterator<VpaBankAccountDetail> it2 = bankAccounts.iterator();
                int i10 = 0;
                while (true) {
                    if (!it2.hasNext()) {
                        i10 = -1;
                        break;
                    }
                    if (isCCUpi(it2.next())) {
                        break;
                    }
                    i10++;
                }
                numValueOf = Integer.valueOf(i10);
            }
            sb2.append((numValueOf == null || numValueOf.intValue() <= -1) ? "0" : "1");
            sb2.append("0");
            sb2.append("0");
            String string = sb2.toString();
            Intrinsics.checkNotNull(string);
            return string;
        } catch (Exception unused) {
            return "-1";
        }
    }

    @JvmStatic
    public static final void startUpiPush(Context context, VpaBankAccountDetail vpaDetail, String type, String txnAmount, String paymentFlow, boolean isAddNPayConvertConsentChecked) {
        if (DirectPaymentBL.getInstance().isNeedToAddOneRupee()) {
            txnAmount = String.valueOf(PaymentCalcUtils.getDiffAmount());
        }
        startUpiPush(context, vpaDetail, type, txnAmount, paymentFlow, INSTANCE.getMerchantDetails(isAddNPayConvertConsentChecked), SDKConstants.KEY_P2M_PAYMENTS, null, null, null);
    }

    @JvmStatic
    public static final List<UpiOptionsModel> getUpiAppsInstalled(Context context, String deepLink) {
        ApplicationInfo applicationInfo;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
        ArrayList arrayList = new ArrayList();
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(deepLink));
        PackageManager packageManager = context.getPackageManager();
        List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, 0);
        Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities, "queryIntentActivities(...)");
        Map<String, Integer> upiAppsOrderMap = DirectPaymentBL.getUpiAppsOrderMap();
        for (ResolveInfo resolveInfo : listQueryIntentActivities) {
            String str = resolveInfo.activityInfo.packageName;
            try {
                applicationInfo = packageManager.getApplicationInfo(str, 0);
            } catch (Exception unused) {
                applicationInfo = null;
            }
            if (!TextUtils.isEmpty(str)) {
                Intrinsics.checkNotNull(resolveInfo);
                Intrinsics.checkNotNull(packageManager);
                String applicationLabel = getApplicationLabel(applicationInfo, resolveInfo, packageManager);
                UpiUtils upiUtils = INSTANCE;
                UpiOptionsModel upiOptionsModel = new UpiOptionsModel(resolveInfo, applicationLabel, upiUtils.getApplicationIcon(applicationInfo, resolveInfo, packageManager));
                Intrinsics.checkNotNull(str);
                String lowerCase = str.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                upiOptionsModel.setSortingIndex(upiUtils.getSortingIndexForPackage(lowerCase, upiAppsOrderMap));
                arrayList.add(upiOptionsModel);
            }
        }
        if (arrayList.size() > 1) {
            CollectionsKt.sortWith(arrayList, new Comparator() { // from class: net.one97.paytm.nativesdk.Utils.UpiUtils$getUpiAppsInstalled$$inlined$sortByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t10, T t11) {
                    return ComparisonsKt.compareValues(Integer.valueOf(((UpiOptionsModel) t11).getSortingIndex()), Integer.valueOf(((UpiOptionsModel) t10).getSortingIndex()));
                }
            });
        }
        return arrayList;
    }

    @JvmStatic
    public static final void startUpiPush(Context context, VpaBankAccountDetail vpaDetail, String type, String txnAmount, String paymentFlow, MerchantDetails merchantDetails, String upiFlow, String seqNo, String note, String bioAuthRef) {
        HashMap<String, String> upiCollectParam;
        Intrinsics.checkNotNullParameter(merchantDetails, "merchantDetails");
        Intrinsics.checkNotNullParameter(upiFlow, "upiFlow");
        if (context == null || !DeviceInfoUtils.isPaytmApp(context)) {
            return;
        }
        PayUtility.sendOpenMpinEvent();
        String strAddAuthDefaultParams = NetworkUrlUtils.addAuthDefaultParams(context, NativeSdkGtmLoader.getProcessTranscationUrl(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId()));
        Bundle bundle = new Bundle();
        bundle.putString(SDKConstants.WEB_VIEW_URL, strAddAuthDefaultParams);
        bundle.putString("ORDER_ID", MerchantBL.getMerchantInstance().getOrderId());
        bundle.putString(SDKConstants.MID, MerchantBL.getMerchantInstance().getMid());
        bundle.putBoolean(SDKConstants.NATIVE_JSON_REQUEST_SUPPORTED, DirectPaymentBL.getInstance().isNativeJsonRequestSupported());
        bundle.putBoolean("UPIPUSH", PaymentModeUtils.isUpiPushEnabled());
        bundle.putString(SDKConstants.NATIVESDK_USER_UPI_DETAILS, new Gson().toJson(convertVpaPojo(vpaDetail)));
        bundle.putString(SDKConstants.KEY_UPI_FLOW, upiFlow);
        if (PaymentModeUtils.isUpiPushEnabled() && vpaDetail != null) {
            upiCollectParam = PayUtility.getUpiPushParam(vpaDetail);
        } else {
            upiCollectParam = PayUtility.getUpiCollectParam(vpaDetail != null ? vpaDetail.getName() : null, paymentFlow);
        }
        if (PaymentModeUtils.isUpiPushEnabled() && vpaDetail != null) {
            bundle.putString("payee_name", ExtensionsKt.getSafeString(DirectPaymentBL.getInstance().getUltimateBenificiaryName(), merchantDetails.getMerchantNameRegional()));
            bundle.putString(SDKConstants.NATIVESDK_PAYEE_VPA, merchantDetails.getMerchantVpa());
            bundle.putString(SDKConstants.NATIVESDK_MERCHANT_CODE, merchantDetails.getMcc());
            bundle.putString(SDKConstants.NATIVESDK_MPIN_MANDATE_PAY_NOTE, note);
            Boolean verifiedMerchant = merchantDetails.getVerifiedMerchant();
            Intrinsics.checkNotNullExpressionValue(verifiedMerchant, "getVerifiedMerchant(...)");
            bundle.putBoolean("verifiedMerchant", verifiedMerchant.booleanValue());
            bundle.putString(SDKConstants.KEY_UPI_SUBTYPE, getUpiGaPaymethodType(vpaDetail));
            bundle.putString(SDKConstants.SEQUENCE_NUMBER, seqNo);
            if (bioAuthRef != null && vpaDetail.getLimits() != null) {
                bundle.putString(SDKConstants.PG_BIO_AUTH_REF, bioAuthRef);
                Limits limits = vpaDetail.getLimits();
                Intrinsics.checkNotNull(limits);
                Double upiBioAuthMax = limits.getUpiBioAuthMax();
                bundle.putDouble(SDKConstants.PG_MAX_AMOUNT_BIO_AUTH, upiBioAuthMax != null ? upiBioAuthMax.doubleValue() : 0.0d);
            }
        } else {
            bundle.putBoolean(SDKConstants.UPI_COLLECT, true);
        }
        if (TextUtils.isEmpty(txnAmount)) {
            if (DirectPaymentBL.getInstance().isWalletAmountSufficientToPay()) {
                txnAmount = MerchantBL.getMerchantInstance().getAmount();
            } else if (DirectPaymentBL.getInstance().isPGOverlayFlow()) {
                txnAmount = DirectPaymentBL.getInstance().getStoreCashDifferentialAmount();
            } else {
                txnAmount = DirectPaymentBL.getInstance().isPaytmWalletChecked() ? DirectPaymentBL.getInstance().getDifferentialAmount() : MerchantBL.getMerchantInstance().getAmount();
            }
        }
        bundle.putString("amount", AmountFormatUtils.priceWithoutComma(AmountFormatUtils.parseDouble(txnAmount)));
        bundle.putString(SDKConstants.EXTRA_PUSH_TYPE, type);
        bundle.putSerializable(SDKConstants.WEB_VIEW_PARAMS, upiCollectParam);
        if (PaytmSDK.getUpiCallBackListener() != null && PaymentModeUtils.isUpiPushEnabled()) {
            UpiPushCallbackListener upiCallBackListener = PaytmSDK.getUpiCallBackListener();
            if (upiCallBackListener != null) {
                upiCallBackListener.openMPINScreen((Activity) context, bundle);
                return;
            }
            return;
        }
        if (DirectPaymentBL.getInstance().isStaticQrFlow()) {
            PaytmSDKCallbackListener callbackListener = PaytmSDK.getCallbackListener();
            if (callbackListener != null) {
                callbackListener.onTransactionResponse(bundle);
                return;
            }
            return;
        }
        if (PaytmSDK.getCallbackListener() != null && !SDKUtility.isLinkPostScreenFlow(bundle)) {
            SDKUtility.callbackHawkeyeEvent(context.getClass().getSimpleName());
            PaytmSDKCallbackListener callbackListener2 = PaytmSDK.getCallbackListener();
            if (callbackListener2 != null) {
                callbackListener2.onTransactionResponse(bundle);
            }
            Intent intent = new Intent("kill");
            intent.putExtra(SDKConstants.SAVE_ACTIVITY, "none");
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                aedbszp.MY3jR.aXYSYCVY(applicationContext).zDWsfFRp(intent);
                return;
            }
            return;
        }
        if (SDKUtility.isLinkPostScreenFlow(bundle)) {
            SDKUtility.openLinkPostPaymentActivity((Activity) context, bundle);
        }
    }
}
