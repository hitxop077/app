package net.one97.paytm.nativesdk.paymethods.views.fragments;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.ColorStateList;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.provider.ContactsContract;
import android.text.Html;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.android.volley.VolleyError;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import kotlinx.coroutines.Q5YIo;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.ConvenienceFeeController;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.ExtensionsKt;
import net.one97.paytm.nativesdk.Gtm.NativeSdkGtmLoader;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.NetworkHandler.HawkEyeEvent;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AmountFormatUtils;
import net.one97.paytm.nativesdk.Utils.AnalyticsEventUtils;
import net.one97.paytm.nativesdk.Utils.CardEmiUtils;
import net.one97.paytm.nativesdk.Utils.CryptoIdUtils;
import net.one97.paytm.nativesdk.Utils.DialogUtility;
import net.one97.paytm.nativesdk.Utils.FetchOptionsRequest;
import net.one97.paytm.nativesdk.Utils.FetchPayOptionsListener;
import net.one97.paytm.nativesdk.Utils.GAEventUtils;
import net.one97.paytm.nativesdk.Utils.LocationUtils;
import net.one97.paytm.nativesdk.Utils.LogUtility;
import net.one97.paytm.nativesdk.Utils.NetworkUrlUtils;
import net.one97.paytm.nativesdk.Utils.OfferPromoUtils;
import net.one97.paytm.nativesdk.Utils.PaymentCalcUtils;
import net.one97.paytm.nativesdk.Utils.PaymentModeUtils;
import net.one97.paytm.nativesdk.Utils.SDKUtility;
import net.one97.paytm.nativesdk.Utils.SDKUtils;
import net.one97.paytm.nativesdk.Utils.Server;
import net.one97.paytm.nativesdk.Utils.UpiPostpaidEligibilityHelper;
import net.one97.paytm.nativesdk.Utils.UpiUtils;
import net.one97.paytm.nativesdk.app.UpiPushCallbackListener;
import net.one97.paytm.nativesdk.bank_mandate.listeners.OnConvertBankMandateClickListener;
import net.one97.paytm.nativesdk.bank_mandate.view.BankMandateInstrumentSheetView;
import net.one97.paytm.nativesdk.bank_mandate.view.BankMandateView;
import net.one97.paytm.nativesdk.common.Requester.TransactionProcessor;
import net.one97.paytm.nativesdk.common.helpers.GTMLoader;
import net.one97.paytm.nativesdk.common.listeners.TransactionListener;
import net.one97.paytm.nativesdk.common.model.Body;
import net.one97.paytm.nativesdk.common.model.CJPayMethodResponse;
import net.one97.paytm.nativesdk.common.model.GridPaymentOptionItem;
import net.one97.paytm.nativesdk.common.model.GroupedMerchantPayOption;
import net.one97.paytm.nativesdk.common.model.MerchantLimitInfo;
import net.one97.paytm.nativesdk.common.model.PaymentOffer;
import net.one97.paytm.nativesdk.common.model.UpiCombinationResponse;
import net.one97.paytm.nativesdk.common.model.UserDetails;
import net.one97.paytm.nativesdk.common.model.simplifiedUnified.SimplifiedUnifiedOffers;
import net.one97.paytm.nativesdk.common.theme.SafeColors;
import net.one97.paytm.nativesdk.common.view.activity.SdkThemeUtils;
import net.one97.paytm.nativesdk.common.view.adapter.GridPaymentOptionAdapter;
import net.one97.paytm.nativesdk.flux.PostpaidEventFluxSubscriberImpl;
import net.one97.paytm.nativesdk.instruments.InstrumentCallback;
import net.one97.paytm.nativesdk.instruments.InstrumentListeneres;
import net.one97.paytm.nativesdk.instruments.Instruments;
import net.one97.paytm.nativesdk.instruments.InstrumentsSelectionManager;
import net.one97.paytm.nativesdk.instruments.InstrumentsSelectionManagerImpl;
import net.one97.paytm.nativesdk.instruments.PGBaseView;
import net.one97.paytm.nativesdk.instruments.PaytmBaseView;
import net.one97.paytm.nativesdk.instruments.common.GridPaymentOptionView;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.view.DebitCreditCreditCardsView;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.view.GridSelectedBottomSheet;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.viewmodel.GridBottomSheetViewModel;
import net.one97.paytm.nativesdk.instruments.emi.view.BankCardView;
import net.one97.paytm.nativesdk.instruments.emi.view.EmiInstrumentSheetView;
import net.one97.paytm.nativesdk.instruments.emi.view.EmiView;
import net.one97.paytm.nativesdk.instruments.netbanking.view.NetBankingView;
import net.one97.paytm.nativesdk.instruments.paytmIntent.view.PaytmIntentView;
import net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.view.PaytmPaymentsBankView;
import net.one97.paytm.nativesdk.instruments.rupaycconboarding.UPICCOnBoardingView;
import net.one97.paytm.nativesdk.instruments.savedCard.listeners.OnConvertEmiClickListener;
import net.one97.paytm.nativesdk.instruments.savedCard.view.SavedCardView;
import net.one97.paytm.nativesdk.instruments.upi_wallet.view.UpiWalletView;
import net.one97.paytm.nativesdk.instruments.upicircle.view.UpiCircleView;
import net.one97.paytm.nativesdk.instruments.upicollect.models.UpiOptionsModel;
import net.one97.paytm.nativesdk.instruments.upicollect.view.UpiCollectViewNew;
import net.one97.paytm.nativesdk.instruments.upionboarding.UpiOnboardingView;
import net.one97.paytm.nativesdk.instruments.upipush.callbacks.UpiEncouragementStripListener;
import net.one97.paytm.nativesdk.instruments.upipush.model.ProfileData;
import net.one97.paytm.nativesdk.instruments.upipush.model.ResponseDetails;
import net.one97.paytm.nativesdk.instruments.upipush.model.UpiProfile;
import net.one97.paytm.nativesdk.instruments.upipush.model.VpaBankAccountDetail;
import net.one97.paytm.nativesdk.instruments.upipush.pojo.VpaFetch;
import net.one97.paytm.nativesdk.instruments.upipush.view.UpiPushView;
import net.one97.paytm.nativesdk.instruments.wallet.view.WalletView;
import net.one97.paytm.nativesdk.orflow.promo.utils.Constants;
import net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository;
import net.one97.paytm.nativesdk.paymethods.listeners.CashierInstrumentListner;
import net.one97.paytm.nativesdk.paymethods.listeners.OnBottomSheetChangeListener;
import net.one97.paytm.nativesdk.paymethods.listeners.OnPostpaidOnBoardingListener;
import net.one97.paytm.nativesdk.paymethods.model.InstrumentsUIData;
import net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView;
import net.one97.paytm.nativesdk.paymethods.model.UpiCheckStatusResponse;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.nativesdk.transcation.PaymentInstrument;
import net.one97.paytm.nativesdk.transcation.view.TransactionProcessingBottomSheet;
import net.one97.paytm.nativesdk.widget.MerchantLimitExhaustDialog;
import net.one97.storefront.utils.SFConstants;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000Ê\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\b'\u0018\u0000 Â\u00022\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0004Â\u0002Ã\u0002B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\u0006J\u000f\u0010\u000e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u0006J\u0019\u0010\u0011\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0017\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001a\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001b\u0010\u0019J\u000f\u0010\u001c\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001c\u0010\u0006J\u000f\u0010\u001d\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001d\u0010\u0006J\u000f\u0010\u001e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001e\u0010\u0006J\u000f\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J\u001d\u0010)\u001a\u00020\u00072\f\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&H\u0002¢\u0006\u0004\b)\u0010*J1\u0010/\u001a\u00020\u00072\u0006\u0010,\u001a\u00020+2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020'0&2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b/\u00100J\u0019\u00102\u001a\u00020\u00072\b\u00101\u001a\u0004\u0018\u00010+H\u0002¢\u0006\u0004\b2\u00103J!\u00106\u001a\u00020\u00072\b\u00104\u001a\u0004\u0018\u00010+2\u0006\u00105\u001a\u00020'H\u0002¢\u0006\u0004\b6\u00107J#\u0010:\u001a\u00020\u00072\b\u00104\u001a\u0004\u0018\u00010+2\b\u00109\u001a\u0004\u0018\u000108H\u0002¢\u0006\u0004\b:\u0010;J%\u0010=\u001a\u00020\u00142\f\u0010<\u001a\b\u0012\u0004\u0012\u00020'0&2\u0006\u00105\u001a\u00020'H\u0002¢\u0006\u0004\b=\u0010>J%\u0010A\u001a\u00020\u00142\f\u0010?\u001a\b\u0012\u0004\u0012\u00020'0&2\u0006\u0010@\u001a\u00020'H\u0002¢\u0006\u0004\bA\u0010>J\u0019\u0010B\u001a\u00020\u00072\b\u0010#\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\bB\u0010%J\u000f\u0010C\u001a\u00020\u0007H\u0002¢\u0006\u0004\bC\u0010\u0006J/\u0010H\u001a\u00020\u00072\u0006\u0010D\u001a\u00020\u000f2\n\b\u0002\u0010E\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010G\u001a\u0004\u0018\u00010FH\u0002¢\u0006\u0004\bH\u0010IJ\u0017\u0010L\u001a\u00020\u00072\u0006\u0010K\u001a\u00020JH\u0002¢\u0006\u0004\bL\u0010MJ\u000f\u0010N\u001a\u00020\u0007H\u0002¢\u0006\u0004\bN\u0010\u0006J\u000f\u0010O\u001a\u00020\u0007H\u0002¢\u0006\u0004\bO\u0010\u0006J\u0011\u0010P\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\bP\u0010QJ\u0019\u0010T\u001a\u00020\u00072\b\u0010S\u001a\u0004\u0018\u00010RH\u0016¢\u0006\u0004\bT\u0010UJ\u000f\u0010V\u001a\u00020\u0007H\u0016¢\u0006\u0004\bV\u0010\u0006J\u000f\u0010W\u001a\u00020\u0007H\u0016¢\u0006\u0004\bW\u0010\u0006J\u000f\u0010X\u001a\u00020\u0007H\u0016¢\u0006\u0004\bX\u0010\u0006J\u000f\u0010Y\u001a\u00020\u0007H\u0016¢\u0006\u0004\bY\u0010\u0006J\u000f\u0010Z\u001a\u00020\u0007H\u0016¢\u0006\u0004\bZ\u0010\u0006J\u000f\u0010[\u001a\u00020\u0007H\u0016¢\u0006\u0004\b[\u0010\u0006J\u000f\u0010\\\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\\\u0010\u0006J\u000f\u0010]\u001a\u00020\u0007H\u0016¢\u0006\u0004\b]\u0010\u0006J\u000f\u0010^\u001a\u00020\u0007H\u0016¢\u0006\u0004\b^\u0010\u0006J\u000f\u0010`\u001a\u00020\u0007H\u0000¢\u0006\u0004\b_\u0010\u0006J\u000f\u0010a\u001a\u00020\u0007H\u0004¢\u0006\u0004\ba\u0010\u0006J\u0017\u0010c\u001a\u00020\u00072\b\u0010b\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\bc\u0010\u0012J\u0015\u0010f\u001a\u00020\u00072\u0006\u0010e\u001a\u00020d¢\u0006\u0004\bf\u0010gJ\r\u0010h\u001a\u00020\u0007¢\u0006\u0004\bh\u0010\u0006J\r\u0010i\u001a\u00020\u0007¢\u0006\u0004\bi\u0010\u0006J\u000f\u0010k\u001a\u0004\u0018\u00010j¢\u0006\u0004\bk\u0010lJ\u000f\u0010m\u001a\u00020\u0007H\u0016¢\u0006\u0004\bm\u0010\u0006J\r\u0010n\u001a\u00020\u0007¢\u0006\u0004\bn\u0010\u0006J\u000f\u0010o\u001a\u00020\u0007H&¢\u0006\u0004\bo\u0010\u0006J\u0017\u0010p\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\bp\u0010\u0012J\u0017\u0010q\u001a\u00020\u00142\b\u0010G\u001a\u0004\u0018\u00010F¢\u0006\u0004\bq\u0010rJ\u000f\u0010s\u001a\u00020\u0007H\u0016¢\u0006\u0004\bs\u0010\u0006J)\u0010x\u001a\u00020\u00072\u0006\u0010t\u001a\u00020\t2\u0006\u0010u\u001a\u00020\t2\b\u0010w\u001a\u0004\u0018\u00010vH\u0016¢\u0006\u0004\bx\u0010yJ\u0017\u0010|\u001a\u00020\u00072\u0006\u0010{\u001a\u00020zH\u0016¢\u0006\u0004\b|\u0010}JL\u0010\u0082\u0001\u001a\u00020\u00072/\u0010\u0080\u0001\u001a*\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0&0~j\u0014\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0&`\u007f2\u0007\u0010\u0081\u0001\u001a\u00020\u0014H\u0004¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J-\u0010\u0085\u0001\u001a\u00020\u00072\r\u0010\u0084\u0001\u001a\b\u0012\u0004\u0012\u00020'0&2\n\b\u0002\u00109\u001a\u0004\u0018\u000108H\u0004¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J,\u0010\u0089\u0001\u001a\u00020\u00072\r\u0010\u0087\u0001\u001a\b\u0012\u0004\u0012\u00020'0&2\t\b\u0002\u0010\u0088\u0001\u001a\u00020\u0014H\u0004¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J\u001c\u0010\u008d\u0001\u001a\u00020\u00072\b\u0010\u008c\u0001\u001a\u00030\u008b\u0001H\u0004¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J\u0011\u0010\u008f\u0001\u001a\u00020\u0007H\u0004¢\u0006\u0005\b\u008f\u0001\u0010\u0006J\u0011\u0010\u0090\u0001\u001a\u00020\u0007H\u0004¢\u0006\u0005\b\u0090\u0001\u0010\u0006J\u0011\u0010\u0091\u0001\u001a\u00020\u0007H&¢\u0006\u0005\b\u0091\u0001\u0010\u0006J2\u0010\u0094\u0001\u001a\u00020\u00072\u0006\u0010,\u001a\u00020+2\t\b\u0002\u0010\u0092\u0001\u001a\u00020\u00142\u000b\b\u0002\u0010\u0093\u0001\u001a\u0004\u0018\u000108H&¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001J(\u0010\u0096\u0001\u001a\u0004\u0018\u00010+2\u0006\u0010,\u001a\u00020+2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\tH&¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001J\u001c\u0010\u0098\u0001\u001a\u0004\u0018\u00010+2\u0006\u0010,\u001a\u00020+H&¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J\u001c\u0010\u009a\u0001\u001a\u0004\u0018\u00010+2\u0006\u0010,\u001a\u00020+H&¢\u0006\u0006\b\u009a\u0001\u0010\u0099\u0001J\u0012\u0010\u009b\u0001\u001a\u00020JH&¢\u0006\u0006\b\u009b\u0001\u0010\u009c\u0001J\u001c\u0010\u009e\u0001\u001a\u00020\u00072\t\u0010\u009d\u0001\u001a\u0004\u0018\u00010\u000fH&¢\u0006\u0005\b\u009e\u0001\u0010\u0012J\u0011\u0010\u009f\u0001\u001a\u00020\u0007H&¢\u0006\u0005\b\u009f\u0001\u0010\u0006J\u001b\u0010¡\u0001\u001a\u00020\u00072\u0007\u0010 \u0001\u001a\u00020\u0014H&¢\u0006\u0006\b¡\u0001\u0010¢\u0001J\u0015\u0010¤\u0001\u001a\u0005\u0018\u00010£\u0001H&¢\u0006\u0006\b¤\u0001\u0010¥\u0001J>\u0010¬\u0001\u001a\u00020\u00072\u0007\u0010¦\u0001\u001a\u00020\u00142\n\u0010¨\u0001\u001a\u0005\u0018\u00010§\u00012\t\u0010©\u0001\u001a\u0004\u0018\u00010\u000f2\n\u0010«\u0001\u001a\u0005\u0018\u00010ª\u0001H&¢\u0006\u0006\b¬\u0001\u0010\u00ad\u0001J\u0011\u0010®\u0001\u001a\u00020\u0007H&¢\u0006\u0005\b®\u0001\u0010\u0006J\u001b\u0010¯\u0001\u001a\u00020\u00072\b\u0010#\u001a\u0004\u0018\u00010\"H\u0004¢\u0006\u0005\b¯\u0001\u0010%J\u0011\u0010°\u0001\u001a\u00020\u0007H&¢\u0006\u0005\b°\u0001\u0010\u0006J\u001b\u0010±\u0001\u001a\u00020\u00072\b\u0010#\u001a\u0004\u0018\u00010\"H&¢\u0006\u0005\b±\u0001\u0010%J\u001c\u0010´\u0001\u001a\u00020\u00072\b\u0010³\u0001\u001a\u00030²\u0001H\u0004¢\u0006\u0006\b´\u0001\u0010µ\u0001J\u0013\u0010¶\u0001\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0005\b¶\u0001\u0010QJ/\u0010»\u0001\u001a\u00020\u000f2\u001b\u0010º\u0001\u001a\u0016\u0012\u0005\u0012\u00030¸\u00010·\u0001j\n\u0012\u0005\u0012\u00030¸\u0001`¹\u0001H\u0016¢\u0006\u0006\b»\u0001\u0010¼\u0001J\u0011\u0010½\u0001\u001a\u00020\u0007H\u0016¢\u0006\u0005\b½\u0001\u0010\u0006J\u0011\u0010¾\u0001\u001a\u00020\u0007H\u0016¢\u0006\u0005\b¾\u0001\u0010\u0006J\u001b\u0010À\u0001\u001a\u00020\u00072\u0007\u0010¿\u0001\u001a\u00020\u0014H\u0016¢\u0006\u0006\bÀ\u0001\u0010¢\u0001J!\u0010Â\u0001\u001a\u00020\u00072\u0006\u0010K\u001a\u00020J2\u0007\u0010Á\u0001\u001a\u00020\u000f¢\u0006\u0006\bÂ\u0001\u0010Ã\u0001J\u0011\u0010Ä\u0001\u001a\u00020\u0007H&¢\u0006\u0005\bÄ\u0001\u0010\u0006J\u0011\u0010Å\u0001\u001a\u00020\u0007H&¢\u0006\u0005\bÅ\u0001\u0010\u0006J\u000f\u0010Æ\u0001\u001a\u00020\u0007¢\u0006\u0005\bÆ\u0001\u0010\u0006JD\u0010Ç\u0001\u001a\u00020\u00072\u0007\u0010Ç\u0001\u001a\u00020\u00142\t\u0010È\u0001\u001a\u0004\u0018\u00010\u000f2\u0007\u0010É\u0001\u001a\u00020\u00142\u0007\u0010Ê\u0001\u001a\u00020\u000f2\n\u0010Ì\u0001\u001a\u0005\u0018\u00010Ë\u0001H&¢\u0006\u0006\bÇ\u0001\u0010Í\u0001J\u0011\u0010Î\u0001\u001a\u00020\u0007H\u0004¢\u0006\u0005\bÎ\u0001\u0010\u0006R(\u0010Ï\u0001\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bÏ\u0001\u0010Ð\u0001\u001a\u0005\bÏ\u0001\u0010\u0019\"\u0006\bÑ\u0001\u0010¢\u0001R!\u0010Ò\u0001\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÒ\u0001\u0010Ó\u0001R=\u0010Ô\u0001\u001a\u0016\u0012\u0005\u0012\u00030\u008b\u00010·\u0001j\n\u0012\u0005\u0012\u00030\u008b\u0001`¹\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\bÔ\u0001\u0010Õ\u0001\u001a\u0006\bÖ\u0001\u0010×\u0001\"\u0006\bØ\u0001\u0010Ù\u0001R\u0019\u0010Ú\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÚ\u0001\u0010Û\u0001R*\u0010Ý\u0001\u001a\u00030Ü\u00018\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\bÝ\u0001\u0010Þ\u0001\u001a\u0006\bß\u0001\u0010à\u0001\"\u0006\bá\u0001\u0010â\u0001R \u0010ä\u0001\u001a\t\u0018\u00010ã\u0001R\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bä\u0001\u0010å\u0001R,\u0010æ\u0001\u001a\u0005\u0018\u00010\u008b\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bæ\u0001\u0010ç\u0001\u001a\u0006\bè\u0001\u0010é\u0001\"\u0006\bê\u0001\u0010\u008e\u0001R,\u0010ë\u0001\u001a\u0005\u0018\u00010\u008b\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bë\u0001\u0010ç\u0001\u001a\u0006\bì\u0001\u0010é\u0001\"\u0006\bí\u0001\u0010\u008e\u0001R,\u0010ï\u0001\u001a\u0005\u0018\u00010î\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bï\u0001\u0010ð\u0001\u001a\u0006\bñ\u0001\u0010ò\u0001\"\u0006\bó\u0001\u0010ô\u0001R,\u0010õ\u0001\u001a\u0005\u0018\u00010\u008b\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bõ\u0001\u0010ç\u0001\u001a\u0006\bö\u0001\u0010é\u0001\"\u0006\b÷\u0001\u0010\u008e\u0001R\u001c\u0010ø\u0001\u001a\u0005\u0018\u00010\u008b\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bø\u0001\u0010ç\u0001R\u0019\u0010ù\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bù\u0001\u0010Ð\u0001R\u0019\u0010ú\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bú\u0001\u0010Ð\u0001R(\u0010û\u0001\u001a\u00020\u00148\u0004@\u0004X\u0084\u000e¢\u0006\u0017\n\u0006\bû\u0001\u0010Ð\u0001\u001a\u0005\bü\u0001\u0010\u0019\"\u0006\bý\u0001\u0010¢\u0001R,\u0010ÿ\u0001\u001a\u0005\u0018\u00010þ\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\bÿ\u0001\u0010\u0080\u0002\u001a\u0006\b\u0081\u0002\u0010\u0082\u0002\"\u0006\b\u0083\u0002\u0010\u0084\u0002R(\u0010\u0085\u0002\u001a\u00020\u00148\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b\u0085\u0002\u0010Ð\u0001\u001a\u0005\b\u0086\u0002\u0010\u0019\"\u0006\b\u0087\u0002\u0010¢\u0001R*\u0010\u0089\u0002\u001a\u00030\u0088\u00028\u0004@\u0004X\u0084.¢\u0006\u0018\n\u0006\b\u0089\u0002\u0010\u008a\u0002\u001a\u0006\b\u008b\u0002\u0010\u008c\u0002\"\u0006\b\u008d\u0002\u0010\u008e\u0002R\u001a\u0010\u0090\u0002\u001a\u00030\u008f\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0090\u0002\u0010\u0091\u0002R-\u0010º\u0001\u001a\u0016\u0012\u0005\u0012\u00030¸\u00010·\u0001j\n\u0012\u0005\u0012\u00030¸\u0001`¹\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bº\u0001\u0010Õ\u0001R\u0019\u0010\u0092\u0002\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0092\u0002\u0010Ð\u0001R\u0019\u0010\u0093\u0002\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0093\u0002\u0010Ð\u0001R(\u0010\u0094\u0002\u001a\u00020\u00148\u0004@\u0004X\u0084\u000e¢\u0006\u0017\n\u0006\b\u0094\u0002\u0010Ð\u0001\u001a\u0005\b\u0095\u0002\u0010\u0019\"\u0006\b\u0096\u0002\u0010¢\u0001RI\u0010\u0099\u0002\u001a\"\u0012\u0004\u0012\u00020\t\u0012\u0005\u0012\u00030\u008b\u00010\u0097\u0002j\u0010\u0012\u0004\u0012\u00020\t\u0012\u0005\u0012\u00030\u008b\u0001`\u0098\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0099\u0002\u0010\u009a\u0002\u001a\u0006\b\u009b\u0002\u0010\u009c\u0002\"\u0006\b\u009d\u0002\u0010\u009e\u0002R(\u0010\u009f\u0002\u001a\u00020\u00148\u0004@\u0004X\u0084\u000e¢\u0006\u0017\n\u0006\b\u009f\u0002\u0010Ð\u0001\u001a\u0005\b\u009f\u0002\u0010\u0019\"\u0006\b \u0002\u0010¢\u0001R*\u0010¢\u0002\u001a\u00030¡\u00028\u0004@\u0004X\u0084.¢\u0006\u0018\n\u0006\b¢\u0002\u0010£\u0002\u001a\u0006\b¤\u0002\u0010¥\u0002\"\u0006\b¦\u0002\u0010§\u0002R\u0019\u0010¨\u0002\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¨\u0002\u0010Ð\u0001R\u001c\u0010ª\u0002\u001a\u0005\u0018\u00010©\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bª\u0002\u0010«\u0002R\u001a\u0010\u00ad\u0002\u001a\u00030¬\u00028\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u00ad\u0002\u0010®\u0002R*\u0010°\u0002\u001a\u00030¯\u00028\u0004@\u0004X\u0084.¢\u0006\u0018\n\u0006\b°\u0002\u0010±\u0002\u001a\u0006\b²\u0002\u0010³\u0002\"\u0006\b´\u0002\u0010µ\u0002R\u0019\u0010¶\u0002\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¶\u0002\u0010Ð\u0001R \u0010¸\u0002\u001a\u00030·\u00028\u0004X\u0084\u0004¢\u0006\u0010\n\u0006\b¸\u0002\u0010¹\u0002\u001a\u0006\bº\u0002\u0010»\u0002RU\u0010\u0080\u0001\u001a.\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0&\u0018\u00010~j\u0016\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0&\u0018\u0001`\u007f8\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b\u0080\u0001\u0010¼\u0002\u001a\u0006\b½\u0002\u0010¾\u0002\"\u0006\b¿\u0002\u0010À\u0002R\u0019\u0010Á\u0002\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÁ\u0002\u0010Ð\u0001¨\u0006Ä\u0002"}, d2 = {"Lnet/one97/paytm/nativesdk/paymethods/views/fragments/BaseInstrumentSheet;", "Lsd/HicDZW;", "Lnet/one97/paytm/nativesdk/paymethods/listeners/OnBottomSheetChangeListener;", "Lnet/one97/paytm/nativesdk/paymethods/listeners/CashierInstrumentListner;", "Lnet/one97/paytm/nativesdk/common/view/adapter/GridPaymentOptionAdapter$GridPaymentOptionClickListener;", "<init>", "()V", "", "broadcastForNextInstrumentSelection", "", "instrumentIndex", "broadcastForCurrentInstrumentSelection", "(I)V", "inflateBottomSheetWithEmiView", "inflateBottomSheetWithBankMandateView", "", "pgBankCode", "selectUpiEncouragementView", "(Ljava/lang/String;)V", "promoCode", "", "selectSavedCardView", "(Ljava/lang/String;)Z", "selectSavedUPIView", "selectWalletView", "()Z", "selectPPBLView", "selectPostpaidView", "updateUpiProfileData", "callCombinationForUpi", "callMTForUpiProfile", "Lnet/one97/paytm/nativesdk/Utils/FetchPayOptionsListener;", "fetchPayOptionsListener", "()Lnet/one97/paytm/nativesdk/Utils/FetchPayOptionsListener;", "Lnet/one97/paytm/nativesdk/common/model/CJPayMethodResponse;", "cjPayMethodResponse", "sendPulseEventsAndReloadUi", "(Lnet/one97/paytm/nativesdk/common/model/CJPayMethodResponse;)V", "", "Lnet/one97/paytm/nativesdk/paymethods/model/PaymentInstrumentView;", "listGrid", "inflateSingleInstrument", "(Ljava/util/List;)V", "Landroid/view/View;", SFConstants.VIEW, "paymentInstrumentViews", "index", "inflateSavedInstrumentInCategory", "(Landroid/view/View;Ljava/util/List;Ljava/lang/Integer;)V", "sectionView", "applySectionTopMargin", "(Landroid/view/View;)V", "instrumentView", "instrument", "applyLastUsedTag", "(Landroid/view/View;Lnet/one97/paytm/nativesdk/paymethods/model/PaymentInstrumentView;)V", "Landroid/view/ViewGroup;", "viewGroup", "applyUpiIconForPaytmFeatured", "(Landroid/view/View;Landroid/view/ViewGroup;)V", "listInstrumentsPair", "shouldShowSeparator", "(Ljava/util/List;Lnet/one97/paytm/nativesdk/paymethods/model/PaymentInstrumentView;)Z", "listInstruments", "currentInstrument", "shouldShowCardSeparator", "processOffers", "handleInvalidOfferCases", "instrumentName", "debitCreditHeader", "Lnet/one97/paytm/nativesdk/common/model/PaymentOffer;", "offer", "inflateBottomSheet", "(Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/nativesdk/common/model/PaymentOffer;)V", "Landroid/widget/LinearLayout;", "postpaidBanner", "initializePostpaidEventFlux", "(Landroid/widget/LinearLayout;)V", "invokeDeeplink", "goForPostpaidTransaction", "getTPVUPIAccount", "()Ljava/lang/String;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "checkMerchantRemainingLimit", "requestLayout", "onStop", "onStart", "onPause", "onResume", "onDestroy", "onDestroyView", "openAutoInstrument", "selectNextInstrument$nativesdk_release", "selectNextInstrument", "selectCurrentInstrument", "errorCode", "disableSelectedUpiOption", "Lnet/one97/paytm/nativesdk/paymethods/model/UpiCheckStatusResponse;", "checkStatusResponse", "wrongPinListener", "(Lnet/one97/paytm/nativesdk/paymethods/model/UpiCheckStatusResponse;)V", "disableUpiWalletPayOption", "onWebViewFinished", "Lnet/one97/paytm/nativesdk/instruments/debitCreditcard/view/GridSelectedBottomSheet;", "getBottomSheetFragment", "()Lnet/one97/paytm/nativesdk/instruments/debitCreditcard/view/GridSelectedBottomSheet;", "onBottomSheetClose", "onWalletStateChange", "toggleHybridTextView", "autoSelectUpiPushView", "isAutoSelectPaymentInstrument", "(Lnet/one97/paytm/nativesdk/common/model/PaymentOffer;)Z", "performViewMoreLessClick", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Lnet/one97/paytm/nativesdk/paymethods/model/InstrumentsUIData;", "instrumentsUIData", "inflatePaymentInstruments", "(Lnet/one97/paytm/nativesdk/paymethods/model/InstrumentsUIData;)V", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "linkedHashMap", "isFromAppInvokeOtherOption", "inflateCategoryInstruments", "(Ljava/util/LinkedHashMap;Z)V", "listSavedInstruments", "inflateSavedInstruments", "(Ljava/util/List;Landroid/view/ViewGroup;)V", "gridInstruments", "isBorderCorner", "inflateGridPaymentOption", "(Ljava/util/List;Z)V", "Lnet/one97/paytm/nativesdk/instruments/PaytmBaseView;", "paytmBaseView", "addInstrument", "(Lnet/one97/paytm/nativesdk/instruments/PaytmBaseView;)V", "reInitializeVariables", "reInitializedLocalVariables", "showHiddenInstruments", "showSeparator", "parentView", "addViewInScrollView", "(Landroid/view/View;ZLandroid/view/ViewGroup;)V", "addCategoryInstrumentView", "(Landroid/view/View;Ljava/lang/Integer;)Landroid/view/View;", "addDisableCategoryInstrumentView", "(Landroid/view/View;)Landroid/view/View;", "addMorePaymentInstrumentView", "getParentView", "()Landroid/widget/LinearLayout;", "amount", "updateTotalAmount", "removeAllViews", "addMoneyInstruments", "addPaymentInstruments", "(Z)V", "Landroidx/core/widget/NestedScrollView;", "provideScrollView", "()Landroidx/core/widget/NestedScrollView;", "fromUpiPush", "Lnet/one97/paytm/nativesdk/instruments/upipush/model/VpaBankAccountDetail;", SDKConstants.UPI_LITE_VPA_DETAIL, "paySecurelyText", "Lnet/one97/paytm/nativesdk/paymethods/views/fragments/SubsCriptionDetailsBsheet$SubscriptionDetailsListener;", "listener", "openSubscriptionDetailsBsheet", "(ZLnet/one97/paytm/nativesdk/instruments/upipush/model/VpaBankAccountDetail;Ljava/lang/String;Lnet/one97/paytm/nativesdk/paymethods/views/fragments/SubsCriptionDetailsBsheet$SubscriptionDetailsListener;)V", "hybridFlowInstrumentsUiRefresh", "handleFPOResponseBankOffers", "hideBankOfferStrip", "fetchAllPaymentOffers", "Lnet/one97/paytm/nativesdk/common/model/GridPaymentOptionItem;", "paymentOptionItem", "executeGridItemClick", "(Lnet/one97/paytm/nativesdk/common/model/GridPaymentOptionItem;)V", "getApps", "Ljava/util/ArrayList;", "Lnet/one97/paytm/nativesdk/instruments/upicollect/models/UpiOptionsModel;", "Lkotlin/collections/ArrayList;", "upiAppsInstalled", "getAppname", "(Ljava/util/ArrayList;)Ljava/lang/String;", "disableAccessibility", "enableAccessibility", "visibility", "toggleProceedButtonOnView", "state", "onBoardingPostpaidView", "(Landroid/widget/LinearLayout;Ljava/lang/String;)V", "showLoader", "hideLoader", "deselectWalletAfterDeviceBindingFail", "showUpiEncouragementStrip", "issuingBankRegional", "isOfferAvailable", "offertext", "Lnet/one97/paytm/nativesdk/instruments/upipush/callbacks/UpiEncouragementStripListener;", "upiEncouragementStripListener", "(ZLjava/lang/String;ZLjava/lang/String;Lnet/one97/paytm/nativesdk/instruments/upipush/callbacks/UpiEncouragementStripListener;)V", "showTVPNoteMsg", "isInstrumentInflatedFirstTime", "Z", "setInstrumentInflatedFirstTime", "walletViewList", "Ljava/util/List;", "instrumentsBaseView", "Ljava/util/ArrayList;", "getInstrumentsBaseView", "()Ljava/util/ArrayList;", "setInstrumentsBaseView", "(Ljava/util/ArrayList;)V", "emiViewPosition", "I", "Lnet/one97/paytm/nativesdk/instruments/Instruments;", "instruments", "Lnet/one97/paytm/nativesdk/instruments/Instruments;", "getInstruments", "()Lnet/one97/paytm/nativesdk/instruments/Instruments;", "setInstruments", "(Lnet/one97/paytm/nativesdk/instruments/Instruments;)V", "Lnet/one97/paytm/nativesdk/paymethods/views/fragments/BaseInstrumentSheet$CashierInstrumentCom;", "cashierInstrumentCom", "Lnet/one97/paytm/nativesdk/paymethods/views/fragments/BaseInstrumentSheet$CashierInstrumentCom;", "walletView", "Lnet/one97/paytm/nativesdk/instruments/PaytmBaseView;", "getWalletView", "()Lnet/one97/paytm/nativesdk/instruments/PaytmBaseView;", "setWalletView", "selectedInstrument", "getSelectedInstrument", "setSelectedInstrument", "Lnet/one97/paytm/nativesdk/paymethods/model/PaymentInstrumentView$WalletView;", "walletInstrument", "Lnet/one97/paytm/nativesdk/paymethods/model/PaymentInstrumentView$WalletView;", "getWalletInstrument", "()Lnet/one97/paytm/nativesdk/paymethods/model/PaymentInstrumentView$WalletView;", "setWalletInstrument", "(Lnet/one97/paytm/nativesdk/paymethods/model/PaymentInstrumentView$WalletView;)V", "ppblView", "getPpblView", "setPpblView", AddMoneyConstants.GIFT_VOUCHER, "isWalletValid", "initialized", "pendingInstrumentSelection", "getPendingInstrumentSelection", "setPendingInstrumentSelection", "Lnet/one97/paytm/nativesdk/instruments/common/GridPaymentOptionView;", "mGridPaymentOptionView", "Lnet/one97/paytm/nativesdk/instruments/common/GridPaymentOptionView;", "getMGridPaymentOptionView", "()Lnet/one97/paytm/nativesdk/instruments/common/GridPaymentOptionView;", "setMGridPaymentOptionView", "(Lnet/one97/paytm/nativesdk/instruments/common/GridPaymentOptionView;)V", "isMorePaymentSeperatorAdded", "isMorePaymentSeperatorAdded$nativesdk_release", "setMorePaymentSeperatorAdded$nativesdk_release", "Lnet/one97/paytm/nativesdk/instruments/InstrumentsSelectionManager;", "mInstrumentsSelectionManager", "Lnet/one97/paytm/nativesdk/instruments/InstrumentsSelectionManager;", "getMInstrumentsSelectionManager", "()Lnet/one97/paytm/nativesdk/instruments/InstrumentsSelectionManager;", "setMInstrumentsSelectionManager", "(Lnet/one97/paytm/nativesdk/instruments/InstrumentsSelectionManager;)V", "", "mStartTime", "J", "isbankInList", "isBankInSavedCardView", "paytmBalanceInCategory", "getPaytmBalanceInCategory", "setPaytmBalanceInCategory", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "hashMapOldPaytmFeaturedBaseview", "Ljava/util/HashMap;", "getHashMapOldPaytmFeaturedBaseview", "()Ljava/util/HashMap;", "setHashMapOldPaytmFeaturedBaseview", "(Ljava/util/HashMap;)V", "isWalletOnlyInstrumentAvailableInPaytmInstrument", "setWalletOnlyInstrumentAvailableInPaytmInstrument", "Landroidx/constraintlayout/widget/ConstraintLayout;", "mClTpvFlowLayout", "Landroidx/constraintlayout/widget/ConstraintLayout;", "getMClTpvFlowLayout", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "setMClTpvFlowLayout", "(Landroidx/constraintlayout/widget/ConstraintLayout;)V", "isPostpaidOnBoardingFluxInitialized", "Lnet/one97/paytm/nativesdk/widget/MerchantLimitExhaustDialog;", "merchantLimitExhaustDialog", "Lnet/one97/paytm/nativesdk/widget/MerchantLimitExhaustDialog;", "Lnet/one97/paytm/nativesdk/transcation/view/TransactionProcessingBottomSheet;", "transactionsProcessingBottomSheet", "Lnet/one97/paytm/nativesdk/transcation/view/TransactionProcessingBottomSheet;", "Landroid/widget/TextView;", "tvPayUsingCashierAcctNum", "Landroid/widget/TextView;", "getTvPayUsingCashierAcctNum", "()Landroid/widget/TextView;", "setTvPayUsingCashierAcctNum", "(Landroid/widget/TextView;)V", "isInstrumentsForHybridFlowLoaded", "Landroid/content/BroadcastReceiver;", "broadcastReceiver", "Landroid/content/BroadcastReceiver;", "getBroadcastReceiver", "()Landroid/content/BroadcastReceiver;", "Ljava/util/LinkedHashMap;", "getLinkedHashMap", "()Ljava/util/LinkedHashMap;", "setLinkedHashMap", "(Ljava/util/LinkedHashMap;)V", "isFirstPaymentSection", "Companion", "CashierInstrumentCom", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class BaseInstrumentSheet extends p562sd.HicDZW implements OnBottomSheetChangeListener, CashierInstrumentListner, GridPaymentOptionAdapter.GridPaymentOptionClickListener {
    public static final String TAG = "BaseInstrumentSheet";
    private CashierInstrumentCom cashierInstrumentCom;
    private int emiViewPosition;
    private PaytmBaseView giftVoucher;
    public Instruments instruments;
    private boolean isBankInSavedCardView;
    private boolean isInstrumentInflatedFirstTime;
    private boolean isInstrumentsForHybridFlowLoaded;
    private boolean isMorePaymentSeperatorAdded;
    private boolean isPostpaidOnBoardingFluxInitialized;
    private boolean isWalletOnlyInstrumentAvailableInPaytmInstrument;
    private boolean isWalletValid;
    private boolean isbankInList;
    private LinkedHashMap<String, List<PaymentInstrumentView>> linkedHashMap;
    protected ConstraintLayout mClTpvFlowLayout;
    private GridPaymentOptionView mGridPaymentOptionView;
    protected InstrumentsSelectionManager mInstrumentsSelectionManager;
    private MerchantLimitExhaustDialog merchantLimitExhaustDialog;
    private boolean pendingInstrumentSelection;
    private PaytmBaseView ppblView;
    private PaytmBaseView selectedInstrument;
    private TransactionProcessingBottomSheet transactionsProcessingBottomSheet;
    protected TextView tvPayUsingCashierAcctNum;
    private ArrayList<UpiOptionsModel> upiAppsInstalled;
    private PaymentInstrumentView.WalletView walletInstrument;
    private PaytmBaseView walletView;
    private List<? extends PaymentInstrumentView> walletViewList;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final String[] PICK_CONTACT_PROJECTION = {"_id", "has_phone_number"};
    private static final String[] CONTACT_PHONE_PROJECTION = {"data1"};
    private ArrayList<PaytmBaseView> instrumentsBaseView = new ArrayList<>();
    private boolean initialized = true;
    private long mStartTime = -1;
    private boolean paytmBalanceInCategory = true;
    private HashMap<Integer, PaytmBaseView> hashMapOldPaytmFeaturedBaseview = new HashMap<>();
    private final BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: net.one97.paytm.nativesdk.paymethods.views.fragments.BaseInstrumentSheet$broadcastReceiver$1
        /* JADX WARN: Code duplicated, block: B:6:0x0029  */
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            GridPaymentOptionView mGridPaymentOptionView;
            GridPaymentOptionItem gridPaymentOptionItemOpenDebitCreditCardView;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(intent, "intent");
            String action = intent.getAction();
            Intrinsics.checkNotNull(action);
            if (StringsKt.equals(SDKConstants.EMI_REFRESH_FILTER, action, true)) {
                this.this$0.toggleHybridTextView();
            } else {
                String action2 = intent.getAction();
                Intrinsics.checkNotNull(action2);
                if (StringsKt.equals(SDKConstants.REFRESH_WALLET_CONV_FEE, action2, true)) {
                    this.this$0.toggleHybridTextView();
                }
            }
            String action3 = intent.getAction();
            Intrinsics.checkNotNull(action3);
            if (StringsKt.equals(SDKConstants.TOOLBAR_AMOUNT_REFRESH, action3, true)) {
                this.this$0.updateTotalAmount(AmountFormatUtils.priceWithDecimal(MerchantBL.getMerchantInstance().getWithoutDoubleAmount()));
            }
            String action4 = intent.getAction();
            Intrinsics.checkNotNull(action4);
            if (!StringsKt.equals(SDKConstants.OPEN_DEBIT_CREDIT_BOTTOMSHEET, action4, true) || (mGridPaymentOptionView = this.this$0.getMGridPaymentOptionView()) == null || (gridPaymentOptionItemOpenDebitCreditCardView = mGridPaymentOptionView.openDebitCreditCardView()) == null) {
                return;
            }
            this.this$0.executeGridItemClick(gridPaymentOptionItemOpenDebitCreditCardView);
        }
    };
    private boolean isFirstPaymentSection = true;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\bR\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\b¨\u0006\n"}, d2 = {"Lnet/one97/paytm/nativesdk/paymethods/views/fragments/BaseInstrumentSheet$Companion;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "PICK_CONTACT_PROJECTION", "", "[Ljava/lang/String;", "CONTACT_PHONE_PROJECTION", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.nativesdk.paymethods.views.fragments.BaseInstrumentSheet$initializePostpaidEventFlux$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"net/one97/paytm/nativesdk/paymethods/views/fragments/BaseInstrumentSheet$initializePostpaidEventFlux$1", "Lnet/one97/paytm/nativesdk/paymethods/listeners/OnPostpaidOnBoardingListener;", "onStatusReceived", "", "status", "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class C26931 implements OnPostpaidOnBoardingListener {
        final /* synthetic */ LinearLayout $postpaidBanner;

        public C26931(LinearLayout linearLayout) {
            this.$postpaidBanner = linearLayout;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onStatusReceived$lambda$0(BaseInstrumentSheet baseInstrumentSheet, LinearLayout linearLayout, String str) {
            SDKUtility.bringPgPageToFront(baseInstrumentSheet.getActivity());
            baseInstrumentSheet.onBoardingPostpaidView(linearLayout, str);
        }

        @Override // net.one97.paytm.nativesdk.paymethods.listeners.OnPostpaidOnBoardingListener
        public void onStatusReceived(final String status) {
            FragmentActivity activity;
            Intrinsics.checkNotNullParameter(status, "status");
            if (Intrinsics.areEqual(status, "") || (activity = BaseInstrumentSheet.this.getActivity()) == null) {
                return;
            }
            final BaseInstrumentSheet baseInstrumentSheet = BaseInstrumentSheet.this;
            final LinearLayout linearLayout = this.$postpaidBanner;
            activity.runOnUiThread(new Runnable() { // from class: net.one97.paytm.nativesdk.paymethods.views.fragments.Bv3FS
                @Override // java.lang.Runnable
                public final void run() {
                    BaseInstrumentSheet.C26931.onStatusReceived$lambda$0(baseInstrumentSheet, linearLayout, status);
                }
            });
        }
    }

    public static /* synthetic */ View addCategoryInstrumentView$default(BaseInstrumentSheet baseInstrumentSheet, View view, Integer num, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addCategoryInstrumentView");
        }
        if ((i10 & 2) != 0) {
            num = null;
        }
        return baseInstrumentSheet.addCategoryInstrumentView(view, num);
    }

    public static /* synthetic */ void addViewInScrollView$default(BaseInstrumentSheet baseInstrumentSheet, View view, boolean z10, ViewGroup viewGroup, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addViewInScrollView");
        }
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        if ((i10 & 4) != 0) {
            viewGroup = null;
        }
        baseInstrumentSheet.addViewInScrollView(view, z10, viewGroup);
    }

    private final void applyLastUsedTag(View instrumentView, PaymentInstrumentView instrument) {
        View viewFindViewById;
        if (instrumentView == null || (viewFindViewById = instrumentView.findViewById(R.id.tvLastUsedTag)) == null) {
            return;
        }
        viewFindViewById.setVisibility(instrument.getIsLastUsed() ? 0 : 8);
    }

    private final void applySectionTopMargin(View sectionView) {
        if (sectionView == null) {
            return;
        }
        int i10 = this.isFirstPaymentSection ? R.dimen.dimen_8dp : R.dimen.dimen_24dp;
        ViewGroup.LayoutParams layoutParams = sectionView.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.topMargin = sectionView.getResources().getDimensionPixelSize(i10);
            sectionView.setLayoutParams(marginLayoutParams);
        }
        this.isFirstPaymentSection = false;
    }

    private final void applyUpiIconForPaytmFeatured(View instrumentView, ViewGroup viewGroup) {
        View viewFindViewById;
        Object parent = viewGroup != null ? viewGroup.getParent() : null;
        View view = parent instanceof View ? (View) parent : null;
        boolean zAreEqual = Intrinsics.areEqual(view != null ? view.getTag() : null, Constants.KEY_PAYTM_FEATURED);
        if (instrumentView == null || (viewFindViewById = instrumentView.findViewById(R.id.ivBhimUpiIcon)) == null) {
            return;
        }
        viewFindViewById.setVisibility(zAreEqual ? 0 : 8);
    }

    private final void broadcastForCurrentInstrumentSelection(int instrumentIndex) {
        Intent intent = new Intent(SDKConstants.SELECT_CURRENT_INSTRUMENT);
        intent.putExtra(SDKConstants.SELECTED_INSTRUMENT_INDEX, instrumentIndex);
        aedbszp.MY3jR.aXYSYCVY(PaytmSDK.getAppContext()).zDWsfFRp(intent);
    }

    private final void broadcastForNextInstrumentSelection() {
        aedbszp.MY3jR.aXYSYCVY(PaytmSDK.getAppContext()).zDWsfFRp(new Intent(SDKConstants.SELECT_NEXT_INSTRUMENT));
    }

    private final void callCombinationForUpi() {
        NativeSDKRepository.INSTANCE.getInstance().fetchUpiViaCombination(new NativeSDKRepository.Callback<UpiCombinationResponse>() { // from class: net.one97.paytm.nativesdk.paymethods.views.fragments.BaseInstrumentSheet.callCombinationForUpi.1
            @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
            public void onErrorResponse(VolleyError error, UpiCombinationResponse errorInfo) {
                BaseInstrumentSheet.this.callMTForUpiProfile();
            }

            @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
            public void onResponse(UpiCombinationResponse response) {
                if (response == null || response.getStatus() == null || !StringsKt.equals(response.getStatus(), "SUCCESS", true)) {
                    BaseInstrumentSheet.this.callMTForUpiProfile();
                    return;
                }
                UpiUtils.parseUpiProfile(response);
                if (UpiPostpaidEligibilityHelper.hasPostpaidInUpiProfile()) {
                    kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new BaseInstrumentSheet$callCombinationForUpi$1$onResponse$1(BaseInstrumentSheet.this, null), 3, null);
                    return;
                }
                UpiUtils.setLiteAndUpiProfile$default(DirectPaymentBL.getInstance().getUpiProfile(), false, 2, null);
                BaseInstrumentSheet baseInstrumentSheet = BaseInstrumentSheet.this;
                CJPayMethodResponse cjPayMethodResponse = DirectPaymentBL.getInstance().getCjPayMethodResponse();
                Intrinsics.checkNotNullExpressionValue(cjPayMethodResponse, "getCjPayMethodResponse(...)");
                baseInstrumentSheet.sendPulseEventsAndReloadUi(cjPayMethodResponse);
            }
        }, CryptoIdUtils.generateRequestId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void callMTForUpiProfile() {
        PaytmSDK.getUpiCallBackListener().fetchNewUpiProfile(getActivity(), new UpiPushCallbackListener.UpiProfileListener() { // from class: net.one97.paytm.nativesdk.paymethods.views.fragments.BaseInstrumentSheet.callMTForUpiProfile.1
            @Override // net.one97.paytm.nativesdk.app.UpiPushCallbackListener.UpiProfileListener
            public void onSuccess(UpiProfile upiProfile) {
                Body body;
                GroupedMerchantPayOption groupedMerchantPayOption;
                Body body2;
                GroupedMerchantPayOption merchantPayOption;
                Intrinsics.checkNotNullParameter(upiProfile, "upiProfile");
                CJPayMethodResponse cjPayMethodResponse = DirectPaymentBL.getInstance().getCjPayMethodResponse();
                if (cjPayMethodResponse != null && (body2 = cjPayMethodResponse.getBody()) != null && (merchantPayOption = body2.getMerchantPayOption()) != null) {
                    merchantPayOption.setUpiProfile(upiProfile);
                }
                CJPayMethodResponse cjPayMethodResponse2 = DirectPaymentBL.getInstance().getCjPayMethodResponse();
                if (cjPayMethodResponse2 != null && (body = cjPayMethodResponse2.getBody()) != null && (groupedMerchantPayOption = body.getGroupedMerchantPayOption()) != null) {
                    groupedMerchantPayOption.setUpiProfile(upiProfile);
                }
                BaseInstrumentSheet baseInstrumentSheet = BaseInstrumentSheet.this;
                CJPayMethodResponse cjPayMethodResponse3 = DirectPaymentBL.getInstance().getCjPayMethodResponse();
                Intrinsics.checkNotNullExpressionValue(cjPayMethodResponse3, "getCjPayMethodResponse(...)");
                baseInstrumentSheet.sendPulseEventsAndReloadUi(cjPayMethodResponse3);
            }

            @Override // net.one97.paytm.nativesdk.app.UpiPushCallbackListener.UpiProfileListener
            public void onError() {
            }
        });
    }

    private final FetchPayOptionsListener fetchPayOptionsListener() {
        return new FetchPayOptionsListener() { // from class: net.one97.paytm.nativesdk.paymethods.views.fragments.BaseInstrumentSheet.fetchPayOptionsListener.1
            @Override // net.one97.paytm.nativesdk.Utils.FetchPayOptionsListener
            public void onPaymentOptionsReceived(CJPayMethodResponse cjPayMethodResponse) {
                Intrinsics.checkNotNullParameter(cjPayMethodResponse, "cjPayMethodResponse");
            }

            @Override // net.one97.paytm.nativesdk.Utils.FetchPayOptionsListener
            public void onRequestEnd(CJPayMethodResponse cjPayMethodResponse, VpaFetch vpaFetch) {
                Body body;
                Body body2;
                if (cjPayMethodResponse != null) {
                    DirectPaymentBL.getInstance().backwardCompatibilityForFPOv2(cjPayMethodResponse);
                }
                Intrinsics.checkNotNull(cjPayMethodResponse);
                if (cjPayMethodResponse.getBody().getMerchantPayOption() == null && cjPayMethodResponse.getBody().getAddMoneyPayOption() == null) {
                    int size = BaseInstrumentSheet.this.getInstrumentsBaseView().size();
                    for (int i10 = 0; i10 < size; i10++) {
                        PaytmBaseView paytmBaseView = BaseInstrumentSheet.this.getInstrumentsBaseView().get(i10);
                        Intrinsics.checkNotNullExpressionValue(paytmBaseView, "get(...)");
                        PaytmBaseView paytmBaseView2 = paytmBaseView;
                        if (paytmBaseView2 instanceof UpiOnboardingView) {
                            ((UpiOnboardingView) paytmBaseView2).hideView();
                        }
                    }
                    return;
                }
                CJPayMethodResponse cjPayMethodResponse2 = DirectPaymentBL.getInstance().getCjPayMethodResponse();
                if (cjPayMethodResponse2 != null && (body2 = cjPayMethodResponse2.getBody()) != null && body2.getMerchantPayOption() != null && PaymentModeUtils.isUpiPushEnabledOnMerchant()) {
                    DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getMerchantPayOption().setUpiProfile(cjPayMethodResponse.getBody().getMerchantPayOption().getUpiProfile());
                }
                CJPayMethodResponse cjPayMethodResponse3 = DirectPaymentBL.getInstance().getCjPayMethodResponse();
                if (cjPayMethodResponse3 != null && (body = cjPayMethodResponse3.getBody()) != null && body.getAddMoneyPayOption() != null && PaymentModeUtils.isUpiPushEnabledOnMerchant()) {
                    DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getAddMoneyPayOption().setUpiProfile(cjPayMethodResponse.getBody().getAddMoneyPayOption().getUpiProfile());
                }
                BaseInstrumentSheet.this.sendPulseEventsAndReloadUi(cjPayMethodResponse);
            }

            @Override // net.one97.paytm.nativesdk.Utils.FetchPayOptionsListener
            public void onVpaReceived(VpaFetch vpaFetch) {
                Intrinsics.checkNotNullParameter(vpaFetch, "vpaFetch");
            }

            @Override // net.one97.paytm.nativesdk.Utils.FetchPayOptionsListener
            public void onPaymentOptionsError() {
            }

            @Override // net.one97.paytm.nativesdk.Utils.FetchPayOptionsListener
            public void onRequestStart() {
            }
        };
    }

    private final String getTPVUPIAccount() {
        CJPayMethodResponse cjPayMethodResponse = DirectPaymentBL.getInstance().getCjPayMethodResponse();
        if ((cjPayMethodResponse != null ? cjPayMethodResponse.getBody() : null) != null) {
            Body body = DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody();
            if (ExtensionsKt.isNotNullNotBlank(body.getPayerAccountNumbers())) {
                SDKUtils sDKUtils = SDKUtils.INSTANCE;
                String payerAccountNumbers = body.getPayerAccountNumbers();
                Intrinsics.checkNotNullExpressionValue(payerAccountNumbers, "getPayerAccountNumbers(...)");
                return sDKUtils.createTPVMultiBankAccountString(payerAccountNumbers);
            }
            String cashierAccountNumber = body.getCashierAccountNumber();
            if (cashierAccountNumber != null && cashierAccountNumber.length() > 0 && cashierAccountNumber.length() >= 4) {
                String cashierAccountNumber2 = body.getCashierAccountNumber();
                Intrinsics.checkNotNullExpressionValue(cashierAccountNumber2, "getCashierAccountNumber(...)");
                return StringsKt.takeLast(cashierAccountNumber2, 4);
            }
        }
        return null;
    }

    private final void goForPostpaidTransaction() {
        TransactionProcessor transactionProcessor = new TransactionProcessor(getContext(), new TransactionListener() { // from class: net.one97.paytm.nativesdk.paymethods.views.fragments.BaseInstrumentSheet$goForPostpaidTransaction$transactionProcessor$1
            @Override // net.one97.paytm.nativesdk.common.listeners.TransactionListener
            public void onProgressStart() {
                if (!(this.this$0.getContext() instanceof AppCompatActivity)) {
                    this.this$0.showLoader();
                    return;
                }
                this.this$0.transactionsProcessingBottomSheet = new TransactionProcessingBottomSheet();
                TransactionProcessingBottomSheet transactionProcessingBottomSheet = this.this$0.transactionsProcessingBottomSheet;
                if (transactionProcessingBottomSheet == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("transactionsProcessingBottomSheet");
                    transactionProcessingBottomSheet = null;
                }
                Context context = this.this$0.getContext();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
                FragmentManager supportFragmentManager = ((AppCompatActivity) context).getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                transactionProcessingBottomSheet.show(supportFragmentManager, TransactionProcessingBottomSheet.class.getSimpleName());
            }

            @Override // net.one97.paytm.nativesdk.common.listeners.TransactionListener
            public void onProgressStop() {
                if (this.this$0.transactionsProcessingBottomSheet == null) {
                    this.this$0.hideLoader();
                    return;
                }
                TransactionProcessingBottomSheet transactionProcessingBottomSheet = this.this$0.transactionsProcessingBottomSheet;
                if (transactionProcessingBottomSheet == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("transactionsProcessingBottomSheet");
                    transactionProcessingBottomSheet = null;
                }
                transactionProcessingBottomSheet.dismissAllowingStateLoss();
            }
        });
        PaymentInstrument paymentInstrument = new PaymentInstrument(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId(), NetworkUrlUtils.addAuthDefaultParams(getContext(), NativeSdkGtmLoader.getProcessTranscationUrl(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId())), PayUtility.getPaymentsBankParam("PAYTM_DIGITAL_CREDIT", ""));
        paymentInstrument.setGaPaymentMethod(SDKConstants.GA_KEY_POSTPAID);
        if (PaymentModeUtils.isInstrumentDefault(DirectPaymentBL.getInstance().getPaytmBaseView())) {
            paymentInstrument.setGaPaymentMode("Default");
        } else {
            paymentInstrument.setGaPaymentMode(SDKConstants.GA_KEY_SAVED_CARDS);
        }
        if (DirectPaymentBL.getInstance().isNativeJsonRequestSupported()) {
            paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE_PLUS);
        } else {
            paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE);
        }
        transactionProcessor.setPaymentType("postpaid");
        transactionProcessor.setPaymentInstruments(paymentInstrument);
        transactionProcessor.setOfferBody(null);
        transactionProcessor.setPaymentIntent(ConvenienceFeeController.buildPaymentIntent$default(ConvenienceFeeController.INSTANCE.getInstance(), "PAYTM_DIGITAL_CREDIT", null, null, null, null, Double.valueOf(0.0d), null, 64, null));
        transactionProcessor.startTransaction(null);
    }

    private final void handleInvalidOfferCases() {
        OfferPromoUtils.getSetBankOfferAvailable();
        hideBankOfferStrip();
    }

    private final void inflateBottomSheet(String instrumentName, String debitCreditHeader, PaymentOffer offer) {
        toggleProceedButtonOnView(false);
        if (Intrinsics.areEqual(EmiView.class.getSimpleName(), instrumentName) && getContext() != null && !NetworkUrlUtils.isNetworkAvailable(getContext())) {
            DialogUtility.showNoInternetDialog(getContext(), new DialogInterface.OnClickListener() { // from class: net.one97.paytm.nativesdk.paymethods.views.fragments.AAnYcst
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    dialogInterface.dismiss();
                }
            });
            return;
        }
        GridSelectedBottomSheet gridSelectedBottomSheetNewInstance$default = GridSelectedBottomSheet.Companion.newInstance$default(GridSelectedBottomSheet.INSTANCE, instrumentName, debitCreditHeader, null, 4, null);
        Context context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        FragmentManager supportFragmentManager = ((AppCompatActivity) context).getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        if (DirectPaymentBL.getInstance().isPGOverlayFlow()) {
            supportFragmentManager.rtsRj().eLbhX59K(R.id.fl_grid_bottomsheet_overlay, gridSelectedBottomSheetNewInstance$default, GridSelectedBottomSheet.class.getSimpleName()).qLLw0g();
        } else {
            supportFragmentManager.rtsRj().eLbhX59K(R.id.fl_grid_bottomsheet, gridSelectedBottomSheetNewInstance$default, GridSelectedBottomSheet.class.getSimpleName()).qLLw0g();
        }
    }

    public static /* synthetic */ void inflateBottomSheet$default(BaseInstrumentSheet baseInstrumentSheet, String str, String str2, PaymentOffer paymentOffer, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: inflateBottomSheet");
        }
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        if ((i10 & 4) != 0) {
            paymentOffer = null;
        }
        baseInstrumentSheet.inflateBottomSheet(str, str2, paymentOffer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void inflateBottomSheetWithBankMandateView() {
        String simpleName = BankMandateView.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        inflateBottomSheet$default(this, simpleName, null, null, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void inflateBottomSheetWithEmiView() {
        String simpleName = EmiView.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        inflateBottomSheet$default(this, simpleName, null, null, 6, null);
    }

    public static /* synthetic */ void inflateGridPaymentOption$default(BaseInstrumentSheet baseInstrumentSheet, List list, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: inflateGridPaymentOption");
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        baseInstrumentSheet.inflateGridPaymentOption(list, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String inflateGridPaymentOption$lambda$28(BaseInstrumentSheet baseInstrumentSheet) {
        Context context = baseInstrumentSheet.getContext();
        if (context != null) {
            return context.getString(R.string.pg_upi_limit_exhaust_error_msg);
        }
        return null;
    }

    private final void inflateSavedInstrumentInCategory(View view, List<? extends PaymentInstrumentView> paymentInstrumentViews, Integer index) {
        View viewAddCategoryInstrumentView = addCategoryInstrumentView(view, index);
        inflateSavedInstruments(paymentInstrumentViews, viewAddCategoryInstrumentView != null ? (LinearLayout) viewAddCategoryInstrumentView.findViewById(R.id.ll_sub_child) : null);
    }

    public static /* synthetic */ void inflateSavedInstrumentInCategory$default(BaseInstrumentSheet baseInstrumentSheet, View view, List list, Integer num, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: inflateSavedInstrumentInCategory");
        }
        if ((i10 & 4) != 0) {
            num = null;
        }
        baseInstrumentSheet.inflateSavedInstrumentInCategory(view, list, num);
    }

    public static /* synthetic */ void inflateSavedInstruments$default(BaseInstrumentSheet baseInstrumentSheet, List list, ViewGroup viewGroup, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: inflateSavedInstruments");
        }
        if ((i10 & 2) != 0) {
            viewGroup = null;
        }
        baseInstrumentSheet.inflateSavedInstruments(list, viewGroup);
    }

    private final void inflateSingleInstrument(List<? extends PaymentInstrumentView> listGrid) {
        DirectPaymentBL.getInstance().setSingleInstrumentFlow(true);
        GridPaymentOptionView gridPaymentOptionView = this.mGridPaymentOptionView;
        if (gridPaymentOptionView != null) {
            ExtensionsKt.gone(gridPaymentOptionView);
        }
        PaytmBaseView newDebitCreditCardsView = new DebitCreditCreditCardsView(getContext(), null, "", null).getNewDebitCreditCardsView(this, GridBottomSheetViewModel.class);
        Intrinsics.checkNotNull(newDebitCreditCardsView);
        addInstrument(newDebitCreditCardsView);
        View view = newDebitCreditCardsView.getView();
        Intrinsics.checkNotNullExpressionValue(view, "getView(...)");
        addViewInScrollView$default(this, view, false, null, 4, null);
    }

    private final void initializePostpaidEventFlux(LinearLayout postpaidBanner) {
        this.isPostpaidOnBoardingFluxInitialized = true;
        new PostpaidEventFluxSubscriberImpl(new C26931(postpaidBanner)).subscribe();
    }

    private final void invokeDeeplink() {
        String string;
        if (DirectPaymentBL.getInstance().getServer() == Server.PRODUCTION) {
            string = GTMLoader.getString(SDKConstants.PG_KEY_GTM_POSTPAID_ONBOARDING_PROD_DEEPLINK);
            if (TextUtils.isEmpty(string)) {
                string = SDKConstants.POSTPAID_ONBOARDING_PRODUCTION_DEEPLINK;
            }
        } else {
            string = GTMLoader.getString(SDKConstants.PG_KEY_GTM_POSTPAID_ONBOARDING_STAGE_DEEPLINK);
            if (TextUtils.isEmpty(string)) {
                string = SDKConstants.POSTPAID_ONBOARDING_STAGING_DEEPLINK;
            }
        }
        PaytmSDK.getCallbackListener().openScreenViaDeeplink(getActivity(), string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onBoardingPostpaidView$lambda$32(BaseInstrumentSheet baseInstrumentSheet, LinearLayout linearLayout, View it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        DirectPaymentBL.getInstance().setPostpaidOnBoardingFlow(true);
        if (!baseInstrumentSheet.isPostpaidOnBoardingFluxInitialized) {
            baseInstrumentSheet.initializePostpaidEventFlux(linearLayout);
        }
        baseInstrumentSheet.invokeDeeplink();
        AnalyticsEventUtils.sendGaPostpaidOnBoardingEvents(SDKConstants.GA_POSTPAID_LINK_CLICKED);
        return Unit.INSTANCE;
    }

    private final void processOffers(CJPayMethodResponse cjPayMethodResponse) {
        String string;
        Object promoCode;
        Boolean validatePromo;
        String string2;
        Boolean applyAvailablePromo;
        Body body;
        SimplifiedUnifiedOffers simplifiedUnifiedOffers;
        String string3 = null;
        SimplifiedUnifiedOffers.PromoDetails promoDetails = (cjPayMethodResponse == null || (body = cjPayMethodResponse.getBody()) == null || (simplifiedUnifiedOffers = body.getSimplifiedUnifiedOffers()) == null) ? null : simplifiedUnifiedOffers.getPromoDetails();
        DirectPaymentBL.getInstance().setSimplifiedPaymentsOffer(promoDetails);
        DirectPaymentBL.getInstance().setBankOffersAvailable(true);
        MerchantBL.getMerchantInstance().setValidatePromo(promoDetails != null ? Intrinsics.areEqual(promoDetails.getValidatePromo(), Boolean.TRUE) : false);
        MerchantBL.getMerchantInstance().setAppInvokePromoCode(promoDetails != null ? promoDetails.getPromoCode() : null);
        String str = "";
        if (promoDetails == null || (applyAvailablePromo = promoDetails.getApplyAvailablePromo()) == null || (string = applyAvailablePromo.toString()) == null) {
            string = "";
        }
        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getAllInOneEventParamsBO(SDKConstants.AI_BO_APPLY_AVAILABLE_OFFER, string));
        if (promoDetails != null && (validatePromo = promoDetails.getValidatePromo()) != null && (string2 = validatePromo.toString()) != null) {
            str = string2;
        }
        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getAllInOneEventParamsBO(SDKConstants.AI_BO_VALIDATE_PROMO_STATUS, str));
        if ((promoDetails != null ? promoDetails.getPromoCode() : null) != null) {
            if (promoDetails != null && (promoCode = promoDetails.getPromoCode()) != null) {
                string3 = promoCode.toString();
            }
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getAllInOneEventParamsBO(SDKConstants.AI_BO_PROMO_CODE_PRESENT, string3));
        }
        fetchAllPaymentOffers(cjPayMethodResponse);
    }

    private final boolean selectPPBLView() {
        ArrayList<PaytmBaseView> arrayList = this.instrumentsBaseView;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (obj instanceof PaytmPaymentsBankView) {
                arrayList2.add(obj);
            }
        }
        if (!ExtensionsKt.isNotNullNotEmpty(arrayList2) || ((PaytmPaymentsBankView) arrayList2.get(0)).isDisabled()) {
            return false;
        }
        ((PaytmPaymentsBankView) arrayList2.get(0)).openAutoInstrument(false);
        return true;
    }

    private final boolean selectPostpaidView() {
        ArrayList<PaytmBaseView> arrayList = this.instrumentsBaseView;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (obj instanceof PaytmPaymentsBankView) {
                arrayList2.add(obj);
            }
        }
        if (!ExtensionsKt.isNotNullNotEmpty(arrayList2) || !((PaytmPaymentsBankView) arrayList2.get(0)).isBaseViewPostPaid() || ((PaytmPaymentsBankView) arrayList2.get(0)).isDisabled()) {
            return false;
        }
        ((PaytmPaymentsBankView) arrayList2.get(0)).openAutoInstrument(false);
        return true;
    }

    private final boolean selectSavedCardView(String promoCode) {
        this.isBankInSavedCardView = false;
        int size = this.instrumentsBaseView.size();
        for (int i10 = 0; i10 < size; i10++) {
            PaytmBaseView paytmBaseView = this.instrumentsBaseView.get(i10);
            Intrinsics.checkNotNullExpressionValue(paytmBaseView, "get(...)");
            PaytmBaseView paytmBaseView2 = paytmBaseView;
            if (paytmBaseView2 instanceof SavedCardView) {
                SavedCardView savedCardView = (SavedCardView) paytmBaseView2;
                if (StringsKt.equals(promoCode, savedCardView.getPromoCode(), true)) {
                    if (!savedCardView.isDisabled()) {
                        this.isBankInSavedCardView = true;
                        savedCardView.openAutoInstrument(false);
                        break;
                    }
                    return this.isBankInSavedCardView;
                }
            }
        }
        return this.isBankInSavedCardView;
    }

    private final boolean selectSavedUPIView(String promoCode) {
        this.isBankInSavedCardView = false;
        int size = this.instrumentsBaseView.size();
        for (int i10 = 0; i10 < size; i10++) {
            PaytmBaseView paytmBaseView = this.instrumentsBaseView.get(i10);
            Intrinsics.checkNotNullExpressionValue(paytmBaseView, "get(...)");
            PaytmBaseView paytmBaseView2 = paytmBaseView;
            if (((paytmBaseView2 instanceof UpiPushView) || (paytmBaseView2 instanceof UpiWalletView)) && !paytmBaseView2.isDisabled()) {
                this.isBankInSavedCardView = true;
                paytmBaseView2.openAutoInstrument(false);
                break;
            }
        }
        return this.isBankInSavedCardView;
    }

    private final void selectUpiEncouragementView(String pgBankCode) {
        this.isbankInList = false;
        int size = this.instrumentsBaseView.size();
        for (int i10 = 0; i10 < size; i10++) {
            PaytmBaseView paytmBaseView = this.instrumentsBaseView.get(i10);
            Intrinsics.checkNotNullExpressionValue(paytmBaseView, "get(...)");
            PaytmBaseView paytmBaseView2 = paytmBaseView;
            if (paytmBaseView2 instanceof UpiPushView) {
                UpiPushView upiPushView = (UpiPushView) paytmBaseView2;
                if (StringsKt.equals(pgBankCode, upiPushView.getPgBankCode(), true)) {
                    this.isbankInList = true;
                    upiPushView.selectUpiEncouragementView();
                    return;
                }
            }
        }
    }

    private final boolean selectWalletView() {
        ArrayList<PaytmBaseView> arrayList = this.instrumentsBaseView;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (obj instanceof WalletView) {
                arrayList2.add(obj);
            }
        }
        if (!ExtensionsKt.isNotNullNotEmpty(arrayList2) || ((WalletView) arrayList2.get(0)).isDisabled()) {
            return false;
        }
        ((WalletView) arrayList2.get(0)).openAutoInstrument(false);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:38:0x007c  */
    /* JADX WARN: Code duplicated, block: B:40:0x0085 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x0087  */
    /* JADX WARN: Code duplicated, block: B:44:0x0092  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:53:0x00df  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:61:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:63:? A[RETURN, SYNTHETIC] */
    public final void sendPulseEventsAndReloadUi(CJPayMethodResponse cjPayMethodResponse) {
        String str;
        String bank;
        int size;
        String str2;
        GridSelectedBottomSheet bottomSheetFragment;
        CashierInstrumentCom cashierInstrumentCom;
        GroupedMerchantPayOption addMoneyPayOption;
        UpiProfile upiProfile;
        ResponseDetails respDetails;
        ProfileData profileDetail;
        GroupedMerchantPayOption merchantPayOption;
        UpiProfile upiProfile2;
        ResponseDetails respDetails2;
        ProfileData profileDetail2;
        Body body = cjPayMethodResponse.getBody();
        Integer numValueOf = null;
        List<VpaBankAccountDetail> bankAccounts = (body == null || (merchantPayOption = body.getMerchantPayOption()) == null || (upiProfile2 = merchantPayOption.getUpiProfile()) == null || (respDetails2 = upiProfile2.getRespDetails()) == null || (profileDetail2 = respDetails2.getProfileDetail()) == null) ? null : profileDetail2.getBankAccounts();
        Body body2 = cjPayMethodResponse.getBody();
        List<VpaBankAccountDetail> bankAccounts2 = (body2 == null || (addMoneyPayOption = body2.getAddMoneyPayOption()) == null || (upiProfile = addMoneyPayOption.getUpiProfile()) == null || (respDetails = upiProfile.getRespDetails()) == null || (profileDetail = respDetails.getProfileDetail()) == null) ? null : profileDetail.getBankAccounts();
        if (bankAccounts == null || !(!bankAccounts.isEmpty())) {
            if (bankAccounts2 == null || !(!bankAccounts2.isEmpty())) {
                str = null;
            } else {
                bank = ((VpaBankAccountDetail) CollectionsKt.last((List) bankAccounts2)).getBank();
            }
            if (bankAccounts != null) {
                if (bankAccounts2 != null) {
                    size = bankAccounts2.size();
                }
                if (numValueOf == null && numValueOf.intValue() == 1) {
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getUPIonboardingEventsParams(SDKConstants.GA_UPI_ONBOARDING, SDKConstants.GA_UPI_ONBOARDING_RESULT, "Success", MerchantBL.getMerchantInstance().getOrderId(), MerchantBL.getMerchantInstance().getMid(), str, "", MerchantBL.getMerchantInstance().isOffus() ? SDKConstants.GA_OFFUS : SDKConstants.GA_ONUS));
                } else {
                    String orderId = MerchantBL.getMerchantInstance().getOrderId();
                    String mid = MerchantBL.getMerchantInstance().getMid();
                    if (MerchantBL.getMerchantInstance().isOffus()) {
                        str2 = SDKConstants.GA_OFFUS;
                    } else {
                        str2 = SDKConstants.GA_ONUS;
                    }
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getUPIonboardingEventsParams(SDKConstants.GA_UPI_ONBOARDING, SDKConstants.UPI_ONBOARDING_RESULT_EXISTING_USER, "Success", orderId, mid, str, "", str2));
                }
                bottomSheetFragment = getBottomSheetFragment();
                if (bottomSheetFragment != null) {
                    bottomSheetFragment.closeBottomSheet();
                }
                cashierInstrumentCom = this.cashierInstrumentCom;
                if (cashierInstrumentCom != null) {
                    cashierInstrumentCom.loadInstruments(StringsKt.equals("ADDANDPAY", DirectPaymentBL.getInstance().getPaymentFlowAvailable(), true));
                }
            }
            size = bankAccounts.size();
            numValueOf = Integer.valueOf(size);
            if (numValueOf == null) {
                String orderId2 = MerchantBL.getMerchantInstance().getOrderId();
                String mid2 = MerchantBL.getMerchantInstance().getMid();
                if (MerchantBL.getMerchantInstance().isOffus()) {
                    str2 = SDKConstants.GA_OFFUS;
                } else {
                    str2 = SDKConstants.GA_ONUS;
                }
                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getUPIonboardingEventsParams(SDKConstants.GA_UPI_ONBOARDING, SDKConstants.UPI_ONBOARDING_RESULT_EXISTING_USER, "Success", orderId2, mid2, str, "", str2));
            } else {
                String orderId3 = MerchantBL.getMerchantInstance().getOrderId();
                String mid3 = MerchantBL.getMerchantInstance().getMid();
                if (MerchantBL.getMerchantInstance().isOffus()) {
                    str2 = SDKConstants.GA_OFFUS;
                } else {
                    str2 = SDKConstants.GA_ONUS;
                }
                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getUPIonboardingEventsParams(SDKConstants.GA_UPI_ONBOARDING, SDKConstants.UPI_ONBOARDING_RESULT_EXISTING_USER, "Success", orderId3, mid3, str, "", str2));
            }
            bottomSheetFragment = getBottomSheetFragment();
            if (bottomSheetFragment != null) {
                bottomSheetFragment.closeBottomSheet();
            }
            cashierInstrumentCom = this.cashierInstrumentCom;
            if (cashierInstrumentCom != null) {
                cashierInstrumentCom.loadInstruments(StringsKt.equals("ADDANDPAY", DirectPaymentBL.getInstance().getPaymentFlowAvailable(), true));
            }
        }
        bank = ((VpaBankAccountDetail) CollectionsKt.last((List) bankAccounts)).getBank();
        str = bank;
        if (bankAccounts != null) {
            if (bankAccounts2 != null) {
                size = bankAccounts2.size();
            }
            if (numValueOf == null) {
                String orderId4 = MerchantBL.getMerchantInstance().getOrderId();
                String mid4 = MerchantBL.getMerchantInstance().getMid();
                if (MerchantBL.getMerchantInstance().isOffus()) {
                    str2 = SDKConstants.GA_OFFUS;
                } else {
                    str2 = SDKConstants.GA_ONUS;
                }
                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getUPIonboardingEventsParams(SDKConstants.GA_UPI_ONBOARDING, SDKConstants.UPI_ONBOARDING_RESULT_EXISTING_USER, "Success", orderId4, mid4, str, "", str2));
            } else {
                String orderId5 = MerchantBL.getMerchantInstance().getOrderId();
                String mid5 = MerchantBL.getMerchantInstance().getMid();
                if (MerchantBL.getMerchantInstance().isOffus()) {
                    str2 = SDKConstants.GA_OFFUS;
                } else {
                    str2 = SDKConstants.GA_ONUS;
                }
                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getUPIonboardingEventsParams(SDKConstants.GA_UPI_ONBOARDING, SDKConstants.UPI_ONBOARDING_RESULT_EXISTING_USER, "Success", orderId5, mid5, str, "", str2));
            }
            bottomSheetFragment = getBottomSheetFragment();
            if (bottomSheetFragment != null) {
                bottomSheetFragment.closeBottomSheet();
            }
            cashierInstrumentCom = this.cashierInstrumentCom;
            if (cashierInstrumentCom != null) {
                cashierInstrumentCom.loadInstruments(StringsKt.equals("ADDANDPAY", DirectPaymentBL.getInstance().getPaymentFlowAvailable(), true));
            }
        }
        size = bankAccounts.size();
        numValueOf = Integer.valueOf(size);
        if (numValueOf == null) {
            String orderId6 = MerchantBL.getMerchantInstance().getOrderId();
            String mid6 = MerchantBL.getMerchantInstance().getMid();
            if (MerchantBL.getMerchantInstance().isOffus()) {
                str2 = SDKConstants.GA_OFFUS;
            } else {
                str2 = SDKConstants.GA_ONUS;
            }
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getUPIonboardingEventsParams(SDKConstants.GA_UPI_ONBOARDING, SDKConstants.UPI_ONBOARDING_RESULT_EXISTING_USER, "Success", orderId6, mid6, str, "", str2));
        } else {
            String orderId7 = MerchantBL.getMerchantInstance().getOrderId();
            String mid7 = MerchantBL.getMerchantInstance().getMid();
            if (MerchantBL.getMerchantInstance().isOffus()) {
                str2 = SDKConstants.GA_OFFUS;
            } else {
                str2 = SDKConstants.GA_ONUS;
            }
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getUPIonboardingEventsParams(SDKConstants.GA_UPI_ONBOARDING, SDKConstants.UPI_ONBOARDING_RESULT_EXISTING_USER, "Success", orderId7, mid7, str, "", str2));
        }
        bottomSheetFragment = getBottomSheetFragment();
        if (bottomSheetFragment != null) {
            bottomSheetFragment.closeBottomSheet();
        }
        cashierInstrumentCom = this.cashierInstrumentCom;
        if (cashierInstrumentCom != null) {
            cashierInstrumentCom.loadInstruments(StringsKt.equals("ADDANDPAY", DirectPaymentBL.getInstance().getPaymentFlowAvailable(), true));
        }
    }

    private final boolean shouldShowCardSeparator(List<? extends PaymentInstrumentView> listInstruments, PaymentInstrumentView currentInstrument) {
        List<PaymentInstrumentView> listDrop = CollectionsKt.drop(listInstruments, listInstruments.indexOf(currentInstrument) + 1);
        if ((listDrop instanceof Collection) && listDrop.isEmpty()) {
            return false;
        }
        for (PaymentInstrumentView paymentInstrumentView : listDrop) {
            if (!(paymentInstrumentView instanceof PaymentInstrumentView.CreditCardView) && !(paymentInstrumentView instanceof PaymentInstrumentView.DebitCardView)) {
                return true;
            }
        }
        return false;
    }

    private final boolean shouldShowSeparator(List<? extends PaymentInstrumentView> listInstrumentsPair, PaymentInstrumentView instrument) {
        if (DirectPaymentBL.getInstance().isLinkEMIFlow() || !(DirectPaymentBL.getInstance().getCjPayMethodResponse() == null || DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody() == null || DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getLink() == null || DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getLink().getEdcEmiLinkPaymentDetail() == null)) {
            return listInstrumentsPair.indexOf(instrument) != listInstrumentsPair.size();
        }
        return listInstrumentsPair.indexOf(instrument) != listInstrumentsPair.size() - 1;
    }

    private final void updateUpiProfileData() {
        FetchOptionsRequest fetchOptionsRequest;
        if (MerchantBL.getMerchantInstance().isTpapUpiFlow()) {
            callCombinationForUpi();
            return;
        }
        if (!MerchantBL.getMerchantInstance().isOffus() || MerchantBL.getMerchantInstance().getOrderId() == null) {
            Context context = getContext();
            String mid = MerchantBL.getMerchantInstance().getMid();
            String ssoToken = MerchantBL.getMerchantInstance().getSsoToken();
            String amount = MerchantBL.getMerchantInstance().getAmount();
            Intrinsics.checkNotNullExpressionValue(amount, "getAmount(...)");
            fetchOptionsRequest = new FetchOptionsRequest(context, mid, ssoToken, Double.parseDouble(amount), fetchPayOptionsListener());
        } else {
            fetchOptionsRequest = new FetchOptionsRequest(getContext(), MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId(), MerchantBL.getMerchantInstance().getToken(), fetchPayOptionsListener());
        }
        fetchOptionsRequest.executeRequest();
    }

    public abstract View addCategoryInstrumentView(View view, Integer index);

    public abstract View addDisableCategoryInstrumentView(View view);

    public final void addInstrument(PaytmBaseView paytmBaseView) {
        Intrinsics.checkNotNullParameter(paytmBaseView, "paytmBaseView");
        if (paytmBaseView instanceof EmiView) {
            this.emiViewPosition = this.instrumentsBaseView.size();
        }
        for (Map.Entry<Integer, PaytmBaseView> entry : this.hashMapOldPaytmFeaturedBaseview.entrySet()) {
            if (paytmBaseView.getId() != null && Intrinsics.areEqual(paytmBaseView.getId(), entry.getValue().getId())) {
                if (this.paytmBalanceInCategory || entry.getKey().intValue() - 1 < 0) {
                    this.instrumentsBaseView.add(entry.getKey().intValue(), paytmBaseView);
                    return;
                } else {
                    this.instrumentsBaseView.add(entry.getKey().intValue() - 1, paytmBaseView);
                    return;
                }
            }
        }
        this.instrumentsBaseView.add(paytmBaseView);
    }

    public abstract View addMorePaymentInstrumentView(View view);

    public abstract void addPaymentInstruments(boolean addMoneyInstruments);

    public abstract void addViewInScrollView(View view, boolean showSeparator, ViewGroup parentView);

    public final void autoSelectUpiPushView(String pgBankCode) {
        if (pgBankCode == null || this.instrumentsBaseView.isEmpty()) {
            return;
        }
        selectUpiEncouragementView(pgBankCode);
        if (this.isbankInList) {
            return;
        }
        performViewMoreLessClick();
        selectUpiEncouragementView(pgBankCode);
    }

    public void checkMerchantRemainingLimit() {
        Body body;
        MerchantLimitInfo merchantLimitInfo;
        CJPayMethodResponse cjPayMethodResponse = DirectPaymentBL.getInstance().getCjPayMethodResponse();
        if (PaymentCalcUtils.isLimitExhaust((cjPayMethodResponse == null || (body = cjPayMethodResponse.getBody()) == null || (merchantLimitInfo = body.getMerchantLimitInfo()) == null) ? null : merchantLimitInfo.getRemainingLimit()) && this.merchantLimitExhaustDialog == null) {
            this.merchantLimitExhaustDialog = MerchantLimitExhaustDialog.INSTANCE.getInstance();
            Context context = getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
            FragmentManager supportFragmentManager = ((AppCompatActivity) context).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            MerchantLimitExhaustDialog merchantLimitExhaustDialog = this.merchantLimitExhaustDialog;
            if (merchantLimitExhaustDialog != null) {
                merchantLimitExhaustDialog.show(supportFragmentManager, MerchantLimitExhaustDialog.TAG);
            }
        }
    }

    public final void deselectWalletAfterDeviceBindingFail() {
        if (this.instrumentsBaseView.isEmpty()) {
            return;
        }
        int size = this.instrumentsBaseView.size();
        for (int i10 = 0; i10 < size; i10++) {
            PaytmBaseView paytmBaseView = this.instrumentsBaseView.get(i10);
            Intrinsics.checkNotNullExpressionValue(paytmBaseView, "get(...)");
            PaytmBaseView paytmBaseView2 = paytmBaseView;
            if ((paytmBaseView2 instanceof WalletView) && paytmBaseView2.isSelected()) {
                selectNextInstrument$nativesdk_release();
            }
        }
    }

    public final void disableSelectedUpiOption(String errorCode) {
        if (errorCode == null || this.instrumentsBaseView.isEmpty()) {
            return;
        }
        int size = this.instrumentsBaseView.size();
        for (int i10 = 0; i10 < size; i10++) {
            PaytmBaseView paytmBaseView = this.instrumentsBaseView.get(i10);
            Intrinsics.checkNotNullExpressionValue(paytmBaseView, "get(...)");
            PaytmBaseView paytmBaseView2 = paytmBaseView;
            if ((paytmBaseView2 instanceof UpiPushView) && paytmBaseView2.isSelected()) {
                ((UpiPushView) paytmBaseView2).disableSelectedUpiPayOption(errorCode);
            }
        }
    }

    public final void disableUpiWalletPayOption() {
        if (this.instrumentsBaseView.isEmpty()) {
            return;
        }
        int size = this.instrumentsBaseView.size();
        for (int i10 = 0; i10 < size; i10++) {
            PaytmBaseView paytmBaseView = this.instrumentsBaseView.get(i10);
            Intrinsics.checkNotNullExpressionValue(paytmBaseView, "get(...)");
            PaytmBaseView paytmBaseView2 = paytmBaseView;
            if ((paytmBaseView2 instanceof UpiWalletView) && paytmBaseView2.isSelected()) {
                ((UpiWalletView) paytmBaseView2).disableUpiWalletPayOption();
            }
        }
    }

    public final void executeGridItemClick(GridPaymentOptionItem paymentOptionItem) {
        Intrinsics.checkNotNullParameter(paymentOptionItem, "paymentOptionItem");
        PaytmBaseView type = paymentOptionItem.getType();
        if (type instanceof DebitCreditCreditCardsView) {
            String simpleName = DebitCreditCreditCardsView.class.getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            inflateBottomSheet$default(this, simpleName, paymentOptionItem.getPrimaryInfo(), null, 4, null);
            if (SDKUtility.isAppInvokeFlow()) {
                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getAllInOneEventParams(SDKConstants.CARD_BOTTOM_SHEET, ""));
            }
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.setCOFTGenericEvents(SDKConstants.GA_COFT_CHECKOUT_SCREEN, SDKConstants.GA_COFT_CHECKOUT_NEW_TOKENIZED_CARD, SDKConstants.GA_COFT_CHECKOUT_EVENT_ACTION_ADD_NEW_CARD));
            return;
        }
        if (type instanceof NetBankingView) {
            String simpleName2 = NetBankingView.class.getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName2, "getSimpleName(...)");
            inflateBottomSheet$default(this, simpleName2, null, null, 6, null);
            if (SDKUtility.isAppInvokeFlow()) {
                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getAllInOneEventParams(SDKConstants.NB_BOTTOM_SHEET, ""));
                return;
            }
            return;
        }
        if (type instanceof UpiCollectViewNew) {
            String simpleName3 = UpiCollectViewNew.class.getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName3, "getSimpleName(...)");
            inflateBottomSheet$default(this, simpleName3, null, null, 6, null);
            if (SDKUtility.isAppInvokeFlow()) {
                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getAllInOneEventParams(SDKConstants.UPI_BOTTOM_SHEET_INTENT_VIEW, getApps()));
                return;
            }
            return;
        }
        if (!(type instanceof EmiView)) {
            if (type instanceof BankMandateView) {
                String simpleName4 = BankMandateView.class.getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName4, "getSimpleName(...)");
                inflateBottomSheet$default(this, simpleName4, null, null, 6, null);
                return;
            }
            return;
        }
        String simpleName5 = EmiView.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName5, "getSimpleName(...)");
        inflateBottomSheet$default(this, simpleName5, null, null, 6, null);
        if (SDKUtility.isAppInvokeFlow()) {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getAllInOneEventParams(SDKConstants.EMI_BOTTOM_SHEET, ""));
        }
    }

    public abstract void fetchAllPaymentOffers(CJPayMethodResponse cjPayMethodResponse);

    public String getAppname(ArrayList<UpiOptionsModel> upiAppsInstalled) {
        Intrinsics.checkNotNullParameter(upiAppsInstalled, "upiAppsInstalled");
        StringBuilder sb2 = new StringBuilder();
        int size = upiAppsInstalled.size();
        for (int i10 = 0; i10 < size; i10++) {
            sb2.append(upiAppsInstalled.get(i10).getAppName());
            if (i10 != upiAppsInstalled.size() - 1) {
                sb2.append(Typography.amp);
            }
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public String getApps() {
        List<UpiOptionsModel> listEmptyList;
        Context context = getContext();
        if (context == null || (listEmptyList = UpiUtils.getUpiAppsInstalled(context)) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        Intrinsics.checkNotNull(listEmptyList, "null cannot be cast to non-null type java.util.ArrayList<net.one97.paytm.nativesdk.instruments.upicollect.models.UpiOptionsModel>");
        ArrayList<UpiOptionsModel> arrayList = (ArrayList) listEmptyList;
        this.upiAppsInstalled = arrayList;
        if (arrayList == null) {
            Intrinsics.throwUninitializedPropertyAccessException("upiAppsInstalled");
            arrayList = null;
        }
        return getAppname(arrayList);
    }

    public final GridSelectedBottomSheet getBottomSheetFragment() {
        if (getContext() == null) {
            return null;
        }
        Context context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        return (GridSelectedBottomSheet) ((AppCompatActivity) context).getSupportFragmentManager().iQPti(GridSelectedBottomSheet.class.getSimpleName());
    }

    public final BroadcastReceiver getBroadcastReceiver() {
        return this.broadcastReceiver;
    }

    public final HashMap<Integer, PaytmBaseView> getHashMapOldPaytmFeaturedBaseview() {
        return this.hashMapOldPaytmFeaturedBaseview;
    }

    public final Instruments getInstruments() {
        Instruments instruments = this.instruments;
        if (instruments != null) {
            return instruments;
        }
        Intrinsics.throwUninitializedPropertyAccessException("instruments");
        return null;
    }

    public final ArrayList<PaytmBaseView> getInstrumentsBaseView() {
        return this.instrumentsBaseView;
    }

    public final LinkedHashMap<String, List<PaymentInstrumentView>> getLinkedHashMap() {
        return this.linkedHashMap;
    }

    public final ConstraintLayout getMClTpvFlowLayout() {
        ConstraintLayout constraintLayout = this.mClTpvFlowLayout;
        if (constraintLayout != null) {
            return constraintLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mClTpvFlowLayout");
        return null;
    }

    public final GridPaymentOptionView getMGridPaymentOptionView() {
        return this.mGridPaymentOptionView;
    }

    public final InstrumentsSelectionManager getMInstrumentsSelectionManager() {
        InstrumentsSelectionManager instrumentsSelectionManager = this.mInstrumentsSelectionManager;
        if (instrumentsSelectionManager != null) {
            return instrumentsSelectionManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mInstrumentsSelectionManager");
        return null;
    }

    public abstract LinearLayout getParentView();

    public final boolean getPaytmBalanceInCategory() {
        return this.paytmBalanceInCategory;
    }

    public final boolean getPendingInstrumentSelection() {
        return this.pendingInstrumentSelection;
    }

    public final PaytmBaseView getPpblView() {
        return this.ppblView;
    }

    public final PaytmBaseView getSelectedInstrument() {
        return this.selectedInstrument;
    }

    public final TextView getTvPayUsingCashierAcctNum() {
        TextView textView = this.tvPayUsingCashierAcctNum;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tvPayUsingCashierAcctNum");
        return null;
    }

    public final PaymentInstrumentView.WalletView getWalletInstrument() {
        return this.walletInstrument;
    }

    public final PaytmBaseView getWalletView() {
        return this.walletView;
    }

    public final void handleFPOResponseBankOffers(CJPayMethodResponse cjPayMethodResponse) {
        Body body;
        SimplifiedUnifiedOffers simplifiedUnifiedOffers;
        if (!SDKUtility.isAppInvokeFlow()) {
            String paymentFlowBankOffer = DirectPaymentBL.getInstance().getPaymentFlowBankOffer();
            if (Intrinsics.areEqual(paymentFlowBankOffer, "NONE") || Intrinsics.areEqual(paymentFlowBankOffer, "HYBRID")) {
                fetchAllPaymentOffers(cjPayMethodResponse);
                return;
            }
            return;
        }
        if (((cjPayMethodResponse == null || (body = cjPayMethodResponse.getBody()) == null || (simplifiedUnifiedOffers = body.getSimplifiedUnifiedOffers()) == null) ? null : simplifiedUnifiedOffers.getPromoDetails()) == null) {
            handleInvalidOfferCases();
            return;
        }
        String paymentFlowBankOffer2 = DirectPaymentBL.getInstance().getPaymentFlowBankOffer();
        if (Intrinsics.areEqual(paymentFlowBankOffer2, "NONE")) {
            processOffers(cjPayMethodResponse);
            return;
        }
        if (Intrinsics.areEqual(paymentFlowBankOffer2, "ADDANDPAY")) {
            if (!DirectPaymentBL.getInstance().isPaytmWalletChecked()) {
                processOffers(cjPayMethodResponse);
                return;
            }
            Context context = getContext();
            Context applicationContext = context != null ? context.getApplicationContext() : null;
            Intrinsics.checkNotNull(applicationContext);
            aedbszp.MY3jR.aXYSYCVY(applicationContext).zDWsfFRp(new Intent(SDKConstants.AI_HIDE_BULK_OFFER));
        }
    }

    public abstract void hideBankOfferStrip();

    public abstract void hideLoader();

    public abstract void hybridFlowInstrumentsUiRefresh();

    /* JADX WARN: Code duplicated, block: B:113:0x01de A[PHI: r18
  0x01de: PHI (r18v9 java.util.List<net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView>) = 
  (r18v4 java.util.List<net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView>)
  (r18v7 java.util.List<net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView>)
  (r18v8 java.util.List<net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView>)
  (r18v11 java.util.List<net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView>)
 binds: [B:140:0x0246, B:124:0x0207, B:118:0x01f1, B:111:0x01d4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:145:0x025b  */
    /* JADX WARN: Code duplicated, block: B:147:0x0272  */
    /* JADX WARN: Code duplicated, block: B:149:0x027b  */
    /* JADX WARN: Code duplicated, block: B:150:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:153:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:184:0x038b  */
    /* JADX WARN: Code duplicated, block: B:186:0x0396  */
    /* JADX WARN: Code duplicated, block: B:187:0x039f  */
    /* JADX WARN: Code duplicated, block: B:201:0x0419  */
    /* JADX WARN: Code duplicated, block: B:203:0x041f  */
    /* JADX WARN: Code duplicated, block: B:205:0x0428  */
    /* JADX WARN: Code duplicated, block: B:206:0x0431  */
    /* JADX WARN: Code duplicated, block: B:208:0x0437  */
    /* JADX WARN: Code duplicated, block: B:210:0x043d  */
    /* JADX WARN: Code duplicated, block: B:212:0x0446  */
    /* JADX WARN: Code duplicated, block: B:213:0x044f  */
    /* JADX WARN: Code duplicated, block: B:215:0x0455  */
    /* JADX WARN: Instruction removed from duplicated block: B:149:0x027b, please report this as an issue */
    public final void inflateCategoryInstruments(LinkedHashMap<String, List<PaymentInstrumentView>> linkedHashMap, boolean isFromAppInvokeOtherOption) {
        List<PaymentInstrumentView> list;
        String string;
        CharSequence text;
        List<PaymentInstrumentView> list2;
        View viewAddMorePaymentInstrumentView;
        LinearLayout linearLayout;
        View viewAddDisableCategoryInstrumentView;
        LinearLayout linearLayout2;
        View viewAddCategoryInstrumentView$default;
        LinearLayout linearLayout3;
        String uPILimitEnhancedStripAmount;
        Context context;
        ArrayList arrayList;
        PaymentInstrumentView.PostpaidView postpaidView;
        BaseInstrumentSheet baseInstrumentSheet = this;
        linkedHashMap = linkedHashMap;
        Intrinsics.checkNotNullParameter(linkedHashMap, "linkedHashMap");
        baseInstrumentSheet.linkedHashMap = linkedHashMap;
        boolean z10 = true;
        baseInstrumentSheet.isFirstPaymentSection = true;
        List<PaymentInstrumentView> list3 = linkedHashMap.get(Constants.KEY_PAYTM_FEATURED);
        if (list3 != null && list3.size() == 1) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list3) {
                if (obj instanceof PaymentInstrumentView.WalletView) {
                    arrayList2.add(obj);
                }
            }
            if (ExtensionsKt.isNotNullNotEmpty(arrayList2)) {
                baseInstrumentSheet.isWalletOnlyInstrumentAvailableInPaytmInstrument = true;
            }
        }
        boolean z11 = false;
        if (PaymentCalcUtils.isHybridCaseAndWalletUnchecked() && ExtensionsKt.isNotNullNotEmpty(list3) && !isFromAppInvokeOtherOption) {
            baseInstrumentSheet.paytmBalanceInCategory = false;
            baseInstrumentSheet.isInstrumentInflatedFirstTime = false;
            if (baseInstrumentSheet.walletViewList == null) {
                if (list3 != null) {
                    arrayList = new ArrayList();
                    for (Object obj2 : list3) {
                        if (obj2 instanceof PaymentInstrumentView.WalletView) {
                            arrayList.add(obj2);
                        }
                    }
                } else {
                    arrayList = null;
                }
                baseInstrumentSheet.walletViewList = arrayList;
                if (list3 != null) {
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj3 : list3) {
                        if (obj3 instanceof PaymentInstrumentView.PostpaidView) {
                            arrayList3.add(obj3);
                        }
                    }
                    postpaidView = (PaymentInstrumentView.PostpaidView) CollectionsKt.firstOrNull((List) arrayList3);
                } else {
                    postpaidView = null;
                }
                List<? extends PaymentInstrumentView> list4 = baseInstrumentSheet.walletViewList;
                if (list4 != null && (list4 == null || !list4.isEmpty())) {
                    List<? extends PaymentInstrumentView> list5 = baseInstrumentSheet.walletViewList;
                    PaymentInstrumentView paymentInstrumentView = list5 != null ? (PaymentInstrumentView) CollectionsKt.first((List) list5) : null;
                    if ((paymentInstrumentView != null ? paymentInstrumentView.getPriorityOrder() : 0) >= (postpaidView != null ? postpaidView.getPriorityOrder() : 1) || paymentInstrumentView == null || paymentInstrumentView.getIsDisabled()) {
                        baseInstrumentSheet.paytmBalanceInCategory = true;
                    } else {
                        baseInstrumentSheet.isInstrumentInflatedFirstTime = true;
                        List<? extends PaymentInstrumentView> list6 = baseInstrumentSheet.walletViewList;
                        Intrinsics.checkNotNull(list6);
                        baseInstrumentSheet.inflateSavedInstruments(list6, null);
                    }
                }
            } else if (DirectPaymentBL.getInstance().isPaytmWalletChecked()) {
                List<? extends PaymentInstrumentView> list7 = baseInstrumentSheet.walletViewList;
                if (list7 != null && (list7 == null || !list7.isEmpty())) {
                    List<? extends PaymentInstrumentView> list8 = baseInstrumentSheet.walletViewList;
                    Intrinsics.checkNotNull(list8);
                    baseInstrumentSheet.inflateSavedInstruments(list8, null);
                }
            } else {
                baseInstrumentSheet.paytmBalanceInCategory = true;
            }
        }
        ArrayList<String> arrayList4 = DirectPaymentBL.getInstance().groupPriorityList;
        boolean zContains = arrayList4.contains(Constants.KEY_PAYTM_INTENT);
        String str = Constants.KEY_UPI_LINKED_BANK_ACCOUNTS;
        if (!zContains) {
            Integer numValueOf = Integer.valueOf(arrayList4.indexOf(Constants.KEY_UPI_LINKED_BANK_ACCOUNTS));
            if (numValueOf.intValue() == -1) {
                numValueOf = null;
            }
            arrayList4.add(numValueOf != null ? numValueOf.intValue() : arrayList4.size(), Constants.KEY_PAYTM_INTENT);
        }
        if (!arrayList4.contains(Constants.KEY_DISABLED_PAYMENT_OPTION)) {
            arrayList4.add(Constants.KEY_DISABLED_PAYMENT_OPTION);
        }
        if (!arrayList4.contains(Constants.MORE_PAYMENT_OPTIONS)) {
            arrayList4.add(Constants.MORE_PAYMENT_OPTIONS);
        }
        Iterator<String> it2 = arrayList4.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            String next = it2.next();
            List<PaymentInstrumentView> list9 = linkedHashMap.get(next);
            List<PaymentInstrumentView> list10 = list9;
            if (list10 == null || list10.isEmpty()) {
                str = str;
                it2 = it2;
                str = str;
                it2 = it2;
                z10 = true;
                z11 = false;
            } else {
                View viewInflate = baseInstrumentSheet.getLayoutInflater().inflate(R.layout.pg_category_instrument_view, baseInstrumentSheet.getParentView(), z11);
                baseInstrumentSheet.applySectionTopMargin(viewInflate);
                TextView textView = (TextView) viewInflate.findViewById(R.id.title_category);
                ImageView imageView = (ImageView) viewInflate.findViewById(R.id.bhim_upi_icon);
                TextView textView2 = (TextView) viewInflate.findViewById(R.id.subtext);
                boolean z12 = (StringsKt.equals(next, Constants.MORE_PAYMENT_OPTIONS, z10) || StringsKt.equals(next, Constants.KEY_DISABLED_PAYMENT_OPTION, z10)) ? false : z10;
                if (next != null) {
                    switch (next.hashCode()) {
                        case -1914243955:
                            list = list9;
                            if (next.equals(Constants.KEY_PAYTM_FEATURED)) {
                                Context context2 = baseInstrumentSheet.getContext();
                                if (context2 != null) {
                                    string = context2.getString(R.string.pg_paytm_featured);
                                } else {
                                    string = null;
                                }
                                break;
                            }
                            break;
                        case -1512292796:
                            list = list9;
                            if (next.equals(Constants.MORE_PAYMENT_OPTIONS)) {
                                string = z12 ? baseInstrumentSheet.getString(R.string.pg_more_payment_option) : baseInstrumentSheet.getString(R.string.pg_new_payment_option);
                                break;
                            }
                            break;
                        case -358620992:
                            list = list9;
                            if (next.equals(Constants.KEY_DISABLED_PAYMENT_OPTION)) {
                                string = baseInstrumentSheet.getString(R.string.pg_disabled_payment_option);
                                break;
                            }
                            break;
                        case -168716427:
                            list = list9;
                            if (next.equals(str)) {
                                Context context3 = baseInstrumentSheet.getContext();
                                if (context3 != null) {
                                    string = context3.getString(R.string.pg_upi_linked_bank_account);
                                } else {
                                    string = null;
                                }
                                break;
                            }
                            break;
                        case -63099738:
                            list = list9;
                            if (next.equals(Constants.KEY_ENACH_LINKED_BANK_ACCOUNTS)) {
                                Context context4 = baseInstrumentSheet.getContext();
                                if (context4 != null) {
                                    string = context4.getString(R.string.pg_enach_linked_bank_accounts);
                                } else {
                                    string = null;
                                }
                                break;
                            }
                            break;
                        case 230940746:
                            if (next.equals("Saved Cards")) {
                                Context context5 = baseInstrumentSheet.getContext();
                                list = list9;
                                if (context5 != null) {
                                    string = context5.getString(R.string.pg_saved_cards);
                                } else {
                                    string = null;
                                }
                            } else {
                                list = list9;
                            }
                            break;
                        default:
                            list = list9;
                            break;
                    }
                    textView.setText(string);
                    if (StringsKt.equals(next, str, true)) {
                        imageView.setVisibility(0);
                        uPILimitEnhancedStripAmount = DirectPaymentBL.getInstance().getUPILimitEnhancedStripAmount();
                        Intrinsics.checkNotNullExpressionValue(uPILimitEnhancedStripAmount, "getUPILimitEnhancedStripAmount(...)");
                        if (uPILimitEnhancedStripAmount.length() > 0) {
                            textView2.setVisibility(0);
                            context = baseInstrumentSheet.getContext();
                            if (context != null) {
                                String string2 = context.getString(R.string.pg_note);
                                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                                String string3 = context.getString(R.string.pg_enhanced_upi_limit, uPILimitEnhancedStripAmount);
                                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                SpannableString spannableString = new SpannableString(string2 + " ");
                                spannableString.setSpan(new ForegroundColorSpan(SafeColors.color(context, Kc.AAnYcst.textNoticeStrong, R.color.pg_text_notice_strong)), 0, spannableString.length(), 33);
                                spannableStringBuilder.append((CharSequence) spannableString);
                                spannableStringBuilder.append((CharSequence) string3);
                                textView2.setText(spannableStringBuilder);
                            }
                        }
                    }
                    text = textView.getText();
                    Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                    if (text.length() == 0) {
                        textView.setVisibility(8);
                    }
                    viewInflate.setTag(next);
                    if (Intrinsics.areEqual(next, Constants.KEY_PAYTM_FEATURED) || !PaymentCalcUtils.isHybridCaseAndWalletUnchecked() || list10.isEmpty()) {
                        list2 = list;
                        if (Intrinsics.areEqual(next, "Saved Cards")) {
                            Intrinsics.checkNotNull(viewInflate);
                            viewAddCategoryInstrumentView$default = addCategoryInstrumentView$default(baseInstrumentSheet, viewInflate, null, 2, null);
                            if (viewAddCategoryInstrumentView$default != null) {
                                linearLayout3 = (LinearLayout) viewAddCategoryInstrumentView$default.findViewById(R.id.ll_sub_child);
                            } else {
                                linearLayout3 = null;
                            }
                            baseInstrumentSheet.inflateSavedInstruments(list2, linearLayout3);
                            if ((DirectPaymentBL.getInstance().isLinkEMIFlow() || (DirectPaymentBL.getInstance().getCjPayMethodResponse() != null && DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody() != null && DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getLink() != null && DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getLink().getEdcEmiLinkPaymentDetail() != null)) && linkedHashMap.size() > 0) {
                                Context context6 = baseInstrumentSheet.getContext();
                                Intrinsics.checkNotNull(context6);
                                baseInstrumentSheet.addViewInScrollView(new BankCardView(context6, null, 0, 6, null).getView(), false, linearLayout3);
                                z11 = false;
                                str = str;
                                it2 = it2;
                                z10 = true;
                            }
                        } else if (Intrinsics.areEqual(next, Constants.KEY_DISABLED_PAYMENT_OPTION)) {
                            Intrinsics.checkNotNull(viewInflate);
                            viewAddDisableCategoryInstrumentView = baseInstrumentSheet.addDisableCategoryInstrumentView(viewInflate);
                            if (viewAddDisableCategoryInstrumentView != null) {
                                linearLayout2 = (LinearLayout) viewAddDisableCategoryInstrumentView.findViewById(R.id.ll_sub_child);
                            } else {
                                linearLayout2 = null;
                            }
                            baseInstrumentSheet.inflateSavedInstruments(list2, linearLayout2);
                        } else if (Intrinsics.areEqual(next, Constants.MORE_PAYMENT_OPTIONS)) {
                            Intrinsics.checkNotNull(viewInflate);
                            viewAddMorePaymentInstrumentView = baseInstrumentSheet.addMorePaymentInstrumentView(viewInflate);
                            if (viewAddMorePaymentInstrumentView != null) {
                                linearLayout = (LinearLayout) viewAddMorePaymentInstrumentView.findViewById(R.id.ll_sub_child);
                            } else {
                                linearLayout = null;
                            }
                            baseInstrumentSheet.inflateSavedInstruments(list2, linearLayout);
                        } else {
                            Intrinsics.checkNotNull(viewInflate);
                            inflateSavedInstrumentInCategory$default(baseInstrumentSheet, viewInflate, list2, null, 4, null);
                        }
                        str = str;
                        it2 = it2;
                        z10 = true;
                        z11 = false;
                    } else if (baseInstrumentSheet.isInstrumentInflatedFirstTime || DirectPaymentBL.getInstance().isPaytmWalletChecked()) {
                        ArrayList arrayList5 = new ArrayList();
                        for (Object obj4 : list) {
                            if (!(((PaymentInstrumentView) obj4) instanceof PaymentInstrumentView.WalletView)) {
                                arrayList5.add(obj4);
                            }
                        }
                        if (ExtensionsKt.isNotNullNotEmpty(arrayList5)) {
                            Intrinsics.checkNotNull(viewInflate);
                            baseInstrumentSheet = this;
                            inflateSavedInstrumentInCategory$default(baseInstrumentSheet, viewInflate, arrayList5, null, 4, null);
                        } else {
                            baseInstrumentSheet = this;
                            if (baseInstrumentSheet.walletViewList != null) {
                                Intrinsics.checkNotNull(viewInflate);
                                View viewAddCategoryInstrumentView$default2 = addCategoryInstrumentView$default(baseInstrumentSheet, viewInflate, null, 2, null);
                                if (viewAddCategoryInstrumentView$default2 != null) {
                                    viewAddCategoryInstrumentView$default2.setVisibility(8);
                                }
                            }
                        }
                        str = str;
                        it2 = it2;
                        z10 = true;
                        z11 = false;
                    } else {
                        Intrinsics.checkNotNull(viewInflate);
                        inflateSavedInstrumentInCategory$default(baseInstrumentSheet, viewInflate, list, null, 4, null);
                        linkedHashMap = linkedHashMap;
                        str = str;
                        it2 = it2;
                        z10 = true;
                        z11 = false;
                        baseInstrumentSheet = this;
                    }
                } else {
                    list = list9;
                }
                string = "";
                textView.setText(string);
                if (StringsKt.equals(next, str, true)) {
                    imageView.setVisibility(0);
                    uPILimitEnhancedStripAmount = DirectPaymentBL.getInstance().getUPILimitEnhancedStripAmount();
                    Intrinsics.checkNotNullExpressionValue(uPILimitEnhancedStripAmount, "getUPILimitEnhancedStripAmount(...)");
                    if (uPILimitEnhancedStripAmount.length() > 0) {
                        textView2.setVisibility(0);
                        context = baseInstrumentSheet.getContext();
                        if (context != null) {
                            String string4 = context.getString(R.string.pg_note);
                            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                            String string5 = context.getString(R.string.pg_enhanced_upi_limit, uPILimitEnhancedStripAmount);
                            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                            SpannableString spannableString2 = new SpannableString(string4 + " ");
                            spannableString2.setSpan(new ForegroundColorSpan(SafeColors.color(context, Kc.AAnYcst.textNoticeStrong, R.color.pg_text_notice_strong)), 0, spannableString2.length(), 33);
                            spannableStringBuilder2.append((CharSequence) spannableString2);
                            spannableStringBuilder2.append((CharSequence) string5);
                            textView2.setText(spannableStringBuilder2);
                        }
                    }
                }
                text = textView.getText();
                Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                if (text.length() == 0) {
                    textView.setVisibility(8);
                }
                viewInflate.setTag(next);
                if (Intrinsics.areEqual(next, Constants.KEY_PAYTM_FEATURED)) {
                }
                list2 = list;
                if (Intrinsics.areEqual(next, "Saved Cards")) {
                    Intrinsics.checkNotNull(viewInflate);
                    viewAddCategoryInstrumentView$default = addCategoryInstrumentView$default(baseInstrumentSheet, viewInflate, null, 2, null);
                    if (viewAddCategoryInstrumentView$default != null) {
                        linearLayout3 = (LinearLayout) viewAddCategoryInstrumentView$default.findViewById(R.id.ll_sub_child);
                    } else {
                        linearLayout3 = null;
                    }
                    baseInstrumentSheet.inflateSavedInstruments(list2, linearLayout3);
                    if (DirectPaymentBL.getInstance().isLinkEMIFlow()) {
                        Context context7 = baseInstrumentSheet.getContext();
                        Intrinsics.checkNotNull(context7);
                        baseInstrumentSheet.addViewInScrollView(new BankCardView(context7, null, 0, 6, null).getView(), false, linearLayout3);
                        z11 = false;
                        str = str;
                        it2 = it2;
                        z10 = true;
                    } else {
                        Context context8 = baseInstrumentSheet.getContext();
                        Intrinsics.checkNotNull(context8);
                        baseInstrumentSheet.addViewInScrollView(new BankCardView(context8, null, 0, 6, null).getView(), false, linearLayout3);
                        z11 = false;
                        str = str;
                        it2 = it2;
                        z10 = true;
                    }
                } else if (Intrinsics.areEqual(next, Constants.KEY_DISABLED_PAYMENT_OPTION)) {
                    Intrinsics.checkNotNull(viewInflate);
                    viewAddDisableCategoryInstrumentView = baseInstrumentSheet.addDisableCategoryInstrumentView(viewInflate);
                    if (viewAddDisableCategoryInstrumentView != null) {
                        linearLayout2 = (LinearLayout) viewAddDisableCategoryInstrumentView.findViewById(R.id.ll_sub_child);
                    } else {
                        linearLayout2 = null;
                    }
                    baseInstrumentSheet.inflateSavedInstruments(list2, linearLayout2);
                } else if (Intrinsics.areEqual(next, Constants.MORE_PAYMENT_OPTIONS)) {
                    Intrinsics.checkNotNull(viewInflate);
                    viewAddMorePaymentInstrumentView = baseInstrumentSheet.addMorePaymentInstrumentView(viewInflate);
                    if (viewAddMorePaymentInstrumentView != null) {
                        linearLayout = (LinearLayout) viewAddMorePaymentInstrumentView.findViewById(R.id.ll_sub_child);
                    } else {
                        linearLayout = null;
                    }
                    baseInstrumentSheet.inflateSavedInstruments(list2, linearLayout);
                } else {
                    Intrinsics.checkNotNull(viewInflate);
                    inflateSavedInstrumentInCategory$default(baseInstrumentSheet, viewInflate, list2, null, 4, null);
                }
                str = str;
                it2 = it2;
                z10 = true;
                z11 = false;
            }
        }
        if (linkedHashMap.containsKey("Saved Cards")) {
            return;
        }
        if ((DirectPaymentBL.getInstance().isLinkEMIFlow() || !(DirectPaymentBL.getInstance().getCjPayMethodResponse() == null || DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody() == null || DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getLink() == null || DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getLink().getEdcEmiLinkPaymentDetail() == null)) && linkedHashMap.size() > 0) {
            View viewInflate2 = baseInstrumentSheet.getLayoutInflater().inflate(R.layout.pg_category_instrument_view, (ViewGroup) baseInstrumentSheet.getParentView(), false);
            baseInstrumentSheet.applySectionTopMargin(viewInflate2);
            Intrinsics.checkNotNull(viewInflate2);
            addCategoryInstrumentView$default(baseInstrumentSheet, viewInflate2, null, 2, null);
            ((TextView) viewInflate2.findViewById(R.id.title_category)).setText("Saved Cards");
            viewInflate2.setTag("Saved Cards");
            LinearLayout linearLayout4 = (LinearLayout) viewInflate2.findViewById(R.id.ll_sub_child);
            Context context9 = baseInstrumentSheet.getContext();
            Intrinsics.checkNotNull(context9);
            baseInstrumentSheet.addViewInScrollView(new BankCardView(context9, null, 0, 6, null).getView(), false, linearLayout4);
        }
    }

    public final void inflateGridPaymentOption(List<? extends PaymentInstrumentView> gridInstruments, boolean isBorderCorner) {
        GridPaymentOptionItem gridPaymentOptionItem;
        String string;
        List<UpiOptionsModel> upiAppsInstalled;
        Intrinsics.checkNotNullParameter(gridInstruments, "gridInstruments");
        ArrayList<GridPaymentOptionItem> arrayList = new ArrayList<>();
        if (DirectPaymentBL.getInstance().isLinkEMIFlow()) {
            return;
        }
        if (DirectPaymentBL.getInstance().getCjPayMethodResponse() == null || DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody() == null || DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getLink() == null || DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getLink().getEdcEmiLinkPaymentDetail() == null) {
            GridPaymentOptionItem gridPaymentOptionItem2 = null;
            for (PaymentInstrumentView paymentInstrumentView : gridInstruments) {
                try {
                    if (paymentInstrumentView instanceof PaymentInstrumentView.CreditCardView) {
                        PaytmBaseView pgOnlyCreditCardsView = getInstruments().getPgOnlyCreditCardsView(getContext(), DirectPaymentBL.getInstance().getCjPayMethodResponse());
                        pgOnlyCreditCardsView.setInstrumentName("Credit Card");
                        if (gridPaymentOptionItem2 == null) {
                            Integer numValueOf = Integer.valueOf(R.drawable.ic_new_debit_credit_fgm);
                            Intrinsics.checkNotNull(pgOnlyCreditCardsView);
                            String string2 = getResources().getString(R.string.pg_credit);
                            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                            String string3 = getResources().getString(R.string.pg_cards);
                            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                            gridPaymentOptionItem = new GridPaymentOptionItem(numValueOf, pgOnlyCreditCardsView, string2, string3, false, null, false, null, 240, null);
                            try {
                                arrayList.add(gridPaymentOptionItem);
                                gridPaymentOptionItem2 = gridPaymentOptionItem;
                            } catch (Exception e10) {
                                e = e10;
                                gridPaymentOptionItem2 = gridPaymentOptionItem;
                                LogUtility.e(INSTANCE.getClass().getName(), String.valueOf(e.getMessage()));
                            }
                        } else {
                            arrayList.remove(gridPaymentOptionItem2);
                            if (Intrinsics.areEqual(CardEmiUtils.getCardTypeDisplayText("Debit Card"), "Credit Card")) {
                                gridPaymentOptionItem2.setPrimaryInfo(getResources().getString(R.string.pg_prepaid_Debit_and_credit));
                            } else {
                                gridPaymentOptionItem2.setPrimaryInfo(getResources().getString(R.string.pg_prepaid_and_Debit));
                            }
                            arrayList.add(gridPaymentOptionItem2);
                        }
                    } else if (paymentInstrumentView instanceof PaymentInstrumentView.DebitCardView) {
                        PaytmBaseView pgOnlyDebitCardsView = getInstruments().getPgOnlyDebitCardsView(getContext(), DirectPaymentBL.getInstance().getCjPayMethodResponse());
                        pgOnlyDebitCardsView.setInstrumentName("Debit Card");
                        if (gridPaymentOptionItem2 == null) {
                            Integer numValueOf2 = Integer.valueOf(R.drawable.ic_new_debit_credit_fgm);
                            Intrinsics.checkNotNull(pgOnlyDebitCardsView);
                            String string4 = getResources().getString(R.string.pg_prepaid_and_Debit);
                            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                            String string5 = getResources().getString(R.string.pg_cards);
                            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                            gridPaymentOptionItem = new GridPaymentOptionItem(numValueOf2, pgOnlyDebitCardsView, string4, string5, false, null, false, null, 240, null);
                            arrayList.add(gridPaymentOptionItem);
                            gridPaymentOptionItem2 = gridPaymentOptionItem;
                        } else {
                            arrayList.remove(gridPaymentOptionItem2);
                            if (Intrinsics.areEqual(CardEmiUtils.getCardTypeDisplayText("Credit Card"), "Debit Card")) {
                                gridPaymentOptionItem2.setPrimaryInfo(getResources().getString(R.string.pg_prepaid_Debit_and_credit));
                            } else {
                                gridPaymentOptionItem2.setPrimaryInfo(getResources().getString(R.string.pg_credit));
                            }
                            arrayList.add(gridPaymentOptionItem2);
                        }
                    } else if (paymentInstrumentView instanceof PaymentInstrumentView.UPIColletView) {
                        if (!PaymentCalcUtils.isUpiOverAllLimitExhaust()) {
                            boolean zIsUpiIntentEnabled = PaymentModeUtils.isUpiIntentEnabled();
                            boolean zIsUpiCollectEnabled = PaymentModeUtils.isUpiCollectEnabled();
                            boolean z10 = (zIsUpiCollectEnabled || zIsUpiIntentEnabled) ? false : true;
                            Context context = getContext();
                            boolean z11 = z10 || (context != null && (upiAppsInstalled = UpiUtils.getUpiAppsInstalled(context)) != null && upiAppsInstalled.isEmpty() && !zIsUpiCollectEnabled && zIsUpiIntentEnabled);
                            String string6 = "";
                            if (!z11 || getContext() == null) {
                                if (((PaymentInstrumentView.UPIColletView) paymentInstrumentView).getPaymentModes().getUserErrorMessage() == null || Intrinsics.areEqual(((PaymentInstrumentView.UPIColletView) paymentInstrumentView).getPaymentModes().getUserErrorMessage(), "")) {
                                    string = new Function0() { // from class: net.one97.paytm.nativesdk.paymethods.views.fragments.JQAVH
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return BaseInstrumentSheet.inflateGridPaymentOption$lambda$28(this.njNibPNp);
                                        }
                                    }.toString();
                                } else {
                                    string = ((PaymentInstrumentView.UPIColletView) paymentInstrumentView).getPaymentModes().getUserErrorMessage();
                                    Intrinsics.checkNotNull(string);
                                }
                            } else if (z10) {
                                Context context2 = getContext();
                                Intrinsics.checkNotNull(context2);
                                string = context2.getString(R.string.pg_disable_paymode_error_message);
                                Intrinsics.checkNotNull(string);
                            } else {
                                Context context3 = getContext();
                                Intrinsics.checkNotNull(context3);
                                string = context3.getString(R.string.pg_bhimp_upi_no_apps_error);
                                Intrinsics.checkNotNull(string);
                            }
                            String str = string;
                            if (zIsUpiCollectEnabled && !zIsUpiIntentEnabled) {
                                string6 = getResources().getString(R.string.pg_upi_collect_subtext);
                            }
                            PaytmBaseView upiCollectViewNew = getInstruments().getUpiCollectViewNew(getContext(), ((PaymentInstrumentView.UPIColletView) paymentInstrumentView).getPaymentModes());
                            upiCollectViewNew.setInstrumentName(SDKConstants.GA_KEY_UPI_COllECT);
                            String string7 = getResources().getString(R.string.pg_upi_label);
                            Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                            Integer numValueOf3 = Integer.valueOf(R.drawable.ic_bhim_upi_fgm);
                            Intrinsics.checkNotNull(upiCollectViewNew);
                            arrayList.add(new GridPaymentOptionItem(numValueOf3, upiCollectViewNew, string7, "", z11, str, ((PaymentInstrumentView.UPIColletView) paymentInstrumentView).getIsLimitExhaust(), string6));
                        }
                    } else if (paymentInstrumentView instanceof PaymentInstrumentView.EMIView) {
                        PaytmBaseView emiView = getInstruments().getEmiView(getContext(), ((PaymentInstrumentView.EMIView) paymentInstrumentView).getPaymentModes(), getChildFragmentManager());
                        emiView.setInstrumentName(SDKConstants.GA_KEY_EMI);
                        Integer numValueOf4 = Integer.valueOf(R.drawable.pg_emi_logo);
                        Intrinsics.checkNotNull(emiView);
                        String string8 = getResources().getString(R.string.pg_emi);
                        Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
                        String string9 = getResources().getString(R.string.pg_emi_subtext);
                        Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
                        arrayList.add(new GridPaymentOptionItem(numValueOf4, emiView, string8, "", false, null, false, string9, 112, null));
                    } else if (paymentInstrumentView instanceof PaymentInstrumentView.NetBankingView) {
                        PaytmBaseView netBankingView = getInstruments().getNetBankingView(getContext(), true, true, getChildFragmentManager());
                        netBankingView.setInstrumentName(SDKConstants.GA_KEY_NETBANKING);
                        String string10 = getResources().getString(R.string.pg_net_label);
                        Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
                        String string11 = getResources().getString(R.string.pg_banking_label);
                        Intrinsics.checkNotNullExpressionValue(string11, "getString(...)");
                        Integer numValueOf5 = Integer.valueOf(R.drawable.ic_net_banking_fgm);
                        Intrinsics.checkNotNull(netBankingView);
                        boolean isLimitExhaust = ((PaymentInstrumentView.NetBankingView) paymentInstrumentView).getIsLimitExhaust();
                        String string12 = getResources().getString(R.string.pg_nb_subtext);
                        Intrinsics.checkNotNullExpressionValue(string12, "getString(...)");
                        arrayList.add(new GridPaymentOptionItem(numValueOf5, netBankingView, string10, string11, false, null, isLimitExhaust, string12, 48, null));
                    } else if (paymentInstrumentView instanceof PaymentInstrumentView.BankMandateView) {
                        String string13 = getResources().getString(R.string.pg_subs_bank_account_label);
                        Intrinsics.checkNotNullExpressionValue(string13, "getString(...)");
                        String string14 = getResources().getString(R.string.pg_subs_e_nach_grid_label);
                        Intrinsics.checkNotNullExpressionValue(string14, "getString(...)");
                        PaytmBaseView bankMandateView = getInstruments().getBankMandateView(getContext(), getChildFragmentManager());
                        bankMandateView.setInstrumentName(SDKConstants.GA_KEY_BANK_MANDATE);
                        Integer numValueOf6 = Integer.valueOf(R.drawable.ic_nach_logo);
                        Intrinsics.checkNotNull(bankMandateView);
                        String string15 = getResources().getString(R.string.pg_nb_subtext);
                        Intrinsics.checkNotNullExpressionValue(string15, "getString(...)");
                        arrayList.add(new GridPaymentOptionItem(numValueOf6, bankMandateView, string13, string14, false, null, false, string15, 112, null));
                    }
                } catch (Exception e11) {
                    e = e11;
                }
            }
            GridPaymentOptionView gridPaymentOptionView = this.mGridPaymentOptionView;
            if (gridPaymentOptionView != null) {
                gridPaymentOptionView.setItemListener(this);
            }
            GridPaymentOptionView gridPaymentOptionView2 = this.mGridPaymentOptionView;
            if (gridPaymentOptionView2 != null) {
                gridPaymentOptionView2.setPaymentOptionList(arrayList, isBorderCorner);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:55:0x013d  */
    /* JADX WARN: Code duplicated, block: B:57:0x0141  */
    /* JADX WARN: Code duplicated, block: B:60:0x0148  */
    /* JADX WARN: Code duplicated, block: B:72:0x0173  */
    /* JADX WARN: Code duplicated, block: B:74:0x0179  */
    /* JADX WARN: Code duplicated, block: B:75:0x017f  */
    public void inflatePaymentInstruments(InstrumentsUIData instrumentsUIData) {
        BaseInstrumentSheet baseInstrumentSheet;
        GridPaymentOptionView gridPaymentOptionView;
        GridPaymentOptionView gridPaymentOptionView2;
        GridPaymentOptionView gridPaymentOptionView3;
        Intrinsics.checkNotNullParameter(instrumentsUIData, "instrumentsUIData");
        this.mStartTime = System.currentTimeMillis();
        if (DirectPaymentBL.getInstance().getCjPayMethodResponse() == null) {
            SDKUtility.logException(TAG, "Fetch Payment Response is null", new Throwable());
            return;
        }
        List<PaymentInstrumentView> linearList = instrumentsUIData.getLinearList();
        List<PaymentInstrumentView> gridList = instrumentsUIData.getGridList();
        boolean zIsFromAppInvokeOtherOption = instrumentsUIData.isFromAppInvokeOtherOption();
        if (DirectPaymentBL.getInstance().isLinkEMIFlow() && gridList != null && gridList.size() == 1 && (linearList == null || linearList.isEmpty())) {
            Intrinsics.checkNotNull(gridList);
            inflateSingleInstrument(gridList);
        } else {
            LinkedHashMap<String, List<PaymentInstrumentView>> instrumentCategory = instrumentsUIData.getInstrumentCategory();
            if (instrumentCategory == null) {
                if (linearList != null) {
                    inflateSavedInstruments$default(this, linearList, null, 2, null);
                }
                if (gridList != null) {
                    inflateGridPaymentOption(gridList, false);
                }
                if (DirectPaymentBL.getInstance().isLinkEMIFlow() || (DirectPaymentBL.getInstance().getCjPayMethodResponse() != null && DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody() != null && DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getLink() != null && DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getLink().getEdcEmiLinkPaymentDetail() != null)) {
                    Integer numValueOf = linearList != null ? Integer.valueOf(linearList.size()) : null;
                    Intrinsics.checkNotNull(numValueOf);
                    if (numValueOf.intValue() > 0) {
                        Context context = getContext();
                        Intrinsics.checkNotNull(context);
                        View view = new BankCardView(context, null, 0, 6, null).getView();
                        baseInstrumentSheet = this;
                        addViewInScrollView$default(baseInstrumentSheet, view, false, null, 4, null);
                    }
                }
                if (DirectPaymentBL.getInstance().isLinkEMIFlow() && (DirectPaymentBL.getInstance().getCjPayMethodResponse() == null || DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody() == null || DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getLink() == null || DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getLink().getEdcEmiLinkPaymentDetail() == null)) {
                    GridPaymentOptionView gridPaymentOptionView4 = baseInstrumentSheet.mGridPaymentOptionView;
                    if (gridPaymentOptionView4 != null) {
                        gridPaymentOptionView4.showHideHeader(instrumentsUIData.getShowGridHeader());
                    }
                } else {
                    gridPaymentOptionView = baseInstrumentSheet.mGridPaymentOptionView;
                    if (gridPaymentOptionView != null) {
                        gridPaymentOptionView.showHideHeader(false);
                    }
                }
                gridPaymentOptionView2 = baseInstrumentSheet.mGridPaymentOptionView;
                if (gridPaymentOptionView2 != null) {
                    gridPaymentOptionView2.resetView();
                }
                if (instrumentsUIData.getShowGridView() && !DirectPaymentBL.getInstance().isLinkEMIFlow() && (gridPaymentOptionView3 = baseInstrumentSheet.mGridPaymentOptionView) != null) {
                    ExtensionsKt.visible(gridPaymentOptionView3);
                }
                getMInstrumentsSelectionManager().resetInstruments(baseInstrumentSheet.instrumentsBaseView);
                if (baseInstrumentSheet.initialized || baseInstrumentSheet.pendingInstrumentSelection) {
                    baseInstrumentSheet.initialized = false;
                    if (baseInstrumentSheet.pendingInstrumentSelection) {
                        baseInstrumentSheet.pendingInstrumentSelection = false;
                        broadcastForNextInstrumentSelection();
                    } else {
                        baseInstrumentSheet.pendingInstrumentSelection = false;
                        selectNextInstrument$nativesdk_release();
                    }
                }
                DirectPaymentBL.getInstance().setOpeningAuto(false);
                toggleHybridTextView();
                HawkEyeEvent.getInstance(PaytmSDK.getAppContext()).logApiEvent(SDKConstants.ONLINE_PG_TRANSACTION, String.valueOf(System.currentTimeMillis() - baseInstrumentSheet.mStartTime), 200, SDKConstants.HE_INSTRUMENTS_RENDERING, SDKConstants.EventType.LocalLog);
            }
            inflateCategoryInstruments(instrumentCategory, zIsFromAppInvokeOtherOption);
            if (gridList != null) {
                inflateGridPaymentOption(gridList, true);
            }
        }
        baseInstrumentSheet = this;
        if (DirectPaymentBL.getInstance().isLinkEMIFlow()) {
            gridPaymentOptionView = baseInstrumentSheet.mGridPaymentOptionView;
            if (gridPaymentOptionView != null) {
                gridPaymentOptionView.showHideHeader(false);
            }
        } else {
            gridPaymentOptionView = baseInstrumentSheet.mGridPaymentOptionView;
            if (gridPaymentOptionView != null) {
                gridPaymentOptionView.showHideHeader(false);
            }
        }
        gridPaymentOptionView2 = baseInstrumentSheet.mGridPaymentOptionView;
        if (gridPaymentOptionView2 != null) {
            gridPaymentOptionView2.resetView();
        }
        if (instrumentsUIData.getShowGridView()) {
            ExtensionsKt.visible(gridPaymentOptionView3);
        }
        getMInstrumentsSelectionManager().resetInstruments(baseInstrumentSheet.instrumentsBaseView);
        if (baseInstrumentSheet.initialized) {
            baseInstrumentSheet.initialized = false;
            if (baseInstrumentSheet.pendingInstrumentSelection) {
                baseInstrumentSheet.pendingInstrumentSelection = false;
                broadcastForNextInstrumentSelection();
            } else {
                baseInstrumentSheet.pendingInstrumentSelection = false;
                selectNextInstrument$nativesdk_release();
            }
        } else {
            baseInstrumentSheet.initialized = false;
            if (baseInstrumentSheet.pendingInstrumentSelection) {
                baseInstrumentSheet.pendingInstrumentSelection = false;
                broadcastForNextInstrumentSelection();
            } else {
                baseInstrumentSheet.pendingInstrumentSelection = false;
                selectNextInstrument$nativesdk_release();
            }
        }
        DirectPaymentBL.getInstance().setOpeningAuto(false);
        toggleHybridTextView();
        HawkEyeEvent.getInstance(PaytmSDK.getAppContext()).logApiEvent(SDKConstants.ONLINE_PG_TRANSACTION, String.valueOf(System.currentTimeMillis() - baseInstrumentSheet.mStartTime), 200, SDKConstants.HE_INSTRUMENTS_RENDERING, SDKConstants.EventType.LocalLog);
    }

    public final void inflateSavedInstruments(List<? extends PaymentInstrumentView> listSavedInstruments, ViewGroup viewGroup) {
        View view;
        PaytmBaseView paytmBaseView;
        Intrinsics.checkNotNullParameter(listSavedInstruments, "listSavedInstruments");
        PaytmBaseView pgOnlyCreditCardsView = null;
        for (PaymentInstrumentView paymentInstrumentView : listSavedInstruments) {
            try {
                boolean z10 = false;
                if (paymentInstrumentView instanceof PaymentInstrumentView.WalletView) {
                    if (this.walletView == null || (DirectPaymentBL.getInstance().isSubsCriptionFlow() && !PaymentCalcUtils.getFlowTypeWallet().equals("ADDANDPAY") && DirectPaymentBL.getInstance().isUpiOnBoarded())) {
                        this.walletInstrument = (PaymentInstrumentView.WalletView) paymentInstrumentView;
                        this.walletView = getInstruments().getWalletView(getContext(), ((PaymentInstrumentView.WalletView) paymentInstrumentView).getPaymentModes(), ((PaymentInstrumentView.WalletView) paymentInstrumentView).getIsInstrumentValid() && !paymentInstrumentView.getIsDisabled(), getMInstrumentsSelectionManager());
                    }
                    PaytmBaseView paytmBaseView2 = this.walletView;
                    if (paytmBaseView2 != null && !paytmBaseView2.isBroadcastRegistered() && (paytmBaseView = this.walletView) != null) {
                        paytmBaseView.registerBroadcast();
                        Unit unit = Unit.INSTANCE;
                    }
                    PaytmBaseView paytmBaseView3 = this.walletView;
                    if (paytmBaseView3 != null) {
                        paytmBaseView3.setInstrumentName(SDKConstants.GA_KEY_BALANCE);
                        Unit unit2 = Unit.INSTANCE;
                    }
                    PaytmBaseView paytmBaseView4 = this.walletView;
                    if (paytmBaseView4 != null) {
                        paytmBaseView4.setId(((PaymentInstrumentView.WalletView) paymentInstrumentView).getDisplayname());
                        Unit unit3 = Unit.INSTANCE;
                    }
                    PaytmBaseView paytmBaseView5 = this.walletView;
                    Intrinsics.checkNotNull(paytmBaseView5);
                    addInstrument(paytmBaseView5);
                    int iIndexOf = listSavedInstruments.indexOf(paymentInstrumentView);
                    PaytmBaseView paytmBaseView6 = this.walletView;
                    if (paytmBaseView6 != null && (view = paytmBaseView6.getView()) != null) {
                        addViewInScrollView(view, this.paytmBalanceInCategory && shouldShowSeparator(listSavedInstruments, paymentInstrumentView), viewGroup);
                        Unit unit4 = Unit.INSTANCE;
                    }
                    PaytmBaseView paytmBaseView7 = this.walletView;
                    WalletView walletView = paytmBaseView7 instanceof WalletView ? (WalletView) paytmBaseView7 : null;
                    if (walletView != null) {
                        if (!this.paytmBalanceInCategory && PaymentCalcUtils.isHybridCaseAndWalletUnchecked() && iIndexOf <= 0) {
                            z10 = true;
                        }
                        walletView.showHideBorder(z10);
                        Unit unit5 = Unit.INSTANCE;
                    }
                    this.isWalletValid = ((PaymentInstrumentView.WalletView) paymentInstrumentView).getIsInstrumentValid();
                    Unit unit6 = Unit.INSTANCE;
                } else if (paymentInstrumentView instanceof PaymentInstrumentView.UPIWalletView) {
                    PaytmBaseView uPIWalletView = getInstruments().getUPIWalletView(getContext(), ((PaymentInstrumentView.UPIWalletView) paymentInstrumentView).getPaymentModes());
                    uPIWalletView.setInstrumentName(SDKConstants.GA_KEY_UPI_WALLET);
                    Intrinsics.checkNotNull(uPIWalletView);
                    addInstrument(uPIWalletView);
                    applyLastUsedTag(uPIWalletView.getView(), paymentInstrumentView);
                    applyUpiIconForPaytmFeatured(uPIWalletView.getView(), viewGroup);
                    View view2 = uPIWalletView.getView();
                    Intrinsics.checkNotNullExpressionValue(view2, "getView(...)");
                    addViewInScrollView(view2, shouldShowSeparator(listSavedInstruments, paymentInstrumentView), viewGroup);
                    Unit unit7 = Unit.INSTANCE;
                } else if (paymentInstrumentView instanceof PaymentInstrumentView.UPICircleView) {
                    Objects.toString(paymentInstrumentView);
                    PaytmBaseView uPICircleView = getInstruments().getUPICircleView(getContext(), ((PaymentInstrumentView.UPICircleView) paymentInstrumentView).getPaymentModes(), ((PaymentInstrumentView.UPICircleView) paymentInstrumentView).getVpaDetails());
                    uPICircleView.setInstrumentName(SDKConstants.GA_KEY_UPI_CIRCLE);
                    UpiCircleView upiCircleView = uPICircleView instanceof UpiCircleView ? (UpiCircleView) uPICircleView : null;
                    if (upiCircleView != null) {
                        upiCircleView.setLastUsed(paymentInstrumentView.getIsLastUsed());
                        Unit unit8 = Unit.INSTANCE;
                    }
                    Intrinsics.checkNotNull(uPICircleView);
                    addInstrument(uPICircleView);
                    View view3 = uPICircleView.getView();
                    Intrinsics.checkNotNullExpressionValue(view3, "getView(...)");
                    addViewInScrollView(view3, shouldShowSeparator(listSavedInstruments, paymentInstrumentView), viewGroup);
                    Unit unit9 = Unit.INSTANCE;
                } else if (paymentInstrumentView instanceof PaymentInstrumentView.SavedMandateView) {
                    PaytmBaseView savedMandateView = getInstruments().getSavedMandateView(getContext(), ((PaymentInstrumentView.SavedMandateView) paymentInstrumentView).getPaymentModes(), ((PaymentInstrumentView.SavedMandateView) paymentInstrumentView).getSavedMandateBanksItem(), viewGroup);
                    savedMandateView.setInstrumentName(SDKConstants.GA_KEY_BANK_MANDATE);
                    savedMandateView.setId(((PaymentInstrumentView.SavedMandateView) paymentInstrumentView).getDisplayname());
                    Intrinsics.checkNotNull(savedMandateView);
                    addInstrument(savedMandateView);
                    View view4 = savedMandateView.getView();
                    Intrinsics.checkNotNullExpressionValue(view4, "getView(...)");
                    addViewInScrollView(view4, shouldShowSeparator(listSavedInstruments, paymentInstrumentView), viewGroup);
                    Unit unit10 = Unit.INSTANCE;
                } else if (paymentInstrumentView instanceof PaymentInstrumentView.GiftVoucher) {
                    if (this.giftVoucher == null) {
                        this.giftVoucher = getInstruments().getGiftVoucherView(this, getContext(), ((PaymentInstrumentView.GiftVoucher) paymentInstrumentView).getPaymentModes(), Boolean.valueOf(((PaymentInstrumentView.GiftVoucher) paymentInstrumentView).getIsInstrumentValid()));
                    }
                    PaytmBaseView paytmBaseView8 = this.giftVoucher;
                    Intrinsics.checkNotNull(paytmBaseView8);
                    addInstrument(paytmBaseView8);
                    PaytmBaseView paytmBaseView9 = this.giftVoucher;
                    Intrinsics.checkNotNull(paytmBaseView9);
                    View view5 = paytmBaseView9.getView();
                    Intrinsics.checkNotNullExpressionValue(view5, "getView(...)");
                    addViewInScrollView(view5, shouldShowSeparator(listSavedInstruments, paymentInstrumentView), viewGroup);
                    PaytmBaseView paytmBaseView10 = this.giftVoucher;
                    Intrinsics.checkNotNull(paytmBaseView10);
                    paytmBaseView10.setInstrumentName("Gift Voucher");
                    PaytmBaseView paytmBaseView11 = this.giftVoucher;
                    if (paytmBaseView11 != null) {
                        paytmBaseView11.setId(((PaymentInstrumentView.GiftVoucher) paymentInstrumentView).getDisplayname());
                        Unit unit11 = Unit.INSTANCE;
                    }
                } else if (paymentInstrumentView instanceof PaymentInstrumentView.UPIPushView) {
                    PaytmBaseView upiPushViewSingle = getInstruments().getUpiPushViewSingle(getContext(), ((PaymentInstrumentView.UPIPushView) paymentInstrumentView).getVpaDetails(), ((PaymentInstrumentView.UPIPushView) paymentInstrumentView).getPaymentModes(), viewGroup);
                    upiPushViewSingle.setId(((PaymentInstrumentView.UPIPushView) paymentInstrumentView).getVpaDetails().getVpaId());
                    Intrinsics.checkNotNull(upiPushViewSingle);
                    addInstrument(upiPushViewSingle);
                    applyLastUsedTag(upiPushViewSingle.getView(), paymentInstrumentView);
                    applyUpiIconForPaytmFeatured(upiPushViewSingle.getView(), viewGroup);
                    View view6 = upiPushViewSingle.getView();
                    Intrinsics.checkNotNullExpressionValue(view6, "getView(...)");
                    addViewInScrollView(view6, shouldShowSeparator(listSavedInstruments, paymentInstrumentView), viewGroup);
                    Unit unit12 = Unit.INSTANCE;
                } else if (paymentInstrumentView instanceof PaymentInstrumentView.UpiOnboardingView) {
                    UpiOnboardingView upiOnboardingView = new UpiOnboardingView(getContext(), getInstruments(), viewGroup);
                    upiOnboardingView.setInstrumentName(SDKConstants.GA_KEY_UPI_ONBOARDING);
                    addInstrument(upiOnboardingView);
                    View view7 = upiOnboardingView.getUpiOnBoardingView().getView();
                    Intrinsics.checkNotNullExpressionValue(view7, "getView(...)");
                    addViewInScrollView(view7, shouldShowSeparator(listSavedInstruments, paymentInstrumentView), viewGroup);
                    Unit unit13 = Unit.INSTANCE;
                } else if (paymentInstrumentView instanceof PaymentInstrumentView.UpiCCOnboardingView) {
                    Context context = getContext();
                    if (context != null) {
                        UPICCOnBoardingView uPICCOnBoardingView = new UPICCOnBoardingView(context, getInstruments());
                        uPICCOnBoardingView.setInstrumentName(SDKConstants.GA_KEY_UPI_ONBOARDING);
                        addInstrument(uPICCOnBoardingView);
                        View view8 = uPICCOnBoardingView.getUPICCOnBoardingView().getView();
                        Intrinsics.checkNotNullExpressionValue(view8, "getView(...)");
                        addViewInScrollView(view8, shouldShowSeparator(listSavedInstruments, paymentInstrumentView), viewGroup);
                        Unit unit14 = Unit.INSTANCE;
                    }
                } else if (paymentInstrumentView instanceof PaymentInstrumentView.PaytmBankView) {
                    PaytmBaseView paytmPaymentsBankView = new Instruments(this.cashierInstrumentCom).getPaytmPaymentsBankView(getContext(), ((PaymentInstrumentView.PaytmBankView) paymentInstrumentView).getPaymentModes(), true, false);
                    this.ppblView = paytmPaymentsBankView;
                    if (paytmPaymentsBankView != null) {
                        paytmPaymentsBankView.setInstrumentName("Payments Bank");
                        Unit unit15 = Unit.INSTANCE;
                    }
                    PaytmBaseView paytmBaseView12 = this.ppblView;
                    if (paytmBaseView12 != null) {
                        paytmBaseView12.setId(((PaymentInstrumentView.PaytmBankView) paymentInstrumentView).getDisplayname());
                        Unit unit16 = Unit.INSTANCE;
                    }
                    PaytmBaseView paytmBaseView13 = this.ppblView;
                    Intrinsics.checkNotNull(paytmBaseView13);
                    addInstrument(paytmBaseView13);
                    PaytmBaseView paytmBaseView14 = this.ppblView;
                    applyLastUsedTag(paytmBaseView14 != null ? paytmBaseView14.getView() : null, paymentInstrumentView);
                    PaytmBaseView paytmBaseView15 = this.ppblView;
                    View view9 = paytmBaseView15 != null ? paytmBaseView15.getView() : null;
                    Intrinsics.checkNotNull(view9);
                    addViewInScrollView(view9, shouldShowSeparator(listSavedInstruments, paymentInstrumentView), viewGroup);
                    Unit unit17 = Unit.INSTANCE;
                } else if (paymentInstrumentView instanceof PaymentInstrumentView.PostpaidView) {
                    PaytmBaseView paytmPaymentsBankView2 = new Instruments(this.cashierInstrumentCom).getPaytmPaymentsBankView(getContext(), ((PaymentInstrumentView.PostpaidView) paymentInstrumentView).getPaymentModes(), true, true);
                    paytmPaymentsBankView2.setInstrumentName(SDKConstants.GA_KEY_POSTPAID);
                    paytmPaymentsBankView2.setId(((PaymentInstrumentView.PostpaidView) paymentInstrumentView).getDisplayname());
                    Intrinsics.checkNotNull(paytmPaymentsBankView2);
                    addInstrument(paytmPaymentsBankView2);
                    applyLastUsedTag(paytmPaymentsBankView2.getView(), paymentInstrumentView);
                    View view10 = paytmPaymentsBankView2.getView();
                    Intrinsics.checkNotNullExpressionValue(view10, "getView(...)");
                    addViewInScrollView(view10, shouldShowSeparator(listSavedInstruments, paymentInstrumentView), viewGroup);
                    Unit unit18 = Unit.INSTANCE;
                } else if (paymentInstrumentView instanceof PaymentInstrumentView.SavedCardView) {
                    PaytmBaseView savedCardView = getInstruments().getSavedCardView(getContext(), ((PaymentInstrumentView.SavedCardView) paymentInstrumentView).getSavedInstrument(), false, viewGroup);
                    Intrinsics.checkNotNull(savedCardView, "null cannot be cast to non-null type net.one97.paytm.nativesdk.instruments.savedCard.view.SavedCardView");
                    ((SavedCardView) savedCardView).setOnConvertEmiClickListener(new OnConvertEmiClickListener() { // from class: net.one97.paytm.nativesdk.paymethods.views.fragments.RFQ3AA8
                        @Override // net.one97.paytm.nativesdk.instruments.savedCard.listeners.OnConvertEmiClickListener
                        public final void onClick() {
                            this.eszJ2B0a.inflateBottomSheetWithEmiView();
                        }
                    });
                    addInstrument(savedCardView);
                    applyLastUsedTag(((SavedCardView) savedCardView).getView(), paymentInstrumentView);
                    View view11 = ((SavedCardView) savedCardView).getView();
                    Intrinsics.checkNotNullExpressionValue(view11, "getView(...)");
                    addViewInScrollView(view11, shouldShowSeparator(listSavedInstruments, paymentInstrumentView), viewGroup);
                    Unit unit19 = Unit.INSTANCE;
                } else if (paymentInstrumentView instanceof PaymentInstrumentView.AOAView) {
                    PaytmBaseView aoaWalletView = getInstruments().getAoaWalletView(getContext());
                    Intrinsics.checkNotNull(aoaWalletView);
                    addInstrument(aoaWalletView);
                    View view12 = aoaWalletView.getView();
                    Intrinsics.checkNotNullExpressionValue(view12, "getView(...)");
                    addViewInScrollView(view12, shouldShowSeparator(listSavedInstruments, paymentInstrumentView), viewGroup);
                    aoaWalletView.setInstrumentName(SDKConstants.GA_KEY_AOA_WALLET);
                    Unit unit20 = Unit.INSTANCE;
                } else if (paymentInstrumentView instanceof PaymentInstrumentView.PaytmIntentView) {
                    PaytmBaseView paytmIntentView = getInstruments().getPaytmIntentView(getContext(), ((PaymentInstrumentView.PaytmIntentView) paymentInstrumentView).getPaymentModes());
                    if (!MerchantBL.getMerchantInstance().getSupressUpiAppsFlag()) {
                        Intrinsics.checkNotNull(paytmIntentView);
                        addInstrument(paytmIntentView);
                        View view13 = paytmIntentView.getView();
                        Intrinsics.checkNotNullExpressionValue(view13, "getView(...)");
                        addViewInScrollView(view13, false, viewGroup);
                    }
                    Unit unit21 = Unit.INSTANCE;
                } else if (paymentInstrumentView instanceof PaymentInstrumentView.NetBankingView) {
                    PaytmBaseView netBankingView = getInstruments().getNetBankingView(getContext(), true, true, getChildFragmentManager());
                    Intrinsics.checkNotNull(netBankingView);
                    addInstrument(netBankingView);
                    View view14 = netBankingView.getView();
                    Intrinsics.checkNotNullExpressionValue(view14, "getView(...)");
                    addViewInScrollView(view14, !Intrinsics.areEqual(CollectionsKt.last((List) listSavedInstruments), paymentInstrumentView), viewGroup);
                    ((NetBankingView) netBankingView).netBankingViewModel.netBankingBankListVisiblity.set(8);
                    Unit unit22 = Unit.INSTANCE;
                } else if (paymentInstrumentView instanceof PaymentInstrumentView.ThirdPartyWalletView) {
                    PaytmBaseView thirdPartyWalletView = getInstruments().getThirdPartyWalletView(getContext(), getChildFragmentManager());
                    Intrinsics.checkNotNull(thirdPartyWalletView);
                    addInstrument(thirdPartyWalletView);
                    View view15 = thirdPartyWalletView.getView();
                    Intrinsics.checkNotNullExpressionValue(view15, "getView(...)");
                    addViewInScrollView(view15, !Intrinsics.areEqual(CollectionsKt.last((List) listSavedInstruments), paymentInstrumentView), viewGroup);
                    Unit unit23 = Unit.INSTANCE;
                } else if (paymentInstrumentView instanceof PaymentInstrumentView.CreditCardView) {
                    if (pgOnlyCreditCardsView == null) {
                        pgOnlyCreditCardsView = getInstruments().getPgOnlyCreditCardsView(getContext(), DirectPaymentBL.getInstance().getCjPayMethodResponse());
                        Intrinsics.checkNotNull(pgOnlyCreditCardsView);
                        addInstrument(pgOnlyCreditCardsView);
                        View view16 = pgOnlyCreditCardsView.getView();
                        Intrinsics.checkNotNullExpressionValue(view16, "getView(...)");
                        addViewInScrollView(view16, shouldShowCardSeparator(listSavedInstruments, paymentInstrumentView), viewGroup);
                        Intrinsics.checkNotNull(pgOnlyCreditCardsView, "null cannot be cast to non-null type net.one97.paytm.nativesdk.instruments.debitCreditcard.view.DebitCreditCreditCardsView");
                        ((DebitCreditCreditCardsView) pgOnlyCreditCardsView).setPrimaryInfo(getResources().getString(R.string.pg_credit_and_debit_cards));
                    } else {
                        ((DebitCreditCreditCardsView) pgOnlyCreditCardsView).setPrimaryInfo(getResources().getString(R.string.pg_credit_and_debit_cards));
                    }
                    Unit unit24 = Unit.INSTANCE;
                } else if (paymentInstrumentView instanceof PaymentInstrumentView.DebitCardView) {
                    if (pgOnlyCreditCardsView == null) {
                        pgOnlyCreditCardsView = getInstruments().getPgOnlyDebitCardsView(getContext(), DirectPaymentBL.getInstance().getCjPayMethodResponse());
                        Intrinsics.checkNotNull(pgOnlyCreditCardsView);
                        addInstrument(pgOnlyCreditCardsView);
                        View view17 = pgOnlyCreditCardsView.getView();
                        Intrinsics.checkNotNullExpressionValue(view17, "getView(...)");
                        addViewInScrollView(view17, shouldShowCardSeparator(listSavedInstruments, paymentInstrumentView), viewGroup);
                        Intrinsics.checkNotNull(pgOnlyCreditCardsView, "null cannot be cast to non-null type net.one97.paytm.nativesdk.instruments.debitCreditcard.view.DebitCreditCreditCardsView");
                        ((DebitCreditCreditCardsView) pgOnlyCreditCardsView).setPrimaryInfo(getResources().getString(R.string.pg_credit_and_debit_cards));
                    } else {
                        ((DebitCreditCreditCardsView) pgOnlyCreditCardsView).setPrimaryInfo(getResources().getString(R.string.pg_credit_and_debit_cards));
                    }
                    Unit unit25 = Unit.INSTANCE;
                } else if (paymentInstrumentView instanceof PaymentInstrumentView.EMIView) {
                    PaytmBaseView emiIntrumentSheetView = getInstruments().getEmiIntrumentSheetView(getContext());
                    Intrinsics.checkNotNull(emiIntrumentSheetView, "null cannot be cast to non-null type net.one97.paytm.nativesdk.instruments.emi.view.EmiInstrumentSheetView");
                    ((EmiInstrumentSheetView) emiIntrumentSheetView).setOnConvertEmiClickListener(new OnConvertEmiClickListener() { // from class: net.one97.paytm.nativesdk.paymethods.views.fragments.LNd998w
                        @Override // net.one97.paytm.nativesdk.instruments.savedCard.listeners.OnConvertEmiClickListener
                        public final void onClick() {
                            this.eszJ2B0a.inflateBottomSheetWithEmiView();
                        }
                    });
                    addInstrument(emiIntrumentSheetView);
                    View view18 = ((EmiInstrumentSheetView) emiIntrumentSheetView).getView();
                    Intrinsics.checkNotNullExpressionValue(view18, "getView(...)");
                    addViewInScrollView(view18, !Intrinsics.areEqual(CollectionsKt.last((List) listSavedInstruments), paymentInstrumentView), viewGroup);
                    Unit unit26 = Unit.INSTANCE;
                } else if (paymentInstrumentView instanceof PaymentInstrumentView.UPIColletView) {
                    PaytmBaseView upiCollectViewNew = getInstruments().getUpiCollectViewNew(getContext(), ((PaymentInstrumentView.UPIColletView) paymentInstrumentView).getPaymentModes());
                    Intrinsics.checkNotNull(upiCollectViewNew);
                    addInstrument(upiCollectViewNew);
                    View view19 = upiCollectViewNew.getView();
                    Intrinsics.checkNotNullExpressionValue(view19, "getView(...)");
                    addViewInScrollView(view19, !Intrinsics.areEqual(CollectionsKt.last((List) listSavedInstruments), paymentInstrumentView), viewGroup);
                    Unit unit27 = Unit.INSTANCE;
                } else if (paymentInstrumentView instanceof PaymentInstrumentView.BankMandateView) {
                    PaytmBaseView bankMandateInstrumentSheetView = getInstruments().getBankMandateInstrumentSheetView(getContext());
                    Intrinsics.checkNotNull(bankMandateInstrumentSheetView, "null cannot be cast to non-null type net.one97.paytm.nativesdk.bank_mandate.view.BankMandateInstrumentSheetView");
                    ((BankMandateInstrumentSheetView) bankMandateInstrumentSheetView).setOnConvertBankMandateClickListener(new OnConvertBankMandateClickListener() { // from class: net.one97.paytm.nativesdk.paymethods.views.fragments.N1vNRFSd
                        @Override // net.one97.paytm.nativesdk.bank_mandate.listeners.OnConvertBankMandateClickListener
                        public final void onClick() {
                            this.eszJ2B0a.inflateBottomSheetWithBankMandateView();
                        }
                    });
                    addInstrument(bankMandateInstrumentSheetView);
                    View view20 = ((BankMandateInstrumentSheetView) bankMandateInstrumentSheetView).getView();
                    Intrinsics.checkNotNullExpressionValue(view20, "getView(...)");
                    addViewInScrollView(view20, !Intrinsics.areEqual(CollectionsKt.last((List) listSavedInstruments), paymentInstrumentView), viewGroup);
                    Unit unit28 = Unit.INSTANCE;
                } else if (paymentInstrumentView instanceof PaymentInstrumentView.NetBankingView) {
                    PaytmBaseView netBankingView2 = getInstruments().getNetBankingView(getContext(), true, true, getChildFragmentManager());
                    Intrinsics.checkNotNull(netBankingView2);
                    addInstrument(netBankingView2);
                    View view21 = netBankingView2.getView();
                    Intrinsics.checkNotNullExpressionValue(view21, "getView(...)");
                    addViewInScrollView(view21, !Intrinsics.areEqual(CollectionsKt.last((List) listSavedInstruments), paymentInstrumentView), viewGroup);
                    ((NetBankingView) netBankingView2).netBankingViewModel.netBankingBankListVisiblity.set(8);
                    Unit unit29 = Unit.INSTANCE;
                } else if (paymentInstrumentView instanceof PaymentInstrumentView.CreditCardView) {
                    if (pgOnlyCreditCardsView == null) {
                        pgOnlyCreditCardsView = getInstruments().getPgOnlyCreditCardsView(getContext(), DirectPaymentBL.getInstance().getCjPayMethodResponse());
                        Intrinsics.checkNotNull(pgOnlyCreditCardsView);
                        addInstrument(pgOnlyCreditCardsView);
                        View view22 = pgOnlyCreditCardsView.getView();
                        Intrinsics.checkNotNullExpressionValue(view22, "getView(...)");
                        addViewInScrollView(view22, shouldShowCardSeparator(listSavedInstruments, paymentInstrumentView), viewGroup);
                        Intrinsics.checkNotNull(pgOnlyCreditCardsView, "null cannot be cast to non-null type net.one97.paytm.nativesdk.instruments.debitCreditcard.view.DebitCreditCreditCardsView");
                        ((DebitCreditCreditCardsView) pgOnlyCreditCardsView).setPrimaryInfo(getResources().getString(R.string.pg_credit_and_debit_cards));
                    } else {
                        ((DebitCreditCreditCardsView) pgOnlyCreditCardsView).setPrimaryInfo(getResources().getString(R.string.pg_credit_and_debit_cards));
                    }
                    Unit unit30 = Unit.INSTANCE;
                } else if (paymentInstrumentView instanceof PaymentInstrumentView.DebitCardView) {
                    if (pgOnlyCreditCardsView == null) {
                        pgOnlyCreditCardsView = getInstruments().getPgOnlyDebitCardsView(getContext(), DirectPaymentBL.getInstance().getCjPayMethodResponse());
                        Intrinsics.checkNotNull(pgOnlyCreditCardsView);
                        addInstrument(pgOnlyCreditCardsView);
                        View view23 = pgOnlyCreditCardsView.getView();
                        Intrinsics.checkNotNullExpressionValue(view23, "getView(...)");
                        addViewInScrollView(view23, shouldShowCardSeparator(listSavedInstruments, paymentInstrumentView), viewGroup);
                        Intrinsics.checkNotNull(pgOnlyCreditCardsView, "null cannot be cast to non-null type net.one97.paytm.nativesdk.instruments.debitCreditcard.view.DebitCreditCreditCardsView");
                        ((DebitCreditCreditCardsView) pgOnlyCreditCardsView).setPrimaryInfo(getResources().getString(R.string.pg_credit_and_debit_cards));
                    } else {
                        ((DebitCreditCreditCardsView) pgOnlyCreditCardsView).setPrimaryInfo(getResources().getString(R.string.pg_credit_and_debit_cards));
                    }
                    Unit unit31 = Unit.INSTANCE;
                } else if (paymentInstrumentView instanceof PaymentInstrumentView.EMIView) {
                    PaytmBaseView emiIntrumentSheetView2 = getInstruments().getEmiIntrumentSheetView(getContext());
                    Intrinsics.checkNotNull(emiIntrumentSheetView2, "null cannot be cast to non-null type net.one97.paytm.nativesdk.instruments.emi.view.EmiInstrumentSheetView");
                    ((EmiInstrumentSheetView) emiIntrumentSheetView2).setOnConvertEmiClickListener(new OnConvertEmiClickListener() { // from class: net.one97.paytm.nativesdk.paymethods.views.fragments.XbU7b
                        @Override // net.one97.paytm.nativesdk.instruments.savedCard.listeners.OnConvertEmiClickListener
                        public final void onClick() {
                            this.eszJ2B0a.inflateBottomSheetWithEmiView();
                        }
                    });
                    addInstrument(emiIntrumentSheetView2);
                    View view24 = ((EmiInstrumentSheetView) emiIntrumentSheetView2).getView();
                    Intrinsics.checkNotNullExpressionValue(view24, "getView(...)");
                    addViewInScrollView(view24, !Intrinsics.areEqual(CollectionsKt.last((List) listSavedInstruments), paymentInstrumentView), viewGroup);
                    Unit unit32 = Unit.INSTANCE;
                } else if (paymentInstrumentView instanceof PaymentInstrumentView.UPIColletView) {
                    PaytmBaseView upiCollectViewNew2 = getInstruments().getUpiCollectViewNew(getContext(), ((PaymentInstrumentView.UPIColletView) paymentInstrumentView).getPaymentModes());
                    Intrinsics.checkNotNull(upiCollectViewNew2);
                    addInstrument(upiCollectViewNew2);
                    View view25 = upiCollectViewNew2.getView();
                    Intrinsics.checkNotNullExpressionValue(view25, "getView(...)");
                    addViewInScrollView(view25, !Intrinsics.areEqual(CollectionsKt.last((List) listSavedInstruments), paymentInstrumentView), viewGroup);
                    Unit unit33 = Unit.INSTANCE;
                } else if (paymentInstrumentView instanceof PaymentInstrumentView.BankMandateView) {
                    PaytmBaseView bankMandateInstrumentSheetView2 = getInstruments().getBankMandateInstrumentSheetView(getContext());
                    Intrinsics.checkNotNull(bankMandateInstrumentSheetView2, "null cannot be cast to non-null type net.one97.paytm.nativesdk.bank_mandate.view.BankMandateInstrumentSheetView");
                    ((BankMandateInstrumentSheetView) bankMandateInstrumentSheetView2).setOnConvertBankMandateClickListener(new OnConvertBankMandateClickListener() { // from class: net.one97.paytm.nativesdk.paymethods.views.fragments.W7Cnq5
                        @Override // net.one97.paytm.nativesdk.bank_mandate.listeners.OnConvertBankMandateClickListener
                        public final void onClick() {
                            this.eszJ2B0a.inflateBottomSheetWithBankMandateView();
                        }
                    });
                    addInstrument(bankMandateInstrumentSheetView2);
                    View view26 = ((BankMandateInstrumentSheetView) bankMandateInstrumentSheetView2).getView();
                    Intrinsics.checkNotNullExpressionValue(view26, "getView(...)");
                    addViewInScrollView(view26, !Intrinsics.areEqual(CollectionsKt.last((List) listSavedInstruments), paymentInstrumentView), viewGroup);
                    Unit unit34 = Unit.INSTANCE;
                } else if (paymentInstrumentView instanceof PaymentInstrumentView.NetBankingView) {
                    PaytmBaseView netBankingView3 = getInstruments().getNetBankingView(getContext(), true, true, getChildFragmentManager());
                    Intrinsics.checkNotNull(netBankingView3);
                    addInstrument(netBankingView3);
                    View view27 = netBankingView3.getView();
                    Intrinsics.checkNotNullExpressionValue(view27, "getView(...)");
                    addViewInScrollView(view27, !Intrinsics.areEqual(CollectionsKt.last((List) listSavedInstruments), paymentInstrumentView), viewGroup);
                    ((NetBankingView) netBankingView3).netBankingViewModel.netBankingBankListVisiblity.set(8);
                    Unit unit35 = Unit.INSTANCE;
                } else if (paymentInstrumentView instanceof PaymentInstrumentView.CreditCardView) {
                    if (pgOnlyCreditCardsView == null) {
                        pgOnlyCreditCardsView = getInstruments().getPgOnlyCreditCardsView(getContext(), DirectPaymentBL.getInstance().getCjPayMethodResponse());
                        Intrinsics.checkNotNull(pgOnlyCreditCardsView);
                        addInstrument(pgOnlyCreditCardsView);
                        View view28 = pgOnlyCreditCardsView.getView();
                        Intrinsics.checkNotNullExpressionValue(view28, "getView(...)");
                        addViewInScrollView(view28, !Intrinsics.areEqual(CollectionsKt.last((List) listSavedInstruments), paymentInstrumentView), viewGroup);
                        Intrinsics.checkNotNull(pgOnlyCreditCardsView, "null cannot be cast to non-null type net.one97.paytm.nativesdk.instruments.debitCreditcard.view.DebitCreditCreditCardsView");
                        ((DebitCreditCreditCardsView) pgOnlyCreditCardsView).setPrimaryInfo(getResources().getString(R.string.pg_credit_and_debit_cards));
                    } else {
                        ((DebitCreditCreditCardsView) pgOnlyCreditCardsView).setPrimaryInfo(getResources().getString(R.string.pg_credit_and_debit_cards));
                    }
                    Unit unit36 = Unit.INSTANCE;
                } else if (paymentInstrumentView instanceof PaymentInstrumentView.DebitCardView) {
                    if (pgOnlyCreditCardsView == null) {
                        pgOnlyCreditCardsView = getInstruments().getPgOnlyDebitCardsView(getContext(), DirectPaymentBL.getInstance().getCjPayMethodResponse());
                        Intrinsics.checkNotNull(pgOnlyCreditCardsView);
                        addInstrument(pgOnlyCreditCardsView);
                        View view29 = pgOnlyCreditCardsView.getView();
                        Intrinsics.checkNotNullExpressionValue(view29, "getView(...)");
                        addViewInScrollView(view29, !Intrinsics.areEqual(CollectionsKt.last((List) listSavedInstruments), paymentInstrumentView), viewGroup);
                        Intrinsics.checkNotNull(pgOnlyCreditCardsView, "null cannot be cast to non-null type net.one97.paytm.nativesdk.instruments.debitCreditcard.view.DebitCreditCreditCardsView");
                        ((DebitCreditCreditCardsView) pgOnlyCreditCardsView).setPrimaryInfo(getResources().getString(R.string.pg_credit_and_debit_cards));
                    } else {
                        ((DebitCreditCreditCardsView) pgOnlyCreditCardsView).setPrimaryInfo(getResources().getString(R.string.pg_credit_and_debit_cards));
                    }
                    Unit unit37 = Unit.INSTANCE;
                } else if (paymentInstrumentView instanceof PaymentInstrumentView.EMIView) {
                    PaytmBaseView emiIntrumentSheetView3 = getInstruments().getEmiIntrumentSheetView(getContext());
                    Intrinsics.checkNotNull(emiIntrumentSheetView3, "null cannot be cast to non-null type net.one97.paytm.nativesdk.instruments.emi.view.EmiInstrumentSheetView");
                    ((EmiInstrumentSheetView) emiIntrumentSheetView3).setOnConvertEmiClickListener(new OnConvertEmiClickListener() { // from class: net.one97.paytm.nativesdk.paymethods.views.fragments.GU39Hcg
                        @Override // net.one97.paytm.nativesdk.instruments.savedCard.listeners.OnConvertEmiClickListener
                        public final void onClick() {
                            this.eszJ2B0a.inflateBottomSheetWithEmiView();
                        }
                    });
                    addInstrument(emiIntrumentSheetView3);
                    View view30 = ((EmiInstrumentSheetView) emiIntrumentSheetView3).getView();
                    Intrinsics.checkNotNullExpressionValue(view30, "getView(...)");
                    addViewInScrollView(view30, !Intrinsics.areEqual(CollectionsKt.last((List) listSavedInstruments), paymentInstrumentView), viewGroup);
                    Unit unit38 = Unit.INSTANCE;
                } else if (paymentInstrumentView instanceof PaymentInstrumentView.UPIColletView) {
                    PaytmBaseView upiCollectViewNew3 = getInstruments().getUpiCollectViewNew(getContext(), ((PaymentInstrumentView.UPIColletView) paymentInstrumentView).getPaymentModes());
                    Intrinsics.checkNotNull(upiCollectViewNew3);
                    addInstrument(upiCollectViewNew3);
                    View view31 = upiCollectViewNew3.getView();
                    Intrinsics.checkNotNullExpressionValue(view31, "getView(...)");
                    addViewInScrollView(view31, !Intrinsics.areEqual(CollectionsKt.last((List) listSavedInstruments), paymentInstrumentView), viewGroup);
                    Unit unit39 = Unit.INSTANCE;
                } else {
                    if (paymentInstrumentView instanceof PaymentInstrumentView.BankMandateView) {
                        PaytmBaseView bankMandateInstrumentSheetView3 = getInstruments().getBankMandateInstrumentSheetView(getContext());
                        Intrinsics.checkNotNull(bankMandateInstrumentSheetView3, "null cannot be cast to non-null type net.one97.paytm.nativesdk.bank_mandate.view.BankMandateInstrumentSheetView");
                        ((BankMandateInstrumentSheetView) bankMandateInstrumentSheetView3).setOnConvertBankMandateClickListener(new OnConvertBankMandateClickListener() { // from class: net.one97.paytm.nativesdk.paymethods.views.fragments.HicDZW
                            @Override // net.one97.paytm.nativesdk.bank_mandate.listeners.OnConvertBankMandateClickListener
                            public final void onClick() {
                                this.eszJ2B0a.inflateBottomSheetWithBankMandateView();
                            }
                        });
                        addInstrument(bankMandateInstrumentSheetView3);
                        View view32 = ((BankMandateInstrumentSheetView) bankMandateInstrumentSheetView3).getView();
                        Intrinsics.checkNotNullExpressionValue(view32, "getView(...)");
                        addViewInScrollView(view32, !Intrinsics.areEqual(CollectionsKt.last((List) listSavedInstruments), paymentInstrumentView), viewGroup);
                    }
                    Unit unit40 = Unit.INSTANCE;
                }
            } catch (Exception e10) {
                SDKUtility.logCrashAndException(TAG, "some payment instruments not inflated", e10);
                LogUtility.printStackTrace(TAG, e10);
                Unit unit41 = Unit.INSTANCE;
            }
        }
    }

    public final boolean isAutoSelectPaymentInstrument(PaymentOffer offer) {
        ArrayList<String> arrayList;
        String string;
        String string2;
        String string3;
        String promoCode = offer != null ? offer.getPromoCode() : null;
        if (offer == null || (arrayList = offer.getPaymentOptions()) == null) {
            arrayList = new ArrayList<>();
        }
        if (this.instrumentsBaseView.isEmpty()) {
            return false;
        }
        for (String str : arrayList) {
            if (Intrinsics.areEqual(str, "CREDIT_CARD") || Intrinsics.areEqual(str, "DEBIT_CARD")) {
                if (selectSavedCardView(promoCode)) {
                    return true;
                }
            } else if (Intrinsics.areEqual(str, "UPI") || Intrinsics.areEqual(str, "UPI_LITE")) {
                if (selectSavedUPIView(promoCode)) {
                    return true;
                }
            } else if (Intrinsics.areEqual(str, "PAYTM_DIGITAL_CREDIT")) {
                if (selectPostpaidView()) {
                    return true;
                }
            } else if (Intrinsics.areEqual(str, "PPBL")) {
                if (selectPPBLView()) {
                    return true;
                }
            } else if (Intrinsics.areEqual(str, "WALLET") && selectWalletView()) {
                return true;
            }
        }
        String str2 = "";
        if (CollectionsKt.contains(arrayList, "CREDIT_CARD")) {
            String simpleName = DebitCreditCreditCardsView.class.getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            Context context = getContext();
            if (context != null && (string3 = context.getString(R.string.pg_prepaid_and_Debit)) != null) {
                str2 = string3;
            }
            inflateBottomSheet(simpleName, str2, offer);
        } else if (CollectionsKt.contains(arrayList, "DEBIT_CARD")) {
            String simpleName2 = DebitCreditCreditCardsView.class.getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName2, "getSimpleName(...)");
            Context context2 = getContext();
            if (context2 != null && (string2 = context2.getString(R.string.pg_credit)) != null) {
                str2 = string2;
            }
            inflateBottomSheet(simpleName2, str2, offer);
        } else if (CollectionsKt.contains(arrayList, "NET_BANKING")) {
            String simpleName3 = NetBankingView.class.getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName3, "getSimpleName(...)");
            inflateBottomSheet$default(this, simpleName3, null, null, 6, null);
        } else {
            if (!CollectionsKt.contains(arrayList, "EMI")) {
                Context context3 = getContext();
                Context context4 = getContext();
                if (context4 != null && (string = context4.getString(R.string.pg_you_do_not_have_applicable_payment_option)) != null) {
                    str2 = string;
                }
                Toast.makeText(context3, str2, 0).show();
                return false;
            }
            String simpleName4 = EmiView.class.getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName4, "getSimpleName(...)");
            inflateBottomSheet$default(this, simpleName4, null, null, 6, null);
        }
        return true;
    }

    /* JADX INFO: renamed from: isInstrumentInflatedFirstTime, reason: from getter */
    public final boolean getIsInstrumentInflatedFirstTime() {
        return this.isInstrumentInflatedFirstTime;
    }

    /* JADX INFO: renamed from: isMorePaymentSeperatorAdded$nativesdk_release, reason: from getter */
    public final boolean getIsMorePaymentSeperatorAdded() {
        return this.isMorePaymentSeperatorAdded;
    }

    /* JADX INFO: renamed from: isWalletOnlyInstrumentAvailableInPaytmInstrument, reason: from getter */
    public final boolean getIsWalletOnlyInstrumentAvailableInPaytmInstrument() {
        return this.isWalletOnlyInstrumentAvailableInPaytmInstrument;
    }

    /* JADX WARN: Code duplicated, block: B:126:0x021b  */
    /* JADX WARN: Code duplicated, block: B:132:0x0230  */
    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) throws Throwable {
        String stringExtra;
        String stringExtra2;
        String stringExtra3;
        String stringExtra4;
        String stringExtra5;
        String str;
        String stringExtra6;
        String stringExtra7;
        String stringExtra8;
        String str2;
        String str3;
        String stringExtra9;
        String stringExtra10;
        String stringExtra11;
        Cursor cursorQuery;
        String string;
        String strReplace$default;
        ContentResolver contentResolver;
        ContentResolver contentResolver2;
        super.onActivityResult(requestCode, resultCode, data);
        int i10 = 0;
        String string2 = "";
        if (requestCode == 187) {
            if (data != null && data.getExtras() != null) {
                Bundle extras = data.getExtras();
                Intrinsics.checkNotNull(extras);
                string2 = extras.getString("Status", "");
            }
            if (DirectPaymentBL.getInstance().getUpiOptionsModel() != null) {
                int size = this.instrumentsBaseView.size();
                while (i10 < size) {
                    PaytmBaseView paytmBaseView = this.instrumentsBaseView.get(i10);
                    Intrinsics.checkNotNullExpressionValue(paytmBaseView, "get(...)");
                    PaytmBaseView paytmBaseView2 = paytmBaseView;
                    if (paytmBaseView2 instanceof UpiCollectViewNew) {
                        ((UpiCollectViewNew) paytmBaseView2).onActivityResult(string2, requestCode);
                    }
                    i10++;
                }
            } else {
                int size2 = this.instrumentsBaseView.size();
                while (i10 < size2) {
                    PaytmBaseView paytmBaseView3 = this.instrumentsBaseView.get(i10);
                    Intrinsics.checkNotNullExpressionValue(paytmBaseView3, "get(...)");
                    PaytmBaseView paytmBaseView4 = paytmBaseView3;
                    if (paytmBaseView4 instanceof PaytmIntentView) {
                        ((PaytmIntentView) paytmBaseView4).updateActivityResult(string2, requestCode);
                    }
                    i10++;
                }
            }
            Unit unit = Unit.INSTANCE;
            return;
        }
        if (requestCode == 50001) {
            if (data != null && data.getExtras() != null) {
                Bundle extras2 = data.getExtras();
                Intrinsics.checkNotNull(extras2);
                string2 = extras2.getString("Status", "");
            }
            if (DirectPaymentBL.getInstance().getUpiOptionsModel() != null) {
                int size3 = this.instrumentsBaseView.size();
                while (i10 < size3) {
                    PaytmBaseView paytmBaseView5 = this.instrumentsBaseView.get(i10);
                    Intrinsics.checkNotNullExpressionValue(paytmBaseView5, "get(...)");
                    PaytmBaseView paytmBaseView6 = paytmBaseView5;
                    if (paytmBaseView6 instanceof UpiCollectViewNew) {
                        ((UpiCollectViewNew) paytmBaseView6).onActivityResult(string2, requestCode);
                    }
                    i10++;
                }
            } else {
                int size4 = this.instrumentsBaseView.size();
                while (i10 < size4) {
                    PaytmBaseView paytmBaseView7 = this.instrumentsBaseView.get(i10);
                    Intrinsics.checkNotNullExpressionValue(paytmBaseView7, "get(...)");
                    PaytmBaseView paytmBaseView8 = paytmBaseView7;
                    if (paytmBaseView8 instanceof PaytmIntentView) {
                        ((PaytmIntentView) paytmBaseView8).updateActivityResult(string2, requestCode);
                    }
                    i10++;
                }
            }
            Unit unit2 = Unit.INSTANCE;
            return;
        }
        if (requestCode == 10) {
            int size5 = this.instrumentsBaseView.size();
            while (i10 < size5) {
                PaytmBaseView paytmBaseView9 = this.instrumentsBaseView.get(i10);
                Intrinsics.checkNotNullExpressionValue(paytmBaseView9, "get(...)");
                PaytmBaseView paytmBaseView10 = paytmBaseView9;
                if (paytmBaseView10 instanceof UpiCollectViewNew) {
                    ((UpiCollectViewNew) paytmBaseView10).onActivityResult("", requestCode);
                }
                i10++;
            }
            Unit unit3 = Unit.INSTANCE;
            return;
        }
        if (requestCode == 2026) {
            int size6 = this.instrumentsBaseView.size();
            while (i10 < size6) {
                PaytmBaseView paytmBaseView11 = this.instrumentsBaseView.get(i10);
                Intrinsics.checkNotNullExpressionValue(paytmBaseView11, "get(...)");
                PaytmBaseView paytmBaseView12 = paytmBaseView11;
                if (paytmBaseView12 instanceof UpiCircleView) {
                    ((UpiCircleView) paytmBaseView12).onActivityResult(requestCode, resultCode, data);
                }
                i10++;
            }
            Unit unit4 = Unit.INSTANCE;
            return;
        }
        Cursor cursor = null;
        str = null;
        str = null;
        String str4 = null;
        cursor = null;
        cursor = null;
        cursor = null;
        cursor = null;
        Cursor cursor2 = null;
        if (resultCode == -1 && requestCode == 111) {
            Uri data2 = data != null ? data.getData() : null;
            Context context = getContext();
            if (context == null || (contentResolver2 = context.getContentResolver()) == null) {
                cursorQuery = null;
            } else {
                Intrinsics.checkNotNull(data2);
                cursorQuery = contentResolver2.query(data2, PICK_CONTACT_PROJECTION, null, null, null);
            }
            if (cursorQuery != null) {
                try {
                    try {
                        if (cursorQuery.getCount() > 0 && cursorQuery.moveToFirst()) {
                            String string3 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_id"));
                            if (StringsKt.equals(cursorQuery.getString(cursorQuery.getColumnIndex("has_phone_number")), "1", true)) {
                                Context context2 = getContext();
                                Cursor cursorQuery2 = (context2 == null || (contentResolver = context2.getContentResolver()) == null) ? null : contentResolver.query(ContactsContract.CommonDataKinds.Phone.CONTENT_URI, CONTACT_PHONE_PROJECTION, "contact_id = " + string3, null, null);
                                if (cursorQuery2 != null) {
                                    try {
                                        cursorQuery2.moveToFirst();
                                    } catch (Exception e10) {
                                        e = e10;
                                        cursor2 = cursorQuery2;
                                        LogUtility.printStackTrace(TAG, e);
                                        if (cursor2 != null) {
                                            cursor2.close();
                                            Unit unit5 = Unit.INSTANCE;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        cursor2 = cursorQuery2;
                                        if (cursor2 != null) {
                                            cursor2.close();
                                            Unit unit6 = Unit.INSTANCE;
                                        }
                                        cursorQuery.close();
                                        Unit unit7 = Unit.INSTANCE;
                                        throw th;
                                    }
                                }
                                String string4 = cursorQuery2 != null ? cursorQuery2.getString(cursorQuery2.getColumnIndex("data1")) : null;
                                if (string4 != null && (string = StringsKt.trim((CharSequence) string4).toString()) != null && (strReplace$default = StringsKt.replace$default(string, " ", "", false, 4, (Object) null)) != null) {
                                    if (strReplace$default.length() > 10) {
                                        String strSubstring = strReplace$default.substring(strReplace$default.length() - 10);
                                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                                        str4 = strSubstring;
                                    } else {
                                        str4 = strReplace$default;
                                    }
                                }
                                if (str4 != null) {
                                    int size7 = this.instrumentsBaseView.size();
                                    while (i10 < size7) {
                                        PaytmBaseView paytmBaseView13 = this.instrumentsBaseView.get(i10);
                                        Intrinsics.checkNotNullExpressionValue(paytmBaseView13, "get(...)");
                                        PaytmBaseView paytmBaseView14 = paytmBaseView13;
                                        if (paytmBaseView14 instanceof UpiCollectViewNew) {
                                            ((UpiCollectViewNew) paytmBaseView14).onActivityResult(str4, requestCode);
                                        }
                                        i10++;
                                    }
                                }
                                cursor = cursorQuery2;
                            }
                        }
                        if (cursor != null) {
                            cursor.close();
                            Unit unit8 = Unit.INSTANCE;
                        }
                        if (cursorQuery != null) {
                            cursorQuery.close();
                            Unit unit9 = Unit.INSTANCE;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (Exception e11) {
                    e = e11;
                }
            } else {
                if (cursor != null) {
                    cursor.close();
                    Unit unit10 = Unit.INSTANCE;
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                    Unit unit11 = Unit.INSTANCE;
                }
            }
            Unit unit12 = Unit.INSTANCE;
            return;
        }
        if (requestCode == 1002) {
            String str5 = (data == null || (stringExtra11 = data.getStringExtra(SDKConstants.KEY_UPI_SUBTYPE)) == null) ? "" : stringExtra11;
            if (resultCode == -1) {
                if (data == null || (stringExtra6 = data.getStringExtra(SDKConstants.PG_BIO_AUTH_CRED)) == null) {
                    stringExtra6 = "";
                }
                if (data == null || (stringExtra9 = data.getStringExtra(SDKConstants.EXTRA_UPI_MPIN)) == null) {
                    stringExtra9 = "";
                }
                if (data == null || (stringExtra7 = data.getStringExtra("seq_no")) == null) {
                    stringExtra7 = "";
                }
                if (data == null || (stringExtra8 = data.getStringExtra("device_id")) == null) {
                    stringExtra8 = "";
                }
                if (data != null && (stringExtra10 = data.getStringExtra(SDKConstants.EXTRA_PUSH_TYPE)) != null) {
                    string2 = stringExtra10;
                }
                String str6 = string2;
                string2 = stringExtra9;
                str = str6;
            } else {
                if (data == null || (stringExtra4 = data.getStringExtra("errorMessage")) == null) {
                    stringExtra4 = "";
                }
                if (Intrinsics.areEqual(stringExtra4, SDKConstants.MPIN_BACK_PRESS_MESSAGE)) {
                    PayUtility.sendBackButtonClickedEvent(true, SDKConstants.EXTRA_UPI_MPIN);
                } else {
                    if (data == null || (stringExtra5 = data.getStringExtra("errorCode")) == null) {
                        stringExtra5 = "";
                    }
                    PayUtility.sendOpenMpinErrorEvent(stringExtra5, stringExtra4);
                }
                str = "";
                stringExtra6 = str;
                stringExtra7 = stringExtra6;
                stringExtra8 = stringExtra7;
            }
            if (TextUtils.isEmpty(string2) && TextUtils.isEmpty(stringExtra6)) {
                if (DirectPaymentBL.getInstance().isToCreateOrderPaytmSdk()) {
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", SDKConstants.GA_CLOSE_ORDER, SDKConstants.GA_LABEL_DROP_FROM_MPIN, str5, "", "", "", MerchantBL.getMerchantInstance().getMid(), GAEventUtils.INSTANCE.getGaFlowType()));
                    NativeSDKRepository.INSTANCE.getInstance().closeOrderTheia(new NativeSDKRepository.Callback<Object>() { // from class: net.one97.paytm.nativesdk.paymethods.views.fragments.BaseInstrumentSheet.onActivityResult.2
                        @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
                        public void onResponse(Object response) {
                        }

                        @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
                        public void onErrorResponse(VolleyError error, Object errorInfo) {
                        }
                    });
                }
                PGBaseView pGBaseView = (PGBaseView) DirectPaymentBL.getInstance().getPaytmBaseView();
                if (pGBaseView != null) {
                    pGBaseView.onProgressStop();
                    Unit unit13 = Unit.INSTANCE;
                    return;
                }
                return;
            }
            int size8 = this.instrumentsBaseView.size();
            while (i10 < size8) {
                PaytmBaseView paytmBaseView15 = this.instrumentsBaseView.get(i10);
                Intrinsics.checkNotNullExpressionValue(paytmBaseView15, "get(...)");
                PaytmBaseView paytmBaseView16 = paytmBaseView15;
                if ((paytmBaseView16 instanceof UpiPushView) && StringsKt.equals("push", str, true)) {
                    ((UpiPushView) paytmBaseView16).makeUpiPushPayment(stringExtra6, string2, stringExtra7, stringExtra8);
                } else if ((paytmBaseView16 instanceof SavedCardView) && StringsKt.equals("push", str, true)) {
                    ((SavedCardView) paytmBaseView16).makeUpiPushPayment(stringExtra6, string2, stringExtra7, stringExtra8);
                } else {
                    if ((paytmBaseView16 instanceof DebitCreditCreditCardsView) && StringsKt.equals("push", str, true)) {
                        ((DebitCreditCreditCardsView) paytmBaseView16).makeUpiPushPayment(stringExtra6, string2, stringExtra7, stringExtra8);
                    } else if ((paytmBaseView16 instanceof UpiCollectViewNew) && StringsKt.equals(SDKConstants.PUSH_FROM_COLLECT, str, true)) {
                        String str7 = str;
                        String str8 = string2;
                        ((UpiCollectViewNew) paytmBaseView16).makeUpiPushPayment(stringExtra6, str8, stringExtra7, stringExtra8, str7);
                        str3 = str8;
                        str2 = str7;
                    } else {
                        String str9 = string2;
                        str2 = str;
                        str3 = str9;
                        if ((paytmBaseView16 instanceof NetBankingView) && StringsKt.equals("push", str2, true)) {
                            ((NetBankingView) paytmBaseView16).makeUpiPushPayment(stringExtra6, str3, stringExtra7, stringExtra8);
                        }
                    }
                    i10++;
                    String str10 = str2;
                    string2 = str3;
                    str = str10;
                }
                String str11 = string2;
                str2 = str;
                str3 = str11;
                i10++;
                String str12 = str2;
                string2 = str3;
                str = str12;
            }
            Unit unit14 = Unit.INSTANCE;
            return;
        }
        if (resultCode == -1 && requestCode == 233) {
            int size9 = this.instrumentsBaseView.size();
            for (int i11 = 0; i11 < size9; i11++) {
                PaytmBaseView paytmBaseView17 = this.instrumentsBaseView.get(i11);
                Intrinsics.checkNotNullExpressionValue(paytmBaseView17, "get(...)");
                PaytmBaseView paytmBaseView18 = paytmBaseView17;
                if (paytmBaseView18 instanceof UpiPushView) {
                    UpiPushView upiPushView = (UpiPushView) paytmBaseView18;
                    if (StringsKt.equals$default(upiPushView.getVpaDetail().getAccRefId(), DirectPaymentBL.getInstance().getAccRefId(), false, 2, null)) {
                        upiPushView.getBalance();
                    }
                }
            }
            Unit unit15 = Unit.INSTANCE;
            return;
        }
        if (requestCode == 352 || requestCode == 144 || requestCode == 304) {
            getMInstrumentsSelectionManager().onResume();
            if (resultCode == -1) {
                DirectPaymentBL.getInstance().setUpiOnBoarded(true);
                updateUpiProfileData();
            } else if (UpiUtils.isUpiProfileCreated()) {
                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getUPIonboardingEventsParams(SDKConstants.GA_UPI_ONBOARDING, SDKConstants.UPI_ONBOARDING_RESULT_EXISTING_USER, "Failed", MerchantBL.getMerchantInstance().getOrderId(), MerchantBL.getMerchantInstance().getMid(), "", "", MerchantBL.getMerchantInstance().isOffus() ? SDKConstants.GA_OFFUS : SDKConstants.GA_ONUS));
            } else {
                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getUPIonboardingEventsParams(SDKConstants.GA_UPI_ONBOARDING, SDKConstants.GA_UPI_ONBOARDING_RESULT, "Failed", MerchantBL.getMerchantInstance().getOrderId(), MerchantBL.getMerchantInstance().getMid(), "", "", MerchantBL.getMerchantInstance().isOffus() ? SDKConstants.GA_OFFUS : SDKConstants.GA_ONUS));
            }
            Unit unit16 = Unit.INSTANCE;
            return;
        }
        if (requestCode == 1139) {
            getMInstrumentsSelectionManager().onResume();
            if (resultCode == -1) {
                DirectPaymentBL.getInstance().setUpiOnBoarded(true);
                updateUpiProfileData();
            } else {
                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getUPIonboardingEventsParams(SDKConstants.GA_UPI_ONBOARDING, SDKConstants.UPI_ONBOARDING_RESULT_EXISTING_USER, "Failed", MerchantBL.getMerchantInstance().getOrderId(), MerchantBL.getMerchantInstance().getMid(), "", "", MerchantBL.getMerchantInstance().isOffus() ? SDKConstants.GA_OFFUS : SDKConstants.GA_ONUS));
            }
            Unit unit17 = Unit.INSTANCE;
            return;
        }
        if (requestCode == 234) {
            if (resultCode == -1) {
                GridSelectedBottomSheet bottomSheetFragment = getBottomSheetFragment();
                if (bottomSheetFragment != null) {
                    if (bottomSheetFragment.getBaseView() instanceof UpiCollectViewNew) {
                        PaytmBaseView baseView = bottomSheetFragment.getBaseView();
                        Intrinsics.checkNotNull(baseView, "null cannot be cast to non-null type net.one97.paytm.nativesdk.instruments.upicollect.view.UpiCollectViewNew");
                        ((UpiCollectViewNew) baseView).onMPinResetSuccess();
                        return;
                    }
                    return;
                }
                int size10 = this.instrumentsBaseView.size();
                for (int i12 = 0; i12 < size10; i12++) {
                    PaytmBaseView paytmBaseView19 = this.instrumentsBaseView.get(i12);
                    Intrinsics.checkNotNullExpressionValue(paytmBaseView19, "get(...)");
                    PaytmBaseView paytmBaseView20 = paytmBaseView19;
                    if (paytmBaseView20 instanceof UpiPushView) {
                        UpiPushView upiPushView2 = (UpiPushView) paytmBaseView20;
                        if (StringsKt.equals$default(upiPushView2.getVpaDetail().getAccRefId(), DirectPaymentBL.getInstance().getAccRefId(), false, 2, null)) {
                            upiPushView2.updateSetPinLayout();
                            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("payment_gateway", SDKConstants.GA_UPI_PIN_SET_STATUS, MerchantBL.getMerchantInstance().isOffus() ? SDKConstants.GA_OFFUS : SDKConstants.GA_ONUS, upiPushView2.getPgBankCode(), AnalyticsEventUtils.getGAFlowType(), SDKConstants.GA_PIN_SET_SUCCESS, MerchantBL.getMerchantInstance().getOrderId() == null ? "" : MerchantBL.getMerchantInstance().getOrderId(), MerchantBL.getMerchantInstance().getMid(), UpiUtils.getUpiSubPaymentType(UpiUtils.getUpiGaPaymethodType(upiPushView2.getVpaDetail()))));
                        }
                    }
                }
            } else {
                GridSelectedBottomSheet bottomSheetFragment2 = getBottomSheetFragment();
                if (bottomSheetFragment2 != null) {
                    if (bottomSheetFragment2.getBaseView() instanceof UpiCollectViewNew) {
                        PaytmBaseView baseView2 = bottomSheetFragment2.getBaseView();
                        Intrinsics.checkNotNull(baseView2, "null cannot be cast to non-null type net.one97.paytm.nativesdk.instruments.upicollect.view.UpiCollectViewNew");
                        ((UpiCollectViewNew) baseView2).onMPinResetFailed();
                        return;
                    }
                    return;
                }
                int size11 = this.instrumentsBaseView.size();
                for (int i13 = 0; i13 < size11; i13++) {
                    PaytmBaseView paytmBaseView21 = this.instrumentsBaseView.get(i13);
                    Intrinsics.checkNotNullExpressionValue(paytmBaseView21, "get(...)");
                    PaytmBaseView paytmBaseView22 = paytmBaseView21;
                    if (paytmBaseView22 instanceof UpiPushView) {
                        UpiPushView upiPushView3 = (UpiPushView) paytmBaseView22;
                        if (StringsKt.equals$default(upiPushView3.getVpaDetail().getAccRefId(), DirectPaymentBL.getInstance().getAccRefId(), false, 2, null)) {
                            upiPushView3.mPinResetFailed();
                            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("payment_gateway", SDKConstants.GA_UPI_PIN_SET_STATUS, MerchantBL.getMerchantInstance().isOffus() ? SDKConstants.GA_OFFUS : SDKConstants.GA_ONUS, upiPushView3.getPgBankCode(), AnalyticsEventUtils.getGAFlowType(), SDKConstants.GA_PIN_SET_CANCELLED, MerchantBL.getMerchantInstance().getOrderId() == null ? "" : MerchantBL.getMerchantInstance().getOrderId(), MerchantBL.getMerchantInstance().getMid(), UpiUtils.getUpiSubPaymentType(UpiUtils.getUpiGaPaymethodType(upiPushView3.getVpaDetail()))));
                        }
                    }
                }
            }
            Unit unit18 = Unit.INSTANCE;
            return;
        }
        Integer num = SDKConstants.REQ_CODE_2FA_ENTER_PASS;
        if (num != null && requestCode == num.intValue()) {
            if (resultCode == -1) {
                if (data != null && (stringExtra3 = data.getStringExtra("passcode")) != null) {
                    string2 = stringExtra3;
                }
                if (!TextUtils.isEmpty(string2)) {
                    PayUtility.sendTwoFaEvent(SDKConstants.GA_TWO_FA_BANK_AUTH_SUCCESSFUL);
                    int size12 = this.instrumentsBaseView.size();
                    while (i10 < size12) {
                        PaytmBaseView paytmBaseView23 = this.instrumentsBaseView.get(i10);
                        Intrinsics.checkNotNullExpressionValue(paytmBaseView23, "get(...)");
                        PaytmBaseView paytmBaseView24 = paytmBaseView23;
                        if (paytmBaseView24 instanceof WalletView) {
                            ((WalletView) paytmBaseView24).makePayment(string2);
                        }
                        i10++;
                    }
                }
            } else {
                PayUtility.sendTwoFaEvent(SDKConstants.GA_TWO_FA_BANK_AUTH_BACK);
            }
            Unit unit19 = Unit.INSTANCE;
            return;
        }
        if (requestCode == 1008) {
            if (data != null && (stringExtra2 = data.getStringExtra("passcode")) != null) {
                string2 = stringExtra2;
            }
            for (PaytmBaseView paytmBaseView25 : this.instrumentsBaseView) {
                if (paytmBaseView25 instanceof PaytmPaymentsBankView) {
                    PaytmPaymentsBankView paytmPaymentsBankView = (PaytmPaymentsBankView) paytmBaseView25;
                    if (!paytmPaymentsBankView.isBaseViewPostPaid() && resultCode == -1 && !TextUtils.isEmpty(string2)) {
                        paytmPaymentsBankView.goForTransaction(string2);
                    }
                }
            }
            Unit unit20 = Unit.INSTANCE;
            return;
        }
        if (requestCode == 1009) {
            if (data != null && (stringExtra = data.getStringExtra("passcode")) != null) {
                string2 = stringExtra;
            }
            for (PaytmBaseView paytmBaseView26 : this.instrumentsBaseView) {
                if (paytmBaseView26 instanceof PaytmPaymentsBankView) {
                    PaytmPaymentsBankView paytmPaymentsBankView2 = (PaytmPaymentsBankView) paytmBaseView26;
                    if (paytmPaymentsBankView2.isBaseViewPostPaid() && resultCode == -1 && !TextUtils.isEmpty(string2)) {
                        paytmPaymentsBankView2.goForTransaction(string2);
                    }
                }
            }
            Unit unit21 = Unit.INSTANCE;
            return;
        }
        if (requestCode == 3456) {
            for (PaytmBaseView paytmBaseView27 : this.instrumentsBaseView) {
                if (paytmBaseView27 instanceof PaytmPaymentsBankView) {
                    PaytmPaymentsBankView paytmPaymentsBankView3 = (PaytmPaymentsBankView) paytmBaseView27;
                    if (paytmPaymentsBankView3.isBaseViewPostPaid()) {
                        if (resultCode == -1) {
                            DirectPaymentBL.getInstance().setSecurityShieldVerifiedForPostpaid(true);
                            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getDeviceBindingEventParams(SDKConstants.PP_SECURITY_SHIELD_SUCCESS));
                            if (paytmPaymentsBankView3.geoLocationRequiredInFetchBalance() && LocationUtils.isLocationPermissionNotGiven(getContext())) {
                                DirectPaymentBL.getInstance().setPostpaidLocationListner(paytmPaymentsBankView3.getPostpaidLocationListner());
                                LocationUtils.askLocationPermission(getContext());
                            } else {
                                paytmPaymentsBankView3.goforPostPaidTransaction();
                            }
                        } else {
                            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getDeviceBindingEventParams(SDKConstants.PP_SECURITY_SHIELD_BACK_BUTTON));
                        }
                    }
                }
            }
            Unit unit22 = Unit.INSTANCE;
            return;
        }
        if (requestCode != 2222) {
            Iterator<T> it2 = this.instrumentsBaseView.iterator();
            while (it2.hasNext()) {
                ((PaytmBaseView) it2.next()).onActivityResult(requestCode, resultCode, data);
            }
            GridSelectedBottomSheet bottomSheetFragment3 = getBottomSheetFragment();
            if (bottomSheetFragment3 != null) {
                bottomSheetFragment3.updateActivityResult(requestCode, resultCode, data);
                Unit unit23 = Unit.INSTANCE;
                return;
            }
            return;
        }
        for (PaytmBaseView paytmBaseView28 : this.instrumentsBaseView) {
            if (paytmBaseView28 instanceof PaytmPaymentsBankView) {
                PaytmPaymentsBankView paytmPaymentsBankView4 = (PaytmPaymentsBankView) paytmBaseView28;
                if (paytmPaymentsBankView4.isBaseViewPostPaid() && (DirectPaymentBL.getInstance().getPaytmBaseView() instanceof PaytmPaymentsBankView) && resultCode == -1) {
                    paytmPaymentsBankView4.setdata(data);
                }
            }
        }
        Unit unit24 = Unit.INSTANCE;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void onBoardingPostpaidView(final LinearLayout postpaidBanner, String state) {
        CJPayMethodResponse cjPayMethodResponse;
        Body body;
        UserDetails userDetails;
        CJPayMethodResponse cjPayMethodResponse2;
        Body body2;
        UserDetails userDetails2;
        Body body3;
        UserDetails userDetails3;
        Intrinsics.checkNotNullParameter(postpaidBanner, "postpaidBanner");
        Intrinsics.checkNotNullParameter(state, "state");
        CJPayMethodResponse cjPayMethodResponse3 = DirectPaymentBL.getInstance().getCjPayMethodResponse();
        String string = null;
        String postpaidCreditLimit = (cjPayMethodResponse3 == null || (body3 = cjPayMethodResponse3.getBody()) == null || (userDetails3 = body3.getUserDetails()) == null) ? null : userDetails3.getPostpaidCreditLimit();
        if (postpaidCreditLimit == null) {
            postpaidCreditLimit = "0";
        }
        if (AmountFormatUtils.parseDouble(postpaidCreditLimit) < AmountFormatUtils.parseDouble(MerchantBL.getMerchantInstance().getAmount())) {
            return;
        }
        TextView textView = (TextView) postpaidBanner.findViewById(R.id.postpaidTitle);
        TextView textView2 = (TextView) postpaidBanner.findViewById(R.id.postpaidMessage);
        TextView textView3 = (TextView) postpaidBanner.findViewById(R.id.activateAndPayBtn);
        textView.setText(R.string.pg_postpaid_on_boarding_title);
        textView3.setVisibility(8);
        switch (state.hashCode()) {
            case -1149187101:
                if (state.equals("SUCCESS")) {
                    postpaidBanner.setVisibility(8);
                    DirectPaymentBL.getInstance().setPPSignupSuccessEventToBeSent(true);
                    AnalyticsEventUtils.sendGaPostpaidOnBoardingEvents(SDKConstants.GA_POSTPAID_SIGNUP_SUCCESSFULL);
                    goForPostpaidTransaction();
                    break;
                }
                break;
            case -368591510:
                if (state.equals("FAILURE")) {
                    textView2.setText(R.string.pg_postpaid_on_boarding_failed);
                    AnalyticsEventUtils.sendGaPostpaidOnBoardingEvents(SDKConstants.GA_POSTPAID_SIGNUP_FAILED);
                    break;
                }
                break;
            case 2252048:
                if (state.equals("INIT")) {
                    DirectPaymentBL directPaymentBL = DirectPaymentBL.getInstance();
                    if (TextUtils.isEmpty((directPaymentBL == null || (cjPayMethodResponse2 = directPaymentBL.getCjPayMethodResponse()) == null || (body2 = cjPayMethodResponse2.getBody()) == null || (userDetails2 = body2.getUserDetails()) == null) ? null : userDetails2.getPostpaidOnBoardingStageMsg())) {
                        string = getString(R.string.pg_postpaid_on_boarding_msg, postpaidCreditLimit);
                    } else {
                        DirectPaymentBL directPaymentBL2 = DirectPaymentBL.getInstance();
                        if (directPaymentBL2 != null && (cjPayMethodResponse = directPaymentBL2.getCjPayMethodResponse()) != null && (body = cjPayMethodResponse.getBody()) != null && (userDetails = body.getUserDetails()) != null) {
                            string = userDetails.getPostpaidOnBoardingStageMsg();
                        }
                    }
                    textView2.setText(string);
                    textView3.setVisibility(0);
                    Intrinsics.checkNotNull(textView3);
                    ExtensionsKt.setSafeOnClickListener(textView3, new Function1() { // from class: net.one97.paytm.nativesdk.paymethods.views.fragments.MY3jR
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return BaseInstrumentSheet.onBoardingPostpaidView$lambda$32(this.njNibPNp, postpaidBanner, (View) obj);
                        }
                    });
                    AnalyticsEventUtils.sendGaPostpaidOnBoardingEvents(SDKConstants.GA_POSTPAID_LINK_SHOWN);
                    break;
                }
                break;
            case 35394935:
                if (state.equals("PENDING")) {
                    textView2.setText(R.string.pg_postpaid_on_boarding_pending);
                    AnalyticsEventUtils.sendGaPostpaidOnBoardingEvents(SDKConstants.GA_POSTPAID_SIGNUP_PENDING);
                    break;
                }
                break;
            case 1990776172:
                if (state.equals("CLOSED")) {
                    textView3.setVisibility(0);
                    AnalyticsEventUtils.sendGaPostpaidOnBoardingEvents(SDKConstants.GA_POSTPAID_SIGNUP_BACK_BUTTON);
                    break;
                }
                break;
        }
    }

    public void onBottomSheetClose() {
        enableAccessibility();
        toggleProceedButtonOnView(true);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        CashierInstrumentCom cashierInstrumentCom = new CashierInstrumentCom();
        this.cashierInstrumentCom = cashierInstrumentCom;
        setInstruments(new Instruments(cashierInstrumentCom));
        Context appContext = PaytmSDK.getAppContext();
        Intrinsics.checkNotNull(appContext, "null cannot be cast to non-null type android.app.Application");
        setMInstrumentsSelectionManager(new InstrumentsSelectionManagerImpl((Application) appContext, CollectionsKt.emptyList()));
        getMInstrumentsSelectionManager().registerCallback(new InstrumentCallback() { // from class: net.one97.paytm.nativesdk.paymethods.views.fragments.BaseInstrumentSheet.onCreate.1
            @Override // net.one97.paytm.nativesdk.instruments.InstrumentCallback
            public void instrumentSelected(PaytmBaseView instrument) {
                if (BaseInstrumentSheet.this.isAdded()) {
                    if (!DirectPaymentBL.getInstance().isPaymentOptionChangedInitialized) {
                        DirectPaymentBL.getInstance().isPaymentOptionChangedInitialized = true;
                    }
                    if (instrument == null) {
                        BaseInstrumentSheet.this.showHiddenInstruments();
                        return;
                    }
                    BaseInstrumentSheet baseInstrumentSheet = BaseInstrumentSheet.this;
                    instrument.openAutoInstrument(true);
                    baseInstrumentSheet.requestLayout();
                }
            }
        });
        getMInstrumentsSelectionManager().onCreate();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(SDKConstants.EMI_REFRESH_FILTER);
        intentFilter.addAction(SDKConstants.REFRESH_WALLET_CONV_FEE);
        intentFilter.addAction(SDKConstants.TOOLBAR_AMOUNT_REFRESH);
        intentFilter.addAction(SDKConstants.OPEN_DEBIT_CREDIT_BOTTOMSHEET);
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        aedbszp.MY3jR.aXYSYCVY(context.getApplicationContext()).eLbhX59K(this.broadcastReceiver, intentFilter);
        AnalyticsEventUtils.dropBreadCrumbs(TAG, "mid: " + MerchantBL.getMerchantInstance().getMid());
        AnalyticsEventUtils.dropBreadCrumbs(TAG, "orderId: " + MerchantBL.getMerchantInstance().getOrderId());
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        try {
            getMInstrumentsSelectionManager().onDestroy();
            if (getContext() != null) {
                Context context = getContext();
                Intrinsics.checkNotNull(context);
                aedbszp.MY3jR.aXYSYCVY(context.getApplicationContext()).osx7Pl0E(this.broadcastReceiver);
                Intent intent = new Intent();
                intent.setAction(SDKConstants.UNREGISTER_BROADCAST_PBP);
                Context context2 = getContext();
                Intrinsics.checkNotNull(context2);
                aedbszp.MY3jR.aXYSYCVY(context2.getApplicationContext()).zDWsfFRp(intent);
                Intent intent2 = new Intent();
                intent2.setAction(SDKConstants.UNREGISTER_BROADCAST);
                Context context3 = getContext();
                Intrinsics.checkNotNull(context3);
                aedbszp.MY3jR.aXYSYCVY(context3.getApplicationContext()).zDWsfFRp(intent2);
            }
        } catch (NullPointerException e10) {
            LogUtility.e("InstrumentSheet", e10.toString());
        }
        int size = this.instrumentsBaseView.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.instrumentsBaseView.get(i10).onDestroy();
        }
        this.walletView = null;
        this.cashierInstrumentCom = null;
        getInstruments().destroyInstrument();
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        PaytmBaseView paytmBaseView = this.walletView;
        if (paytmBaseView != null) {
            paytmBaseView.onDestroy();
        }
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        getMInstrumentsSelectionManager().onPause();
        int size = this.instrumentsBaseView.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.instrumentsBaseView.get(i10).onPause();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        getMInstrumentsSelectionManager().onResume();
        int size = this.instrumentsBaseView.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.instrumentsBaseView.get(i10).onResume();
        }
        if (DirectPaymentBL.getInstance().getCommonReviewViewListener() != null) {
            DirectPaymentBL.getInstance().getCommonReviewViewListener().onResumeCallBack();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        getMInstrumentsSelectionManager().onStart();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        getMInstrumentsSelectionManager().onStop();
        if (this.instrumentsBaseView.isEmpty() || DirectPaymentBL.getInstance().getCommonReviewViewListener() == null) {
            return;
        }
        DirectPaymentBL.getInstance().getCommonReviewViewListener().onStopCallBack();
    }

    public final void onWalletStateChange() {
        toggleHybridTextView();
        if (this.instrumentsBaseView.isEmpty()) {
            return;
        }
        int size = this.instrumentsBaseView.size();
        for (int i10 = 0; i10 < size; i10++) {
            PaytmBaseView paytmBaseView = this.instrumentsBaseView.get(i10);
            Intrinsics.checkNotNullExpressionValue(paytmBaseView, "get(...)");
            PaytmBaseView paytmBaseView2 = paytmBaseView;
            if (paytmBaseView2 instanceof UpiPushView) {
                ((UpiPushView) paytmBaseView2).onWalletStateChange();
            }
        }
        if (this.isInstrumentsForHybridFlowLoaded && StringsKt.equals("HYBRID", DirectPaymentBL.getInstance().getPaymentFlowAvailable(), true) && !DirectPaymentBL.getInstance().isWalletAmountSufficientToPay()) {
            hybridFlowInstrumentsUiRefresh();
        }
        this.isInstrumentsForHybridFlowLoaded = true;
    }

    public final void onWebViewFinished() {
        if (isAdded()) {
            if (!this.instrumentsBaseView.isEmpty()) {
                int size = this.instrumentsBaseView.size();
                for (int i10 = 0; i10 < size; i10++) {
                    this.instrumentsBaseView.get(i10).hidePaymentsLoader();
                }
            }
            GridSelectedBottomSheet bottomSheetFragment = getBottomSheetFragment();
            if (bottomSheetFragment != null) {
                bottomSheetFragment.hidePaymentsLoader();
            }
        }
    }

    public void openAutoInstrument() {
        if (DirectPaymentBL.getInstance().isWalletEnabledOnMerchant() && this.isWalletValid && !DirectPaymentBL.getInstance().isWalletAmountSufficientToPay() && (DirectPaymentBL.getInstance().isPaytmWalletChecked() || PaymentCalcUtils.getWalletBalance() < 1.0d)) {
            if (this.instrumentsBaseView.size() > 0) {
                this.instrumentsBaseView.get(0).openAutoInstrument(true);
            }
        } else if (!this.isWalletValid || (StringsKt.equals("ADDANDPAY", DirectPaymentBL.getInstance().getPaymentFlowAvailable(), true) && !DirectPaymentBL.getInstance().isPaytmWalletChecked())) {
            if (this.instrumentsBaseView.size() > 0) {
                this.instrumentsBaseView.get(0).openAutoInstrument(true);
            }
        } else if ((!this.isWalletValid || (StringsKt.equals("NONE", DirectPaymentBL.getInstance().getPaymentFlowAvailable(), true) && DirectPaymentBL.getInstance().isPaytmWalletChecked())) && this.instrumentsBaseView.size() > 0) {
            this.instrumentsBaseView.get(0).openAutoInstrument(true);
        }
    }

    public abstract void openSubscriptionDetailsBsheet(boolean fromUpiPush, VpaBankAccountDetail vpaDetail, String paySecurelyText, SubsCriptionDetailsBsheet.SubscriptionDetailsListener listener);

    public abstract NestedScrollView provideScrollView();

    public final void reInitializeVariables() {
        reInitializedLocalVariables();
        DirectPaymentBL.getInstance().setEmiMin(0.0d);
        DirectPaymentBL.getInstance().setEmiMax(-1.0d);
    }

    public final void reInitializedLocalVariables() {
        this.initialized = true;
        this.emiViewPosition = -1;
    }

    public abstract void removeAllViews();

    public final void selectCurrentInstrument() {
        ArrayList<PaytmBaseView> arrayList = this.instrumentsBaseView;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            PaytmBaseView paytmBaseView = (PaytmBaseView) obj;
            if (paytmBaseView.isSelected() && !paytmBaseView.isDisabled()) {
                arrayList2.add(obj);
            }
        }
        PaytmBaseView paytmBaseView2 = (PaytmBaseView) CollectionsKt.firstOrNull((List) arrayList2);
        if (paytmBaseView2 != null) {
            broadcastForCurrentInstrumentSelection(this.instrumentsBaseView.indexOf(paytmBaseView2));
        }
    }

    public final void selectNextInstrument$nativesdk_release() {
        Object next;
        ArrayList<PaytmBaseView> arrayList = this.instrumentsBaseView;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            PaytmBaseView paytmBaseView = (PaytmBaseView) obj;
            if (paytmBaseView.isSelected() && !paytmBaseView.isDisabled()) {
                arrayList2.add(obj);
            }
        }
        if (!arrayList2.isEmpty()) {
            Iterator it2 = arrayList2.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!(((PaytmBaseView) next) instanceof WalletView));
            if (next == null) {
                return;
            }
        }
        broadcastForNextInstrumentSelection();
    }

    public final void setHashMapOldPaytmFeaturedBaseview(HashMap<Integer, PaytmBaseView> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.hashMapOldPaytmFeaturedBaseview = map;
    }

    public final void setInstrumentInflatedFirstTime(boolean z10) {
        this.isInstrumentInflatedFirstTime = z10;
    }

    public final void setInstruments(Instruments instruments) {
        Intrinsics.checkNotNullParameter(instruments, "<set-?>");
        this.instruments = instruments;
    }

    public final void setInstrumentsBaseView(ArrayList<PaytmBaseView> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.instrumentsBaseView = arrayList;
    }

    public final void setLinkedHashMap(LinkedHashMap<String, List<PaymentInstrumentView>> linkedHashMap) {
        this.linkedHashMap = linkedHashMap;
    }

    public final void setMClTpvFlowLayout(ConstraintLayout constraintLayout) {
        Intrinsics.checkNotNullParameter(constraintLayout, "<set-?>");
        this.mClTpvFlowLayout = constraintLayout;
    }

    public final void setMGridPaymentOptionView(GridPaymentOptionView gridPaymentOptionView) {
        this.mGridPaymentOptionView = gridPaymentOptionView;
    }

    public final void setMInstrumentsSelectionManager(InstrumentsSelectionManager instrumentsSelectionManager) {
        Intrinsics.checkNotNullParameter(instrumentsSelectionManager, "<set-?>");
        this.mInstrumentsSelectionManager = instrumentsSelectionManager;
    }

    public final void setMorePaymentSeperatorAdded$nativesdk_release(boolean z10) {
        this.isMorePaymentSeperatorAdded = z10;
    }

    public final void setPaytmBalanceInCategory(boolean z10) {
        this.paytmBalanceInCategory = z10;
    }

    public final void setPendingInstrumentSelection(boolean z10) {
        this.pendingInstrumentSelection = z10;
    }

    public final void setPpblView(PaytmBaseView paytmBaseView) {
        this.ppblView = paytmBaseView;
    }

    public final void setSelectedInstrument(PaytmBaseView paytmBaseView) {
        this.selectedInstrument = paytmBaseView;
    }

    public final void setTvPayUsingCashierAcctNum(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.tvPayUsingCashierAcctNum = textView;
    }

    public final void setWalletInstrument(PaymentInstrumentView.WalletView walletView) {
        this.walletInstrument = walletView;
    }

    public final void setWalletOnlyInstrumentAvailableInPaytmInstrument(boolean z10) {
        this.isWalletOnlyInstrumentAvailableInPaytmInstrument = z10;
    }

    public final void setWalletView(PaytmBaseView paytmBaseView) {
        this.walletView = paytmBaseView;
    }

    public abstract void showHiddenInstruments();

    public abstract void showLoader();

    public final void showTVPNoteMsg() {
        String tPVUPIAccount;
        if ((MerchantBL.getMerchantInstance().getMerchantStaticConfigInfo().containsKey(SDKConstants.KEY_DISABLE_TPV_MESSAGING) && Intrinsics.areEqual(MerchantBL.getMerchantInstance().getMerchantStaticConfigInfo().get(SDKConstants.KEY_DISABLE_TPV_MESSAGING), "Y")) || (tPVUPIAccount = getTPVUPIAccount()) == null) {
            return;
        }
        ConstraintLayout mClTpvFlowLayout = getMClTpvFlowLayout();
        mClTpvFlowLayout.setVisibility(0);
        Context context = mClTpvFlowLayout.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        mClTpvFlowLayout.setBackgroundTintList(ColorStateList.valueOf(SafeColors.color(SdkThemeUtils.wrapWithTheme(context), Kc.AAnYcst.backgroundNoticeWeak, R.color.pg_background_notice_weak)));
        mClTpvFlowLayout.invalidate();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            getTvPayUsingCashierAcctNum().setText(Html.fromHtml(activity.getString(R.string.pg_tpv_important_msg, tPVUPIAccount), 0));
        }
    }

    public abstract void showUpiEncouragementStrip(boolean showUpiEncouragementStrip, String issuingBankRegional, boolean isOfferAvailable, String offertext, UpiEncouragementStripListener upiEncouragementStripListener);

    public abstract void toggleHybridTextView();

    public abstract void updateTotalAmount(String amount);

    public final void wrongPinListener(UpiCheckStatusResponse checkStatusResponse) {
        Intrinsics.checkNotNullParameter(checkStatusResponse, "checkStatusResponse");
        int size = this.instrumentsBaseView.size();
        for (int i10 = 0; i10 < size; i10++) {
            PaytmBaseView paytmBaseView = this.instrumentsBaseView.get(i10);
            Intrinsics.checkNotNullExpressionValue(paytmBaseView, "get(...)");
            PaytmBaseView paytmBaseView2 = paytmBaseView;
            if ((paytmBaseView2 instanceof UpiPushView) && paytmBaseView2.isSelected()) {
                ((UpiPushView) paytmBaseView2).wrongPinListener(checkStatusResponse);
            } else if ((paytmBaseView2 instanceof UpiCollectViewNew) && paytmBaseView2.isSelected()) {
                ((UpiCollectViewNew) paytmBaseView2).wrongPinListener(checkStatusResponse);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0016J\n\u0010\t\u001a\u0004\u0018\u00010\nH\u0016¨\u0006\u000b"}, d2 = {"Lnet/one97/paytm/nativesdk/paymethods/views/fragments/BaseInstrumentSheet$CashierInstrumentCom;", "Lnet/one97/paytm/nativesdk/instruments/InstrumentListeneres;", "<init>", "(Lnet/one97/paytm/nativesdk/paymethods/views/fragments/BaseInstrumentSheet;)V", "closeCashier", "", "loadInstruments", "addMoneyInstruments", "", "getScrollView", "Landroidx/core/widget/NestedScrollView;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class CashierInstrumentCom extends InstrumentListeneres {
        public CashierInstrumentCom() {
        }

        @Override // net.one97.paytm.nativesdk.instruments.InstrumentListeneres
        public NestedScrollView getScrollView() {
            return BaseInstrumentSheet.this.provideScrollView();
        }

        @Override // net.one97.paytm.nativesdk.instruments.InstrumentListeneres
        public void loadInstruments(boolean addMoneyInstruments) {
            DirectPaymentBL.getInstance().setPaymentFlowBankOffer(addMoneyInstruments ? "ADDANDPAY" : "NONE");
            BaseInstrumentSheet.this.handleFPOResponseBankOffers(DirectPaymentBL.getInstance().getCjPayMethodResponse());
            BaseInstrumentSheet.this.removeAllViews();
            Iterator<PaytmBaseView> it2 = BaseInstrumentSheet.this.getInstrumentsBaseView().iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                PaytmBaseView next = it2.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                next.onDestroy();
            }
            BaseInstrumentSheet.this.getInstrumentsBaseView().clear();
            BaseInstrumentSheet.this.addPaymentInstruments(addMoneyInstruments);
            BaseInstrumentSheet.this.reInitializeVariables();
            BaseInstrumentSheet.this.checkMerchantRemainingLimit();
        }

        @Override // net.one97.paytm.nativesdk.instruments.InstrumentListeneres
        public void closeCashier() {
        }
    }

    public void disableAccessibility() {
    }

    public void enableAccessibility() {
    }

    public void performViewMoreLessClick() {
    }

    public void requestLayout() {
    }

    public void toggleProceedButtonOnView(boolean visibility) {
    }
}
