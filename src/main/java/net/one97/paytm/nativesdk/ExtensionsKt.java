package net.one97.paytm.nativesdk;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.Q5YIo;
import androidx.lifecycle.VaiTyLF;
import com.airbnb.lottie.LottieAnimationView;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import hby71.NwCF.cGjUweLtXwkulA;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.Utils.AmountFormatUtils;
import net.one97.paytm.nativesdk.Utils.DateFormatUtils;
import net.one97.paytm.nativesdk.Utils.InvalidLifeCycleOwner;
import net.one97.paytm.nativesdk.aio.emi_subvention.models.EmiSubventionBanks;
import net.one97.paytm.nativesdk.common.model.Body;
import net.one97.paytm.nativesdk.common.model.CJPayMethodResponse;
import net.one97.paytm.nativesdk.common.model.PaymentOffer;
import net.one97.paytm.nativesdk.common.model.SafeClickListener;
import net.one97.paytm.nativesdk.common.model.unifiedOffers.Tenure;
import net.one97.paytm.nativesdk.common.model.unifiedOffers.TenureDetail;
import net.one97.paytm.nativesdk.emi.EmiDetailsModel;
import net.one97.paytm.nativesdk.instruments.emi.savedCardList.adapter.BankFlowCardListItem;
import net.one97.paytm.nativesdk.util.ShimmerFrameLayout;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.storefront.mapper.SFAsyncDataSourceManager;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000¤\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\u001a(\u0010\u0005\u001a\u00028\u0000\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0086\b¢\u0006\u0004\b\u0005\u0010\u0006\u001aD\u0010\u000b\u001a\u00028\u0000\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\b\tH\u0086\bø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u001aG\u0010\u0011\u001a\u00020\b\"\b\b\u0000\u0010\u000e*\u00020\r\"\u000e\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u000f*\u0004\u0018\u00018\u00012\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\b0\u0007H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a+\u0010\u0016\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001b\u0010\u001a\u001a\u00020\b*\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001b\u0010\u001c\u001a\u00020\b*\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u001c\u0010\u001b\u001a\u0011\u0010\u001e\u001a\u00020\b*\u00020\u001d¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u001d\u0010!\u001a\u00020\b*\u0004\u0018\u00010 2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b!\u0010\"\u001a%\u0010&\u001a\u00020\b2\u0016\u0010%\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010$0#\"\u0004\u0018\u00010$¢\u0006\u0004\b&\u0010'\u001a%\u0010(\u001a\u00020\b2\u0016\u0010%\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010$0#\"\u0004\u0018\u00010$¢\u0006\u0004\b(\u0010'\u001a\u0015\u0010)\u001a\u0004\u0018\u00010\u0013*\u0004\u0018\u00010\u0013¢\u0006\u0004\b)\u0010*\u001a-\u0010\u0011\u001a\u00020+\"\b\b\u0000\u0010\u000e*\u00020\r\"\u000e\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u000f*\u0004\u0018\u00018\u0001¢\u0006\u0004\b\u0011\u0010,\u001a\u0013\u0010-\u001a\u00020+*\u0004\u0018\u00010\u0013¢\u0006\u0004\b-\u0010.\u001a\u0015\u0010/\u001a\u0004\u0018\u00010\u0013*\u0004\u0018\u00010\u0013¢\u0006\u0004\b/\u0010*\u001a<\u00103\u001a\u00020+*\u0004\u0018\u00010\u00132!\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b0\u0012\b\b1\u0012\u0004\b\b(2\u0012\u0004\u0012\u00020\b0\u0007H\u0086\bø\u0001\u0000¢\u0006\u0004\b3\u00104\u001a+\u00106\u001a\u00020\u0013\"\b\b\u0000\u0010\u000e*\u00020\r\"\u000e\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u000005*\u00028\u0001¢\u0006\u0004\b6\u00107\u001a\u0019\u0010;\u001a\u00020\b*\u0002082\u0006\u0010:\u001a\u000209¢\u0006\u0004\b;\u0010<\u001a\u0011\u0010=\u001a\u00020\b*\u00020$¢\u0006\u0004\b=\u0010>\u001a\u0011\u0010?\u001a\u00020\b*\u00020$¢\u0006\u0004\b?\u0010>\u001a\u0011\u0010@\u001a\u00020\b*\u00020$¢\u0006\u0004\b@\u0010>\u001a\u0011\u0010A\u001a\u00020\b*\u00020\u001d¢\u0006\u0004\bA\u0010\u001f\u001a%\u0010A\u001a\u00020\b*\u00020\u001d2\b\b\u0001\u0010C\u001a\u00020B2\b\b\u0002\u0010E\u001a\u00020D¢\u0006\u0004\bA\u0010F\u001a\u0011\u0010G\u001a\u00020\b*\u00020\u001d¢\u0006\u0004\bG\u0010\u001f\u001a\u0011\u0010I\u001a\u00020\b*\u00020H¢\u0006\u0004\bI\u0010J\u001a\u0011\u0010K\u001a\u00020\b*\u00020H¢\u0006\u0004\bK\u0010J\u001a6\u0010-\u001a\u00020\b*\u0004\u0018\u00010\u00132!\u0010L\u001a\u001d\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b0\u0012\b\b1\u0012\u0004\b\b(2\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b-\u0010\u0017\u001a\u0019\u0010N\u001a\u00020\b*\u00020$2\u0006\u0010M\u001a\u00020+¢\u0006\u0004\bN\u0010O\u001a\u001d\u0010Q\u001a\u00020\b*\u00020$2\n\b\u0002\u0010P\u001a\u0004\u0018\u00010+¢\u0006\u0004\bQ\u0010R\u001a!\u0010T\u001a\u00020\b2\f\u0010L\u001a\b\u0012\u0004\u0012\u00020\b0SH\u0086\bø\u0001\u0000¢\u0006\u0004\bT\u0010U\u001a\u0019\u0010X\u001a\u00020\b*\u00020V2\u0006\u0010W\u001a\u00020\u0018¢\u0006\u0004\bX\u0010Y\u001a3\u0010[\u001a\u00020+\"\b\b\u0000\u0010\u000e*\u00020\r\"\u000e\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u000f*\u00028\u00012\u0006\u0010Z\u001a\u00020B¢\u0006\u0004\b[\u0010\\\u001a%\u0010^\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0006\u0012\u0004\u0018\u00010\r0]\"\u0004\b\u0000\u0010\u0001*\u00028\u0000¢\u0006\u0004\b^\u0010_\u001a\"\u0010b\u001a\u00028\u0001\"\u0004\b\u0000\u0010`\"\u0006\b\u0001\u0010a\u0018\u0001*\u00028\u0000H\u0086\b¢\u0006\u0004\bb\u0010c\u001a1\u0010f\u001a\u00020\b2\u0006\u0010d\u001a\u00020\u00132\u0006\u0010e\u001a\u00020\u00132\f\u0010L\u001a\b\u0012\u0004\u0012\u00020\b0SH\u0086\bø\u0001\u0000¢\u0006\u0004\bf\u0010g\u001a\u001f\u0010i\u001a\u0004\u0018\u00010\u0013*\u0004\u0018\u00010\u00132\b\u0010h\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\bi\u0010j\u001a\u0011\u0010I\u001a\u00020\b*\u00020\u001d¢\u0006\u0004\bI\u0010\u001f\u001a\u0011\u0010k\u001a\u00020\b*\u00020\u001d¢\u0006\u0004\bk\u0010\u001f\u001a\u0011\u0010K\u001a\u00020\b*\u00020\u001d¢\u0006\u0004\bK\u0010\u001f\u001a\u0019\u0010l\u001a\u00020\b*\u00020$2\u0006\u0010W\u001a\u00020\u0018¢\u0006\u0004\bl\u0010m\u001a\u0019\u0010n\u001a\u00020\b*\u00020$2\u0006\u0010W\u001a\u00020\u0018¢\u0006\u0004\bn\u0010m\u001a\u0019\u0010o\u001a\u00020\b*\u00020 2\u0006\u0010W\u001a\u00020\u0018¢\u0006\u0004\bo\u0010p\u001a\u0011\u0010q\u001a\u00020\b*\u00020$¢\u0006\u0004\bq\u0010>\u001a\u0011\u0010r\u001a\u00020\b*\u00020$¢\u0006\u0004\br\u0010>\u001a\u001d\u0010u\u001a\u0004\u0018\u00010t*\u00020\u00182\b\u0010s\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\bu\u0010v\u001a%\u0010x\u001a\u00020\b*\u00020$2\u0012\u0010w\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\bx\u0010y\u001a\u001b\u0010{\u001a\u00020\u0013*\u00020\u00132\b\b\u0002\u0010z\u001a\u00020\u0013¢\u0006\u0004\b{\u0010j\u001a\u0013\u0010}\u001a\u00020\u0013*\u0004\u0018\u00010|¢\u0006\u0004\b}\u0010~\u001a\u001e\u0010\u0080\u0001\u001a\u00020\b*\u0004\u0018\u00010 2\u0006\u0010\u0014\u001a\u00020\u007f¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001\u001a\u0015\u0010\u0083\u0001\u001a\u00020\b*\u00030\u0082\u0001¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001\u001a\u0015\u0010\u0085\u0001\u001a\u00020\b*\u00030\u0082\u0001¢\u0006\u0006\b\u0085\u0001\u0010\u0084\u0001\u001a\u0013\u0010=\u001a\u00020\b*\u00030\u0086\u0001¢\u0006\u0005\b=\u0010\u0087\u0001\u001a\u0013\u0010?\u001a\u00020\b*\u00030\u0086\u0001¢\u0006\u0005\b?\u0010\u0087\u0001\u001a\u0015\u0010\u0088\u0001\u001a\u00020+*\u00030\u0086\u0001¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001\u001aJ\u0010\u008e\u0001\u001a\u00020\b\"\u0004\b\u0000\u0010\u000e*\u0014\u0012\u0004\u0012\u00028\u00000\u008a\u0001j\t\u0012\u0004\u0012\u00028\u0000`\u008b\u00012\u0007\u0010\u008c\u0001\u001a\u00028\u00002\r\u0010\u008d\u0001\u001a\b\u0012\u0004\u0012\u00020+0SH\u0086\bø\u0001\u0000¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001\u001a\u0018\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u0091\u0001*\u00030\u0090\u0001¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001\u001a\u0018\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u0091\u0001*\u00030\u0094\u0001¢\u0006\u0006\b\u0092\u0001\u0010\u0095\u0001\u001a\u001f\u0010\u0099\u0001\u001a\f\u0012\u0005\u0012\u00030\u0098\u0001\u0018\u00010\u0097\u0001*\u00030\u0096\u0001¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001\u001a0\u0010\u009e\u0001\u001a\u00020\b*\u00030\u009b\u00012\u0019\u0010\u009d\u0001\u001a\u0014\u0012\u0005\u0012\u00030\u009c\u0001\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\b\t¢\u0006\u0006\b\u009e\u0001\u0010\u009f\u0001\u001a\u0017\u0010 \u0001\u001a\u00020+*\u0005\u0018\u00010\u0096\u0001¢\u0006\u0006\b \u0001\u0010¡\u0001\u001a(\u0010\u0004\u001a\u00020\u0003\"\t\b\u0000\u0010¢\u0001*\u00020\u00002\r\u0010£\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000S¢\u0006\u0005\b\u0004\u0010¤\u0001\u001aD\u0010¨\u0001\u001a\u0018\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u008a\u0001j\u000b\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\u008b\u0001\"\u000b\b\u0000\u0010\u0001\u0018\u0001*\u00030¥\u0001*\u00030¦\u00012\u0007\u0010§\u0001\u001a\u00020\u0013H\u0086\b¢\u0006\u0006\b¨\u0001\u0010©\u0001\u001a0\u0010ª\u0001\u001a\u0004\u0018\u00018\u0000\"\u000b\b\u0000\u0010\u0001\u0018\u0001*\u00030¥\u0001*\u00030¦\u00012\u0007\u0010§\u0001\u001a\u00020\u0013H\u0086\b¢\u0006\u0006\bª\u0001\u0010«\u0001\u001a0\u0010\u00ad\u0001\u001a\u0004\u0018\u00018\u0000\"\u000b\b\u0000\u0010\u0001\u0018\u0001*\u00030¬\u0001*\u00030¦\u00012\u0007\u0010§\u0001\u001a\u00020\u0013H\u0086\b¢\u0006\u0006\b\u00ad\u0001\u0010®\u0001\u001a\u0016\u0010¯\u0001\u001a\u00020|*\u0004\u0018\u00010|¢\u0006\u0006\b¯\u0001\u0010°\u0001\u001a\u001f\u0010²\u0001\u001a\u00020+*\u00020\u00132\t\u0010±\u0001\u001a\u0004\u0018\u00010\u0013¢\u0006\u0006\b²\u0001\u0010³\u0001\u001a\u001e\u0010µ\u0001\u001a\u00020\u0013*\u0004\u0018\u00010\u00132\u0007\u0010´\u0001\u001a\u00020\u0013¢\u0006\u0005\bµ\u0001\u0010j\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006¶\u0001"}, d2 = {"Landroidx/lifecycle/Q5YIo;", "T", "Landroidx/lifecycle/VaiTyLF;", "Landroidx/lifecycle/KpPYc30$RFQ3AA8;", "viewModelFactory", "getViewModel", "(Landroidx/lifecycle/VaiTyLF;Landroidx/lifecycle/KpPYc30$RFQ3AA8;)Landroidx/lifecycle/Q5YIo;", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", ScanNPayPaymentsConstants.BODY, "withViewModel", "(Landroidx/lifecycle/VaiTyLF;Landroidx/lifecycle/KpPYc30$RFQ3AA8;Lkotlin/jvm/functions/Function1;)Landroidx/lifecycle/Q5YIo;", "", "E", "", "func", "isNotNullNotEmpty", "(Ljava/util/Collection;Lkotlin/jvm/functions/Function1;)V", "", "text", "callback", "runIfTextNotNullAndEmpty", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Landroid/content/Context;", "str", "showToast", "(Landroid/content/Context;Ljava/lang/String;)V", "showLongToast", "Lcom/airbnb/lottie/LottieAnimationView;", "initAnimation", "(Lcom/airbnb/lottie/LottieAnimationView;)V", "Landroid/widget/TextView;", "safeAssign", "(Landroid/widget/TextView;Ljava/lang/String;)V", "", "Landroid/view/View;", SFAsyncDataSourceManager.DESTINATION_VIEWS, "hideViews", "([Landroid/view/View;)V", "showViews", "toCamelCase", "(Ljava/lang/String;)Ljava/lang/String;", "", "(Ljava/util/Collection;)Z", "isNotNullNotBlank", "(Ljava/lang/String;)Z", "getStringIfNotBlank", "Lkotlin/ParameterName;", "name", "value", "ifNotNullNotBlank", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Z", "", "nameToLowercase", "(Ljava/lang/Enum;)Ljava/lang/String;", "Landroidx/constraintlayout/widget/Group;", "Landroid/view/View$OnClickListener;", "listener", "setAllOnClickListener", "(Landroidx/constraintlayout/widget/Group;Landroid/view/View$OnClickListener;)V", p497q7.SFMiYa.WEEX_VIEW_VISIBLE_KEY, "(Landroid/view/View;)V", "gone", "invisible", "startLoaderAnimation", "", "id", "", "animationSpeed", "(Lcom/airbnb/lottie/LottieAnimationView;IF)V", "stopLoaderAnimation", "Lnet/one97/paytm/nativesdk/util/ShimmerFrameLayout;", "startAnimation", "(Lnet/one97/paytm/nativesdk/util/ShimmerFrameLayout;)V", "stopAnimation", "function", "visibility", "setVisibility", "(Landroid/view/View;Z)V", "animate", "toggleVisibility", "(Landroid/view/View;Ljava/lang/Boolean;)V", "Lkotlin/Function0;", "safeBlock", "(Lkotlin/jvm/functions/Function0;)V", "Landroidx/lifecycle/LksRT6;", "context", "attachToLifecycleOwner", "(Landroidx/lifecycle/LksRT6;Landroid/content/Context;)V", "i", "hasIndex", "(Ljava/util/Collection;I)Z", "", "serializeToMap", "(Ljava/lang/Object;)Ljava/util/Map;", "I", "O", "convert", "(Ljava/lang/Object;)Ljava/lang/Object;", "classname", "label", "safeBlockWithLogging", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "defaultString", "getSafeString", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "startAnimationForMLP", "enableButton", "(Landroid/view/View;Landroid/content/Context;)V", "disableButton", "setDrawableRight", "(Landroid/widget/TextView;Landroid/content/Context;)V", "hideButton", "showButton", "cont", "Landroid/app/Activity;", "recursivelyPullActivity", "(Landroid/content/Context;Landroid/content/Context;)Landroid/app/Activity;", "onSafeClick", "setSafeOnClickListener", "(Landroid/view/View;Lkotlin/jvm/functions/Function1;)V", "format", "getTimestamp", "", "priceWithDecimal", "(Ljava/lang/Double;)Ljava/lang/String;", "", "showAndSetText", "(Landroid/widget/TextView;Ljava/lang/CharSequence;)V", "Laedbszp/MY3jR;", "sendDisableUiInteractionBroadcast", "(Laedbszp/MY3jR;)V", "sendEnableUiInteractionBroadcast", "Landroidx/databinding/ObservableInt;", "(Landroidx/databinding/ObservableInt;)V", "isVisible", "(Landroidx/databinding/ObservableInt;)Z", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "element", "predicate", "addIf", "(Ljava/util/ArrayList;Ljava/lang/Object;Lkotlin/jvm/functions/Function0;)V", "Lnet/one97/paytm/nativesdk/instruments/emi/savedCardList/adapter/BankFlowCardListItem$EmiSavedCardListItem;", "Lnet/one97/paytm/nativesdk/common/model/unifiedOffers/Tenure;", "getTenure", "(Lnet/one97/paytm/nativesdk/instruments/emi/savedCardList/adapter/BankFlowCardListItem$EmiSavedCardListItem;)Lnet/one97/paytm/nativesdk/common/model/unifiedOffers/Tenure;", "Lnet/one97/paytm/nativesdk/emi/EmiDetailsModel;", "(Lnet/one97/paytm/nativesdk/emi/EmiDetailsModel;)Lnet/one97/paytm/nativesdk/common/model/unifiedOffers/Tenure;", "Lnet/one97/paytm/nativesdk/common/model/CJPayMethodResponse;", "", "Lnet/one97/paytm/nativesdk/aio/emi_subvention/models/EmiSubventionBanks;", "getEmiBanks", "(Lnet/one97/paytm/nativesdk/common/model/CJPayMethodResponse;)Ljava/util/List;", "Lnet/one97/paytm/nativesdk/common/model/PaymentOffer;", "Lnet/one97/paytm/nativesdk/common/model/PaymentOffer$Offer;", "block", "offer", "(Lnet/one97/paytm/nativesdk/common/model/PaymentOffer;Lkotlin/jvm/functions/Function1;)V", "isValid", "(Lnet/one97/paytm/nativesdk/common/model/CJPayMethodResponse;)Z", "VM", "initializer", "(Lkotlin/jvm/functions/Function0;)Landroidx/lifecycle/KpPYc30$RFQ3AA8;", "Landroid/os/Parcelable;", "Landroid/os/Bundle;", "key", "parcelableArrayList", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/util/ArrayList;", "parcelable", "(Landroid/os/Bundle;Ljava/lang/String;)Landroid/os/Parcelable;", "Ljava/io/Serializable;", "serializable", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/io/Serializable;", "safeDouble", "(Ljava/lang/Double;)D", StateTabSnapshotBuilder.GROUP_OTHER, "equalsIgnoringCase", "(Ljava/lang/String;Ljava/lang/String;)Z", "fallback", "getSafeStringNew", "nativesdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ExtensionsKt {
    public static final <E> void addIf(ArrayList<E> arrayList, E e10, Function0<Boolean> predicate) {
        Intrinsics.checkNotNullParameter(arrayList, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        if (predicate.invoke().booleanValue()) {
            arrayList.add(e10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void attachToLifecycleOwner(androidx.lifecycle.LksRT6 lksRT6, Context context) throws InvalidLifeCycleOwner {
        Intrinsics.checkNotNullParameter(lksRT6, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        if (!(context instanceof androidx.lifecycle.RkdvoZ)) {
            throw new InvalidLifeCycleOwner("Context should be instance of Lifecycle Owner");
        }
        ((androidx.lifecycle.RkdvoZ) context).getLifecycle().eszJ2B0a(lksRT6);
    }

    public static final /* synthetic */ <I, O> O convert(I i10) {
        Gson gson = new Gson();
        String json = new Gson().toJson(i10);
        Intrinsics.needClassReification();
        return (O) gson.fromJson(json, new TypeToken<O>() { // from class: net.one97.paytm.nativesdk.ExtensionsKt.convert.1
        }.getType());
    }

    public static final void disableButton(View view, Context context) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        view.setEnabled(false);
        view.setClickable(false);
    }

    public static final void enableButton(View view, Context context) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        view.setEnabled(true);
        view.setClickable(true);
    }

    public static final boolean equalsIgnoringCase(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return StringsKt.equals(str, str2, true);
    }

    public static final List<EmiSubventionBanks> getEmiBanks(CJPayMethodResponse cJPayMethodResponse) {
        Intrinsics.checkNotNullParameter(cJPayMethodResponse, "<this>");
        Body body = cJPayMethodResponse.getBody();
        if (body != null) {
            return body.getEmiSubventionBanks();
        }
        return null;
    }

    public static final String getSafeString(String str, String str2) {
        return (str == null || str.length() <= 0) ? str2 : str;
    }

    public static final String getSafeStringNew(String str, String fallback) {
        Intrinsics.checkNotNullParameter(fallback, "fallback");
        return (str == null || StringsKt.isBlank(str)) ? fallback : str;
    }

    public static final String getStringIfNotBlank(String str) {
        if (str == null || str.length() <= 0) {
            return null;
        }
        return str;
    }

    public static final Tenure getTenure(BankFlowCardListItem.EmiSavedCardListItem emiSavedCardListItem) {
        TenureDetail tenureDetails;
        Intrinsics.checkNotNullParameter(emiSavedCardListItem, "<this>");
        EmiDetailsModel emiDetailsModel = emiSavedCardListItem.getEmiDetailsModel();
        if (emiDetailsModel == null || (tenureDetails = emiDetailsModel.getTenureDetails()) == null) {
            return null;
        }
        return tenureDetails.getTenure();
    }

    public static final String getTimestamp(String str, String format) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(format, "format");
        Long lValueOf = Long.valueOf(System.currentTimeMillis());
        try {
            lValueOf = Long.valueOf(Long.parseLong(str));
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        return DateFormatUtils.getDateFromMiliSeconds(lValueOf, format);
    }

    public static /* synthetic */ String getTimestamp$default(String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str2 = "dd MMM, hh:mm a";
        }
        return getTimestamp(str, str2);
    }

    public static final /* synthetic */ <T extends Q5YIo> T getViewModel(VaiTyLF vaiTyLF, KpPYc30.RFQ3AA8 viewModelFactory) {
        Intrinsics.checkNotNullParameter(vaiTyLF, "<this>");
        Intrinsics.checkNotNullParameter(viewModelFactory, "viewModelFactory");
        KpPYc30 kpPYc30 = new KpPYc30(vaiTyLF, viewModelFactory);
        Intrinsics.reifiedOperationMarker(4, "T");
        return (T) kpPYc30.eszJ2B0a(Q5YIo.class);
    }

    public static final void gone(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(8);
    }

    public static final <E, T extends Collection<? extends E>> boolean hasIndex(T t10, int i10) {
        Intrinsics.checkNotNullParameter(t10, "<this>");
        return i10 >= 0 && !t10.isEmpty() && i10 < t10.size();
    }

    public static final void hideButton(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setEnabled(false);
        view.setClickable(false);
        view.setVisibility(8);
    }

    public static final void hideViews(View... views) {
        Intrinsics.checkNotNullParameter(views, "views");
        for (View view : views) {
            if (view != null) {
                gone(view);
            }
        }
    }

    public static final boolean ifNotNullNotBlank(String str, Function1<? super String, Unit> func) {
        Intrinsics.checkNotNullParameter(func, "func");
        if (str == null || str.length() <= 0) {
            return false;
        }
        func.invoke(str);
        return true;
    }

    public static final void initAnimation(LottieAnimationView lottieAnimationView) {
        Intrinsics.checkNotNullParameter(lottieAnimationView, "<this>");
        lottieAnimationView.setAnimation("payment-success.json");
        lottieAnimationView.setRepeatCount(-1);
        lottieAnimationView.playAnimation();
    }

    public static final void invisible(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(4);
    }

    public static final boolean isNotNullNotBlank(String str) {
        return str != null && str.length() > 0;
    }

    public static final <E, T extends Collection<? extends E>> void isNotNullNotEmpty(T t10, Function1<? super T, Unit> func) {
        Intrinsics.checkNotNullParameter(func, "func");
        if (t10 == null || t10.isEmpty()) {
            return;
        }
        func.invoke(t10);
    }

    public static final boolean isValid(CJPayMethodResponse cJPayMethodResponse) {
        return (cJPayMethodResponse == null || cJPayMethodResponse.getBody() == null) ? false : true;
    }

    public static final boolean isVisible(ObservableInt observableInt) {
        Intrinsics.checkNotNullParameter(observableInt, "<this>");
        return observableInt.get() == 0;
    }

    public static final <E, T extends Enum<E>> String nameToLowercase(T t10) {
        Intrinsics.checkNotNullParameter(t10, "<this>");
        String lowerCase = t10.name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    public static final void offer(PaymentOffer paymentOffer, Function1<? super PaymentOffer.Offer, Unit> block) {
        Intrinsics.checkNotNullParameter(paymentOffer, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        PaymentOffer.Offer offer = new PaymentOffer.Offer();
        block.invoke(offer);
        paymentOffer.setOffer(offer);
    }

    public static final /* synthetic */ <T extends Parcelable> ArrayList<T> parcelableArrayList(Bundle bundle, String key) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (Build.VERSION.SDK_INT < 33) {
            return bundle.getParcelableArrayList(key);
        }
        Intrinsics.reifiedOperationMarker(4, "T");
        return bundle.getParcelableArrayList(key, Parcelable.class);
    }

    public static final String priceWithDecimal(Double d10) {
        if (d10 == null) {
            return "";
        }
        try {
            return AmountFormatUtils.priceWithDecimal(d10.doubleValue());
        } catch (Exception unused) {
            return "";
        }
    }

    public static final Activity recursivelyPullActivity(Context context, Context context2) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        if (context2 == null) {
            return null;
        }
        if (context2 instanceof Activity) {
            return (Activity) context2;
        }
        if (context2 instanceof ContextWrapper) {
            return recursivelyPullActivity(context, ((ContextWrapper) context2).getBaseContext());
        }
        return null;
    }

    public static final void runIfTextNotNullAndEmpty(String str, Function1<? super String, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (str == null || str.length() == 0) {
            return;
        }
        callback.invoke(str);
    }

    public static final void safeAssign(TextView textView, String str) {
        if (str == null || str.length() == 0) {
            if (textView != null) {
                textView.setVisibility(8);
            }
        } else {
            if (textView != null) {
                textView.setVisibility(0);
            }
            if (textView != null) {
                textView.setText(str);
            }
        }
    }

    public static final void safeBlock(Function0<Unit> function) {
        Intrinsics.checkNotNullParameter(function, "function");
        try {
            function.invoke();
        } catch (Exception unused) {
        }
    }

    public static final void safeBlockWithLogging(String classname, String label, Function0<Unit> function) {
        Intrinsics.checkNotNullParameter(classname, "classname");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(function, "function");
        try {
            function.invoke();
        } catch (Exception e10) {
            if (PaytmSDK.getCallbackListener() != null) {
                PaytmSDK.getCallbackListener().logException(classname, label, e10);
            }
        }
    }

    public static final double safeDouble(Double d10) {
        if (d10 == null) {
            return 0.0d;
        }
        return d10.doubleValue();
    }

    public static final void sendDisableUiInteractionBroadcast(aedbszp.MY3jR mY3jR) {
        Intrinsics.checkNotNullParameter(mY3jR, "<this>");
        Intent intent = new Intent();
        intent.setAction(SDKConstants.INTENT_ACTION_DISABLE_UI_INTERATION);
        mY3jR.zDWsfFRp(intent);
    }

    public static final void sendEnableUiInteractionBroadcast(aedbszp.MY3jR mY3jR) {
        Intrinsics.checkNotNullParameter(mY3jR, "<this>");
        Intent intent = new Intent();
        intent.setAction(SDKConstants.INTENT_ACTION_ENABLE_UI_INTERATION);
        mY3jR.zDWsfFRp(intent);
    }

    public static final /* synthetic */ <T extends Serializable> T serializable(Bundle bundle, String key) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (Build.VERSION.SDK_INT >= 33) {
            Intrinsics.reifiedOperationMarker(4, "T");
            return (T) bundle.getSerializable(key, Serializable.class);
        }
        T t10 = (T) bundle.getSerializable(key);
        Intrinsics.reifiedOperationMarker(1, "T");
        return t10;
    }

    public static final <T> Map<String, Object> serializeToMap(T t10) {
        return (Map) new Gson().fromJson(new Gson().toJson(t10), new TypeToken<Map<String, ? extends Object>>() { // from class: net.one97.paytm.nativesdk.ExtensionsKt$serializeToMap$$inlined$convert$1
        }.getType());
    }

    public static final void setAllOnClickListener(Group group, View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(group, "<this>");
        Intrinsics.checkNotNullParameter(listener, "listener");
        int[] referencedIds = group.getReferencedIds();
        Intrinsics.checkNotNullExpressionValue(referencedIds, "getReferencedIds(...)");
        for (int i10 : referencedIds) {
            group.getRootView().findViewById(i10).setOnClickListener(listener);
        }
    }

    public static final void setDrawableRight(TextView textView, Context context) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, fc6oya3h.RFQ3AA8.osx7Pl0E(context, R.drawable.ic_info_cvv), (Drawable) null);
    }

    public static final void setSafeOnClickListener(View view, final Function1<? super View, Unit> onSafeClick) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(onSafeClick, "onSafeClick");
        view.setOnClickListener(new SafeClickListener(0, new Function1() { // from class: net.one97.paytm.nativesdk.JQAVH
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ExtensionsKt.setSafeOnClickListener$lambda$7(onSafeClick, (View) obj);
            }
        }, 1, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setSafeOnClickListener$lambda$7(Function1 function1, View it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        function1.invoke(it2);
        return Unit.INSTANCE;
    }

    public static final void setVisibility(View view, boolean z10) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (z10) {
            visible(view);
        } else {
            gone(view);
        }
    }

    public static final void showAndSetText(TextView textView, CharSequence text) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (textView == null) {
            return;
        }
        textView.setVisibility(0);
        textView.setText(text);
    }

    public static final void showButton(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setEnabled(true);
        view.setClickable(true);
        view.setVisibility(0);
    }

    public static final void showLongToast(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        if (str != null) {
            Toast.makeText(context, str, 1).show();
        }
    }

    public static final void showToast(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        if (str != null) {
            Toast.makeText(context, str, 0).show();
        }
    }

    public static final void showViews(View... views) {
        Intrinsics.checkNotNullParameter(views, "views");
        for (View view : views) {
            if (view != null) {
                visible(view);
            }
        }
    }

    public static final void startAnimation(ShimmerFrameLayout shimmerFrameLayout) {
        Intrinsics.checkNotNullParameter(shimmerFrameLayout, "<this>");
        visible(shimmerFrameLayout);
        shimmerFrameLayout.startShimmerAnimation();
    }

    public static final void startAnimationForMLP(LottieAnimationView lottieAnimationView) {
        Intrinsics.checkNotNullParameter(lottieAnimationView, "<this>");
        lottieAnimationView.setVisibility(0);
        lottieAnimationView.setAnimation(R.raw.confetti);
        lottieAnimationView.loop(false);
        lottieAnimationView.playAnimation();
    }

    public static final void startLoaderAnimation(LottieAnimationView lottieAnimationView) {
        Intrinsics.checkNotNullParameter(lottieAnimationView, "<this>");
        visible(lottieAnimationView);
        lottieAnimationView.setAnimation("Payments-Loader.json");
        lottieAnimationView.loop(true);
        lottieAnimationView.playAnimation();
    }

    public static /* synthetic */ void startLoaderAnimation$default(LottieAnimationView lottieAnimationView, int i10, float f10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            f10 = 1.0f;
        }
        startLoaderAnimation(lottieAnimationView, i10, f10);
    }

    public static final void stopAnimation(ShimmerFrameLayout shimmerFrameLayout) {
        Intrinsics.checkNotNullParameter(shimmerFrameLayout, "<this>");
        gone(shimmerFrameLayout);
        shimmerFrameLayout.stopShimmerAnimation();
    }

    public static final void stopLoaderAnimation(LottieAnimationView lottieAnimationView) {
        Intrinsics.checkNotNullParameter(lottieAnimationView, "<this>");
        gone(lottieAnimationView);
        lottieAnimationView.cancelAnimation();
    }

    public static final String toCamelCase(String str) {
        if (str == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder(str.length());
        List<String> listSplit = new Regex(" ").split(str, 0);
        ArrayList<String> arrayList = new ArrayList();
        for (Object obj : listSplit) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        for (String str2 : arrayList) {
            sb2.append(Character.toUpperCase(str2.charAt(0)));
            String strSubstring = str2.substring(1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            String lowerCase = strSubstring.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            sb2.append(lowerCase);
            sb2.append(" ");
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return StringsKt.trim((CharSequence) string).toString();
    }

    public static final void toggleVisibility(View view, Boolean bool) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (view.getVisibility() == 0) {
            gone(view);
            if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                view.animate().setDuration(300L).alpha(0.0f);
                return;
            }
            return;
        }
        visible(view);
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            view.animate().setDuration(300L).alpha(1.0f);
        }
    }

    public static /* synthetic */ void toggleVisibility$default(View view, Boolean bool, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bool = Boolean.FALSE;
        }
        toggleVisibility(view, bool);
    }

    public static final <VM extends Q5YIo> KpPYc30.RFQ3AA8 viewModelFactory(final Function0<? extends VM> initializer) {
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        return new KpPYc30.RFQ3AA8() { // from class: net.one97.paytm.nativesdk.ExtensionsKt.viewModelFactory.1
            @Override // androidx.lifecycle.KpPYc30.RFQ3AA8
            public /* bridge */ /* synthetic */ Q5YIo create(Class cls, giothpj5.MY3jR mY3jR) {
                return super.create(cls, mY3jR);
            }

            @Override // androidx.lifecycle.KpPYc30.RFQ3AA8
            public /* bridge */ /* synthetic */ Q5YIo create(KClass kClass, giothpj5.MY3jR mY3jR) {
                return super.create(kClass, mY3jR);
            }

            @Override // androidx.lifecycle.KpPYc30.RFQ3AA8
            public <T extends Q5YIo> T create(Class<T> modelClass) {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                Object objInvoke = initializer.invoke();
                Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type T of net.one97.paytm.nativesdk.ExtensionsKt.viewModelFactory.<no name provided>.create");
                return (T) objInvoke;
            }
        };
    }

    public static final void visible(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(0);
    }

    public static final /* synthetic */ <T extends Q5YIo> T withViewModel(VaiTyLF vaiTyLF, KpPYc30.RFQ3AA8 viewModelFactory, Function1<? super T, Unit> body) {
        Intrinsics.checkNotNullParameter(vaiTyLF, "<this>");
        Intrinsics.checkNotNullParameter(viewModelFactory, "viewModelFactory");
        Intrinsics.checkNotNullParameter(body, "body");
        KpPYc30 kpPYc30 = new KpPYc30(vaiTyLF, viewModelFactory);
        Intrinsics.reifiedOperationMarker(4, "T");
        Q5YIo q5YIoEszJ2B0a = kpPYc30.eszJ2B0a(Q5YIo.class);
        body.invoke(q5YIoEszJ2B0a);
        return q5YIoEszJ2B0a;
    }

    public static final Tenure getTenure(EmiDetailsModel emiDetailsModel) {
        Intrinsics.checkNotNullParameter(emiDetailsModel, "<this>");
        TenureDetail tenureDetails = emiDetailsModel.getTenureDetails();
        if (tenureDetails != null) {
            return tenureDetails.getTenure();
        }
        return null;
    }

    public static final void gone(ObservableInt observableInt) {
        Intrinsics.checkNotNullParameter(observableInt, "<this>");
        observableInt.set(8);
    }

    public static final void isNotNullNotBlank(String str, Function1<? super String, Unit> function) {
        Intrinsics.checkNotNullParameter(function, "function");
        if (isNotNullNotBlank(str)) {
            Intrinsics.checkNotNull(str);
            function.invoke(str);
        }
    }

    public static final /* synthetic */ <T extends Parcelable> T parcelable(Bundle bundle, String key) {
        Intrinsics.checkNotNullParameter(bundle, cGjUweLtXwkulA.acH);
        Intrinsics.checkNotNullParameter(key, "key");
        if (Build.VERSION.SDK_INT < 33) {
            return (T) bundle.getParcelable(key);
        }
        Intrinsics.reifiedOperationMarker(4, "T");
        return (T) bundle.getParcelable(key, Parcelable.class);
    }

    public static final void visible(ObservableInt observableInt) {
        Intrinsics.checkNotNullParameter(observableInt, "<this>");
        observableInt.set(0);
    }

    public static final <E, T extends Collection<? extends E>> boolean isNotNullNotEmpty(T t10) {
        return (t10 == null || t10.isEmpty()) ? false : true;
    }

    public static final void startAnimation(LottieAnimationView lottieAnimationView) {
        Intrinsics.checkNotNullParameter(lottieAnimationView, "<this>");
        lottieAnimationView.setVisibility(0);
        lottieAnimationView.setAnimation("Payments-Loader.json");
        lottieAnimationView.setRepeatCount(-1);
        lottieAnimationView.playAnimation();
    }

    public static final void stopAnimation(LottieAnimationView lottieAnimationView) {
        Intrinsics.checkNotNullParameter(lottieAnimationView, "<this>");
        lottieAnimationView.setVisibility(8);
        lottieAnimationView.pauseAnimation();
    }

    public static final void startLoaderAnimation(LottieAnimationView lottieAnimationView, int i10, float f10) {
        Intrinsics.checkNotNullParameter(lottieAnimationView, "<this>");
        visible(lottieAnimationView);
        lottieAnimationView.setAnimation(i10);
        lottieAnimationView.loop(false);
        lottieAnimationView.setSpeed(f10);
        lottieAnimationView.playAnimation();
    }
}
