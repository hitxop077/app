package com.paytmbank.walletnew;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.PorterDuff;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener;
import com.paytmbank.walletnew.p2b.listener.P2bHelperListener;
import com.paytmbank.walletnew.p2b.listener.TwoFADeviceBindingListener;
import com.paytmbank.walletnew.p2b.view.activity.SendMoneyToBankActivity;
import com.paytmbank.walletnew.p2b.view.activity.SendMoneyToBankPostTxnActivity;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyGTMConstants;
import com.paytmbank.walletnew.utilitycommon.P2BHelper;
import com.paytmbank.walletnew.utilitycommon.P2bListenerProvider;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.beneficiaryModels.BeneficiaryEntity;
import net.one97.paytm.common.entity.wallet.FeeDetailsBreakupList;
import net.one97.paytm.common.entity.wallet.P2BCommissionMetaObject;
import net.one97.paytm.controller.RiskInformationController;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.common.StoreFrontGAHandler;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000¢\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u0081\u00022\u00060\u0001j\u0002`\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006:\u0002\u0082\u0002B\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\bJ\u000f\u0010\u0013\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\bJ#\u0010\u0017\u001a\u00020\u000b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001e\u001a\u00020\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u001e\u0010\u0011J)\u0010$\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u001f2\b\u0010!\u001a\u0004\u0018\u00010\u000e2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u000bH\u0002¢\u0006\u0004\b&\u0010\bJ)\u0010)\u001a\u00020\u000b2\u0006\u0010'\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010\u000e2\u0006\u0010(\u001a\u00020\"H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020\"H\u0002¢\u0006\u0004\b,\u0010-J\u0017\u0010/\u001a\u00020\u000b2\u0006\u0010.\u001a\u00020\"H\u0002¢\u0006\u0004\b/\u0010-J\u0017\u00100\u001a\u00020\u000b2\u0006\u0010.\u001a\u00020\"H\u0002¢\u0006\u0004\b0\u0010-J'\u00104\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\"2\u000e\u00103\u001a\n\u0018\u000101j\u0004\u0018\u0001`2H\u0002¢\u0006\u0004\b4\u00105J\u001f\u00106\u001a\u00020\u000b2\u000e\u00103\u001a\n\u0018\u000101j\u0004\u0018\u0001`2H\u0002¢\u0006\u0004\b6\u00107J\u0017\u0010:\u001a\u00020\u000b2\u0006\u00109\u001a\u000208H\u0002¢\u0006\u0004\b:\u0010;J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010<\u001a\u00020\u000e2\u0006\u0010=\u001a\u00020\"H\u0002¢\u0006\u0004\b\f\u0010>J#\u0010C\u001a\u00020\u000b2\u0012\u0010B\u001a\u000e\u0018\u00010?R\u00020Aj\u0004\u0018\u0001`@H\u0002¢\u0006\u0004\bC\u0010DJ-\u0010K\u001a\u0004\u0018\u00010\t2\u0006\u0010F\u001a\u00020E2\b\u0010H\u001a\u0004\u0018\u00010G2\b\u0010J\u001a\u0004\u0018\u00010IH\u0016¢\u0006\u0004\bK\u0010LJ!\u0010M\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\b\u0010J\u001a\u0004\u0018\u00010IH\u0016¢\u0006\u0004\bM\u0010NJ\u0019\u0010O\u001a\u00020\u000b2\b\u0010J\u001a\u0004\u0018\u00010IH\u0016¢\u0006\u0004\bO\u0010PJ\u0017\u0010S\u001a\u00020\u000b2\u0006\u0010R\u001a\u00020QH\u0016¢\u0006\u0004\bS\u0010TJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\bJ\u000f\u0010/\u001a\u00020\u000bH\u0016¢\u0006\u0004\b/\u0010\bJ\u0017\u0010U\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\"H\u0016¢\u0006\u0004\bU\u0010-J\u0011\u0010V\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\bV\u0010WJ\r\u0010X\u001a\u00020\u000b¢\u0006\u0004\bX\u0010\bJ\u001f\u0010\\\u001a\u00020\u000b2\u000e\u0010[\u001a\n\u0018\u00010Yj\u0004\u0018\u0001`ZH\u0016¢\u0006\u0004\b\\\u0010]J\u0019\u0010^\u001a\u00020\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b^\u0010\u0011J\u001f\u0010_\u001a\u00020\u000b2\u000e\u0010[\u001a\n\u0018\u00010Yj\u0004\u0018\u0001`ZH\u0016¢\u0006\u0004\b_\u0010]J\u001f\u0010b\u001a\u00020\u000b2\u000e\u0010a\u001a\n\u0018\u00010Aj\u0004\u0018\u0001``H\u0016¢\u0006\u0004\bb\u0010cJ\u000f\u0010d\u001a\u00020\u000bH\u0016¢\u0006\u0004\bd\u0010\bJ\u000f\u0010e\u001a\u00020\u000bH\u0016¢\u0006\u0004\be\u0010\bJ\u001f\u0010i\u001a\u00020\u000b2\u000e\u0010h\u001a\n\u0018\u00010fj\u0004\u0018\u0001`gH\u0016¢\u0006\u0004\bi\u0010jJ\u000f\u0010k\u001a\u00020\u000bH\u0016¢\u0006\u0004\bk\u0010\bJ+\u0010o\u001a\u00020\u000b2\u0006\u0010l\u001a\u00020\"2\b\u0010m\u001a\u0004\u0018\u00010\u000e2\b\u0010n\u001a\u0004\u0018\u00010IH\u0016¢\u0006\u0004\bo\u0010pJ-\u0010s\u001a\u00020\u000b2\b\u0010R\u001a\u0004\u0018\u00010Q2\b\u0010n\u001a\u0004\u0018\u00010I2\b\u0010r\u001a\u0004\u0018\u00010qH\u0016¢\u0006\u0004\bs\u0010tJ\u000f\u0010u\u001a\u00020\u000bH\u0016¢\u0006\u0004\bu\u0010\bJ\u0017\u0010w\u001a\u00020\u000b2\b\u0010v\u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\bw\u0010xJ)\u0010{\u001a\u00020\u000b2\u0006\u0010y\u001a\u00020\u00192\u0006\u0010z\u001a\u00020\u00192\b\u0010v\u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b{\u0010|J\u0017\u0010~\u001a\u00020\u000b2\u0006\u0010}\u001a\u00020\tH\u0016¢\u0006\u0004\b~\u0010\rJ.\u0010\u007f\u001a\u00020\u000b2\u0012\u0010[\u001a\u000e\u0018\u00010?R\u00020Aj\u0004\u0018\u0001`@2\b\u0010\u001d\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u0011\u0010\u0081\u0001\u001a\u00020\u000bH\u0016¢\u0006\u0005\b\u0081\u0001\u0010\bJ\u0011\u0010\u0082\u0001\u001a\u00020\u000bH\u0016¢\u0006\u0005\b\u0082\u0001\u0010\bJ\u0011\u0010\u0083\u0001\u001a\u00020\u000bH\u0016¢\u0006\u0005\b\u0083\u0001\u0010\bR\u001c\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0084\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R\u001b\u0010\u008a\u0001\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0089\u0001R\u001b\u0010\u008c\u0001\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u0089\u0001R\u001b\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R\u001b\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u008e\u0001R\u001b\u0010\u0093\u0001\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u008e\u0001R\u0019\u0010\u0095\u0001\u001a\u0004\u0018\u00010\u000e8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u008e\u0001R\u001b\u0010\u0097\u0001\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u008e\u0001R\u001b\u0010\u0099\u0001\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u008e\u0001R\u001b\u0010\u009b\u0001\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u008e\u0001R\u0019\u0010\u009e\u0001\u001a\u0004\u0018\u0001088\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u009d\u0001R\u001b\u0010 \u0001\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009f\u0001\u0010\u009d\u0001R\u001b\u0010£\u0001\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¡\u0001\u0010¢\u0001R\u001c\u0010§\u0001\u001a\u0005\u0018\u00010¤\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¥\u0001\u0010¦\u0001R\u001c\u0010©\u0001\u001a\u0005\u0018\u00010¤\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¨\u0001\u0010¦\u0001R\u001b\u0010«\u0001\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bª\u0001\u0010\u0089\u0001R\u0019\u0010®\u0001\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¬\u0001\u0010\u00ad\u0001R\u001c\u0010²\u0001\u001a\u0005\u0018\u00010¯\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b°\u0001\u0010±\u0001R\u0018\u0010'\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b³\u0001\u0010´\u0001R\u001c\u0010¸\u0001\u001a\u0005\u0018\u00010µ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¶\u0001\u0010·\u0001R\u001b\u0010º\u0001\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¹\u0001\u0010\u0089\u0001R\u001b\u0010¼\u0001\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b»\u0001\u0010\u0089\u0001R\u001b\u0010¾\u0001\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b½\u0001\u0010\u0089\u0001R\u001b\u0010À\u0001\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¿\u0001\u0010\u0089\u0001R\u001b\u0010Â\u0001\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÁ\u0001\u0010\u008e\u0001R\u001b\u0010Ä\u0001\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÃ\u0001\u0010¢\u0001R\u001c\u0010È\u0001\u001a\u0005\u0018\u00010Å\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÆ\u0001\u0010Ç\u0001R\u001c\u0010Ì\u0001\u001a\u0005\u0018\u00010É\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÊ\u0001\u0010Ë\u0001R\u001b\u0010Î\u0001\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÍ\u0001\u0010\u0089\u0001R\u001b\u0010Ð\u0001\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÏ\u0001\u0010\u0089\u0001R\u001b\u0010Ò\u0001\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÑ\u0001\u0010\u0089\u0001R\u001c\u0010Ö\u0001\u001a\u0005\u0018\u00010Ó\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÔ\u0001\u0010Õ\u0001R\u001c\u0010Ú\u0001\u001a\u0005\u0018\u00010×\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bØ\u0001\u0010Ù\u0001R\u001c\u0010Þ\u0001\u001a\u0005\u0018\u00010Û\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÜ\u0001\u0010Ý\u0001R\u0018\u0010.\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bß\u0001\u0010´\u0001R\u001c\u0010á\u0001\u001a\u0005\u0018\u00010Ó\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bà\u0001\u0010Õ\u0001R\u001c\u0010å\u0001\u001a\u0005\u0018\u00010â\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bã\u0001\u0010ä\u0001R\u0019\u0010ç\u0001\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bæ\u0001\u0010´\u0001R\u001b\u0010é\u0001\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bè\u0001\u0010\u008e\u0001R(\u0010ï\u0001\u001a\u00020\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bê\u0001\u0010ë\u0001\u001a\u0006\bì\u0001\u0010í\u0001\"\u0005\bî\u0001\u0010\u001cR\u001c\u0010ñ\u0001\u001a\u0005\u0018\u00010â\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bð\u0001\u0010ä\u0001R\u0019\u0010ó\u0001\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bò\u0001\u0010\u00ad\u0001R\u0019\u0010õ\u0001\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bô\u0001\u0010\u00ad\u0001R#\u0010ú\u0001\u001a\f\u0018\u00010ö\u0001j\u0005\u0018\u0001`÷\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bø\u0001\u0010ù\u0001R\u001c\u0010þ\u0001\u001a\u0005\u0018\u00010û\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bü\u0001\u0010ý\u0001R\u001c\u0010\u0080\u0002\u001a\u0005\u0018\u00010É\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÿ\u0001\u0010Ë\u0001¨\u0006\u0083\u0002"}, d2 = {"Lcom/paytmbank/walletnew/ZUn3V;", "Lcom/paytmbank/walletnew/W8ZYB;", "Lcom/paytmbank/walletnew/walletlibalias/WalletPaytmBankFragment;", "Lcom/paytmbank/walletnew/F0vTb;", "Lcom/paytmbank/walletnew/p2b/listener/P2bHelperListener;", "Landroid/view/View$OnClickListener;", "", "<init>", "()V", "Landroid/view/View;", SFConstants.VIEW, "", p497q7.SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "(Landroid/view/View;)V", "", "errorMsg", "showErrorDialog", "(Ljava/lang/String;)V", "catQJwg", "fNlKEW8", "Landroid/widget/TextView;", "textView", "value", "oBgel", "(Landroid/widget/TextView;Ljava/lang/String;)V", "", "slotCount", "y2LsG", "(I)V", "referenceNumber", "bPMWP", "Landroid/content/Intent;", "paymentSuccessIntent", "orderId", "", "isCancelled", "oXxpXY", "(Landroid/content/Intent;Ljava/lang/String;Z)V", "mEx3H", "isAddAndPay", "isPaymentCancelled", "eYV4OT", "(ZLjava/lang/String;Z)V", "isProceedAnyway", "pXVfQS", "(Z)V", "isMarkedAsSelf", "b", "c", "Lnet/one97/paytm/common/entity/wallet/P2BCommissionMetaObject;", "Lcom/paytmbank/walletnew/walletlibalias/WalletP2BCommissionMetaObject;", "p2BCommissionMetaObject", "xdu68", "(ZLnet/one97/paytm/common/entity/wallet/P2BCommissionMetaObject;)V", "nZA6mbkU", "(Lnet/one97/paytm/common/entity/wallet/P2BCommissionMetaObject;)V", "", "netPayableAmount", "wPmIc", "(D)V", "message", "isToShowTryAgain", "(Ljava/lang/String;Z)V", "Lcom/paytmbank/walletnew/J40qTdSw$RFQ3AA8;", "Lcom/paytmbank/walletnew/walletlibalias/WalletCJRAddBeneficiarySubError;", "Lcom/paytmbank/walletnew/J40qTdSw;", "subError", "eKMa02P", "(Lcom/paytmbank/walletnew/J40qTdSw$RFQ3AA8;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/app/Activity;", "context", "onAttach", "(Landroid/app/Activity;)V", "h8vFiYqL", "ekiPo", "()Ljava/lang/String;", "lF33E", "Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;", "Lcom/paytmbank/walletnew/walletlibalias/WalletNetworkCustomError;", AddMoneyConstants.THIRD_PARTY_ERROR, "pv6OM", "(Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;)V", "ixFdeR", "xAepMXB", "Lcom/paytmbank/walletnew/walletlibalias/WalletCJRAddBeneficiary;", "addBeneficiary", "dalcauvV", "(Lcom/paytmbank/walletnew/J40qTdSw;)V", "onSendMoneyRequestStart", "onSendMoneyRequestComplete", "Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "Lcom/paytmbank/walletnew/walletlibalias/WalletIJRDataModel;", "sendMoneyObj", "onMoneySent", "(Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;)V", "onSessionTimeOut", SDKConstants.AUTH_PASS_CODE_EXIST, "amount", p497q7.SFMiYa.KEY_SEATS_INFO, "openPbAuthFlow", "(ZLjava/lang/String;Landroid/os/Bundle;)V", "Lcom/paytmbank/walletnew/p2b/listener/TwoFADeviceBindingListener;", "deviceBindingListener", "openPbDeviceBindingFlow", "(Landroid/app/Activity;Landroid/os/Bundle;Lcom/paytmbank/walletnew/p2b/listener/TwoFADeviceBindingListener;)V", "onDetach", "data", "dxmdhl6", "(Landroid/content/Intent;)V", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "onActivityResult", "(IILandroid/content/Intent;)V", "v", "onClick", "sKXAQ1t", "(Lcom/paytmbank/walletnew/J40qTdSw$RFQ3AA8;Ljava/lang/String;)V", "onDestroy", "onStart", "k1LND7E1", "Lcom/paytmbank/walletnew/X6H9XP;", "njNibPNp", "Lcom/paytmbank/walletnew/X6H9XP;", "mPresenter", "vo5p9AUA", "Landroid/widget/TextView;", "mTvAccountNumber", "gmzPK", "mTvAccountHolderName", "zYD7SXW6", "Ljava/lang/String;", "mAccountNumber", "xINpNt2d", "mAccountHolderName", "fdmP9GD", "mIfsc", "vskcqLTQ", "mComment", "pz7TsV", "mBankName", "dNE3s", "mBranchName", "i2VlO", "mAmount", "zigsCJW", "Ljava/lang/Double;", "mFixedCommission", "ca3iT", "mFloatCommissionRate", "bBHqyf", "Ljava/lang/Boolean;", "isFromBeneficiaryList", "Lcom/airbnb/lottie/LottieAnimationView;", "xnFvJEz", "Lcom/airbnb/lottie/LottieAnimationView;", "mProgressView", "cOkM2", "mAmountProgressView", "sRtu3PUY", "mButtonProceed", "ytgMq", p497q7.SFMiYa.DEBIT_BANK, p497q7.SFMiYa.URL_TYPE_FEE_LOWER_CASE, "Lcom/paytmbank/walletnew/utilitycommon/P2BHelper;", "lw3QOa", "Lcom/paytmbank/walletnew/utilitycommon/P2BHelper;", "mSendMoneyToBankHelper", "qLTwSRg", "Z", "Landroidx/cardview/widget/CardView;", "kEFka3", "Landroidx/cardview/widget/CardView;", "mCvSummary", "nhkrxQ", "mTvFeeLabelSummary", "gzG2nSGx", "mTvAmountToBeSentSummary", "aunfN", "mTvFeeSummary", "lxTJQA", "mTvNetPayableSummary", "c7YX1WU9", "mRupeePrefix", "unpHX", "isViaCC", "Lcom/paytmbank/walletnew/CiTWua;", "jac3rpKK", "Lcom/paytmbank/walletnew/CiTWua;", "listener", "Landroid/widget/ImageView;", "egwiL", "Landroid/widget/ImageView;", "mIvBankIcon", "hPPIn", "mKnowMoreTv", "tEbMphw", "mSlotText", "vzUOf", "mTermsText", "Landroid/widget/RelativeLayout;", "tsE7SX", "Landroid/widget/RelativeLayout;", "mUserQueryLayout", "Landroid/widget/CheckBox;", "rNBr2J6", "Landroid/widget/CheckBox;", "cbMarkAsSelf", "Lcom/paytmbank/walletnew/o7;", "gWHlGdCk", "Lcom/paytmbank/walletnew/o7;", "viewModel", "mmRtg", "iAc5tE", "rlLoader", "Landroidx/constraintlayout/widget/ConstraintLayout;", "jjhZYMmG", "Landroidx/constraintlayout/widget/ConstraintLayout;", "rlMarkAsSelf", "xDFeab8G", "mIsPaymentCancelled", "kTQyJgB", "morderId", "qfNLGfG", "I", "getASK_PASSCODE_REQUEST_CODE", "()I", "setASK_PASSCODE_REQUEST_CODE", "ASK_PASSCODE_REQUEST_CODE", "iKLSkMU1", "mdatalayout", "pl7gz", "mNetCommisionValue", "dUMDR3", "mNetAmountPayble", "Lcom/paytmbank/walletnew/PxxW8Q1;", "Lcom/paytmbank/walletnew/walletlibalias/WalletCJRP2BStatus;", "utI2b6", "Lcom/paytmbank/walletnew/PxxW8Q1;", "cjrp2BStatus", "Landroid/widget/FrameLayout;", "qIFPdAS", "Landroid/widget/FrameLayout;", "mRvSF", "rIHX3", "ivCrossButton", "rVVCuD", "MY3jR", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ZUn3V extends W8ZYB implements F0vTb, P2bHelperListener, View.OnClickListener {

    /* JADX INFO: renamed from: rVVCuD, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public TextView mTvFeeSummary;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public Boolean isFromBeneficiaryList;

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public String mRupeePrefix;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public LottieAnimationView mAmountProgressView;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public Double mFloatCommissionRate;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public String mBranchName;

    /* JADX INFO: renamed from: dUMDR3, reason: from kotlin metadata */
    public double mNetAmountPayble;

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public ImageView mIvBankIcon;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public String mIfsc;

    /* JADX INFO: renamed from: gWHlGdCk, reason: from kotlin metadata */
    public o7 viewModel;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public TextView mTvAccountHolderName;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public TextView mTvAmountToBeSentSummary;

    /* JADX INFO: renamed from: hPPIn, reason: from kotlin metadata */
    public TextView mKnowMoreTv;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public String mAmount;

    /* JADX INFO: renamed from: iAc5tE, reason: from kotlin metadata */
    public RelativeLayout rlLoader;

    /* JADX INFO: renamed from: iKLSkMU1, reason: from kotlin metadata */
    public ConstraintLayout mdatalayout;

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public CiTWua listener;

    /* JADX INFO: renamed from: jjhZYMmG, reason: from kotlin metadata */
    public ConstraintLayout rlMarkAsSelf;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public CardView mCvSummary;

    /* JADX INFO: renamed from: kTQyJgB, reason: from kotlin metadata */
    public String morderId;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public P2BHelper mSendMoneyToBankHelper;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public TextView mTvNetPayableSummary;

    /* JADX INFO: renamed from: mmRtg, reason: from kotlin metadata */
    public boolean isMarkedAsSelf;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public TextView mTvFeeLabelSummary;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public X6H9XP mPresenter;

    /* JADX INFO: renamed from: pl7gz, reason: from kotlin metadata */
    public double mNetCommisionValue;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public String mBankName;

    /* JADX INFO: renamed from: qIFPdAS, reason: from kotlin metadata */
    public FrameLayout mRvSF;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public boolean isAddAndPay;

    /* JADX INFO: renamed from: qfNLGfG, reason: from kotlin metadata */
    public int ASK_PASSCODE_REQUEST_CODE;

    /* JADX INFO: renamed from: rIHX3, reason: from kotlin metadata */
    public ImageView ivCrossButton;

    /* JADX INFO: renamed from: rNBr2J6, reason: from kotlin metadata */
    public CheckBox cbMarkAsSelf;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public TextView mButtonProceed;

    /* JADX INFO: renamed from: tEbMphw, reason: from kotlin metadata */
    public TextView mSlotText;

    /* JADX INFO: renamed from: tsE7SX, reason: from kotlin metadata */
    public RelativeLayout mUserQueryLayout;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public Boolean isViaCC;

    /* JADX INFO: renamed from: utI2b6, reason: from kotlin metadata */
    public PxxW8Q1 cjrp2BStatus;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public TextView mTvAccountNumber;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final String mComment;

    /* JADX INFO: renamed from: vzUOf, reason: from kotlin metadata */
    public TextView mTermsText;

    /* JADX INFO: renamed from: xDFeab8G, reason: from kotlin metadata */
    public boolean mIsPaymentCancelled;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public String mAccountHolderName;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public LottieAnimationView mProgressView;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public double fee;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public String mAccountNumber;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public final Double mFixedCommission;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements DialogInterface.OnDismissListener {
        public final /* synthetic */ BottomSheetBehavior njNibPNp;
        public final /* synthetic */ ZUn3V vo5p9AUA;

        public AAnYcst(BottomSheetBehavior bottomSheetBehavior, ZUn3V zUn3V) {
            this.njNibPNp = bottomSheetBehavior;
            this.vo5p9AUA = zUn3V;
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialog) {
            Intrinsics.checkNotNullParameter(dialog, "dialog");
            this.njNibPNp.setState(4);
            CLofV.qLLw0g(this.vo5p9AUA.getActivity());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements DialogInterface.OnKeyListener {
        public final /* synthetic */ BottomSheetDialog njNibPNp;

        public LNd998w(BottomSheetDialog bottomSheetDialog) {
            this.njNibPNp = bottomSheetDialog;
        }

        @Override // android.content.DialogInterface.OnKeyListener
        public boolean onKey(DialogInterface dialog, int i10, KeyEvent event) {
            Intrinsics.checkNotNullParameter(dialog, "dialog");
            Intrinsics.checkNotNullParameter(event, "event");
            if (i10 != 4 || event.getAction() != 1) {
                return false;
            }
            this.njNibPNp.cancel();
            return true;
        }
    }

    /* JADX INFO: renamed from: com.paytmbank.walletnew.ZUn3V$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ZUn3V eszJ2B0a(String str, String str2, String str3, boolean z10, String str4, String str5, String str6, double d10, String str7, double d11, double d12, boolean z11) {
            ZUn3V zUn3V = new ZUn3V();
            Bundle bundle = new Bundle();
            bundle.putString(DbVfpSJ.ivfTYNl, str);
            bundle.putString(DbVfpSJ.osx7Pl0E, str2);
            bundle.putString(DbVfpSJ.dUI84, str3);
            bundle.putBoolean(DbVfpSJ.oZ7qYn, z10);
            bundle.putString("bank_name", str5);
            bundle.putString("branch_name", str6);
            bundle.putString(DbVfpSJ.eszJ2B0a, str7);
            bundle.putDouble(DbVfpSJ.aXYSYCVY, d10);
            bundle.putDouble(DbVfpSJ.zDWsfFRp, d12);
            bundle.putDouble("fixed_commision", d11);
            bundle.putBoolean(DbVfpSJ.rjljd6i, z11);
            zUn3V.setArguments(bundle);
            return zUn3V;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends BottomSheetBehavior.W7Cnq5 {
        public final /* synthetic */ ZUn3V aXYSYCVY;
        public final /* synthetic */ BottomSheetDialog eszJ2B0a;

        public RFQ3AA8(BottomSheetDialog bottomSheetDialog, ZUn3V zUn3V) {
            this.eszJ2B0a = bottomSheetDialog;
            this.aXYSYCVY = zUn3V;
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.W7Cnq5
        public void onSlide(View bottomSheet, float f10) {
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            this.eszJ2B0a.cancel();
            CLofV.qLLw0g(this.aXYSYCVY.getActivity());
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.W7Cnq5
        public void onStateChanged(View bottomSheet, int i10) {
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
        }
    }

    public ZUn3V() {
        Double dValueOf = Double.valueOf(0.0d);
        this.mFixedCommission = dValueOf;
        this.mFloatCommissionRate = dValueOf;
        Boolean bool = Boolean.FALSE;
        this.isFromBeneficiaryList = bool;
        this.isViaCC = bool;
        this.ASK_PASSCODE_REQUEST_CODE = 36865;
    }

    private final void a(View view) {
        BeneficiaryEntity beneficiaryEntityROicYIrx;
        BeneficiaryEntity.InstrumentPreferences instrumentPreferences;
        BeneficiaryEntity.OtherBank otherBank;
        ArrayList<BeneficiaryEntity.OtherBankAccount> arrayList;
        BeneficiaryEntity.OtherBankAccount otherBankAccount;
        androidx.lifecycle.AfGFIA afGFIAZY0gbzI;
        this.mKnowMoreTv = (TextView) view.findViewById(IN53Wicu.know_more);
        this.mdatalayout = (ConstraintLayout) view.findViewById(IN53Wicu.data_layout);
        this.mTermsText = (TextView) view.findViewById(IN53Wicu.terms_text);
        this.mSlotText = (TextView) view.findViewById(IN53Wicu.user_slab_text);
        this.mUserQueryLayout = (RelativeLayout) view.findViewById(IN53Wicu.user_slab_query_layout);
        this.mTvFeeSummary = (TextView) view.findViewById(IN53Wicu.tv_fee);
        this.mTvFeeLabelSummary = (TextView) view.findViewById(IN53Wicu.tv_fee_label);
        this.mTvAccountNumber = (TextView) view.findViewById(IN53Wicu.tv_account_number);
        this.mTvAccountHolderName = (TextView) view.findViewById(IN53Wicu.tv_account_holder_name);
        this.mTvAmountToBeSentSummary = (TextView) view.findViewById(IN53Wicu.tv_amount_to_sent);
        this.ivCrossButton = (ImageView) view.findViewById(IN53Wicu.iv_cross);
        this.mTvNetPayableSummary = (TextView) view.findViewById(IN53Wicu.tv_net_payable);
        Bundle arguments = getArguments();
        this.mAccountNumber = arguments != null ? arguments.getString(DbVfpSJ.ivfTYNl) : null;
        Bundle arguments2 = getArguments();
        this.mAccountHolderName = arguments2 != null ? arguments2.getString(DbVfpSJ.osx7Pl0E) : null;
        Bundle arguments3 = getArguments();
        this.mIfsc = arguments3 != null ? arguments3.getString(DbVfpSJ.dUI84) : null;
        this.mCvSummary = (CardView) view.findViewById(IN53Wicu.include_summary);
        Bundle arguments4 = getArguments();
        this.isFromBeneficiaryList = arguments4 != null ? Boolean.valueOf(arguments4.getBoolean(DbVfpSJ.oZ7qYn)) : null;
        Bundle arguments5 = getArguments();
        this.mBankName = arguments5 != null ? arguments5.getString("bank_name") : null;
        Bundle arguments6 = getArguments();
        this.mBranchName = arguments6 != null ? arguments6.getString("branch_name") : null;
        Bundle arguments7 = getArguments();
        this.mAmount = arguments7 != null ? arguments7.getString(DbVfpSJ.eszJ2B0a) : null;
        Bundle arguments8 = getArguments();
        this.mFloatCommissionRate = arguments8 != null ? Double.valueOf(arguments8.getDouble(DbVfpSJ.zDWsfFRp)) : null;
        Bundle arguments9 = getArguments();
        this.isViaCC = arguments9 != null ? Boolean.valueOf(arguments9.getBoolean(DbVfpSJ.rjljd6i)) : null;
        this.mButtonProceed = (TextView) view.findViewById(IN53Wicu.btn_proceed);
        this.mProgressView = (LottieAnimationView) view.findViewById(IN53Wicu.lav_progress);
        this.mAmountProgressView = (LottieAnimationView) view.findViewById(IN53Wicu.lav_amount_progress);
        this.mIvBankIcon = (ImageView) view.findViewById(IN53Wicu.iv_bank_icon);
        this.cbMarkAsSelf = (CheckBox) view.findViewById(IN53Wicu.cb_mark_account_belong_to_me);
        this.rlLoader = (RelativeLayout) view.findViewById(IN53Wicu.rl_loader);
        this.rlMarkAsSelf = (ConstraintLayout) view.findViewById(IN53Wicu.rl_mark_self);
        this.mRvSF = (FrameLayout) view.findViewById(IN53Wicu.sf_fl);
        ConstraintLayout constraintLayout = this.rlMarkAsSelf;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(8);
        }
        o7 o7Var = this.viewModel;
        if (o7Var != null && (afGFIAZY0gbzI = o7Var.zY0gbzI()) != null) {
            afGFIAZY0gbzI.observe(getViewLifecycleOwner(), new androidx.lifecycle.RNKsLmd() { // from class: com.paytmbank.walletnew.Eu8HaRy
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    ZUn3V.ncaY0ovd(this.njNibPNp, (Pair) obj);
                }
            });
        }
        oBgel(this.mTvAccountNumber, CLofV.zPJpxWz(getString(KOcix7AQ.p2b_acc_number_initial, ""), this.mBankName, this.mAccountNumber, 4, 2));
        oBgel(this.mTvAccountHolderName, this.mAccountHolderName);
        CheckBox checkBox = this.cbMarkAsSelf;
        if (checkBox != null) {
            checkBox.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.B7bW3g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ZUn3V.zECWbFJ(this.njNibPNp, view2);
                }
            });
        }
        if (!TextUtils.isEmpty(this.mIfsc)) {
            ImageView imageView = this.mIvBankIcon;
            CLofV.uYRSwDm(imageView != null ? imageView.getContext() : null, this.mIvBankIcon, this.mIfsc);
        }
        catQJwg();
        Boolean bool = this.isFromBeneficiaryList;
        if (bool != null) {
            Intrinsics.checkNotNull(bool);
            if (bool.booleanValue()) {
                o7 o7Var2 = this.viewModel;
                if ((o7Var2 != null ? o7Var2.rOicYIrx() : null) != null) {
                    o7 o7Var3 = this.viewModel;
                    if ((o7Var3 == null || (beneficiaryEntityROicYIrx = o7Var3.rOicYIrx()) == null || (instrumentPreferences = beneficiaryEntityROicYIrx.instrumentPreferences) == null || (otherBank = instrumentPreferences.otherBank) == null || (arrayList = otherBank.accounts) == null || (otherBankAccount = arrayList.get(0)) == null) ? false : otherBankAccount.self) {
                        CheckBox checkBox2 = this.cbMarkAsSelf;
                        if (checkBox2 != null) {
                            checkBox2.setEnabled(false);
                        }
                        ConstraintLayout constraintLayout2 = this.rlMarkAsSelf;
                        if (constraintLayout2 != null) {
                            constraintLayout2.setAlpha(0.7f);
                        }
                    }
                }
            }
        }
    }

    public static final void awwDYus(p497q7.JmXmcSi jmXmcSi, View view) {
        jmXmcSi.dismiss();
    }

    public static final void cHqesYC(boolean z10, ZUn3V zUn3V, BottomSheetDialog bottomSheetDialog, View view) {
        if (z10) {
            zUn3V.pXVfQS(true);
        }
        bottomSheetDialog.dismiss();
    }

    private final void catQJwg() {
        androidx.lifecycle.AfGFIA afGFIALLajV96G;
        androidx.lifecycle.AfGFIA afGFIARGuJugJ;
        o7 o7Var = this.viewModel;
        if (o7Var != null && (afGFIARGuJugJ = o7Var.rGuJugJ()) != null) {
            afGFIARGuJugJ.observe(getViewLifecycleOwner(), new androidx.lifecycle.RNKsLmd() { // from class: com.paytmbank.walletnew.S2Bdu
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    ZUn3V.tGEOvI2(this.njNibPNp, (J40qTdSw.RFQ3AA8) obj);
                }
            });
        }
        o7 o7Var2 = this.viewModel;
        if (o7Var2 == null || (afGFIALLajV96G = o7Var2.lLajV96G()) == null) {
            return;
        }
        afGFIALLajV96G.observe(getViewLifecycleOwner(), new androidx.lifecycle.RNKsLmd() { // from class: com.paytmbank.walletnew.WLWkA
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                ZUn3V.zQo6G(this.njNibPNp, (Boolean) obj);
            }
        });
    }

    public static final void kizXFy(ZUn3V zUn3V, FeeDetailsBreakupList feeDetailsBreakupList, List list, View view) {
        CiTWua ciTWua = zUn3V.listener;
        if (ciTWua != null) {
            Double slabFeePercentage = feeDetailsBreakupList.getSlabFeePercentage();
            Intrinsics.checkNotNullExpressionValue(slabFeePercentage, "getSlabFeePercentage(...)");
            ciTWua.showInformatoryPopUp(slabFeePercentage.doubleValue(), list);
        }
    }

    public static final void ncaY0ovd(ZUn3V zUn3V, Pair pair) {
        FrameLayout frameLayout = zUn3V.mRvSF;
        if (frameLayout != null) {
            O5Z56VT6 o5z56vt6 = O5Z56VT6.eszJ2B0a;
            FragmentManager childFragmentManager = zUn3V.getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
            o5z56vt6.eszJ2B0a(childFragmentManager, frameLayout, (List) pair.getFirst(), "P2B_confirmation", (StoreFrontGAHandler) pair.getSecond());
        }
    }

    private final void showErrorDialog(String errorMsg) {
        String string = getString(KOcix7AQ.p2b_error_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getString(KOcix7AQ.p2b_default_error);
        if (TextUtils.isEmpty(errorMsg)) {
            errorMsg = string2;
        }
        final p497q7.JmXmcSi jmXmcSi = new p497q7.JmXmcSi(getContext());
        jmXmcSi.setTitle(string);
        jmXmcSi.zDWsfFRp(errorMsg);
        jmXmcSi.eLbhX59K(-1, getString(KOcix7AQ.p2b_ok), new View.OnClickListener() { // from class: com.paytmbank.walletnew.FkAZ9SA
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ZUn3V.awwDYus(jmXmcSi, view);
            }
        });
        jmXmcSi.show();
    }

    public static final void sxFvHXY(boolean z10, ZUn3V zUn3V, BottomSheetDialog bottomSheetDialog, View view) {
        zUn3V.pXVfQS(!z10);
        bottomSheetDialog.dismiss();
    }

    public static final void tGEOvI2(ZUn3V zUn3V, J40qTdSw.RFQ3AA8 rfq3aa8) {
        o7 o7Var = zUn3V.viewModel;
        zUn3V.sKXAQ1t(rfq3aa8, o7Var != null ? o7Var.vtWRdB6() : null);
    }

    public static final void yhZm6(ZUn3V zUn3V, String str, View view) {
        zUn3V.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public static final void zECWbFJ(ZUn3V zUn3V, View view) {
        boolean z10;
        CheckBox checkBox = zUn3V.cbMarkAsSelf;
        if (checkBox != null) {
            Boolean boolValueOf = Boolean.valueOf(checkBox.isChecked());
            Intrinsics.checkNotNull(boolValueOf);
            if (boolValueOf.booleanValue()) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        zUn3V.isMarkedAsSelf = z10;
    }

    public static final void zQo6G(ZUn3V zUn3V, Boolean bool) {
        Intrinsics.checkNotNull(bool);
        if (!bool.booleanValue()) {
            zUn3V.h8vFiYqL(true);
            return;
        }
        o7 o7Var = zUn3V.viewModel;
        if (o7Var != null) {
            o7Var.pYrsb(Boolean.TRUE);
        }
        zUn3V.eYV4OT(false, null, false);
    }

    @Override // com.paytmbank.walletnew.F0vTb
    public void b() {
        CLofV.bsO5Vo(this.mProgressView);
        RelativeLayout relativeLayout = this.rlLoader;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
        h8vFiYqL(true);
    }

    public final void bPMWP(String referenceNumber) {
        b();
        if (TextUtils.isEmpty(referenceNumber)) {
            showErrorDialog(null);
            return;
        }
        PVglGgR3 pVglGgR3EszJ2B0a = PVglGgR3.INSTANCE.eszJ2B0a(this.mAccountNumber, this.mAccountHolderName, getMIfsc(), this.isFromBeneficiaryList, "", this.mBankName, this.mBranchName, this.fee, this.mAmount, Double.valueOf(0.0d), this.mFloatCommissionRate, false, referenceNumber, this.isMarkedAsSelf);
        if (pVglGgR3EszJ2B0a == null || getActivity() == null) {
            return;
        }
        FragmentActivity activity = getActivity();
        if ((activity != null ? activity.getSupportFragmentManager() : null) != null) {
            FragmentActivity activity2 = getActivity();
            FragmentManager supportFragmentManager = activity2 != null ? activity2.getSupportFragmentManager() : null;
            Intrinsics.checkNotNull(supportFragmentManager);
            pVglGgR3EszJ2B0a.show(supportFragmentManager, pVglGgR3EszJ2B0a.getTag());
        }
    }

    public final void c(boolean isMarkedAsSelf) {
        if (!CLofV.jAM6dcNA(getContext())) {
            p497q7.Lx1jI.iu8f9oI(getActivity(), getResources().getString(KOcix7AQ.p2b_no_connection), getResources().getString(KOcix7AQ.p2b_no_internet));
            return;
        }
        X6H9XP x6h9xp = this.mPresenter;
        Intrinsics.checkNotNull(x6h9xp);
        o7 o7Var = this.viewModel;
        x6h9xp.aXYSYCVY(o7Var != null ? o7Var.rOicYIrx() : null, isMarkedAsSelf);
    }

    public final void dxmdhl6(Intent data) {
        if (data != null) {
            eYV4OT(true, data.getStringExtra("intent_extra_wallet_order_id"), data.getBooleanExtra("intent_extra_wallet_is_payment_cancelled", false));
        }
    }

    public final void eKMa02P(J40qTdSw.RFQ3AA8 subError) {
        String strA = subError != null ? subError.a() : null;
        if (StringsKt.equals(strA, "INT-1003", true) || StringsKt.equals(strA, "INT-1001", true)) {
            showErrorDialog(getString(KOcix7AQ.p2b_phone_number_not_found));
            return;
        }
        if (StringsKt.equals(strA, "INT-1000", true)) {
            String string = getString(KOcix7AQ.p2b_self_upi_down_error);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            a(string, true);
        } else if (StringsKt.equals(strA, "INT-1002", true)) {
            String string2 = getString(KOcix7AQ.p2b_self_upi_not_exist);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            a(string2, false);
        } else {
            String string3 = getString(KOcix7AQ.p2b_generic_self_mark_error);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            a(string3, false);
        }
    }

    public final void eYV4OT(boolean isAddAndPay, String orderId, boolean isPaymentCancelled) {
        a();
        this.isAddAndPay = isAddAndPay;
        this.morderId = orderId;
        this.mIsPaymentCancelled = isPaymentCancelled;
        k1LND7E1();
    }

    /* JADX INFO: renamed from: ekiPo, reason: from getter */
    public String getMIfsc() {
        return this.mIfsc;
    }

    public final void fNlKEW8() {
        ImageView imageView = this.ivCrossButton;
        if (imageView != null) {
            Context context = imageView.getContext();
            Integer numValueOf = context != null ? Integer.valueOf(context.getColor(GOEop.icon_dark_high_emphasis)) : null;
            Intrinsics.checkNotNull(numValueOf);
            imageView.setColorFilter(numValueOf.intValue(), PorterDuff.Mode.SRC_IN);
        }
    }

    public void h8vFiYqL(boolean value) {
        TextView textView = this.mButtonProceed;
        if (textView != null) {
            textView.setEnabled(value);
        }
    }

    @Override // com.paytmbank.walletnew.F0vTb
    public void ixFdeR(String referenceNumber) {
        if (getActivity() != null) {
            FragmentActivity activity = getActivity();
            Boolean boolValueOf = activity != null ? Boolean.valueOf(activity.isFinishing()) : null;
            Intrinsics.checkNotNull(boolValueOf);
            if (boolValueOf.booleanValue() || !isResumed()) {
                return;
            }
            P2bListenerProvider.Companion companion = P2bListenerProvider.INSTANCE;
            companion.getP2bInteractionListener().sendGTMEvents(getContext(), "P2B", "P2B_txn_details_screen", "OTP_triggered", SendMoneyToBankActivity.INSTANCE.getSource(), "", "p2b", companion.getP2bInteractionListener().getStringfromGTM(AddMoneyGTMConstants.AM_VERTICAL_NAME, "wallet"));
            h8vFiYqL(true);
            bPMWP(referenceNumber);
        }
    }

    public void k1LND7E1() {
        if (TextUtils.isEmpty(p497q7.Lx1jI.jQ1un5PA(getActivity())) || !isAdded()) {
            Toast.makeText(getContext(), getString(KOcix7AQ.p2b_mobile_number_not_found), 0).show();
            b();
            return;
        }
        if (this.mSendMoneyToBankHelper != null) {
            double dEszJ2B0a = 0.0d;
            try {
                String str = this.mAmount;
                Intrinsics.checkNotNull(str);
                double d10 = Double.parseDouble(str);
                Double d11 = this.mFixedCommission;
                double dDoubleValue = d11 != null ? d11.doubleValue() : 0.0d;
                Double d12 = this.mFloatCommissionRate;
                dEszJ2B0a = CLofV.eszJ2B0a(d10, CLofV.aXYSYCVY(d10, dDoubleValue, d12 != null ? d12.doubleValue() : 0.0d));
            } catch (Exception unused) {
            }
            try {
                Boolean bool = this.isViaCC;
                if (bool != null) {
                    Intrinsics.checkNotNull(bool);
                    if (!bool.booleanValue()) {
                        P2bListenerProvider.Companion companion = P2bListenerProvider.INSTANCE;
                        String stringfromGTM = companion.getP2bInteractionListener().getStringfromGTM(AddMoneyGTMConstants.AM_VERTICAL_NAME, "wallet");
                        HashMap map = new HashMap();
                        map.put("new_wallet_screen_type", "send_money");
                        Locale locale = Locale.getDefault();
                        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                        String lowerCase = "VERTICAL_NAME".toLowerCase(locale);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        if (stringfromGTM == null) {
                            stringfromGTM = "";
                        }
                        map.put(lowerCase, stringfromGTM);
                        companion.getP2bInteractionListener().sendCustomEventWithMap("new_wallet_bank_proceed_clicked", map, getActivity());
                    }
                }
            } catch (Exception unused2) {
            }
            if (!this.isAddAndPay) {
                wPmIc(dEszJ2B0a);
                return;
            }
            P2BHelper p2BHelper = this.mSendMoneyToBankHelper;
            if (p2BHelper != null) {
                String str2 = this.morderId;
                String str3 = this.mAccountHolderName;
                p2BHelper.sendMoneyOnPaymentSuccess(str2, str3, str3, this.mBankName, this.mIfsc, this.mAccountNumber, p497q7.Lx1jI.jQ1un5PA(getActivity()), Double.toString(dEszJ2B0a), this.mComment, String.valueOf(this.fee), this.mIsPaymentCancelled, true);
            }
        }
    }

    public final void lF33E() {
        CkUmZ9 ckUmZ9A;
        CkUmZ9 ckUmZ9A2;
        ConstraintLayout constraintLayout = this.mdatalayout;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(0);
        }
        o7 o7Var = this.viewModel;
        PxxW8Q1 pxxW8Q1LRish = o7Var != null ? o7Var.lRish() : null;
        this.cjrp2BStatus = pxxW8Q1LRish;
        if (pxxW8Q1LRish == null) {
            return;
        }
        h8vFiYqL(true);
        PxxW8Q1 pxxW8Q1 = this.cjrp2BStatus;
        TYys0Y tYys0YC = (pxxW8Q1 == null || (ckUmZ9A2 = pxxW8Q1.a()) == null) ? null : ckUmZ9A2.c();
        PxxW8Q1 pxxW8Q2 = this.cjrp2BStatus;
        P2BCommissionMetaObject p2BCommissionMetaObjectB = (pxxW8Q2 == null || (ckUmZ9A = pxxW8Q2.a()) == null) ? null : ckUmZ9A.b();
        if (p2BCommissionMetaObjectB != null) {
            this.mNetCommisionValue = p2BCommissionMetaObjectB.getCommissionAmount().doubleValue();
            this.mNetAmountPayble = p2BCommissionMetaObjectB.getTotalPayableAmount().doubleValue();
            this.mFloatCommissionRate = Double.valueOf(tYys0YC != null ? tYys0YC.b() : null);
            this.fee = p2BCommissionMetaObjectB.getCommissionAmount().doubleValue();
        }
        xdu68(true, p2BCommissionMetaObjectB);
    }

    public final void mEx3H() {
        try {
            P2bListenerProvider.Companion companion = P2bListenerProvider.INSTANCE;
            String stringfromGTM = companion.getP2bInteractionListener().getStringfromGTM(AddMoneyGTMConstants.AM_VERTICAL_NAME, "wallet");
            HashMap map = new HashMap();
            map.put("new_wallet_screen_type", "send_money");
            map.put("new_wallet_bank_amount", this.mAmount);
            map.put("new_wallet_bank_ifsc_code", this.mIfsc);
            map.put("new_wallet_bank_name", this.mBankName);
            map.put("new_wallet_bank_transaction_status", "success");
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String lowerCase = "VERTICAL_NAME".toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            map.put(lowerCase, stringfromGTM);
            companion.getP2bInteractionListener().sendCustomEventWithMap("new_wallet_bank_transaction_status", map, getActivity());
        } catch (Exception unused) {
        }
    }

    public final void nZA6mbkU(P2BCommissionMetaObject p2BCommissionMetaObject) {
        if (p2BCommissionMetaObject == null) {
            return;
        }
        final List<FeeDetailsBreakupList> feeDetailsBreakupList = p2BCommissionMetaObject.getFeeDetailsBreakupList();
        Intrinsics.checkNotNullExpressionValue(feeDetailsBreakupList, "getFeeDetailsBreakupList(...)");
        if (getView() != null) {
            View view = getView();
            LinearLayout linearLayout = view != null ? (LinearLayout) view.findViewById(IN53Wicu.slab_layout) : null;
            int size = feeDetailsBreakupList.size();
            y2LsG(feeDetailsBreakupList.size());
            for (int i10 = 0; i10 < size; i10++) {
                final FeeDetailsBreakupList feeDetailsBreakupList2 = feeDetailsBreakupList.get(i10);
                View viewInflate = View.inflate(getContext(), UpCEL.p2b_amount_row, null);
                Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
                View viewFindViewById = viewInflate.findViewById(IN53Wicu.tv_fee_item_label_item);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                TextView textView = (TextView) viewFindViewById;
                View viewFindViewById2 = viewInflate.findViewById(IN53Wicu.iv_info_icon_item);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
                ImageView imageView = (ImageView) viewFindViewById2;
                View viewFindViewById3 = viewInflate.findViewById(IN53Wicu.tv_fee_item);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
                TextView textView2 = (TextView) viewFindViewById3;
                if (i10 != 0 || Intrinsics.areEqual(feeDetailsBreakupList2.getSlabFeePercentage(), 0.0d)) {
                    imageView.setVisibility(8);
                }
                imageView.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.WGMCB1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        ZUn3V.kizXFy(this.njNibPNp, feeDetailsBreakupList2, feeDetailsBreakupList, view2);
                    }
                });
                Double slabFeePercentage = feeDetailsBreakupList2.getSlabFeePercentage();
                Intrinsics.checkNotNullExpressionValue(slabFeePercentage, "getSlabFeePercentage(...)");
                String strIvfTYNl = CLofV.ivfTYNl(slabFeePercentage.doubleValue());
                Intrinsics.checkNotNullExpressionValue(strIvfTYNl, "getInterestDisplayedValue(...)");
                if (size > 1) {
                    textView.setText(getString(KOcix7AQ.p2b_fee_with_interest_slab, feeDetailsBreakupList2.getSlabTxnAmount().toString(), strIvfTYNl));
                } else {
                    textView.setText(getString(KOcix7AQ.p2b_fee_with_interest_new, strIvfTYNl));
                }
                Double slabFeeAmount = feeDetailsBreakupList2.getSlabFeeAmount();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(slabFeeAmount);
                textView2.setText(CLofV.c1pvtY(sb2.toString(), this.mRupeePrefix));
                if (linearLayout != null) {
                    linearLayout.addView(viewInflate);
                }
            }
        }
    }

    public final void oBgel(TextView textView, String value) {
        if (TextUtils.isEmpty(value)) {
            return;
        }
        if (textView != null) {
            textView.setVisibility(0);
        }
        if (textView != null) {
            textView.setText(value);
        }
    }

    public final void oXxpXY(Intent paymentSuccessIntent, String orderId, boolean isCancelled) {
        paymentSuccessIntent.putExtra(DbVfpSJ.sMxPLer, this.mAccountHolderName);
        paymentSuccessIntent.putExtra(DbVfpSJ.eImdmIyv, this.mAmount);
        paymentSuccessIntent.putExtra(DbVfpSJ.c1pvtY, this.mComment);
        paymentSuccessIntent.putExtra(DbVfpSJ.mK94T, this.mAccountNumber);
        paymentSuccessIntent.putExtra(DbVfpSJ.nyeBEo, this.mBankName);
        paymentSuccessIntent.putExtra(DbVfpSJ.wtGiK9b, this.cjrp2BStatus);
        paymentSuccessIntent.putExtra(DbVfpSJ.eTQUrp, this.fee);
        paymentSuccessIntent.putExtra("tran_time", System.currentTimeMillis());
        paymentSuccessIntent.putExtra(DbVfpSJ.zDWsfFRp, this.mFloatCommissionRate);
        String str = DbVfpSJ.eLbhX59K;
        TextView textView = this.mTvNetPayableSummary;
        paymentSuccessIntent.putExtra(str, String.valueOf(textView != null ? textView.getText() : null));
        paymentSuccessIntent.putExtra("is_self", this.isMarkedAsSelf);
        paymentSuccessIntent.putExtra("key_source", SendMoneyToBankActivity.INSTANCE.getSource());
        Boolean bool = this.isViaCC;
        if (bool != null) {
            Intrinsics.checkNotNull(bool);
            if (bool.booleanValue()) {
                paymentSuccessIntent.putExtra(DbVfpSJ.qLLw0g, orderId);
                paymentSuccessIntent.putExtra(DbVfpSJ.q1ORKN, isCancelled);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        String stringExtra;
        CLofV.q1ORKN(getActivity(), new Handler());
        if (requestCode == 104) {
            dxmdhl6(data);
            return;
        }
        if (requestCode == this.ASK_PASSCODE_REQUEST_CODE || requestCode == 1234) {
            P2bListenerProvider.Companion companion = P2bListenerProvider.INSTANCE;
            String stringfromGTM = companion.getP2bInteractionListener().getStringfromGTM(AddMoneyGTMConstants.AM_VERTICAL_NAME, "wallet");
            if (resultCode != -1) {
                companion.getP2bInteractionListener().sendGTMEvents(getContext(), "P2B", "2fa_initiated_dismissed", "", "", "", "p2b", stringfromGTM);
                b();
                return;
            }
            companion.getP2bInteractionListener().sendGTMEvents(getContext(), "P2B", "2fa_initiated_success", "", "", "", "p2b", stringfromGTM);
            P2BHelper p2BHelper = this.mSendMoneyToBankHelper;
            if (p2BHelper != null) {
                if (data == null || (stringExtra = data.getStringExtra("passcode")) == null) {
                    stringExtra = "";
                }
                p2BHelper.handlePasscodeSuccess(stringExtra);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        this.mRupeePrefix = getString(KOcix7AQ.p2b_rupee_prefix);
        if (context instanceof CiTWua) {
            this.listener = (CiTWua) context;
        }
        if (this.mSendMoneyToBankHelper == null) {
            this.mSendMoneyToBankHelper = new P2BHelper();
        }
        P2BHelper p2BHelper = this.mSendMoneyToBankHelper;
        if (p2BHelper != null) {
            p2BHelper.onAttachToFragment(getActivity(), "P2B_TRANSFER", this);
        }
        P2BHelper p2BHelper2 = this.mSendMoneyToBankHelper;
        if (p2BHelper2 != null) {
            p2BHelper2.setShowLoader(false);
        }
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            this.isViaCC = arguments != null ? Boolean.valueOf(arguments.getBoolean(DbVfpSJ.rjljd6i)) : null;
        }
        if (getContext() != null) {
            com.paytmbank.walletnew.p2b.data.source.MY3jR.C1292MY3jR c1292MY3jR = com.paytmbank.walletnew.p2b.data.source.MY3jR.zDWsfFRp;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            com.paytmbank.walletnew.p2b.data.source.MY3jR mY3jREszJ2B0a = c1292MY3jR.eszJ2B0a(contextRequireContext);
            Boolean bool = this.isViaCC;
            boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
            String name = ZUn3V.class.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            this.mPresenter = new FLPyF60W(this, mY3jREszJ2B0a, zBooleanValue, name);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v10) {
        Intrinsics.checkNotNullParameter(v10, "v");
        if (v10.getId() == IN53Wicu.btn_proceed) {
            o7 o7Var = this.viewModel;
            if (o7Var != null) {
                o7Var.ueK9oLv("");
            }
            CheckBox checkBox = this.cbMarkAsSelf;
            if (checkBox != null) {
                Boolean boolValueOf = Boolean.valueOf(checkBox.isChecked());
                Intrinsics.checkNotNull(boolValueOf);
                this.isMarkedAsSelf = boolValueOf.booleanValue();
            }
            pXVfQS(false);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        o7 o7Var;
        super.onCreate(savedInstanceState);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            androidx.lifecycle.KpPYc30.MY3jR.C0606MY3jR c0606MY3jR = androidx.lifecycle.KpPYc30.MY3jR.Companion;
            Application application = activity.getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
            o7Var = (o7) new androidx.lifecycle.KpPYc30(activity, c0606MY3jR.eszJ2B0a(application)).eszJ2B0a(o7.class);
        } else {
            o7Var = null;
        }
        this.viewModel = o7Var;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(UpCEL.p2b_transfer_summary_fragment, container, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        a(viewInflate);
        fNlKEW8();
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        X6H9XP x6h9xp = this.mPresenter;
        if (x6h9xp != null) {
            Intrinsics.checkNotNull(x6h9xp);
            x6h9xp.destroy();
        }
        o7 o7Var = this.viewModel;
        if (o7Var != null) {
            o7Var.ueK9oLv("");
        }
        o7 o7Var2 = this.viewModel;
        if (o7Var2 != null) {
            o7Var2.znIff(Boolean.FALSE);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        P2BHelper p2BHelper = this.mSendMoneyToBankHelper;
        if (p2BHelper != null) {
            p2BHelper.onDetachFromFragment();
        }
    }

    @Override // com.paytmbank.walletnew.p2b.listener.P2bHelperListener
    public void onMoneySent(PBNetworkDataModel sendMoneyObj) {
        mEx3H();
        RiskInformationController.aXYSYCVY().eszJ2B0a();
        if (sendMoneyObj instanceof Ln4GY) {
            Intent intent = new Intent(getContext(), (Class<?>) SendMoneyToBankPostTxnActivity.class);
            intent.putExtra(DbVfpSJ.bsO5Vo, sendMoneyObj);
            oXxpXY(intent, null, false);
            startActivity(intent);
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.finish();
                return;
            }
            return;
        }
        if (sendMoneyObj instanceof M5kWDf) {
            Intent intent2 = new Intent(getContext(), (Class<?>) SendMoneyToBankPostTxnActivity.class);
            intent2.putExtra(DbVfpSJ.bsO5Vo, sendMoneyObj);
            oXxpXY(intent2, null, false);
            startActivity(intent2);
            FragmentActivity activity2 = getActivity();
            if (activity2 != null) {
                activity2.finish();
            }
        }
    }

    @Override // com.paytmbank.walletnew.p2b.listener.P2bHelperListener
    public void onSendMoneyRequestComplete() {
        if (getActivity() != null) {
            FragmentActivity activity = getActivity();
            Boolean boolValueOf = activity != null ? Boolean.valueOf(activity.isFinishing()) : null;
            Intrinsics.checkNotNull(boolValueOf);
            if (boolValueOf.booleanValue()) {
                return;
            }
            b();
            h8vFiYqL(true);
        }
    }

    @Override // com.paytmbank.walletnew.p2b.listener.P2bHelperListener
    public void onSendMoneyRequestStart() {
        if (getActivity() != null) {
            FragmentActivity activity = getActivity();
            Boolean boolValueOf = activity != null ? Boolean.valueOf(activity.isFinishing()) : null;
            Intrinsics.checkNotNull(boolValueOf);
            if (boolValueOf.booleanValue()) {
                return;
            }
            a();
            h8vFiYqL(false);
        }
    }

    @Override // com.paytmbank.walletnew.p2b.listener.P2bHelperListener
    public void onSessionTimeOut() {
        CiTWua ciTWua = this.listener;
        if (ciTWua != null) {
            ciTWua.onSessionTimeOut();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        CLofV.qLLw0g(getActivity());
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        lF33E();
    }

    @Override // com.paytmbank.walletnew.p2b.listener.P2bHelperListener
    public void openPbAuthFlow(boolean isPasscodeExist, String amount, Bundle info) {
        if (getActivity() == null) {
            return;
        }
        P2bListenerProvider.Companion companion = P2bListenerProvider.INSTANCE;
        companion.getP2bInteractionListener().sendGTMEvents(getContext(), "P2B", "2fa_initiated", "", "", "", "p2b", companion.getP2bInteractionListener().getStringfromGTM(AddMoneyGTMConstants.AM_VERTICAL_NAME, "wallet"));
        try {
            try {
                companion.getP2bInteractionListener().startPasscodeVerification(getActivity(), this.ASK_PASSCODE_REQUEST_CODE, isPasscodeExist, amount, info);
            } catch (Exception e10) {
                e = e10;
                Ac.HicDZW.zDWsfFRp(e);
            }
        } catch (Exception e11) {
            e = e11;
        }
    }

    @Override // com.paytmbank.walletnew.p2b.listener.P2bHelperListener
    public void openPbDeviceBindingFlow(Activity context, Bundle info, TwoFADeviceBindingListener deviceBindingListener) {
        if (getActivity() != null) {
            try {
                IP2bInteractionListener p2bInteractionListener = P2bListenerProvider.INSTANCE.getP2bInteractionListener();
                FragmentActivity fragmentActivityRequireActivity = requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                p2bInteractionListener.checkForDeviceBinding(fragmentActivityRequireActivity, info, deviceBindingListener);
            } catch (Exception e10) {
                Ac.HicDZW.zDWsfFRp(e10);
            }
        }
    }

    public final void pXVfQS(boolean isProceedAnyway) {
        Boolean bool;
        P2bListenerProvider.Companion companion = P2bListenerProvider.INSTANCE;
        companion.getP2bInteractionListener().sendGTMEvents(getContext(), "P2B", "P2B_txn_details_screen", "Proceed_clicked", companion.getP2bInteractionListener().getStringfromGTM("p2b_is2faDetailsRequired", "YES"), String.valueOf(this.mAmount), "p2b", companion.getP2bInteractionListener().getStringfromGTM(AddMoneyGTMConstants.AM_VERTICAL_NAME, "wallet"));
        if (isProceedAnyway) {
            this.isMarkedAsSelf = false;
            Boolean bool2 = this.isFromBeneficiaryList;
            if (bool2 != null) {
                Intrinsics.checkNotNull(bool2);
                if (bool2.booleanValue()) {
                    eYV4OT(false, null, false);
                    return;
                }
            }
            o7 o7Var = this.viewModel;
            bPMWP(o7Var != null ? o7Var.vtWRdB6() : null);
            return;
        }
        Boolean bool3 = this.isFromBeneficiaryList;
        if (bool3 != null) {
            Intrinsics.checkNotNull(bool3);
            if (!bool3.booleanValue()) {
                b(this.isMarkedAsSelf);
                return;
            }
        }
        if (this.isMarkedAsSelf && (bool = this.isFromBeneficiaryList) != null) {
            Intrinsics.checkNotNull(bool);
            if (bool.booleanValue()) {
                c(this.isMarkedAsSelf);
                return;
            }
        }
        eYV4OT(false, null, false);
    }

    @Override // com.paytmbank.walletnew.F0vTb
    public void pv6OM(PBNetworkCustomError error) {
        if (getActivity() != null) {
            FragmentActivity activity = getActivity();
            Boolean boolValueOf = activity != null ? Boolean.valueOf(activity.isFinishing()) : null;
            Intrinsics.checkNotNull(boolValueOf);
            if (boolValueOf.booleanValue() || !isResumed()) {
                return;
            }
            b();
            h8vFiYqL(true);
            if (error == null) {
                showErrorDialog(null);
                return;
            }
            String strValueOf = String.valueOf(error.getStatusCode());
            Intrinsics.checkNotNullExpressionValue(strValueOf, "valueOf(...)");
            if (!StringsKt.equals("401", strValueOf, true) && !StringsKt.equals("403", strValueOf, true) && !StringsKt.equals("410", strValueOf, true)) {
                showErrorDialog(error.getAlertMessage());
                return;
            }
            CiTWua ciTWua = this.listener;
            if (ciTWua != null) {
                ciTWua.onSessionTimeOut();
            }
        }
    }

    @Override // com.paytmbank.walletnew.F0vTb
    public void sKXAQ1t(J40qTdSw.RFQ3AA8 error, String referenceNumber) {
        if (getActivity() != null) {
            FragmentActivity activity = getActivity();
            Boolean boolValueOf = activity != null ? Boolean.valueOf(activity.isFinishing()) : null;
            Intrinsics.checkNotNull(boolValueOf);
            if (boolValueOf.booleanValue() || !isResumed()) {
                return;
            }
            eKMa02P(error);
            o7 o7Var = this.viewModel;
            if (o7Var != null) {
                o7Var.ueK9oLv(referenceNumber);
            }
        }
    }

    public final void wPmIc(double netPayableAmount) {
        if (!CLofV.jAM6dcNA(getActivity())) {
            b();
            p497q7.Lx1jI.iu8f9oI(getActivity(), getResources().getString(KOcix7AQ.p2b_no_connection), getResources().getString(KOcix7AQ.p2b_no_internet));
            return;
        }
        Boolean bool = this.isViaCC;
        if (bool != null) {
            Intrinsics.checkNotNull(bool);
            if (bool.booleanValue()) {
                return;
            }
        }
        String str = this.mAccountNumber;
        Intrinsics.checkNotNull(str);
        String strReplace$default = StringsKt.replace$default(StringsKt.replace$default(str, "\\n", "", false, 4, (Object) null), "\\r", "", false, 4, (Object) null);
        RiskInformationController.aXYSYCVY().oZ7qYn(getActivity(), this.mAccountHolderName, null, false, "p2b", null, null);
        P2BHelper p2BHelper = this.mSendMoneyToBankHelper;
        if (p2BHelper != null) {
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            String str2 = this.mAccountHolderName;
            String str3 = this.mBankName;
            String str4 = this.mIfsc;
            String strJQ1un5PA = p497q7.Lx1jI.jQ1un5PA(getActivity());
            String string = Double.toString(netPayableAmount);
            String str5 = this.mComment;
            double d10 = this.mNetCommisionValue;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(d10);
            p2BHelper.sendMoney(fragmentActivityRequireActivity, str2, str2, str3, str4, strReplace$default, strJQ1un5PA, string, str5, sb2.toString(), true);
        }
    }

    @Override // com.paytmbank.walletnew.F0vTb
    public void xAepMXB(PBNetworkCustomError error) {
        if (error != null) {
            String strValueOf = String.valueOf(error.getStatusCode());
            Intrinsics.checkNotNullExpressionValue(strValueOf, "valueOf(...)");
            if (StringsKt.equals("401", strValueOf, true) || StringsKt.equals("403", strValueOf, true) || StringsKt.equals("410", strValueOf, true)) {
                CiTWua ciTWua = this.listener;
                if (ciTWua != null) {
                    ciTWua.onSessionTimeOut();
                }
            } else {
                showErrorDialog(error.getAlertMessage());
            }
        } else {
            showErrorDialog(null);
        }
        h8vFiYqL(true);
    }

    public final void xdu68(boolean value, P2BCommissionMetaObject p2BCommissionMetaObject) {
        if (value) {
            CardView cardView = this.mCvSummary;
            if (cardView != null) {
                cardView.setVisibility(0);
            }
            TextView textView = this.mTvAmountToBeSentSummary;
            if (textView != null) {
                textView.setText(CLofV.c1pvtY(this.mAmount, this.mRupeePrefix));
            }
            TextView textView2 = this.mTvNetPayableSummary;
            if (textView2 != null) {
                double d10 = this.mNetAmountPayble;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(d10);
                textView2.setText(CLofV.c1pvtY(sb2.toString(), this.mRupeePrefix));
            }
            try {
                nZA6mbkU(p2BCommissionMetaObject);
            } catch (NumberFormatException | Exception unused) {
                return;
            }
        } else {
            CardView cardView2 = this.mCvSummary;
            if (cardView2 != null) {
                cardView2.setVisibility(8);
            }
        }
        TextView textView3 = this.mButtonProceed;
        if (textView3 != null) {
            textView3.setOnClickListener(this);
        }
    }

    public final void y2LsG(int slotCount) {
        TextView textView;
        if (this.mNetCommisionValue > 0.0d && (textView = this.mTermsText) != null) {
            textView.setVisibility(0);
        }
        if (slotCount <= 1) {
            return;
        }
        P2bListenerProvider.Companion companion = P2bListenerProvider.INSTANCE;
        boolean booleanFromGtm = companion.getP2bInteractionListener().getBooleanFromGtm(AddMoneyGTMConstants.ENABLE_KNOW_MORE_P2B, false);
        final String stringfromGTM = companion.getP2bInteractionListener().getStringfromGTM(AddMoneyGTMConstants.KNOW_MORE_P2B_LINK, "");
        if (!booleanFromGtm || this.mNetCommisionValue <= 0.0d) {
            return;
        }
        TextView textView2 = this.mSlotText;
        if (textView2 != null) {
            textView2.setText(getString(KOcix7AQ.slab_text, Integer.valueOf(slotCount)));
        }
        RelativeLayout relativeLayout = this.mUserQueryLayout;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(0);
        }
        TextView textView3 = this.mKnowMoreTv;
        if (textView3 != null) {
            textView3.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.XxnYoM8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ZUn3V.yhZm6(this.njNibPNp, stringfromGTM, view);
                }
            });
        }
    }

    public final void b(boolean isMarkedAsSelf) {
        if (CLofV.jAM6dcNA(getContext())) {
            X6H9XP x6h9xp = this.mPresenter;
            Intrinsics.checkNotNull(x6h9xp);
            x6h9xp.zDWsfFRp(this.mAccountNumber, this.mIfsc, this.mAccountHolderName, this.mBankName, isMarkedAsSelf);
            return;
        }
        p497q7.Lx1jI.iu8f9oI(getActivity(), getResources().getString(KOcix7AQ.p2b_no_connection), getResources().getString(KOcix7AQ.p2b_no_internet));
    }

    @Override // com.paytmbank.walletnew.F0vTb
    public void dalcauvV(J40qTdSw addBeneficiary) {
    }

    @Override // com.paytmbank.walletnew.F0vTb
    public void a() {
        RelativeLayout relativeLayout = this.rlLoader;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(0);
        }
        CLofV.mTWLV(this.mProgressView);
        h8vFiYqL(false);
    }

    public final void a(String message, final boolean isToShowTryAgain) {
        if (getContext() == null) {
            return;
        }
        View viewInflate = getLayoutInflater().inflate(UpCEL.p2b_mark_layout_self_statue, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        final BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(requireContext(), G3aFYR0.p2bAppBottomSheetDialogTheme);
        bottomSheetDialog.setContentView(viewInflate);
        Object parent = viewInflate.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
        BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from((View) parent);
        Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "from(...)");
        bottomSheetDialog.setOnDismissListener(new AAnYcst(bottomSheetBehaviorFrom, this));
        bottomSheetBehaviorFrom.setBottomSheetCallback(new RFQ3AA8(bottomSheetDialog, this));
        View viewFindViewById = viewInflate.findViewById(IN53Wicu.tv_failure_msg);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(IN53Wicu.btn_cancel);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(IN53Wicu.btn_proceed);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        TextView textView3 = (TextView) viewFindViewById3;
        if (TextUtils.isEmpty(message)) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
            textView.setText(message);
        }
        if (isToShowTryAgain) {
            textView3.setText(getString(KOcix7AQ.p2b_try_again));
            textView2.setText(getString(KOcix7AQ.p2b_proceed_anyway));
        } else {
            textView3.setText(getString(KOcix7AQ.p2b_proceed_anyway));
            textView2.setText(getString(KOcix7AQ.p2b_cancel));
        }
        textView3.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.FKpFo
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ZUn3V.sxFvHXY(isToShowTryAgain, this, bottomSheetDialog, view);
            }
        });
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.GXDtP
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ZUn3V.cHqesYC(isToShowTryAgain, this, bottomSheetDialog, view);
            }
        });
        bottomSheetBehaviorFrom.setState(3);
        bottomSheetBehaviorFrom.setPeekHeight(p497q7.Lx1jI.leZeY(getActivity()) - CLofV.zDWsfFRp(150.0f, getContext()));
        Window window = bottomSheetDialog.getWindow();
        if (window != null) {
            window.setSoftInputMode(16);
        }
        bottomSheetDialog.show();
        bottomSheetDialog.setOnKeyListener(new LNd998w(bottomSheetDialog));
    }
}
