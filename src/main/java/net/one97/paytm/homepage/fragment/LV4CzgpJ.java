package net.one97.paytm.homepage.fragment;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import net.one97.paytm.design.element.BUkEd;
import net.one97.paytm.design.element.IY86dI;
import net.one97.paytm.design.element.PaytmVoiceSearchConfiguration;
import net.one97.paytm.design.element.RVm1H;
import net.one97.paytm.homepage.customviews.HomeRecyclerView;
import net.one97.paytm.homepage.viewmodel.SFHomeVM;
import net.one97.paytm.landingpage.databinding.FragmentSFHomeWithoutDoodleBinding;
import net.one97.paytm.landingpage.databinding.SfToolBarLytBinding;
import net.one97.paytm.phoenix.provider.zRw.YiyAhAFssd;
import net.one97.paytm.searchv2.customview.HomeFragmentSearchComposeView;
import net.one97.storefront.client.SFRVHybridAdapter;
import net.one97.storefront.common.StringUtils;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Accessibility;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.MetaLayout;
import net.one97.storefront.modal.sfcommon.Properties;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.threading.Task;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFCacheUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFSColorUtils;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.widgets.callback.CustomActionHelper;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 Ë\u00012\u00020\u0001:\u0002Ì\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0015\u0010\fJ\u0017\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001e\u0010\u0003J\u0019\u0010!\u001a\u00020\u00042\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\u0016H\u0002¢\u0006\u0004\b$\u0010\u0019J\u0019\u0010&\u001a\u00020\u00042\b\u0010%\u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0004\b&\u0010\"J\u001f\u0010)\u001a\u00020\u00042\u0006\u0010%\u001a\u00020\u001f2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b+\u0010\fJ\u0017\u0010,\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b,\u0010\fJ\u0017\u0010-\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b-\u0010\fJ\u0017\u0010.\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b.\u0010\fJ/\u00103\u001a\u00020\u00042\u0006\u0010/\u001a\u00020\u00062\u0006\u00100\u001a\u00020\u00062\u0006\u00101\u001a\u00020\u00062\u0006\u00102\u001a\u00020\u0016H\u0002¢\u0006\u0004\b3\u00104J\u0017\u00106\u001a\u00020\u00042\u0006\u00105\u001a\u00020\u000fH\u0002¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u0004H\u0002¢\u0006\u0004\b8\u0010\u0003J\u000f\u00109\u001a\u00020\u0004H\u0002¢\u0006\u0004\b9\u0010\u0003J\u000f\u0010:\u001a\u00020\u0004H\u0002¢\u0006\u0004\b:\u0010\u0003J\u0019\u0010=\u001a\u00020\u00042\b\u0010<\u001a\u0004\u0018\u00010;H\u0002¢\u0006\u0004\b=\u0010>J\u0017\u0010@\u001a\u00020\u00042\u0006\u0010?\u001a\u00020;H\u0002¢\u0006\u0004\b@\u0010>J\u001f\u0010C\u001a\u00020\u00042\u0006\u0010B\u001a\u00020A2\u0006\u0010?\u001a\u00020;H\u0002¢\u0006\u0004\bC\u0010DJ\u0017\u0010E\u001a\u00020\u00042\u0006\u0010B\u001a\u00020AH\u0002¢\u0006\u0004\bE\u0010FJ\u0017\u0010G\u001a\u00020\u00042\u0006\u0010B\u001a\u00020AH\u0002¢\u0006\u0004\bG\u0010FJ'\u0010J\u001a\u00020\u00042\u0006\u0010H\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010I\u001a\u00020\u0016H\u0003¢\u0006\u0004\bJ\u0010KJ\u000f\u0010L\u001a\u00020\u0004H\u0002¢\u0006\u0004\bL\u0010\u0003J'\u0010O\u001a\u00020\u00042\u000e\u0010N\u001a\n\u0012\u0004\u0012\u00020;\u0018\u00010M2\u0006\u0010\u001b\u001a\u00020\u0006H\u0002¢\u0006\u0004\bO\u0010PJ\u001d\u0010Q\u001a\u00020\u00042\f\u0010N\u001a\b\u0012\u0004\u0012\u00020;0MH\u0002¢\u0006\u0004\bQ\u0010RJ!\u0010X\u001a\u00020W2\u0006\u0010T\u001a\u00020S2\b\u0010V\u001a\u0004\u0018\u00010UH\u0016¢\u0006\u0004\bX\u0010YJ1\u0010^\u001a\u00020]2\u0006\u0010Z\u001a\u00020S2\u0006\u0010[\u001a\u00020\u00112\b\u0010V\u001a\u0004\u0018\u00010U2\u0006\u0010\\\u001a\u00020\u0016H\u0004¢\u0006\u0004\b^\u0010_J\u000f\u0010`\u001a\u00020\u0004H\u0016¢\u0006\u0004\b`\u0010\u0003J\u000f\u0010a\u001a\u00020\u0004H\u0016¢\u0006\u0004\ba\u0010\u0003J\u000f\u0010b\u001a\u00020\u0016H\u0016¢\u0006\u0004\bb\u0010cJ\u000f\u0010e\u001a\u00020dH\u0016¢\u0006\u0004\be\u0010fJ\u000f\u0010h\u001a\u00020gH\u0016¢\u0006\u0004\bh\u0010iJ\u000f\u0010j\u001a\u00020\u001aH\u0016¢\u0006\u0004\bj\u0010kJ\u0011\u0010l\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\bl\u0010\bJ\u0017\u0010o\u001a\u00020\u00042\u0006\u0010n\u001a\u00020mH\u0016¢\u0006\u0004\bo\u0010pJ\u0017\u0010s\u001a\u00020\u00042\u0006\u0010r\u001a\u00020qH\u0016¢\u0006\u0004\bs\u0010tJ\u0017\u0010w\u001a\u00020\u00042\u0006\u0010v\u001a\u00020uH\u0016¢\u0006\u0004\bw\u0010xJ\u0011\u0010y\u001a\u0004\u0018\u00010dH\u0016¢\u0006\u0004\by\u0010fJ\u0011\u0010z\u001a\u0004\u0018\u00010dH\u0016¢\u0006\u0004\bz\u0010fJ\u000f\u0010{\u001a\u00020\u0006H\u0016¢\u0006\u0004\b{\u0010\bJ\u000f\u0010}\u001a\u00020|H\u0016¢\u0006\u0004\b}\u0010~J\u0012\u0010\u0080\u0001\u001a\u00020\u007fH\u0016¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u0011\u0010\u0082\u0001\u001a\u00020\u0006H\u0016¢\u0006\u0005\b\u0082\u0001\u0010\bJ\u0012\u0010\u0083\u0001\u001a\u00020;H\u0016¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J\u001a\u0010\u0085\u0001\u001a\u00020\u00042\u0006\u0010(\u001a\u00020WH\u0016¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J\u0012\u0010\u0087\u0001\u001a\u00020\u0011H\u0016¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J\u0019\u0010\u0089\u0001\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0005\b\u0089\u0001\u0010\fJ\u0017\u0010\u008a\u0001\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t¢\u0006\u0005\b\u008a\u0001\u0010\fJ\u0011\u0010\u008c\u0001\u001a\u00030\u008b\u0001¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001J\u0017\u0010\u008e\u0001\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t¢\u0006\u0005\b\u008e\u0001\u0010\fJ\u0017\u0010\u008f\u0001\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t¢\u0006\u0005\b\u008f\u0001\u0010\fJ7\u0010\u0095\u0001\u001a\u00020\u00042\u0007\u0010\u0090\u0001\u001a\u00020\u00112\t\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0093\u0001\u001a\u00030\u0092\u00012\u0007\u0010\u0094\u0001\u001a\u00020\u0011¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001J\u0011\u0010\u0097\u0001\u001a\u00020\u0006H\u0016¢\u0006\u0005\b\u0097\u0001\u0010\bJ\u0012\u0010\u0098\u0001\u001a\u00020\u0011H\u0016¢\u0006\u0006\b\u0098\u0001\u0010\u0088\u0001J\u0014\u0010\u0099\u0001\u001a\u0004\u0018\u00010UH\u0016¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001J(\u0010\u009d\u0001\u001a\u00020\u00042\t\u0010\u009b\u0001\u001a\u0004\u0018\u00010;2\t\u0010\u009c\u0001\u001a\u0004\u0018\u00010;H\u0016¢\u0006\u0006\b\u009d\u0001\u0010\u009e\u0001J'\u0010 \u0001\u001a\u00020\u00042\t\u0010\u009f\u0001\u001a\u0004\u0018\u00010;2\b\u0010I\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0006\b \u0001\u0010¡\u0001J\u0011\u0010¢\u0001\u001a\u00020\u0004H\u0016¢\u0006\u0005\b¢\u0001\u0010\u0003J\u001b\u0010¤\u0001\u001a\u00020\u00042\u0007\u0010£\u0001\u001a\u00020\u0011H\u0016¢\u0006\u0006\b¤\u0001\u0010¥\u0001J\u0011\u0010¦\u0001\u001a\u00020\u0004H\u0016¢\u0006\u0005\b¦\u0001\u0010\u0003R\u001f\u0010ª\u0001\u001a\u00020;8\u0006X\u0086D¢\u0006\u0010\n\u0006\b§\u0001\u0010¨\u0001\u001a\u0006\b©\u0001\u0010\u0084\u0001R\u0019\u0010\u00ad\u0001\u001a\u00020]8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b«\u0001\u0010¬\u0001R!\u0010°\u0001\u001a\n\u0012\u0004\u0012\u00020;\u0018\u00010M8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b®\u0001\u0010¯\u0001R\u001c\u0010´\u0001\u001a\u0005\u0018\u00010±\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b²\u0001\u0010³\u0001R\u0019\u0010·\u0001\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bµ\u0001\u0010¶\u0001R\u001b\u0010¹\u0001\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¸\u0001\u0010¨\u0001R\u001b\u0010»\u0001\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bº\u0001\u0010¨\u0001R\u001b\u0010½\u0001\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¼\u0001\u0010¨\u0001R\u0019\u0010À\u0001\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¾\u0001\u0010¿\u0001RC\u0010Æ\u0001\u001a.\u0012\u0004\u0012\u00020;\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020;0Â\u00010Á\u0001j\u0016\u0012\u0004\u0012\u00020;\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020;0Â\u0001`Ã\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÄ\u0001\u0010Å\u0001R)\u0010Ê\u0001\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÇ\u0001\u0010¿\u0001\u001a\u0006\bÈ\u0001\u0010\u0088\u0001\"\u0006\bÉ\u0001\u0010¥\u0001¨\u0006Í\u0001"}, d2 = {"Lnet/one97/paytm/homepage/fragment/LV4CzgpJ;", "Lnet/one97/paytm/homepage/fragment/SFHomeFragment;", "<init>", "()V", "", "nOI7fwKu", "Landroid/view/View;", "cCskHr", "()Landroid/view/View;", "LNd/AAnYcst;", "homeHeaderStatus", "qDCNjkJ", "(LNd/AAnYcst;)V", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "gaListener", "Lnet/one97/storefront/modal/sfcommon/Item;", TooltipItemAddressModel.TYPE_ITEM, "", "position", "rYNpbJ", "(Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/modal/sfcommon/Item;I)V", "zwL9Fxol", "", "showSearchHeader", "wYeeGE", "(Z)V", "Lnet/one97/paytm/landingpage/databinding/SfToolBarLytBinding;", "toolbar", "h4cIzD", "(Lnet/one97/paytm/landingpage/databinding/SfToolBarLytBinding;)Landroid/view/View;", "xzF9ps", "Lnet/one97/paytm/searchv2/customview/HomeFragmentSearchComposeView;", "searchHeader", "yfbtP4sn", "(Lnet/one97/paytm/searchv2/customview/HomeFragmentSearchComposeView;)V", p497q7.SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON, "f0T5LFUR", "searchComposeView", "mJBedtH", "Lnet/one97/storefront/modal/sfcommon/View;", SFConstants.VIEW, "sok4x7sr", "(Lnet/one97/paytm/searchv2/customview/HomeFragmentSearchComposeView;Lnet/one97/storefront/modal/sfcommon/View;)V", "k2DqOkZ", "txqA9ZTR", "aNPWkna", "qrY1AA", "searchIcon", "updateIconHome", "llHeaderPill", "isHeaderPillShown", "kXjdq", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;Z)V", "goldCoinItem", "wrHAsM", "(Lnet/one97/storefront/modal/sfcommon/Item;)V", "hhdRaKQ", "uP9bqA", "aecFh", "", "festiveLottieUrl", "lb5j0J", "(Ljava/lang/String;)V", "url", "yMVQOf", "Lcom/airbnb/lottie/LottieAnimationView;", "lottie", "ivaHUWn", "(Lcom/airbnb/lottie/LottieAnimationView;Ljava/lang/String;)V", "dXn2Y", "(Lcom/airbnb/lottie/LottieAnimationView;)V", "lLgL3XS", "headerStatus", "isLightTheme", "h0HAf", "(LNd/AAnYcst;Landroid/view/View;Z)V", "x9HKE", "", "gradientColors", "mbuuN", "([Ljava/lang/String;Landroid/view/View;)V", "fXes1Jl", "([Ljava/lang/String;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroidx/databinding/VI3TfJlk;", "q5Y9H", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Landroidx/databinding/VI3TfJlk;", "layoutInflater", "layoutId", "attachToRoot", "Lnet/one97/paytm/landingpage/databinding/FragmentSFHomeWithoutDoodleBinding;", "g8EgkExf", "(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;Z)Lnet/one97/paytm/landingpage/databinding/FragmentSFHomeWithoutDoodleBinding;", "vxfwH", "qkdRjZYW", "yNamUCt", "()Z", "Landroid/widget/LinearLayout;", "getScrollIndicatorContainer", "()Landroid/widget/LinearLayout;", "Landroidx/recyclerview/widget/RecyclerView;", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "zYSqZs0r", "()Lnet/one97/paytm/landingpage/databinding/SfToolBarLytBinding;", "eQJA4mG", "Landroidx/lifecycle/RkdvoZ;", "viewLifecycleOwner", "g4wJm", "(Landroidx/lifecycle/RkdvoZ;)V", "Lnet/one97/paytm/homepage/viewmodel/SFHomeVM;", "viewModel", "fwqBfA", "(Lnet/one97/paytm/homepage/viewmodel/SFHomeVM;)V", "LLd/AAnYcst;", "listener", "bAWPvA", "(LLd/AAnYcst;)V", "gkH7cc5", "eHSR2Y6h", "v0f69u99", "Landroid/widget/TextView;", "hRM5qm3", "()Landroid/widget/TextView;", "Landroidx/databinding/Gyx10a;", "uGqEAGg", "()Landroidx/databinding/Gyx10a;", "odvXYK9", "ilErYR", "()Ljava/lang/String;", "aZjgV67", "(Landroidx/databinding/VI3TfJlk;)V", "getLayoutId", "()I", "rqdlQdup", "rZCVM1", "Lnet/one97/paytm/design/element/RVm1H;", "ugsgC7VP", "()Lnet/one97/paytm/design/element/RVm1H;", "cwiN8", "g0OIq", "fallbackIcon", "headerIconItem", "Landroidx/appcompat/widget/AppCompatImageView;", "imageView", "iconIndex", "rgYE3AU", "(ILnet/one97/storefront/modal/sfcommon/Item;Landroidx/appcompat/widget/AppCompatImageView;I)V", "ds7V5l", "jx8RG", "yxYvjLW", "()Landroid/view/ViewGroup;", "viewTag", "itemTag", "refreshWidgetLocally", "(Ljava/lang/String;Ljava/lang/String;)V", "sfUiType", "bRXGY6SL", "(Ljava/lang/String;Ljava/lang/Boolean;)V", "zq6V6ss", "scrollY", "lZ5kd", "(I)V", "onDestroy", "pJRO5", "Ljava/lang/String;", "getTAG_WITHOUT_DOODLE", "TAG_WITHOUT_DOODLE", "t6vEnjR", "Lnet/one97/paytm/landingpage/databinding/FragmentSFHomeWithoutDoodleBinding;", "viewBinding", "gCEutX", "[Ljava/lang/String;", "headerColor", "Lnet/one97/paytm/homepage/helper/AAnYcst;", "fuOP47Cb", "Lnet/one97/paytm/homepage/helper/AAnYcst;", "collapsibleHeaderController", "rpQQ1bZ", "Z", "headerRightIconsRenderedFromCache", "j22Ow9vN", "activeFestiveLottieUrl", "e6J7pX", "festiveLottieLoadInFlightUrl", "n9X1Hwmn", "lastRequestedFestiveLottieUrl", "fUgw8K", "I", "festiveLottieLoadGeneration", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "vuQglJb", "Ljava/util/HashMap;", "pendingRefreshOperations", "iSYsk6K", "getTotalScrollY", "setTotalScrollY", "totalScrollY", "p6iT88D", "MY3jR", "home_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LV4CzgpJ extends SFHomeFragment {

    /* JADX INFO: renamed from: p6iT88D, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int wF4dOnYr = 8;

    /* JADX INFO: renamed from: e6J7pX, reason: from kotlin metadata */
    public String festiveLottieLoadInFlightUrl;

    /* JADX INFO: renamed from: fUgw8K, reason: from kotlin metadata */
    public int festiveLottieLoadGeneration;

    /* JADX INFO: renamed from: fuOP47Cb, reason: from kotlin metadata */
    public net.one97.paytm.homepage.helper.AAnYcst collapsibleHeaderController;

    /* JADX INFO: renamed from: gCEutX, reason: from kotlin metadata */
    public String[] headerColor;

    /* JADX INFO: renamed from: iSYsk6K, reason: from kotlin metadata */
    public int totalScrollY;

    /* JADX INFO: renamed from: j22Ow9vN, reason: from kotlin metadata */
    public String activeFestiveLottieUrl;

    /* JADX INFO: renamed from: n9X1Hwmn, reason: from kotlin metadata */
    public String lastRequestedFestiveLottieUrl;

    /* JADX INFO: renamed from: rpQQ1bZ, reason: from kotlin metadata */
    public boolean headerRightIconsRenderedFromCache;

    /* JADX INFO: renamed from: t6vEnjR, reason: from kotlin metadata */
    public FragmentSFHomeWithoutDoodleBinding viewBinding;

    /* JADX INFO: renamed from: pJRO5, reason: from kotlin metadata */
    public final String TAG_WITHOUT_DOODLE = "SFHomeWithoutDoodleFragment";

    /* JADX INFO: renamed from: vuQglJb, reason: from kotlin metadata */
    public final HashMap pendingRefreshOperations = new HashMap();

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class LNd998w implements View.OnAttachStateChangeListener {
        public final /* synthetic */ String gmzPK;
        public final /* synthetic */ LottieAnimationView njNibPNp;
        public final /* synthetic */ LV4CzgpJ vo5p9AUA;
        public final /* synthetic */ Runnable zYD7SXW6;

        public LNd998w(LottieAnimationView lottieAnimationView, LV4CzgpJ lV4CzgpJ, String str, Runnable runnable) {
            this.njNibPNp = lottieAnimationView;
            this.vo5p9AUA = lV4CzgpJ;
            this.gmzPK = str;
            this.zYD7SXW6 = runnable;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View v10) {
            Intrinsics.checkNotNullParameter(v10, "v");
            this.njNibPNp.removeOnAttachStateChangeListener(this);
            if (Intrinsics.areEqual(this.vo5p9AUA.lastRequestedFestiveLottieUrl, this.gmzPK)) {
                this.njNibPNp.post(this.zYD7SXW6);
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View v10) {
            Intrinsics.checkNotNullParameter(v10, "v");
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.homepage.fragment.LV4CzgpJ$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean eszJ2B0a(String url, String str, boolean z10, String str2) {
            Intrinsics.checkNotNullParameter(url, "url");
            if (!Intrinsics.areEqual(str, url)) {
                return true;
            }
            if (Intrinsics.areEqual(str2, url)) {
                return false;
            }
            return !z10;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class N1vNRFSd implements B7.RFQ3AA8 {
        public final /* synthetic */ AppCompatImageView aXYSYCVY;
        public final /* synthetic */ Item dUI84;
        public final /* synthetic */ String eLbhX59K;
        public final /* synthetic */ int eszJ2B0a;
        public final /* synthetic */ int ivfTYNl;
        public final /* synthetic */ LV4CzgpJ osx7Pl0E;
        public final /* synthetic */ Ref.BooleanRef zDWsfFRp;

        public N1vNRFSd(int i10, AppCompatImageView appCompatImageView, String str, Ref.BooleanRef booleanRef, int i11, LV4CzgpJ lV4CzgpJ, Item item) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = appCompatImageView;
            this.eLbhX59K = str;
            this.zDWsfFRp = booleanRef;
            this.ivfTYNl = i11;
            this.osx7Pl0E = lV4CzgpJ;
            this.dUI84 = item;
        }

        public static final void eLbhX59K(int i10, Item item, LV4CzgpJ lV4CzgpJ, View view) {
            if (i10 == 0) {
                if (StringsKt.equals("PAYTM_GOLD_COINS", item != null ? item.getTag() : null, true)) {
                    p740yc.RFQ3AA8.aXYSYCVY().checkDeepLinking(lV4CzgpJ.getContext(), item != null ? item.getUrl() : null);
                    RecyclerView.GU39Hcg adapter = lV4CzgpJ.getRecyclerView().getAdapter();
                    Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type net.one97.storefront.client.SFRVHybridAdapter<@[FlexibleNullability] androidx.recyclerview.widget.RecyclerView.ViewHolder?>");
                    IGAHandlerListener gaListener = ((SFRVHybridAdapter) adapter).getGaListener();
                    if (gaListener != null) {
                        gaListener.onItemClick(Wl27nX2.eszJ2B0a(item), i10);
                    }
                } else {
                    lV4CzgpJ.uP9bqA();
                }
            } else if (i10 == 1) {
                lV4CzgpJ.hhdRaKQ();
            }
            lV4CzgpJ.v7YrX3();
        }

        public static final void ivfTYNl(int i10, LV4CzgpJ lV4CzgpJ, Item item, View view) {
            p740yc.RFQ3AA8.aXYSYCVY().checkDeepLinking(lV4CzgpJ.getContext(), item != null ? item.getUrl() : null);
            item.getStateMap().put(SFConstants.SHOULD_FIRE_CACHE_IMPRESSION, Boolean.TRUE);
            RecyclerView.GU39Hcg adapter = lV4CzgpJ.getRecyclerView().getAdapter();
            Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type net.one97.storefront.client.SFRVHybridAdapter<@[FlexibleNullability] androidx.recyclerview.widget.RecyclerView.ViewHolder?>");
            IGAHandlerListener gaListener = ((SFRVHybridAdapter) adapter).getGaListener();
            if (gaListener != null) {
                gaListener.onItemClick(Wl27nX2.eszJ2B0a(item), i10);
            }
            lV4CzgpJ.v7YrX3();
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
            if (Intrinsics.areEqual(this.aXYSYCVY.getTag(), this.eLbhX59K)) {
                this.zDWsfFRp.element = false;
                this.aXYSYCVY.setImageResource(this.ivfTYNl);
                this.aXYSYCVY.setVisibility(0);
                if (!this.osx7Pl0E.isCacheResponse()) {
                    net.one97.paytm.utils.VaiTyLF.MY3jR.aXYSYCVY(net.one97.paytm.utils.VaiTyLF.eszJ2B0a, this.osx7Pl0E.getContext(), "header_icon_impression", "/", "image_load_failed", "/", "", null, null, this.dUI84.getItemType(), null, null, 1728, null);
                }
                AppCompatImageView appCompatImageView = this.aXYSYCVY;
                final int i10 = this.eszJ2B0a;
                final Item item = this.dUI84;
                final LV4CzgpJ lV4CzgpJ = this.osx7Pl0E;
                appCompatImageView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.homepage.fragment.PxxW8Q1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        LV4CzgpJ.N1vNRFSd.eLbhX59K(i10, item, lV4CzgpJ, view);
                    }
                });
            }
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Drawable drawable, B7.LNd998w lNd998w) {
            if (Intrinsics.areEqual(this.aXYSYCVY.getTag(), this.eLbhX59K)) {
                this.aXYSYCVY.setImageDrawable(drawable);
                this.zDWsfFRp.element = true;
                if (drawable instanceof ufnph8.RFQ3AA8) {
                    ufnph8.RFQ3AA8 rfq3aa8 = (ufnph8.RFQ3AA8) drawable;
                    rfq3aa8.uYRSwDm(1);
                    rfq3aa8.stop();
                    rfq3aa8.yxejkub();
                } else if (drawable instanceof ffhdx.Lx1jI) {
                    ffhdx.Lx1jI lx1jI = (ffhdx.Lx1jI) drawable;
                    if (SFUtils.INSTANCE.isGif(lx1jI)) {
                        lx1jI.yxejkub(1);
                        lx1jI.stop();
                        lx1jI.mTWLV();
                    }
                }
                this.aXYSYCVY.setVisibility(0);
                this.aXYSYCVY.setContentDescription(this.dUI84.getDescription());
                this.dUI84.getItemType();
                this.dUI84.isCacheResponse();
                RecyclerView.GU39Hcg adapter = this.osx7Pl0E.getRecyclerView().getAdapter();
                Intrinsics.checkNotNull(adapter, YiyAhAFssd.BdfId);
                IGAHandlerListener gaListener = ((SFRVHybridAdapter) adapter).getGaListener();
                if (gaListener != null) {
                    gaListener.fireImpression(Wl27nX2.eszJ2B0a(this.dUI84), this.eszJ2B0a);
                }
                AppCompatImageView appCompatImageView = this.aXYSYCVY;
                final int i10 = this.eszJ2B0a;
                final LV4CzgpJ lV4CzgpJ = this.osx7Pl0E;
                final Item item = this.dUI84;
                appCompatImageView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.homepage.fragment.GAJbYy
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        LV4CzgpJ.N1vNRFSd.ivfTYNl(i10, lV4CzgpJ, item, view);
                    }
                });
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class RFQ3AA8 implements androidx.lifecycle.RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public RFQ3AA8(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.njNibPNp = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof androidx.lifecycle.RNKsLmd) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return this.njNibPNp;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.RNKsLmd
        public final /* synthetic */ void onChanged(Object obj) {
            this.njNibPNp.invoke(obj);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class XbU7b implements Function0 {
        public final /* synthetic */ Item njNibPNp;
        public final /* synthetic */ LV4CzgpJ vo5p9AUA;

        public XbU7b(Item item, LV4CzgpJ lV4CzgpJ) {
            this.njNibPNp = item;
            this.vo5p9AUA = lV4CzgpJ;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public Boolean invoke() {
            LogUtils.d("VOICE_SEARCH", "Voice search Click called " + this.njNibPNp.getMUrl() + " " + this.njNibPNp.getmId() + " " + this.njNibPNp.isCacheResponse());
            boolean z10 = false;
            if (!TextUtils.isEmpty(this.njNibPNp.getMUrl()) && !StringsKt.equals$default("javascript://", this.njNibPNp.getMUrl(), false, 2, null)) {
                z10 = true;
            }
            SFHomeVM sFHomeVMGwhB7FAW = this.vo5p9AUA.gwhB7FAW();
            FragmentActivity activity = this.vo5p9AUA.getActivity();
            Item item = this.njNibPNp;
            sFHomeVMGwhB7FAW.yTRok27e(activity, item, item.getMUrl(), z10);
            return Boolean.valueOf(z10);
        }
    }

    public static final void bfpHpoJ8(int i10, Item item, LV4CzgpJ lV4CzgpJ, View view) {
        if (i10 == 0) {
            if (StringsKt.equals("PAYTM_GOLD_COINS", item != null ? item.getTag() : null, true)) {
                p740yc.RFQ3AA8.aXYSYCVY().checkDeepLinking(lV4CzgpJ.getContext(), item != null ? item.getUrl() : null);
                RecyclerView.GU39Hcg adapter = lV4CzgpJ.getRecyclerView().getAdapter();
                Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type net.one97.storefront.client.SFRVHybridAdapter<@[FlexibleNullability] androidx.recyclerview.widget.RecyclerView.ViewHolder?>");
                IGAHandlerListener gaListener = ((SFRVHybridAdapter) adapter).getGaListener();
                if (gaListener != null) {
                    gaListener.onItemClick(Wl27nX2.eszJ2B0a(item), i10);
                }
            } else {
                lV4CzgpJ.uP9bqA();
            }
        } else if (i10 == 1) {
            lV4CzgpJ.hhdRaKQ();
        }
        lV4CzgpJ.v7YrX3();
    }

    public static final void h4ken(int i10, LV4CzgpJ lV4CzgpJ, Throwable th2) {
        if (i10 != lV4CzgpJ.festiveLottieLoadGeneration) {
            return;
        }
        FragmentSFHomeWithoutDoodleBinding fragmentSFHomeWithoutDoodleBinding = null;
        lV4CzgpJ.festiveLottieLoadInFlightUrl = null;
        FragmentSFHomeWithoutDoodleBinding fragmentSFHomeWithoutDoodleBinding2 = lV4CzgpJ.viewBinding;
        if (fragmentSFHomeWithoutDoodleBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        } else {
            fragmentSFHomeWithoutDoodleBinding = fragmentSFHomeWithoutDoodleBinding2;
        }
        LottieAnimationView lottieAnimationView = fragmentSFHomeWithoutDoodleBinding.homelottie;
        if (lottieAnimationView != null) {
            lV4CzgpJ.lLgL3XS(lottieAnimationView);
        }
        th2.getMessage();
    }

    public static final void isNjW(LV4CzgpJ lV4CzgpJ, int i10, String str, com.airbnb.lottie.HicDZW hicDZW) {
        if (lV4CzgpJ.isAdded() && i10 == lV4CzgpJ.festiveLottieLoadGeneration && Intrinsics.areEqual(lV4CzgpJ.lastRequestedFestiveLottieUrl, str)) {
            FragmentSFHomeWithoutDoodleBinding fragmentSFHomeWithoutDoodleBinding = lV4CzgpJ.viewBinding;
            if (fragmentSFHomeWithoutDoodleBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                fragmentSFHomeWithoutDoodleBinding = null;
            }
            LottieAnimationView lottieAnimationView = fragmentSFHomeWithoutDoodleBinding.homelottie;
            if (lottieAnimationView == null) {
                return;
            }
            lV4CzgpJ.festiveLottieLoadInFlightUrl = null;
            lottieAnimationView.setComposition(hicDZW);
            lottieAnimationView.setTag(str);
            lV4CzgpJ.dXn2Y(lottieAnimationView);
        }
    }

    public static final void kdI4ea(LV4CzgpJ lV4CzgpJ, Nd.AAnYcst aAnYcst) {
        IGAHandlerListener gaListener;
        RecyclerView.GU39Hcg adapter = lV4CzgpJ.getRecyclerView().getAdapter();
        SFRVHybridAdapter sFRVHybridAdapter = adapter instanceof SFRVHybridAdapter ? (SFRVHybridAdapter) adapter : null;
        if (sFRVHybridAdapter == null || (gaListener = sFRVHybridAdapter.getGaListener()) == null) {
            return;
        }
        Item itemAXYSYCVY = aAnYcst.aXYSYCVY();
        if (itemAXYSYCVY == null) {
            itemAXYSYCVY = aAnYcst.eszJ2B0a();
        }
        lV4CzgpJ.rYNpbJ(gaListener, itemAXYSYCVY, 0);
        if (aAnYcst.uYRSwDm() == null) {
            if (Intrinsics.areEqual(aAnYcst.mTWLV(), Boolean.TRUE)) {
                return;
            }
            lV4CzgpJ.rYNpbJ(gaListener, aAnYcst.yxejkub(), 1);
            return;
        }
        lV4CzgpJ.rYNpbJ(gaListener, aAnYcst.uYRSwDm(), aAnYcst.uTIfLNK0());
        Item itemYxejkub = aAnYcst.yxejkub();
        String str = itemYxejkub != null ? itemYxejkub.getmImageUrl() : null;
        if (str == null || str.length() == 0) {
            return;
        }
        lV4CzgpJ.rYNpbJ(gaListener, aAnYcst.yxejkub(), 1);
    }

    public static final Unit m7v1O(HomeFragmentSearchComposeView homeFragmentSearchComposeView, float f10) {
        if (homeFragmentSearchComposeView != null) {
            homeFragmentSearchComposeView.uTIfLNK0(f10);
        }
        return Unit.INSTANCE;
    }

    public static final Unit mdS92mg(HomeFragmentSearchComposeView homeFragmentSearchComposeView, LV4CzgpJ lV4CzgpJ, net.one97.storefront.modal.sfcommon.View view) {
        if (homeFragmentSearchComposeView != null) {
            Intrinsics.checkNotNull(view);
            lV4CzgpJ.sok4x7sr(homeFragmentSearchComposeView, view);
        }
        return Unit.INSTANCE;
    }

    public static final void pjRHx6z(LV4CzgpJ lV4CzgpJ, Item item) {
        lV4CzgpJ.wrHAsM(item);
    }

    public static final Unit rqyBw(HomeFragmentSearchComposeView homeFragmentSearchComposeView, LV4CzgpJ lV4CzgpJ, net.one97.paytm.searchv2.voicesearch.LNd998w lNd998w) {
        String accessibilityLabel;
        if (Intrinsics.areEqual(lNd998w, net.one97.paytm.searchv2.voicesearch.LNd998w.MY3jR.eszJ2B0a)) {
            LogUtils.d("VOICE_SEARCH", "Voice search Disabled in observer ");
            if (homeFragmentSearchComposeView != null) {
                homeFragmentSearchComposeView.setVoiceSearchEnabled(false);
            }
        } else {
            if (!(lNd998w instanceof net.one97.paytm.searchv2.voicesearch.LNd998w.AAnYcst)) {
                throw new NoWhenBranchMatchedException();
            }
            LogUtils.d("VOICE_SEARCH", "Voice search Enabled in observer ");
            net.one97.paytm.searchv2.voicesearch.LNd998w.AAnYcst aAnYcst = (net.one97.paytm.searchv2.voicesearch.LNd998w.AAnYcst) lNd998w;
            Item itemEszJ2B0a = aAnYcst.eszJ2B0a();
            String strELbhX59K = aAnYcst.eLbhX59K();
            String str = "";
            if (strELbhX59K == null) {
                strELbhX59K = "";
            }
            PaytmVoiceSearchConfiguration paytmVoiceSearchConfiguration = new PaytmVoiceSearchConfiguration(strELbhX59K, null, null, null, null, null, null, 0, 254, null);
            String strAXYSYCVY = aAnYcst.aXYSYCVY();
            if (strAXYSYCVY == null) {
                strAXYSYCVY = "";
            }
            String strZDWsfFRp = aAnYcst.zDWsfFRp();
            if (strZDWsfFRp == null) {
                strZDWsfFRp = "";
            }
            IY86dI iY86dI = new IY86dI(paytmVoiceSearchConfiguration, strAXYSYCVY, strZDWsfFRp);
            iY86dI.zDWsfFRp(lV4CzgpJ.ugsgC7VP());
            if (homeFragmentSearchComposeView != null) {
                homeFragmentSearchComposeView.setVoiceSearchEnabled(true);
            }
            if (homeFragmentSearchComposeView != null) {
                homeFragmentSearchComposeView.setPaytmVoiceSearch(iY86dI);
            }
            if (homeFragmentSearchComposeView != null) {
                homeFragmentSearchComposeView.setMicClickListener(new XbU7b(itemEszJ2B0a, lV4CzgpJ));
            }
            if (StringUtils.isEmpty(aAnYcst.eszJ2B0a().getmImageUrl())) {
                if (homeFragmentSearchComposeView != null) {
                    homeFragmentSearchComposeView.setMicIconConfig(null);
                }
            } else if (homeFragmentSearchComposeView != null) {
                String str2 = aAnYcst.eszJ2B0a().getmImageUrl();
                Accessibility accessibility = aAnYcst.eszJ2B0a().getAccessibility();
                if (accessibility != null && (accessibilityLabel = accessibility.getAccessibilityLabel()) != null) {
                    str = accessibilityLabel;
                }
                homeFragmentSearchComposeView.setMicIconConfig(new p046bd.MY3jR.C0760MY3jR(str2, str).aXYSYCVY(p229he.XbU7b.mic).eLbhX59K(true).eszJ2B0a());
            }
        }
        return Unit.INSTANCE;
    }

    public static final void rtRdDa(LV4CzgpJ lV4CzgpJ, ConstraintLayout constraintLayout) {
        int height;
        if (lV4CzgpJ.yNamUCt() && (height = constraintLayout.getHeight()) > 0) {
            FragmentSFHomeWithoutDoodleBinding fragmentSFHomeWithoutDoodleBinding = lV4CzgpJ.viewBinding;
            FragmentSFHomeWithoutDoodleBinding fragmentSFHomeWithoutDoodleBinding2 = null;
            if (fragmentSFHomeWithoutDoodleBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                fragmentSFHomeWithoutDoodleBinding = null;
            }
            View view = fragmentSFHomeWithoutDoodleBinding.topTransparentOverlay;
            FragmentSFHomeWithoutDoodleBinding fragmentSFHomeWithoutDoodleBinding3 = lV4CzgpJ.viewBinding;
            if (fragmentSFHomeWithoutDoodleBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            } else {
                fragmentSFHomeWithoutDoodleBinding2 = fragmentSFHomeWithoutDoodleBinding3;
            }
            ViewGroup.LayoutParams layoutParams = fragmentSFHomeWithoutDoodleBinding2.topTransparentOverlay.getLayoutParams();
            layoutParams.height = height;
            view.setLayoutParams(layoutParams);
        }
    }

    public static final void vA0H4HRl(LV4CzgpJ lV4CzgpJ, Item item, View view) {
        p740yc.RFQ3AA8.aXYSYCVY().checkDeepLinking(lV4CzgpJ.getContext(), item != null ? item.getUrl() : null);
        RecyclerView.GU39Hcg adapter = lV4CzgpJ.getRecyclerView().getAdapter();
        Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type net.one97.storefront.client.SFRVHybridAdapter<@[FlexibleNullability] androidx.recyclerview.widget.RecyclerView.ViewHolder?>");
        IGAHandlerListener gaListener = ((SFRVHybridAdapter) adapter).getGaListener();
        if (gaListener != null) {
            gaListener.onItemClick(Wl27nX2.eszJ2B0a(item), 0);
        }
    }

    public static final void wdKERGIE(LV4CzgpJ lV4CzgpJ, Item item, int i10, AppCompatImageView appCompatImageView, String str, Ref.BooleanRef booleanRef, int i11) {
        Context context = lV4CzgpJ.getContext();
        if (context != null) {
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(context), item.getmImageUrl(), null, 2, null).ivfTYNl(B7.AAnYcst.ALL).pwNLHN6(false).e13FQ6(true), null, new N1vNRFSd(i10, appCompatImageView, str, booleanRef, i11, lV4CzgpJ, item), 1, null);
        }
    }

    public static final void xswJ7x(LV4CzgpJ lV4CzgpJ, LottieAnimationView lottieAnimationView, String str) {
        lV4CzgpJ.ivaHUWn(lottieAnimationView, str);
    }

    public static final void zDkyyb(LV4CzgpJ lV4CzgpJ, Item item) {
        lV4CzgpJ.wrHAsM(item);
    }

    public final void aNPWkna(Nd.AAnYcst homeHeaderStatus) {
        int i10;
        String bgColor;
        Item.LayoutData layout;
        AppCompatImageView searchIcon = zYSqZs0r().searchIcon;
        Intrinsics.checkNotNullExpressionValue(searchIcon, "searchIcon");
        AppCompatImageView updateIconHome = zYSqZs0r().updateIconHome;
        Intrinsics.checkNotNullExpressionValue(updateIconHome, "updateIconHome");
        LinearLayout llHeaderPill = zYSqZs0r().llHeaderPill;
        Intrinsics.checkNotNullExpressionValue(llHeaderPill, "llHeaderPill");
        kXjdq(searchIcon, updateIconHome, llHeaderPill, false);
        zYSqZs0r().llHeaderPill.setVisibility(8);
        zYSqZs0r().updateIconHome.setVisibility(0);
        Item itemEszJ2B0a = homeHeaderStatus.eszJ2B0a();
        String strELbhX59K = homeHeaderStatus.eLbhX59K();
        if (strELbhX59K.length() == 0) {
            strELbhX59K = SFConstants.UI_TYPE_DARK;
        }
        boolean zEquals = strELbhX59K.equals("light");
        if (!zEquals || isDarkMode()) {
            i10 = zEquals ? p229he.XbU7b.home_revamp_bell_icon_white : p229he.XbU7b.home_revamp_bell_icon_white;
        } else {
            i10 = p229he.XbU7b.home_revamp_v3_bell_icon;
        }
        Context context = getContext();
        if (context != null) {
            AppCompatTextView appCompatTextView = zYSqZs0r().notiCircle;
            if (itemEszJ2B0a == null || (layout = itemEszJ2B0a.getLayout()) == null || (bgColor = layout.getBgColor()) == null) {
                bgColor = null;
            }
            appCompatTextView.setBackgroundTintList(ColorStateList.valueOf(SFSColorUtils.getParsedColor(bgColor, context, p229he.LNd998w.notification_dot_color)));
        }
        AppCompatImageView updateIconHome2 = zYSqZs0r().updateIconHome;
        Intrinsics.checkNotNullExpressionValue(updateIconHome2, "updateIconHome");
        rgYE3AU(i10, itemEszJ2B0a, updateIconHome2, 0);
    }

    @Override // net.one97.paytm.homepage.fragment.SFHomeFragment
    public void aZjgV67(androidx.databinding.VI3TfJlk view) {
        Intrinsics.checkNotNullParameter(view, "view");
        getQ7.SFMiYa.CST_FRAGMENT_POSITION java.lang.String();
        Objects.toString(view);
        if (!(view instanceof FragmentSFHomeWithoutDoodleBinding)) {
            getQ7.SFMiYa.CST_FRAGMENT_POSITION java.lang.String();
            Objects.toString(view);
        } else {
            getQ7.SFMiYa.CST_FRAGMENT_POSITION java.lang.String();
            Objects.toString(view);
            this.viewBinding = (FragmentSFHomeWithoutDoodleBinding) view;
        }
    }

    public final void aecFh() {
        if (this.pendingRefreshOperations.isEmpty()) {
            return;
        }
        this.pendingRefreshOperations.size();
        Nd.AAnYcst aAnYcst = (Nd.AAnYcst) gwhB7FAW().getHomeHeaderStatusLiveData().getValue();
        if (aAnYcst == null) {
            return;
        }
        final Item itemAXYSYCVY = aAnYcst.aXYSYCVY();
        if (itemAXYSYCVY == null) {
            this.pendingRefreshOperations.clear();
            return;
        }
        HashMap map = new HashMap(this.pendingRefreshOperations);
        this.pendingRefreshOperations.clear();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            List<String> list = (List) entry.getValue();
            list.size();
            list.toString();
            HashSet hashSet = new HashSet();
            Intrinsics.checkNotNull(str);
            Iterator it2 = StringsKt.split$default((CharSequence) str, new String[]{","}, false, 0, 6, (Object) null).iterator();
            while (it2.hasNext()) {
                hashSet.add((String) it2.next());
            }
            if (itemAXYSYCVY.getViewTag() == null || !hashSet.contains(itemAXYSYCVY.getViewTag())) {
                itemAXYSYCVY.getViewTag();
            } else {
                Intrinsics.checkNotNull(list);
                for (String str2 : list) {
                    if (Intrinsics.areEqual(str2, itemAXYSYCVY.getTag())) {
                        Object verticalData = SFCacheUtils.INSTANCE.getVerticalData(str2);
                        Objects.toString(verticalData);
                        if (verticalData instanceof String) {
                            HashMap<Object, Object> stateMap = itemAXYSYCVY.getStateMap();
                            Intrinsics.checkNotNullExpressionValue(stateMap, "getStateMap(...)");
                            stateMap.put(itemAXYSYCVY.getTag(), verticalData);
                            Task.runOnMainThread(new Runnable() { // from class: net.one97.paytm.homepage.fragment.Xad7syi
                                @Override // java.lang.Runnable
                                public final void run() {
                                    LV4CzgpJ.pjRHx6z(this.njNibPNp, itemAXYSYCVY);
                                }
                            });
                        }
                    } else {
                        itemAXYSYCVY.getTag();
                    }
                }
            }
        }
    }

    @Override // net.one97.paytm.homepage.fragment.SFHomeFragment
    public void bAWPvA(Ld.AAnYcst listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        FragmentSFHomeWithoutDoodleBinding fragmentSFHomeWithoutDoodleBinding = this.viewBinding;
        if (fragmentSFHomeWithoutDoodleBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentSFHomeWithoutDoodleBinding = null;
        }
        fragmentSFHomeWithoutDoodleBinding.setHandler(listener);
    }

    @Override // net.one97.paytm.homepage.fragment.SFHomeFragment
    public void bRXGY6SL(String sfUiType, Boolean isLightTheme) {
        List listSplit$default;
        String str = (String) net.one97.paytm.homepage.helper.Jg4Z0Io9.eszJ2B0a.c1pvtY().get(Integer.valueOf(getQ7.SFMiYa.CST_FRAGMENT_POSITION java.lang.String()));
        String[] strArr = (str == null || (listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{","}, false, 0, 6, (Object) null)) == null) ? null : (String[]) listSplit$default.toArray(new String[0]);
        getQ7.SFMiYa.CST_FRAGMENT_POSITION java.lang.String();
        if (strArr != null) {
            String str2 = strArr[0];
        }
        if (strArr != null && strArr.length > 2) {
            getQ7.SFMiYa.CST_FRAGMENT_POSITION java.lang.String();
            fXes1Jl(strArr);
            return;
        }
        getQ7.SFMiYa.CST_FRAGMENT_POSITION java.lang.String();
        View viewDs7V5l = ds7V5l();
        if (viewDs7V5l != null) {
            Context context = getContext();
            viewDs7V5l.setBackground(context != null ? fc6oya3h.RFQ3AA8.osx7Pl0E(context, jx8RG()) : null);
        }
    }

    public final View cCskHr() {
        FragmentSFHomeWithoutDoodleBinding fragmentSFHomeWithoutDoodleBinding = this.viewBinding;
        if (fragmentSFHomeWithoutDoodleBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentSFHomeWithoutDoodleBinding = null;
        }
        View actionBarTransparentOverlay = fragmentSFHomeWithoutDoodleBinding.actionBarTransparentOverlay;
        Intrinsics.checkNotNullExpressionValue(actionBarTransparentOverlay, "actionBarTransparentOverlay");
        return actionBarTransparentOverlay;
    }

    public final void cwiN8(Nd.AAnYcst homeHeaderStatus) {
        Intrinsics.checkNotNullParameter(homeHeaderStatus, "homeHeaderStatus");
        if (homeHeaderStatus.mTWLV().booleanValue()) {
            LogUtils.e("Mandloi", "returning from setSearchIcon as searchTabIsPresent");
            zYSqZs0r().searchIcon.setVisibility(8);
            f0T5LFUR(false);
            net.one97.paytm.homepage.helper.AAnYcst aAnYcst = this.collapsibleHeaderController;
            if (aAnYcst != null) {
                aAnYcst.osx7Pl0E(null);
            }
            wYeeGE(false);
            return;
        }
        LogUtils.e("Mandloi", "Not returning from setSearchIcon as searchTabIsPresent is not present");
        FragmentSFHomeWithoutDoodleBinding fragmentSFHomeWithoutDoodleBinding = this.viewBinding;
        if (fragmentSFHomeWithoutDoodleBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentSFHomeWithoutDoodleBinding = null;
        }
        HomeFragmentSearchComposeView homeFragmentSearchComposeView = (HomeFragmentSearchComposeView) fragmentSFHomeWithoutDoodleBinding.accCommonToolbar.getRoot().findViewById(p229he.W7Cnq5.searchHeader);
        if (homeFragmentSearchComposeView != null) {
            homeFragmentSearchComposeView.setVisibility(8);
        }
        f0T5LFUR(false);
        net.one97.paytm.homepage.helper.AAnYcst aAnYcst2 = this.collapsibleHeaderController;
        if (aAnYcst2 != null) {
            aAnYcst2.osx7Pl0E(null);
        }
        wYeeGE(false);
        txqA9ZTR(homeHeaderStatus);
    }

    public final void dXn2Y(LottieAnimationView lottie) {
        lottie.setVisibility(0);
        lottie.setAlpha(1.0f);
        if (lottie.isAnimating()) {
            return;
        }
        lottie.playAnimation();
    }

    public View ds7V5l() {
        FragmentSFHomeWithoutDoodleBinding fragmentSFHomeWithoutDoodleBinding = this.viewBinding;
        if (fragmentSFHomeWithoutDoodleBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentSFHomeWithoutDoodleBinding = null;
        }
        CoordinatorLayout accParentLayout = fragmentSFHomeWithoutDoodleBinding.accParentLayout;
        Intrinsics.checkNotNullExpressionValue(accParentLayout, "accParentLayout");
        return accParentLayout;
    }

    @Override // net.one97.paytm.homepage.fragment.SFHomeFragment
    public LinearLayout eHSR2Y6h() {
        FragmentSFHomeWithoutDoodleBinding fragmentSFHomeWithoutDoodleBinding = this.viewBinding;
        if (fragmentSFHomeWithoutDoodleBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentSFHomeWithoutDoodleBinding = null;
        }
        return fragmentSFHomeWithoutDoodleBinding.accFloatingNavContainer;
    }

    @Override // net.one97.paytm.homepage.fragment.SFHomeFragment
    public View eQJA4mG() {
        FragmentSFHomeWithoutDoodleBinding fragmentSFHomeWithoutDoodleBinding = null;
        if (isDarkMode()) {
            FragmentSFHomeWithoutDoodleBinding fragmentSFHomeWithoutDoodleBinding2 = this.viewBinding;
            if (fragmentSFHomeWithoutDoodleBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            } else {
                fragmentSFHomeWithoutDoodleBinding = fragmentSFHomeWithoutDoodleBinding2;
            }
            return fragmentSFHomeWithoutDoodleBinding.progressLoaderDark;
        }
        FragmentSFHomeWithoutDoodleBinding fragmentSFHomeWithoutDoodleBinding3 = this.viewBinding;
        if (fragmentSFHomeWithoutDoodleBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        } else {
            fragmentSFHomeWithoutDoodleBinding = fragmentSFHomeWithoutDoodleBinding3;
        }
        return fragmentSFHomeWithoutDoodleBinding.progressLoader;
    }

    public final void f0T5LFUR(boolean enabled) {
        FragmentSFHomeWithoutDoodleBinding fragmentSFHomeWithoutDoodleBinding = this.viewBinding;
        FragmentSFHomeWithoutDoodleBinding fragmentSFHomeWithoutDoodleBinding2 = null;
        if (fragmentSFHomeWithoutDoodleBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentSFHomeWithoutDoodleBinding = null;
        }
        CollapsingToolbarLayout homeCollapsingToolbar = fragmentSFHomeWithoutDoodleBinding.homeCollapsingToolbar;
        Intrinsics.checkNotNullExpressionValue(homeCollapsingToolbar, "homeCollapsingToolbar");
        FragmentSFHomeWithoutDoodleBinding fragmentSFHomeWithoutDoodleBinding3 = this.viewBinding;
        if (fragmentSFHomeWithoutDoodleBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        } else {
            fragmentSFHomeWithoutDoodleBinding2 = fragmentSFHomeWithoutDoodleBinding3;
        }
        AppBarLayout homeAppBar = fragmentSFHomeWithoutDoodleBinding2.homeAppBar;
        Intrinsics.checkNotNullExpressionValue(homeAppBar, "homeAppBar");
        ViewGroup.LayoutParams layoutParams = homeCollapsingToolbar.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type com.google.android.material.appbar.AppBarLayout.LayoutParams");
        AppBarLayout.LayoutParams layoutParams2 = (AppBarLayout.LayoutParams) layoutParams;
        layoutParams2.dUI84(enabled ? 19 : 0);
        homeCollapsingToolbar.setLayoutParams(layoutParams2);
        homeAppBar.setExpanded(true, false);
        homeAppBar.requestLayout();
        homeAppBar.getTotalScrollRange();
    }

    public final void fXes1Jl(String[] gradientColors) {
        Context context = getContext();
        if (context != null) {
            cCskHr().setBackgroundColor(net.one97.paytm.utils.ROakya.SURFACE_4.resolveColor(context, p229he.LNd998w.white, gradientColors[0]));
        }
        String[] strArr = {gradientColors[0], gradientColors[1]};
        FragmentSFHomeWithoutDoodleBinding fragmentSFHomeWithoutDoodleBinding = this.viewBinding;
        FragmentSFHomeWithoutDoodleBinding fragmentSFHomeWithoutDoodleBinding2 = null;
        if (fragmentSFHomeWithoutDoodleBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentSFHomeWithoutDoodleBinding = null;
        }
        View topTransparentOverlay = fragmentSFHomeWithoutDoodleBinding.topTransparentOverlay;
        Intrinsics.checkNotNullExpressionValue(topTransparentOverlay, "topTransparentOverlay");
        mbuuN(strArr, topTransparentOverlay);
        String[] strArr2 = (String[]) ArraysKt.drop(gradientColors, 1).toArray(new String[0]);
        FragmentSFHomeWithoutDoodleBinding fragmentSFHomeWithoutDoodleBinding3 = this.viewBinding;
        if (fragmentSFHomeWithoutDoodleBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        } else {
            fragmentSFHomeWithoutDoodleBinding2 = fragmentSFHomeWithoutDoodleBinding3;
        }
        View bottomTransparentOverlay = fragmentSFHomeWithoutDoodleBinding2.bottomTransparentOverlay;
        Intrinsics.checkNotNullExpressionValue(bottomTransparentOverlay, "bottomTransparentOverlay");
        mbuuN(strArr2, bottomTransparentOverlay);
    }

    @Override // net.one97.paytm.homepage.fragment.SFHomeFragment
    public void fwqBfA(SFHomeVM viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        FragmentSFHomeWithoutDoodleBinding fragmentSFHomeWithoutDoodleBinding = this.viewBinding;
        if (fragmentSFHomeWithoutDoodleBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentSFHomeWithoutDoodleBinding = null;
        }
        fragmentSFHomeWithoutDoodleBinding.setViewModel(viewModel);
    }

    public final void g0OIq(Nd.AAnYcst homeHeaderStatus) {
        Intrinsics.checkNotNullParameter(homeHeaderStatus, "homeHeaderStatus");
        homeHeaderStatus.zDWsfFRp();
        zYSqZs0r().helpSupportIcon.setVisibility(8);
    }

    @Override // net.one97.paytm.homepage.fragment.SFHomeFragment
    public void g4wJm(androidx.lifecycle.RkdvoZ viewLifecycleOwner) {
        Intrinsics.checkNotNullParameter(viewLifecycleOwner, "viewLifecycleOwner");
        FragmentSFHomeWithoutDoodleBinding fragmentSFHomeWithoutDoodleBinding = this.viewBinding;
        if (fragmentSFHomeWithoutDoodleBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentSFHomeWithoutDoodleBinding = null;
        }
        fragmentSFHomeWithoutDoodleBinding.setLifecycleOwner(viewLifecycleOwner);
    }

    public final FragmentSFHomeWithoutDoodleBinding g8EgkExf(LayoutInflater layoutInflater, int layoutId, ViewGroup container, boolean attachToRoot) {
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        androidx.databinding.VI3TfJlk vI3TfJlkOZ7qYn = androidx.databinding.W7Cnq5.oZ7qYn(layoutInflater, layoutId, container, attachToRoot);
        Intrinsics.checkNotNullExpressionValue(vI3TfJlkOZ7qYn, "inflate(...)");
        return (FragmentSFHomeWithoutDoodleBinding) vI3TfJlkOZ7qYn;
    }

    @Override // net.one97.paytm.homepage.fragment.SFHomeFragment
    public int getLayoutId() {
        return p229he.GU39Hcg.fragment_s_f_home_without_doodle;
    }

    @Override // net.one97.paytm.homepage.fragment.SFHomeFragment
    public RecyclerView getRecyclerView() {
        FragmentSFHomeWithoutDoodleBinding fragmentSFHomeWithoutDoodleBinding = this.viewBinding;
        if (fragmentSFHomeWithoutDoodleBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentSFHomeWithoutDoodleBinding = null;
        }
        HomeRecyclerView accHomeRv = fragmentSFHomeWithoutDoodleBinding.accHomeRv;
        Intrinsics.checkNotNullExpressionValue(accHomeRv, "accHomeRv");
        return accHomeRv;
    }

    @Override // net.one97.paytm.homepage.fragment.SFHomeFragment
    public LinearLayout getScrollIndicatorContainer() {
        FragmentSFHomeWithoutDoodleBinding fragmentSFHomeWithoutDoodleBinding = this.viewBinding;
        if (fragmentSFHomeWithoutDoodleBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentSFHomeWithoutDoodleBinding = null;
        }
        LinearLayout scrollIndicatorContainer = fragmentSFHomeWithoutDoodleBinding.scrollIndicatorContainer;
        Intrinsics.checkNotNullExpressionValue(scrollIndicatorContainer, "scrollIndicatorContainer");
        return scrollIndicatorContainer;
    }

    @Override // net.one97.paytm.homepage.fragment.SFHomeFragment
    public LinearLayout gkH7cc5() {
        FragmentSFHomeWithoutDoodleBinding fragmentSFHomeWithoutDoodleBinding = this.viewBinding;
        if (fragmentSFHomeWithoutDoodleBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentSFHomeWithoutDoodleBinding = null;
        }
        return fragmentSFHomeWithoutDoodleBinding.accScanBtn;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:63:0x0102  */
    /* JADX WARN: Code duplicated, block: B:65:0x0107  */
    /* JADX WARN: Code duplicated, block: B:68:0x0110  */
    /* JADX WARN: Code duplicated, block: B:95:0x01bb  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void h0HAf(Nd.AAnYcst headerStatus, View toolbar, boolean isLightTheme) {
        String strOsx7Pl0E;
        String[] mBgGradient;
        String[] strArr;
        Objects.toString(headerStatus.rJCQt16());
        net.one97.storefront.modal.sfcommon.View viewRJCQt16 = headerStatus.rJCQt16();
        lb5j0J(viewRJCQt16 != null ? viewRJCQt16.getSeourl() : null);
        if (!gwhB7FAW().getNet.one97.paytm.auth.OAuthDataProviderImpl.IS_DARK_MODE java.lang.String()) {
            getQ7.SFMiYa.CST_FRAGMENT_POSITION java.lang.String();
            if (viewRJCQt16 != null) {
                viewRJCQt16.getStorefrontUiType();
            }
            MetaLayout metaLayout = viewRJCQt16 != null ? viewRJCQt16.getmMetaLayout() : null;
            String[] strArrDUI84 = headerStatus.dUI84();
            if (strArrDUI84 != null && strArrDUI84.length >= 3) {
                Intrinsics.checkNotNullExpressionValue(Arrays.toString(strArrDUI84), "toString(...)");
                Intrinsics.checkNotNullExpressionValue(Arrays.toString(strArrDUI84), "toString(...)");
                fXes1Jl(strArrDUI84);
                this.headerColor = new String[]{strArrDUI84[0], strArrDUI84[1]};
            } else if (metaLayout == null || metaLayout.getMBgGradient() == null) {
                strOsx7Pl0E = headerStatus.osx7Pl0E();
                if (strOsx7Pl0E != null || strOsx7Pl0E.length() <= 0) {
                    headerStatus.osx7Pl0E();
                    x9HKE();
                } else {
                    headerStatus.osx7Pl0E();
                    String[] strArr2 = {headerStatus.osx7Pl0E(), headerStatus.osx7Pl0E(), headerStatus.osx7Pl0E()};
                    this.headerColor = strArr2;
                    fXes1Jl(strArr2);
                }
            } else {
                String[] mBgGradient2 = metaLayout.getMBgGradient();
                Intrinsics.checkNotNullExpressionValue(mBgGradient2, "getMBgGradient(...)");
                if ((mBgGradient2.length == 0) == true) {
                    strOsx7Pl0E = headerStatus.osx7Pl0E();
                    if (strOsx7Pl0E != null) {
                        headerStatus.osx7Pl0E();
                        x9HKE();
                    } else {
                        headerStatus.osx7Pl0E();
                        x9HKE();
                    }
                } else {
                    int length = metaLayout.getMBgGradient().length;
                    if (length == 1) {
                        String str = metaLayout.getMBgGradient()[0];
                        mBgGradient = new String[]{str, str, str};
                    } else if (length != 2) {
                        mBgGradient = metaLayout.getMBgGradient();
                    } else {
                        String str2 = metaLayout.getMBgGradient()[1];
                        mBgGradient = new String[]{metaLayout.getMBgGradient()[0], str2, str2};
                    }
                    Intrinsics.checkNotNullExpressionValue(Arrays.toString(mBgGradient), "toString(...)");
                    Intrinsics.checkNotNullExpressionValue(Arrays.toString(mBgGradient), "toString(...)");
                    Intrinsics.checkNotNull(mBgGradient);
                    fXes1Jl(mBgGradient);
                    this.headerColor = new String[]{mBgGradient[0], mBgGradient[1]};
                }
            }
        } else if (isLightTheme) {
            String[] strArrDUI85 = headerStatus.dUI84();
            if (strArrDUI85 == null || strArrDUI85.length < 2) {
                Properties properties = viewRJCQt16 != null ? viewRJCQt16.getProperties() : null;
                getQ7.SFMiYa.CST_FRAGMENT_POSITION java.lang.String();
                if (viewRJCQt16 != null) {
                    viewRJCQt16.getStorefrontUiType();
                }
                if (viewRJCQt16 != null) {
                    viewRJCQt16.isCacheResponse();
                }
                Objects.toString(properties);
                if (properties == null || properties.getBgGradint() == null || properties.getBgGradint().length < 3) {
                    getQ7.SFMiYa.CST_FRAGMENT_POSITION java.lang.String();
                    if (viewRJCQt16 != null) {
                        viewRJCQt16.getStorefrontUiType();
                    }
                    Context context = toolbar.getContext();
                    toolbar.setBackground(context != null ? fc6oya3h.RFQ3AA8.osx7Pl0E(context, p229he.XbU7b.home_header_gradient_dark) : null);
                } else {
                    q4v0tnx(properties.getBgGradint()[0], properties.getBgGradint()[1], toolbar);
                }
            } else {
                getQ7.SFMiYa.CST_FRAGMENT_POSITION java.lang.String();
                q4v0tnx(strArrDUI85[0], strArrDUI85[1], toolbar);
            }
        } else {
            String[] strArrDUI86 = headerStatus.dUI84();
            if (strArrDUI86 == null || strArrDUI86.length < 2) {
                MetaLayout metaLayout2 = viewRJCQt16 != null ? viewRJCQt16.getmMetaLayout() : null;
                getQ7.SFMiYa.CST_FRAGMENT_POSITION java.lang.String();
                if (viewRJCQt16 != null) {
                    viewRJCQt16.getStorefrontUiType();
                }
                if (viewRJCQt16 != null) {
                    viewRJCQt16.isCacheResponse();
                }
                Objects.toString(metaLayout2);
                if (metaLayout2 == null || metaLayout2.getMBgGradient() == null) {
                    getQ7.SFMiYa.CST_FRAGMENT_POSITION java.lang.String();
                    if (viewRJCQt16 != null) {
                        viewRJCQt16.getStorefrontUiType();
                    }
                    Context context2 = toolbar.getContext();
                    toolbar.setBackground(context2 != null ? fc6oya3h.RFQ3AA8.osx7Pl0E(context2, p229he.XbU7b.home_header_gradient_dark) : null);
                } else {
                    String[] mBgGradient3 = metaLayout2.getMBgGradient();
                    Intrinsics.checkNotNullExpressionValue(mBgGradient3, "getMBgGradient(...)");
                    if ((mBgGradient3.length == 0) == true) {
                        getQ7.SFMiYa.CST_FRAGMENT_POSITION java.lang.String();
                        if (viewRJCQt16 != null) {
                            viewRJCQt16.getStorefrontUiType();
                        }
                        Context context3 = toolbar.getContext();
                        toolbar.setBackground(context3 != null ? fc6oya3h.RFQ3AA8.osx7Pl0E(context3, p229he.XbU7b.home_header_gradient_dark) : null);
                    } else {
                        if (metaLayout2.getMBgGradient().length == 1) {
                            String str3 = metaLayout2.getMBgGradient()[0];
                            strArr = new String[]{str3, str3};
                        } else {
                            strArr = new String[]{metaLayout2.getMBgGradient()[0], metaLayout2.getMBgGradient()[1]};
                        }
                        q4v0tnx(strArr[0], strArr[1], toolbar);
                    }
                }
            } else {
                getQ7.SFMiYa.CST_FRAGMENT_POSITION java.lang.String();
                q4v0tnx(strArrDUI86[0], strArrDUI86[1], toolbar);
            }
        }
        if (viewRJCQt16 != null) {
            viewRJCQt16.isCacheResponse();
        }
        Objects.toString(headerStatus.rJCQt16());
    }

    public final View h4cIzD(SfToolBarLytBinding toolbar) {
        View viewFindViewById = toolbar.getRoot().findViewById(p229he.W7Cnq5.searchHeader);
        if (viewFindViewById != null) {
            return viewFindViewById;
        }
        androidx.databinding.Gyx10a gyx10a = toolbar.searchHeaderStub;
        if (gyx10a != null) {
            return gyx10a.oZ7qYn();
        }
        return null;
    }

    @Override // net.one97.paytm.homepage.fragment.SFHomeFragment
    public TextView hRM5qm3() {
        FragmentSFHomeWithoutDoodleBinding fragmentSFHomeWithoutDoodleBinding = this.viewBinding;
        if (fragmentSFHomeWithoutDoodleBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentSFHomeWithoutDoodleBinding = null;
        }
        TextView scanAnyText = fragmentSFHomeWithoutDoodleBinding.scanAnyText;
        Intrinsics.checkNotNullExpressionValue(scanAnyText, "scanAnyText");
        return scanAnyText;
    }

    public final void hhdRaKQ() {
        p740yc.RFQ3AA8.aXYSYCVY().checkDeepLinking(getContext(), "paytmmp://search?fs=home");
        Context context = getContext();
        HashMap map = new HashMap();
        map.put("event_category", Ac.RFQ3AA8.GTM_VALUE_HOME_WIDGET_EVENT_CATEGORY);
        TextUtils.isEmpty("search_clicked");
        map.put("event_action", "search_clicked");
        map.put("event_label", Ac.RFQ3AA8.GTM_VALUE_HOME_WIDGET_EVENT_CATEGORY);
        map.put("screenName", "/");
        map.put("vertical_name", "/");
        String strZMO5wV = zMO5wV();
        if (strZMO5wV == null) {
            strZMO5wV = "v1";
        }
        map.put("storefront_ui_type", strZMO5wV);
        map.put("is_dark", Boolean.valueOf(gwhB7FAW().getNet.one97.paytm.auth.OAuthDataProviderImpl.IS_DARK_MODE java.lang.String()));
        Unit unit = Unit.INSTANCE;
        p574sp.AAnYcst.eszJ2B0a(context, "custom_event", map);
    }

    @Override // net.one97.paytm.homepage.fragment.SFHomeFragment
    public String ilErYR() {
        return "v1";
    }

    public final void ivaHUWn(LottieAnimationView lottie, final String url) {
        if (isAdded() && Intrinsics.areEqual(this.lastRequestedFestiveLottieUrl, url)) {
            Object tag = lottie.getTag();
            String str = tag instanceof String ? (String) tag : null;
            if (!INSTANCE.eszJ2B0a(url, str, lottie.getComposition() != null, this.festiveLottieLoadInFlightUrl)) {
                if (lottie.getVisibility() != 0 || lottie.isAnimating()) {
                    return;
                }
                lottie.playAnimation();
                return;
            }
            if (Intrinsics.areEqual(this.festiveLottieLoadInFlightUrl, url)) {
                return;
            }
            final int i10 = this.festiveLottieLoadGeneration + 1;
            this.festiveLottieLoadGeneration = i10;
            this.festiveLottieLoadInFlightUrl = url;
            this.activeFestiveLottieUrl = url;
            lottie.enableMergePathsForKitKatAndAbove(true);
            if (!Intrinsics.areEqual(str, url)) {
                lottie.cancelAnimation();
                lottie.clearAnimation();
                lottie.setTag(null);
            }
            lottie.setAlpha(1.0f);
            com.airbnb.lottie.AXWzg4r.fk0tr(lottie.getContext().getApplicationContext(), url).zDWsfFRp(new com.airbnb.lottie.YcaGN() { // from class: net.one97.paytm.homepage.fragment.OTtpwH
                @Override // com.airbnb.lottie.YcaGN
                public final void onResult(Object obj) {
                    LV4CzgpJ.isNjW(this.njNibPNp, i10, url, (com.airbnb.lottie.HicDZW) obj);
                }
            }).eLbhX59K(new com.airbnb.lottie.YcaGN() { // from class: net.one97.paytm.homepage.fragment.QeEV5ji
                @Override // com.airbnb.lottie.YcaGN
                public final void onResult(Object obj) {
                    LV4CzgpJ.h4ken(i10, this, (Throwable) obj);
                }
            });
        }
    }

    public int jx8RG() {
        return gwhB7FAW().getNet.one97.paytm.auth.OAuthDataProviderImpl.IS_DARK_MODE java.lang.String() ? p229he.XbU7b.home_header_gradient_dark : p229he.XbU7b.home_header_gradient_white;
    }

    public final void k2DqOkZ(Nd.AAnYcst homeHeaderStatus) {
        ViewStub viewStubRjljd6i;
        FragmentSFHomeWithoutDoodleBinding fragmentSFHomeWithoutDoodleBinding = this.viewBinding;
        FragmentSFHomeWithoutDoodleBinding fragmentSFHomeWithoutDoodleBinding2 = null;
        if (fragmentSFHomeWithoutDoodleBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentSFHomeWithoutDoodleBinding = null;
        }
        KeyEvent.Callback callbackFindViewById = fragmentSFHomeWithoutDoodleBinding.accCommonToolbar.getRoot().findViewById(p229he.W7Cnq5.searchHeader);
        Objects.toString(callbackFindViewById);
        if (callbackFindViewById == null) {
            FragmentSFHomeWithoutDoodleBinding fragmentSFHomeWithoutDoodleBinding3 = this.viewBinding;
            if (fragmentSFHomeWithoutDoodleBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                fragmentSFHomeWithoutDoodleBinding3 = null;
            }
            androidx.databinding.Gyx10a gyx10a = fragmentSFHomeWithoutDoodleBinding3.accCommonToolbar.searchHeaderStub;
            Objects.toString(gyx10a != null ? gyx10a.rjljd6i() : null);
            FragmentSFHomeWithoutDoodleBinding fragmentSFHomeWithoutDoodleBinding4 = this.viewBinding;
            if (fragmentSFHomeWithoutDoodleBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                fragmentSFHomeWithoutDoodleBinding4 = null;
            }
            androidx.databinding.Gyx10a gyx10a2 = fragmentSFHomeWithoutDoodleBinding4.accCommonToolbar.searchHeaderStub;
            if (gyx10a2 != null && (viewStubRjljd6i = gyx10a2.rjljd6i()) != null) {
                KeyEvent.Callback callbackInflate = viewStubRjljd6i.inflate();
                callbackFindViewById = callbackInflate instanceof HomeFragmentSearchComposeView ? (HomeFragmentSearchComposeView) callbackInflate : null;
            }
        }
        HomeFragmentSearchComposeView homeFragmentSearchComposeView = (HomeFragmentSearchComposeView) callbackFindViewById;
        if (homeFragmentSearchComposeView == null) {
            wYeeGE(false);
            return;
        }
        homeFragmentSearchComposeView.setVisibility(0);
        Item itemYxejkub = homeHeaderStatus.yxejkub();
        String str = itemYxejkub != null ? itemYxejkub.getmImageUrl() : null;
        if (str == null || str.length() == 0) {
            homeHeaderStatus.yxejkub();
            FragmentSFHomeWithoutDoodleBinding fragmentSFHomeWithoutDoodleBinding5 = this.viewBinding;
            if (fragmentSFHomeWithoutDoodleBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            } else {
                fragmentSFHomeWithoutDoodleBinding2 = fragmentSFHomeWithoutDoodleBinding5;
            }
            fragmentSFHomeWithoutDoodleBinding2.accCommonToolbar.searchIcon.setVisibility(4);
        } else {
            txqA9ZTR(homeHeaderStatus);
        }
        homeFragmentSearchComposeView.getVisibility();
        homeFragmentSearchComposeView.getWidth();
        homeFragmentSearchComposeView.getHeight();
        homeFragmentSearchComposeView.getAlpha();
        Objects.toString(homeFragmentSearchComposeView.getParent());
        wYeeGE(true);
    }

    public final void kXjdq(View searchIcon, View updateIconHome, View llHeaderPill, boolean isHeaderPillShown) {
        ViewGroup.LayoutParams layoutParams = searchIcon.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        if (isHeaderPillShown) {
            layoutParams2.n84TFkA9 = llHeaderPill.getId();
            layoutParams2.bsO5Vo = -1;
        } else {
            layoutParams2.n84TFkA9 = updateIconHome.getId();
            layoutParams2.bsO5Vo = -1;
        }
        searchIcon.setLayoutParams(layoutParams2);
    }

    public final void lLgL3XS(LottieAnimationView lottie) {
        this.festiveLottieLoadGeneration++;
        this.festiveLottieLoadInFlightUrl = null;
        this.activeFestiveLottieUrl = null;
        this.lastRequestedFestiveLottieUrl = null;
        this.totalScrollY = 0;
        lottie.removeAllAnimatorListeners();
        lottie.cancelAnimation();
        lottie.clearAnimation();
        lottie.setVisibility(8);
        lottie.setTag(null);
    }

    @Override // net.one97.paytm.homepage.fragment.SFHomeFragment
    public void lZ5kd(int scrollY) {
        String str = this.activeFestiveLottieUrl;
        if (str == null || str.length() == 0) {
            return;
        }
        FragmentSFHomeWithoutDoodleBinding fragmentSFHomeWithoutDoodleBinding = this.viewBinding;
        if (fragmentSFHomeWithoutDoodleBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentSFHomeWithoutDoodleBinding = null;
        }
        LottieAnimationView lottieAnimationView = fragmentSFHomeWithoutDoodleBinding.homelottie;
        if (lottieAnimationView != null) {
            int i10 = this.totalScrollY + scrollY;
            this.totalScrollY = i10;
            if (i10 <= 0) {
                lottieAnimationView.setVisibility(0);
                lottieAnimationView.setAlpha(1.0f);
                if (!lottieAnimationView.isAnimating()) {
                    lottieAnimationView.playAnimation();
                }
            } else if (i10 >= 0 && i10 <= 100) {
                float f10 = 1 - (i10 / 100);
                lottieAnimationView.setVisibility(0);
                lottieAnimationView.setAlpha(f10);
                if (!lottieAnimationView.isAnimating() && f10 > 0.0f) {
                    lottieAnimationView.playAnimation();
                }
            } else if (lottieAnimationView.getVisibility() == 0) {
                lottieAnimationView.setVisibility(8);
                lottieAnimationView.setAlpha(0.0f);
                lottieAnimationView.pauseAnimation();
            }
            if (scrollY < 0) {
                if (!getRecyclerView().canScrollVertically(-1)) {
                    this.totalScrollY = 0;
                    lottieAnimationView.setVisibility(0);
                    lottieAnimationView.setAlpha(1.0f);
                    if (lottieAnimationView.isAnimating()) {
                        return;
                    }
                    lottieAnimationView.playAnimation();
                    return;
                }
                int i11 = this.totalScrollY;
                if (i11 < 0 || i11 > 100) {
                    return;
                }
                float f11 = 1 - (i11 / 100);
                lottieAnimationView.setVisibility(0);
                lottieAnimationView.setAlpha(f11);
                if (lottieAnimationView.isAnimating() || f11 <= 0.0f) {
                    return;
                }
                lottieAnimationView.playAnimation();
            }
        }
    }

    public final void lb5j0J(String festiveLottieUrl) {
        this.lastRequestedFestiveLottieUrl = festiveLottieUrl;
        FragmentSFHomeWithoutDoodleBinding fragmentSFHomeWithoutDoodleBinding = this.viewBinding;
        if (fragmentSFHomeWithoutDoodleBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentSFHomeWithoutDoodleBinding = null;
        }
        LottieAnimationView homelottie = fragmentSFHomeWithoutDoodleBinding.homelottie;
        Intrinsics.checkNotNullExpressionValue(homelottie, "homelottie");
        if (festiveLottieUrl != null) {
            try {
                if (festiveLottieUrl.length() != 0) {
                    this.activeFestiveLottieUrl = festiveLottieUrl;
                    yMVQOf(festiveLottieUrl);
                    return;
                }
            } catch (Exception e10) {
                lLgL3XS(homelottie);
                e10.getMessage();
                return;
            }
        }
        lLgL3XS(homelottie);
    }

    public final void mJBedtH(final HomeFragmentSearchComposeView searchComposeView) {
        Object objM429constructorimpl;
        if (searchComposeView != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(requireActivity());
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m435isFailureimpl(objM429constructorimpl)) {
                objM429constructorimpl = null;
            }
            FragmentActivity fragmentActivity = (FragmentActivity) objM429constructorimpl;
            if (fragmentActivity == null) {
                Activity hostActivity = CustomActionHelper.INSTANCE.getHostActivity(searchComposeView.getContext(), getCustomAction());
                Intrinsics.checkNotNull(hostActivity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                fragmentActivity = (FragmentActivity) hostActivity;
            }
            searchComposeView.setHostActivity(fragmentActivity);
        }
        if (searchComposeView != null) {
            searchComposeView.setViewModel(gwhB7FAW());
        }
        if (searchComposeView != null) {
            searchComposeView.setEventListener(this);
        }
        LogUtils.d("HOME_SEARCH_TAB", "setupSearchComponent");
        if (searchComposeView != null) {
            searchComposeView.osx7Pl0E();
        }
        gwhB7FAW().getVoiceSearchLiveData().observe(getViewLifecycleOwner(), new RFQ3AA8(new Function1() { // from class: net.one97.paytm.homepage.fragment.SiyNFU
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LV4CzgpJ.rqyBw(searchComposeView, this, (net.one97.paytm.searchv2.voicesearch.LNd998w) obj);
            }
        }));
        gwhB7FAW().getSearchPlaceHolderLiveData().observe(getViewLifecycleOwner(), new RFQ3AA8(new Function1() { // from class: net.one97.paytm.homepage.fragment.UhFXwfhx
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LV4CzgpJ.mdS92mg(searchComposeView, this, (net.one97.storefront.modal.sfcommon.View) obj);
            }
        }));
    }

    public final void mbuuN(String[] gradientColors, View toolbar) {
        ArrayList arrayList = new ArrayList();
        if (gradientColors != null) {
            for (String str : gradientColors) {
                arrayList.add(Integer.valueOf(SFSColorUtils.getParsedColor(str, toolbar.getContext(), p229he.LNd998w.badge_text_color)));
            }
        }
        arrayList.size();
        CollectionsKt.toIntArray(arrayList);
        arrayList.toString();
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, CollectionsKt.toIntArray(arrayList));
        gradientDrawable.setCornerRadius(0.0f);
        toolbar.setBackground(gradientDrawable);
    }

    public final void nOI7fwKu() {
        this.festiveLottieLoadInFlightUrl = null;
        this.activeFestiveLottieUrl = null;
        this.totalScrollY = 0;
        if (yNamUCt()) {
            FragmentSFHomeWithoutDoodleBinding fragmentSFHomeWithoutDoodleBinding = this.viewBinding;
            if (fragmentSFHomeWithoutDoodleBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                fragmentSFHomeWithoutDoodleBinding = null;
            }
            LottieAnimationView lottieAnimationView = fragmentSFHomeWithoutDoodleBinding.homelottie;
            if (lottieAnimationView != null) {
                lottieAnimationView.removeAllAnimatorListeners();
                lottieAnimationView.cancelAnimation();
                lottieAnimationView.clearAnimation();
                lottieAnimationView.setVisibility(8);
                lottieAnimationView.setTag(null);
            }
        }
    }

    @Override // net.one97.paytm.homepage.fragment.SFHomeFragment
    public View odvXYK9() {
        FragmentSFHomeWithoutDoodleBinding fragmentSFHomeWithoutDoodleBinding = this.viewBinding;
        if (fragmentSFHomeWithoutDoodleBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentSFHomeWithoutDoodleBinding = null;
        }
        View root = fragmentSFHomeWithoutDoodleBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // net.one97.paytm.homepage.fragment.SFHomeFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        this.festiveLottieLoadGeneration++;
        this.festiveLottieLoadInFlightUrl = null;
        super.onDestroy();
        this.pendingRefreshOperations.clear();
        net.one97.paytm.homepage.helper.AAnYcst aAnYcst = this.collapsibleHeaderController;
        if (aAnYcst != null) {
            aAnYcst.ivfTYNl();
        }
        this.collapsibleHeaderController = null;
    }

    @Override // net.one97.paytm.homepage.fragment.SFHomeFragment
    public androidx.databinding.VI3TfJlk q5Y9H(LayoutInflater inflater, ViewGroup container) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewEszJ2B0a = net.one97.paytm.homepage.helper.LksRT6.eszJ2B0a.eszJ2B0a();
        FragmentSFHomeWithoutDoodleBinding fragmentSFHomeWithoutDoodleBindingG8EgkExf = viewEszJ2B0a != null ? (FragmentSFHomeWithoutDoodleBinding) androidx.databinding.W7Cnq5.eszJ2B0a(viewEszJ2B0a) : null;
        Objects.toString(fragmentSFHomeWithoutDoodleBindingG8EgkExf);
        if (fragmentSFHomeWithoutDoodleBindingG8EgkExf == null) {
            fragmentSFHomeWithoutDoodleBindingG8EgkExf = g8EgkExf(inflater, p229he.GU39Hcg.fragment_s_f_home_without_doodle, container, false);
        }
        this.viewBinding = fragmentSFHomeWithoutDoodleBindingG8EgkExf;
        nOI7fwKu();
        return fragmentSFHomeWithoutDoodleBindingG8EgkExf;
    }

    public final void qDCNjkJ(final Nd.AAnYcst homeHeaderStatus) {
        View view;
        if (isAdded() && (view = getView()) != null) {
            view.post(new Runnable() { // from class: net.one97.paytm.homepage.fragment.MHwrO
                @Override // java.lang.Runnable
                public final void run() {
                    LV4CzgpJ.kdI4ea(this.njNibPNp, homeHeaderStatus);
                }
            });
        }
    }

    @Override // net.one97.paytm.homepage.fragment.SFHomeFragment
    public void qkdRjZYW() {
        int iEszJ2B0a = Ac.XbU7b.eszJ2B0a.eszJ2B0a(getContext(), false);
        View viewCCskHr = cCskHr();
        ViewGroup.LayoutParams layoutParams = viewCCskHr.getLayoutParams();
        layoutParams.height = iEszJ2B0a;
        viewCCskHr.setLayoutParams(layoutParams);
        FragmentSFHomeWithoutDoodleBinding fragmentSFHomeWithoutDoodleBinding = this.viewBinding;
        if (fragmentSFHomeWithoutDoodleBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentSFHomeWithoutDoodleBinding = null;
        }
        CollapsingToolbarLayout homeCollapsingToolbar = fragmentSFHomeWithoutDoodleBinding.homeCollapsingToolbar;
        Intrinsics.checkNotNullExpressionValue(homeCollapsingToolbar, "homeCollapsingToolbar");
        homeCollapsingToolbar.setPadding(homeCollapsingToolbar.getPaddingLeft(), iEszJ2B0a, homeCollapsingToolbar.getPaddingRight(), homeCollapsingToolbar.getPaddingBottom());
        wYeeGE(false);
    }

    public final void qrY1AA(Nd.AAnYcst homeHeaderStatus) {
        LinearLayout linearLayout;
        AppCompatImageView searchIcon = zYSqZs0r().searchIcon;
        Intrinsics.checkNotNullExpressionValue(searchIcon, "searchIcon");
        AppCompatImageView updateIconHome = zYSqZs0r().updateIconHome;
        Intrinsics.checkNotNullExpressionValue(updateIconHome, "updateIconHome");
        LinearLayout llHeaderPill = zYSqZs0r().llHeaderPill;
        Intrinsics.checkNotNullExpressionValue(llHeaderPill, "llHeaderPill");
        kXjdq(searchIcon, updateIconHome, llHeaderPill, true);
        zYSqZs0r().llHeaderPill.setVisibility(0);
        zYSqZs0r().updateIconHome.setVisibility(8);
        zYSqZs0r().notiCircle.setVisibility(8);
        final Item itemAXYSYCVY = homeHeaderStatus.aXYSYCVY();
        int i10 = p229he.XbU7b.home_gold_coin;
        Context context = getContext();
        if (context != null) {
            WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
            LinearLayout llHeaderPill2 = zYSqZs0r().llHeaderPill;
            Intrinsics.checkNotNullExpressionValue(llHeaderPill2, "llHeaderPill");
            Float fValueOf = Float.valueOf(30.0f);
            Float fValueOf2 = Float.valueOf(30.0f);
            Float fValueOf3 = Float.valueOf(30.0f);
            Float fValueOf4 = Float.valueOf(30.0f);
            Integer numValueOf = Integer.valueOf(p497q7.LNd998w.osx7Pl0E(1));
            Integer numValueOf2 = Integer.valueOf(net.one97.paytm.utils.ROakya.resolveColor$default(net.one97.paytm.utils.ROakya.TRANSPARENT, context, p229he.LNd998w.color_D79101, null, 4, null));
            net.one97.paytm.utils.ROakya rOakya = net.one97.paytm.utils.ROakya.SURFACE_1;
            int i11 = p229he.LNd998w.white;
            widgetUtil.setItemBgAndRadiusV2(itemAXYSYCVY, context, llHeaderPill2, fValueOf, fValueOf2, fValueOf3, fValueOf4, numValueOf, numValueOf2, net.one97.paytm.utils.ROakya.resolveColor$default(rOakya, context, i11, null, 4, null));
            Drawable background = zYSqZs0r().llHeaderPill.getBackground();
            GradientDrawable gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : null;
            if (gradientDrawable != null) {
                Item.LayoutData layout = itemAXYSYCVY.getLayout();
                gradientDrawable.setColor(ColorStateList.valueOf(rOakya.resolveColor(context, i11, layout != null ? layout.getBgColor() : null)));
            }
        }
        AppCompatImageView ivHeaderPill = zYSqZs0r().ivHeaderPill;
        Intrinsics.checkNotNullExpressionValue(ivHeaderPill, "ivHeaderPill");
        rgYE3AU(i10, itemAXYSYCVY, ivHeaderPill, 0);
        Intrinsics.checkNotNull(itemAXYSYCVY);
        wrHAsM(itemAXYSYCVY);
        SfToolBarLytBinding sfToolBarLytBindingZYSqZs0r = zYSqZs0r();
        if (sfToolBarLytBindingZYSqZs0r == null || (linearLayout = sfToolBarLytBindingZYSqZs0r.llHeaderPill) == null) {
            return;
        }
        linearLayout.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.homepage.fragment.DuA2vx
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LV4CzgpJ.vA0H4HRl(this.njNibPNp, itemAXYSYCVY, view);
            }
        });
    }

    public final void rYNpbJ(IGAHandlerListener gaListener, Item item, int position) {
        if (item == null || position < 0) {
            return;
        }
        if (item.isCacheResponse()) {
            HashMap<Object, Object> stateMap = item.getStateMap();
            Intrinsics.checkNotNullExpressionValue(stateMap, "getStateMap(...)");
            stateMap.put(SFConstants.SHOULD_FIRE_CACHE_IMPRESSION, Boolean.TRUE);
        }
        gaListener.fireImpression(Wl27nX2.eszJ2B0a(item), position);
    }

    public final void rZCVM1(Nd.AAnYcst homeHeaderStatus) {
        Intrinsics.checkNotNullParameter(homeHeaderStatus, "homeHeaderStatus");
        if (!homeHeaderStatus.jAM6dcNA()) {
            if (!this.headerRightIconsRenderedFromCache) {
                zwL9Fxol(homeHeaderStatus);
            }
            qDCNjkJ(homeHeaderStatus);
            g0OIq(homeHeaderStatus);
            return;
        }
        if (homeHeaderStatus.aXYSYCVY() != null) {
            qrY1AA(homeHeaderStatus);
        } else {
            aNPWkna(homeHeaderStatus);
        }
        Item itemUYRSwDm = homeHeaderStatus.uYRSwDm();
        Item itemAXYSYCVY = homeHeaderStatus.aXYSYCVY();
        homeHeaderStatus.mTWLV();
        Objects.toString(itemUYRSwDm);
        Objects.toString(itemAXYSYCVY);
        if (homeHeaderStatus.uYRSwDm() != null) {
            xzF9ps();
            k2DqOkZ(homeHeaderStatus);
        } else {
            cwiN8(homeHeaderStatus);
        }
        this.headerRightIconsRenderedFromCache = true;
        g0OIq(homeHeaderStatus);
    }

    @Override // net.one97.paytm.homepage.fragment.SFHomeFragment, net.one97.storefront.client.internal.HomeFluxActions
    public void refreshWidgetLocally(String viewTag, String itemTag) {
        String str;
        HashSet hashSet = new HashSet();
        if (viewTag != null) {
            str = viewTag;
            List listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{","}, false, 0, 6, (Object) null);
            if (listSplit$default != null) {
                Iterator it2 = listSplit$default.iterator();
                while (it2.hasNext()) {
                    hashSet.add((String) it2.next());
                }
            }
        } else {
            str = viewTag;
        }
        hashSet.toString();
        hashSet.toString();
        Nd.AAnYcst aAnYcst = (Nd.AAnYcst) gwhB7FAW().getHomeHeaderStatusLiveData().getValue();
        Item itemAXYSYCVY = aAnYcst != null ? aAnYcst.aXYSYCVY() : null;
        Objects.toString(aAnYcst);
        Objects.toString(itemAXYSYCVY);
        if (aAnYcst == null) {
            if (str == null || str.length() == 0 || itemTag == null || itemTag.length() == 0) {
                return;
            }
            HashMap map = this.pendingRefreshOperations;
            Object arrayList = map.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList();
                map.put(str, arrayList);
            }
            List list = (List) arrayList;
            if (list.contains(itemTag)) {
                return;
            }
            list.add(itemTag);
            return;
        }
        final Item itemAXYSYCVY2 = aAnYcst.aXYSYCVY();
        if (itemAXYSYCVY2 == null || itemAXYSYCVY2.getViewTag() == null || !hashSet.contains(itemAXYSYCVY2.getViewTag()) || itemTag == null || itemTag.length() == 0 || !Intrinsics.areEqual(itemTag, itemAXYSYCVY2.getTag())) {
            return;
        }
        Object verticalData = SFCacheUtils.INSTANCE.getVerticalData(itemTag);
        Objects.toString(verticalData);
        if (verticalData instanceof String) {
            HashMap<Object, Object> stateMap = itemAXYSYCVY2.getStateMap();
            Intrinsics.checkNotNullExpressionValue(stateMap, "getStateMap(...)");
            stateMap.put(itemAXYSYCVY2.getTag(), verticalData);
            Task.runOnMainThread(new Runnable() { // from class: net.one97.paytm.homepage.fragment.Sk4GIh
                @Override // java.lang.Runnable
                public final void run() {
                    LV4CzgpJ.zDkyyb(this.njNibPNp, itemAXYSYCVY2);
                }
            });
        }
    }

    public final void rgYE3AU(final int fallbackIcon, final Item headerIconItem, final AppCompatImageView imageView, final int iconIndex) {
        String str;
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        String str2 = headerIconItem != null ? headerIconItem.getmImageUrl() : null;
        final String str3 = "isCache_" + isCacheResponse() + "_" + str2;
        imageView.setTag(str3);
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        if (headerIconItem != null && (str = headerIconItem.getmImageUrl()) != null && str.length() != 0) {
            View view = getView();
            if (view != null) {
                view.post(new Runnable() { // from class: net.one97.paytm.homepage.fragment.ArqY6z
                    @Override // java.lang.Runnable
                    public final void run() {
                        LV4CzgpJ.wdKERGIE(this.njNibPNp, headerIconItem, iconIndex, imageView, str3, booleanRef, fallbackIcon);
                    }
                });
                return;
            }
            return;
        }
        booleanRef.element = false;
        if (p497q7.Lx1jI.rJZoEBN(getContext())) {
            if (!StringsKt.equals("PAYTM_GOLD_COINS", headerIconItem != null ? headerIconItem.getTag() : null, true)) {
                imageView.setVisibility(8);
                return;
            }
        }
        imageView.setImageResource(fallbackIcon);
        imageView.setVisibility(0);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.homepage.fragment.ANdw3bYe
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LV4CzgpJ.bfpHpoJ8(iconIndex, headerIconItem, this, view2);
            }
        });
    }

    @Override // net.one97.paytm.homepage.fragment.SFHomeFragment
    public void rqdlQdup(Nd.AAnYcst homeHeaderStatus) {
        Intrinsics.checkNotNullParameter(homeHeaderStatus, "homeHeaderStatus");
        homeHeaderStatus.jAM6dcNA();
        net.one97.storefront.modal.sfcommon.View viewQ1ORKN = homeHeaderStatus.q1ORKN();
        homeHeaderStatus.rtsRj();
        homeHeaderStatus.toString();
        Objects.toString(viewQ1ORKN);
        getAi.protectt.app.security.attestation.RkpDetection.RKP_TAG java.lang.String();
        homeHeaderStatus.jAM6dcNA();
        Objects.toString(homeHeaderStatus.oZ7qYn());
        rZCVM1(homeHeaderStatus);
        t9z87atr(homeHeaderStatus);
        if (!gwhB7FAW().jeZdGEk()) {
            fmcFfo9().aaT6EaG(true);
        }
        rhd4zG(homeHeaderStatus);
        Item itemOZ7qYn = homeHeaderStatus.oZ7qYn();
        FragmentSFHomeWithoutDoodleBinding fragmentSFHomeWithoutDoodleBinding = null;
        String str = SFConstants.UI_TYPE_DARK;
        if (itemOZ7qYn != null) {
            String strELbhX59K = homeHeaderStatus.eLbhX59K();
            if (strELbhX59K.length() == 0) {
                strELbhX59K = SFConstants.UI_TYPE_DARK;
            }
            boolean zEquals = strELbhX59K.equals("light");
            SfToolBarLytBinding sfToolBarLytBindingZYSqZs0r = zYSqZs0r();
            twGkNBv(itemOZ7qYn, zEquals, sfToolBarLytBindingZYSqZs0r != null ? sfToolBarLytBindingZYSqZs0r.homeLogo : null);
        }
        FragmentSFHomeWithoutDoodleBinding fragmentSFHomeWithoutDoodleBinding2 = this.viewBinding;
        if (fragmentSFHomeWithoutDoodleBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        } else {
            fragmentSFHomeWithoutDoodleBinding = fragmentSFHomeWithoutDoodleBinding2;
        }
        CoordinatorLayout accParentLayout = fragmentSFHomeWithoutDoodleBinding.accParentLayout;
        Intrinsics.checkNotNullExpressionValue(accParentLayout, "accParentLayout");
        String strELbhX59K2 = homeHeaderStatus.eLbhX59K();
        if (strELbhX59K2.length() != 0) {
            str = strELbhX59K2;
        }
        h0HAf(homeHeaderStatus, accParentLayout, str.equals("light"));
        aecFh();
    }

    public final void sok4x7sr(HomeFragmentSearchComposeView searchComposeView, net.one97.storefront.modal.sfcommon.View view) {
        BUkEd.AAnYcst aAnYcst;
        String string;
        String str;
        BUkEd.AAnYcst aAnYcst2;
        String string2;
        String str2;
        String string3;
        String str3;
        String verticalText1;
        String verticalText2;
        String string4;
        Properties properties = view.getProperties();
        Item itemAXYSYCVY = net.one97.paytm.searchv2.utils.Bv3FS.eszJ2B0a.aXYSYCVY(view);
        String str4 = "";
        if (view.getProperties() == null || view.getProperties().getVerticalProperties() == null) {
            if (itemAXYSYCVY == null || (str = itemAXYSYCVY.getmName()) == null || str.length() == 0) {
                Context context = getContext();
                if (context != null && (string = context.getString(p229he.JQAVH.jr_search_for_contacts_to_pay)) != null) {
                    str4 = string;
                }
                aAnYcst = new BUkEd.AAnYcst(str4);
            } else {
                String str5 = itemAXYSYCVY.getmName();
                Intrinsics.checkNotNullExpressionValue(str5, "getmName(...)");
                aAnYcst = new BUkEd.AAnYcst(str5);
            }
            searchComposeView.setSearchPlaceholder(aAnYcst);
            Unit unit = Unit.INSTANCE;
            return;
        }
        SFJsonObject verticalProperties = properties.getVerticalProperties();
        Object obj = verticalProperties.get("rollable_text_collapsed_only");
        boolean z10 = false;
        if (obj != null && (string4 = obj.toString()) != null && StringsKt.equals(string4, "true", true)) {
            z10 = true;
        }
        searchComposeView.setRollerCollapsedOnly(z10);
        ArrayList arrayList = new ArrayList();
        String verticalText3 = properties.getVerticalText2();
        if (verticalText3 != null && verticalText3.length() != 0) {
            String verticalText4 = properties.getVerticalText2();
            Intrinsics.checkNotNullExpressionValue(verticalText4, "getVerticalText2(...)");
            List listSplit$default = StringsKt.split$default((CharSequence) verticalText4, new String[]{"|"}, false, 0, 6, (Object) null);
            arrayList = listSplit$default instanceof ArrayList ? (ArrayList) listSplit$default : null;
        }
        ArrayList arrayList2 = arrayList;
        if (!verticalProperties.containsKey("suggestion_type")) {
            String verticalText5 = properties.getVerticalText1();
            if (verticalText5 != null && verticalText5.length() != 0) {
                String verticalText6 = properties.getVerticalText1();
                Intrinsics.checkNotNullExpressionValue(verticalText6, "getVerticalText1(...)");
                aAnYcst2 = new BUkEd.AAnYcst(verticalText6);
            } else if (itemAXYSYCVY == null || (str2 = itemAXYSYCVY.getmName()) == null || str2.length() == 0) {
                Context context2 = getContext();
                if (context2 != null && (string2 = context2.getString(p229he.JQAVH.jr_search_for_contacts_to_pay)) != null) {
                    str4 = string2;
                }
                aAnYcst2 = new BUkEd.AAnYcst(str4);
            } else {
                String str6 = itemAXYSYCVY.getmName();
                Intrinsics.checkNotNullExpressionValue(str6, "getmName(...)");
                aAnYcst2 = new BUkEd.AAnYcst(str6);
            }
            searchComposeView.setSearchPlaceholder(aAnYcst2);
            Unit unit2 = Unit.INSTANCE;
            return;
        }
        Object obj2 = verticalProperties.get("suggestion_type");
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
        String str7 = (String) obj2;
        if (str7.equals(yc.AAnYcst.N1vNRFSd.MY3jR.SUGGESTION_TYPE_FIXED.getValue()) && (verticalText2 = properties.getVerticalText1()) != null && verticalText2.length() != 0) {
            String verticalText7 = properties.getVerticalText1();
            Intrinsics.checkNotNullExpressionValue(verticalText7, "getVerticalText1(...)");
            searchComposeView.setSearchPlaceholder(new BUkEd.AAnYcst(verticalText7));
            Unit unit3 = Unit.INSTANCE;
            return;
        }
        if (str7.equals(yc.AAnYcst.N1vNRFSd.MY3jR.SUGGESTION_TYPE_PARTIAL.getValue()) && (verticalText1 = properties.getVerticalText1()) != null && verticalText1.length() != 0 && arrayList2 != null && (!arrayList2.isEmpty())) {
            String verticalText8 = properties.getVerticalText1();
            Intrinsics.checkNotNullExpressionValue(verticalText8, "getVerticalText1(...)");
            searchComposeView.setSearchPlaceholder(new BUkEd.RFQ3AA8(verticalText8, arrayList2, 0L, 0, 12, null));
            Unit unit4 = Unit.INSTANCE;
            return;
        }
        if (str7.equals(yc.AAnYcst.N1vNRFSd.MY3jR.SUGGESTION_TYPE_FULL.getValue()) && arrayList2 != null && (!arrayList2.isEmpty())) {
            searchComposeView.setSearchPlaceholder(new BUkEd.MY3jR(arrayList2, 0L, 0, 6, null));
            Unit unit5 = Unit.INSTANCE;
            return;
        }
        if (itemAXYSYCVY != null && (str3 = itemAXYSYCVY.getmName()) != null && str3.length() != 0) {
            String str8 = itemAXYSYCVY.getmName();
            Intrinsics.checkNotNullExpressionValue(str8, "getmName(...)");
            new BUkEd.AAnYcst(str8);
        } else {
            Context context3 = getContext();
            if (context3 != null && (string3 = context3.getString(p229he.JQAVH.jr_search_for_contacts_to_pay)) != null) {
                str4 = string3;
            }
            new BUkEd.AAnYcst(str4);
        }
    }

    public final void txqA9ZTR(Nd.AAnYcst homeHeaderStatus) {
        int i10;
        Item itemYxejkub = homeHeaderStatus.yxejkub();
        String strELbhX59K = homeHeaderStatus.eLbhX59K();
        if (strELbhX59K.length() == 0) {
            strELbhX59K = SFConstants.UI_TYPE_DARK;
        }
        boolean zEquals = strELbhX59K.equals("light");
        if (!zEquals || isDarkMode()) {
            i10 = zEquals ? p229he.XbU7b.search_home_icon_white : p229he.XbU7b.search_home_icon_white;
        } else {
            i10 = p229he.XbU7b.home_revamp_v3_search_icon;
        }
        zYSqZs0r().searchIcon.setVisibility(0);
        AppCompatImageView searchIcon = zYSqZs0r().searchIcon;
        Intrinsics.checkNotNullExpressionValue(searchIcon, "searchIcon");
        rgYE3AU(i10, itemYxejkub, searchIcon, 1);
    }

    @Override // net.one97.paytm.homepage.fragment.SFHomeFragment
    public androidx.databinding.Gyx10a uGqEAGg() {
        FragmentSFHomeWithoutDoodleBinding fragmentSFHomeWithoutDoodleBinding = this.viewBinding;
        if (fragmentSFHomeWithoutDoodleBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentSFHomeWithoutDoodleBinding = null;
        }
        androidx.databinding.Gyx10a vsNoNetwork = fragmentSFHomeWithoutDoodleBinding.vsNoNetwork;
        Intrinsics.checkNotNullExpressionValue(vsNoNetwork, "vsNoNetwork");
        return vsNoNetwork;
    }

    public final void uP9bqA() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            Intent intent = activity.getIntent();
            if (intent != null) {
                intent.setFlags(0);
                intent.replaceExtras(new Bundle());
                p574sp.AAnYcst.aXYSYCVY(getContext(), Ac.RFQ3AA8.GTM_VALUE_HOME_WIDGET_EVENT_CATEGORY, "update_section_clicked", Ac.RFQ3AA8.GTM_VALUE_HOME_WIDGET_EVENT_CATEGORY);
                intent.putExtra("home_chat_click", true);
                intent.putExtra(p497q7.SFMiYa.EXTRA_OPEN_GAME_FEED_TAB, true);
            } else {
                intent = null;
            }
            activity.startActivity(intent);
        }
    }

    public final RVm1H ugsgC7VP() {
        return new AAnYcst();
    }

    @Override // net.one97.paytm.homepage.fragment.SFHomeFragment
    public View v0f69u99() {
        FragmentSFHomeWithoutDoodleBinding fragmentSFHomeWithoutDoodleBinding = this.viewBinding;
        if (fragmentSFHomeWithoutDoodleBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentSFHomeWithoutDoodleBinding = null;
        }
        FrameLayout launchTimeView = fragmentSFHomeWithoutDoodleBinding.launchTimeView;
        Intrinsics.checkNotNullExpressionValue(launchTimeView, "launchTimeView");
        return launchTimeView;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void wYeeGE(boolean showSearchHeader) {
        if (yNamUCt()) {
            SfToolBarLytBinding sfToolBarLytBindingZYSqZs0r = zYSqZs0r();
            final ConstraintLayout accRootHeader = sfToolBarLytBindingZYSqZs0r.accRootHeader;
            Intrinsics.checkNotNullExpressionValue(accRootHeader, "accRootHeader");
            ConstraintLayout toolbarStaticRow = sfToolBarLytBindingZYSqZs0r.toolbarStaticRow;
            Intrinsics.checkNotNullExpressionValue(toolbarStaticRow, "toolbarStaticRow");
            int dimensionPixelSize = getResources().getDimensionPixelSize(showSearchHeader ? p229he.N1vNRFSd.home_header_static_row_height : p229he.N1vNRFSd.dimen_56dp);
            ViewGroup.LayoutParams layoutParams = toolbarStaticRow.getLayoutParams();
            FragmentSFHomeWithoutDoodleBinding fragmentSFHomeWithoutDoodleBinding = null;
            ConstraintLayout.LayoutParams layoutParams2 = layoutParams instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 != null && ((ViewGroup.MarginLayoutParams) layoutParams2).height != dimensionPixelSize) {
                ((ViewGroup.MarginLayoutParams) layoutParams2).height = dimensionPixelSize;
                toolbarStaticRow.setLayoutParams(layoutParams2);
            }
            toolbarStaticRow.setMinHeight(dimensionPixelSize);
            toolbarStaticRow.setMaxHeight(dimensionPixelSize);
            int dimensionPixelSize2 = showSearchHeader ? getResources().getDimensionPixelSize(p229he.N1vNRFSd.home_header_search_horizontal_margin) : 0;
            int dimensionPixelSize3 = showSearchHeader ? getResources().getDimensionPixelSize(p229he.N1vNRFSd.home_header_search_top_margin) : 0;
            int dimensionPixelSize4 = showSearchHeader ? getResources().getDimensionPixelSize(p229he.N1vNRFSd.home_header_search_bottom_margin) : 0;
            View viewH4cIzD = h4cIzD(sfToolBarLytBindingZYSqZs0r);
            if (viewH4cIzD != null) {
                ViewGroup.LayoutParams layoutParams3 = viewH4cIzD.getLayoutParams();
                ConstraintLayout.LayoutParams layoutParams4 = layoutParams3 instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams3 : null;
                if (layoutParams4 != null && (((ViewGroup.MarginLayoutParams) layoutParams4).topMargin != dimensionPixelSize3 || ((ViewGroup.MarginLayoutParams) layoutParams4).bottomMargin != dimensionPixelSize4 || layoutParams4.getMarginStart() != dimensionPixelSize2 || layoutParams4.getMarginEnd() != dimensionPixelSize2)) {
                    ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin = dimensionPixelSize3;
                    ((ViewGroup.MarginLayoutParams) layoutParams4).bottomMargin = dimensionPixelSize4;
                    layoutParams4.setMarginStart(dimensionPixelSize2);
                    layoutParams4.setMarginEnd(dimensionPixelSize2);
                    viewH4cIzD.setLayoutParams(layoutParams4);
                }
            }
            int dimensionPixelSize5 = showSearchHeader ? getResources().getDimensionPixelSize(p229he.N1vNRFSd.dimen_4dp) : 0;
            if (accRootHeader.getPaddingBottom() != dimensionPixelSize5) {
                accRootHeader.setPadding(accRootHeader.getPaddingLeft(), accRootHeader.getPaddingTop(), accRootHeader.getPaddingRight(), dimensionPixelSize5);
            }
            int iEszJ2B0a = Ac.XbU7b.eszJ2B0a.eszJ2B0a(getContext(), false);
            int dimensionPixelSize6 = getResources().getDimensionPixelSize(p229he.N1vNRFSd.dimen_3dp) + dimensionPixelSize + dimensionPixelSize5;
            FragmentSFHomeWithoutDoodleBinding fragmentSFHomeWithoutDoodleBinding2 = this.viewBinding;
            if (fragmentSFHomeWithoutDoodleBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                fragmentSFHomeWithoutDoodleBinding2 = null;
            }
            fragmentSFHomeWithoutDoodleBinding2.homeCollapsingToolbar.setMinimumHeight(iEszJ2B0a + dimensionPixelSize6);
            FragmentSFHomeWithoutDoodleBinding fragmentSFHomeWithoutDoodleBinding3 = this.viewBinding;
            if (fragmentSFHomeWithoutDoodleBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                fragmentSFHomeWithoutDoodleBinding3 = null;
            }
            View view = fragmentSFHomeWithoutDoodleBinding3.topTransparentOverlay;
            FragmentSFHomeWithoutDoodleBinding fragmentSFHomeWithoutDoodleBinding4 = this.viewBinding;
            if (fragmentSFHomeWithoutDoodleBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                fragmentSFHomeWithoutDoodleBinding4 = null;
            }
            ViewGroup.LayoutParams layoutParams5 = fragmentSFHomeWithoutDoodleBinding4.topTransparentOverlay.getLayoutParams();
            layoutParams5.height = dimensionPixelSize6;
            view.setLayoutParams(layoutParams5);
            accRootHeader.requestLayout();
            FragmentSFHomeWithoutDoodleBinding fragmentSFHomeWithoutDoodleBinding5 = this.viewBinding;
            if (fragmentSFHomeWithoutDoodleBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            } else {
                fragmentSFHomeWithoutDoodleBinding = fragmentSFHomeWithoutDoodleBinding5;
            }
            fragmentSFHomeWithoutDoodleBinding.homeAppBar.requestLayout();
            if (showSearchHeader) {
                accRootHeader.post(new Runnable() { // from class: net.one97.paytm.homepage.fragment.S104V
                    @Override // java.lang.Runnable
                    public final void run() {
                        LV4CzgpJ.rtRdDa(this.njNibPNp, accRootHeader);
                    }
                });
            }
        }
    }

    public final void wrHAsM(Item goldCoinItem) {
        Object obj = goldCoinItem.getStateMap().get(goldCoinItem.getTag());
        String str = obj instanceof String ? (String) obj : null;
        if (str == null || str.length() == 0) {
            goldCoinItem.getTag();
            zYSqZs0r().tvHeaderPill.setVisibility(8);
            zYSqZs0r().tvHeaderPill.setText("");
        } else if (zYSqZs0r().tvHeaderPill.getTag() == null || !zYSqZs0r().tvHeaderPill.getTag().equals(str)) {
            goldCoinItem.getTag();
            zYSqZs0r().tvHeaderPill.setVisibility(0);
            zYSqZs0r().tvHeaderPill.setTag(str);
            zYSqZs0r().tvHeaderPill.setText(StringUtils.formatIndianNumber(str));
        }
        Context context = getContext();
        if (context != null) {
            zYSqZs0r().tvHeaderPill.setTextColor(net.one97.paytm.utils.ROakya.resolveColor$default(net.one97.paytm.utils.ROakya.TEXT_NEUTRAL_MODERATE, context, p229he.LNd998w.color_101010, null, 4, null));
        }
    }

    public final void x9HKE() {
        if (gwhB7FAW().getNet.one97.paytm.auth.OAuthDataProviderImpl.IS_DARK_MODE java.lang.String()) {
            this.headerColor = new String[]{"#000000", "#000000", "#000000"};
        } else {
            this.headerColor = new String[]{"#F5F5F5", "#F5F5F5", "#F5F5F5"};
        }
        String[] strArr = this.headerColor;
        if (strArr != null) {
            fXes1Jl(strArr);
        }
    }

    public final void xzF9ps() {
        androidx.databinding.Gyx10a gyx10a;
        SfToolBarLytBinding sfToolBarLytBindingZYSqZs0r = zYSqZs0r();
        Objects.toString(sfToolBarLytBindingZYSqZs0r);
        HomeFragmentSearchComposeView homeFragmentSearchComposeView = null;
        if (sfToolBarLytBindingZYSqZs0r != null && (gyx10a = sfToolBarLytBindingZYSqZs0r.searchHeaderStub) != null) {
            Objects.toString(gyx10a.rjljd6i());
            if (gyx10a.rjljd6i() != null) {
                ViewStub viewStubRjljd6i = gyx10a.rjljd6i();
                View viewInflate = viewStubRjljd6i != null ? viewStubRjljd6i.inflate() : null;
                if (viewInflate instanceof HomeFragmentSearchComposeView) {
                    homeFragmentSearchComposeView = (HomeFragmentSearchComposeView) viewInflate;
                }
            } else {
                View viewFindViewById = sfToolBarLytBindingZYSqZs0r.getRoot().findViewById(p229he.W7Cnq5.searchHeader);
                if (viewFindViewById instanceof HomeFragmentSearchComposeView) {
                    homeFragmentSearchComposeView = (HomeFragmentSearchComposeView) viewFindViewById;
                }
            }
        }
        Objects.toString(homeFragmentSearchComposeView);
        mJBedtH(homeFragmentSearchComposeView);
        yfbtP4sn(homeFragmentSearchComposeView);
    }

    public final void yMVQOf(final String url) {
        if (yNamUCt()) {
            FragmentSFHomeWithoutDoodleBinding fragmentSFHomeWithoutDoodleBinding = this.viewBinding;
            if (fragmentSFHomeWithoutDoodleBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                fragmentSFHomeWithoutDoodleBinding = null;
            }
            final LottieAnimationView lottieAnimationView = fragmentSFHomeWithoutDoodleBinding.homelottie;
            if (lottieAnimationView == null) {
                return;
            }
            Runnable runnable = new Runnable() { // from class: net.one97.paytm.homepage.fragment.I8loLBkM
                @Override // java.lang.Runnable
                public final void run() {
                    LV4CzgpJ.xswJ7x(this.njNibPNp, lottieAnimationView, url);
                }
            };
            if (lottieAnimationView.isAttachedToWindow()) {
                lottieAnimationView.post(runnable);
            } else {
                lottieAnimationView.addOnAttachStateChangeListener(new LNd998w(lottieAnimationView, this, url, runnable));
            }
        }
    }

    @Override // net.one97.paytm.homepage.fragment.SFHomeFragment
    public boolean yNamUCt() {
        return this.viewBinding != null;
    }

    public final void yfbtP4sn(final HomeFragmentSearchComposeView searchHeader) {
        SfToolBarLytBinding sfToolBarLytBindingZYSqZs0r;
        Objects.toString(this.collapsibleHeaderController);
        Objects.toString(searchHeader);
        boolean z10 = searchHeader != null;
        f0T5LFUR(z10);
        if (this.collapsibleHeaderController == null && z10 && (sfToolBarLytBindingZYSqZs0r = zYSqZs0r()) != null) {
            net.one97.paytm.homepage.helper.AAnYcst aAnYcst = new net.one97.paytm.homepage.helper.AAnYcst(sfToolBarLytBindingZYSqZs0r);
            FragmentSFHomeWithoutDoodleBinding fragmentSFHomeWithoutDoodleBinding = this.viewBinding;
            if (fragmentSFHomeWithoutDoodleBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                fragmentSFHomeWithoutDoodleBinding = null;
            }
            AppBarLayout homeAppBar = fragmentSFHomeWithoutDoodleBinding.homeAppBar;
            Intrinsics.checkNotNullExpressionValue(homeAppBar, "homeAppBar");
            aAnYcst.eLbhX59K(homeAppBar);
            this.collapsibleHeaderController = aAnYcst;
            aAnYcst.rjljd6i(new Function1() { // from class: net.one97.paytm.homepage.fragment.EzDLb
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LV4CzgpJ.m7v1O(searchHeader, ((Float) obj).floatValue());
                }
            });
        }
        net.one97.paytm.homepage.helper.AAnYcst aAnYcst2 = this.collapsibleHeaderController;
        if (aAnYcst2 != null) {
            aAnYcst2.osx7Pl0E(searchHeader);
        }
    }

    @Override // net.one97.paytm.homepage.fragment.SFHomeFragment
    public ViewGroup yxYvjLW() {
        FragmentSFHomeWithoutDoodleBinding fragmentSFHomeWithoutDoodleBinding = this.viewBinding;
        if (fragmentSFHomeWithoutDoodleBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentSFHomeWithoutDoodleBinding = null;
        }
        return fragmentSFHomeWithoutDoodleBinding.launchTimeView;
    }

    @Override // net.one97.paytm.homepage.fragment.SFHomeFragment
    public SfToolBarLytBinding zYSqZs0r() {
        getQ7.SFMiYa.CST_FRAGMENT_POSITION java.lang.String();
        FragmentSFHomeWithoutDoodleBinding fragmentSFHomeWithoutDoodleBinding = this.viewBinding;
        if (fragmentSFHomeWithoutDoodleBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentSFHomeWithoutDoodleBinding = null;
        }
        SfToolBarLytBinding accCommonToolbar = fragmentSFHomeWithoutDoodleBinding.accCommonToolbar;
        Intrinsics.checkNotNullExpressionValue(accCommonToolbar, "accCommonToolbar");
        return accCommonToolbar;
    }

    @Override // net.one97.paytm.homepage.fragment.SFHomeFragment
    public void zq6V6ss() {
        super.zq6V6ss();
    }

    public final void zwL9Fxol(Nd.AAnYcst homeHeaderStatus) {
        Nd.AAnYcst aAnYcst = new Nd.AAnYcst();
        aAnYcst.c1pvtY(homeHeaderStatus.eLbhX59K());
        aAnYcst.myMyVU(homeHeaderStatus.mTWLV());
        aNPWkna(aAnYcst);
        if (!Intrinsics.areEqual(homeHeaderStatus.mTWLV(), Boolean.TRUE)) {
            cwiN8(aAnYcst);
            return;
        }
        zYSqZs0r().searchIcon.setVisibility(8);
        f0T5LFUR(false);
        net.one97.paytm.homepage.helper.AAnYcst aAnYcst2 = this.collapsibleHeaderController;
        if (aAnYcst2 != null) {
            aAnYcst2.osx7Pl0E(null);
        }
        wYeeGE(false);
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class AAnYcst implements RVm1H {
        @Override // net.one97.paytm.design.element.RVm1H
        public void fgJ48(Function1 onPermissionResult) {
            Intrinsics.checkNotNullParameter(onPermissionResult, "onPermissionResult");
        }

        @Override // net.one97.paytm.design.element.RVm1H
        public void kOOHmYh(String text) {
            Intrinsics.checkNotNullParameter(text, "text");
        }

        @Override // net.one97.paytm.design.element.RVm1H
        public void sjlceay() {
        }

        @Override // net.one97.paytm.design.element.RVm1H
        public void wF4dOnYr() {
        }
    }

    @Override // net.one97.paytm.homepage.fragment.SFHomeFragment
    public void vxfwH() {
    }
}
