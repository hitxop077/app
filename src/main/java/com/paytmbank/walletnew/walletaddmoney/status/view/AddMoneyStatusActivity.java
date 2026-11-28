package com.paytmbank.walletnew.walletaddmoney.status.view;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Point;
import android.os.Bundle;
import android.os.Handler;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.app.ActionBar;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.FragmentManager;
import com.airbnb.lottie.LottieAnimationView;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.BlLMP4ep;
import com.paytmbank.walletnew.DuP75;
import com.paytmbank.walletnew.Fl8VXU;
import com.paytmbank.walletnew.GOEop;
import com.paytmbank.walletnew.IN53Wicu;
import com.paytmbank.walletnew.KOcix7AQ;
import com.paytmbank.walletnew.LWoSaCGL;
import com.paytmbank.walletnew.Ln4GY;
import com.paytmbank.walletnew.M5kWDf;
import com.paytmbank.walletnew.MGkQJbs;
import com.paytmbank.walletnew.MkXy0K3;
import com.paytmbank.walletnew.NTSBUX;
import com.paytmbank.walletnew.OQe6H;
import com.paytmbank.walletnew.Ojk7cd;
import com.paytmbank.walletnew.R19Com;
import com.paytmbank.walletnew.R4Fn7SA;
import com.paytmbank.walletnew.UEMbFFg;
import com.paytmbank.walletnew.UpCEL;
import com.paytmbank.walletnew.VAi7Yi;
import com.paytmbank.walletnew.VPdoP;
import com.paytmbank.walletnew.VxC6IxVA;
import com.paytmbank.walletnew.Wgo6ZTRg;
import com.paytmbank.walletnew.XbZQF;
import com.paytmbank.walletnew.XpQK7;
import com.paytmbank.walletnew.YPuLKyXn;
import com.paytmbank.walletnew.coreModel.PBOrderSummary;
import com.paytmbank.walletnew.provider.AddMoneyDeepLinkConstant;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyListenerProvider;
import com.paytmbank.walletnew.utilitycommon.IAddMoneyListener;
import com.paytmbank.walletnew.utilitycommon.LNd998w;
import com.paytmbank.walletnew.utilitycommon.PassbookType;
import com.paytmbank.walletnew.utilitycommon.c;
import com.paytmbank.walletnew.walletaddmoney.status.view.AddMoneyStatusActivity;
import com.paytmbank.walletnew.walletwrapper.WalletBaseActivity;
import com.paytmbank.walletnew.walletwrapper.WalletIJRDataModel;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryPayment;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;
import net.one97.storefront.utils.SFConstants;
import p497q7.Lx1jI;
import p497q7.SFMiYa;
import p497q7.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000à\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 º\u00012\u00060\u0001j\u0002`\u00022\u00020\u00032\u00060\u0004j\u0002`\u00052\u00020\u0006:\u0002»\u0001B\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\bJ\u0017\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0013\u0010\bJ\u000f\u0010\u0014\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0014\u0010\bJ\u000f\u0010\u0015\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0015\u0010\bJ\u000f\u0010\u0016\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0016\u0010\bJ\u000f\u0010\u0017\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0017\u0010\bJ\u000f\u0010\u0018\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0018\u0010\bJ\u000f\u0010\u0019\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0019\u0010\bJ\u001f\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001f\u0010\bJ\u000f\u0010 \u001a\u00020\tH\u0002¢\u0006\u0004\b \u0010\bJ\u000f\u0010!\u001a\u00020\tH\u0002¢\u0006\u0004\b!\u0010\bJ#\u0010#\u001a\u00020\t2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001a2\b\u0010\"\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b#\u0010\u001eJ\u0019\u0010%\u001a\u00020\t2\b\u0010$\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b%\u0010&J\u001b\u0010*\u001a\u00020\t2\n\u0010)\u001a\u00060'j\u0002`(H\u0002¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\tH\u0002¢\u0006\u0004\b,\u0010\bJ\u001f\u0010/\u001a\u00020\t2\u0006\u0010.\u001a\u00020-2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b/\u00100J/\u00108\u001a\u00020\t2\u0006\u00102\u001a\u0002012\u0006\u00104\u001a\u0002032\u0006\u00105\u001a\u00020\u000f2\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\tH\u0002¢\u0006\u0004\b:\u0010\bJ\u000f\u0010;\u001a\u00020\tH\u0002¢\u0006\u0004\b;\u0010\bJ\u000f\u0010<\u001a\u00020\tH\u0002¢\u0006\u0004\b<\u0010\bJ\u000f\u0010=\u001a\u00020\tH\u0002¢\u0006\u0004\b=\u0010\bJ\u000f\u0010>\u001a\u00020\tH\u0002¢\u0006\u0004\b>\u0010\bJ\u0019\u0010@\u001a\u00020\t2\b\u0010?\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b@\u0010\u000eJ\u0019\u0010C\u001a\u00020\t2\b\u0010B\u001a\u0004\u0018\u00010AH\u0014¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020\tH\u0016¢\u0006\u0004\bE\u0010\bJ\u000f\u0010F\u001a\u00020\tH\u0014¢\u0006\u0004\bF\u0010\bJ\u001b\u0010J\u001a\u00020\t2\n\u0010I\u001a\u00060Gj\u0002`HH\u0016¢\u0006\u0004\bJ\u0010KJ\u001f\u0010L\u001a\u00020\t2\u000e\u0010I\u001a\n\u0018\u00010Gj\u0004\u0018\u0001`HH\u0016¢\u0006\u0004\bL\u0010KJ\u001f\u0010M\u001a\u00020\t2\u000e\u0010I\u001a\n\u0018\u00010Gj\u0004\u0018\u0001`HH\u0016¢\u0006\u0004\bM\u0010KJ\u001f\u0010Q\u001a\u00020\t2\u000e\u0010P\u001a\n\u0018\u00010Nj\u0004\u0018\u0001`OH\u0016¢\u0006\u0004\bQ\u0010RJ\u001f\u0010S\u001a\u00020\t2\u000e\u0010P\u001a\n\u0018\u00010Nj\u0004\u0018\u0001`OH\u0016¢\u0006\u0004\bS\u0010RJ7\u0010W\u001a\u00020\t2\u0006\u0010U\u001a\u00020T2\u000e\u0010V\u001a\n\u0018\u00010Gj\u0004\u0018\u0001`H2\u000e\u0010P\u001a\n\u0018\u00010Nj\u0004\u0018\u0001`OH\u0016¢\u0006\u0004\bW\u0010XR\u0014\u0010Z\u001a\u00020T8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0019\u0010YR\u0014\u0010[\u001a\u00020T8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001f\u0010YR\u0014\u0010]\u001a\u00020T8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\\\u0010YR\u0018\u0010a\u001a\u0004\u0018\u00010^8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u0018\u0010b\u001a\u0004\u0018\u00010^8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u0010`R\u0018\u0010c\u001a\u0004\u0018\u00010^8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010`R\u0018\u0010e\u001a\u0004\u0018\u00010^8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010`R\u0018\u0010g\u001a\u0004\u0018\u00010^8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010`R\u0018\u0010i\u001a\u0004\u0018\u00010^8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010`R\u0018\u0010j\u001a\u0004\u0018\u00010^8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010`R\u0018\u0010l\u001a\u0004\u0018\u00010^8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010`R\u0018\u0010n\u001a\u0004\u0018\u00010^8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010`R\u0018\u0010p\u001a\u0004\u0018\u00010^8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010`R\u0018\u0010r\u001a\u0004\u0018\u00010^8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010`R\u0018\u0010v\u001a\u0004\u0018\u00010s8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010uR\u0018\u0010x\u001a\u0004\u0018\u00010s8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010uR\u0018\u0010|\u001a\u0004\u0018\u00010y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010{R\u0018\u0010~\u001a\u0004\u0018\u00010y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010{R\u001b\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u007f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001R\u001a\u0010\u0084\u0001\u001a\u0004\u0018\u00010^8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0083\u0001\u0010`R\u0019\u0010\u0087\u0001\u001a\u00030\u0085\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0086\u0001\u0010=R\u001b\u0010\u008a\u0001\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0089\u0001R\u001b\u0010\u008c\u0001\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u0089\u0001R\u001c\u0010\u0090\u0001\u001a\u0005\u0018\u00010\u008d\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008f\u0001R$\u0010\u0094\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u000f0\u0091\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0093\u0001R\u0017\u0010\u0095\u0001\u001a\u00020T8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010YR\u001a\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u001d\u0010\u0089\u0001R\u001b\u0010\u0098\u0001\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0089\u0001R\u001b\u0010\u009a\u0001\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u0089\u0001R\u001a\u0010\u009b\u0001\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\n\u0010\u0089\u0001R\u0017\u0010\u009c\u0001\u001a\u00020T8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010YR\u0019\u0010\"\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0014\u0010\u0089\u0001R\u001a\u0010\u009d\u0001\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b!\u0010\u0089\u0001R\u001a\u0010\u009e\u0001\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b \u0010\u0089\u0001R\u001c\u0010¢\u0001\u001a\u0005\u0018\u00010\u009f\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b \u0001\u0010¡\u0001R\u001b\u0010¥\u0001\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b£\u0001\u0010¤\u0001R\u0019\u0010¦\u0001\u001a\u0004\u0018\u00010^8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010`R\u0018\u0010¨\u0001\u001a\u00020T8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b§\u0001\u0010YR\u001b\u0010ª\u0001\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b©\u0001\u0010\u0089\u0001R\u001c\u0010®\u0001\u001a\u0005\u0018\u00010«\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¬\u0001\u0010\u00ad\u0001R\u001a\u0010°\u0001\u001a\u0004\u0018\u00010s8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b¯\u0001\u0010uR\u001a\u0010²\u0001\u001a\u0004\u0018\u00010s8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b±\u0001\u0010uR\u001c\u0010¶\u0001\u001a\u0005\u0018\u00010³\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b´\u0001\u0010µ\u0001R\u0017\u0010¸\u0001\u001a\u00020\t8BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0086\u0001\u0010·\u0001R\u0016\u0010¹\u0001\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bw\u0010·\u0001¨\u0006¼\u0001"}, d2 = {"Lcom/paytmbank/walletnew/walletaddmoney/status/view/AddMoneyStatusActivity;", "Lcom/paytmbank/walletnew/walletwrapper/WalletBaseActivity;", "Lcom/paytmbank/walletnew/walletlibalias/WalletPaytmBankActivity;", "Lcom/paytmbank/walletnew/LWoSaCGL;", "Lcom/paytmbank/networkmodule/listener/PBNetworkCommonApiListener;", "Lcom/paytmbank/walletnew/walletlibalias/WalletPaytmBankCommonApiListener;", "Lcom/paytmbank/walletnew/DuP75;", "<init>", "()V", "", "tEbMphw", "Landroid/content/Context;", "context", "loadHomeButton", "(Landroid/content/Context;)V", "Landroid/view/View;", SFConstants.VIEW, "addWidgetScrollListener", "(Landroid/view/View;)V", "vzUOf", "tsE7SX", "kbvYIwF", "h", "nimiGA", "ldrPnFf5", "njNibPNp", "", SFMiYa.EXTRA_INTENT_ORDER_STATUS, "orderId", "jac3rpKK", "(Ljava/lang/String;Ljava/lang/String;)V", "vo5p9AUA", "gWHlGdCk", "rNBr2J6", "mId", "unpHX", "accountNumber", "d", "(Ljava/lang/String;)V", "Lcom/paytmbank/walletnew/coreModel/PBOrderSummary;", "Lcom/paytmbank/walletnew/walletlibalias/WalletCJROrderSummary;", "cjrOrderSummary", "i2VlO", "(Lcom/paytmbank/walletnew/coreModel/PBOrderSummary;)V", "jjhZYMmG", "Landroid/widget/ScrollView;", "scrollViewParent", "fdmP9GD", "(Landroid/widget/ScrollView;Landroid/view/View;)V", "Landroid/view/ViewGroup;", "mainParent", "Landroid/view/ViewParent;", "parent", "child", "Landroid/graphics/Point;", "accumulatedOffset", "xINpNt2d", "(Landroid/view/ViewGroup;Landroid/view/ViewParent;Landroid/view/View;Landroid/graphics/Point;)V", "E", "z4RQA", SFMiYa.CREDIT_BANK, SFMiYa.DEBIT_BANK, "f", "newBase", "attachBaseContext", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onBackPressed", "onDestroy", "Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "Lcom/paytmbank/walletnew/walletlibalias/WalletIJRPaytmBankDataModel;", "response", "onApiSuccess", "(Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;)V", "onSuccess", SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;", "Lcom/paytmbank/walletnew/walletlibalias/WalletNetworkCustomError;", AddMoneyConstants.THIRD_PARTY_ERROR, "onError", "(Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;)V", "onSessionTimeoutError", "", "i", "ijrPaytmDataModel", "handleErrorCode", "(ILcom/paytmbank/networkmodule/model/PBNetworkDataModel;Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;)V", "I", "SUCCESSFUL", "PENDING", "gmzPK", "FAILURE", "Landroid/widget/TextView;", "zYD7SXW6", "Landroid/widget/TextView;", "mTvAmount", "mTvDesc1", "mTvDesc2", "vskcqLTQ", "mTvPromoCodeBadge", "pz7TsV", "mTvPromoCodeText", "dNE3s", "mTvBankName", "mTvAccountNumber", "zigsCJW", "mTvUpiAddress", "ca3iT", "mTvDate", "bBHqyf", "mUpdatedBalanceTv", "xnFvJEz", "mTvErrorMsg", "Landroid/widget/ImageView;", "cOkM2", "Landroid/widget/ImageView;", "mIvBank", "sRtu3PUY", "mIvStatus", "Landroid/widget/RelativeLayout;", "ytgMq", "Landroid/widget/RelativeLayout;", "mVgCurrentBalance", "lw3QOa", "mRlPromoView", "Lcom/airbnb/lottie/LottieAnimationView;", "qLTwSRg", "Lcom/airbnb/lottie/LottieAnimationView;", "mLavProgress", "kEFka3", "mTvAddedFromTitle", "", "nhkrxQ", "mAmount", "gzG2nSGx", "Ljava/lang/String;", "mPpbAccountNumber", "aunfN", "mPpbBalance", "Lcom/paytmbank/walletnew/walletwrapper/WalletIJRDataModel;", "lxTJQA", "Lcom/paytmbank/walletnew/walletwrapper/WalletIJRDataModel;", "mData", "Ljava/util/HashMap;", "c7YX1WU9", "Ljava/util/HashMap;", "mHomeTabViews", "mDestinationType", "mSourceDesc", "egwiL", "mSourceName", "hPPIn", "mSourceImageUrl", "mSourceUpiAddress", "mSourceType", "mOrderId", "mBankTransactionId", "Landroid/app/ProgressDialog;", "mmRtg", "Landroid/app/ProgressDialog;", "mProgressDialog", "iAc5tE", "Landroid/view/ViewGroup;", "mVgSourceIcon", "mMoreDetailsTv", "xDFeab8G", "transactionStatus", "kTQyJgB", "accountUpdatedBalance", "Landroidx/core/widget/NestedScrollView;", "qfNLGfG", "Landroidx/core/widget/NestedScrollView;", "scrollView", "iKLSkMU1", "motifIV", "pl7gz", "mIvHeaderLogo", "Lcom/paytmbank/walletnew/VAi7Yi;", "dUMDR3", "Lcom/paytmbank/walletnew/VAi7Yi;", "mPresenter", "()Lkotlin/Unit;", "valuesFromIntent", "paytmWalletbalance", "utI2b6", "MY3jR", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AddMoneyStatusActivity extends WalletBaseActivity implements LWoSaCGL, PBNetworkCommonApiListener, DuP75 {

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public String mPpbBalance;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public TextView mUpdatedBalanceTv;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public ImageView mIvBank;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public TextView mTvDate;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public TextView mTvBankName;

    /* JADX INFO: renamed from: dUMDR3, reason: from kotlin metadata */
    public VAi7Yi mPresenter;

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public String mSourceName;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public TextView mTvDesc2;

    /* JADX INFO: renamed from: gWHlGdCk, reason: from kotlin metadata */
    public String mBankTransactionId;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public String mPpbAccountNumber;

    /* JADX INFO: renamed from: hPPIn, reason: from kotlin metadata */
    public String mSourceImageUrl;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public TextView mTvAccountNumber;

    /* JADX INFO: renamed from: iAc5tE, reason: from kotlin metadata */
    public ViewGroup mVgSourceIcon;

    /* JADX INFO: renamed from: iKLSkMU1, reason: from kotlin metadata */
    public ImageView motifIV;

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public String mSourceDesc;

    /* JADX INFO: renamed from: jjhZYMmG, reason: from kotlin metadata */
    public TextView mMoreDetailsTv;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public TextView mTvAddedFromTitle;

    /* JADX INFO: renamed from: kTQyJgB, reason: from kotlin metadata */
    public String accountUpdatedBalance;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public RelativeLayout mRlPromoView;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public WalletIJRDataModel mData;

    /* JADX INFO: renamed from: mmRtg, reason: from kotlin metadata */
    public ProgressDialog mProgressDialog;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public double mAmount;

    /* JADX INFO: renamed from: pl7gz, reason: from kotlin metadata */
    public ImageView mIvHeaderLogo;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public TextView mTvPromoCodeText;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public LottieAnimationView mLavProgress;

    /* JADX INFO: renamed from: qfNLGfG, reason: from kotlin metadata */
    public NestedScrollView scrollView;

    /* JADX INFO: renamed from: rNBr2J6, reason: from kotlin metadata */
    public String mOrderId;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public ImageView mIvStatus;

    /* JADX INFO: renamed from: tEbMphw, reason: from kotlin metadata */
    public String mSourceUpiAddress;

    /* JADX INFO: renamed from: tsE7SX, reason: from kotlin metadata */
    public String mId;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public int mDestinationType;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public TextView mTvPromoCodeBadge;

    /* JADX INFO: renamed from: vzUOf, reason: from kotlin metadata */
    public int mSourceType;

    /* JADX INFO: renamed from: xDFeab8G, reason: from kotlin metadata */
    public int transactionStatus;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public TextView mTvDesc1;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public TextView mTvErrorMsg;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public RelativeLayout mVgCurrentBalance;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public TextView mTvAmount;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public TextView mTvUpiAddress;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final int SUCCESSFUL = 1;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final int PENDING = 2;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final int FAILURE = 3;

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public final HashMap mHomeTabViews = new HashMap();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements NestedScrollView.N1vNRFSd {
        public final /* synthetic */ View eszJ2B0a;

        public AAnYcst(View view) {
            this.eszJ2B0a = view;
        }

        @Override // androidx.core.widget.NestedScrollView.N1vNRFSd
        public void eszJ2B0a(NestedScrollView v10, int i10, int i11, int i12, int i13) {
            Intrinsics.checkNotNullParameter(v10, "v");
            if (i11 > i13) {
                this.eszJ2B0a.setVisibility(8);
            }
            if (i11 < i13) {
                this.eszJ2B0a.setVisibility(0);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements NestedScrollView.N1vNRFSd {
        public RFQ3AA8() {
        }

        @Override // androidx.core.widget.NestedScrollView.N1vNRFSd
        public void eszJ2B0a(NestedScrollView v10, int i10, int i11, int i12, int i13) {
            Intrinsics.checkNotNullParameter(v10, "v");
            if (i11 == 0) {
                ImageView imageView = AddMoneyStatusActivity.this.motifIV;
                Intrinsics.checkNotNull(imageView);
                imageView.setVisibility(0);
            } else {
                ImageView imageView2 = AddMoneyStatusActivity.this.motifIV;
                Intrinsics.checkNotNull(imageView2);
                imageView2.setVisibility(8);
            }
        }
    }

    public static final void c7YX1WU9(AddMoneyStatusActivity addMoneyStatusActivity, View view) {
        if (addMoneyStatusActivity.mDestinationType == UEMbFFg.TO_PAYTM_BANK.b()) {
            int i10 = addMoneyStatusActivity.transactionStatus;
            if (i10 == addMoneyStatusActivity.SUCCESSFUL) {
                addMoneyStatusActivity.E();
                return;
            }
            if (i10 == addMoneyStatusActivity.PENDING || i10 == addMoneyStatusActivity.FAILURE) {
                if (addMoneyStatusActivity.mSourceType == Ojk7cd.DEBIT_CARD.b() || addMoneyStatusActivity.mSourceType == Ojk7cd.PAYMENT_ITEM_TYPE_DC.b() || addMoneyStatusActivity.mSourceType == Ojk7cd.CREDIT_CARD.b() || addMoneyStatusActivity.mSourceType == Ojk7cd.PAYMENT_ITEM_TYPE_CC.b()) {
                    addMoneyStatusActivity.D();
                    return;
                }
                if (addMoneyStatusActivity.mSourceType == Ojk7cd.BHIM_UPI.b() || addMoneyStatusActivity.mSourceType == Ojk7cd.PAYMENT_ITEM_TYPE_UPI.b()) {
                    addMoneyStatusActivity.C();
                    return;
                } else {
                    if (addMoneyStatusActivity.mSourceType == Ojk7cd.WALLET.b()) {
                        addMoneyStatusActivity.D();
                        return;
                    }
                    return;
                }
            }
            return;
        }
        if (addMoneyStatusActivity.mDestinationType == UEMbFFg.TO_WALLET.b()) {
            addMoneyStatusActivity.kbvYIwF();
            int i11 = addMoneyStatusActivity.transactionStatus;
            if (i11 == addMoneyStatusActivity.SUCCESSFUL) {
                addMoneyStatusActivity.z4RQA();
                return;
            }
            if (i11 == addMoneyStatusActivity.PENDING || i11 == addMoneyStatusActivity.FAILURE) {
                if (addMoneyStatusActivity.mSourceType == Ojk7cd.DEBIT_CARD.b() || addMoneyStatusActivity.mSourceType == Ojk7cd.PAYMENT_ITEM_TYPE_DC.b() || addMoneyStatusActivity.mSourceType == Ojk7cd.CREDIT_CARD.b() || addMoneyStatusActivity.mSourceType == Ojk7cd.PAYMENT_ITEM_TYPE_CC.b()) {
                    addMoneyStatusActivity.D();
                    return;
                }
                if (addMoneyStatusActivity.mSourceType == Ojk7cd.BHIM_UPI.b() || addMoneyStatusActivity.mSourceType == Ojk7cd.PAYMENT_ITEM_TYPE_UPI.b()) {
                    addMoneyStatusActivity.C();
                } else if (addMoneyStatusActivity.mSourceType == Ojk7cd.WALLET.b()) {
                    addMoneyStatusActivity.D();
                }
            }
        }
    }

    public static final void qLTwSRg(AddMoneyStatusActivity addMoneyStatusActivity, View view) {
        addMoneyStatusActivity.jjhZYMmG();
    }

    private final void tEbMphw() {
        ProgressDialog progressDialog;
        try {
            ProgressDialog progressDialog2 = this.mProgressDialog;
            if (progressDialog2 != null) {
                Boolean boolValueOf = Boolean.valueOf(progressDialog2.isShowing());
                Intrinsics.checkNotNull(boolValueOf);
                if (!boolValueOf.booleanValue() || (progressDialog = this.mProgressDialog) == null) {
                    return;
                }
                progressDialog.dismiss();
            }
        } catch (Exception e10) {
            if (Lx1jI.jAM6dcNA) {
                e10.printStackTrace();
            }
        }
    }

    public static final void xnFvJEz(AddMoneyStatusActivity addMoneyStatusActivity, View view) {
        addMoneyStatusActivity.onBackPressed();
    }

    public static final void ytgMq(AddMoneyStatusActivity addMoneyStatusActivity) {
        LottieAnimationView lottieAnimationView = addMoneyStatusActivity.mLavProgress;
        if (lottieAnimationView != null) {
            lottieAnimationView.playAnimation();
        }
    }

    public final void D() {
        Bundle bundle = new Bundle();
        bundle.putInt(AddMoneyConstants.OUTER_TAB, AddMoneyConstants.OUTERTAB_MYORDER);
        AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().handleDeepLink(this, AddMoneyDeepLinkConstant.DL_OPEN_PB_WALLET, bundle);
        finish();
    }

    public final void E() {
        Bundle bundle = new Bundle();
        bundle.putString("display_name", getString(KOcix7AQ.savings_account));
        bundle.putInt("sub_wallet_type", PassbookType.SAVINGS_ACCOUNT.getValue());
        AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().handleDeepLink(this, "paytmmp://cash_wallet?featuretype=cash_ledger&tab=savings", bundle);
        finish();
    }

    @Override // com.paytmbank.walletnew.LWoSaCGL
    public void a(PBNetworkDataModel response) {
        onSuccess(response);
    }

    public final void addWidgetScrollListener(View view) {
        View viewFindViewById = findViewById(IN53Wicu.scroll_view_parent);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        ((NestedScrollView) viewFindViewById).setOnScrollChangeListener(new AAnYcst(view));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context newBase) {
        IAddMoneyListener addMoneyListener = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener();
        Intrinsics.checkNotNull(newBase);
        super.attachBaseContext(addMoneyListener.wrapContext(newBase));
    }

    public final void d(String accountNumber) {
        if (Lx1jI.eGN7m5(this)) {
            new HashMap().put("screen_name", AddMoneyStatusActivity.class.getSimpleName());
            HashMap map = new HashMap();
            String lowerCase = "Authorization".toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            map.put(lowerCase, VVpVRy.zDWsfFRp(this));
            map.put("Content-Type", "application/json");
            map.put("channel", "B2C_ANDROID");
            PBCommonNetworkCall pBCommonNetworkCallBuild = XpQK7.eszJ2B0a.eszJ2B0a().eszJ2B0a(this).setContext(getApplicationContext()).setScreenName(AddMoneyConstants.BANK_WALLET + AddMoneyStatusActivity.class.getSimpleName()).setUrl(AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getStringfromGTM("fetch_payment_bank_balance_new_URL")).setRequestHeaders(map).setModel(new XbZQF()).build();
            Intrinsics.checkNotNullExpressionValue(pBCommonNetworkCallBuild, "build(...)");
            pBCommonNetworkCallBuild.performNetworkRequest();
        }
    }

    public final void f() {
        com.paytmbank.walletnew.utilitycommon.AAnYcst.MY3jR mY3jR = com.paytmbank.walletnew.utilitycommon.AAnYcst.rtsRj;
        if (mY3jR.eszJ2B0a().eImdmIyv()) {
            if (!isFinishing()) {
                AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().createFDActivity(this, this.transactionStatus);
            }
            mY3jR.eszJ2B0a().jAM6dcNA(false);
            finish();
        }
    }

    public final void fdmP9GD(ScrollView scrollViewParent, View view) {
        Point point = new Point();
        ViewParent parent = view.getParent();
        Intrinsics.checkNotNullExpressionValue(parent, "getParent(...)");
        xINpNt2d(scrollViewParent, parent, view, point);
        scrollViewParent.smoothScrollTo(0, point.y);
    }

    public final void gWHlGdCk() {
        IAddMoneyListener addMoneyListener = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener();
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        addMoneyListener.loadPostPaymentDealFragment(supportFragmentManager, IN53Wicu.deals_fragment_container);
    }

    public final void h() {
        findViewById(IN53Wicu.payments_bank_info_btn_close).setOnClickListener(new View.OnClickListener() { // from class: r9.LNd998w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AddMoneyStatusActivity.xnFvJEz(this.njNibPNp, view);
            }
        });
    }

    @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
    public void handleErrorCode(int i10, PBNetworkDataModel ijrPaytmDataModel, PBNetworkCustomError error) {
        c.eszJ2B0a.qLLw0g(this, error, null, null, Boolean.FALSE);
    }

    public final void i2VlO(PBOrderSummary cjrOrderSummary) {
        try {
            Iterator<CJROrderSummaryPayment> it2 = cjrOrderSummary.getPaymentInfo().iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                CJROrderSummaryPayment next = it2.next();
                if (!TextUtils.isEmpty(next.getBankTransactionId()) && !StringsKt.equals(next.getBankTransactionId(), "NA", true)) {
                    this.mBankTransactionId = next.getBankTransactionId();
                }
            }
            rNBr2J6();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:53:0x00dd  */
    public final void jac3rpKK(String orderStatus, String orderId) {
        String str;
        String str2;
        String str3;
        String str4 = null;
        if (StringsKt.equals(orderStatus, "PENDING", true)) {
            str = "pending";
        } else if (StringsKt.equals(orderStatus, "FAILURE", true)) {
            str = "failed";
        } else {
            str = StringsKt.equals(orderStatus, "SUCCESS", true) ? "success" : null;
        }
        String str5 = str + "/" + orderId;
        if (this.mSourceType == Ojk7cd.DEBIT_CARD.b() || this.mSourceType == Ojk7cd.PAYMENT_ITEM_TYPE_DC.b()) {
            str2 = Ac.RFQ3AA8.GTM_EVENT_LABEL_PAYMENT_OPTION_DEBIT_CARD;
        } else if (this.mSourceType == Ojk7cd.CREDIT_CARD.b() || this.mSourceType == Ojk7cd.PAYMENT_ITEM_TYPE_CC.b()) {
            str2 = "credit_card";
        } else if (this.mSourceType == Ojk7cd.BHIM_UPI.b() || this.mSourceType == Ojk7cd.PAYMENT_ITEM_TYPE_UPI.b()) {
            str2 = "upi";
        } else if (this.mSourceType == Ojk7cd.WALLET.b()) {
            str2 = "paytm_wallet";
        } else if (this.mSourceType == Ojk7cd.FD.b()) {
            str2 = "fixed_deposit";
        } else if (this.mSourceType == Ojk7cd.OTHER_BANKS.b()) {
            str2 = Ac.RFQ3AA8.GTM_EVENT_LABEL_PAYMENT_OPTION_OTHER_BANK;
        } else {
            if (this.mSourceType != Ojk7cd.GOLD.b()) {
                if (this.mSourceType == Ojk7cd.PPB.b()) {
                    str2 = "paytm_bank";
                } else {
                    str3 = null;
                }
                if (this.mDestinationType == UEMbFFg.TO_WALLET.ordinal()) {
                    str4 = Ac.RFQ3AA8.GTM_EVENT_CATEGORY_ADD_MONEY_WALLET;
                } else if (this.mDestinationType == UEMbFFg.TO_PAYTM_BANK.ordinal()) {
                    str4 = "add_money_bank";
                }
                MkXy0K3.aXYSYCVY(this, str4, "summary_screen_loaded", "/summary", str5, str3);
            }
            str2 = "paytm_gold";
        }
        str3 = str2;
        if (this.mDestinationType == UEMbFFg.TO_WALLET.ordinal()) {
            str4 = Ac.RFQ3AA8.GTM_EVENT_CATEGORY_ADD_MONEY_WALLET;
        } else if (this.mDestinationType == UEMbFFg.TO_PAYTM_BANK.ordinal()) {
            str4 = "add_money_bank";
        }
        MkXy0K3.aXYSYCVY(this, str4, "summary_screen_loaded", "/summary", str5, str3);
    }

    public final void jjhZYMmG() {
        TextView textView = this.mMoreDetailsTv;
        if (textView != null) {
            textView.setVisibility(8);
        }
        int i10 = IN53Wicu.lln_more_details;
        findViewById(i10).setVisibility(0);
        gWHlGdCk();
        View viewFindViewById = findViewById(IN53Wicu.scroll_view_parent);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        View viewFindViewById2 = findViewById(i10);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        fdmP9GD((ScrollView) viewFindViewById, viewFindViewById2);
    }

    public final void kbvYIwF() {
        MkXy0K3.zDWsfFRp(this, "passbook_landing_page", "add_money_wallet_passbook_clicked", "summary screen - /wallet/add-money/summary", null, null);
    }

    public final void ldrPnFf5() {
        if (!TextUtils.isEmpty(this.mSourceImageUrl)) {
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRU4hrVG5i = com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(this), this.mSourceImageUrl, null, 2, null);
            int i10 = VxC6IxVA.am_ic_paytm_payments_bank;
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jRU4hrVG5i.aB0u11(Integer.valueOf(i10)).zPJpxWz(Integer.valueOf(i10)), this.mIvBank, null, 2, null);
        } else {
            ViewGroup viewGroup = this.mVgSourceIcon;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
        }
    }

    public final void loadHomeButton(Context context) {
        View viewFindViewById = findViewById(IN53Wicu.lyt_bottom_tab_bar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        addWidgetScrollListener(viewFindViewById);
    }

    public final Unit nhkrxQ() {
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        this.mSourceType = intent.getIntExtra(AddMoneyConstants.SOURCE_TYPE, 0);
        this.mDestinationType = intent.getIntExtra("destinationAddMoney", 0);
        this.mSourceImageUrl = intent.getStringExtra(AddMoneyConstants.SOURCE_IMAGE);
        this.mSourceName = intent.getStringExtra("sourceName");
        this.mSourceDesc = intent.getStringExtra(AddMoneyConstants.SOURCE_DESC);
        this.mAmount = getIntent().getDoubleExtra("Amount", 0.0d);
        this.mSourceUpiAddress = getIntent().getStringExtra(AddMoneyConstants.SOURCE_UPI_ADDRESS);
        nimiGA();
        if (this.mDestinationType == UEMbFFg.TO_PAYTM_BANK.b()) {
            this.mPpbAccountNumber = getIntent().getStringExtra(AddMoneyConstants.PPB_ACCOUNT_NO);
            this.mPpbBalance = getIntent().getStringExtra(AddMoneyConstants.PPB_BALANCE);
            if (TextUtils.isEmpty(this.mSourceName)) {
                TextView textView = this.mTvBankName;
                if (textView != null) {
                    textView.setVisibility(8);
                }
            } else {
                TextView textView2 = this.mTvBankName;
                if (textView2 != null) {
                    textView2.setText(this.mSourceName);
                }
            }
            if (TextUtils.isEmpty(this.mSourceDesc)) {
                TextView textView3 = this.mTvAccountNumber;
                if (textView3 != null) {
                    textView3.setVisibility(8);
                }
            } else {
                TextView textView4 = this.mTvAccountNumber;
                if (textView4 != null) {
                    textView4.setText(this.mSourceDesc);
                }
            }
            if (this.mSourceType == Ojk7cd.DEBIT_CARD.b() || this.mSourceType == Ojk7cd.CREDIT_CARD.b() || this.mSourceType == Ojk7cd.PAYMENT_ITEM_TYPE_DC.b() || this.mSourceType == Ojk7cd.PAYMENT_ITEM_TYPE_CC.b()) {
                this.mOrderId = intent.getStringExtra("orderId");
                String stringExtra = intent.getStringExtra("mid");
                this.mId = stringExtra;
                unpHX(this.mOrderId, stringExtra);
                ImageView imageView = this.mIvBank;
                Intrinsics.checkNotNull(imageView);
                imageView.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(this, c.eszJ2B0a.nyeBEo(this.mSourceImageUrl)));
            } else if (this.mSourceType == Ojk7cd.BHIM_UPI.b() || this.mSourceType == Ojk7cd.PAYMENT_ITEM_TYPE_UPI.b()) {
                ldrPnFf5();
                TextView textView5 = this.mTvUpiAddress;
                if (textView5 != null) {
                    textView5.setVisibility(0);
                }
                TextView textView6 = this.mTvUpiAddress;
                if (textView6 != null) {
                    textView6.setText(getString(KOcix7AQ.uam_upi_address, this.mSourceUpiAddress));
                }
                TextView textView7 = this.mTvAccountNumber;
                if (textView7 != null) {
                    textView7.setText(getString(KOcix7AQ.uam_acc_no, this.mSourceDesc));
                }
            } else if (this.mSourceType == Ojk7cd.WALLET.b()) {
                ViewGroup viewGroup = this.mVgSourceIcon;
                if (viewGroup != null) {
                    viewGroup.setVisibility(0);
                }
                TextView textView8 = this.mTvAccountNumber;
                if (textView8 != null) {
                    textView8.setVisibility(8);
                }
                TextView textView9 = this.mTvUpiAddress;
                if (textView9 != null) {
                    textView9.setVisibility(8);
                }
            }
        } else if (this.mDestinationType == UEMbFFg.TO_WALLET.b()) {
            sRtu3PUY();
            if (TextUtils.isEmpty(this.mSourceName)) {
                TextView textView10 = this.mTvBankName;
                if (textView10 != null) {
                    textView10.setVisibility(8);
                }
            } else {
                TextView textView11 = this.mTvBankName;
                if (textView11 != null) {
                    textView11.setText(this.mSourceName);
                }
            }
            if (TextUtils.isEmpty(this.mSourceDesc)) {
                TextView textView12 = this.mTvAccountNumber;
                if (textView12 != null) {
                    textView12.setVisibility(8);
                }
            } else {
                TextView textView13 = this.mTvAccountNumber;
                if (textView13 != null) {
                    textView13.setText(this.mSourceDesc);
                }
            }
            this.mOrderId = intent.getStringExtra("orderId");
            String stringExtra2 = intent.getStringExtra("mid");
            this.mId = stringExtra2;
            unpHX(this.mOrderId, stringExtra2);
            if (this.mSourceType == Ojk7cd.DEBIT_CARD.b() || this.mSourceType == Ojk7cd.CREDIT_CARD.b() || this.mSourceType == Ojk7cd.PAYMENT_ITEM_TYPE_DC.b() || this.mSourceType == Ojk7cd.PAYMENT_ITEM_TYPE_CC.b()) {
                ImageView imageView2 = this.mIvBank;
                Intrinsics.checkNotNull(imageView2);
                imageView2.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(this, c.eszJ2B0a.nyeBEo(this.mSourceImageUrl)));
            } else if (this.mSourceType == Ojk7cd.BHIM_UPI.b() || this.mSourceType == Ojk7cd.PAYMENT_ITEM_TYPE_UPI.b()) {
                ldrPnFf5();
                TextView textView14 = this.mTvUpiAddress;
                if (textView14 != null) {
                    textView14.setVisibility(0);
                }
                TextView textView15 = this.mTvUpiAddress;
                if (textView15 != null) {
                    textView15.setText(getString(KOcix7AQ.uam_upi_address, this.mSourceUpiAddress));
                }
                TextView textView16 = this.mTvBankName;
                if (textView16 != null) {
                    textView16.setText(this.mSourceName);
                }
                TextView textView17 = this.mTvAccountNumber;
                if (textView17 != null) {
                    textView17.setText(getString(KOcix7AQ.uam_acc_no, this.mSourceDesc));
                }
            } else if (this.mSourceType == Ojk7cd.NET_BANKING.b()) {
                ldrPnFf5();
            } else if (this.mSourceType == Ojk7cd.PPB.b()) {
                ImageView imageView3 = this.mIvBank;
                Intrinsics.checkNotNull(imageView3);
                imageView3.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(this, VxC6IxVA.ic_paytm_payment_bank_logo));
            }
        }
        njNibPNp();
        return Unit.INSTANCE;
    }

    public final void nimiGA() {
        if (this.mDestinationType == UEMbFFg.TO_WALLET.b()) {
            ImageView imageView = this.mIvHeaderLogo;
            Intrinsics.checkNotNull(imageView);
            imageView.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(this, VxC6IxVA.ic_powered_bank_logo));
        }
    }

    public final void njNibPNp() {
        Serializable serializableExtra = getIntent().getSerializableExtra(AddMoneyConstants.PPB_PAYMENT_RESPONSE_OBJECT);
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.paytmbank.walletnew.walletwrapper.WalletIJRDataModel");
        WalletIJRDataModel walletIJRDataModel = (WalletIJRDataModel) serializableExtra;
        this.mData = walletIJRDataModel;
        String bankTransactionId = "";
        if (walletIJRDataModel != null && (walletIJRDataModel instanceof Ln4GY)) {
            TextView textView = this.mTvAmount;
            if (textView != null) {
                textView.setText(String.format(getString(KOcix7AQ.rupee), Lx1jI.mam7B(Double.valueOf(this.mAmount))));
            }
            ImageView imageView = this.mIvBank;
            Intrinsics.checkNotNull(imageView);
            imageView.setImageDrawable(getResources().getDrawable(VxC6IxVA.uni_p2p_wallet_addmoney));
            Object obj = this.mData;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.paytmbank.walletnew.coreModel.PBSendMoney");
            Ln4GY ln4GY = (Ln4GY) obj;
            if (ln4GY.a() != null && !TextUtils.isEmpty(ln4GY.a().getBankTransactionId())) {
                bankTransactionId = ln4GY.a().getBankTransactionId();
            }
            if (StringsKt.equals("PENDING", ln4GY.b(), true)) {
                ImageView imageView2 = this.mIvStatus;
                Intrinsics.checkNotNull(imageView2);
                imageView2.setImageResource(VxC6IxVA.group_3_copy_addmoney);
                TextView textView2 = this.mTvDesc1;
                if (textView2 != null) {
                    textView2.setText(getString(KOcix7AQ.uam_pending_status));
                }
                TextView textView3 = this.mTvAddedFromTitle;
                if (textView3 != null) {
                    textView3.setText(KOcix7AQ.uam_from_normal);
                }
                TextView textView4 = this.mTvErrorMsg;
                if (textView4 != null) {
                    Object obj2 = this.mData;
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.paytmbank.walletnew.coreModel.PBSendMoney");
                    textView4.setText(((Ln4GY) obj2).d());
                }
                TextView textView5 = this.mTvErrorMsg;
                if (textView5 != null) {
                    textView5.setVisibility(0);
                }
                TextView textView6 = this.mUpdatedBalanceTv;
                if (textView6 != null) {
                    textView6.setText(KOcix7AQ.uam_view_transaction);
                }
                this.transactionStatus = this.PENDING;
                jac3rpKK("PENDING", bankTransactionId);
                return;
            }
            if (StringsKt.equals("FAILURE", ln4GY.b(), true)) {
                ImageView imageView3 = this.mIvStatus;
                Intrinsics.checkNotNull(imageView3);
                imageView3.setImageResource(VxC6IxVA.ic_failed_addmoney);
                TextView textView7 = this.mTvDesc1;
                if (textView7 != null) {
                    textView7.setText(getString(KOcix7AQ.uam_failed_status));
                }
                TextView textView8 = this.mTvAddedFromTitle;
                if (textView8 != null) {
                    textView8.setText(KOcix7AQ.uam_from_normal);
                }
                TextView textView9 = this.mTvErrorMsg;
                if (textView9 != null) {
                    Object obj3 = this.mData;
                    Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type com.paytmbank.walletnew.coreModel.PBSendMoney");
                    textView9.setText(((Ln4GY) obj3).d());
                }
                TextView textView10 = this.mTvErrorMsg;
                if (textView10 != null) {
                    textView10.setVisibility(0);
                }
                TextView textView11 = this.mUpdatedBalanceTv;
                if (textView11 != null) {
                    textView11.setText(KOcix7AQ.uam_view_transaction);
                }
                this.transactionStatus = this.FAILURE;
                jac3rpKK("FAILURE", bankTransactionId);
                return;
            }
            vo5p9AUA();
            TextView textView12 = this.mTvDesc1;
            if (textView12 != null) {
                textView12.setText(getString(KOcix7AQ.uam_added_successfully));
            }
            TextView textView13 = this.mTvBankName;
            if (textView13 != null) {
                textView13.setText(getString(KOcix7AQ.paytm_wallet));
            }
            this.transactionStatus = this.SUCCESSFUL;
            if (this.mDestinationType == UEMbFFg.TO_PAYTM_BANK.b()) {
                TextView textView14 = this.mTvDesc2;
                if (textView14 != null) {
                    textView14.setText(String.format(getString(KOcix7AQ.uam_to_savings_acc), this.mPpbAccountNumber));
                }
                TextView textView15 = this.mTvDesc2;
                if (textView15 != null) {
                    textView15.setVisibility(0);
                }
                d(this.mPpbAccountNumber);
            } else if (this.mDestinationType == UEMbFFg.TO_WALLET.b()) {
                TextView textView16 = this.mTvDesc1;
                if (textView16 != null) {
                    textView16.setText(getString(KOcix7AQ.uam_money_added_successfully));
                }
                if (!TextUtils.isEmpty(this.mOrderId)) {
                    TextView textView17 = this.mTvDesc2;
                    if (textView17 != null) {
                        textView17.setText(getString(KOcix7AQ.uam_order_id, this.mOrderId));
                    }
                    TextView textView18 = this.mTvDesc2;
                    if (textView18 != null) {
                        textView18.setTextSize(2, 15.0f);
                    }
                    TextView textView19 = this.mTvDesc2;
                    if (textView19 != null) {
                        textView19.setTypeface(null, 0);
                    }
                    TextView textView20 = this.mTvDesc2;
                    if (textView20 != null) {
                        textView20.setVisibility(0);
                    }
                }
            }
            this.transactionStatus = this.SUCCESSFUL;
            jac3rpKK("SUCCESS", bankTransactionId);
            return;
        }
        if (walletIJRDataModel == null || !(walletIJRDataModel instanceof M5kWDf)) {
            return;
        }
        TextView textView21 = this.mTvAmount;
        if (textView21 != null) {
            textView21.setText(String.format(getString(KOcix7AQ.rupee), Lx1jI.mam7B(Double.valueOf(this.mAmount))));
        }
        ImageView imageView4 = this.mIvBank;
        Intrinsics.checkNotNull(imageView4);
        imageView4.setImageDrawable(getResources().getDrawable(VxC6IxVA.uni_p2p_wallet_addmoney));
        Object obj4 = this.mData;
        Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type com.paytmbank.walletnew.coreModel.PBValidateTransaction");
        M5kWDf m5kWDf = (M5kWDf) obj4;
        if (m5kWDf.a() != null && !TextUtils.isEmpty(m5kWDf.a().getBankTransactionId())) {
            bankTransactionId = m5kWDf.a().getBankTransactionId();
        }
        if (StringsKt.equals("PENDING", m5kWDf.b(), true)) {
            ImageView imageView5 = this.mIvStatus;
            Intrinsics.checkNotNull(imageView5);
            imageView5.setImageResource(VxC6IxVA.group_3_copy_addmoney);
            TextView textView22 = this.mTvDesc1;
            if (textView22 != null) {
                textView22.setText(getString(KOcix7AQ.uam_pending_status));
            }
            TextView textView23 = this.mTvAddedFromTitle;
            if (textView23 != null) {
                textView23.setText(KOcix7AQ.uam_from_normal);
            }
            TextView textView24 = this.mTvErrorMsg;
            if (textView24 != null) {
                Object obj5 = this.mData;
                Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type com.paytmbank.walletnew.coreModel.PBValidateTransaction");
                textView24.setText(((M5kWDf) obj5).d());
            }
            TextView textView25 = this.mTvErrorMsg;
            if (textView25 != null) {
                textView25.setVisibility(0);
            }
            TextView textView26 = this.mUpdatedBalanceTv;
            if (textView26 != null) {
                textView26.setText(KOcix7AQ.uam_view_transaction);
            }
            this.transactionStatus = this.PENDING;
            jac3rpKK("PENDING", bankTransactionId);
            return;
        }
        if (StringsKt.equals("FAILURE", m5kWDf.b(), true)) {
            ImageView imageView6 = this.mIvStatus;
            Intrinsics.checkNotNull(imageView6);
            imageView6.setImageResource(VxC6IxVA.ic_failed_addmoney);
            TextView textView27 = this.mTvDesc1;
            if (textView27 != null) {
                textView27.setText(getString(KOcix7AQ.uam_failed_status));
            }
            TextView textView28 = this.mTvAddedFromTitle;
            if (textView28 != null) {
                textView28.setText(KOcix7AQ.uam_from_normal);
            }
            TextView textView29 = this.mTvErrorMsg;
            if (textView29 != null) {
                Object obj6 = this.mData;
                Intrinsics.checkNotNull(obj6, "null cannot be cast to non-null type com.paytmbank.walletnew.coreModel.PBValidateTransaction");
                textView29.setText(((M5kWDf) obj6).d());
            }
            TextView textView30 = this.mTvErrorMsg;
            if (textView30 != null) {
                textView30.setVisibility(0);
            }
            TextView textView31 = this.mUpdatedBalanceTv;
            if (textView31 != null) {
                textView31.setText(KOcix7AQ.uam_view_transaction);
            }
            this.transactionStatus = this.FAILURE;
            jac3rpKK("FAILURE", bankTransactionId);
            return;
        }
        vo5p9AUA();
        TextView textView32 = this.mTvDesc1;
        if (textView32 != null) {
            textView32.setText(getString(KOcix7AQ.uam_added_successfully));
        }
        TextView textView33 = this.mTvBankName;
        if (textView33 != null) {
            textView33.setText(getString(KOcix7AQ.paytm_wallet));
        }
        this.transactionStatus = this.SUCCESSFUL;
        if (this.mDestinationType == UEMbFFg.TO_PAYTM_BANK.b()) {
            TextView textView34 = this.mTvDesc2;
            if (textView34 != null) {
                textView34.setText(String.format(getString(KOcix7AQ.uam_to_savings_acc), this.mPpbAccountNumber));
            }
            TextView textView35 = this.mTvDesc2;
            if (textView35 != null) {
                textView35.setVisibility(0);
            }
            d(this.mPpbAccountNumber);
        } else if (this.mDestinationType == UEMbFFg.TO_WALLET.b()) {
            TextView textView36 = this.mTvDesc1;
            if (textView36 != null) {
                textView36.setText(getString(KOcix7AQ.uam_money_added_successfully));
            }
            if (!TextUtils.isEmpty(this.mOrderId)) {
                TextView textView37 = this.mTvDesc2;
                if (textView37 != null) {
                    textView37.setText(getString(KOcix7AQ.uam_order_id, this.mOrderId));
                }
                TextView textView38 = this.mTvDesc2;
                if (textView38 != null) {
                    textView38.setTextSize(2, 15.0f);
                }
                TextView textView39 = this.mTvDesc2;
                if (textView39 != null) {
                    textView39.setTypeface(null, 0);
                }
                TextView textView40 = this.mTvDesc2;
                if (textView40 != null) {
                    textView40.setVisibility(0);
                }
            }
        }
        jac3rpKK("SUCCESS", bankTransactionId);
    }

    @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
    public void onApiSuccess(PBNetworkDataModel response) {
        Intrinsics.checkNotNullParameter(response, "response");
        if (response instanceof VPdoP) {
            tEbMphw();
            VPdoP vPdoP = (VPdoP) response;
            TextView textView = this.mTvAmount;
            if (textView != null) {
                textView.setText(String.format(getString(KOcix7AQ.rupee), Lx1jI.mam7B(Double.valueOf(this.mAmount))));
            }
            vPdoP.a();
            throw null;
        }
        if (response instanceof XbZQF) {
            XbZQF xbZQF = (XbZQF) response;
            if (StringsKt.equals(xbZQF.c(), "success", true)) {
                OQe6H oQe6H = (OQe6H) xbZQF.a().get(0);
                this.accountUpdatedBalance = oQe6H != null ? Double.valueOf(oQe6H.getMEffectiveBalance()).toString() : null;
                if (this.mSourceType == Ojk7cd.DEBIT_CARD.b() && this.mDestinationType == UEMbFFg.TO_PAYTM_BANK.b()) {
                    RelativeLayout relativeLayout = this.mVgCurrentBalance;
                    if (relativeLayout != null) {
                        relativeLayout.setVisibility(8);
                    }
                } else {
                    RelativeLayout relativeLayout2 = this.mVgCurrentBalance;
                    if (relativeLayout2 != null) {
                        relativeLayout2.setVisibility(0);
                    }
                    String strRJf1uA1G = Lx1jI.rJf1uA1G(this.accountUpdatedBalance);
                    Intrinsics.checkNotNullExpressionValue(strRJf1uA1G, "priceToString(...)");
                    TextView textView2 = this.mUpdatedBalanceTv;
                    if (textView2 != null) {
                        textView2.setText(Html.fromHtml(getString(KOcix7AQ.uam_updated_savings_account_balance, strRJf1uA1G), 0));
                    }
                }
            }
        } else if (response instanceof PBOrderSummary) {
            TextView textView3 = this.mTvAmount;
            if (textView3 != null) {
                textView3.setText(String.format(getString(KOcix7AQ.rupee), Lx1jI.mam7B(Double.valueOf(this.mAmount))));
            }
            PBOrderSummary pBOrderSummary = (PBOrderSummary) response;
            i2VlO(pBOrderSummary);
            String paymentStatus = pBOrderSummary.getPaymentStatus();
            Intrinsics.checkNotNullExpressionValue(paymentStatus, "getPaymentStatus(...)");
            CJROrderedCart cJROrderedCart = pBOrderSummary.getOrderedCartList().get(0);
            Intrinsics.checkNotNullExpressionValue(cJROrderedCart, "get(...)");
            CJROrderedCart cJROrderedCart2 = cJROrderedCart;
            if (StringsKt.equals(paymentStatus, "SUCCESS", true)) {
                String id2 = pBOrderSummary.getId();
                Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
                jac3rpKK("SUCCESS", id2);
                vo5p9AUA();
                TextView textView4 = this.mTvDesc1;
                if (textView4 != null) {
                    textView4.setText(getString(KOcix7AQ.uam_added_successfully));
                }
                this.transactionStatus = this.SUCCESSFUL;
                if (this.mDestinationType == UEMbFFg.TO_PAYTM_BANK.b()) {
                    TextView textView5 = this.mTvDesc2;
                    if (textView5 != null) {
                        textView5.setText(String.format(getString(KOcix7AQ.uam_to_savings_acc), this.mPpbAccountNumber));
                    }
                    TextView textView6 = this.mTvDesc2;
                    if (textView6 != null) {
                        textView6.setVisibility(0);
                    }
                    d(this.mPpbAccountNumber);
                } else if (this.mDestinationType == UEMbFFg.TO_WALLET.b()) {
                    TextView textView7 = this.mTvDesc1;
                    if (textView7 != null) {
                        textView7.setText(getString(KOcix7AQ.uam_money_added_successfully));
                    }
                    if (!TextUtils.isEmpty(this.mOrderId)) {
                        TextView textView8 = this.mTvDesc2;
                        if (textView8 != null) {
                            textView8.setText(getString(KOcix7AQ.uam_order_id, this.mOrderId));
                        }
                        TextView textView9 = this.mTvDesc2;
                        if (textView9 != null) {
                            textView9.setTextSize(2, 15.0f);
                        }
                        TextView textView10 = this.mTvDesc2;
                        if (textView10 != null) {
                            textView10.setTypeface(null, 0);
                        }
                        TextView textView11 = this.mTvDesc2;
                        if (textView11 != null) {
                            textView11.setVisibility(0);
                        }
                    }
                }
            } else {
                if (StringsKt.equals(paymentStatus, "FAILED", true)) {
                    String id3 = pBOrderSummary.getId();
                    Intrinsics.checkNotNullExpressionValue(id3, "getId(...)");
                    jac3rpKK("FAILURE", id3);
                    ImageView imageView = this.mIvStatus;
                    Intrinsics.checkNotNull(imageView);
                    imageView.setImageResource(VxC6IxVA.ic_failed_addmoney);
                    TextView textView12 = this.mTvDesc1;
                    if (textView12 != null) {
                        textView12.setText(getString(KOcix7AQ.uam_failed_status));
                    }
                    TextView textView13 = this.mTvAddedFromTitle;
                    if (textView13 != null) {
                        textView13.setText(KOcix7AQ.uam_from_normal);
                    }
                    TextView textView14 = this.mTvErrorMsg;
                    if (textView14 != null) {
                        textView14.setText(TextUtils.isEmpty(pBOrderSummary.getPaymentText()) ? "" : pBOrderSummary.getPaymentText());
                    }
                    TextView textView15 = this.mTvErrorMsg;
                    if (textView15 != null) {
                        textView15.setVisibility(0);
                    }
                    RelativeLayout relativeLayout3 = this.mVgCurrentBalance;
                    if (relativeLayout3 != null) {
                        relativeLayout3.setVisibility(0);
                    }
                    TextView textView16 = this.mUpdatedBalanceTv;
                    if (textView16 != null) {
                        textView16.setText(KOcix7AQ.uam_view_transaction);
                    }
                    this.transactionStatus = this.FAILURE;
                } else {
                    String id4 = pBOrderSummary.getId();
                    Intrinsics.checkNotNullExpressionValue(id4, "getId(...)");
                    jac3rpKK("PENDING", id4);
                    ImageView imageView2 = this.mIvStatus;
                    Intrinsics.checkNotNull(imageView2);
                    imageView2.setImageResource(VxC6IxVA.group_3_copy_addmoney);
                    TextView textView17 = this.mTvDesc1;
                    if (textView17 != null) {
                        textView17.setText(getString(KOcix7AQ.uam_pending_status));
                    }
                    TextView textView18 = this.mTvAddedFromTitle;
                    if (textView18 != null) {
                        textView18.setText(KOcix7AQ.uam_from_normal);
                    }
                    TextView textView19 = this.mTvErrorMsg;
                    if (textView19 != null) {
                        textView19.setText(TextUtils.isEmpty(pBOrderSummary.getPaymentText()) ? "" : pBOrderSummary.getPaymentText());
                    }
                    TextView textView20 = this.mTvErrorMsg;
                    if (textView20 != null) {
                        textView20.setVisibility(0);
                    }
                    RelativeLayout relativeLayout4 = this.mVgCurrentBalance;
                    if (relativeLayout4 != null) {
                        relativeLayout4.setVisibility(0);
                    }
                    TextView textView21 = this.mUpdatedBalanceTv;
                    if (textView21 != null) {
                        textView21.setText(KOcix7AQ.uam_view_transaction);
                    }
                    this.transactionStatus = this.PENDING;
                }
            }
            String promoCode = cJROrderedCart2.getPromoCode();
            Intrinsics.checkNotNullExpressionValue(promoCode, "getPromoCode(...)");
            if (!TextUtils.isEmpty(promoCode)) {
                String promoText = cJROrderedCart2.getPromoText();
                Intrinsics.checkNotNullExpressionValue(promoText, "getPromoText(...)");
                if (!TextUtils.isEmpty(promoText)) {
                    RelativeLayout relativeLayout5 = this.mRlPromoView;
                    if (relativeLayout5 != null) {
                        relativeLayout5.setVisibility(0);
                    }
                    TextView textView22 = this.mTvPromoCodeBadge;
                    if (textView22 != null) {
                        textView22.setText(promoCode);
                    }
                    TextView textView23 = this.mTvPromoCodeText;
                    if (textView23 != null) {
                        textView23.setText(promoText);
                    }
                }
            }
        }
        f();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (com.paytmbank.walletnew.utilitycommon.AAnYcst.rtsRj.eszJ2B0a().eImdmIyv()) {
            f();
        } else {
            finish();
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        ActionBar supportActionBar;
        super.onCreate(savedInstanceState);
        R4Fn7SA.eszJ2B0a.aXYSYCVY(this, fc6oya3h.RFQ3AA8.eLbhX59K(this, GOEop.app_theme_color), true);
        MGkQJbs mGkQJbsAXYSYCVY = YPuLKyXn.aXYSYCVY(this);
        Intrinsics.checkNotNullExpressionValue(mGkQJbsAXYSYCVY, "provideAddMoneyStatusRepository(...)");
        this.mPresenter = new Fl8VXU(this, mGkQJbsAXYSYCVY);
        MkXy0K3.eszJ2B0a(this, "/summary");
        setContentView(UpCEL.uam_activity_status);
        if (getSupportActionBar() != null && (supportActionBar = getSupportActionBar()) != null) {
            supportActionBar.uTIfLNK0();
        }
        tsE7SX();
        vzUOf();
        nhkrxQ();
        findViewById(IN53Wicu.lln_more_details).setVisibility(0);
        gWHlGdCk();
        loadHomeButton(this);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        VAi7Yi vAi7Yi = this.mPresenter;
        Intrinsics.checkNotNull(vAi7Yi);
        vAi7Yi.destroy();
    }

    @Override // com.paytmbank.walletnew.DuP75
    public void onError(PBNetworkCustomError error) {
        onSessionTimeoutError(error);
    }

    @Override // com.paytmbank.walletnew.J9DzB
    public void onSessionTimeoutError(PBNetworkCustomError error) {
        String message = error != null ? error.getMessage() : null;
        Intrinsics.checkNotNull(message);
        if (StringsKt.contains$default((CharSequence) AddMoneyConstants.ADD_MONEY_SESSION_TIMEOUT_CODES, (CharSequence) message, false, 2, (Object) null)) {
            AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().showSessionTimeoutAlert(this, AddMoneyStatusActivity.class.getCanonicalName(), null, error);
        }
    }

    @Override // com.paytmbank.walletnew.DuP75
    public void onSuccess(PBNetworkDataModel response) {
        if (response instanceof NTSBUX) {
            NTSBUX ntsbux = (NTSBUX) response;
            if (ntsbux.a() != null) {
                Wgo6ZTRg wgo6ZTRg = Wgo6ZTRg.eszJ2B0a;
                R19Com r19ComA = ntsbux.a();
                Intrinsics.checkNotNullExpressionValue(r19ComA, "getResponse(...)");
                Double dAXYSYCVY = wgo6ZTRg.aXYSYCVY(r19ComA);
                RelativeLayout relativeLayout = this.mVgCurrentBalance;
                if (relativeLayout != null) {
                    relativeLayout.setVisibility(0);
                }
                String strRJf1uA1G = Lx1jI.rJf1uA1G(String.valueOf(dAXYSYCVY));
                Intrinsics.checkNotNullExpressionValue(strRJf1uA1G, "priceToString(...)");
                TextView textView = this.mUpdatedBalanceTv;
                if (textView != null) {
                    textView.setText(Html.fromHtml(getString(KOcix7AQ.uam_updated_wallet_balance, strRJf1uA1G), 0));
                }
            }
        }
    }

    public final void rNBr2J6() {
        if (this.mDestinationType != UEMbFFg.TO_WALLET.b() || TextUtils.isEmpty(this.mBankTransactionId)) {
            return;
        }
        int i10 = IN53Wicu.post_txn_view;
        findViewById(i10).setVisibility(0);
        IAddMoneyListener addMoneyListener = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener();
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        String str = this.mBankTransactionId;
        Intrinsics.checkNotNull(str);
        View viewOnTransactionComplete = addMoneyListener.onTransactionComplete(this, supportFragmentManager, str, null);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = getResources().getDimensionPixelOffset(BlLMP4ep.dimen_20dp);
        View viewFindViewById = findViewById(i10);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.view.ViewGroup");
        ((ViewGroup) viewFindViewById).addView(viewOnTransactionComplete, layoutParams);
    }

    public final Unit sRtu3PUY() {
        if (Lx1jI.eGN7m5(this)) {
            VAi7Yi vAi7Yi = this.mPresenter;
            Intrinsics.checkNotNull(vAi7Yi);
            vAi7Yi.a();
        }
        return Unit.INSTANCE;
    }

    public final void tsE7SX() {
        this.mIvHeaderLogo = (ImageView) findViewById(IN53Wicu.paytm_logo);
        this.mTvAmount = (TextView) findViewById(IN53Wicu.tv_amount);
        this.mIvStatus = (ImageView) findViewById(IN53Wicu.status_iv);
        this.mTvDesc1 = (TextView) findViewById(IN53Wicu.desc1_tv);
        this.mTvDesc2 = (TextView) findViewById(IN53Wicu.desc2_tv);
        this.mRlPromoView = (RelativeLayout) findViewById(IN53Wicu.rl_promo_view);
        this.mTvPromoCodeBadge = (TextView) findViewById(IN53Wicu.tv_promo_code_badge);
        this.mTvPromoCodeText = (TextView) findViewById(IN53Wicu.tv_promo_text);
        this.mTvErrorMsg = (TextView) findViewById(IN53Wicu.tv_error_msg);
        this.mTvBankName = (TextView) findViewById(IN53Wicu.tv_bank_name);
        this.mTvAccountNumber = (TextView) findViewById(IN53Wicu.tv_acc_no);
        this.mTvUpiAddress = (TextView) findViewById(IN53Wicu.tv_upi_address);
        this.mUpdatedBalanceTv = (TextView) findViewById(IN53Wicu.updated_bal_tv);
        this.mTvDate = (TextView) findViewById(IN53Wicu.tv_date);
        this.mIvBank = (ImageView) findViewById(IN53Wicu.iv_bank_logo);
        this.mLavProgress = (LottieAnimationView) findViewById(IN53Wicu.success_status_lav);
        this.mVgCurrentBalance = (RelativeLayout) findViewById(IN53Wicu.current_balance_layout);
        this.mVgSourceIcon = (ViewGroup) findViewById(IN53Wicu.sourceIconLayout);
        this.mTvAddedFromTitle = (TextView) findViewById(IN53Wicu.tv_added_from);
        this.motifIV = (ImageView) findViewById(IN53Wicu.motifIV);
        TextView textView = (TextView) findViewById(IN53Wicu.more_details_tv);
        this.mMoreDetailsTv = textView;
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: r9.MY3jR
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AddMoneyStatusActivity.qLTwSRg(this.njNibPNp, view);
                }
            });
        }
        RelativeLayout relativeLayout = this.mVgCurrentBalance;
        if (relativeLayout != null) {
            relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: r9.AAnYcst
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AddMoneyStatusActivity.c7YX1WU9(this.njNibPNp, view);
                }
            });
        }
        TextView textView2 = this.mTvDate;
        if (textView2 != null) {
            textView2.setText(Lx1jI.wZvYQ(Long.valueOf(System.currentTimeMillis()), "hh:mm a, dd MMM yyyy"));
        }
        h();
    }

    public final void unpHX(String orderId, String mId) {
        new HashMap().put("screen_name", AddMoneyStatusActivity.class.getSimpleName());
        String str = Lx1jI.ivfTYNl(this, AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getStringfromGTM("orderdetail") + orderId) + SFMiYa.ORDER_HISTORY_URL;
        LNd998w lNd998w = LNd998w.eszJ2B0a;
        PBCommonNetworkCall pBCommonNetworkCallBuild = XpQK7.eszJ2B0a.eszJ2B0a().eszJ2B0a(this).setContext(getApplicationContext()).setScreenName(AddMoneyConstants.BANK_WALLET + AddMoneyStatusActivity.class.getSimpleName()).setUrl(lNd998w.eszJ2B0a(lNd998w.aXYSYCVY(str))).setModel(new PBOrderSummary()).build();
        Intrinsics.checkNotNullExpressionValue(pBCommonNetworkCallBuild, "build(...)");
        pBCommonNetworkCallBuild.performNetworkRequest();
    }

    public final void vo5p9AUA() {
        ImageView imageView = this.mIvStatus;
        Intrinsics.checkNotNull(imageView);
        imageView.setVisibility(8);
        LottieAnimationView lottieAnimationView = this.mLavProgress;
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(0);
        }
        LottieAnimationView lottieAnimationView2 = this.mLavProgress;
        if (lottieAnimationView2 != null) {
            lottieAnimationView2.setAnimation("payment-success.json");
        }
        LottieAnimationView lottieAnimationView3 = this.mLavProgress;
        if (lottieAnimationView3 != null) {
            lottieAnimationView3.loop(true);
        }
        new Handler().postDelayed(new Runnable() { // from class: r9.RFQ3AA8
            @Override // java.lang.Runnable
            public final void run() {
                AddMoneyStatusActivity.ytgMq(this.njNibPNp);
            }
        }, 1000L);
    }

    public final void vzUOf() {
        NestedScrollView nestedScrollView = (NestedScrollView) findViewById(IN53Wicu.scroll_view_parent);
        this.scrollView = nestedScrollView;
        if (nestedScrollView != null) {
            nestedScrollView.setOnScrollChangeListener(new RFQ3AA8());
        }
    }

    public final void xINpNt2d(ViewGroup mainParent, ViewParent parent, View child, Point accumulatedOffset) {
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) parent;
        accumulatedOffset.x += child.getLeft();
        accumulatedOffset.y += child.getTop();
        if (Intrinsics.areEqual(viewGroup, mainParent)) {
            return;
        }
        ViewParent parent2 = viewGroup.getParent();
        Intrinsics.checkNotNullExpressionValue(parent2, "getParent(...)");
        xINpNt2d(mainParent, parent2, viewGroup, accumulatedOffset);
    }

    public final void z4RQA() {
        Bundle bundle = new Bundle();
        bundle.putString("display_name", getString(KOcix7AQ.savings_account));
        bundle.putInt("sub_wallet_type", PassbookType.PAYTM_WALLET.getValue());
        AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().handleDeepLink(this, AddMoneyDeepLinkConstant.DL_OPEN_PB_WALLET, bundle);
        finish();
    }

    public final void C() {
    }
}
