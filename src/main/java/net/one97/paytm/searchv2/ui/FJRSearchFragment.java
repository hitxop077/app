package net.one97.paytm.searchv2.ui;

import X7.bmQ.LXsi;
import Z1.RXa.UMYqOM;
import android.app.ActionBar;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.EY5bX;
import androidx.activity.ZKBAd;
import androidx.compose.ui.text.ECK8f;
import androidx.compose.ui.text.Kuh1mAB7;
import androidx.compose.ui.text.input.CWlPQz9u;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.IMpOqqn;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.RNKsLmd;
import androidx.lifecycle.RkdvoZ;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.NetworkCustomError;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.MNBnd;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.VX4rr;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.design.element.BUkEd;
import net.one97.paytm.design.element.IY86dI;
import net.one97.paytm.design.element.PaytmVoiceSearchConfiguration;
import net.one97.paytm.design.element.RVm1H;
import net.one97.paytm.landingpage.databinding.FragmentSearchV2Binding;
import net.one97.paytm.searchv2.customview.HomeSearchHeaderComposeView;
import net.one97.paytm.searchv2.viewmodel.SearchFragmentVM;
import net.one97.paytm.utils.ROakya;
import net.one97.storefront.client.SFContainer;
import net.one97.storefront.client.SFDataObserver;
import net.one97.storefront.client.SFLifeCycleDataModel;
import net.one97.storefront.client.SFRVHybridAdapter;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.common.StringUtils;
import net.one97.storefront.listeners.IGAEnableListener;
import net.one97.storefront.modal.SanitizedResponseModel;
import net.one97.storefront.modal.sfcommon.Accessibility;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.Properties;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.network.RequestType;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFPreInflateLayoutManager;
import net.one97.storefront.utils.SFSColorUtils;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.view.viewholder.SFBaseViewHolder;
import net.one97.storefront.widgets.blueprints.IWidgetProvider;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.PerfCustomizationListener;
import net.one97.storefront.widgets.callback.VerticalVHClickListener;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import net.one97.storefront.widgets.component.model.TooltipViewAddressModel;
import net.one97.storefront.widgets.component.tooltip.ITooltipManager;
import net.one97.storefront.widgets.component.tooltip.TooltipViewProvider;
import net.one97.storefront.widgets.providers.BaseWidgetProvider;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000è\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0007\u0018\u0000 Û\u00022\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b:\u0002Ü\u0002B\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\nJ\u000f\u0010\u0011\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\nJ\u000f\u0010\u0012\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\nJ\u000f\u0010\u0013\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\nJ\u0019\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0019\u0010\nJ\u000f\u0010\u001a\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001a\u0010\nJ\u000f\u0010\u001b\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001b\u0010\nJ\u0019\u0010\u001d\u001a\u00020\r2\b\b\u0002\u0010\u001c\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001f\u0010\nJ\u000f\u0010 \u001a\u00020\rH\u0002¢\u0006\u0004\b \u0010\nJ\u0017\u0010\"\u001a\u00020\r2\u0006\u0010!\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\"\u0010\u001eJ\u0017\u0010%\u001a\u00020\r2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\rH\u0003¢\u0006\u0004\b'\u0010\nJ\u000f\u0010(\u001a\u00020\rH\u0002¢\u0006\u0004\b(\u0010\nJ\u0017\u0010)\u001a\u00020\r2\u0006\u0010!\u001a\u00020\u0016H\u0002¢\u0006\u0004\b)\u0010\u001eJ\u000f\u0010*\u001a\u00020\rH\u0002¢\u0006\u0004\b*\u0010\nJ\u0019\u0010,\u001a\u00020\r2\b\u0010+\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b,\u0010\u000fJ\u000f\u0010-\u001a\u00020\rH\u0002¢\u0006\u0004\b-\u0010\nJ\u000f\u0010.\u001a\u00020\rH\u0002¢\u0006\u0004\b.\u0010\nJ\u0017\u0010/\u001a\u00020\r2\u0006\u0010$\u001a\u00020\u000bH\u0002¢\u0006\u0004\b/\u0010\u000fJ\u000f\u00100\u001a\u00020\u0016H\u0002¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\rH\u0002¢\u0006\u0004\b2\u0010\nJ\u000f\u00104\u001a\u000203H\u0002¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\rH\u0002¢\u0006\u0004\b6\u0010\nJ'\u0010;\u001a\u00020\r2\u0016\u0010:\u001a\u0012\u0012\u0004\u0012\u00020807j\b\u0012\u0004\u0012\u000208`9H\u0002¢\u0006\u0004\b;\u0010<J\u001f\u0010?\u001a\u00020\r2\u000e\u0010>\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001080=H\u0002¢\u0006\u0004\b?\u0010@J/\u0010C\u001a\u00020\r2\u0006\u0010B\u001a\u00020A2\u0016\u0010:\u001a\u0012\u0012\u0004\u0012\u00020807j\b\u0012\u0004\u0012\u000208`9H\u0002¢\u0006\u0004\bC\u0010DJ\u0017\u0010G\u001a\u00020\u00162\u0006\u0010F\u001a\u00020EH\u0002¢\u0006\u0004\bG\u0010HJ\u0017\u0010K\u001a\u00020\r2\u0006\u0010J\u001a\u00020IH\u0002¢\u0006\u0004\bK\u0010LJ\u0019\u0010N\u001a\u00020\r2\b\b\u0002\u0010M\u001a\u00020\u0016H\u0002¢\u0006\u0004\bN\u0010\u001eJ\u000f\u0010O\u001a\u00020\rH\u0002¢\u0006\u0004\bO\u0010\nJ\u000f\u0010P\u001a\u00020\rH\u0002¢\u0006\u0004\bP\u0010\nJ\u000f\u0010Q\u001a\u00020\rH\u0002¢\u0006\u0004\bQ\u0010\nJ\u000f\u0010R\u001a\u00020\rH\u0002¢\u0006\u0004\bR\u0010\nJ\u000f\u0010S\u001a\u00020\rH\u0002¢\u0006\u0004\bS\u0010\nJ\u0019\u0010V\u001a\u00020\r2\b\u0010U\u001a\u0004\u0018\u00010TH\u0002¢\u0006\u0004\bV\u0010WJ,\u0010Y\u001a\u00020\r2\u001a\u0010X\u001a\u0016\u0012\u0004\u0012\u000208\u0018\u000107j\n\u0012\u0004\u0012\u000208\u0018\u0001`9H\u0082@¢\u0006\u0004\bY\u0010ZJ\u000f\u0010[\u001a\u00020\rH\u0002¢\u0006\u0004\b[\u0010\nJ\u000f\u0010\\\u001a\u00020\rH\u0002¢\u0006\u0004\b\\\u0010\nJ#\u0010a\u001a\u00020\r2\b\u0010^\u001a\u0004\u0018\u00010]2\b\u0010`\u001a\u0004\u0018\u00010_H\u0002¢\u0006\u0004\ba\u0010bJ\u000f\u0010c\u001a\u00020\rH\u0002¢\u0006\u0004\bc\u0010\nJ\u0017\u0010d\u001a\u00020\r2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\bd\u0010&J\u000f\u0010e\u001a\u00020\rH\u0002¢\u0006\u0004\be\u0010\nJ\u0017\u0010g\u001a\u00020\r2\u0006\u0010f\u001a\u00020\u000bH\u0002¢\u0006\u0004\bg\u0010\u000fJ\u0017\u0010h\u001a\u00020\r2\u0006\u0010f\u001a\u000203H\u0002¢\u0006\u0004\bh\u0010iJ+\u0010l\u001a\u00020\r2\u001a\u0010k\u001a\u0016\u0012\u0004\u0012\u00020j\u0018\u000107j\n\u0012\u0004\u0012\u00020j\u0018\u0001`9H\u0002¢\u0006\u0004\bl\u0010<J\u000f\u0010m\u001a\u00020\rH\u0002¢\u0006\u0004\bm\u0010\nJ\u000f\u0010n\u001a\u00020\rH\u0002¢\u0006\u0004\bn\u0010\nJ\u0017\u0010r\u001a\u00020q2\u0006\u0010p\u001a\u00020oH\u0002¢\u0006\u0004\br\u0010sJ:\u0010y\u001a\u00020\r2\u0006\u0010X\u001a\u00020t2!\u0010x\u001a\u001d\u0012\u0013\u0012\u00110t¢\u0006\f\bv\u0012\b\bw\u0012\u0004\b\b(X\u0012\u0004\u0012\u00020\r0uH\u0002¢\u0006\u0004\by\u0010zJ\u0017\u0010{\u001a\u00020\r2\u0006\u0010X\u001a\u00020tH\u0002¢\u0006\u0004\b{\u0010|J\u0017\u0010}\u001a\u00020\r2\u0006\u0010X\u001a\u00020tH\u0002¢\u0006\u0004\b}\u0010|J\u0017\u0010~\u001a\u00020\r2\u0006\u0010X\u001a\u00020tH\u0002¢\u0006\u0004\b~\u0010|J\u0017\u0010\u007f\u001a\u00020\r2\u0006\u0010X\u001a\u00020tH\u0002¢\u0006\u0004\b\u007f\u0010|J\u0013\u0010\u0081\u0001\u001a\u00030\u0080\u0001H\u0002¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J\u001e\u0010\u0085\u0001\u001a\u00020\r2\n\u0010\u0084\u0001\u001a\u0005\u0018\u00010\u0083\u0001H\u0016¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J5\u0010\u008c\u0001\u001a\u00030\u008b\u00012\b\u0010\u0088\u0001\u001a\u00030\u0087\u00012\n\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u0089\u00012\n\u0010\u0084\u0001\u001a\u0005\u0018\u00010\u0083\u0001H\u0016¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001J(\u0010\u008f\u0001\u001a\u00020\r2\b\u0010\u008e\u0001\u001a\u00030\u008b\u00012\n\u0010\u0084\u0001\u001a\u0005\u0018\u00010\u0083\u0001H\u0016¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J\u001c\u0010\u0093\u0001\u001a\u00020\r2\b\u0010\u0092\u0001\u001a\u00030\u0091\u0001H\u0016¢\u0006\u0006\b\u0093\u0001\u0010\u0094\u0001J\u000f\u0010\u0095\u0001\u001a\u00020\r¢\u0006\u0005\b\u0095\u0001\u0010\nJ\u0018\u0010\u0097\u0001\u001a\u00020\r2\u0007\u0010\u0096\u0001\u001a\u00020\u0016¢\u0006\u0005\b\u0097\u0001\u0010\u001eJ\u001a\u0010\u0099\u0001\u001a\u00020\r2\u0007\u0010\u0098\u0001\u001a\u000203H\u0016¢\u0006\u0005\b\u0099\u0001\u0010iJ\u001b\u0010\u009b\u0001\u001a\u00020\r2\u0007\u0010\u009a\u0001\u001a\u00020jH\u0016¢\u0006\u0006\b\u009b\u0001\u0010\u009c\u0001J$\u0010\u009d\u0001\u001a\u00020\r2\u0007\u0010\u009a\u0001\u001a\u00020j2\u0007\u0010\u0098\u0001\u001a\u000203H\u0016¢\u0006\u0006\b\u009d\u0001\u0010\u009e\u0001J\u0019\u0010\u009f\u0001\u001a\u00020\r2\u0007\u0010\u008e\u0001\u001a\u00020E¢\u0006\u0006\b\u009f\u0001\u0010 \u0001J\u0011\u0010¡\u0001\u001a\u00020\rH\u0016¢\u0006\u0005\b¡\u0001\u0010\nJ\u0011\u0010¢\u0001\u001a\u00020\rH\u0016¢\u0006\u0005\b¢\u0001\u0010\nJ\u001a\u0010¤\u0001\u001a\u00020\r2\u0007\u0010£\u0001\u001a\u00020#H\u0016¢\u0006\u0005\b¤\u0001\u0010&J\u0011\u0010¥\u0001\u001a\u00020\rH\u0016¢\u0006\u0005\b¥\u0001\u0010\nJ\u0011\u0010¦\u0001\u001a\u00020\rH\u0016¢\u0006\u0005\b¦\u0001\u0010\nJ\u0011\u0010§\u0001\u001a\u00020\rH\u0016¢\u0006\u0005\b§\u0001\u0010\nJ\u0011\u0010¨\u0001\u001a\u00020\rH\u0016¢\u0006\u0005\b¨\u0001\u0010\nJ7\u0010«\u0001\u001a\u00020\r2#\u0010ª\u0001\u001a\u001e\u0012\u0014\u0012\u00120\u0016¢\u0006\r\bv\u0012\t\bw\u0012\u0005\b\b(©\u0001\u0012\u0004\u0012\u00020\r0uH\u0016¢\u0006\u0006\b«\u0001\u0010¬\u0001J\u001a\u0010\u00ad\u0001\u001a\u00020\r2\u0007\u0010£\u0001\u001a\u00020\u000bH\u0016¢\u0006\u0005\b\u00ad\u0001\u0010\u000fJ$\u0010¯\u0001\u001a\u00020\u00162\u0007\u0010\u008e\u0001\u001a\u00020E2\u0007\u0010®\u0001\u001a\u00020\u000bH\u0016¢\u0006\u0006\b¯\u0001\u0010°\u0001J$\u0010±\u0001\u001a\u00020\u00162\u0007\u0010\u009a\u0001\u001a\u00020j2\u0007\u0010\u0098\u0001\u001a\u000203H\u0016¢\u0006\u0006\b±\u0001\u0010²\u0001J\u0013\u0010´\u0001\u001a\u00030³\u0001H\u0016¢\u0006\u0006\b´\u0001\u0010µ\u0001J\u0011\u0010¶\u0001\u001a\u00020\rH\u0016¢\u0006\u0005\b¶\u0001\u0010\nJ\u0011\u0010·\u0001\u001a\u00020\rH\u0016¢\u0006\u0005\b·\u0001\u0010\nJ\u0015\u0010¹\u0001\u001a\u0005\u0018\u00010¸\u0001H\u0016¢\u0006\u0006\b¹\u0001\u0010º\u0001J\u0011\u0010»\u0001\u001a\u00020\rH\u0016¢\u0006\u0005\b»\u0001\u0010\nJ\u0011\u0010¼\u0001\u001a\u00020\rH\u0016¢\u0006\u0005\b¼\u0001\u0010\nJ\u001a\u0010½\u0001\u001a\u00020\r2\u0007\u0010®\u0001\u001a\u00020\u000bH\u0016¢\u0006\u0005\b½\u0001\u0010\u000fJ\u0012\u0010¾\u0001\u001a\u00020\u000bH\u0016¢\u0006\u0006\b¾\u0001\u0010¿\u0001J\u000f\u0010À\u0001\u001a\u00020\u0016¢\u0006\u0005\bÀ\u0001\u00101J\u0011\u0010Á\u0001\u001a\u00020\u0016H\u0016¢\u0006\u0005\bÁ\u0001\u00101J\u0011\u0010Â\u0001\u001a\u00020\rH\u0016¢\u0006\u0005\bÂ\u0001\u0010\nJ'\u0010Ä\u0001\u001a\u0005\u0018\u00010\u008b\u00012\u0007\u0010Ã\u0001\u001a\u0002032\u0007\u0010\u0098\u0001\u001a\u000203H\u0016¢\u0006\u0006\bÄ\u0001\u0010Å\u0001J\u0011\u0010Æ\u0001\u001a\u00020\u0016H\u0016¢\u0006\u0005\bÆ\u0001\u00101J\u001a\u0010È\u0001\u001a\u00020\r2\u0007\u0010Ç\u0001\u001a\u00020\u0016H\u0016¢\u0006\u0005\bÈ\u0001\u0010\u001eR\u001f\u0010Ì\u0001\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\bÉ\u0001\u0010Ê\u0001\u001a\u0005\bË\u0001\u00101R\u001b\u0010Î\u0001\u001a\u0004\u0018\u00010j8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009d\u0001\u0010Í\u0001R\u0019\u0010Ñ\u0001\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÏ\u0001\u0010Ð\u0001R\u001a\u0010Õ\u0001\u001a\u00030Ò\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÓ\u0001\u0010Ô\u0001R\u001a\u0010Ù\u0001\u001a\u00030Ö\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b×\u0001\u0010Ø\u0001R)\u0010Ü\u0001\u001a\u0012\u0012\u0004\u0012\u00020807j\b\u0012\u0004\u0012\u000208`98\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÚ\u0001\u0010Û\u0001R)\u0010Þ\u0001\u001a\u0012\u0012\u0004\u0012\u00020j07j\b\u0012\u0004\u0012\u00020j`98\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÝ\u0001\u0010Û\u0001R\u0019\u0010à\u0001\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bß\u0001\u0010Ð\u0001R\u0019\u0010â\u0001\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bá\u0001\u0010Ð\u0001R\u0019\u0010ä\u0001\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bã\u0001\u0010Ð\u0001R\u0019\u0010æ\u0001\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bå\u0001\u0010Ð\u0001R(\u0010ê\u0001\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bç\u0001\u0010Ð\u0001\u001a\u0006\bè\u0001\u0010¿\u0001\"\u0005\bé\u0001\u0010\u000fR\u001c\u0010î\u0001\u001a\u0005\u0018\u00010ë\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bì\u0001\u0010í\u0001R\u0019\u0010ð\u0001\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bï\u0001\u0010Ð\u0001R\u0019\u0010ò\u0001\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bñ\u0001\u0010Ð\u0001R\u0019\u0010ô\u0001\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bó\u0001\u0010Ð\u0001R(\u0010ø\u0001\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bõ\u0001\u0010Ð\u0001\u001a\u0006\bö\u0001\u0010¿\u0001\"\u0005\b÷\u0001\u0010\u000fR8\u0010ý\u0001\u001a\u0012\u0012\u0004\u0012\u00020j07j\b\u0012\u0004\u0012\u00020j`98\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bù\u0001\u0010Û\u0001\u001a\u0006\bú\u0001\u0010û\u0001\"\u0005\bü\u0001\u0010<R4\u0010\u0086\u0002\u001a\r ÿ\u0001*\u0005\u0018\u00010þ\u00010þ\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0080\u0002\u0010\u0081\u0002\u001a\u0006\b\u0082\u0002\u0010\u0083\u0002\"\u0006\b\u0084\u0002\u0010\u0085\u0002R4\u0010\u008a\u0002\u001a\r ÿ\u0001*\u0005\u0018\u00010þ\u00010þ\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0087\u0002\u0010\u0081\u0002\u001a\u0006\b\u0088\u0002\u0010\u0083\u0002\"\u0006\b\u0089\u0002\u0010\u0085\u0002R\u001b\u0010\u008d\u0002\u001a\u0004\u0018\u00010t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0002\u0010\u008c\u0002R\u001a\u0010\u0091\u0002\u001a\u00030\u008e\u00028\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u008f\u0002\u0010\u0090\u0002R\u0019\u0010\u0093\u0002\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0092\u0002\u0010Ð\u0001R*\u0010\u009b\u0002\u001a\u00030\u0094\u00028\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\b\u0095\u0002\u0010\u0096\u0002\u001a\u0006\b\u0097\u0002\u0010\u0098\u0002\"\u0006\b\u0099\u0002\u0010\u009a\u0002R*\u0010£\u0002\u001a\u00030\u009c\u00028\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\b\u009d\u0002\u0010\u009e\u0002\u001a\u0006\b\u009f\u0002\u0010 \u0002\"\u0006\b¡\u0002\u0010¢\u0002R)\u0010¨\u0002\u001a\u0012\u0012\u0004\u0012\u00020o\u0012\u0007\u0012\u0005\u0018\u00010¥\u00020¤\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¦\u0002\u0010§\u0002R*\u0010°\u0002\u001a\u00030©\u00028\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\bª\u0002\u0010«\u0002\u001a\u0006\b¬\u0002\u0010\u00ad\u0002\"\u0006\b®\u0002\u0010¯\u0002R*\u0010¸\u0002\u001a\u00030±\u00028\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\b²\u0002\u0010³\u0002\u001a\u0006\b´\u0002\u0010µ\u0002\"\u0006\b¶\u0002\u0010·\u0002R\u001a\u0010»\u0002\u001a\u00030³\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¹\u0002\u0010º\u0002R\u0018\u0010¿\u0002\u001a\u00030¼\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b½\u0002\u0010¾\u0002R\u001a\u0010+\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÀ\u0002\u0010Ð\u0001R(\u0010Ä\u0002\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bÁ\u0002\u0010Ð\u0001\u001a\u0006\bÂ\u0002\u0010¿\u0001\"\u0005\bÃ\u0002\u0010\u000fR!\u0010É\u0002\u001a\u00030Å\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÆ\u0002\u0010Ê\u0001\u001a\u0006\bÇ\u0002\u0010È\u0002R!\u0010Î\u0002\u001a\u00030Ê\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bË\u0002\u0010Ê\u0001\u001a\u0006\bÌ\u0002\u0010Í\u0002R\u0019\u0010Ñ\u0002\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÏ\u0002\u0010Ð\u0002R\u0019\u0010Ó\u0002\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÒ\u0002\u0010Ð\u0002R'\u0010×\u0002\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bÔ\u0002\u0010Ð\u0002\u001a\u0005\bÕ\u0002\u00101\"\u0005\bÖ\u0002\u0010\u001eR'\u0010Ù\u0002\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bØ\u0002\u0010Ð\u0002\u001a\u0005\bÙ\u0002\u00101\"\u0005\bÚ\u0002\u0010\u001e¨\u0006Ý\u0002"}, d2 = {"Lnet/one97/paytm/searchv2/ui/FJRSearchFragment;", "LLd/MY3jR;", "Lnet/one97/paytm/searchv2/utils/XbU7b;", "LVm/MY3jR;", "Lnet/one97/storefront/widgets/callback/VerticalVHClickListener;", "LVm/AAnYcst;", "Lnet/one97/storefront/widgets/callback/PerfCustomizationListener;", "Lnet/one97/paytm/design/element/RVm1H;", "Lnet/one97/storefront/widgets/component/tooltip/TooltipViewProvider;", "<init>", "()V", "", "msg", "", "h0P4LE", "(Ljava/lang/String;)V", "tfU2Um2C", "xpah1X", "qCGxj", "hb3ZhO", "Landroidx/fragment/app/FragmentActivity;", "activity", "", "hKDYFgjB", "(Landroidx/fragment/app/FragmentActivity;)Z", "i73tA", "vxfwH", "qYChtxHu", "fromLifecycle", "wt5kWWR", "(Z)V", "zDOLcbc", "fXhhr6w", "callAPI", "mr1fTNK", "Landroidx/compose/ui/text/input/CWlPQz9u;", p497q7.SFMiYa.INTENT_QUERY, "uzOFe9", "(Landroidx/compose/ui/text/input/CWlPQz9u;)V", "xpUQKT", "yx4qN1St", "m4NIP", "getIntentData", "deeplink", "jMuFaJ", "uQYm2Wum", "pkC1aPfm", "waq9tYt", "rTaR0", "()Z", "o5jRF", "", "lJbmTkk", "()I", "yhHcx", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "newList", "r3XKhbvb", "(Ljava/util/ArrayList;)V", "", "committed", "b4SuACK", "(Ljava/util/List;)V", "Lnet/one97/paytm/searchv2/utils/GU39Hcg$AAnYcst;", "delta", "ybuvckV", "(Lnet/one97/paytm/searchv2/utils/GU39Hcg$AAnYcst;Ljava/util/ArrayList;)V", "Lnet/one97/storefront/modal/sfcommon/View;", p497q7.SFMiYa.CST_WIDGET, "vxViW", "(Lnet/one97/storefront/modal/sfcommon/View;)Z", "Lnet/one97/storefront/modal/sfcommon/Properties;", "properties", "yxYvjLW", "(Lnet/one97/storefront/modal/sfcommon/Properties;)V", "forceLandingRestore", "loOdI", "hideLoading", "showLoading", "ot8ywK", "aI4k8", "fqMRXWn", "Lnet/one97/paytm/searchv2/utils/Lx1jI;", "it", "ydGOtm8", "(Lnet/one97/paytm/searchv2/utils/Lx1jI;)V", "data", "mfomz4e", "(Ljava/util/ArrayList;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "l9JoL", "initViewModel", "Lcom/paytm/network/model/NetworkCustomError;", AddMoneyConstants.THIRD_PARTY_ERROR, "Lcom/paytm/network/CJRCommonNetworkCall;", "networkCall", "ofGNXQ6U", "(Lcom/paytm/network/model/NetworkCustomError;Lcom/paytm/network/CJRCommonNetworkCall;)V", "dNJwzjp3", "lgDOB", "hTBFqFPh", "bgColor", "frcMSIWS", "qD9SsQx", "(I)V", "Lnet/one97/storefront/modal/sfcommon/Item;", "pillsList", "v0f69u99", "xDJjduz", "qxaeMne0", "Lyc/AAnYcst$N1vNRFSd$AAnYcst;", Ac.RFQ3AA8.GTM_KEY_PAGE, "Lnet/one97/storefront/client/SFDataObserver;", "s6YWl", "(Lyc/AAnYcst$N1vNRFSd$AAnYcst;)Lnet/one97/storefront/client/SFDataObserver;", "Lnet/one97/storefront/modal/SanitizedResponseModel;", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "functionToCall", "qi41xwp", "(Lnet/one97/storefront/modal/SanitizedResponseModel;Lkotlin/jvm/functions/Function1;)V", "nXpFZpm", "(Lnet/one97/storefront/modal/SanitizedResponseModel;)V", "gqSXcI", "bglEEIR", "zLvhw", "Lnet/one97/storefront/client/SFLifeCycleDataModel;", "yCg4C59z", "()Lnet/one97/storefront/client/SFLifeCycleDataModel;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "mJ8rD82V", "isVoiceSearch", "bJbjytx9", "position", "f5ULtAb", TooltipItemAddressModel.TYPE_ITEM, "oUtADv", "(Lnet/one97/storefront/modal/sfcommon/Item;)V", "vo5p9AUA", "(Lnet/one97/storefront/modal/sfcommon/Item;I)V", "te3k8", "(Lnet/one97/storefront/modal/sfcommon/View;)V", "d1Kf5", "vOPeUOp", "text", "nZaGFW", "oqgjooY", "sjlceay", "wF4dOnYr", "onDestroy", "granted", "onPermissionResult", "fgJ48", "(Lkotlin/jvm/functions/Function1;)V", "kOOHmYh", "url", "onLocalVerticalViewAllClick", "(Lnet/one97/storefront/modal/sfcommon/View;Ljava/lang/String;)Z", "onItemClick", "(Lnet/one97/storefront/modal/sfcommon/Item;I)Z", "Lnet/one97/storefront/utils/SFPreInflateLayoutManager;", "getPreLayoutManager", "()Lnet/one97/storefront/utils/SFPreInflateLayoutManager;", "leZeY", "onHomeSettle", "Landroidx/recyclerview/widget/RecyclerView;", "onRVScroll", "()Landroidx/recyclerview/widget/RecyclerView;", "onTabSelected", "onTabUnselected", "onDeeplink", "getStorefrontUIType", "()Ljava/lang/String;", "isBottomTabFragment", "onBackPressed", "onTabReSelected", "widgetType", "getTooltipView", "(II)Landroid/view/View;", "isVerticalScreenActiveToShowTooltip", "wasWalkthroughComplete", "onWalkthroughSessionComplete", "njNibPNp", "Lkotlin/Lazy;", "ag50RLn1", "searchCallMade", "Lnet/one97/storefront/modal/sfcommon/Item;", "voiceSearchItem", "gmzPK", "Ljava/lang/String;", "searchViewText", "Lnet/one97/paytm/searchv2/viewmodel/SearchFragmentVM;", "zYD7SXW6", "Lnet/one97/paytm/searchv2/viewmodel/SearchFragmentVM;", "viewModel", "Lnet/one97/paytm/landingpage/databinding/FragmentSearchV2Binding;", "xINpNt2d", "Lnet/one97/paytm/landingpage/databinding/FragmentSearchV2Binding;", "binding", "fdmP9GD", "Ljava/util/ArrayList;", "searchViewList", "vskcqLTQ", "stickyPillsList", "pz7TsV", "autoSuggestMetaData", "dNE3s", p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID, "i2VlO", "vertical", "zigsCJW", "userSearchQuery", "ca3iT", "getVoicesearchenabled", "setVoicesearchenabled", "voicesearchenabled", "Lkotlinx/coroutines/IDClkQ0;", "bBHqyf", "Lkotlinx/coroutines/IDClkQ0;", "searchJob", "xnFvJEz", "landingurl", "cOkM2", "noresulturl", "sRtu3PUY", "storefrontUiType", "ytgMq", "getPreQuery", "rDW7xvU", "preQuery", "lw3QOa", "pI1P8L2", "()Ljava/util/ArrayList;", "dmQvF", "topSearches", "", "kotlin.jvm.PlatformType", "qLTwSRg", "Ljava/lang/Long;", "getDebounceTime", "()Ljava/lang/Long;", "pjQhqb", "(Ljava/lang/Long;)V", "debounceTime", "kEFka3", "getMtTimeOut", "veWbWp", "mtTimeOut", "nhkrxQ", "Lnet/one97/storefront/modal/SanitizedResponseModel;", "sanitizedResponseGlobal", "Lnet/one97/paytm/design/element/IY86dI;", "gzG2nSGx", "Lnet/one97/paytm/design/element/IY86dI;", "paytmVoiceSearch", "aunfN", "currentBg", "Lnet/one97/storefront/widgets/callback/CustomAction;", "lxTJQA", "Lnet/one97/storefront/widgets/callback/CustomAction;", "getCustomAction", "()Lnet/one97/storefront/widgets/callback/CustomAction;", "setCustomAction", "(Lnet/one97/storefront/widgets/callback/CustomAction;)V", "customAction", "LWm/MY3jR;", "c7YX1WU9", "LWm/MY3jR;", "ydWkWRd", "()LWm/MY3jR;", "uIJsixdt", "(LWm/MY3jR;)V", "repo", "", "Lnet/one97/storefront/client/SFContainer;", "unpHX", "Ljava/util/Map;", "sfContainerMap", "Lnet/one97/paytm/searchv2/utils/HicDZW;", "jac3rpKK", "Lnet/one97/paytm/searchv2/utils/HicDZW;", "hmKWj3", "()Lnet/one97/paytm/searchv2/utils/HicDZW;", "zYX19F2d", "(Lnet/one97/paytm/searchv2/utils/HicDZW;)V", "multiGAImpl", "Lnet/one97/paytm/searchv2/voicesearch/MY3jR;", "egwiL", "Lnet/one97/paytm/searchv2/voicesearch/MY3jR;", "k3ZBqHt3", "()Lnet/one97/paytm/searchv2/voicesearch/MY3jR;", "ilErYR", "(Lnet/one97/paytm/searchv2/voicesearch/MY3jR;)V", "voiceSearchHelper", "hPPIn", "Lnet/one97/storefront/utils/SFPreInflateLayoutManager;", "performanceManager", "Lnet/one97/paytm/searchv2/utils/W7Cnq5;", "tEbMphw", "Lnet/one97/paytm/searchv2/utils/W7Cnq5;", "fluxManager", "vzUOf", "tsE7SX", "hYBrF", "aNX6Tlo", "oldQueryText", "LTm/RFQ3AA8;", "rNBr2J6", "bnJzqfq", "()LTm/RFQ3AA8;", "adapter", "LTm/AAnYcst;", "gWHlGdCk", "vpxfL5", "()LTm/AAnYcst;", "pAdapter", "mmRtg", "Z", "queryReset", "iAc5tE", "recentLoaded", "jjhZYMmG", "getCrossClicked", "eHqOrL0f", "crossClicked", "xDFeab8G", "isTypeGASent", "zYSqZs0r", "kTQyJgB", "MY3jR", "home_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FJRSearchFragment extends Ld.MY3jR implements net.one97.paytm.searchv2.utils.XbU7b, Vm.MY3jR, VerticalVHClickListener, Vm.AAnYcst, PerfCustomizationListener, RVm1H, TooltipViewProvider {

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public IDClkQ0 searchJob;

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public Wm.MY3jR repo;

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public net.one97.paytm.searchv2.voicesearch.MY3jR voiceSearchHelper;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public IY86dI paytmVoiceSearch;

    /* JADX INFO: renamed from: iAc5tE, reason: from kotlin metadata */
    public boolean recentLoaded;

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public net.one97.paytm.searchv2.utils.HicDZW multiGAImpl;

    /* JADX INFO: renamed from: jjhZYMmG, reason: from kotlin metadata */
    public boolean crossClicked;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public CustomAction customAction;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public SanitizedResponseModel sanitizedResponseGlobal;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public Item voiceSearchItem;

    /* JADX INFO: renamed from: vzUOf, reason: from kotlin metadata */
    public String deeplink;

    /* JADX INFO: renamed from: xDFeab8G, reason: from kotlin metadata */
    public boolean isTypeGASent;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public FragmentSearchV2Binding binding;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public SearchFragmentVM viewModel;

    /* JADX INFO: renamed from: kTQyJgB, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int qfNLGfG = 8;
    public static final String iKLSkMU1 = FJRSearchFragment.class.getSimpleName();

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final Lazy searchCallMade = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.searchv2.ui.Gyx10a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(FJRSearchFragment.t9z87atr(this.njNibPNp));
        }
    });

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public String searchViewText = "";

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public ArrayList searchViewList = new ArrayList();

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public ArrayList stickyPillsList = new ArrayList();

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public String autoSuggestMetaData = "";

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public String verticalId = "-1";

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public String vertical = "";

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public String userSearchQuery = "";

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public String voicesearchenabled = "";

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public String landingurl = "";

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public String noresulturl = "";

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public String storefrontUiType = "v1";

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public String preQuery = "";

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public ArrayList topSearches = new ArrayList();

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public Long debounceTime = yc.AAnYcst.N1vNRFSd.eszJ2B0a;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public Long mtTimeOut = yc.AAnYcst.N1vNRFSd.aXYSYCVY;

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public String currentBg = "";

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public Map sfContainerMap = new HashMap(3);

    /* JADX INFO: renamed from: hPPIn, reason: from kotlin metadata */
    public SFPreInflateLayoutManager performanceManager = new SFPreInflateLayoutManager(new HashMap());

    /* JADX INFO: renamed from: tEbMphw, reason: from kotlin metadata */
    public final net.one97.paytm.searchv2.utils.W7Cnq5 fluxManager = new net.one97.paytm.searchv2.utils.W7Cnq5(this);

    /* JADX INFO: renamed from: tsE7SX, reason: from kotlin metadata */
    public String oldQueryText = "";

    /* JADX INFO: renamed from: rNBr2J6, reason: from kotlin metadata */
    public final Lazy adapter = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.searchv2.ui.RFQ3AA8
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return FJRSearchFragment.eeNMl(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: gWHlGdCk, reason: from kotlin metadata */
    public final Lazy pAdapter = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.searchv2.ui.LNd998w
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return FJRSearchFragment.rqdlQdup(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: mmRtg, reason: from kotlin metadata */
    public boolean queryReset = true;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[Um.MY3jR.values().length];
            try {
                iArr[Um.MY3jR.COMMON.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Um.MY3jR.NO_CONNECTION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS extends ZKBAd {
        public Bv3FS() {
            super(true);
        }

        @Override // androidx.activity.ZKBAd
        public void handleOnBackPressed() {
            FJRSearchFragment fJRSearchFragment = FJRSearchFragment.this;
            fJRSearchFragment.hKDYFgjB(fJRSearchFragment.getActivity());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg implements SFPreInflateLayoutManager.ItemVHListener {
        public GU39Hcg() {
        }

        @Override // net.one97.storefront.utils.SFPreInflateLayoutManager.ItemVHListener
        public SFBaseViewHolder getItemVH(int i10, androidx.databinding.VI3TfJlk binding) {
            Intrinsics.checkNotNullParameter(binding, "binding");
            FragmentManager childFragmentManager = FJRSearchFragment.this.getChildFragmentManager();
            net.one97.paytm.searchv2.utils.HicDZW hicDZWHmKWj3 = FJRSearchFragment.this.hmKWj3();
            CustomAction customAction = FJRSearchFragment.this.getCustomAction();
            FragmentSearchV2Binding fragmentSearchV2Binding = FJRSearchFragment.this.binding;
            if (fragmentSearchV2Binding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentSearchV2Binding = null;
            }
            SFBaseViewHolder sFBaseViewHolderCreateParentViewHolder = ViewHolderFactory.createParentViewHolder(i10, childFragmentManager, hicDZWHmKWj3, customAction, binding, fragmentSearchV2Binding.searchRv);
            Intrinsics.checkNotNullExpressionValue(sFBaseViewHolderCreateParentViewHolder, "createParentViewHolder(...)");
            return sFBaseViewHolderCreateParentViewHolder;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW implements RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public HicDZW(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.njNibPNp = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof RNKsLmd) && (obj instanceof FunctionAdapter)) {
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
    public static final class JQAVH extends SuspendLambda implements Function2 {
        final /* synthetic */ CWlPQz9u $query;
        int label;
        final /* synthetic */ FJRSearchFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JQAVH(CWlPQz9u cWlPQz9u, FJRSearchFragment fJRSearchFragment, Continuation<? super JQAVH> continuation) {
            super(2, continuation);
            this.$query = cWlPQz9u;
            this.this$0 = fJRSearchFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new JQAVH(this.$query, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String string = StringsKt.trimStart((CharSequence) this.$query.oZ7qYn()).toString();
            if (string.length() == 3) {
                this.this$0.showLoading();
            }
            if (string.length() >= 3) {
                SearchFragmentVM searchFragmentVM = null;
                if (!this.this$0.recentLoaded) {
                    SearchFragmentVM searchFragmentVM2 = this.this$0.viewModel;
                    if (searchFragmentVM2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        searchFragmentVM2 = null;
                    }
                    searchFragmentVM2.p9kPGd(this.this$0.verticalId);
                    this.this$0.recentLoaded = true;
                }
                this.this$0.eHqOrL0f(false);
                SearchFragmentVM searchFragmentVM3 = this.this$0.viewModel;
                if (searchFragmentVM3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    searchFragmentVM = searchFragmentVM3;
                }
                searchFragmentVM.mVyDwN(string);
            } else if (string.length() > 0) {
                this.this$0.aNX6Tlo("");
                this.this$0.waq9tYt(string);
            } else {
                this.this$0.mJ8rD82V();
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((JQAVH) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ List<Item> $it;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ FJRSearchFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(FJRSearchFragment fJRSearchFragment, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = fJRSearchFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                LogUtils.d(FJRSearchFragment.INSTANCE.eszJ2B0a(), " searchViewList in topRecent called -> " + Thread.currentThread().getName());
                FJRSearchFragment fJRSearchFragment = this.this$0;
                fJRSearchFragment.r3XKhbvb(fJRSearchFragment.searchViewList);
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public LNd998w(List<? extends Item> list, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$it = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FJRSearchFragment.this.new LNd998w(this.$it, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ArrayList arrayListAdXMZ;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                FJRSearchFragment fJRSearchFragment = FJRSearchFragment.this;
                List<Item> list = this.$it;
                Intrinsics.checkNotNull(list, "null cannot be cast to non-null type java.util.ArrayList<net.one97.storefront.modal.sfcommon.Item>");
                fJRSearchFragment.dmQvF((ArrayList) list);
                SanitizedResponseModel sanitizedResponseModel = FJRSearchFragment.this.sanitizedResponseGlobal;
                if (sanitizedResponseModel != null) {
                    FJRSearchFragment fJRSearchFragment2 = FJRSearchFragment.this;
                    SearchFragmentVM searchFragmentVM = fJRSearchFragment2.viewModel;
                    if (searchFragmentVM == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        searchFragmentVM = null;
                    }
                    arrayListAdXMZ = searchFragmentVM.adXMZ(sanitizedResponseModel, fJRSearchFragment2.getTopSearches(), true);
                } else {
                    arrayListAdXMZ = null;
                }
                if (arrayListAdXMZ != null) {
                    FJRSearchFragment.this.searchViewList = arrayListAdXMZ;
                }
                net.one97.paytm.searchv2.utils.HicDZW hicDZWHmKWj3 = FJRSearchFragment.this.hmKWj3();
                if ((hicDZWHmKWj3 != null ? hicDZWHmKWj3.osx7Pl0E() : null) == yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst.LANDING) {
                    LogUtils.d(FJRSearchFragment.INSTANCE.eszJ2B0a(), " searchViewList in topRecent called -> " + Thread.currentThread().getName());
                    MNBnd mNBndELbhX59K = Q5YIo.eLbhX59K();
                    MY3jR mY3jR = new MY3jR(FJRSearchFragment.this, null);
                    this.label = 1;
                    if (kotlinx.coroutines.HicDZW.dUI84(mNBndELbhX59K, mY3jR, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    FJRSearchFragment fJRSearchFragment3 = FJRSearchFragment.this;
                    net.one97.paytm.searchv2.utils.HicDZW hicDZWHmKWj4 = fJRSearchFragment3.hmKWj3();
                    fJRSearchFragment3.h0P4LE("topRecent SKIPPED not on landing, page=" + (hicDZWHmKWj4 != null ? hicDZWHmKWj4.osx7Pl0E() : null));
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
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI extends SuspendLambda implements Function2 {
        int label;

        public Lx1jI(Continuation<? super Lx1jI> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FJRSearchFragment.this.new Lx1jI(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            FJRSearchFragment.this.pjQhqb(p740yc.RFQ3AA8.eLbhX59K().aXYSYCVY(FJRSearchFragment.this.getContext(), "searchDebounceTime", yc.AAnYcst.N1vNRFSd.eszJ2B0a));
            FJRSearchFragment.this.veWbWp(p740yc.RFQ3AA8.eLbhX59K().aXYSYCVY(FJRSearchFragment.this.getContext(), "searchMTUtilTimeout", yc.AAnYcst.N1vNRFSd.aXYSYCVY));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((Lx1jI) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.searchv2.ui.FJRSearchFragment$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String eszJ2B0a() {
            return FJRSearchFragment.iKLSkMU1;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements Function0 {
        public N1vNRFSd() {
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public Boolean invoke() {
            FJRSearchFragment.this.hTBFqFPh();
            Item item = FJRSearchFragment.this.voiceSearchItem;
            Item item2 = FJRSearchFragment.this.voiceSearchItem;
            String str = item2 != null ? item2.getmId() : null;
            Item item3 = FJRSearchFragment.this.voiceSearchItem;
            LogUtils.d("SearchFragmentVM", "Voice search Click called " + item + " " + str + " " + (item3 != null ? Boolean.valueOf(item3.isCacheResponse()) : null));
            Item item4 = FJRSearchFragment.this.voiceSearchItem;
            boolean z10 = false;
            if (!TextUtils.isEmpty(item4 != null ? item4.getMUrl() : null)) {
                Item item5 = FJRSearchFragment.this.voiceSearchItem;
                if (!StringsKt.equals$default("javascript://", item5 != null ? item5.getMUrl() : null, false, 2, null)) {
                    z10 = true;
                }
            }
            SearchFragmentVM searchFragmentVM = FJRSearchFragment.this.viewModel;
            if (searchFragmentVM == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                searchFragmentVM = null;
            }
            FragmentActivity activity = FJRSearchFragment.this.getActivity();
            Item item6 = FJRSearchFragment.this.voiceSearchItem;
            if (item6 == null) {
                item6 = new Item();
            }
            Item item7 = FJRSearchFragment.this.voiceSearchItem;
            searchFragmentVM.vOPeUOp(activity, item6, item7 != null ? item7.getMUrl() : null, z10);
            return Boolean.valueOf(z10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SFDataObserver {
        public final /* synthetic */ yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst njNibPNp;
        public final /* synthetic */ FJRSearchFragment vo5p9AUA;

        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class MY3jR {
            public static final /* synthetic */ int[] eszJ2B0a;

            static {
                int[] iArr = new int[yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst.values().length];
                try {
                    iArr[yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst.LANDING.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst.SEARCH.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst.NO_RESULT.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                eszJ2B0a = iArr;
            }
        }

        public RFQ3AA8(yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst enumC2361AAnYcst, FJRSearchFragment fJRSearchFragment) {
            this.njNibPNp = enumC2361AAnYcst;
            this.vo5p9AUA = fJRSearchFragment;
        }

        public static final Unit aXYSYCVY(yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst enumC2361AAnYcst, FJRSearchFragment fJRSearchFragment, SanitizedResponseModel it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            int i10 = MY3jR.eszJ2B0a[enumC2361AAnYcst.ordinal()];
            if (i10 == 1) {
                fJRSearchFragment.nXpFZpm(it2);
            } else if (i10 != 2) {
                if (i10 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                fJRSearchFragment.zYSqZs0r(true);
                fJRSearchFragment.bglEEIR(it2);
            } else {
                if (fJRSearchFragment.rTaR0()) {
                    return Unit.INSTANCE;
                }
                FragmentSearchV2Binding fragmentSearchV2Binding = fJRSearchFragment.binding;
                FragmentSearchV2Binding fragmentSearchV2Binding2 = null;
                if (fragmentSearchV2Binding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentSearchV2Binding = null;
                }
                fJRSearchFragment.rDW7xvU(fragmentSearchV2Binding.searchHeader.getSearchQuery().oZ7qYn());
                FragmentSearchV2Binding fragmentSearchV2Binding3 = fJRSearchFragment.binding;
                if (fragmentSearchV2Binding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentSearchV2Binding3 = null;
                }
                if (!fragmentSearchV2Binding3.searchHeader.getSearchQuery().oZ7qYn().equals(fJRSearchFragment.getOldQueryText())) {
                    fJRSearchFragment.zYSqZs0r(false);
                }
                FragmentSearchV2Binding fragmentSearchV2Binding4 = fJRSearchFragment.binding;
                if (fragmentSearchV2Binding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    fragmentSearchV2Binding2 = fragmentSearchV2Binding4;
                }
                fJRSearchFragment.aNX6Tlo(fragmentSearchV2Binding2.searchHeader.getSearchQuery().oZ7qYn());
                fJRSearchFragment.gqSXcI(it2);
            }
            String unused = fJRSearchFragment.storefrontUiType;
            it2.getStorefrontUiType();
            if (fJRSearchFragment.storefrontUiType.length() == 0) {
                fJRSearchFragment.storefrontUiType = String.valueOf(it2.getStorefrontUiType());
            }
            return Unit.INSTANCE;
        }

        @Override // net.one97.storefront.client.SFDataObserver
        public boolean isAutoRenderEnabled() {
            return false;
        }

        @Override // net.one97.storefront.client.SFDataObserver
        public void onRenderComplete(RequestType requestType, SanitizedResponseModel data) {
            Intrinsics.checkNotNullParameter(requestType, "requestType");
            Intrinsics.checkNotNullParameter(data, "data");
        }

        @Override // net.one97.storefront.client.SFDataObserver
        public void onSanitizationFailure(RequestType requestType, Throwable th2) {
            Intrinsics.checkNotNullParameter(requestType, "requestType");
            super.onSanitizationFailure(requestType, th2);
            Objects.toString(requestType);
            yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst enumC2361AAnYcst = yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst.SEARCH;
            yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst enumC2361AAnYcst2 = this.njNibPNp;
            if (enumC2361AAnYcst == enumC2361AAnYcst2) {
                if (this.vo5p9AUA.rTaR0()) {
                    return;
                }
                this.vo5p9AUA.aI4k8();
                this.vo5p9AUA.xDJjduz();
                this.vo5p9AUA.hideLoading();
                return;
            }
            if (yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst.NO_RESULT == enumC2361AAnYcst2) {
                SearchFragmentVM searchFragmentVM = this.vo5p9AUA.viewModel;
                if (searchFragmentVM == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    searchFragmentVM = null;
                }
                searchFragmentVM.jeZdGEk();
            }
        }

        @Override // net.one97.storefront.client.SFDataObserver
        public void onSanitizationSuccess(RequestType requestType, SanitizedResponseModel data) {
            ITooltipManager tooltipManager;
            Intrinsics.checkNotNullParameter(requestType, "requestType");
            Intrinsics.checkNotNullParameter(data, "data");
            Objects.toString(requestType);
            yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst enumC2361AAnYcst = this.njNibPNp;
            data.getStorefrontUiType();
            Objects.toString(enumC2361AAnYcst);
            if (requestType == RequestType.REFRESH && this.njNibPNp.equals(yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst.LANDING)) {
                Objects.toString(data.getPageWalkthroughIndexList());
                List<TooltipViewAddressModel> pageWalkthroughIndexList = data.getPageWalkthroughIndexList();
                if (pageWalkthroughIndexList != null) {
                    pageWalkthroughIndexList.clear();
                }
                SFContainer sFContainer = (SFContainer) this.vo5p9AUA.sfContainerMap.get(this.njNibPNp);
                if (sFContainer != null && (tooltipManager = sFContainer.getTooltipManager()) != null) {
                    tooltipManager.setTooltipViewProvider(this.vo5p9AUA);
                }
                Objects.toString(data.getPageWalkthroughIndexList());
            }
            super.onSanitizationSuccess(requestType, data);
            final FJRSearchFragment fJRSearchFragment = this.vo5p9AUA;
            final yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst enumC2361AAnYcst2 = this.njNibPNp;
            fJRSearchFragment.qi41xwp(data, new Function1() { // from class: net.one97.paytm.searchv2.ui.NUIvmoc
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return FJRSearchFragment.RFQ3AA8.aXYSYCVY(enumC2361AAnYcst2, fJRSearchFragment, (SanitizedResponseModel) obj);
                }
            });
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class SFMiYa extends SuspendLambda implements Function2 {
        final /* synthetic */ net.one97.paytm.searchv2.utils.Lx1jI $it;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SFMiYa(net.one97.paytm.searchv2.utils.Lx1jI lx1jI, Continuation<? super SFMiYa> continuation) {
            super(2, continuation);
            this.$it = lx1jI;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FJRSearchFragment.this.new SFMiYa(this.$it, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:33:0x00bb, code lost:
        
            if (r2.mfomz4e(r1, r11) == r0) goto L46;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x00f8, code lost:
        
            if (r12.mfomz4e(r1, r11) == r0) goto L46;
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x0134, code lost:
        
            if (r12.mfomz4e(r1, r11) == r0) goto L46;
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x0136, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                Method dump skipped, instruction units count: 314
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.searchv2.ui.FJRSearchFragment.SFMiYa.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((SFMiYa) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VVpVRy extends SuspendLambda implements Function2 {
        final /* synthetic */ ArrayList<Object> $data;
        int label;
        final /* synthetic */ FJRSearchFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VVpVRy(ArrayList<Object> arrayList, FJRSearchFragment fJRSearchFragment, Continuation<? super VVpVRy> continuation) {
            super(2, continuation);
            this.$data = arrayList;
            this.this$0 = fJRSearchFragment;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$0(FJRSearchFragment fJRSearchFragment, ArrayList arrayList) {
            SanitizedResponseModel sanitizedResponseModel;
            ITooltipManager tooltipManager;
            fJRSearchFragment.h0P4LE("updateAdapterForWidget COMMITTED scrollToTop size=" + arrayList.size());
            fJRSearchFragment.tfU2Um2C();
            fJRSearchFragment.xpah1X();
            SearchFragmentVM searchFragmentVM = fJRSearchFragment.viewModel;
            SearchFragmentVM searchFragmentVM2 = null;
            if (searchFragmentVM == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                searchFragmentVM = null;
            }
            yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst enumC2361AAnYcstZqwV0 = searchFragmentVM.zqwV0();
            yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst enumC2361AAnYcst = yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst.LANDING;
            if (enumC2361AAnYcstZqwV0 == enumC2361AAnYcst && (sanitizedResponseModel = fJRSearchFragment.sanitizedResponseGlobal) != null && !sanitizedResponseModel.getIsCacheResponse()) {
                SFContainer sFContainer = (SFContainer) fJRSearchFragment.sfContainerMap.get(enumC2361AAnYcst);
                if (sFContainer == null || (tooltipManager = sFContainer.getTooltipManager()) == null) {
                    return;
                }
                tooltipManager.enableTooltipFromVertical();
                return;
            }
            SanitizedResponseModel sanitizedResponseModel2 = fJRSearchFragment.sanitizedResponseGlobal;
            if (sanitizedResponseModel2 != null) {
                sanitizedResponseModel2.getIsCacheResponse();
            }
            SearchFragmentVM searchFragmentVM3 = fJRSearchFragment.viewModel;
            if (searchFragmentVM3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                searchFragmentVM2 = searchFragmentVM3;
            }
            Objects.toString(searchFragmentVM2.zqwV0());
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new VVpVRy(this.$data, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            LogUtils.d(FJRSearchFragment.INSTANCE.eszJ2B0a(), "updateAdapter " + Thread.currentThread().getName());
            ArrayList<Object> arrayList = this.$data;
            if (arrayList != null) {
                FJRSearchFragment fJRSearchFragment = this.this$0;
                int size = arrayList.size();
                SearchFragmentVM searchFragmentVM = this.this$0.viewModel;
                if (searchFragmentVM == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    searchFragmentVM = null;
                }
                yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst enumC2361AAnYcstZqwV0 = searchFragmentVM.zqwV0();
                SanitizedResponseModel sanitizedResponseModel = this.this$0.sanitizedResponseGlobal;
                fJRSearchFragment.h0P4LE("updateAdapterForWidget FULL_UPDATE size=" + size + " page=" + enumC2361AAnYcstZqwV0 + " isCache=" + (sanitizedResponseModel != null ? Boxing.boxBoolean(sanitizedResponseModel.getIsCacheResponse()) : null));
                Tm.RFQ3AA8 rfq3aa8BnJzqfq = this.this$0.bnJzqfq();
                final ArrayList<Object> arrayList2 = this.$data;
                final FJRSearchFragment fJRSearchFragment2 = this.this$0;
                rfq3aa8BnJzqfq.updateAdapter(arrayList2, new Runnable() { // from class: net.one97.paytm.searchv2.ui.O5Z56VT6
                    @Override // java.lang.Runnable
                    public final void run() {
                        FJRSearchFragment.VVpVRy.invokeSuspend$lambda$0(fJRSearchFragment2, arrayList2);
                    }
                });
                this.this$0.hideLoading();
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((VVpVRy) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends com.paytm.utility.permission.JQAVH {
        public final /* synthetic */ Function1 aXYSYCVY;

        public W7Cnq5(Function1 function1) {
            this.aXYSYCVY = function1;
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onDenied(Context context, ArrayList arrayList) {
            super.onDenied(context, arrayList);
            SearchFragmentVM searchFragmentVM = FJRSearchFragment.this.viewModel;
            if (searchFragmentVM == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                searchFragmentVM = null;
            }
            searchFragmentVM.gSaZIdj("permission_decline");
            this.aXYSYCVY.invoke(Boolean.FALSE);
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onGranted(Context context, ArrayList arrayList) {
            SearchFragmentVM searchFragmentVM = FJRSearchFragment.this.viewModel;
            if (searchFragmentVM == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                searchFragmentVM = null;
            }
            searchFragmentVM.gSaZIdj("permission_success");
            this.aXYSYCVY.invoke(Boolean.TRUE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        int label;

        public XbU7b(Continuation<? super XbU7b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FJRSearchFragment.this.new XbU7b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (VX4rr.aXYSYCVY(500L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            FragmentSearchV2Binding fragmentSearchV2Binding = FJRSearchFragment.this.binding;
            if (fragmentSearchV2Binding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentSearchV2Binding = null;
            }
            fragmentSearchV2Binding.searchHeader.getFocusRequester().dUI84();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final Unit aDOYv(FJRSearchFragment fJRSearchFragment, Boolean bool) {
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            fJRSearchFragment.mJ8rD82V();
        }
        return Unit.INSTANCE;
    }

    public static final Unit bdisc7a(FJRSearchFragment fJRSearchFragment, ArrayList arrayList) {
        fJRSearchFragment.v0f69u99(arrayList);
        return Unit.INSTANCE;
    }

    public static final Unit cAStK(FJRSearchFragment fJRSearchFragment, net.one97.paytm.searchv2.utils.Lx1jI it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        IY86dI iY86dI = fJRSearchFragment.paytmVoiceSearch;
        SearchFragmentVM searchFragmentVM = null;
        if (iY86dI != null) {
            if (iY86dI == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paytmVoiceSearch");
                iY86dI = null;
            }
            FragmentActivity fragmentActivityRequireActivity = fJRSearchFragment.requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            iY86dI.dUI84(fragmentActivityRequireActivity);
        }
        if (it2 instanceof net.one97.paytm.searchv2.utils.Lx1jI.MY3jR) {
            fJRSearchFragment.hideLoading();
            fJRSearchFragment.aI4k8();
            net.one97.paytm.searchv2.utils.Lx1jI.MY3jR mY3jR = (net.one97.paytm.searchv2.utils.Lx1jI.MY3jR) it2;
            fJRSearchFragment.ofGNXQ6U(mY3jR.aXYSYCVY(), mY3jR.eszJ2B0a());
        } else if (it2 instanceof net.one97.paytm.searchv2.utils.Lx1jI.AAnYcst) {
            fJRSearchFragment.ot8ywK();
            fJRSearchFragment.qxaeMne0();
        } else if (it2 instanceof net.one97.paytm.searchv2.utils.Lx1jI.RFQ3AA8) {
            fJRSearchFragment.hideLoading();
            fJRSearchFragment.l9JoL();
            SearchFragmentVM searchFragmentVM2 = fJRSearchFragment.viewModel;
            if (searchFragmentVM2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                searchFragmentVM = searchFragmentVM2;
            }
            searchFragmentVM.l7N8t();
        } else if (it2 instanceof net.one97.paytm.searchv2.utils.Lx1jI.N1vNRFSd) {
            fJRSearchFragment.qxaeMne0();
            fJRSearchFragment.bJbjytx9(true);
        } else if (!(it2 instanceof net.one97.paytm.searchv2.utils.Lx1jI.LNd998w) && !(it2 instanceof net.one97.paytm.searchv2.utils.Lx1jI.XbU7b)) {
            throw new NoWhenBranchMatchedException();
        }
        return Unit.INSTANCE;
    }

    public static final void eHSR2Y6h(FJRSearchFragment fJRSearchFragment, boolean z10, View view, View view2) {
        Context context = fJRSearchFragment.getContext();
        SearchFragmentVM searchFragmentVM = null;
        if (!p497q7.LNd998w.dhljW(context != null ? context.getApplicationContext() : null)) {
            fJRSearchFragment.bJbjytx9(z10);
            return;
        }
        if (z10) {
            SearchFragmentVM searchFragmentVM2 = fJRSearchFragment.viewModel;
            if (searchFragmentVM2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                searchFragmentVM = searchFragmentVM2;
            }
            searchFragmentVM.vvJ24K(fJRSearchFragment.landingurl);
        } else if (fJRSearchFragment.searchViewText.length() == 0) {
            SearchFragmentVM searchFragmentVM3 = fJRSearchFragment.viewModel;
            if (searchFragmentVM3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                searchFragmentVM = searchFragmentVM3;
            }
            searchFragmentVM.vvJ24K(fJRSearchFragment.landingurl);
        } else {
            SearchFragmentVM searchFragmentVM4 = fJRSearchFragment.viewModel;
            if (searchFragmentVM4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                searchFragmentVM = searchFragmentVM4;
            }
            searchFragmentVM.mVyDwN(fJRSearchFragment.searchViewText);
        }
        view.setVisibility(8);
        fJRSearchFragment.fqMRXWn();
    }

    public static final void eQ6LSz5a(FJRSearchFragment fJRSearchFragment) {
        if (fJRSearchFragment.isAdded()) {
            fJRSearchFragment.tfU2Um2C();
        }
    }

    public static final Tm.RFQ3AA8 eeNMl(FJRSearchFragment fJRSearchFragment) {
        return new Tm.RFQ3AA8(fJRSearchFragment);
    }

    public static final Unit fHcjTPEy(FJRSearchFragment fJRSearchFragment, HashMap map) {
        SearchFragmentVM searchFragmentVM = fJRSearchFragment.viewModel;
        SearchFragmentVM searchFragmentVM2 = null;
        if (searchFragmentVM == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            searchFragmentVM = null;
        }
        searchFragmentVM.getMapperposition();
        Objects.toString(map);
        SearchFragmentVM searchFragmentVM3 = fJRSearchFragment.viewModel;
        if (searchFragmentVM3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            searchFragmentVM3 = null;
        }
        searchFragmentVM3.getMapperposition();
        Objects.toString(map);
        Intrinsics.checkNotNull(map, "null cannot be cast to non-null type java.util.HashMap<*, *>");
        Set setKeySet = map.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        Object objFirstOrNull = CollectionsKt.firstOrNull(setKeySet);
        Collection collectionValues = map.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        net.one97.paytm.searchv2.utils.Lx1jI lx1jI = (net.one97.paytm.searchv2.utils.Lx1jI) CollectionsKt.firstOrNull(collectionValues);
        SearchFragmentVM searchFragmentVM4 = fJRSearchFragment.viewModel;
        if (searchFragmentVM4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            searchFragmentVM2 = searchFragmentVM4;
        }
        searchFragmentVM2.getMapperposition();
        map.toString();
        Objects.toString(lx1jI);
        Objects.toString(objFirstOrNull);
        if (lx1jI instanceof net.one97.paytm.searchv2.utils.Lx1jI.XbU7b) {
            Objects.toString(objFirstOrNull);
            net.one97.paytm.searchv2.utils.Lx1jI.XbU7b xbU7b = (net.one97.paytm.searchv2.utils.Lx1jI.XbU7b) lx1jI;
            Object objEszJ2B0a = xbU7b.eszJ2B0a();
            Intrinsics.checkNotNull(objEszJ2B0a, "null cannot be cast to non-null type net.one97.storefront.modal.sfcommon.View");
            Objects.toString(((net.one97.storefront.modal.sfcommon.View) objEszJ2B0a).getItems());
            Tm.RFQ3AA8 rfq3aa8BnJzqfq = fJRSearchFragment.bnJzqfq();
            Intrinsics.checkNotNull(objFirstOrNull, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) objFirstOrNull).intValue();
            Object objEszJ2B0a2 = xbU7b.eszJ2B0a();
            Intrinsics.checkNotNull(objEszJ2B0a2, "null cannot be cast to non-null type net.one97.storefront.modal.sfcommon.View");
            rfq3aa8BnJzqfq.notifyItemChanged(iIntValue, (net.one97.storefront.modal.sfcommon.View) objEszJ2B0a2);
        } else if (lx1jI instanceof net.one97.paytm.searchv2.utils.Lx1jI.RFQ3AA8) {
            Objects.toString(objFirstOrNull);
            Tm.RFQ3AA8 rfq3aa8BnJzqfq2 = fJRSearchFragment.bnJzqfq();
            Intrinsics.checkNotNull(objFirstOrNull, "null cannot be cast to non-null type kotlin.Int");
            rfq3aa8BnJzqfq2.notifyItemRemoved(((Integer) objFirstOrNull).intValue());
        }
        return Unit.INSTANCE;
    }

    public static final Unit gQPRgpV(FJRSearchFragment fJRSearchFragment, Boolean bool) {
        fJRSearchFragment.isTypeGASent = true;
        return Unit.INSTANCE;
    }

    public static final Unit gVPJ4(FJRSearchFragment fJRSearchFragment, Properties properties) {
        Intrinsics.checkNotNull(properties);
        fJRSearchFragment.yxYvjLW(properties);
        return Unit.INSTANCE;
    }

    private final void getIntentData() {
        String strZDWsfFRp;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            if (getArguments() != null) {
                strZDWsfFRp = net.one97.paytm.searchv2.utils.Bv3FS.eszJ2B0a.eLbhX59K(getArguments());
            } else {
                Intent intent = activity.getIntent();
                strZDWsfFRp = intent != null ? net.one97.paytm.searchv2.utils.Bv3FS.eszJ2B0a.zDWsfFRp(intent) : null;
            }
            jMuFaJ(strZDWsfFRp);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideLoading() {
        FragmentSearchV2Binding fragmentSearchV2Binding = this.binding;
        if (fragmentSearchV2Binding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentSearchV2Binding = null;
        }
        fragmentSearchV2Binding.searchHeader.setSearchHeaderProgress(false);
    }

    public static final boolean hjl7J(FJRSearchFragment fJRSearchFragment, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 2) {
            p497q7.Lx1jI.kHUok5hr(fJRSearchFragment.getActivity(), 0);
            if (fJRSearchFragment.searchViewText.length() >= 3 && !fJRSearchFragment.isTypeGASent) {
                SearchFragmentVM searchFragmentVM = fJRSearchFragment.viewModel;
                if (searchFragmentVM == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    searchFragmentVM = null;
                }
                searchFragmentVM.vX83xAS8();
                fJRSearchFragment.isTypeGASent = true;
            }
        }
        return false;
    }

    private final void initViewModel() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            Context applicationContext = activity.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            uIJsixdt(new Wm.AAnYcst(applicationContext));
            Application application = activity.getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
            this.viewModel = (SearchFragmentVM) new KpPYc30(activity, new net.one97.paytm.searchv2.viewmodel.Lx1jI(application, ydWkWRd())).eszJ2B0a(SearchFragmentVM.class);
        }
        SearchFragmentVM searchFragmentVM = this.viewModel;
        SearchFragmentVM searchFragmentVM2 = null;
        if (searchFragmentVM == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            searchFragmentVM = null;
        }
        searchFragmentVM.x2wCHV(this.storefrontUiType);
        SearchFragmentVM searchFragmentVM3 = this.viewModel;
        if (searchFragmentVM3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            searchFragmentVM3 = null;
        }
        Long mtTimeOut = this.mtTimeOut;
        Intrinsics.checkNotNullExpressionValue(mtTimeOut, "mtTimeOut");
        searchFragmentVM3.eexffCIX(mtTimeOut.longValue());
        SearchFragmentVM searchFragmentVM4 = this.viewModel;
        if (searchFragmentVM4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            searchFragmentVM4 = null;
        }
        searchFragmentVM4.jbLylZb7(this.verticalId);
        SearchFragmentVM searchFragmentVM5 = this.viewModel;
        if (searchFragmentVM5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            searchFragmentVM5 = null;
        }
        searchFragmentVM5.i79wcYC(this.vertical);
        SearchFragmentVM searchFragmentVM6 = this.viewModel;
        if (searchFragmentVM6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            searchFragmentVM6 = null;
        }
        searchFragmentVM6.bx8pGa(this.noresulturl);
        SearchFragmentVM searchFragmentVM7 = this.viewModel;
        if (searchFragmentVM7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            searchFragmentVM7 = null;
        }
        searchFragmentVM7.jU0WYe(this.landingurl);
        SearchFragmentVM searchFragmentVM8 = this.viewModel;
        if (searchFragmentVM8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            searchFragmentVM2 = searchFragmentVM8;
        }
        searchFragmentVM2.vZVj6pRS(this.sfContainerMap, this);
    }

    private final int lJbmTkk() {
        Context context = getContext();
        return context != null ? ROakya.resolveColor$default(ROakya.SURFACE_4, context, p229he.LNd998w.white, null, 4, null) : p229he.LNd998w.white;
    }

    public static /* synthetic */ void m8HD8Uh(FJRSearchFragment fJRSearchFragment, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        fJRSearchFragment.wt5kWWR(z10);
    }

    public static final Unit mCGnzV2j(FJRSearchFragment fJRSearchFragment, net.one97.paytm.searchv2.utils.Lx1jI lx1jI) {
        fJRSearchFragment.ydGOtm8(lx1jI);
        return Unit.INSTANCE;
    }

    public static final Unit oc8Tbfa(FJRSearchFragment fJRSearchFragment, net.one97.storefront.modal.sfcommon.View view) {
        fJRSearchFragment.hideLoading();
        SFRVHybridAdapter.updateAdapter$default(fJRSearchFragment.bnJzqfq(), CollectionsKt.arrayListOf(view), null, 2, null);
        return Unit.INSTANCE;
    }

    public static final Unit odQfI1(FJRSearchFragment fJRSearchFragment, net.one97.paytm.searchv2.voicesearch.LNd998w lNd998w) {
        String accessibilityLabel;
        FragmentSearchV2Binding fragmentSearchV2Binding = null;
        if (Intrinsics.areEqual(lNd998w, net.one97.paytm.searchv2.voicesearch.LNd998w.MY3jR.eszJ2B0a)) {
            LogUtils.d("SearchFragmentVM", "Voice search Disabled in observer ");
            fJRSearchFragment.voiceSearchItem = null;
            FragmentSearchV2Binding fragmentSearchV2Binding2 = fJRSearchFragment.binding;
            if (fragmentSearchV2Binding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                fragmentSearchV2Binding = fragmentSearchV2Binding2;
            }
            fragmentSearchV2Binding.searchHeader.setVoiceSearchEnabled(false);
        } else {
            if (!(lNd998w instanceof net.one97.paytm.searchv2.voicesearch.LNd998w.AAnYcst)) {
                throw new NoWhenBranchMatchedException();
            }
            LogUtils.d("SearchFragmentVM", "Voice search Enabled in observer ");
            net.one97.paytm.searchv2.voicesearch.LNd998w.AAnYcst aAnYcst = (net.one97.paytm.searchv2.voicesearch.LNd998w.AAnYcst) lNd998w;
            fJRSearchFragment.voiceSearchItem = aAnYcst.eszJ2B0a();
            String strELbhX59K = aAnYcst.eLbhX59K();
            PaytmVoiceSearchConfiguration paytmVoiceSearchConfiguration = new PaytmVoiceSearchConfiguration(strELbhX59K == null ? "" : strELbhX59K, null, null, null, null, null, null, 0, 254, null);
            String strAXYSYCVY = aAnYcst.aXYSYCVY();
            if (strAXYSYCVY == null) {
                strAXYSYCVY = "";
            }
            String strZDWsfFRp = aAnYcst.zDWsfFRp();
            if (strZDWsfFRp == null) {
                strZDWsfFRp = "";
            }
            IY86dI iY86dI = new IY86dI(paytmVoiceSearchConfiguration, strAXYSYCVY, strZDWsfFRp);
            iY86dI.zDWsfFRp(fJRSearchFragment);
            fJRSearchFragment.paytmVoiceSearch = iY86dI;
            FragmentSearchV2Binding fragmentSearchV2Binding3 = fJRSearchFragment.binding;
            if (fragmentSearchV2Binding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentSearchV2Binding3 = null;
            }
            fragmentSearchV2Binding3.searchHeader.setVoiceSearchEnabled(true);
            FragmentSearchV2Binding fragmentSearchV2Binding4 = fJRSearchFragment.binding;
            if (fragmentSearchV2Binding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentSearchV2Binding4 = null;
            }
            HomeSearchHeaderComposeView homeSearchHeaderComposeView = fragmentSearchV2Binding4.searchHeader;
            IY86dI iY86dI2 = fJRSearchFragment.paytmVoiceSearch;
            if (iY86dI2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paytmVoiceSearch");
                iY86dI2 = null;
            }
            homeSearchHeaderComposeView.setPaytmVoiceSearch(iY86dI2);
            FragmentSearchV2Binding fragmentSearchV2Binding5 = fJRSearchFragment.binding;
            if (fragmentSearchV2Binding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentSearchV2Binding5 = null;
            }
            fragmentSearchV2Binding5.searchHeader.setMicClickListener(fJRSearchFragment.new N1vNRFSd());
            if (StringUtils.isEmpty(aAnYcst.eszJ2B0a().getmImageUrl())) {
                FragmentSearchV2Binding fragmentSearchV2Binding6 = fJRSearchFragment.binding;
                if (fragmentSearchV2Binding6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentSearchV2Binding6 = null;
                }
                fragmentSearchV2Binding6.searchHeader.setMicIconConfig(null);
            } else {
                FragmentSearchV2Binding fragmentSearchV2Binding7 = fJRSearchFragment.binding;
                if (fragmentSearchV2Binding7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    fragmentSearchV2Binding = fragmentSearchV2Binding7;
                }
                HomeSearchHeaderComposeView homeSearchHeaderComposeView2 = fragmentSearchV2Binding.searchHeader;
                String str = aAnYcst.eszJ2B0a().getmImageUrl();
                Accessibility accessibility = aAnYcst.eszJ2B0a().getAccessibility();
                if (accessibility == null || (accessibilityLabel = accessibility.getAccessibilityLabel()) == null) {
                    accessibilityLabel = "";
                }
                homeSearchHeaderComposeView2.setMicIconConfig(new p046bd.MY3jR.C0760MY3jR(str, accessibilityLabel).aXYSYCVY(p229he.XbU7b.mic).eLbhX59K(true).eszJ2B0a());
            }
        }
        return Unit.INSTANCE;
    }

    public static final Tm.AAnYcst rqdlQdup(FJRSearchFragment fJRSearchFragment) {
        Context contextRequireContext = fJRSearchFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        return new Tm.AAnYcst(contextRequireContext, fJRSearchFragment, fJRSearchFragment.storefrontUiType, fJRSearchFragment.getCustomAction());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showLoading() {
        FragmentSearchV2Binding fragmentSearchV2Binding = this.binding;
        if (fragmentSearchV2Binding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentSearchV2Binding = null;
        }
        fragmentSearchV2Binding.searchHeader.setSearchHeaderProgress(true);
    }

    public static final boolean t9z87atr(FJRSearchFragment fJRSearchFragment) {
        fJRSearchFragment.mr1fTNK(true);
        fJRSearchFragment.yx4qN1St();
        return true;
    }

    public static final Unit uwVTjyq(FJRSearchFragment fJRSearchFragment, List list) {
        int size = list != null ? list.size() : 0;
        net.one97.paytm.searchv2.utils.HicDZW hicDZWHmKWj3 = fJRSearchFragment.hmKWj3();
        fJRSearchFragment.h0P4LE("topRecent EMISSION recents=" + size + " page=" + (hicDZWHmKWj3 != null ? hicDZWHmKWj3.osx7Pl0E() : null));
        kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(fJRSearchFragment), Q5YIo.aXYSYCVY(), null, fJRSearchFragment.new LNd998w(list, null), 2, null);
        return Unit.INSTANCE;
    }

    public final void aNX6Tlo(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.oldQueryText = str;
    }

    public final boolean ag50RLn1() {
        return ((Boolean) this.searchCallMade.getValue()).booleanValue();
    }

    public final void b4SuACK(List committed) {
        boolean z10 = false;
        int i10 = 0;
        for (Object obj : committed) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            net.one97.storefront.modal.sfcommon.View view = obj instanceof net.one97.storefront.modal.sfcommon.View ? (net.one97.storefront.modal.sfcommon.View) obj : null;
            if (view != null && vxViW(view)) {
                List<Item> items = view.getItems();
                int size = items != null ? items.size() : 0;
                h0P4LE("applyRecentsUpdate NOTIFY_CHANGED pos=" + i10 + " items=" + size + " committedSize=" + committed.size());
                bnJzqfq().notifyModelChanged(i10);
                z10 = true;
            }
            i10 = i11;
        }
        if (z10) {
            return;
        }
        h0P4LE("applyRecentsUpdate NO_OP recent widget absent, committedSize=" + committed.size());
    }

    public final void bJbjytx9(final boolean isVoiceSearch) {
        hideLoading();
        qxaeMne0();
        l9JoL();
        FragmentSearchV2Binding fragmentSearchV2Binding = this.binding;
        if (fragmentSearchV2Binding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentSearchV2Binding = null;
        }
        final View noNetworkLayout = fragmentSearchV2Binding.noNetworkLayout;
        Intrinsics.checkNotNullExpressionValue(noNetworkLayout, "noNetworkLayout");
        noNetworkLayout.setVisibility(0);
        Context context = getContext();
        if (context != null) {
            TextView textView = (TextView) noNetworkLayout.findViewById(p229he.W7Cnq5.no_network_title);
            ROakya rOakya = ROakya.TEXT_NEUTRAL_STRONG;
            int i10 = p229he.LNd998w.title_color_regular;
            textView.setTextColor(ROakya.resolveColor$default(rOakya, context, i10, null, 4, null));
            ((TextView) noNetworkLayout.findViewById(p229he.W7Cnq5.no_network_msg)).setTextColor(ROakya.resolveColor$default(rOakya, context, i10, null, 4, null));
            int i11 = p229he.W7Cnq5.retry_network;
            TextView textView2 = (TextView) noNetworkLayout.findViewById(i11);
            ROakya rOakya2 = ROakya.TEXT_PRIMARY_STRONG;
            int i12 = p229he.LNd998w.cta_color_regular;
            textView2.setBackgroundTintList(ColorStateList.valueOf(ROakya.resolveColor$default(rOakya2, context, i12, null, 4, null)));
            ((TextView) noNetworkLayout.findViewById(i11)).setTextColor(ROakya.resolveColor$default(rOakya2, context, i12, null, 4, null));
            p740yc.MY3jR mY3jRAXYSYCVY = p740yc.RFQ3AA8.aXYSYCVY();
            if (mY3jRAXYSYCVY == null || !mY3jRAXYSYCVY.isDarkThemeEnabled(context)) {
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(context), Integer.valueOf(p229he.XbU7b.ic_no_internet_light), null, 2, null).e13FQ6(true), (ImageView) noNetworkLayout.findViewById(p229he.W7Cnq5.no_network_img), null, 2, null);
            } else {
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(context), Integer.valueOf(p229he.XbU7b.ic_no_internet_dark), null, 2, null).e13FQ6(true), (ImageView) noNetworkLayout.findViewById(p229he.W7Cnq5.no_network_img), null, 2, null);
            }
        }
        aI4k8();
        ((TextView) noNetworkLayout.findViewById(p229he.W7Cnq5.retry_network)).setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.searchv2.ui.XbU7b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FJRSearchFragment.eHSR2Y6h(this.njNibPNp, isVoiceSearch, noNetworkLayout, view);
            }
        });
    }

    public final void bglEEIR(SanitizedResponseModel data) {
        net.one97.paytm.searchv2.utils.HicDZW hicDZWHmKWj3 = hmKWj3();
        SearchFragmentVM searchFragmentVM = null;
        yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst enumC2361AAnYcstOsx7Pl0E = hicDZWHmKWj3 != null ? hicDZWHmKWj3.osx7Pl0E() : null;
        yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst enumC2361AAnYcst = yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst.NO_RESULT;
        if (enumC2361AAnYcstOsx7Pl0E != enumC2361AAnYcst) {
            net.one97.paytm.searchv2.utils.HicDZW hicDZWHmKWj4 = hmKWj3();
            if (hicDZWHmKWj4 != null) {
                hicDZWHmKWj4.rjljd6i(enumC2361AAnYcst);
            }
            SearchFragmentVM searchFragmentVM2 = this.viewModel;
            if (searchFragmentVM2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                searchFragmentVM2 = null;
            }
            searchFragmentVM2.dalcauvV(enumC2361AAnYcst);
        }
        l9JoL();
        String pageBgColor = data.getPageBgColor();
        if (pageBgColor != null) {
            this.currentBg = pageBgColor;
        }
        SearchFragmentVM searchFragmentVM3 = this.viewModel;
        if (searchFragmentVM3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            searchFragmentVM = searchFragmentVM3;
        }
        searchFragmentVM.jHZuq(data);
    }

    public final Tm.RFQ3AA8 bnJzqfq() {
        return (Tm.RFQ3AA8) this.adapter.getValue();
    }

    @Override // Vm.AAnYcst
    public void d1Kf5() {
        hKDYFgjB(getActivity());
    }

    public final void dNJwzjp3() {
        if (an89d.W7Cnq5.eszJ2B0a(this.stickyPillsList)) {
            return;
        }
        FragmentSearchV2Binding fragmentSearchV2Binding = this.binding;
        if (fragmentSearchV2Binding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentSearchV2Binding = null;
        }
        fragmentSearchV2Binding.searchPillsRv.scrollToPosition(0);
        vpxfL5().jAM6dcNA(0);
        vpxfL5().notifyItemChanged(vpxfL5().q1ORKN());
        vpxfL5().notifyItemChanged(vpxfL5().rjljd6i());
        vpxfL5().rJCQt16(vpxfL5().q1ORKN());
        Object obj = vpxfL5().getList().get(vpxfL5().q1ORKN());
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        vo5p9AUA((Item) obj, vpxfL5().q1ORKN());
    }

    public final void dmQvF(ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.topSearches = arrayList;
    }

    public final void eHqOrL0f(boolean z10) {
        this.crossClicked = z10;
    }

    public void f5ULtAb(int position) {
        if (!this.topSearches.isEmpty()) {
            this.topSearches.clear();
        }
        SearchFragmentVM searchFragmentVM = this.viewModel;
        SearchFragmentVM searchFragmentVM2 = null;
        if (searchFragmentVM == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            searchFragmentVM = null;
        }
        searchFragmentVM.mHsPVeZ1("", 1, "search_term_deleted", "search_term_deleted");
        if (position < 0 || this.searchViewList.isEmpty() || position >= this.searchViewList.size()) {
            this.searchViewList.size();
        } else {
            this.searchViewList.remove(position);
            h0P4LE("onClearClicked FULL_UPDATE pos=" + position + " newSize=" + this.searchViewList.size());
            SFRVHybridAdapter.updateAdapter$default(bnJzqfq(), this.searchViewList, null, 2, null);
        }
        SearchFragmentVM searchFragmentVM3 = this.viewModel;
        if (searchFragmentVM3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            searchFragmentVM2 = searchFragmentVM3;
        }
        searchFragmentVM2.gUh8W(this.verticalId);
    }

    public final void fXhhr6w() {
        SearchFragmentVM searchFragmentVM = this.viewModel;
        SearchFragmentVM searchFragmentVM2 = null;
        if (searchFragmentVM == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            searchFragmentVM = null;
        }
        searchFragmentVM.f65E22u(yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst.SEARCH, yCg4C59z());
        SearchFragmentVM searchFragmentVM3 = this.viewModel;
        if (searchFragmentVM3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            searchFragmentVM3 = null;
        }
        searchFragmentVM3.f65E22u(yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst.NO_RESULT, yCg4C59z());
        SearchFragmentVM searchFragmentVM4 = this.viewModel;
        if (searchFragmentVM4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            searchFragmentVM2 = searchFragmentVM4;
        }
        searchFragmentVM2.f65E22u(yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst.LANDING, yCg4C59z());
    }

    @Override // net.one97.paytm.design.element.RVm1H
    public void fgJ48(Function1 onPermissionResult) {
        Intrinsics.checkNotNullParameter(onPermissionResult, "onPermissionResult");
        SearchFragmentVM searchFragmentVM = this.viewModel;
        if (searchFragmentVM == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            searchFragmentVM = null;
        }
        searchFragmentVM.gSaZIdj("permission_screen_loaded");
        com.paytm.utility.permission.VVpVRy.osx7Pl0E(requireContext(), "android.permission.RECORD_AUDIO", com.paytm.utility.permission.VVpVRy.MY3jR.MICROPHONE, CJRCommonNetworkCall.VerticalId.HOME.toString(), "/h/search-screen-clpid-13745", "search", new W7Cnq5(onPermissionResult));
    }

    public final void fqMRXWn() {
        FragmentSearchV2Binding fragmentSearchV2Binding = this.binding;
        if (fragmentSearchV2Binding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentSearchV2Binding = null;
        }
        RecyclerView searchRv = fragmentSearchV2Binding.searchRv;
        Intrinsics.checkNotNullExpressionValue(searchRv, "searchRv");
        if (searchRv.getVisibility() == 8) {
            searchRv.setVisibility(0);
        }
    }

    public final void frcMSIWS(String bgColor) {
        FragmentSearchV2Binding fragmentSearchV2Binding = this.binding;
        if (fragmentSearchV2Binding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentSearchV2Binding = null;
        }
        ConstraintLayout constraintLayout = fragmentSearchV2Binding.rootView;
        constraintLayout.setBackgroundColor(SFSColorUtils.getParsedColor(bgColor, constraintLayout.getContext()));
    }

    public final CustomAction getCustomAction() {
        CustomAction customAction = this.customAction;
        if (customAction != null) {
            return customAction;
        }
        Intrinsics.throwUninitializedPropertyAccessException("customAction");
        return null;
    }

    @Override // net.one97.storefront.widgets.callback.PerfCustomizationListener
    /* JADX INFO: renamed from: getPreLayoutManager, reason: from getter */
    public SFPreInflateLayoutManager getPerformanceManager() {
        return this.performanceManager;
    }

    @Override // net.one97.paytm.common.entity.home.ITabFragment
    public String getStorefrontUIType() {
        return "v1";
    }

    @Override // net.one97.storefront.widgets.component.tooltip.TooltipViewProvider
    public View getTooltipView(int widgetType, int position) {
        net.one97.storefront.modal.sfcommon.View view;
        List<Item> items;
        LinkedHashMap<Integer, IWidgetProvider> sfWidgets;
        FragmentSearchV2Binding fragmentSearchV2Binding = null;
        if (widgetType == 107) {
            yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst enumC2361AAnYcst = yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst.LANDING;
            SearchFragmentVM searchFragmentVM = this.viewModel;
            if (searchFragmentVM == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                searchFragmentVM = null;
            }
            if (enumC2361AAnYcst == searchFragmentVM.zqwV0()) {
                Map map = this.sfContainerMap;
                SearchFragmentVM searchFragmentVM2 = this.viewModel;
                if (searchFragmentVM2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    searchFragmentVM2 = null;
                }
                SFContainer sFContainer = (SFContainer) map.get(searchFragmentVM2.zqwV0());
                SanitizedResponseModel previousSanitizeModel = sFContainer != null ? sFContainer.getPreviousSanitizeModel() : null;
                IWidgetProvider iWidgetProvider = (previousSanitizeModel == null || (sfWidgets = previousSanitizeModel.getSfWidgets()) == null) ? null : sfWidgets.get(Integer.valueOf(widgetType));
                BaseWidgetProvider baseWidgetProvider = iWidgetProvider instanceof BaseWidgetProvider ? (BaseWidgetProvider) iWidgetProvider : null;
                Item item = (baseWidgetProvider == null || (view = baseWidgetProvider.getView()) == null || (items = view.getItems()) == null) ? null : items.get(position);
                if (StringsKt.equals("search_bar", item != null ? item.getTag() : null, true)) {
                    FragmentSearchV2Binding fragmentSearchV2Binding2 = this.binding;
                    if (fragmentSearchV2Binding2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        fragmentSearchV2Binding = fragmentSearchV2Binding2;
                    }
                    return fragmentSearchV2Binding.searchHeader;
                }
            }
        }
        return null;
    }

    public final void gqSXcI(SanitizedResponseModel data) {
        if (rTaR0()) {
            return;
        }
        net.one97.paytm.searchv2.utils.HicDZW hicDZWHmKWj3 = hmKWj3();
        if (hicDZWHmKWj3 != null) {
            hicDZWHmKWj3.ivfTYNl();
        }
        net.one97.paytm.searchv2.utils.HicDZW hicDZWHmKWj4 = hmKWj3();
        SearchFragmentVM searchFragmentVM = null;
        yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst enumC2361AAnYcstOsx7Pl0E = hicDZWHmKWj4 != null ? hicDZWHmKWj4.osx7Pl0E() : null;
        yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst enumC2361AAnYcst = yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst.SEARCH;
        if (enumC2361AAnYcstOsx7Pl0E != enumC2361AAnYcst) {
            net.one97.paytm.searchv2.utils.HicDZW hicDZWHmKWj5 = hmKWj3();
            if (hicDZWHmKWj5 != null) {
                hicDZWHmKWj5.rjljd6i(enumC2361AAnYcst);
            }
            SearchFragmentVM searchFragmentVM2 = this.viewModel;
            if (searchFragmentVM2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                searchFragmentVM = searchFragmentVM2;
            }
            searchFragmentVM.dalcauvV(enumC2361AAnYcst);
        }
        zLvhw(data);
    }

    public final boolean hKDYFgjB(FragmentActivity activity) {
        if (vpxfL5().q1ORKN() != 0 && !this.stickyPillsList.isEmpty()) {
            net.one97.paytm.searchv2.utils.HicDZW hicDZWHmKWj3 = hmKWj3();
            if ((hicDZWHmKWj3 != null ? hicDZWHmKWj3.osx7Pl0E() : null) != yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst.NO_RESULT) {
                dNJwzjp3();
                return true;
            }
        }
        if (activity == null) {
            return false;
        }
        activity.finish();
        return false;
    }

    public final void hTBFqFPh() {
        ITooltipManager tooltipManager;
        SearchFragmentVM searchFragmentVM = this.viewModel;
        SearchFragmentVM searchFragmentVM2 = null;
        if (searchFragmentVM == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            searchFragmentVM = null;
        }
        Objects.toString(searchFragmentVM.zqwV0());
        SearchFragmentVM searchFragmentVM3 = this.viewModel;
        if (searchFragmentVM3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            searchFragmentVM3 = null;
        }
        if (searchFragmentVM3.zqwV0().equals(yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst.LANDING)) {
            Map map = this.sfContainerMap;
            SearchFragmentVM searchFragmentVM4 = this.viewModel;
            if (searchFragmentVM4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                searchFragmentVM2 = searchFragmentVM4;
            }
            SFContainer sFContainer = (SFContainer) map.get(searchFragmentVM2.zqwV0());
            if (sFContainer == null || (tooltipManager = sFContainer.getTooltipManager()) == null) {
                return;
            }
            tooltipManager.hideCurrentTooltip();
        }
    }

    /* JADX INFO: renamed from: hYBrF, reason: from getter */
    public final String getOldQueryText() {
        return this.oldQueryText;
    }

    public final void hb3ZhO() {
        EY5bX onBackPressedDispatcher;
        qCGxj();
        initViewModel();
        pkC1aPfm();
        kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new Lx1jI(null), 3, null);
        FragmentActivity activity = getActivity();
        if (activity == null || (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) == null) {
            return;
        }
        onBackPressedDispatcher.oZ7qYn(new Bv3FS());
    }

    public final net.one97.paytm.searchv2.utils.HicDZW hmKWj3() {
        net.one97.paytm.searchv2.utils.HicDZW hicDZW = this.multiGAImpl;
        if (hicDZW != null) {
            return hicDZW;
        }
        Intrinsics.throwUninitializedPropertyAccessException("multiGAImpl");
        return null;
    }

    public final void i73tA() {
        SFPreInflateLayoutManager sFPreInflateLayoutManager = this.performanceManager;
        FragmentSearchV2Binding fragmentSearchV2Binding = this.binding;
        FragmentSearchV2Binding fragmentSearchV2Binding2 = null;
        if (fragmentSearchV2Binding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentSearchV2Binding = null;
        }
        RecyclerView searchRv = fragmentSearchV2Binding.searchRv;
        Intrinsics.checkNotNullExpressionValue(searchRv, "searchRv");
        sFPreInflateLayoutManager.enableService(true, searchRv);
        SFPreInflateLayoutManager performanceManager = getPerformanceManager();
        FragmentSearchV2Binding fragmentSearchV2Binding3 = this.binding;
        if (fragmentSearchV2Binding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentSearchV2Binding2 = fragmentSearchV2Binding3;
        }
        RecyclerView searchRv2 = fragmentSearchV2Binding2.searchRv;
        Intrinsics.checkNotNullExpressionValue(searchRv2, "searchRv");
        performanceManager.prepareParentPool(searchRv2, getFragmentManager(), null, getCustomAction(), new GU39Hcg());
    }

    public final void ilErYR(net.one97.paytm.searchv2.voicesearch.MY3jR mY3jR) {
        Intrinsics.checkNotNullParameter(mY3jR, "<set-?>");
        this.voiceSearchHelper = mY3jR;
    }

    public final boolean isBottomTabFragment() {
        if (getArguments() == null) {
            return false;
        }
        Bundle arguments = getArguments();
        return arguments == null || arguments.getInt(SFConstants.HOME_FRAGMENT_POSITION, -1) != -1;
    }

    @Override // net.one97.storefront.widgets.component.tooltip.TooltipViewProvider
    public boolean isVerticalScreenActiveToShowTooltip() {
        return isAdded() && getView() != null && getLifecycle().aXYSYCVY().equals(androidx.lifecycle.VI3TfJlk.AAnYcst.RESUMED);
    }

    public final void jMuFaJ(String deeplink) {
        if (deeplink != null) {
            this.storefrontUiType = "v1";
            net.one97.paytm.searchv2.utils.Bv3FS bv3FS = net.one97.paytm.searchv2.utils.Bv3FS.eszJ2B0a;
            this.verticalId = bv3FS.qLLw0g(deeplink).length() > 0 ? bv3FS.qLLw0g(deeplink) : "-1";
            this.userSearchQuery = bv3FS.rjljd6i(deeplink);
            this.voicesearchenabled = bv3FS.q1ORKN(deeplink);
            this.vertical = bv3FS.zPJpxWz(deeplink);
            if (isBottomTabFragment()) {
                this.deeplink = deeplink;
            } else {
                this.landingurl = bv3FS.dUI84(deeplink, getContext());
                this.noresulturl = bv3FS.oZ7qYn(deeplink, getContext());
            }
        }
    }

    public final net.one97.paytm.searchv2.voicesearch.MY3jR k3ZBqHt3() {
        net.one97.paytm.searchv2.voicesearch.MY3jR mY3jR = this.voiceSearchHelper;
        if (mY3jR != null) {
            return mY3jR;
        }
        Intrinsics.throwUninitializedPropertyAccessException("voiceSearchHelper");
        return null;
    }

    @Override // net.one97.paytm.design.element.RVm1H
    public void kOOHmYh(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        net.one97.paytm.searchv2.voicesearch.MY3jR mY3jRK3ZBqHt3 = k3ZBqHt3();
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        mY3jRK3ZBqHt3.eszJ2B0a(text, fragmentActivityRequireActivity, new Function1() { // from class: net.one97.paytm.searchv2.ui.GU39Hcg
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FJRSearchFragment.cAStK(this.njNibPNp, (net.one97.paytm.searchv2.utils.Lx1jI) obj);
            }
        });
    }

    public final void l9JoL() {
        if (!this.stickyPillsList.isEmpty()) {
            this.stickyPillsList.clear();
        }
        FragmentSearchV2Binding fragmentSearchV2Binding = this.binding;
        FragmentSearchV2Binding fragmentSearchV2Binding2 = null;
        if (fragmentSearchV2Binding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentSearchV2Binding = null;
        }
        if (fragmentSearchV2Binding.searchPillsRv.getVisibility() != 8) {
            FragmentSearchV2Binding fragmentSearchV2Binding3 = this.binding;
            if (fragmentSearchV2Binding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                fragmentSearchV2Binding2 = fragmentSearchV2Binding3;
            }
            fragmentSearchV2Binding2.searchPillsRv.setVisibility(8);
        }
    }

    @Override // net.one97.paytm.searchv2.utils.XbU7b
    public void leZeY() {
        SearchFragmentVM searchFragmentVM = this.viewModel;
        if (searchFragmentVM == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            searchFragmentVM = null;
        }
        searchFragmentVM.mVyDwN(this.searchViewText);
    }

    public final void lgDOB(CWlPQz9u query) {
        Objects.toString(query);
        if (query.oZ7qYn().length() == 0) {
            this.queryReset = true;
        }
        if (query.oZ7qYn().length() == 1 && this.queryReset) {
            SearchFragmentVM searchFragmentVM = this.viewModel;
            if (searchFragmentVM == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                searchFragmentVM = null;
            }
            searchFragmentVM.iu8f9oI(query.oZ7qYn(), this.sanitizedResponseGlobal);
            this.queryReset = false;
        }
        if (query.oZ7qYn().length() == 0 && this.searchViewText.length() >= 3) {
            mJ8rD82V();
            return;
        }
        if (this.userSearchQuery.length() > 0 && !this.userSearchQuery.equals(query.oZ7qYn())) {
            this.userSearchQuery = "";
        }
        SearchFragmentVM searchFragmentVM2 = this.viewModel;
        if (searchFragmentVM2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            searchFragmentVM2 = null;
        }
        searchFragmentVM2.dPwO8aR(false);
        FragmentSearchV2Binding fragmentSearchV2Binding = this.binding;
        if (fragmentSearchV2Binding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentSearchV2Binding = null;
        }
        fragmentSearchV2Binding.searchHeader.setSearchQuery(query);
        this.searchViewText = query.oZ7qYn();
        IDClkQ0 iDClkQ0 = this.searchJob;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        this.searchJob = kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(this), null, null, new JQAVH(query, this, null), 3, null);
    }

    public final void loOdI(boolean forceLandingRestore) {
        SearchFragmentVM searchFragmentVM = this.viewModel;
        if (searchFragmentVM == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            searchFragmentVM = null;
        }
        searchFragmentVM.getRecentSearchIndex();
        if (this.topSearches.isEmpty()) {
            SearchFragmentVM searchFragmentVM2 = this.viewModel;
            if (searchFragmentVM2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                searchFragmentVM2 = null;
            }
            if (searchFragmentVM2.getRecentSearchIndex() >= 0) {
                SearchFragmentVM searchFragmentVM3 = this.viewModel;
                if (searchFragmentVM3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    searchFragmentVM3 = null;
                }
                if (searchFragmentVM3.getRecentSearchIndex() < this.searchViewList.size()) {
                    ArrayList arrayList = this.searchViewList;
                    SearchFragmentVM searchFragmentVM4 = this.viewModel;
                    if (searchFragmentVM4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        searchFragmentVM4 = null;
                    }
                    Object obj = arrayList.get(searchFragmentVM4.getRecentSearchIndex());
                    net.one97.storefront.modal.sfcommon.View view = obj instanceof net.one97.storefront.modal.sfcommon.View ? (net.one97.storefront.modal.sfcommon.View) obj : null;
                    if (view != null) {
                        view.setExternalState(net.one97.storefront.modal.sfcommon.View.ExternalProcessingState.PROCESSED);
                    }
                }
            }
        }
        net.one97.paytm.searchv2.utils.HicDZW hicDZWHmKWj3 = hmKWj3();
        yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst enumC2361AAnYcstOsx7Pl0E = hicDZWHmKWj3 != null ? hicDZWHmKWj3.osx7Pl0E() : null;
        yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst enumC2361AAnYcst = yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst.LANDING;
        if (enumC2361AAnYcstOsx7Pl0E != enumC2361AAnYcst) {
            net.one97.paytm.searchv2.utils.HicDZW hicDZWHmKWj4 = hmKWj3();
            if (hicDZWHmKWj4 != null) {
                hicDZWHmKWj4.rjljd6i(enumC2361AAnYcst);
            }
            SearchFragmentVM searchFragmentVM5 = this.viewModel;
            if (searchFragmentVM5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                searchFragmentVM5 = null;
            }
            searchFragmentVM5.dalcauvV(enumC2361AAnYcst);
        }
        FragmentSearchV2Binding fragmentSearchV2Binding = this.binding;
        if (fragmentSearchV2Binding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentSearchV2Binding = null;
        }
        fragmentSearchV2Binding.searchHeader.getSearchQuery().oZ7qYn();
        LogUtils.d(iKLSkMU1, "searchViewList in showOriginalContent called " + Thread.currentThread().getName());
        if (forceLandingRestore || this.preQuery.length() > 2 || this.crossClicked) {
            this.preQuery = "";
            h0P4LE("showOriginalContent FULL_UPDATE size=" + this.searchViewList.size() + " forceLandingRestore=" + forceLandingRestore + " crossClicked=" + this.crossClicked);
            SFRVHybridAdapter.updateAdapter$default(bnJzqfq(), this.searchViewList, null, 2, null);
        }
    }

    public final void m4NIP(boolean callAPI) {
        SearchFragmentVM searchFragmentVM = this.viewModel;
        if (searchFragmentVM != null) {
            if (callAPI) {
                if (searchFragmentVM == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    searchFragmentVM = null;
                }
                searchFragmentVM.vvJ24K(this.landingurl);
                return;
            }
            if (searchFragmentVM == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                searchFragmentVM = null;
            }
            SearchFragmentVM.cC1u7(searchFragmentVM, false, 1, null);
        }
    }

    public final void mJ8rD82V() {
        hideLoading();
        ot8ywK();
        qxaeMne0();
        fqMRXWn();
        SearchFragmentVM searchFragmentVM = this.viewModel;
        SearchFragmentVM searchFragmentVM2 = null;
        if (searchFragmentVM == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            searchFragmentVM = null;
        }
        SearchFragmentVM.eeGvX4e(searchFragmentVM, false, 1, null);
        if (this.searchViewList.isEmpty() || this.userSearchQuery.length() != 0) {
            showLoading();
            SearchFragmentVM searchFragmentVM3 = this.viewModel;
            if (searchFragmentVM3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                searchFragmentVM3 = null;
            }
            searchFragmentVM3.vvJ24K(this.landingurl);
        } else {
            o5jRF();
            loOdI(true);
        }
        l9JoL();
        SearchFragmentVM searchFragmentVM4 = this.viewModel;
        if (searchFragmentVM4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            searchFragmentVM2 = searchFragmentVM4;
        }
        searchFragmentVM2.lJEvO();
    }

    public final Object mfomz4e(ArrayList arrayList, Continuation continuation) {
        Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(Q5YIo.eLbhX59K(), new VVpVRy(arrayList, this, null), continuation);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }

    public final void mr1fTNK(boolean callAPI) {
        if (this.userSearchQuery.length() <= 0) {
            m4NIP(callAPI);
        } else if (callAPI) {
            showLoading();
            String str = this.userSearchQuery;
            uzOFe9(new CWlPQz9u(str, ECK8f.eszJ2B0a(str.length()), (Kuh1mAB7) null, 4, (DefaultConstructorMarker) null));
        }
    }

    public final void nXpFZpm(SanitizedResponseModel data) {
        SearchFragmentVM searchFragmentVM;
        net.one97.paytm.searchv2.utils.HicDZW hicDZWHmKWj3 = hmKWj3();
        ArrayList arrayListLyNDS = null;
        yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst enumC2361AAnYcstOsx7Pl0E = hicDZWHmKWj3 != null ? hicDZWHmKWj3.osx7Pl0E() : null;
        yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst enumC2361AAnYcst = yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst.LANDING;
        if (enumC2361AAnYcstOsx7Pl0E != enumC2361AAnYcst) {
            net.one97.paytm.searchv2.utils.HicDZW hicDZWHmKWj4 = hmKWj3();
            if (hicDZWHmKWj4 != null) {
                hicDZWHmKWj4.rjljd6i(enumC2361AAnYcst);
            }
            SearchFragmentVM searchFragmentVM2 = this.viewModel;
            if (searchFragmentVM2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                searchFragmentVM2 = null;
            }
            searchFragmentVM2.dalcauvV(enumC2361AAnYcst);
        }
        this.sanitizedResponseGlobal = data;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("#%06X", Arrays.copyOf(new Object[]{Integer.valueOf(16777215 & lJbmTkk())}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        this.currentBg = str;
        if (this.searchViewList.isEmpty()) {
            SanitizedResponseModel sanitizedResponseModel = this.sanitizedResponseGlobal;
            if (sanitizedResponseModel != null) {
                SearchFragmentVM searchFragmentVM3 = this.viewModel;
                if (searchFragmentVM3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    searchFragmentVM = null;
                } else {
                    searchFragmentVM = searchFragmentVM3;
                }
                arrayListLyNDS = SearchFragmentVM.lyNDS(searchFragmentVM, sanitizedResponseModel, this.topSearches, false, 4, null);
            }
            if (arrayListLyNDS != null) {
                this.searchViewList = arrayListLyNDS;
            }
        }
        l9JoL();
        zLvhw(data);
    }

    @Override // Vm.AAnYcst
    public void nZaGFW(CWlPQz9u text) {
        Intrinsics.checkNotNullParameter(text, "text");
        hTBFqFPh();
        lgDOB(text);
    }

    public final void o5jRF() {
        String pageBgColor;
        SanitizedResponseModel sanitizedResponseModel = this.sanitizedResponseGlobal;
        if (sanitizedResponseModel == null || (pageBgColor = sanitizedResponseModel.getPageBgColor()) == null) {
            qD9SsQx(lJbmTkk());
        } else {
            frcMSIWS(pageBgColor);
        }
    }

    public void oUtADv(Item item) {
        Intrinsics.checkNotNullParameter(item, "item");
        SearchFragmentVM searchFragmentVM = null;
        if (!this.isTypeGASent) {
            SearchFragmentVM searchFragmentVM2 = this.viewModel;
            if (searchFragmentVM2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                searchFragmentVM2 = null;
            }
            searchFragmentVM2.vX83xAS8();
            this.isTypeGASent = true;
        }
        item.setmImageUrl("");
        String str = item.getmName();
        if (str != null) {
            SearchFragmentVM searchFragmentVM3 = this.viewModel;
            if (searchFragmentVM3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                searchFragmentVM3 = null;
            }
            if (searchFragmentVM3.vtWRdB6(str, this.topSearches)) {
                return;
            }
            SearchFragmentVM searchFragmentVM4 = this.viewModel;
            if (searchFragmentVM4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                searchFragmentVM4 = null;
            }
            searchFragmentVM4.yTRok27e(str);
            if (item.getUrl() != null) {
                if (item.getCustomProperties().get("search_history") == null || item.getCustomProperties().getBoolean("search_history")) {
                    SearchFragmentVM searchFragmentVM5 = this.viewModel;
                    if (searchFragmentVM5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    } else {
                        searchFragmentVM = searchFragmentVM5;
                    }
                    searchFragmentVM.rOicYIrx(item, this.landingurl, this.verticalId);
                }
            }
        }
    }

    public final void ofGNXQ6U(NetworkCustomError error, CJRCommonNetworkCall networkCall) {
        try {
            int i10 = AAnYcst.eszJ2B0a[net.one97.paytm.searchv2.utils.Bv3FS.eszJ2B0a.eszJ2B0a(error).ordinal()];
            if (i10 == 1) {
                xDJjduz();
            } else if (i10 == 2 && networkCall != null) {
                bJbjytx9(false);
            }
        } catch (Exception unused) {
            xDJjduz();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (this.multiGAImpl == null) {
            zYX19F2d(new net.one97.paytm.searchv2.utils.HicDZW());
            net.one97.paytm.searchv2.utils.HicDZW hicDZWHmKWj3 = hmKWj3();
            if (hicDZWHmKWj3 != null) {
                hicDZWHmKWj3.zPJpxWz(yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst.LANDING);
            }
            net.one97.paytm.searchv2.utils.HicDZW hicDZWHmKWj4 = hmKWj3();
            if (hicDZWHmKWj4 != null) {
                hicDZWHmKWj4.zPJpxWz(yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst.SEARCH);
            }
            net.one97.paytm.searchv2.utils.HicDZW hicDZWHmKWj5 = hmKWj3();
            if (hicDZWHmKWj5 != null) {
                hicDZWHmKWj5.zPJpxWz(yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst.NO_RESULT);
            }
            bnJzqfq().setGaListener(hmKWj3());
        }
    }

    @Override // Ld.MY3jR, net.one97.paytm.common.entity.home.ITabFragment
    public boolean onBackPressed() {
        return hKDYFgjB(null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getIntentData();
        if (isBottomTabFragment()) {
            return;
        }
        hb3ZhO();
    }

    @Override // net.one97.paytm.common.entity.home.ITabFragment
    public void onDeeplink(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.fluxManager.eLbhX59K();
    }

    @Override // net.one97.paytm.common.entity.home.ITabFragment
    public void onHomeSettle() {
        if (getActivity() != null) {
            net.one97.paytm.searchv2.utils.Bv3FS bv3FS = net.one97.paytm.searchv2.utils.Bv3FS.eszJ2B0a;
            String str = this.deeplink;
            if (str == null) {
                str = "";
            }
            this.landingurl = bv3FS.dUI84(str, getContext());
            String str2 = this.deeplink;
            this.noresulturl = bv3FS.oZ7qYn(str2 != null ? str2 : "", getContext());
        }
        hb3ZhO();
        wt5kWWR(false);
    }

    @Override // net.one97.storefront.widgets.callback.VerticalVHClickListener
    public boolean onItemClick(Item item, int position) {
        Intrinsics.checkNotNullParameter(item, "item");
        hTBFqFPh();
        net.one97.paytm.searchv2.utils.HicDZW hicDZWHmKWj3 = hmKWj3();
        if ((hicDZWHmKWj3 != null ? hicDZWHmKWj3.osx7Pl0E() : null) == yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst.SEARCH) {
            oUtADv(item);
        }
        SFArtifact.getInstance().getCommunicationListener().handleDeepLink(getActivity(), item);
        return true;
    }

    @Override // net.one97.storefront.widgets.callback.VerticalVHClickListener
    public boolean onLocalVerticalViewAllClick(net.one97.storefront.modal.sfcommon.View view, String url) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(url, "url");
        SearchFragmentVM searchFragmentVM = null;
        if (StringsKt.equals(Uri.parse(url).getQueryParameter("action"), "clrrecent", true)) {
            SearchFragmentVM searchFragmentVM2 = this.viewModel;
            if (searchFragmentVM2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                searchFragmentVM = searchFragmentVM2;
            }
            f5ULtAb(searchFragmentVM.getRecentSearchIndex());
            return true;
        }
        te3k8(view);
        String queryParameter = Uri.parse(StringsKt.replace$default(url, "&", "$", false, 4, (Object) null)).getQueryParameter("url");
        String strReplace$default = queryParameter != null ? StringsKt.replace$default(queryParameter, "$", "&", false, 4, (Object) null) : null;
        if (strReplace$default != null) {
            SearchFragmentVM searchFragmentVM3 = this.viewModel;
            if (searchFragmentVM3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                searchFragmentVM = searchFragmentVM3;
            }
            searchFragmentVM.um2Aw(strReplace$default);
        }
        return true;
    }

    @Override // Ld.MY3jR, net.one97.paytm.common.entity.home.ITabFragment
    public RecyclerView onRVScroll() {
        FragmentSearchV2Binding fragmentSearchV2Binding = this.binding;
        if (fragmentSearchV2Binding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentSearchV2Binding = null;
        }
        return fragmentSearchV2Binding.searchRv;
    }

    @Override // net.one97.paytm.common.entity.home.ITabFragment
    public void onTabReSelected() {
        FragmentSearchV2Binding fragmentSearchV2Binding = this.binding;
        FragmentSearchV2Binding fragmentSearchV2Binding2 = null;
        if (fragmentSearchV2Binding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentSearchV2Binding = null;
        }
        if (fragmentSearchV2Binding.searchRv.computeVerticalScrollOffset() > 0) {
            FragmentSearchV2Binding fragmentSearchV2Binding3 = this.binding;
            if (fragmentSearchV2Binding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                fragmentSearchV2Binding2 = fragmentSearchV2Binding3;
            }
            fragmentSearchV2Binding2.searchRv.smoothScrollToPosition(0);
        }
    }

    @Override // net.one97.paytm.common.entity.home.ITabFragment
    public void onTabSelected() {
        ag50RLn1();
    }

    @Override // net.one97.storefront.widgets.callback.VerticalVHClickListener
    public boolean onToggleClick(Item item, int i10, boolean z10) {
        return VerticalVHClickListener.DefaultImpls.onToggleClick(this, item, i10, z10);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        FragmentSearchV2Binding fragmentSearchV2Binding = null;
        if (!isBottomTabFragment()) {
            m8HD8Uh(this, false, 1, null);
        }
        FragmentSearchV2Binding fragmentSearchV2Binding2 = this.binding;
        if (fragmentSearchV2Binding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentSearchV2Binding = fragmentSearchV2Binding2;
        }
        fragmentSearchV2Binding.executePendingBindings();
    }

    @Override // Vm.AAnYcst
    public void oqgjooY() {
        hTBFqFPh();
    }

    public final void ot8ywK() {
        FragmentSearchV2Binding fragmentSearchV2Binding = this.binding;
        if (fragmentSearchV2Binding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentSearchV2Binding = null;
        }
        View noNetworkLayout = fragmentSearchV2Binding.noNetworkLayout;
        Intrinsics.checkNotNullExpressionValue(noNetworkLayout, "noNetworkLayout");
        noNetworkLayout.setVisibility(8);
    }

    /* JADX INFO: renamed from: pI1P8L2, reason: from getter */
    public final ArrayList getTopSearches() {
        return this.topSearches;
    }

    public final void pjQhqb(Long l10) {
        this.debounceTime = l10;
    }

    public final void pkC1aPfm() {
        Wm.MY3jR mY3jRYdWkWRd = ydWkWRd();
        String str = this.verticalId;
        androidx.lifecycle.VI3TfJlk lifecycle = getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        ilErYR(new net.one97.paytm.searchv2.voicesearch.AAnYcst(mY3jRYdWkWRd, null, str, lifecycle, 2, null));
    }

    @Override // net.one97.storefront.widgets.component.tooltip.TooltipViewProvider
    public void prepareForWalkthroughStart() {
        TooltipViewProvider.DefaultImpls.prepareForWalkthroughStart(this);
    }

    public final void qCGxj() {
        String str;
        if (getActivity() == null || (str = this.deeplink) == null) {
            return;
        }
        jMuFaJ(str);
    }

    public final void qD9SsQx(int bgColor) {
        FragmentSearchV2Binding fragmentSearchV2Binding = this.binding;
        if (fragmentSearchV2Binding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentSearchV2Binding = null;
        }
        fragmentSearchV2Binding.rootView.setBackgroundColor(bgColor);
    }

    public final void qYChtxHu() {
        SearchFragmentVM searchFragmentVM = this.viewModel;
        SearchFragmentVM searchFragmentVM2 = null;
        if (searchFragmentVM == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            searchFragmentVM = null;
        }
        yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst enumC2361AAnYcst = yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst.LANDING;
        searchFragmentVM.ovlLw(enumC2361AAnYcst, s6YWl(enumC2361AAnYcst));
        SearchFragmentVM searchFragmentVM3 = this.viewModel;
        if (searchFragmentVM3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            searchFragmentVM3 = null;
        }
        yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst enumC2361AAnYcst2 = yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst.SEARCH;
        searchFragmentVM3.ovlLw(enumC2361AAnYcst2, s6YWl(enumC2361AAnYcst2));
        SearchFragmentVM searchFragmentVM4 = this.viewModel;
        if (searchFragmentVM4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            searchFragmentVM2 = searchFragmentVM4;
        }
        yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst enumC2361AAnYcst3 = yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst.NO_RESULT;
        searchFragmentVM2.ovlLw(enumC2361AAnYcst3, s6YWl(enumC2361AAnYcst3));
    }

    public final void qi41xwp(SanitizedResponseModel data, Function1 functionToCall) {
        functionToCall.invoke(data);
    }

    public final void qxaeMne0() {
        FragmentSearchV2Binding fragmentSearchV2Binding = this.binding;
        if (fragmentSearchV2Binding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentSearchV2Binding = null;
        }
        View somethingWrongLayout = fragmentSearchV2Binding.somethingWrongLayout;
        Intrinsics.checkNotNullExpressionValue(somethingWrongLayout, "somethingWrongLayout");
        if (somethingWrongLayout.getVisibility() == 0) {
            somethingWrongLayout.setVisibility(8);
        }
    }

    public final void r3XKhbvb(ArrayList newList) {
        List listSMxPLer = bnJzqfq().sMxPLer();
        if (listSMxPLer.isEmpty()) {
            h0P4LE("applyRecentsUpdate FULL_UPDATE reason=rv_empty newSize=" + newList.size());
            SFRVHybridAdapter.updateAdapter$default(bnJzqfq(), newList, null, 2, null);
            return;
        }
        net.one97.paytm.searchv2.utils.GU39Hcg gU39HcgEszJ2B0a = net.one97.paytm.searchv2.utils.GU39Hcg.eszJ2B0a.eszJ2B0a(listSMxPLer, newList);
        if (gU39HcgEszJ2B0a instanceof net.one97.paytm.searchv2.utils.GU39Hcg.LNd998w) {
            b4SuACK(listSMxPLer);
            return;
        }
        if (gU39HcgEszJ2B0a instanceof net.one97.paytm.searchv2.utils.GU39Hcg.AAnYcst) {
            ybuvckV((net.one97.paytm.searchv2.utils.GU39Hcg.AAnYcst) gU39HcgEszJ2B0a, newList);
            return;
        }
        if (gU39HcgEszJ2B0a instanceof net.one97.paytm.searchv2.utils.GU39Hcg.RFQ3AA8) {
            net.one97.paytm.searchv2.utils.GU39Hcg.RFQ3AA8 rfq3aa8 = (net.one97.paytm.searchv2.utils.GU39Hcg.RFQ3AA8) gU39HcgEszJ2B0a;
            h0P4LE("applyRecentsUpdate REMOVE pos=" + rfq3aa8.aXYSYCVY() + " committedSize=" + listSMxPLer.size());
            bnJzqfq().notifyModelRemovedWithModel(rfq3aa8.aXYSYCVY(), rfq3aa8.eszJ2B0a());
            return;
        }
        if (!(gU39HcgEszJ2B0a instanceof net.one97.paytm.searchv2.utils.GU39Hcg.N1vNRFSd)) {
            throw new NoWhenBranchMatchedException();
        }
        h0P4LE("applyRecentsUpdate FULL_UPDATE reason=list_mismatch committedSize=" + listSMxPLer.size() + " newSize=" + newList.size());
        SFRVHybridAdapter.updateAdapter$default(bnJzqfq(), newList, null, 2, null);
    }

    public final void rDW7xvU(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.preQuery = str;
    }

    public final boolean rTaR0() {
        int length = this.searchViewText.length();
        return 1 <= length && length < 3;
    }

    public final SFDataObserver s6YWl(yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst page) {
        return new RFQ3AA8(page, this);
    }

    public final void setCustomAction(CustomAction customAction) {
        Intrinsics.checkNotNullParameter(customAction, "<set-?>");
        this.customAction = customAction;
    }

    public final void te3k8(net.one97.storefront.modal.sfcommon.View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        FragmentSearchV2Binding fragmentSearchV2Binding = null;
        if (!this.isTypeGASent) {
            SearchFragmentVM searchFragmentVM = this.viewModel;
            if (searchFragmentVM == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                searchFragmentVM = null;
            }
            searchFragmentVM.vX83xAS8();
            this.isTypeGASent = true;
        }
        int i10 = 0;
        p497q7.Lx1jI.kHUok5hr(getActivity(), 0);
        int size = this.stickyPillsList.size();
        while (true) {
            if (i10 >= size) {
                i10 = -1;
                break;
            } else if (((Item) this.stickyPillsList.get(i10)).getTag() != null && view.getmViewTag() != null && StringsKt.equals(((Item) this.stickyPillsList.get(i10)).getTag(), view.getmViewTag(), true)) {
                break;
            } else {
                i10++;
            }
        }
        if (i10 != -1) {
            FragmentSearchV2Binding fragmentSearchV2Binding2 = this.binding;
            if (fragmentSearchV2Binding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                fragmentSearchV2Binding = fragmentSearchV2Binding2;
            }
            fragmentSearchV2Binding.searchPillsRv.scrollToPosition(i10);
            vpxfL5().jAM6dcNA(i10);
            vpxfL5().notifyItemChanged(vpxfL5().q1ORKN());
            vpxfL5().notifyItemChanged(vpxfL5().rjljd6i());
            vpxfL5().rJCQt16(vpxfL5().q1ORKN());
        }
    }

    public final void tfU2Um2C() {
        FragmentSearchV2Binding fragmentSearchV2Binding = this.binding;
        if (fragmentSearchV2Binding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentSearchV2Binding = null;
        }
        RecyclerView.VI3TfJlk layoutManager = fragmentSearchV2Binding.searchRv.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager == null) {
            return;
        }
        linearLayoutManager.scrollToPositionWithOffset(0, 0);
    }

    public final void uIJsixdt(Wm.MY3jR mY3jR) {
        Intrinsics.checkNotNullParameter(mY3jR, "<set-?>");
        this.repo = mY3jR;
    }

    public final void uQYm2Wum() {
        FragmentSearchV2Binding fragmentSearchV2Binding = this.binding;
        FragmentSearchV2Binding fragmentSearchV2Binding2 = null;
        if (fragmentSearchV2Binding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentSearchV2Binding = null;
        }
        HomeSearchHeaderComposeView homeSearchHeaderComposeView = fragmentSearchV2Binding.searchHeader;
        SearchFragmentVM searchFragmentVM = this.viewModel;
        if (searchFragmentVM == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            searchFragmentVM = null;
        }
        homeSearchHeaderComposeView.setViewModel(searchFragmentVM);
        FragmentSearchV2Binding fragmentSearchV2Binding3 = this.binding;
        if (fragmentSearchV2Binding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentSearchV2Binding3 = null;
        }
        fragmentSearchV2Binding3.searchHeader.setEventListener(this);
        FragmentSearchV2Binding fragmentSearchV2Binding4 = this.binding;
        if (fragmentSearchV2Binding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentSearchV2Binding2 = fragmentSearchV2Binding4;
        }
        fragmentSearchV2Binding2.searchHeader.setDebounceTime(this.debounceTime);
    }

    public final void uzOFe9(CWlPQz9u query) {
        lgDOB(query);
    }

    public final void v0f69u99(ArrayList pillsList) {
        if (pillsList == null || pillsList.isEmpty()) {
            l9JoL();
            return;
        }
        this.stickyPillsList.clear();
        this.stickyPillsList.addAll(pillsList);
        FragmentSearchV2Binding fragmentSearchV2Binding = this.binding;
        FragmentSearchV2Binding fragmentSearchV2Binding2 = null;
        if (fragmentSearchV2Binding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentSearchV2Binding = null;
        }
        fragmentSearchV2Binding.searchPillsRv.setVisibility(0);
        vpxfL5().jAM6dcNA(0);
        vpxfL5().updateList(this.stickyPillsList);
        FragmentSearchV2Binding fragmentSearchV2Binding3 = this.binding;
        if (fragmentSearchV2Binding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentSearchV2Binding2 = fragmentSearchV2Binding3;
        }
        fragmentSearchV2Binding2.searchPillsRv.scrollToPosition(0);
    }

    @Override // Vm.AAnYcst
    public void vOPeUOp() {
        this.crossClicked = true;
        this.searchViewText = "";
        this.userSearchQuery = "";
        mJ8rD82V();
        SearchFragmentVM searchFragmentVM = this.viewModel;
        if (searchFragmentVM == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            searchFragmentVM = null;
        }
        searchFragmentVM.dPwO8aR(false);
    }

    public final void veWbWp(Long l10) {
        this.mtTimeOut = l10;
    }

    @Override // Vm.MY3jR
    public void vo5p9AUA(Item item, int position) {
        Intrinsics.checkNotNullParameter(item, "item");
        SearchFragmentVM searchFragmentVM = null;
        if (!this.isTypeGASent) {
            SearchFragmentVM searchFragmentVM2 = this.viewModel;
            if (searchFragmentVM2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                searchFragmentVM2 = null;
            }
            searchFragmentVM2.vX83xAS8();
            this.isTypeGASent = true;
        }
        p497q7.Lx1jI.kHUok5hr(getActivity(), 0);
        FragmentSearchV2Binding fragmentSearchV2Binding = this.binding;
        if (fragmentSearchV2Binding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentSearchV2Binding = null;
        }
        fragmentSearchV2Binding.searchPillsRv.scrollToPosition(position);
        if (item.getMUrl() != null) {
            SearchFragmentVM searchFragmentVM3 = this.viewModel;
            if (searchFragmentVM3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                searchFragmentVM3 = null;
            }
            String mUrl = item.getMUrl();
            Intrinsics.checkNotNullExpressionValue(mUrl, "getMUrl(...)");
            searchFragmentVM3.um2Aw(mUrl);
            SearchFragmentVM searchFragmentVM4 = this.viewModel;
            if (searchFragmentVM4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                searchFragmentVM = searchFragmentVM4;
            }
            searchFragmentVM.gQqCm(item);
        }
    }

    public final Tm.AAnYcst vpxfL5() {
        return (Tm.AAnYcst) this.pAdapter.getValue();
    }

    public final boolean vxViW(net.one97.storefront.modal.sfcommon.View widget) {
        if (!Intrinsics.areEqual(ViewHolderFactory.TYPE_SHORTCUT_WIDGET, widget.getType())) {
            return false;
        }
        Object externalConfig = widget.getExternalConfig();
        Map map = externalConfig instanceof Map ? (Map) externalConfig : null;
        return Intrinsics.areEqual(map != null ? map.get("method") : null, SFConstants.RECENT_SEARCH);
    }

    public final void vxfwH() {
        qYChtxHu();
    }

    @Override // net.one97.paytm.design.element.RVm1H
    public void wF4dOnYr() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(this), null, null, new XbU7b(null), 3, null);
    }

    public final void waq9tYt(String query) {
        showLoading();
        ot8ywK();
        qxaeMne0();
        fqMRXWn();
        l9JoL();
        SearchFragmentVM searchFragmentVM = this.viewModel;
        if (searchFragmentVM == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            searchFragmentVM = null;
        }
        searchFragmentVM.puVo4fuE(query);
    }

    public final void wt5kWWR(boolean fromLifecycle) {
        uQYm2Wum();
        fXhhr6w();
        vxfwH();
        xpUQKT();
        yhHcx();
        mr1fTNK(fromLifecycle);
        zDOLcbc();
    }

    public final void xDJjduz() {
        ot8ywK();
        FragmentSearchV2Binding fragmentSearchV2Binding = this.binding;
        if (fragmentSearchV2Binding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentSearchV2Binding = null;
        }
        View somethingWrongLayout = fragmentSearchV2Binding.somethingWrongLayout;
        Intrinsics.checkNotNullExpressionValue(somethingWrongLayout, "somethingWrongLayout");
        if (somethingWrongLayout.getVisibility() == 8) {
            somethingWrongLayout.setVisibility(0);
        }
        Context context = getContext();
        if (context != null) {
            TextView textView = (TextView) somethingWrongLayout.findViewById(p229he.W7Cnq5.something_wrong_title);
            ROakya rOakya = ROakya.TEXT_NEUTRAL_STRONG;
            int i10 = p229he.LNd998w.title_color_regular;
            textView.setTextColor(ROakya.resolveColor$default(rOakya, context, i10, null, 4, null));
            ((TextView) somethingWrongLayout.findViewById(p229he.W7Cnq5.something_wromg_msg)).setTextColor(ROakya.resolveColor$default(rOakya, context, i10, null, 4, null));
            p740yc.MY3jR mY3jRAXYSYCVY = p740yc.RFQ3AA8.aXYSYCVY();
            if (mY3jRAXYSYCVY == null || !mY3jRAXYSYCVY.isDarkThemeEnabled(context)) {
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(context), Integer.valueOf(p229he.XbU7b.ic_warning_light), null, 2, null).e13FQ6(true), (ImageView) somethingWrongLayout.findViewById(p229he.W7Cnq5.something_wrong_img), null, 2, null);
            } else {
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(context), Integer.valueOf(p229he.XbU7b.ic_warning_dark), null, 2, null).e13FQ6(true), (ImageView) somethingWrongLayout.findViewById(p229he.W7Cnq5.something_wrong_img), null, 2, null);
            }
        }
    }

    public final void xpUQKT() {
        FragmentActivity activity;
        ActionBar actionBar;
        FragmentActivity activity2 = getActivity();
        FragmentSearchV2Binding fragmentSearchV2Binding = null;
        if ((activity2 != null ? activity2.getActionBar() : null) != null && (activity = getActivity()) != null && (actionBar = activity.getActionBar()) != null) {
            actionBar.hide();
        }
        FragmentSearchV2Binding fragmentSearchV2Binding2 = this.binding;
        if (fragmentSearchV2Binding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentSearchV2Binding2 = null;
        }
        RecyclerView recyclerView = fragmentSearchV2Binding2.searchRv;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 1, false));
        recyclerView.setItemAnimator(null);
        FragmentSearchV2Binding fragmentSearchV2Binding3 = this.binding;
        if (fragmentSearchV2Binding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentSearchV2Binding = fragmentSearchV2Binding3;
        }
        fragmentSearchV2Binding.searchRv.setOnTouchListener(new View.OnTouchListener() { // from class: net.one97.paytm.searchv2.ui.N1vNRFSd
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return FJRSearchFragment.hjl7J(this.njNibPNp, view, motionEvent);
            }
        });
        if (isBottomTabFragment()) {
            return;
        }
        yx4qN1St();
    }

    public final void xpah1X() {
        FragmentSearchV2Binding fragmentSearchV2Binding = this.binding;
        if (fragmentSearchV2Binding == null) {
            return;
        }
        if (fragmentSearchV2Binding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentSearchV2Binding = null;
        }
        fragmentSearchV2Binding.searchRv.post(new Runnable() { // from class: net.one97.paytm.searchv2.ui.W7Cnq5
            @Override // java.lang.Runnable
            public final void run() {
                FJRSearchFragment.eQ6LSz5a(this.njNibPNp);
            }
        });
    }

    public final SFLifeCycleDataModel yCg4C59z() {
        RkdvoZ viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        FragmentSearchV2Binding fragmentSearchV2Binding = this.binding;
        if (fragmentSearchV2Binding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentSearchV2Binding = null;
        }
        RecyclerView searchRv = fragmentSearchV2Binding.searchRv;
        Intrinsics.checkNotNullExpressionValue(searchRv, "searchRv");
        return new SFLifeCycleDataModel(viewLifecycleOwner, searchRv, bnJzqfq(), hmKWj3(), getCustomAction(), (IGAEnableListener) null, 32, (DefaultConstructorMarker) null);
    }

    public final void ybuvckV(net.one97.paytm.searchv2.utils.GU39Hcg.AAnYcst delta, ArrayList newList) {
        Object objEszJ2B0a = delta.eszJ2B0a();
        net.one97.storefront.modal.sfcommon.View view = objEszJ2B0a instanceof net.one97.storefront.modal.sfcommon.View ? (net.one97.storefront.modal.sfcommon.View) objEszJ2B0a : null;
        if (view == null) {
            h0P4LE("applyRecentsUpdate FULL_UPDATE reason=inserted_model_not_sf_view");
            SFRVHybridAdapter.updateAdapter$default(bnJzqfq(), newList, null, 2, null);
            return;
        }
        h0P4LE("applyRecentsUpdate INSERT pos=" + delta.aXYSYCVY() + " newSize=" + newList.size());
        bnJzqfq().notifyModelRangeInserted(delta.aXYSYCVY(), CollectionsKt.listOf(view));
    }

    public final void ydGOtm8(net.one97.paytm.searchv2.utils.Lx1jI it2) {
        if (rTaR0()) {
            return;
        }
        if (it2 instanceof net.one97.paytm.searchv2.utils.Lx1jI.XbU7b) {
            ot8ywK();
            qxaeMne0();
            fqMRXWn();
            if (!StringUtils.isEmpty(this.currentBg)) {
                frcMSIWS(this.currentBg);
            }
            kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(this), Q5YIo.aXYSYCVY(), null, new SFMiYa(it2, null), 2, null);
            return;
        }
        if (it2 instanceof net.one97.paytm.searchv2.utils.Lx1jI.MY3jR) {
            hideLoading();
            aI4k8();
            net.one97.paytm.searchv2.utils.Lx1jI.MY3jR mY3jR = (net.one97.paytm.searchv2.utils.Lx1jI.MY3jR) it2;
            ofGNXQ6U(mY3jR.aXYSYCVY(), mY3jR.eszJ2B0a());
            return;
        }
        if (it2 instanceof net.one97.paytm.searchv2.utils.Lx1jI.AAnYcst) {
            showLoading();
            return;
        }
        if (it2 instanceof net.one97.paytm.searchv2.utils.Lx1jI.N1vNRFSd) {
            qxaeMne0();
            bJbjytx9(false);
        } else if (it2 instanceof net.one97.paytm.searchv2.utils.Lx1jI.RFQ3AA8) {
            hideLoading();
            l9JoL();
        } else if (it2 instanceof net.one97.paytm.searchv2.utils.Lx1jI.LNd998w) {
            hideLoading();
            aI4k8();
            xDJjduz();
        }
    }

    public final Wm.MY3jR ydWkWRd() {
        Wm.MY3jR mY3jR = this.repo;
        if (mY3jR != null) {
            return mY3jR;
        }
        Intrinsics.throwUninitializedPropertyAccessException("repo");
        return null;
    }

    public final void yhHcx() {
        SearchFragmentVM searchFragmentVM = this.viewModel;
        SearchFragmentVM searchFragmentVM2 = null;
        if (searchFragmentVM == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            searchFragmentVM = null;
        }
        searchFragmentVM.getSearchPlaceHolderLiveData().observe(getViewLifecycleOwner(), new HicDZW(new Function1() { // from class: net.one97.paytm.searchv2.ui.AAnYcst
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FJRSearchFragment.gVPJ4(this.njNibPNp, (Properties) obj);
            }
        }));
        SearchFragmentVM searchFragmentVM3 = this.viewModel;
        if (searchFragmentVM3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            searchFragmentVM3 = null;
        }
        searchFragmentVM3.getPillsLiveData().observe(getViewLifecycleOwner(), new HicDZW(new Function1() { // from class: net.one97.paytm.searchv2.ui.HicDZW
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FJRSearchFragment.bdisc7a(this.njNibPNp, (ArrayList) obj);
            }
        }));
        SearchFragmentVM searchFragmentVM4 = this.viewModel;
        if (searchFragmentVM4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            searchFragmentVM4 = null;
        }
        searchFragmentVM4.getSearchMapperWidgetLiveData().observe(getViewLifecycleOwner(), new HicDZW(new Function1() { // from class: net.one97.paytm.searchv2.ui.JQAVH
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FJRSearchFragment.fHcjTPEy(this.njNibPNp, (HashMap) obj);
            }
        }));
        SearchFragmentVM searchFragmentVM5 = this.viewModel;
        if (searchFragmentVM5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            searchFragmentVM5 = null;
        }
        searchFragmentVM5.getVerticalWidgetLiveData().observe(getViewLifecycleOwner(), new HicDZW(new Function1() { // from class: net.one97.paytm.searchv2.ui.Lx1jI
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FJRSearchFragment.mCGnzV2j(this.njNibPNp, (net.one97.paytm.searchv2.utils.Lx1jI) obj);
            }
        }));
        SearchFragmentVM searchFragmentVM6 = this.viewModel;
        if (searchFragmentVM6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            searchFragmentVM6 = null;
        }
        searchFragmentVM6.getMoneyTransferOnlyLiveData().observe(getViewLifecycleOwner(), new HicDZW(new Function1() { // from class: net.one97.paytm.searchv2.ui.Bv3FS
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FJRSearchFragment.oc8Tbfa(this.njNibPNp, (net.one97.storefront.modal.sfcommon.View) obj);
            }
        }));
        SearchFragmentVM searchFragmentVM7 = this.viewModel;
        if (searchFragmentVM7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            searchFragmentVM7 = null;
        }
        searchFragmentVM7.getMoneyTransferOnlyLandingFallbackLiveData().observe(getViewLifecycleOwner(), new HicDZW(new Function1() { // from class: net.one97.paytm.searchv2.ui.VVpVRy
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FJRSearchFragment.aDOYv(this.njNibPNp, (Boolean) obj);
            }
        }));
        SearchFragmentVM searchFragmentVM8 = this.viewModel;
        if (searchFragmentVM8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            searchFragmentVM8 = null;
        }
        searchFragmentVM8.getIsCachedNoResult().observe(getViewLifecycleOwner(), new HicDZW(new Function1() { // from class: net.one97.paytm.searchv2.ui.SFMiYa
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FJRSearchFragment.gQPRgpV(this.njNibPNp, (Boolean) obj);
            }
        }));
        SearchFragmentVM searchFragmentVM9 = this.viewModel;
        if (searchFragmentVM9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            searchFragmentVM9 = null;
        }
        searchFragmentVM9.getTopRecent().observe(getViewLifecycleOwner(), new HicDZW(new Function1() { // from class: net.one97.paytm.searchv2.ui.U080F
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FJRSearchFragment.uwVTjyq(this.njNibPNp, (List) obj);
            }
        }));
        SearchFragmentVM searchFragmentVM10 = this.viewModel;
        if (searchFragmentVM10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            searchFragmentVM2 = searchFragmentVM10;
        }
        searchFragmentVM2.getVoiceSearchLiveData().observe(getViewLifecycleOwner(), new HicDZW(new Function1() { // from class: net.one97.paytm.searchv2.ui.VI3TfJlk
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FJRSearchFragment.odQfI1(this.njNibPNp, (net.one97.paytm.searchv2.voicesearch.LNd998w) obj);
            }
        }));
    }

    public final void yx4qN1St() {
        SearchFragmentVM searchFragmentVM = this.viewModel;
        if (searchFragmentVM == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            searchFragmentVM = null;
        }
        searchFragmentVM.mHsPVeZ1("", 0, Ac.RFQ3AA8.GTM_EVENT_SCREEN_LOADED_SEARCH, Ac.RFQ3AA8.GTM_EVENT_SCREEN_LOADED_SEARCH);
    }

    public final void yxYvjLW(Properties properties) {
        String verticalText1;
        String verticalText2;
        SFJsonObject verticalProperties = properties.getVerticalProperties();
        ArrayList arrayList = new ArrayList();
        String verticalText3 = properties.getVerticalText2();
        FragmentSearchV2Binding fragmentSearchV2Binding = null;
        if (verticalText3 != null && verticalText3.length() != 0) {
            String verticalText4 = properties.getVerticalText2();
            Intrinsics.checkNotNullExpressionValue(verticalText4, "getVerticalText2(...)");
            List listSplit$default = StringsKt.split$default((CharSequence) verticalText4, new String[]{"|"}, false, 0, 6, (Object) null);
            arrayList = listSplit$default instanceof ArrayList ? (ArrayList) listSplit$default : null;
        }
        ArrayList arrayList2 = arrayList;
        if (verticalProperties.containsKey("suggestion_type")) {
            Object obj = verticalProperties.get("suggestion_type");
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
            String str = (String) obj;
            if (str.equals(yc.AAnYcst.N1vNRFSd.MY3jR.SUGGESTION_TYPE_FIXED.getValue()) && (verticalText2 = properties.getVerticalText1()) != null && verticalText2.length() != 0) {
                FragmentSearchV2Binding fragmentSearchV2Binding2 = this.binding;
                if (fragmentSearchV2Binding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    fragmentSearchV2Binding = fragmentSearchV2Binding2;
                }
                HomeSearchHeaderComposeView homeSearchHeaderComposeView = fragmentSearchV2Binding.searchHeader;
                String verticalText5 = properties.getVerticalText1();
                Intrinsics.checkNotNullExpressionValue(verticalText5, "getVerticalText1(...)");
                homeSearchHeaderComposeView.setSearchPlaceholder(new BUkEd.AAnYcst(verticalText5));
                return;
            }
            if (str.equals(yc.AAnYcst.N1vNRFSd.MY3jR.SUGGESTION_TYPE_PARTIAL.getValue()) && (verticalText1 = properties.getVerticalText1()) != null && verticalText1.length() != 0 && arrayList2 != null && (!arrayList2.isEmpty())) {
                FragmentSearchV2Binding fragmentSearchV2Binding3 = this.binding;
                if (fragmentSearchV2Binding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    fragmentSearchV2Binding = fragmentSearchV2Binding3;
                }
                HomeSearchHeaderComposeView homeSearchHeaderComposeView2 = fragmentSearchV2Binding.searchHeader;
                String verticalText6 = properties.getVerticalText1();
                Intrinsics.checkNotNullExpressionValue(verticalText6, "getVerticalText1(...)");
                homeSearchHeaderComposeView2.setSearchPlaceholder(new BUkEd.RFQ3AA8(verticalText6, arrayList2, 0L, 0, 12, null));
                return;
            }
            if (str.equals(yc.AAnYcst.N1vNRFSd.MY3jR.SUGGESTION_TYPE_FULL.getValue()) && arrayList2 != null && (!arrayList2.isEmpty())) {
                FragmentSearchV2Binding fragmentSearchV2Binding4 = this.binding;
                if (fragmentSearchV2Binding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    fragmentSearchV2Binding = fragmentSearchV2Binding4;
                }
                fragmentSearchV2Binding.searchHeader.setSearchPlaceholder(new BUkEd.MY3jR(arrayList2, 0L, 0, 6, null));
            }
        }
    }

    public final void zDOLcbc() {
        Resources resources;
        Resources resources2;
        FragmentSearchV2Binding fragmentSearchV2Binding = this.binding;
        String string = null;
        if (fragmentSearchV2Binding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentSearchV2Binding = null;
        }
        TextView textView = (TextView) fragmentSearchV2Binding.getRoot().findViewById(p229he.W7Cnq5.something_wromg_msg);
        Context context = getContext();
        textView.setText((context == null || (resources2 = context.getResources()) == null) ? null : resources2.getString(p229he.JQAVH.jr_search_error_description));
        FragmentSearchV2Binding fragmentSearchV2Binding2 = this.binding;
        if (fragmentSearchV2Binding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentSearchV2Binding2 = null;
        }
        TextView textView2 = (TextView) fragmentSearchV2Binding2.getRoot().findViewById(p229he.W7Cnq5.something_wrong_title);
        Context context2 = getContext();
        if (context2 != null && (resources = context2.getResources()) != null) {
            string = resources.getString(p229he.JQAVH.jr_search_error_message);
        }
        textView2.setText(string);
    }

    public final void zLvhw(SanitizedResponseModel data) {
        hideLoading();
        String pageBgColor = data.getPageBgColor();
        if (pageBgColor != null) {
            this.currentBg = pageBgColor;
        }
        Context context = getContext();
        if (context != null) {
            net.one97.paytm.searchv2.utils.Bv3FS bv3FS = net.one97.paytm.searchv2.utils.Bv3FS.eszJ2B0a;
            SearchFragmentVM searchFragmentVM = this.viewModel;
            SearchFragmentVM searchFragmentVM2 = null;
            if (searchFragmentVM == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                searchFragmentVM = null;
            }
            ArrayList arrayListIvfTYNl = bv3FS.ivfTYNl(context, searchFragmentVM.getItemBgColor());
            if (arrayListIvfTYNl != null) {
                SearchFragmentVM searchFragmentVM3 = this.viewModel;
                if (searchFragmentVM3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    searchFragmentVM2 = searchFragmentVM3;
                }
                searchFragmentVM2.ahxwvx7(data, arrayListIvfTYNl);
            }
        }
    }

    public final void zYSqZs0r(boolean z10) {
        this.isTypeGASent = z10;
    }

    public final void zYX19F2d(net.one97.paytm.searchv2.utils.HicDZW hicDZW) {
        Intrinsics.checkNotNullParameter(hicDZW, "<set-?>");
        this.multiGAImpl = hicDZW;
    }

    public final void aI4k8() {
        FragmentSearchV2Binding fragmentSearchV2Binding = this.binding;
        if (fragmentSearchV2Binding == null) {
            Intrinsics.throwUninitializedPropertyAccessException(LXsi.rPViitbXHfbuXX);
            fragmentSearchV2Binding = null;
        }
        RecyclerView searchRv = fragmentSearchV2Binding.searchRv;
        Intrinsics.checkNotNullExpressionValue(searchRv, "searchRv");
        if (searchRv.getVisibility() == 0) {
            searchRv.setVisibility(8);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        isBottomTabFragment();
        FragmentSearchV2Binding fragmentSearchV2BindingInflate = FragmentSearchV2Binding.inflate(inflater, container, false);
        this.binding = fragmentSearchV2BindingInflate;
        String str = UMYqOM.nVVEHHv;
        FragmentSearchV2Binding fragmentSearchV2Binding = null;
        if (fragmentSearchV2BindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
            fragmentSearchV2BindingInflate = null;
        }
        fragmentSearchV2BindingInflate.setIsFromBottomTab(Boolean.valueOf(isBottomTabFragment()));
        setCustomAction(new CustomAction.Builder().hostVerticalClickListener(this).hostPerfHelper(this).build());
        FragmentSearchV2Binding fragmentSearchV2Binding2 = this.binding;
        if (fragmentSearchV2Binding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
            fragmentSearchV2Binding2 = null;
        }
        RecyclerView recyclerView = fragmentSearchV2Binding2.searchRv;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 1, false));
        recyclerView.setItemAnimator(null);
        FragmentSearchV2Binding fragmentSearchV2Binding3 = this.binding;
        if (fragmentSearchV2Binding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
            fragmentSearchV2Binding3 = null;
        }
        if (fragmentSearchV2Binding3.searchPillsRv.getAdapter() == null) {
            FragmentSearchV2Binding fragmentSearchV2Binding4 = this.binding;
            if (fragmentSearchV2Binding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(str);
                fragmentSearchV2Binding4 = null;
            }
            fragmentSearchV2Binding4.searchPillsRv.setAdapter(vpxfL5());
        }
        FragmentSearchV2Binding fragmentSearchV2Binding5 = this.binding;
        if (fragmentSearchV2Binding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
            fragmentSearchV2Binding5 = null;
        }
        if (fragmentSearchV2Binding5.searchPillsRv.getLayoutManager() == null) {
            FragmentSearchV2Binding fragmentSearchV2Binding6 = this.binding;
            if (fragmentSearchV2Binding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(str);
                fragmentSearchV2Binding6 = null;
            }
            fragmentSearchV2Binding6.searchPillsRv.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        }
        qD9SsQx(lJbmTkk());
        p740yc.MY3jR mY3jRAXYSYCVY = p740yc.RFQ3AA8.aXYSYCVY();
        if (mY3jRAXYSYCVY != null) {
            boolean zIsDarkThemeEnabled = mY3jRAXYSYCVY.isDarkThemeEnabled(getContext());
            FragmentActivity activity = getActivity();
            if (activity != null) {
                p544rp.MY3jR.eLbhX59K(activity, !zIsDarkThemeEnabled);
            }
        }
        this.fluxManager.zDWsfFRp();
        if (!isBottomTabFragment()) {
            i73tA();
        }
        if (this.voicesearchenabled.equals("true")) {
            IY86dI iY86dI = new IY86dI(new PaytmVoiceSearchConfiguration("search here", null, null, null, null, null, null, 0, 254, null), "search", "search");
            iY86dI.zDWsfFRp(this);
            this.paytmVoiceSearch = iY86dI;
            FragmentSearchV2Binding fragmentSearchV2Binding7 = this.binding;
            if (fragmentSearchV2Binding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(str);
                fragmentSearchV2Binding7 = null;
            }
            fragmentSearchV2Binding7.searchHeader.setVoiceSearchEnabled(true);
            FragmentSearchV2Binding fragmentSearchV2Binding8 = this.binding;
            if (fragmentSearchV2Binding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(str);
                fragmentSearchV2Binding8 = null;
            }
            HomeSearchHeaderComposeView homeSearchHeaderComposeView = fragmentSearchV2Binding8.searchHeader;
            IY86dI iY86dI2 = this.paytmVoiceSearch;
            if (iY86dI2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paytmVoiceSearch");
                iY86dI2 = null;
            }
            homeSearchHeaderComposeView.setPaytmVoiceSearch(iY86dI2);
            FragmentActivity activity2 = getActivity();
            if (activity2 != null) {
                IY86dI iY86dI3 = this.paytmVoiceSearch;
                if (iY86dI3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("paytmVoiceSearch");
                    iY86dI3 = null;
                }
                iY86dI3.ivfTYNl(activity2);
            }
        }
        FragmentSearchV2Binding fragmentSearchV2Binding9 = this.binding;
        if (fragmentSearchV2Binding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
            fragmentSearchV2Binding9 = null;
        }
        ViewGroup.LayoutParams layoutParams = fragmentSearchV2Binding9.actionBarTransparentOverlay.getLayoutParams();
        layoutParams.height = Ac.XbU7b.eszJ2B0a.eszJ2B0a(getContext(), false);
        FragmentSearchV2Binding fragmentSearchV2Binding10 = this.binding;
        if (fragmentSearchV2Binding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
            fragmentSearchV2Binding10 = null;
        }
        fragmentSearchV2Binding10.actionBarTransparentOverlay.setLayoutParams(layoutParams);
        if (Build.VERSION.SDK_INT <= 35) {
            FragmentSearchV2Binding fragmentSearchV2Binding11 = this.binding;
            if (fragmentSearchV2Binding11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(str);
                fragmentSearchV2Binding11 = null;
            }
            ViewGroup.LayoutParams layoutParams2 = fragmentSearchV2Binding11.searchHeader.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.topMargin = p497q7.LNd998w.osx7Pl0E(32);
            }
            FragmentSearchV2Binding fragmentSearchV2Binding12 = this.binding;
            if (fragmentSearchV2Binding12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(str);
                fragmentSearchV2Binding12 = null;
            }
            fragmentSearchV2Binding12.actionBarTransparentOverlay.setVisibility(8);
        }
        FragmentSearchV2Binding fragmentSearchV2Binding13 = this.binding;
        if (fragmentSearchV2Binding13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
        } else {
            fragmentSearchV2Binding = fragmentSearchV2Binding13;
        }
        View root = fragmentSearchV2Binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // Ld.MY3jR, net.one97.paytm.common.entity.home.ITabFragment
    public void onTabUnselected() {
    }

    @Override // net.one97.paytm.design.element.RVm1H
    public void sjlceay() {
    }

    public final void h0P4LE(String msg) {
    }

    @Override // net.one97.storefront.widgets.component.tooltip.TooltipViewProvider
    public void onWalkthroughSessionComplete(boolean wasWalkthroughComplete) {
    }
}
