package net.one97.paytm.v2.features.scratchcard.viewmodel;

import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.Q5YIo;
import androidx.lifecycle.RNKsLmd;
import androidx.lifecycle.ZKBAd;
import com.paytm.android.chat.managers.connectivity.EK.lLImZ;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.Predicate;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.vipcashback.CashBackTxnOrderStatus;
import net.one97.paytm.common.entity.vipcashback.CashbackAllCards;
import net.one97.paytm.common.entity.vipcashback.CashbackVoucherDetailsResponse;
import net.one97.paytm.common.entity.vipcashback.Data;
import net.one97.paytm.common.entity.vipcashback.GratificationDataModel;
import net.one97.paytm.common.entity.vipcashback.MyVoucherDetailsResData;
import net.one97.paytm.common.entity.vipcashback.ProtipData;
import net.one97.paytm.common.entity.vipcashback.RedemptionMetaData;
import net.one97.paytm.common.entity.vipcashback.ScratchCard;
import net.one97.paytm.common.entity.vipcashback.ScratchCardData;
import net.one97.paytm.common.entity.vipcashback.ScratchCardExtraInfo;
import net.one97.paytm.common.entity.vipcashback.ScratchCardFluxModel;
import net.one97.paytm.common.entity.vipcashback.ScratchCardImagesList;
import net.one97.paytm.common.entity.vipcashback.ScratchCardModel;
import net.one97.paytm.common.entity.vipcashback.ScratchCardSectionListData;
import net.one97.paytm.common.entity.vipcashback.SourceMetaData;
import net.one97.paytm.common.entity.vipcashback.UnscratchedProperties;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.referral.utility.CommonUtility;
import net.one97.paytm.v2.features.scratchcard.viewmodel.ScratchCardViewModel;
import net.one97.paytm.vipcashback.fragment.Db8eU7XV;
import net.one97.paytm.vipcashback.utils.CommonMethods;
import net.one97.storefront.client.SFDataObserver;
import net.one97.storefront.modal.SanitizedResponseModel;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.ItemCTA;
import net.one97.storefront.modal.sfcommon.MetaLayout;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.network.RequestType;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import org.json.JSONObject;
import p411nc.AXWzg4r;
import p411nc.GU39Hcg;
import p411nc.Jg4Z0Io9;
import p411nc.JmXmcSi;
import p411nc.Lx1jI;
import p411nc.NUIvmoc;
import p411nc.SFMiYa;
import p411nc.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010%\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b6\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0011J\u0019\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001b\u0010\u0011J\u0017\u0010\u001c\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\u0011J\u0017\u0010\u001d\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001d\u0010\u0011J\u0017\u0010\u001e\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001e\u0010\u0011J\u0017\u0010\u001f\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001f\u0010\u0011J'\u0010$\u001a\u00020\u00042\u0006\u0010!\u001a\u00020 2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b&\u0010'J)\u0010,\u001a\u0012\u0012\u0004\u0012\u00020\f0*j\b\u0012\u0004\u0012\u00020\f`+2\b\u0010)\u001a\u0004\u0018\u00010(H\u0002¢\u0006\u0004\b,\u0010-J'\u0010.\u001a\u0012\u0012\u0004\u0012\u00020\f0*j\b\u0012\u0004\u0012\u00020\f`+2\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b.\u0010-J\u0019\u00101\u001a\u00020\f2\b\u00100\u001a\u0004\u0018\u00010/H\u0002¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\f2\u0006\u00100\u001a\u00020/H\u0002¢\u0006\u0004\b3\u00102J\u0017\u00104\u001a\u00020\f2\u0006\u00100\u001a\u00020/H\u0002¢\u0006\u0004\b4\u00102J\u0017\u00105\u001a\u00020\f2\u0006\u00100\u001a\u00020/H\u0002¢\u0006\u0004\b5\u00102JG\u0010;\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u0002062\u0006\u00107\u001a\u00020\"2\u0006\u00108\u001a\u00020\"2\u0006\u00109\u001a\u00020\"2\u0016\u0010:\u001a\u0012\u0012\u0004\u0012\u00020\b0*j\b\u0012\u0004\u0012\u00020\b`+H\u0002¢\u0006\u0004\b;\u0010<JG\u0010=\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u0002062\u0006\u00107\u001a\u00020\"2\u0006\u00108\u001a\u00020\"2\u0006\u00109\u001a\u00020\"2\u0016\u0010:\u001a\u0012\u0012\u0004\u0012\u00020\b0*j\b\u0012\u0004\u0012\u00020\b`+H\u0002¢\u0006\u0004\b=\u0010<J7\u0010B\u001a\u00020\b2\u0006\u0010>\u001a\u00020\b2\u0006\u00109\u001a\u00020\b2\u0006\u0010?\u001a\u00020\b2\u0006\u0010@\u001a\u00020\b2\u0006\u0010A\u001a\u00020\bH\u0002¢\u0006\u0004\bB\u0010CJ'\u0010D\u001a\u00020\u00042\u0006\u0010!\u001a\u00020 2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\bD\u0010%J+\u0010H\u001a\u00020\u00042\u0012\u0010F\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\"0E2\u0006\u0010G\u001a\u00020\bH\u0002¢\u0006\u0004\bH\u0010IJ\u0015\u0010K\u001a\u00020\u00042\u0006\u0010J\u001a\u00020\b¢\u0006\u0004\bK\u0010LJ\u0015\u0010O\u001a\u00020\u00042\u0006\u0010N\u001a\u00020M¢\u0006\u0004\bO\u0010PJ;\u0010S\u001a\u00020\u00042\b\u0010R\u001a\u0004\u0018\u00010Q2\u001a\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010*j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`+2\u0006\u0010N\u001a\u00020M¢\u0006\u0004\bS\u0010TJ\u0017\u0010U\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\bU\u0010\u0011J\u0017\u0010V\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\bV\u0010\u0011J%\u0010X\u001a\u00020\u00042\u0016\u0010W\u001a\u0012\u0012\u0004\u0012\u00020\u00060*j\b\u0012\u0004\u0012\u00020\u0006`+¢\u0006\u0004\bX\u0010YJ/\u0010\\\u001a\u00020\u00042\u0006\u0010Z\u001a\u00020\b2\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010[\u001a\u00020\b¢\u0006\u0004\b\\\u0010]J\u0015\u0010_\u001a\u00020\u00042\u0006\u0010^\u001a\u00020 ¢\u0006\u0004\b_\u0010`JC\u0010f\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\"2\u0006\u0010a\u001a\u00020\b2\u0006\u0010b\u001a\u00020\b2\b\u0010c\u001a\u0004\u0018\u00010\b2\b\u0010d\u001a\u0004\u0018\u00010\b2\b\u0010e\u001a\u0004\u0018\u00010\b¢\u0006\u0004\bf\u0010gJ\u001d\u0010h\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\bh\u0010iJ/\u0010o\u001a\u0004\u0018\u00010\f2\u0006\u0010k\u001a\u00020j2\u0006\u0010l\u001a\u00020\b2\u0006\u0010m\u001a\u00020\"2\u0006\u0010n\u001a\u00020\"¢\u0006\u0004\bo\u0010pJ\u001d\u0010q\u001a\u00020\b2\u0006\u0010m\u001a\u00020\"2\u0006\u0010n\u001a\u00020\"¢\u0006\u0004\bq\u0010rJ%\u0010t\u001a\u0012\u0012\u0004\u0012\u00020\f0*j\b\u0012\u0004\u0012\u00020\f`+2\u0006\u0010!\u001a\u00020s¢\u0006\u0004\bt\u0010uJ\u0015\u0010v\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\f¢\u0006\u0004\bv\u0010wJ\u0015\u0010x\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\f¢\u0006\u0004\bx\u0010wJ\u0015\u0010{\u001a\u00020\u00042\u0006\u0010z\u001a\u00020y¢\u0006\u0004\b{\u0010|J'\u0010}\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010[\u001a\u00020\b¢\u0006\u0004\b}\u0010~J\u0018\u0010\u007f\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0012\u001a\u00020\f¢\u0006\u0005\b\u007f\u0010\u0080\u0001J \u0010\u0081\u0001\u001a\u0012\u0012\u0004\u0012\u00020\f0*j\b\u0012\u0004\u0012\u00020\f`+¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J\u001c\u0010\u0085\u0001\u001a\u00020\u00042\n\u0010\u0084\u0001\u001a\u0005\u0018\u00010\u0083\u0001¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J\u0011\u0010\u0088\u0001\u001a\u00030\u0087\u0001¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J\u000f\u0010\u008a\u0001\u001a\u00020\u0004¢\u0006\u0005\b\u008a\u0001\u0010\u0003J\u0010\u0010\u008b\u0001\u001a\u00020\b¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J\u0010\u0010\u008d\u0001\u001a\u00020\b¢\u0006\u0006\b\u008d\u0001\u0010\u008c\u0001J\u0010\u0010\u008e\u0001\u001a\u00020\b¢\u0006\u0006\b\u008e\u0001\u0010\u008c\u0001J\u0010\u0010\u008f\u0001\u001a\u00020\b¢\u0006\u0006\b\u008f\u0001\u0010\u008c\u0001J\u0010\u0010\u0090\u0001\u001a\u00020\b¢\u0006\u0006\b\u0090\u0001\u0010\u008c\u0001J\u0010\u0010\u0091\u0001\u001a\u00020\b¢\u0006\u0006\b\u0091\u0001\u0010\u008c\u0001J\u000f\u0010\u0092\u0001\u001a\u00020\u0004¢\u0006\u0005\b\u0092\u0001\u0010\u0003J)\u0010\u0093\u0001\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010[\u001a\u00020\b¢\u0006\u0005\b\u0093\u0001\u0010~J1\u0010\u0094\u0001\u001a\u00020\u00042\u0006\u0010Z\u001a\u00020\b2\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010[\u001a\u00020\b¢\u0006\u0005\b\u0094\u0001\u0010]J6\u0010\u0097\u0001\u001a\u000f\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\"0\u0096\u00012\u0017\u0010\u0095\u0001\u001a\u0012\u0012\u0004\u0012\u00020\f0*j\b\u0012\u0004\u0012\u00020\f`+¢\u0006\u0006\b\u0097\u0001\u0010\u0098\u0001J\u000f\u0010\u0099\u0001\u001a\u00020\u0004¢\u0006\u0005\b\u0099\u0001\u0010\u0003J\u000f\u0010\u009a\u0001\u001a\u00020\u0004¢\u0006\u0005\b\u009a\u0001\u0010\u0003J\u001a\u0010\u009c\u0001\u001a\u00020\u00042\t\u0010\u009b\u0001\u001a\u0004\u0018\u00010\b¢\u0006\u0005\b\u009c\u0001\u0010LJ<\u0010\u009f\u0001\u001a\u00020\u00042*\u0010F\u001a&\u0012\u0004\u0012\u00020\b\u0012\u0005\u0012\u00030\u0087\u0001\u0018\u00010\u009d\u0001j\u0012\u0012\u0004\u0012\u00020\b\u0012\u0005\u0012\u00030\u0087\u0001\u0018\u0001`\u009e\u0001¢\u0006\u0006\b\u009f\u0001\u0010 \u0001J\u001c\u0010¡\u0001\u001a\u00030\u0087\u00012\t\u0010\u009b\u0001\u001a\u0004\u0018\u00010\b¢\u0006\u0006\b¡\u0001\u0010¢\u0001J\u0019\u0010£\u0001\u001a\u00020\"2\u0007\u0010\u009b\u0001\u001a\u00020\b¢\u0006\u0006\b£\u0001\u0010¤\u0001R*\u0010¬\u0001\u001a\u00030¥\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¦\u0001\u0010§\u0001\u001a\u0006\b¨\u0001\u0010©\u0001\"\u0006\bª\u0001\u0010«\u0001R-\u0010¯\u0001\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010*j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`+8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u00ad\u0001\u0010®\u0001R-\u0010±\u0001\u001a\u0016\u0012\u0004\u0012\u00020\f\u0018\u00010*j\n\u0012\u0004\u0012\u00020\f\u0018\u0001`+8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b°\u0001\u0010®\u0001R9\u0010´\u0001\u001a\"\u0012\u0004\u0012\u00020\b\u0012\u0005\u0012\u00030\u0087\u00010\u009d\u0001j\u0010\u0012\u0004\u0012\u00020\b\u0012\u0005\u0012\u00030\u0087\u0001`\u009e\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b²\u0001\u0010³\u0001R\u001b\u0010·\u0001\u001a\u0004\u0018\u00010Q8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bµ\u0001\u0010¶\u0001R\u0018\u0010N\u001a\u00020M8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¸\u0001\u0010¹\u0001RE\u0010Â\u0001\u001a\u001e\u0012\u0019\u0012\u0017\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u00030»\u00010º\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¼\u0001\u0010½\u0001\u001a\u0006\b¾\u0001\u0010¿\u0001\"\u0006\bÀ\u0001\u0010Á\u0001RE\u0010Æ\u0001\u001a\u001e\u0012\u0019\u0012\u0017\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u00030»\u00010º\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÃ\u0001\u0010½\u0001\u001a\u0006\bÄ\u0001\u0010¿\u0001\"\u0006\bÅ\u0001\u0010Á\u0001RE\u0010Ê\u0001\u001a\u001e\u0012\u0019\u0012\u0017\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u00030»\u00010º\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÇ\u0001\u0010½\u0001\u001a\u0006\bÈ\u0001\u0010¿\u0001\"\u0006\bÉ\u0001\u0010Á\u0001R1\u0010Ï\u0001\u001a\n\u0012\u0005\u0012\u00030Ë\u00010º\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÌ\u0001\u0010½\u0001\u001a\u0006\bÍ\u0001\u0010¿\u0001\"\u0006\bÎ\u0001\u0010Á\u0001R1\u0010Ó\u0001\u001a\n\u0012\u0005\u0012\u00030Ë\u00010º\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÐ\u0001\u0010½\u0001\u001a\u0006\bÑ\u0001\u0010¿\u0001\"\u0006\bÒ\u0001\u0010Á\u0001R=\u0010×\u0001\u001a\u0016\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\f0\u0096\u00010º\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÔ\u0001\u0010½\u0001\u001a\u0006\bÕ\u0001\u0010¿\u0001\"\u0006\bÖ\u0001\u0010Á\u0001R0\u0010Û\u0001\u001a\t\u0012\u0004\u0012\u00020\f0º\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bØ\u0001\u0010½\u0001\u001a\u0006\bÙ\u0001\u0010¿\u0001\"\u0006\bÚ\u0001\u0010Á\u0001R0\u0010ß\u0001\u001a\t\u0012\u0004\u0012\u00020\f0º\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÜ\u0001\u0010½\u0001\u001a\u0006\bÝ\u0001\u0010¿\u0001\"\u0006\bÞ\u0001\u0010Á\u0001R0\u0010ã\u0001\u001a\t\u0012\u0004\u0012\u00020s0º\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bà\u0001\u0010½\u0001\u001a\u0006\bá\u0001\u0010¿\u0001\"\u0006\bâ\u0001\u0010Á\u0001R0\u0010ç\u0001\u001a\t\u0012\u0004\u0012\u00020s0º\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bä\u0001\u0010½\u0001\u001a\u0006\bå\u0001\u0010¿\u0001\"\u0006\bæ\u0001\u0010Á\u0001R0\u0010é\u0001\u001a\u0019\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\f0*j\b\u0012\u0004\u0012\u00020\f`+0º\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bè\u0001\u0010½\u0001R\"\u0010ë\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0º\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bê\u0001\u0010½\u0001R!\u0010í\u0001\u001a\n\u0012\u0005\u0012\u00030\u0087\u00010º\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bì\u0001\u0010½\u0001R\u0018\u0010J\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bî\u0001\u0010ï\u0001R!\u0010ò\u0001\u001a\n\u0012\u0005\u0012\u00030ð\u00010º\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bñ\u0001\u0010½\u0001R1\u0010÷\u0001\u001a\n\u0012\u0005\u0012\u00030ó\u00010º\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bô\u0001\u0010½\u0001\u001a\u0006\bõ\u0001\u0010¿\u0001\"\u0006\bö\u0001\u0010Á\u0001R,\u0010ý\u0001\u001a\u0005\u0018\u00010\u0083\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bø\u0001\u0010ù\u0001\u001a\u0006\bú\u0001\u0010û\u0001\"\u0006\bü\u0001\u0010\u0086\u0001R(\u0010\u0081\u0002\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bþ\u0001\u0010ï\u0001\u001a\u0006\bÿ\u0001\u0010\u008c\u0001\"\u0005\b\u0080\u0002\u0010LR(\u0010\u0085\u0002\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u0082\u0002\u0010ï\u0001\u001a\u0006\b\u0083\u0002\u0010\u008c\u0001\"\u0005\b\u0084\u0002\u0010LR)\u0010\u008c\u0002\u001a\u00020\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0086\u0002\u0010\u0087\u0002\u001a\u0006\b\u0088\u0002\u0010\u0089\u0002\"\u0006\b\u008a\u0002\u0010\u008b\u0002R)\u0010\u0090\u0002\u001a\u00020\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u008d\u0002\u0010\u0087\u0002\u001a\u0006\b\u008e\u0002\u0010\u0089\u0002\"\u0006\b\u008f\u0002\u0010\u008b\u0002R)\u0010\u0094\u0002\u001a\u00020\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0091\u0002\u0010\u0087\u0002\u001a\u0006\b\u0092\u0002\u0010\u0089\u0002\"\u0006\b\u0093\u0002\u0010\u008b\u0002R+\u0010\u009b\u0002\u001a\u0004\u0018\u0001068\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0095\u0002\u0010\u0096\u0002\u001a\u0006\b\u0097\u0002\u0010\u0098\u0002\"\u0006\b\u0099\u0002\u0010\u009a\u0002R)\u0010\u009f\u0002\u001a\u00020\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u009c\u0002\u0010\u0087\u0002\u001a\u0006\b\u009d\u0002\u0010\u0089\u0002\"\u0006\b\u009e\u0002\u0010\u008b\u0002R!\u0010¡\u0002\u001a\n\u0012\u0005\u0012\u00030\u0087\u00010º\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b \u0002\u0010½\u0001R1\u0010¥\u0002\u001a\n\u0012\u0005\u0012\u00030\u0087\u00010º\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¢\u0002\u0010½\u0001\u001a\u0006\b£\u0002\u0010¿\u0001\"\u0006\b¤\u0002\u0010Á\u0001R1\u0010©\u0002\u001a\n\u0012\u0005\u0012\u00030\u0087\u00010º\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¦\u0002\u0010½\u0001\u001a\u0006\b§\u0002\u0010¿\u0001\"\u0006\b¨\u0002\u0010Á\u0001R\u001d\u0010¯\u0002\u001a\u00030ª\u00028\u0006¢\u0006\u0010\n\u0006\b«\u0002\u0010¬\u0002\u001a\u0006\b\u00ad\u0002\u0010®\u0002R*\u0010\u0007\u001a\u0019\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\f0*j\b\u0012\u0004\u0012\u00020\f`+0°\u00028F¢\u0006\b\u001a\u0006\b±\u0002\u0010²\u0002R\u001d\u0010´\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0º\u00018F¢\u0006\b\u001a\u0006\b³\u0002\u0010¿\u0001R\u001c\u0010¶\u0002\u001a\n\u0012\u0005\u0012\u00030\u0087\u00010º\u00018F¢\u0006\b\u001a\u0006\bµ\u0002\u0010¿\u0001R\u001c\u0010¸\u0002\u001a\n\u0012\u0005\u0012\u00030ð\u00010°\u00028F¢\u0006\b\u001a\u0006\b·\u0002\u0010²\u0002R\u001c\u0010º\u0002\u001a\n\u0012\u0005\u0012\u00030\u0087\u00010°\u00028F¢\u0006\b\u001a\u0006\b¹\u0002\u0010²\u0002¨\u0006»\u0002"}, d2 = {"Lnet/one97/paytm/v2/features/scratchcard/viewmodel/ScratchCardViewModel;", "Landroidx/lifecycle/Q5YIo;", "<init>", "()V", "", "fxjjp3L", "Lnet/one97/paytm/common/entity/vipcashback/ScratchCard;", "scratchCard", "", "mpAwBV", "(Lnet/one97/paytm/common/entity/vipcashback/ScratchCard;)Ljava/lang/String;", TooltipItemAddressModel.TYPE_ITEM, "Lnet/one97/paytm/common/entity/vipcashback/ScratchCardData;", "it", "p5ixf7A", "(Lnet/one97/paytm/common/entity/vipcashback/ScratchCard;Lnet/one97/paytm/common/entity/vipcashback/ScratchCardData;)V", "mam7B", "(Lnet/one97/paytm/common/entity/vipcashback/ScratchCard;)Lnet/one97/paytm/common/entity/vipcashback/ScratchCardData;", "scratchCardData", "gSaZIdj", "(Lnet/one97/paytm/common/entity/vipcashback/ScratchCardData;Lnet/one97/paytm/common/entity/vipcashback/ScratchCard;)V", "scratchCardInfo", "vtWRdB6", "amount", "", "ygu2r", "(Ljava/lang/String;)J", "zY0gbzI", "dQccS3", "hOufK", "l7N8t", "dalcauvV", "Lnet/one97/paytm/common/entity/vipcashback/ScratchCardModel;", "response", "", "position", "sjlceay", "(Lnet/one97/paytm/common/entity/vipcashback/ScratchCardModel;Lnet/one97/paytm/common/entity/vipcashback/ScratchCardData;I)V", "ziEMq", "(Lnet/one97/paytm/common/entity/vipcashback/ScratchCard;)V", "Lnc/Lx1jI;", "stageObject", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "b1ka9", "(Lnc/Lx1jI;)Ljava/util/ArrayList;", "m9CVKvQy", "Lnc/U080F;", "gratification", "lRish", "(Lnc/U080F;)Lnet/one97/paytm/common/entity/vipcashback/ScratchCardData;", "jU0WYe", "aaT6EaG", "kHUok5hr", "Lnet/one97/storefront/modal/sfcommon/Item;", "remainingCashback", "remainingCoins", "unscratchedCardCount", "dealBrandValues", "iu8f9oI", "(Lnet/one97/storefront/modal/sfcommon/Item;IIILjava/util/ArrayList;)V", "mHsPVeZ1", "text", "coins", "cashback", "dealValues", "sisiEl", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "c8t6q", "", Item.CTA_URL_TYPE_MAP, "key", "smw6jwGK", "(Ljava/util/Map;Ljava/lang/String;)V", "dealIdsList", "uahdTd", "(Ljava/lang/String;)V", "Lnet/one97/paytm/common/entity/vipcashback/ScratchCardImagesList;", "scratchCardImagesList", "gQqCm", "(Lnet/one97/paytm/common/entity/vipcashback/ScratchCardImagesList;)V", "Lnc/Jg4Z0Io9;", "cashbackData", "aVvcBYIN", "(Lnc/Jg4Z0Io9;Ljava/util/ArrayList;Lnet/one97/paytm/common/entity/vipcashback/ScratchCardImagesList;)V", "rJf1uA1G", "jcL6PiUV", "scratchCardList", "ytuWpJ", "(Ljava/util/ArrayList;)V", "cardID", "screenName", "vOPeUOp", "(Ljava/lang/String;ILnet/one97/paytm/common/entity/vipcashback/ScratchCardData;Ljava/lang/String;)V", "scratchCardModel", "bJqVw", "(Lnet/one97/paytm/common/entity/vipcashback/ScratchCardModel;)V", "txnId", "txnSoruce", "type", SDKConstants.KEY_REFERENCE_ID, "redemptionType", "um2Aw", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "p9kPGd", "(ILnet/one97/paytm/common/entity/vipcashback/ScratchCardData;)V", "Landroid/content/Context;", "mContext", "cardSource", "min", "max", "mtvoSHYx", "(Landroid/content/Context;Ljava/lang/String;II)Lnet/one97/paytm/common/entity/vipcashback/ScratchCardData;", "m8rcW6", "(II)Ljava/lang/String;", "Lnet/one97/paytm/common/entity/vipcashback/CashBackTxnOrderStatus;", "rOicYIrx", "(Lnet/one97/paytm/common/entity/vipcashback/CashBackTxnOrderStatus;)Ljava/util/ArrayList;", "rGuJugJ", "(Lnet/one97/paytm/common/entity/vipcashback/ScratchCardData;)V", "cS1hSU", "Lnet/one97/paytm/common/entity/vipcashback/ScratchCardFluxModel;", "scratchCardFluxModel", "qIyFhFZs", "(Lnet/one97/paytm/common/entity/vipcashback/ScratchCardFluxModel;)V", "t6NhO2", "(ILnet/one97/paytm/common/entity/vipcashback/ScratchCardData;Ljava/lang/String;)V", "xh7Miikf", "(Lnet/one97/paytm/common/entity/vipcashback/ScratchCardData;)Ljava/lang/String;", "nuVNgEgU", "()Ljava/util/ArrayList;", "Lnet/one97/storefront/modal/sfcommon/View;", "data", "ewis9", "(Lnet/one97/storefront/modal/sfcommon/View;)V", "", "vX83xAS8", "()Z", "mVdmkF", "hLnhOuCL", "()Ljava/lang/String;", "cSLNcU", "kD6QDVn", "gUh8W", "kYt7w", "mnnFu", "lLajV96G", "znIff", "jHZuq", "scratchCards", "Lkotlin/Pair;", "eGN7m5", "(Ljava/util/ArrayList;)Lkotlin/Pair;", "ahGz5t", "lAA5v0F", "scratchCardId", "pYrsb", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "hk3cm", "(Ljava/util/HashMap;)V", "xaBTL6e", "(Ljava/lang/String;)Z", "lfkSI", "(Ljava/lang/String;)I", "Lnet/one97/paytm/v2/repo/N1vNRFSd;", "njNibPNp", "Lnet/one97/paytm/v2/repo/N1vNRFSd;", "ywA25jds", "()Lnet/one97/paytm/v2/repo/N1vNRFSd;", "setRepository", "(Lnet/one97/paytm/v2/repo/N1vNRFSd;)V", "repository", "vo5p9AUA", "Ljava/util/ArrayList;", "mScratchCardList", "gmzPK", "mScratchCardListData", "zYD7SXW6", "Ljava/util/HashMap;", "recentScratchedCardListIds", "xINpNt2d", "Lnc/Jg4Z0Io9;", "mCashbackData", "fdmP9GD", "Lnet/one97/paytm/common/entity/vipcashback/ScratchCardImagesList;", "Landroidx/lifecycle/AfGFIA;", "LZp/AAnYcst;", "vskcqLTQ", "Landroidx/lifecycle/AfGFIA;", "uGNMI", "()Landroidx/lifecycle/AfGFIA;", "setCashbackWonHighlight", "(Landroidx/lifecycle/AfGFIA;)V", "cashbackWonHighlight", "pz7TsV", "kwniG", "setCashbackPointsHighlight", "cashbackPointsHighlight", "dNE3s", "eeGvX4e", "setCashbackVouchersHighlight", "cashbackVouchersHighlight", "Lnet/one97/paytm/common/entity/vipcashback/CashbackAllCards;", "i2VlO", "rJZoEBN", "setAdsSuccessCallback", "adsSuccessCallback", "zigsCJW", "nTsRtF9", "setAdsFailureCallback", "adsFailureCallback", "ca3iT", "lJEvO", "setAdsApiTriggered", "adsApiTriggered", "bBHqyf", "ahxwvx7", "setDealRejectionApiResponse", "dealRejectionApiResponse", "xnFvJEz", "zqwV0", "setDealAcceptanceApiResponse", "dealAcceptanceApiResponse", "cOkM2", "xtQACAHT", "setPromoMergeCardSuccessCallback", "promoMergeCardSuccessCallback", "sRtu3PUY", "j7Fl83", "setPromoMergeFailureCallback", "promoMergeFailureCallback", "ytgMq", "_scratchCard", "lw3QOa", "_scratchCardSingle", "qLTwSRg", "_scratchingDoneEvent", "kEFka3", "Ljava/lang/String;", "Lcom/paytm/network/model/NetworkCustomError;", "nhkrxQ", "_showError", "Lcom/paytm/network/CJRCommonNetworkCall;", "gzG2nSGx", "pOWyalWZ", "setShowNetworkError", "showNetworkError", "aunfN", "Lnet/one97/storefront/modal/sfcommon/View;", "getSfExitItem", "()Lnet/one97/storefront/modal/sfcommon/View;", "setSfExitItem", "sfExitItem", "lxTJQA", "nMgzJAb", "setSfExitBsTitle", "sfExitBsTitle", "c7YX1WU9", "e6rmnLZn", "setSfExitBsSubtitle", "sfExitBsSubtitle", "unpHX", "I", "wbdsoq", "()I", "setSfSelectedTag", "(I)V", "sfSelectedTag", "jac3rpKK", "getSfExitCBThreshold", "setSfExitCBThreshold", "sfExitCBThreshold", "egwiL", "getSfExitCBPThreshold", "setSfExitCBPThreshold", "sfExitCBPThreshold", "hPPIn", "Lnet/one97/storefront/modal/sfcommon/Item;", "getSfSelectedItem", "()Lnet/one97/storefront/modal/sfcommon/Item;", "setSfSelectedItem", "(Lnet/one97/storefront/modal/sfcommon/Item;)V", "sfSelectedItem", "tEbMphw", "mbqfW", "setExitUnscratchedScCount", "exitUnscratchedScCount", "vzUOf", "_closeView", "tsE7SX", "sgsBv", "setRefreshCallBack", "isRefreshCallBack", "rNBr2J6", "aJzbOa5L", "setFailureHandling", "failureHandling", "Lnet/one97/storefront/client/SFDataObserver;", "gWHlGdCk", "Lnet/one97/storefront/client/SFDataObserver;", "roOlr", "()Lnet/one97/storefront/client/SFDataObserver;", "sfDataObserver", "Landroidx/lifecycle/ZKBAd;", "rFPiQv6", "()Landroidx/lifecycle/ZKBAd;", "jG8vLKI", "scratchCardSingle", "yFlnvGrD", "scratchingDoneEvent", "rjEcYLh", "showError", "o8XBpFs", "closeView", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ScratchCardViewModel extends Q5YIo {

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public View sfExitItem;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public ScratchCardImagesList scratchCardImagesList;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public ArrayList mScratchCardListData;

    /* JADX INFO: renamed from: hPPIn, reason: from kotlin metadata */
    public Item sfSelectedItem;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public net.one97.paytm.v2.repo.N1vNRFSd repository;

    /* JADX INFO: renamed from: tEbMphw, reason: from kotlin metadata */
    public int exitUnscratchedScCount;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public int sfSelectedTag;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public ArrayList mScratchCardList;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public Jg4Z0Io9 mCashbackData;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public HashMap recentScratchedCardListIds = new HashMap();

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public AfGFIA cashbackWonHighlight = new AfGFIA();

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public AfGFIA cashbackPointsHighlight = new AfGFIA();

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public AfGFIA cashbackVouchersHighlight = new AfGFIA();

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public AfGFIA adsSuccessCallback = new AfGFIA();

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public AfGFIA adsFailureCallback = new AfGFIA();

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public AfGFIA adsApiTriggered = new AfGFIA();

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public AfGFIA dealRejectionApiResponse = new AfGFIA();

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public AfGFIA dealAcceptanceApiResponse = new AfGFIA();

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public AfGFIA promoMergeCardSuccessCallback = new AfGFIA();

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public AfGFIA promoMergeFailureCallback = new AfGFIA();

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public AfGFIA _scratchCard = new AfGFIA();

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public AfGFIA _scratchCardSingle = new AfGFIA();

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public AfGFIA _scratchingDoneEvent = new AfGFIA();

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public String dealIdsList = "";

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public AfGFIA _showError = new AfGFIA();

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public AfGFIA showNetworkError = new AfGFIA();

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public String sfExitBsTitle = "";

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public String sfExitBsSubtitle = "";

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public int sfExitCBThreshold = 1;

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public int sfExitCBPThreshold = 1;

    /* JADX INFO: renamed from: vzUOf, reason: from kotlin metadata */
    public AfGFIA _closeView = new AfGFIA();

    /* JADX INFO: renamed from: tsE7SX, reason: from kotlin metadata */
    public AfGFIA isRefreshCallBack = new AfGFIA();

    /* JADX INFO: renamed from: rNBr2J6, reason: from kotlin metadata */
    public AfGFIA failureHandling = new AfGFIA();

    /* JADX INFO: renamed from: gWHlGdCk, reason: from kotlin metadata */
    public final SFDataObserver sfDataObserver = new W7Cnq5();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements RNKsLmd {
        public final /* synthetic */ ScratchCardData njNibPNp;
        public final /* synthetic */ ScratchCardViewModel vo5p9AUA;

        public AAnYcst(ScratchCardData scratchCardData, ScratchCardViewModel scratchCardViewModel) {
            this.njNibPNp = scratchCardData;
            this.vo5p9AUA = scratchCardViewModel;
        }

        @Override // androidx.lifecycle.RNKsLmd
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onChanged(net.one97.paytm.vipcashback.helper.XbU7b cashbackResource) {
            Intrinsics.checkNotNullParameter(cashbackResource, "cashbackResource");
            if (cashbackResource instanceof net.one97.paytm.vipcashback.helper.XbU7b.RFQ3AA8) {
                this.njNibPNp.voucherSavedState = 2;
                this.vo5p9AUA.getDealRejectionApiResponse().postValue(this.njNibPNp);
                return;
            }
            if (cashbackResource instanceof net.one97.paytm.vipcashback.helper.XbU7b.N1vNRFSd) {
                this.njNibPNp.voucherSavedState = 0;
                this.vo5p9AUA.getDealRejectionApiResponse().postValue(this.njNibPNp);
                this.vo5p9AUA.getShowNetworkError().setValue(((net.one97.paytm.vipcashback.helper.XbU7b.N1vNRFSd) cashbackResource).eszJ2B0a());
            } else if (cashbackResource instanceof net.one97.paytm.vipcashback.helper.XbU7b.MY3jR) {
                this.njNibPNp.voucherSavedState = 0;
                this.vo5p9AUA.getDealRejectionApiResponse().postValue(this.njNibPNp);
                this.vo5p9AUA.getFailureHandling().postValue(Boolean.TRUE);
            } else {
                this.njNibPNp.voucherSavedState = 0;
                this.vo5p9AUA.getDealRejectionApiResponse().postValue(this.njNibPNp);
                this.vo5p9AUA.getFailureHandling().postValue(Boolean.TRUE);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public LNd998w(Function1 function) {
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
    public static final class MY3jR implements RNKsLmd {
        public final /* synthetic */ ScratchCardData njNibPNp;
        public final /* synthetic */ ScratchCardViewModel vo5p9AUA;

        public MY3jR(ScratchCardData scratchCardData, ScratchCardViewModel scratchCardViewModel) {
            this.njNibPNp = scratchCardData;
            this.vo5p9AUA = scratchCardViewModel;
        }

        @Override // androidx.lifecycle.RNKsLmd
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onChanged(net.one97.paytm.vipcashback.helper.XbU7b cashbackResource) {
            ArrayList<ScratchCard> scratchCardList;
            ScratchCardSectionListData scratchCardSectionListData;
            ArrayList<ScratchCard> scratchCardList2;
            ScratchCard scratchCard;
            Intrinsics.checkNotNullParameter(cashbackResource, "cashbackResource");
            if (!(cashbackResource instanceof net.one97.paytm.vipcashback.helper.XbU7b.RFQ3AA8)) {
                if (cashbackResource instanceof net.one97.paytm.vipcashback.helper.XbU7b.N1vNRFSd) {
                    this.njNibPNp.voucherSavedState = 0;
                    this.vo5p9AUA.getDealAcceptanceApiResponse().postValue(this.njNibPNp);
                    this.vo5p9AUA.getShowNetworkError().setValue(((net.one97.paytm.vipcashback.helper.XbU7b.N1vNRFSd) cashbackResource).eszJ2B0a());
                    return;
                } else if (cashbackResource instanceof net.one97.paytm.vipcashback.helper.XbU7b.MY3jR) {
                    this.njNibPNp.voucherSavedState = 0;
                    this.vo5p9AUA.getDealAcceptanceApiResponse().postValue(this.njNibPNp);
                    this.vo5p9AUA.getFailureHandling().postValue(Boolean.TRUE);
                    return;
                } else {
                    this.njNibPNp.voucherSavedState = 0;
                    this.vo5p9AUA.getDealAcceptanceApiResponse().postValue(this.njNibPNp);
                    this.vo5p9AUA.getFailureHandling().postValue(Boolean.TRUE);
                    return;
                }
            }
            net.one97.paytm.vipcashback.helper.XbU7b.RFQ3AA8 rfq3aa8 = (net.one97.paytm.vipcashback.helper.XbU7b.RFQ3AA8) cashbackResource;
            if (rfq3aa8.eszJ2B0a() instanceof CashbackAllCards) {
                CashbackAllCards cashbackAllCards = (CashbackAllCards) rfq3aa8.eszJ2B0a();
                Intrinsics.checkNotNull(cashbackAllCards, "null cannot be cast to non-null type net.one97.paytm.common.entity.vipcashback.CashbackAllCards");
                ScratchCardSectionListData scratchCardSectionListData2 = cashbackAllCards.data;
                if (scratchCardSectionListData2 != null && (scratchCardList = scratchCardSectionListData2.getScratchCardList()) != null && (!scratchCardList.isEmpty())) {
                    CashbackAllCards cashbackAllCards2 = (CashbackAllCards) rfq3aa8.eszJ2B0a();
                    if (Intrinsics.areEqual((cashbackAllCards2 == null || (scratchCardSectionListData = cashbackAllCards2.data) == null || (scratchCardList2 = scratchCardSectionListData.getScratchCardList()) == null || (scratchCard = scratchCardList2.get(0)) == null) ? null : scratchCard.getReferenceId(), this.njNibPNp.gratification_id)) {
                        this.njNibPNp.voucherSavedState = 1;
                        this.vo5p9AUA.getDealAcceptanceApiResponse().postValue(this.njNibPNp);
                        return;
                    }
                }
            }
            this.njNibPNp.voucherSavedState = 0;
            this.vo5p9AUA.getDealAcceptanceApiResponse().postValue(this.njNibPNp);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements RNKsLmd {
        public final /* synthetic */ int gmzPK;
        public final /* synthetic */ ScratchCardData vo5p9AUA;

        public N1vNRFSd(ScratchCardData scratchCardData, int i10) {
            this.vo5p9AUA = scratchCardData;
            this.gmzPK = i10;
        }

        @Override // androidx.lifecycle.RNKsLmd
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onChanged(net.one97.paytm.vipcashback.helper.XbU7b it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            if (!(it2 instanceof net.one97.paytm.vipcashback.helper.XbU7b.RFQ3AA8)) {
                if (it2 instanceof net.one97.paytm.vipcashback.helper.XbU7b.N1vNRFSd) {
                    ScratchCardViewModel.this.getShowNetworkError().setValue(((net.one97.paytm.vipcashback.helper.XbU7b.N1vNRFSd) it2).eszJ2B0a());
                    return;
                } else if (it2 instanceof net.one97.paytm.vipcashback.helper.XbU7b.MY3jR) {
                    ScratchCardViewModel.this.getFailureHandling().postValue(Boolean.TRUE);
                    return;
                } else {
                    ScratchCardViewModel.this.getFailureHandling().postValue(Boolean.TRUE);
                    return;
                }
            }
            Object objEszJ2B0a = ((net.one97.paytm.vipcashback.helper.XbU7b.RFQ3AA8) it2).eszJ2B0a();
            if (objEszJ2B0a instanceof ScratchCardModel) {
                ScratchCardModel scratchCardModel = (ScratchCardModel) objEszJ2B0a;
                if (scratchCardModel.getData() != null) {
                    ScratchCardViewModel.this.bJqVw(scratchCardModel);
                    ScratchCardViewModel.this._scratchingDoneEvent.postValue(Boolean.TRUE);
                }
                ScratchCardViewModel.this.sjlceay(scratchCardModel, this.vo5p9AUA, this.gmzPK);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements RNKsLmd {
        public final /* synthetic */ int njNibPNp;
        public final /* synthetic */ ScratchCardViewModel vo5p9AUA;

        public RFQ3AA8(int i10, ScratchCardViewModel scratchCardViewModel) {
            this.njNibPNp = i10;
            this.vo5p9AUA = scratchCardViewModel;
        }

        @Override // androidx.lifecycle.RNKsLmd
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onChanged(net.one97.paytm.vipcashback.helper.XbU7b cashbackResource) {
            Intrinsics.checkNotNullParameter(cashbackResource, "cashbackResource");
            if (cashbackResource instanceof net.one97.paytm.vipcashback.helper.XbU7b.RFQ3AA8) {
                net.one97.paytm.vipcashback.helper.XbU7b.RFQ3AA8 rfq3aa8 = (net.one97.paytm.vipcashback.helper.XbU7b.RFQ3AA8) cashbackResource;
                if (rfq3aa8.eszJ2B0a() instanceof CashbackAllCards) {
                    ((CashbackAllCards) rfq3aa8.eszJ2B0a()).currentCardPosition = this.njNibPNp;
                    this.vo5p9AUA.getAdsSuccessCallback().postValue(rfq3aa8.eszJ2B0a());
                    return;
                }
                return;
            }
            if (cashbackResource instanceof net.one97.paytm.vipcashback.helper.XbU7b.MY3jR) {
                net.one97.paytm.vipcashback.helper.XbU7b.MY3jR mY3jR = (net.one97.paytm.vipcashback.helper.XbU7b.MY3jR) cashbackResource;
                if (mY3jR.aXYSYCVY() instanceof CashbackAllCards) {
                    ((CashbackAllCards) mY3jR.aXYSYCVY()).currentCardPosition = this.njNibPNp;
                    this.vo5p9AUA.getAdsFailureCallback().postValue(mY3jR.aXYSYCVY());
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends SFDataObserver {
        public W7Cnq5() {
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
        }

        @Override // net.one97.storefront.client.SFDataObserver
        public void onSanitizationSuccess(RequestType requestType, SanitizedResponseModel data) {
            Intrinsics.checkNotNullParameter(requestType, "requestType");
            Intrinsics.checkNotNullParameter(data, "data");
            super.onSanitizationSuccess(requestType, data);
            List<View> rvWidgets = data.getRvWidgets();
            ScratchCardViewModel scratchCardViewModel = ScratchCardViewModel.this;
            for (View view : rvWidgets) {
                if (Intrinsics.areEqual("custom", view.getType()) && Intrinsics.areEqual("cbo-info-back", view.getPropertiesMap().getString("custom_type"))) {
                    scratchCardViewModel.ewis9(view);
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements RNKsLmd {
        public final /* synthetic */ int gmzPK;
        public final /* synthetic */ ScratchCardData vo5p9AUA;

        public XbU7b(ScratchCardData scratchCardData, int i10) {
            this.vo5p9AUA = scratchCardData;
            this.gmzPK = i10;
        }

        @Override // androidx.lifecycle.RNKsLmd
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onChanged(net.one97.paytm.vipcashback.helper.XbU7b it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            if (!(it2 instanceof net.one97.paytm.vipcashback.helper.XbU7b.RFQ3AA8)) {
                if (it2 instanceof net.one97.paytm.vipcashback.helper.XbU7b.N1vNRFSd) {
                    ScratchCardViewModel.this.getShowNetworkError().setValue(((net.one97.paytm.vipcashback.helper.XbU7b.N1vNRFSd) it2).eszJ2B0a());
                    return;
                } else if (it2 instanceof net.one97.paytm.vipcashback.helper.XbU7b.MY3jR) {
                    ScratchCardViewModel.this.getFailureHandling().postValue(Boolean.TRUE);
                    return;
                } else {
                    ScratchCardViewModel.this.getFailureHandling().postValue(Boolean.TRUE);
                    return;
                }
            }
            Object objEszJ2B0a = ((net.one97.paytm.vipcashback.helper.XbU7b.RFQ3AA8) it2).eszJ2B0a();
            if (objEszJ2B0a instanceof ScratchCardModel) {
                ScratchCardModel scratchCardModel = (ScratchCardModel) objEszJ2B0a;
                if (scratchCardModel.getData() != null) {
                    ScratchCardViewModel.this.bJqVw(scratchCardModel);
                    ScratchCardViewModel.this._scratchingDoneEvent.postValue(Boolean.TRUE);
                }
                ScratchCardViewModel.this.c8t6q(scratchCardModel, this.vo5p9AUA, this.gmzPK);
            }
        }
    }

    public static final Unit bbHLTg0(ScratchCardViewModel scratchCardViewModel, ScratchCardData scratchCardData, int i10, net.one97.paytm.vipcashback.helper.XbU7b xbU7b) {
        if (xbU7b instanceof net.one97.paytm.vipcashback.helper.XbU7b.RFQ3AA8) {
            Object objEszJ2B0a = ((net.one97.paytm.vipcashback.helper.XbU7b.RFQ3AA8) xbU7b).eszJ2B0a();
            if (objEszJ2B0a instanceof ScratchCardModel) {
                ScratchCardModel scratchCardModel = (ScratchCardModel) objEszJ2B0a;
                if (scratchCardModel.getData() != null) {
                    scratchCardViewModel.bJqVw(scratchCardModel);
                    scratchCardViewModel._scratchingDoneEvent.postValue(Boolean.TRUE);
                }
                scratchCardViewModel.sjlceay(scratchCardModel, scratchCardData, i10);
            }
        } else if (xbU7b instanceof net.one97.paytm.vipcashback.helper.XbU7b.N1vNRFSd) {
            scratchCardViewModel.showNetworkError.setValue(((net.one97.paytm.vipcashback.helper.XbU7b.N1vNRFSd) xbU7b).eszJ2B0a());
        } else if (xbU7b instanceof net.one97.paytm.vipcashback.helper.XbU7b.MY3jR) {
            scratchCardViewModel.failureHandling.postValue(Boolean.TRUE);
        } else {
            scratchCardViewModel.failureHandling.postValue(Boolean.TRUE);
        }
        return Unit.INSTANCE;
    }

    public static final boolean bxY7oY(ScratchCardFluxModel scratchCardFluxModel, ScratchCard it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        String referenceId = it2.getReferenceId();
        if (referenceId == null) {
            referenceId = "";
        }
        return Intrinsics.areEqual(referenceId, scratchCardFluxModel.getUniqueId());
    }

    public static final boolean cC1u7(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    public static final boolean eeLOeo0r(ScratchCardFluxModel scratchCardFluxModel, ScratchCardData it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        String str = it2.refrenceId;
        if (str == null) {
            str = "";
        }
        return Intrinsics.areEqual(str, scratchCardFluxModel.getUniqueId());
    }

    private final void fxjjp3L() {
        ArrayList arrayList;
        p411nc.RFQ3AA8 rfq3aa8;
        NUIvmoc info;
        ArrayList<p411nc.RFQ3AA8> transactions;
        JmXmcSi txnLinked;
        Jg4Z0Io9 jg4Z0Io9 = this.mCashbackData;
        String stage = (jg4Z0Io9 == null || (txnLinked = jg4Z0Io9.getTxnLinked()) == null) ? null : txnLinked.getStage();
        Jg4Z0Io9 jg4Z0Io10 = this.mCashbackData;
        if (jg4Z0Io10 == null || (info = jg4Z0Io10.getInfo()) == null || (transactions = info.getTransactions()) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            for (Object obj : transactions) {
                p411nc.RFQ3AA8 rfq3aa9 = (p411nc.RFQ3AA8) obj;
                if (Intrinsics.areEqual(rfq3aa9.getStage(), stage) && rfq3aa9.getStages() != null) {
                    arrayList.add(obj);
                }
            }
        }
        Lx1jI stages = ((arrayList != null ? arrayList.size() : 0) <= 0 || arrayList == null || (rfq3aa8 = (p411nc.RFQ3AA8) arrayList.get(0)) == null) ? null : rfq3aa8.getStages();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = this.mScratchCardList;
        if (arrayList3 != null) {
            Intrinsics.checkNotNull(arrayList3);
            Iterator it2 = arrayList3.iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                Object next = it2.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                ScratchCard scratchCard = (ScratchCard) next;
                ScratchCardData scratchCardDataRJf1uA1G = rJf1uA1G(scratchCard);
                if (scratchCardDataRJf1uA1G != null) {
                    p5ixf7A(scratchCard, scratchCardDataRJf1uA1G);
                    if (!TextUtils.isEmpty(this.dealIdsList)) {
                        scratchCardDataRJf1uA1G.isCardViewed = true;
                        scratchCardDataRJf1uA1G.isCardScratched = true;
                        scratchCardDataRJf1uA1G.isDealCardAnimationPlayed = true;
                    }
                    arrayList2.add(scratchCardDataRJf1uA1G);
                }
            }
        }
        if (Intrinsics.areEqual(stages != null ? stages.getStageStatus() : null, Zp.RFQ3AA8.JQAVH.eszJ2B0a.eszJ2B0a())) {
            if ((stages != null ? stages.getGratification() : null) != null) {
                arrayList2.addAll(b1ka9(stages));
                arrayList2.addAll(m9CVKvQy(stages));
            }
        }
        if (arrayList2.size() <= 0) {
            this._closeView.setValue(Boolean.TRUE);
        } else {
            this.mScratchCardListData = arrayList2;
            this._scratchCard.setValue(arrayList2);
        }
    }

    public static final Unit mO2eijT(ScratchCardViewModel scratchCardViewModel, ScratchCardData scratchCardData, int i10, net.one97.paytm.vipcashback.helper.XbU7b xbU7b) {
        if (xbU7b instanceof net.one97.paytm.vipcashback.helper.XbU7b.RFQ3AA8) {
            Object objEszJ2B0a = ((net.one97.paytm.vipcashback.helper.XbU7b.RFQ3AA8) xbU7b).eszJ2B0a();
            if (objEszJ2B0a instanceof ScratchCardModel) {
                ScratchCardModel scratchCardModel = (ScratchCardModel) objEszJ2B0a;
                if (scratchCardModel.getData() != null) {
                    scratchCardViewModel.bJqVw(scratchCardModel);
                    scratchCardViewModel._scratchingDoneEvent.postValue(Boolean.TRUE);
                }
                scratchCardViewModel.c8t6q(scratchCardModel, scratchCardData, i10);
            }
        } else if (xbU7b instanceof net.one97.paytm.vipcashback.helper.XbU7b.N1vNRFSd) {
            scratchCardViewModel.showNetworkError.setValue(((net.one97.paytm.vipcashback.helper.XbU7b.N1vNRFSd) xbU7b).eszJ2B0a());
        } else if (xbU7b instanceof net.one97.paytm.vipcashback.helper.XbU7b.MY3jR) {
            scratchCardViewModel.failureHandling.postValue(Boolean.TRUE);
        } else {
            scratchCardViewModel.failureHandling.postValue(Boolean.TRUE);
        }
        return Unit.INSTANCE;
    }

    public static final Unit mVyDwN(int i10, ScratchCardViewModel scratchCardViewModel, net.one97.paytm.vipcashback.helper.XbU7b xbU7b) {
        if (xbU7b instanceof net.one97.paytm.vipcashback.helper.XbU7b.RFQ3AA8) {
            net.one97.paytm.vipcashback.helper.XbU7b.RFQ3AA8 rfq3aa8 = (net.one97.paytm.vipcashback.helper.XbU7b.RFQ3AA8) xbU7b;
            if (rfq3aa8.eszJ2B0a() instanceof CashBackTxnOrderStatus) {
                ((CashBackTxnOrderStatus) rfq3aa8.eszJ2B0a()).setCurrentCardPosition(i10);
                scratchCardViewModel.promoMergeCardSuccessCallback.postValue(rfq3aa8.eszJ2B0a());
            }
        } else if (xbU7b instanceof net.one97.paytm.vipcashback.helper.XbU7b.MY3jR) {
            net.one97.paytm.vipcashback.helper.XbU7b.MY3jR mY3jR = (net.one97.paytm.vipcashback.helper.XbU7b.MY3jR) xbU7b;
            if (mY3jR.aXYSYCVY() instanceof CashBackTxnOrderStatus) {
                ((CashBackTxnOrderStatus) mY3jR.aXYSYCVY()).setCurrentCardPosition(i10);
                scratchCardViewModel.promoMergeFailureCallback.postValue(mY3jR.aXYSYCVY());
            }
        }
        return Unit.INSTANCE;
    }

    private final void smw6jwGK(Map map, String key) {
        map.put(key, Integer.valueOf(((Number) map.getOrDefault(key, 0)).intValue() + 1));
    }

    public static final boolean vvJ24K(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    private final long ygu2r(String amount) {
        if (amount == null || amount.length() == 0) {
            return 0L;
        }
        return (long) Float.parseFloat(amount);
    }

    /* JADX INFO: renamed from: aJzbOa5L, reason: from getter */
    public final AfGFIA getFailureHandling() {
        return this.failureHandling;
    }

    public final void aVvcBYIN(Jg4Z0Io9 cashbackData, ArrayList scratchCard, ScratchCardImagesList scratchCardImagesList) {
        Intrinsics.checkNotNullParameter(scratchCardImagesList, "scratchCardImagesList");
        this.scratchCardImagesList = scratchCardImagesList;
        this.mScratchCardList = scratchCard;
        this.mCashbackData = cashbackData;
        this.mScratchCardListData = null;
        this._scratchCardSingle.setValue(null);
        fxjjp3L();
    }

    public final ScratchCardData aaT6EaG(U080F gratification) {
        String dealIcon;
        String upperCase;
        String redemptionType;
        String redemptionType2;
        ScratchCardData scratchCardData = new ScratchCardData();
        scratchCardData.state = Zp.RFQ3AA8.GU39Hcg.eszJ2B0a.aXYSYCVY();
        scratchCardData.isScratchCard = false;
        scratchCardData.isAssured = true;
        String upperCase2 = null;
        GU39Hcg cashbackDealData = gratification != null ? gratification.getCashbackDealData() : null;
        scratchCardData.dealValue = cashbackDealData != null ? cashbackDealData.getDeal_value() : null;
        if (cashbackDealData == null || (dealIcon = cashbackDealData.getDealIcon()) == null) {
            dealIcon = "test";
        }
        scratchCardData.mThumbnail = dealIcon;
        if (gratification == null || (redemptionType2 = gratification.getRedemptionType()) == null) {
            upperCase = null;
        } else {
            upperCase = redemptionType2.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        }
        scratchCardData.redemptionType = upperCase;
        if (gratification != null && (redemptionType = gratification.getRedemptionType()) != null) {
            upperCase2 = redemptionType.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
        }
        scratchCardData.originalRedeemptionType = upperCase2;
        scratchCardData.isPostTransactionFlow = true;
        return scratchCardData;
    }

    public final void ahGz5t() {
        lAA5v0F();
        this.cashbackWonHighlight = new AfGFIA();
        this.cashbackPointsHighlight = new AfGFIA();
        this.cashbackVouchersHighlight = new AfGFIA();
        this.showNetworkError = new AfGFIA();
        this.recentScratchedCardListIds.clear();
    }

    /* JADX INFO: renamed from: ahxwvx7, reason: from getter */
    public final AfGFIA getDealRejectionApiResponse() {
        return this.dealRejectionApiResponse;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0072  */
    public final ArrayList b1ka9(Lx1jI stageObject) {
        String unlockText;
        ScratchCardImagesList scratchCardImagesList;
        String lockedCard;
        Boolean showExpiryTimer;
        ArrayList<U080F> gratification = stageObject != null ? stageObject.getGratification() : null;
        ArrayList arrayList = new ArrayList();
        if (gratification != null) {
            Iterator<U080F> it2 = gratification.iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                U080F next = it2.next();
                if (next.getScratchCardInfo() != null && (unlockText = next.getScratchCardInfo().getUnlockText()) != null && unlockText.length() != 0) {
                    ScratchCardData scratchCardData = new ScratchCardData();
                    scratchCardData.isLockedCard = true;
                    scratchCardData.description = next.getScratchCardInfo().getUnlockText();
                    scratchCardData.scratchCardId = next.getScratchCardInfo().getId();
                    AXWzg4r scratchCardInfo = next.getScratchCardInfo();
                    if (scratchCardInfo == null || (lockedCard = scratchCardInfo.getBgLockedSkinImgUrl()) == null) {
                        scratchCardImagesList = this.scratchCardImagesList;
                        if (scratchCardImagesList == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("scratchCardImagesList");
                            scratchCardImagesList = null;
                        }
                        lockedCard = scratchCardImagesList.getLockedCard();
                    } else {
                        if (TextUtils.isEmpty(lockedCard)) {
                            lockedCard = null;
                        }
                        if (lockedCard == null) {
                            scratchCardImagesList = this.scratchCardImagesList;
                            if (scratchCardImagesList == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("scratchCardImagesList");
                                scratchCardImagesList = null;
                            }
                            lockedCard = scratchCardImagesList.getLockedCard();
                        }
                    }
                    scratchCardData.scratch_card_image = lockedCard;
                    AXWzg4r scratchCardInfo2 = next.getScratchCardInfo();
                    scratchCardData.showExpiryTimer = (scratchCardInfo2 == null || (showExpiryTimer = scratchCardInfo2.getShowExpiryTimer()) == null) ? false : showExpiryTimer.booleanValue();
                    arrayList.add(scratchCardData);
                }
            }
        }
        return arrayList;
    }

    public final void bJqVw(ScratchCardModel scratchCardModel) {
        String redemptionType;
        String dealValue;
        String dealBrand;
        String dealId;
        String clientId;
        String clientReferenceId;
        Intrinsics.checkNotNullParameter(scratchCardModel, "scratchCardModel");
        Db8eU7XV.MY3jR mY3jR = Db8eU7XV.eszJ2B0a;
        mY3jR.hOK23P5(null);
        ScratchCard data = scratchCardModel.getData();
        if (data == null || (redemptionType = data.getRedemptionType()) == null || !StringsKt.equals(redemptionType, Zp.RFQ3AA8.W7Cnq5.eszJ2B0a.eLbhX59K(), true)) {
            return;
        }
        ScratchCard data2 = scratchCardModel.getData();
        CashbackVoucherDetailsResponse cashbackVoucherDetailsResponse = new CashbackVoucherDetailsResponse();
        MyVoucherDetailsResData myVoucherDetailsResData = new MyVoucherDetailsResData();
        cashbackVoucherDetailsResponse.setResponse(myVoucherDetailsResData);
        myVoucherDetailsResData.setEarnedForText(data2.getEarnedFor());
        RedemptionMetaData redemptionMetaData = data2.getRedemptionMetaData();
        String str = "";
        if (redemptionMetaData == null || (dealValue = redemptionMetaData.getDealValue()) == null) {
            dealValue = "";
        }
        myVoucherDetailsResData.setDescriptionText(dealValue);
        myVoucherDetailsResData.setRedemptionType(data2.getRedemptionType());
        myVoucherDetailsResData.setStatus(data2.getScratchCardStatus());
        ScratchCardExtraInfo extraInfo = data2.getExtraInfo();
        if (extraInfo != null) {
            myVoucherDetailsResData.setIcon(extraInfo.getDealIcon());
            RedemptionMetaData redemptionMetaData2 = data2.getRedemptionMetaData();
            if (redemptionMetaData2 == null || (dealBrand = redemptionMetaData2.getDealBrand()) == null) {
                dealBrand = "";
            }
            myVoucherDetailsResData.setTitle(dealBrand);
            myVoucherDetailsResData.setValidFrom(extraInfo.getDealValidFrom());
            myVoucherDetailsResData.setValidUpto(extraInfo.getDealExpiry());
            myVoucherDetailsResData.setPromocode(extraInfo.getDealVoucherCode());
            myVoucherDetailsResData.setSecret(extraInfo.getSecret());
            myVoucherDetailsResData.setCta(extraInfo.getCta());
            myVoucherDetailsResData.setDeeplink(extraInfo.getCtaDeeplink());
            myVoucherDetailsResData.setRedemptionTermsText(extraInfo.getDealRedemptionTerms());
            myVoucherDetailsResData.setTermsText(extraInfo.getTncText());
            myVoucherDetailsResData.setBgImage(extraInfo.getBgImageUrl());
            RedemptionMetaData redemptionMetaData3 = data2.getRedemptionMetaData();
            if (redemptionMetaData3 == null || (dealId = redemptionMetaData3.getDealId()) == null) {
                dealId = "";
            }
            myVoucherDetailsResData.setDealId(dealId);
            RedemptionMetaData redemptionMetaData4 = data2.getRedemptionMetaData();
            if (redemptionMetaData4 == null || (clientId = redemptionMetaData4.getClientId()) == null) {
                clientId = "";
            }
            myVoucherDetailsResData.setClientId(clientId);
            RedemptionMetaData redemptionMetaData5 = data2.getRedemptionMetaData();
            if (redemptionMetaData5 != null && (clientReferenceId = redemptionMetaData5.getClientReferenceId()) != null) {
                str = clientReferenceId;
            }
            myVoucherDetailsResData.setClientReferenceId(str);
        }
        mY3jR.hOK23P5(cashbackVoucherDetailsResponse);
    }

    public final void c8t6q(ScratchCardModel response, ScratchCardData item, int position) {
        ScratchCard data = response.getData();
        if (response.getStatus() == 1) {
            if ((data != null ? data.getScratchCardStatus() : null) != null) {
                String scratchCardStatus = data != null ? data.getScratchCardStatus() : null;
                Zp.RFQ3AA8.HicDZW.MY3jR mY3jR = Zp.RFQ3AA8.HicDZW.eszJ2B0a;
                if (Intrinsics.areEqual(scratchCardStatus, mY3jR.eszJ2B0a()) || Intrinsics.areEqual(scratchCardStatus, mY3jR.aXYSYCVY())) {
                    return;
                }
                if (Intrinsics.areEqual(scratchCardStatus, mY3jR.eLbhX59K())) {
                    ArrayList arrayList = this.mScratchCardList;
                    if (arrayList != null) {
                        arrayList.remove(data);
                        return;
                    }
                    return;
                }
                this.adsApiTriggered.postValue(new Pair(Integer.valueOf(position), item));
                item.isScratchCard = true;
                CommonUtility.eszJ2B0a.pIeOLUO0(true);
                net.one97.paytm.vipcashback.kmp.gmvstreak.W7Cnq5.eszJ2B0a.aXYSYCVY(true);
                this._scratchCardSingle.setValue(item);
                return;
            }
        }
        if (response.getErrors() == null || response.getErrors().size() <= 0) {
            return;
        }
        AfGFIA afGFIA = this._showError;
        CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
        SFMiYa sFMiYa = response.getErrors().get(0);
        Intrinsics.checkNotNullExpressionValue(sFMiYa, "get(...)");
        afGFIA.setValue(companion.cn2fu(sFMiYa));
    }

    public final void cS1hSU(ScratchCardData scratchCardData) {
        Intrinsics.checkNotNullParameter(scratchCardData, "scratchCardData");
        net.one97.paytm.v2.repo.N1vNRFSd n1vNRFSdYwA25jds = ywA25jds();
        String str = scratchCardData.type;
        if (str == null) {
            str = "";
        }
        String strXh7Miikf = xh7Miikf(scratchCardData);
        if (strXh7Miikf == null) {
            strXh7Miikf = "";
        }
        String str2 = scratchCardData.gratification_id;
        n1vNRFSdYwA25jds.osx7Pl0E(str, strXh7Miikf, str2 != null ? str2 : "").observeForever(new AAnYcst(scratchCardData, this));
    }

    public final String cSLNcU() {
        ItemCTA cta;
        String bgColor;
        Item item = this.sfSelectedItem;
        return (item == null || (cta = item.getCta()) == null || (bgColor = cta.getBgColor()) == null) ? "" : bgColor;
    }

    /* JADX WARN: Code duplicated, block: B:170:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:172:0x01af  */
    /* JADX WARN: Code duplicated, block: B:173:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:26:0x0054  */
    public final ScratchCardData dQccS3(ScratchCard scratchCard) {
        ScratchCardExtraInfo extraInfo;
        String cross_promocode_icon;
        String validity_text;
        String voucherName;
        String cross_promo_text;
        String clientId;
        String clientReferenceId;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        ScratchCardImagesList scratchCardImagesList;
        String strAkPTh9t;
        String offerId;
        ScratchCardExtraInfo extraInfo2;
        ScratchCardExtraInfo extraInfo3;
        ScratchCardExtraInfo extraInfo4;
        ScratchCardExtraInfo extraInfo5;
        ScratchCardExtraInfo extraInfo6;
        ScratchCardExtraInfo extraInfo7;
        ScratchCardExtraInfo extraInfo8;
        ScratchCardExtraInfo extraInfo9;
        ScratchCardExtraInfo extraInfo10;
        ScratchCardExtraInfo extraInfo11;
        ScratchCardExtraInfo extraInfo12;
        RedemptionMetaData redemptionMetaData;
        RedemptionMetaData redemptionMetaData2;
        RedemptionMetaData redemptionMetaData3;
        ScratchCardExtraInfo extraInfo13;
        RedemptionMetaData redemptionMetaData4;
        ScratchCardExtraInfo extraInfo14;
        RedemptionMetaData redemptionMetaData5;
        ScratchCardExtraInfo extraInfo15;
        RedemptionMetaData redemptionMetaData6;
        String scratchCardStatus;
        ScratchCardData scratchCardData = new ScratchCardData();
        boolean z10 = false;
        if (scratchCard != null && (scratchCardStatus = scratchCard.getScratchCardStatus()) != null && scratchCardStatus.equals(Zp.RFQ3AA8.HicDZW.eszJ2B0a.oZ7qYn())) {
            z10 = true;
        }
        scratchCardData.isScratchCard = z10;
        ScratchCardImagesList scratchCardImagesList2 = null;
        scratchCardData.originalRedeemptionType = (scratchCard == null || (redemptionMetaData6 = scratchCard.getRedemptionMetaData()) == null) ? null : redemptionMetaData6.getRedemptionType();
        scratchCardData.redemptionType = Zp.RFQ3AA8.W7Cnq5.eszJ2B0a.aXYSYCVY();
        if (((scratchCard == null || (extraInfo15 = scratchCard.getExtraInfo()) == null) ? null : extraInfo15.getCross_promocode_icon()) == null) {
            if (scratchCard == null || (redemptionMetaData5 = scratchCard.getRedemptionMetaData()) == null) {
                cross_promocode_icon = null;
            } else {
                cross_promocode_icon = redemptionMetaData5.getRedemptionIconUrl();
            }
        } else if (scratchCard == null || (extraInfo = scratchCard.getExtraInfo()) == null) {
            cross_promocode_icon = null;
        } else {
            cross_promocode_icon = extraInfo.getCross_promocode_icon();
        }
        scratchCardData.mThumbnail = cross_promocode_icon;
        String str12 = "";
        if (scratchCard == null || (extraInfo14 = scratchCard.getExtraInfo()) == null || (validity_text = extraInfo14.getValidity_text()) == null) {
            validity_text = "";
        }
        scratchCardData.validUpto = validity_text;
        scratchCardData.dealsBgImageUrl = scratchCard != null ? scratchCard.getBackgroundImage() : null;
        if (scratchCard == null || (redemptionMetaData4 = scratchCard.getRedemptionMetaData()) == null || (voucherName = redemptionMetaData4.getVoucherName()) == null) {
            voucherName = "";
        }
        scratchCardData.dealBrand = voucherName;
        if (scratchCard == null || (extraInfo13 = scratchCard.getExtraInfo()) == null || (cross_promo_text = extraInfo13.getCross_promo_text()) == null) {
            cross_promo_text = "";
        }
        scratchCardData.dealValue = cross_promo_text;
        scratchCardData.dealId = (scratchCard == null || (redemptionMetaData3 = scratchCard.getRedemptionMetaData()) == null) ? null : redemptionMetaData3.getDealId();
        if (scratchCard == null || (redemptionMetaData2 = scratchCard.getRedemptionMetaData()) == null || (clientId = redemptionMetaData2.getClientId()) == null) {
            clientId = "";
        }
        scratchCardData.clientId = clientId;
        if (scratchCard == null || (redemptionMetaData = scratchCard.getRedemptionMetaData()) == null || (clientReferenceId = redemptionMetaData.getClientReferenceId()) == null) {
            clientReferenceId = "";
        }
        scratchCardData.clientReferenceId = clientReferenceId;
        if (scratchCard == null || (extraInfo12 = scratchCard.getExtraInfo()) == null || (str = extraInfo12.voucher_brand_description) == null) {
            str = "";
        }
        scratchCardData.voucher_brand_description = str;
        if (scratchCard == null || (extraInfo11 = scratchCard.getExtraInfo()) == null || (str2 = extraInfo11.voucher_brand_description_img_url) == null) {
            str2 = "";
        }
        scratchCardData.voucher_brand_description_img_url = str2;
        if (scratchCard == null || (extraInfo10 = scratchCard.getExtraInfo()) == null || (str3 = extraInfo10.why_buy_redemption_min_order_amount) == null) {
            str3 = "";
        }
        scratchCardData.why_buy_redemption_min_order_amount = str3;
        if (scratchCard == null || (extraInfo9 = scratchCard.getExtraInfo()) == null || (str4 = extraInfo9.why_buy_redemption_min_order_amount_img_url) == null) {
            str4 = "";
        }
        scratchCardData.why_buy_redemption_min_order_amount_img_url = str4;
        if (scratchCard == null || (extraInfo8 = scratchCard.getExtraInfo()) == null || (str5 = extraInfo8.why_buy_sale_acceptance) == null) {
            str5 = "";
        }
        scratchCardData.why_buy_sale_acceptance = str5;
        if (scratchCard == null || (extraInfo7 = scratchCard.getExtraInfo()) == null || (str6 = extraInfo7.why_buy_sale_acceptance_img_url) == null) {
            str6 = "";
        }
        scratchCardData.why_buy_sale_acceptance_img_url = str6;
        if (scratchCard == null || (extraInfo6 = scratchCard.getExtraInfo()) == null || (str7 = extraInfo6.why_buy_applicability) == null) {
            str7 = "";
        }
        scratchCardData.why_buy_applicability = str7;
        if (scratchCard == null || (extraInfo5 = scratchCard.getExtraInfo()) == null || (str8 = extraInfo5.why_buy_applicability_img_url) == null) {
            str8 = "";
        }
        scratchCardData.why_buy_applicability_img_url = str8;
        if (scratchCard == null || (extraInfo4 = scratchCard.getExtraInfo()) == null || (str9 = extraInfo4.why_buy_usagecondition) == null) {
            str9 = "";
        }
        scratchCardData.why_buy_usagecondition = str9;
        if (scratchCard == null || (extraInfo3 = scratchCard.getExtraInfo()) == null || (str10 = extraInfo3.why_buy_usagecondition_img_url) == null) {
            str10 = "";
        }
        scratchCardData.why_buy_usagecondition_img_url = str10;
        String str13 = (scratchCard == null || (extraInfo2 = scratchCard.getExtraInfo()) == null) ? null : extraInfo2.bg_color_code;
        if (str13 == null || StringsKt.isBlank(str13)) {
            str11 = "#00B8F5";
        } else {
            ScratchCardExtraInfo extraInfo16 = scratchCard.getExtraInfo();
            str11 = extraInfo16 != null ? extraInfo16.bg_color_code : null;
        }
        scratchCardData.bg_color_code = str11;
        UnscratchedProperties unscratchedProperties = scratchCard.getUnscratchedProperties();
        if (unscratchedProperties == null || (strAkPTh9t = unscratchedProperties.getBgSkinImgUrl()) == null) {
            CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
            String id2 = scratchCard.getId();
            scratchCardImagesList = this.scratchCardImagesList;
            if (scratchCardImagesList == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scratchCardImagesList");
            } else {
                scratchCardImagesList2 = scratchCardImagesList;
            }
            strAkPTh9t = companion.akPTh9t(id2, scratchCardImagesList2);
        } else {
            if (TextUtils.isEmpty(strAkPTh9t)) {
                strAkPTh9t = null;
            }
            if (strAkPTh9t == null) {
                CommonMethods.Companion companion2 = CommonMethods.eszJ2B0a;
                String id3 = scratchCard.getId();
                scratchCardImagesList = this.scratchCardImagesList;
                if (scratchCardImagesList == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("scratchCardImagesList");
                } else {
                    scratchCardImagesList2 = scratchCardImagesList;
                }
                strAkPTh9t = companion2.akPTh9t(id3, scratchCardImagesList2);
            }
        }
        scratchCardData.scratch_card_image = strAkPTh9t;
        SourceMetaData sourceMetaData = scratchCard.getSourceMetaData();
        if (sourceMetaData != null && (offerId = sourceMetaData.getOfferId()) != null) {
            str12 = offerId;
        }
        scratchCardData.campaignId = str12;
        return scratchCardData;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:54:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b0  */
    public final ScratchCardData dalcauvV(ScratchCard scratchCard) {
        String redemptionType;
        String redemptionIconUrl;
        String background_image;
        String sgOfferTitle;
        String str;
        ScratchCardImagesList scratchCardImagesList;
        String strAkPTh9t;
        String cta;
        String cta_deeplink;
        ScratchCardData scratchCardData = new ScratchCardData();
        String scratchCardStatus = scratchCard.getScratchCardStatus();
        boolean z10 = false;
        if (scratchCardStatus != null && scratchCardStatus.equals(Zp.RFQ3AA8.HicDZW.eszJ2B0a.oZ7qYn())) {
            z10 = true;
        }
        scratchCardData.isScratchCard = z10;
        RedemptionMetaData redemptionMetaData = scratchCard.getRedemptionMetaData();
        String str2 = "";
        if (redemptionMetaData == null || (redemptionType = redemptionMetaData.getRedemptionType()) == null) {
            redemptionType = "";
        }
        scratchCardData.originalRedeemptionType = redemptionType;
        scratchCardData.redemptionType = "supercash_game";
        RedemptionMetaData redemptionMetaData2 = scratchCard.getRedemptionMetaData();
        if (redemptionMetaData2 == null || (redemptionIconUrl = redemptionMetaData2.getRedemptionIconUrl()) == null) {
            redemptionIconUrl = "";
        }
        scratchCardData.mThumbnail = redemptionIconUrl;
        ScratchCardExtraInfo extraInfo = scratchCard.getExtraInfo();
        if (extraInfo == null || (background_image = extraInfo.getBackground_image()) == null) {
            background_image = "";
        }
        scratchCardData.dealsBgImageUrl = background_image;
        String frontendRedemptionType = scratchCard.getFrontendRedemptionType();
        if (frontendRedemptionType == null) {
            frontendRedemptionType = "";
        }
        scratchCardData.dealBrand = frontendRedemptionType;
        ScratchCardExtraInfo extraInfo2 = scratchCard.getExtraInfo();
        if (extraInfo2 == null || (sgOfferTitle = extraInfo2.getSgOfferTitle()) == null) {
            sgOfferTitle = "";
        }
        scratchCardData.dealValue = sgOfferTitle;
        ScratchCardExtraInfo extraInfo3 = scratchCard.getExtraInfo();
        ScratchCardImagesList scratchCardImagesList2 = null;
        String str3 = extraInfo3 != null ? extraInfo3.bg_color_code : null;
        if (str3 == null || StringsKt.isBlank(str3)) {
            str = "#00B8F5";
        } else {
            ScratchCardExtraInfo extraInfo4 = scratchCard.getExtraInfo();
            str = extraInfo4 != null ? extraInfo4.bg_color_code : null;
        }
        scratchCardData.bg_color_code = str;
        UnscratchedProperties unscratchedProperties = scratchCard.getUnscratchedProperties();
        if (unscratchedProperties == null || (strAkPTh9t = unscratchedProperties.getBgSkinImgUrl()) == null) {
            CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
            String id2 = scratchCard.getId();
            scratchCardImagesList = this.scratchCardImagesList;
            if (scratchCardImagesList == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scratchCardImagesList");
            } else {
                scratchCardImagesList2 = scratchCardImagesList;
            }
            strAkPTh9t = companion.akPTh9t(id2, scratchCardImagesList2);
        } else {
            if (TextUtils.isEmpty(strAkPTh9t)) {
                strAkPTh9t = null;
            }
            if (strAkPTh9t == null) {
                CommonMethods.Companion companion2 = CommonMethods.eszJ2B0a;
                String id3 = scratchCard.getId();
                scratchCardImagesList = this.scratchCardImagesList;
                if (scratchCardImagesList == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("scratchCardImagesList");
                } else {
                    scratchCardImagesList2 = scratchCardImagesList;
                }
                strAkPTh9t = companion2.akPTh9t(id3, scratchCardImagesList2);
            }
        }
        scratchCardData.scratch_card_image = strAkPTh9t;
        ScratchCardExtraInfo extraInfo5 = scratchCard.getExtraInfo();
        if (extraInfo5 == null || (cta = extraInfo5.getCta()) == null) {
            cta = "";
        }
        scratchCardData.redemptionCTA = cta;
        ScratchCardExtraInfo extraInfo6 = scratchCard.getExtraInfo();
        if (extraInfo6 != null && (cta_deeplink = extraInfo6.getCta_deeplink()) != null) {
            str2 = cta_deeplink;
        }
        scratchCardData.redemptionCTADeeplink = str2;
        return scratchCardData;
    }

    /* JADX INFO: renamed from: e6rmnLZn, reason: from getter */
    public final String getSfExitBsSubtitle() {
        return this.sfExitBsSubtitle;
    }

    public final Pair eGN7m5(ArrayList scratchCards) {
        Intrinsics.checkNotNullParameter(scratchCards, "scratchCards");
        HashMap map = new HashMap();
        for (ScratchCardData scratchCardData : CollectionsKt.asSequence(scratchCards)) {
            if (scratchCardData.isLockedCard) {
                if (scratchCardData.luckyDraw.booleanValue()) {
                    smw6jwGK(map, "LUCKY DRAW");
                } else {
                    smw6jwGK(map, "LOCKED");
                }
            } else if (scratchCardData.isBetterLuck) {
                smw6jwGK(map, "BLNT");
            } else if (scratchCardData.isGoldCard) {
                smw6jwGK(map, "GOLD_SCRATCH_CARD");
            } else {
                String str = scratchCardData.originalRedeemptionType;
                if (str == null) {
                    str = "";
                }
                smw6jwGK(map, str);
            }
        }
        return new Pair(new JSONObject(map).toString(), Integer.valueOf(scratchCards.size()));
    }

    /* JADX INFO: renamed from: eeGvX4e, reason: from getter */
    public final AfGFIA getCashbackVouchersHighlight() {
        return this.cashbackVouchersHighlight;
    }

    public final void ewis9(View data) {
        if (data != null) {
            List<Item> items = data.getItems();
            if (items == null) {
                items = new ArrayList<>();
            }
            if (items.isEmpty()) {
                return;
            }
            this.sfExitItem = data;
        }
    }

    public final void gQqCm(ScratchCardImagesList scratchCardImagesList) {
        Intrinsics.checkNotNullParameter(scratchCardImagesList, "scratchCardImagesList");
        this.scratchCardImagesList = scratchCardImagesList;
    }

    public final void gSaZIdj(ScratchCardData scratchCardData, ScratchCard scratchCard) {
        scratchCardData.redemptionCTA = scratchCard != null ? scratchCard.getRedemptionCtaText() : null;
        scratchCardData.redemptionCTADeeplink = scratchCard != null ? scratchCard.getRedemptionCtaDeeplink() : null;
    }

    public final String gUh8W() {
        ItemCTA cta;
        String label;
        Item item = this.sfSelectedItem;
        return (item == null || (cta = item.getCta()) == null || (label = cta.getLabel()) == null) ? "" : label;
    }

    public final String hLnhOuCL() {
        ItemCTA cta;
        String title;
        Item item = this.sfSelectedItem;
        return (item == null || (cta = item.getCta()) == null || (title = cta.getTitle()) == null) ? "" : title;
    }

    /* JADX WARN: Code duplicated, block: B:163:0x0194  */
    /* JADX WARN: Code duplicated, block: B:165:0x019e  */
    /* JADX WARN: Code duplicated, block: B:28:0x0059  */
    public final ScratchCardData hOufK(ScratchCard scratchCard) {
        String redemptionType;
        ScratchCardExtraInfo extraInfo;
        String dealIcon;
        String dealBrand;
        String dealValue;
        String clientId;
        String clientReferenceId;
        String validity_text;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        ScratchCardImagesList scratchCardImagesList;
        String strAkPTh9t;
        String redemptionIconUrl;
        String salePrice;
        String price;
        String discount;
        String discount2;
        String redemptionCtaText;
        String redemptionCtaIconUrl;
        String redemptionCtaWebLink;
        String onViewBeacon;
        String onClickBeacon;
        String redemptionCtaTextColor;
        String redemptionCtaBgColor;
        String redirectionScreenText;
        String redirectionScreenLogo;
        String dealIconLabel;
        String str11;
        ScratchCardExtraInfo extraInfo2;
        ScratchCardExtraInfo extraInfo3;
        ScratchCardExtraInfo extraInfo4;
        ScratchCardExtraInfo extraInfo5;
        ScratchCardExtraInfo extraInfo6;
        ScratchCardExtraInfo extraInfo7;
        ScratchCardExtraInfo extraInfo8;
        ScratchCardExtraInfo extraInfo9;
        ScratchCardExtraInfo extraInfo10;
        ScratchCardExtraInfo extraInfo11;
        ScratchCardExtraInfo extraInfo12;
        RedemptionMetaData redemptionMetaData;
        RedemptionMetaData redemptionMetaData2;
        RedemptionMetaData redemptionMetaData3;
        ScratchCardExtraInfo extraInfo13;
        ScratchCardExtraInfo extraInfo14;
        ScratchCardExtraInfo extraInfo15;
        RedemptionMetaData redemptionMetaData4;
        ScratchCardExtraInfo extraInfo16;
        RedemptionMetaData redemptionMetaData5;
        String scratchCardStatus;
        ScratchCardData scratchCardData = new ScratchCardData();
        scratchCardData.isScratchCard = (scratchCard == null || (scratchCardStatus = scratchCard.getScratchCardStatus()) == null || !scratchCardStatus.equals(Zp.RFQ3AA8.HicDZW.eszJ2B0a.oZ7qYn())) ? false : true;
        String str12 = "";
        if (scratchCard == null || (redemptionMetaData5 = scratchCard.getRedemptionMetaData()) == null || (redemptionType = redemptionMetaData5.getRedemptionType()) == null) {
            redemptionType = "";
        }
        scratchCardData.originalRedeemptionType = redemptionType;
        scratchCardData.redemptionType = Zp.RFQ3AA8.W7Cnq5.eszJ2B0a.eLbhX59K();
        String str13 = null;
        if (((scratchCard == null || (extraInfo16 = scratchCard.getExtraInfo()) == null) ? null : extraInfo16.getDealIcon()) == null) {
            if (scratchCard == null || (redemptionMetaData4 = scratchCard.getRedemptionMetaData()) == null) {
                dealIcon = null;
            } else {
                dealIcon = redemptionMetaData4.getRedemptionIconUrl();
            }
        } else if (scratchCard == null || (extraInfo = scratchCard.getExtraInfo()) == null) {
            dealIcon = null;
        } else {
            dealIcon = extraInfo.getDealIcon();
        }
        scratchCardData.mThumbnail = dealIcon;
        scratchCardData.dealsBgImageUrl = (scratchCard == null || (extraInfo15 = scratchCard.getExtraInfo()) == null) ? null : extraInfo15.getBgImageUrl();
        if (scratchCard == null || (extraInfo14 = scratchCard.getExtraInfo()) == null || (dealBrand = extraInfo14.getDealBrand()) == null) {
            dealBrand = "";
        }
        scratchCardData.dealBrand = dealBrand;
        if (scratchCard == null || (extraInfo13 = scratchCard.getExtraInfo()) == null || (dealValue = extraInfo13.getDealValue()) == null) {
            dealValue = "";
        }
        scratchCardData.dealValue = dealValue;
        scratchCardData.dealId = (scratchCard == null || (redemptionMetaData3 = scratchCard.getRedemptionMetaData()) == null) ? null : redemptionMetaData3.getDealId();
        if (scratchCard == null || (redemptionMetaData2 = scratchCard.getRedemptionMetaData()) == null || (clientId = redemptionMetaData2.getClientId()) == null) {
            clientId = "";
        }
        scratchCardData.clientId = clientId;
        if (scratchCard == null || (redemptionMetaData = scratchCard.getRedemptionMetaData()) == null || (clientReferenceId = redemptionMetaData.getClientReferenceId()) == null) {
            clientReferenceId = "";
        }
        scratchCardData.clientReferenceId = clientReferenceId;
        if (scratchCard == null || (extraInfo12 = scratchCard.getExtraInfo()) == null || (validity_text = extraInfo12.getValidity_text()) == null) {
            validity_text = "";
        }
        scratchCardData.validUpto = validity_text;
        scratchCardData.childItem = scratchCard != null ? scratchCard.getChildItem() : null;
        if (scratchCard == null || (extraInfo11 = scratchCard.getExtraInfo()) == null || (str = extraInfo11.voucher_brand_description) == null) {
            str = "";
        }
        scratchCardData.voucher_brand_description = str;
        if (scratchCard == null || (extraInfo10 = scratchCard.getExtraInfo()) == null || (str2 = extraInfo10.voucher_brand_description_img_url) == null) {
            str2 = "";
        }
        scratchCardData.voucher_brand_description_img_url = str2;
        if (scratchCard == null || (extraInfo9 = scratchCard.getExtraInfo()) == null || (str3 = extraInfo9.why_buy_redemption_min_order_amount) == null) {
            str3 = "";
        }
        scratchCardData.why_buy_redemption_min_order_amount = str3;
        if (scratchCard == null || (extraInfo8 = scratchCard.getExtraInfo()) == null || (str4 = extraInfo8.why_buy_redemption_min_order_amount_img_url) == null) {
            str4 = "";
        }
        scratchCardData.why_buy_redemption_min_order_amount_img_url = str4;
        if (scratchCard == null || (extraInfo7 = scratchCard.getExtraInfo()) == null || (str5 = extraInfo7.why_buy_sale_acceptance) == null) {
            str5 = "";
        }
        scratchCardData.why_buy_sale_acceptance = str5;
        if (scratchCard == null || (extraInfo6 = scratchCard.getExtraInfo()) == null || (str6 = extraInfo6.why_buy_sale_acceptance_img_url) == null) {
            str6 = "";
        }
        scratchCardData.why_buy_sale_acceptance_img_url = str6;
        if (scratchCard == null || (extraInfo5 = scratchCard.getExtraInfo()) == null || (str7 = extraInfo5.why_buy_applicability) == null) {
            str7 = "";
        }
        scratchCardData.why_buy_applicability = str7;
        if (scratchCard == null || (extraInfo4 = scratchCard.getExtraInfo()) == null || (str8 = extraInfo4.why_buy_applicability_img_url) == null) {
            str8 = "";
        }
        scratchCardData.why_buy_applicability_img_url = str8;
        if (scratchCard == null || (extraInfo3 = scratchCard.getExtraInfo()) == null || (str9 = extraInfo3.why_buy_usagecondition) == null) {
            str9 = "";
        }
        scratchCardData.why_buy_usagecondition = str9;
        if (scratchCard == null || (extraInfo2 = scratchCard.getExtraInfo()) == null || (str10 = extraInfo2.why_buy_usagecondition_img_url) == null) {
            str10 = "";
        }
        scratchCardData.why_buy_usagecondition_img_url = str10;
        UnscratchedProperties unscratchedProperties = scratchCard.getUnscratchedProperties();
        if (unscratchedProperties == null || (strAkPTh9t = unscratchedProperties.getBgSkinImgUrl()) == null) {
            CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
            String id2 = scratchCard.getId();
            scratchCardImagesList = this.scratchCardImagesList;
            if (scratchCardImagesList == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scratchCardImagesList");
                scratchCardImagesList = null;
            }
            strAkPTh9t = companion.akPTh9t(id2, scratchCardImagesList);
        } else {
            if (TextUtils.isEmpty(strAkPTh9t)) {
                strAkPTh9t = null;
            }
            if (strAkPTh9t == null) {
                CommonMethods.Companion companion2 = CommonMethods.eszJ2B0a;
                String id3 = scratchCard.getId();
                scratchCardImagesList = this.scratchCardImagesList;
                if (scratchCardImagesList == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("scratchCardImagesList");
                    scratchCardImagesList = null;
                }
                strAkPTh9t = companion2.akPTh9t(id3, scratchCardImagesList);
            }
        }
        scratchCardData.scratch_card_image = strAkPTh9t;
        ScratchCardExtraInfo extraInfo17 = scratchCard.getExtraInfo();
        scratchCardData.addToMyVoucher = extraInfo17 != null ? extraInfo17.isAddToMyVoucher() : false;
        String referenceId = scratchCard.getReferenceId();
        if (referenceId == null) {
            referenceId = "";
        }
        scratchCardData.gratification_id = referenceId;
        String str14 = scratchCardData.originalRedeemptionType;
        if (str14 == null) {
            str14 = "";
        }
        if (StringsKt.equals("PROGRAMMATIC", str14, true)) {
            RedemptionMetaData redemptionMetaData6 = scratchCard.getRedemptionMetaData();
            if (redemptionMetaData6 == null || (redemptionIconUrl = redemptionMetaData6.getRedemptionIconUrl()) == null) {
                redemptionIconUrl = "";
            }
            scratchCardData.mThumbnail = redemptionIconUrl;
            CommonMethods.Companion companion3 = CommonMethods.eszJ2B0a;
            String str15 = scratchCardData.dealBrand;
            if (str15 == null) {
                str15 = "";
            }
            scratchCardData.dealBrand = companion3.rtsRj(str15);
            String str16 = scratchCardData.redirectionScreenText;
            if (str16 == null) {
                str16 = "";
            }
            scratchCardData.redirectionScreenText = companion3.rtsRj(str16);
            ScratchCardExtraInfo extraInfo18 = scratchCard.getExtraInfo();
            if (extraInfo18 == null || (salePrice = extraInfo18.getSalePrice()) == null) {
                salePrice = "";
            }
            scratchCardData.salePrice = salePrice;
            ScratchCardExtraInfo extraInfo19 = scratchCard.getExtraInfo();
            if (extraInfo19 == null || (price = extraInfo19.getPrice()) == null) {
                price = "";
            }
            scratchCardData.price = price;
            ScratchCardExtraInfo extraInfo20 = scratchCard.getExtraInfo();
            if (extraInfo20 == null || (discount = extraInfo20.getDiscount()) == null) {
                discount = "";
            }
            scratchCardData.discount = discount;
            ScratchCardExtraInfo extraInfo21 = scratchCard.getExtraInfo();
            if (extraInfo21 == null || (discount2 = extraInfo21.getDiscount()) == null) {
                discount2 = "";
            }
            scratchCardData.discount = discount2;
            RedemptionMetaData redemptionMetaData7 = scratchCard.getRedemptionMetaData();
            if (redemptionMetaData7 == null || (redemptionCtaText = redemptionMetaData7.getRedemptionCtaText()) == null) {
                redemptionCtaText = "";
            }
            scratchCardData.redemptionCtaText = redemptionCtaText;
            RedemptionMetaData redemptionMetaData8 = scratchCard.getRedemptionMetaData();
            if (redemptionMetaData8 == null || (redemptionCtaIconUrl = redemptionMetaData8.getRedemptionCtaIconUrl()) == null) {
                redemptionCtaIconUrl = "";
            }
            scratchCardData.redemptionCtaIconUrl = redemptionCtaIconUrl;
            RedemptionMetaData redemptionMetaData9 = scratchCard.getRedemptionMetaData();
            if (redemptionMetaData9 == null || (redemptionCtaWebLink = redemptionMetaData9.getRedemptionCtaWebLink()) == null) {
                redemptionCtaWebLink = "";
            }
            scratchCardData.redemptionCtaWebLink = redemptionCtaWebLink;
            ScratchCardExtraInfo extraInfo22 = scratchCard.getExtraInfo();
            if (extraInfo22 == null || (onViewBeacon = extraInfo22.getOnViewBeacon()) == null) {
                onViewBeacon = "";
            }
            scratchCardData.onViewBeacon = onViewBeacon;
            ScratchCardExtraInfo extraInfo23 = scratchCard.getExtraInfo();
            if (extraInfo23 == null || (onClickBeacon = extraInfo23.getOnClickBeacon()) == null) {
                onClickBeacon = "";
            }
            scratchCardData.onClickBeacon = onClickBeacon;
            RedemptionMetaData redemptionMetaData10 = scratchCard.getRedemptionMetaData();
            if (redemptionMetaData10 == null || (redemptionCtaTextColor = redemptionMetaData10.getRedemptionCtaTextColor()) == null) {
                redemptionCtaTextColor = "";
            }
            scratchCardData.redemptionCtaTextColor = redemptionCtaTextColor;
            RedemptionMetaData redemptionMetaData11 = scratchCard.getRedemptionMetaData();
            if (redemptionMetaData11 == null || (redemptionCtaBgColor = redemptionMetaData11.getRedemptionCtaBgColor()) == null) {
                redemptionCtaBgColor = "";
            }
            scratchCardData.redemptionCtaBgColor = redemptionCtaBgColor;
            RedemptionMetaData redemptionMetaData12 = scratchCard.getRedemptionMetaData();
            if (redemptionMetaData12 == null || (redirectionScreenText = redemptionMetaData12.getRedirectionScreenText()) == null) {
                redirectionScreenText = "";
            }
            scratchCardData.redirectionScreenText = redirectionScreenText;
            RedemptionMetaData redemptionMetaData13 = scratchCard.getRedemptionMetaData();
            if (redemptionMetaData13 == null || (redirectionScreenLogo = redemptionMetaData13.getRedirectionScreenLogo()) == null) {
                redirectionScreenLogo = "";
            }
            scratchCardData.redirectionScreenLogo = redirectionScreenLogo;
            ScratchCardExtraInfo extraInfo24 = scratchCard.getExtraInfo();
            if (extraInfo24 == null || (dealIconLabel = extraInfo24.getDealIconLabel()) == null) {
                dealIconLabel = "";
            }
            scratchCardData.dealIconLabel = dealIconLabel;
            ScratchCardExtraInfo extraInfo25 = scratchCard.getExtraInfo();
            if (extraInfo25 != null && (str11 = extraInfo25.bg_color_code) != null) {
                str12 = str11;
            }
            scratchCardData.bg_color_code = str12;
            ScratchCardExtraInfo extraInfo26 = scratchCard.getExtraInfo();
            String str17 = extraInfo26 != null ? extraInfo26.bg_color_code : null;
            if (str17 == null || StringsKt.isBlank(str17)) {
                str13 = "#00B8F5";
            } else {
                ScratchCardExtraInfo extraInfo27 = scratchCard.getExtraInfo();
                if (extraInfo27 != null) {
                    str13 = extraInfo27.bg_color_code;
                }
            }
            scratchCardData.bg_color_code = str13;
        }
        return scratchCardData;
    }

    public final void hk3cm(HashMap map) {
        if (map == null || map.size() <= 0) {
            return;
        }
        this.recentScratchedCardListIds.putAll(map);
    }

    public final void iu8f9oI(Item item, int remainingCashback, int remainingCoins, int unscratchedCardCount, ArrayList dealBrandValues) {
        String str;
        Item.LayoutData layout;
        this.sfExitBsTitle = sisiEl((unscratchedCardCount != 1 ? (str = item.getmTitle()) != null : !(((layout = item.getLayout()) == null || (str = layout.getmLabel()) == null) && (str = item.getmTitle()) == null)) ? str : "", String.valueOf(unscratchedCardCount), String.valueOf(remainingCoins), String.valueOf(remainingCashback), CollectionsKt.joinToString$default(dealBrandValues, ", ", null, null, 0, null, null, 62, null));
    }

    /* JADX INFO: renamed from: j7Fl83, reason: from getter */
    public final AfGFIA getPromoMergeFailureCallback() {
        return this.promoMergeFailureCallback;
    }

    /* JADX INFO: renamed from: jG8vLKI, reason: from getter */
    public final AfGFIA get_scratchCardSingle() {
        return this._scratchCardSingle;
    }

    public final void jHZuq(String cardID, int position, ScratchCardData item, String screenName) {
        Intrinsics.checkNotNullParameter(cardID, "cardID");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        net.one97.paytm.v2.repo.N1vNRFSd n1vNRFSdYwA25jds = ywA25jds();
        String scratchCardId = item.scratchCardId;
        Intrinsics.checkNotNullExpressionValue(scratchCardId, "scratchCardId");
        n1vNRFSdYwA25jds.ivfTYNl(scratchCardId, screenName).observeForever(new XbU7b(item, position));
    }

    public final ScratchCardData jU0WYe(U080F gratification) {
        String earnedText;
        ScratchCardData scratchCardData = new ScratchCardData();
        scratchCardData.isPostTransactionFlow = true;
        scratchCardData.isAssured = true;
        if (gratification == null || (earnedText = gratification.getEarnedText()) == null) {
            earnedText = "";
        }
        scratchCardData.dealValue = earnedText;
        Zp.RFQ3AA8.N1vNRFSd.MY3jR mY3jR = Zp.RFQ3AA8.N1vNRFSd.eszJ2B0a;
        scratchCardData.redemptionType = mY3jR.zDWsfFRp();
        scratchCardData.originalRedeemptionType = mY3jR.zDWsfFRp();
        p411nc.W7Cnq5 cashbackCrossPromoData = gratification != null ? gratification.getCashbackCrossPromoData() : null;
        scratchCardData.mThumbnail = cashbackCrossPromoData != null ? cashbackCrossPromoData.getCrossPromocodeIcon() : null;
        return scratchCardData;
    }

    public final ScratchCardData jcL6PiUV(ScratchCard scratchCard) {
        Intrinsics.checkNotNullParameter(scratchCard, "scratchCard");
        ScratchCardData scratchCardDataHOufK = hOufK(scratchCard);
        if (scratchCardDataHOufK == null) {
            return null;
        }
        p5ixf7A(scratchCard, scratchCardDataHOufK);
        return scratchCardDataHOufK;
    }

    public final String kD6QDVn() {
        ItemCTA cta;
        String textColor;
        Item item = this.sfSelectedItem;
        return (item == null || (cta = item.getCta()) == null || (textColor = cta.getTextColor()) == null) ? "" : textColor;
    }

    public final ScratchCardData kHUok5hr(U080F gratification) {
        String upperCase;
        String redemptionType;
        String redemptionType2;
        ScratchCardData scratchCardData = new ScratchCardData();
        scratchCardData.isAssured = true;
        scratchCardData.state = Zp.RFQ3AA8.GU39Hcg.eszJ2B0a.aXYSYCVY();
        String upperCase2 = null;
        scratchCardData.mCashBackAmount = gratification != null ? gratification.getBonusAmount() : null;
        scratchCardData.frontEndRedemptionType = gratification != null ? gratification.getFrontendRedemptionType() : null;
        if (gratification == null || (redemptionType2 = gratification.getRedemptionType()) == null) {
            upperCase = null;
        } else {
            upperCase = redemptionType2.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        }
        scratchCardData.redemptionType = upperCase;
        if (gratification != null && (redemptionType = gratification.getRedemptionType()) != null) {
            upperCase2 = redemptionType.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
        }
        scratchCardData.originalRedeemptionType = upperCase2;
        String str = scratchCardData.redemptionType;
        if (str != null) {
            Locale locale = Locale.ROOT;
            String upperCase3 = "pgcashback".toUpperCase(locale);
            Intrinsics.checkNotNullExpressionValue(upperCase3, "toUpperCase(...)");
            if (str.equals(upperCase3) || "PG_CASHBACK".equals(str)) {
                scratchCardData.redemptionType = "PG_CASHBACK";
                scratchCardData.originalRedeemptionType = "PG_CASHBACK";
            } else {
                String upperCase4 = "gvcashback".toUpperCase(locale);
                Intrinsics.checkNotNullExpressionValue(upperCase4, "toUpperCase(...)");
                if (str.equals(upperCase4) || "GV_CASHBACK".equals(str)) {
                    scratchCardData.redemptionType = "GV_CASHBACK";
                    scratchCardData.originalRedeemptionType = "GV_CASHBACK";
                }
            }
        }
        scratchCardData.endCashbackAmount = "0";
        scratchCardData.isCardViewed = true;
        scratchCardData.isCardScratched = true;
        return scratchCardData;
    }

    public final String kYt7w() {
        ItemCTA cta;
        String labelTextColor;
        Item item = this.sfSelectedItem;
        return (item == null || (cta = item.getCta()) == null || (labelTextColor = cta.getLabelTextColor()) == null) ? "" : labelTextColor;
    }

    /* JADX INFO: renamed from: kwniG, reason: from getter */
    public final AfGFIA getCashbackPointsHighlight() {
        return this.cashbackPointsHighlight;
    }

    /* JADX WARN: Code duplicated, block: B:111:0x0148  */
    /* JADX WARN: Code duplicated, block: B:113:0x0152  */
    /* JADX WARN: Code duplicated, block: B:114:0x0158  */
    /* JADX WARN: Code duplicated, block: B:20:0x004b  */
    public final ScratchCardData l7N8t(ScratchCard scratchCard) {
        String redemptionType;
        String dealIcon;
        String dealBrand;
        String dealValue;
        String dealId;
        String clientId;
        String clientReferenceId;
        String validity_text;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        ScratchCardImagesList scratchCardImagesList;
        String strAkPTh9t;
        String str7;
        ScratchCardData scratchCardData = new ScratchCardData();
        String scratchCardStatus = scratchCard.getScratchCardStatus();
        boolean z10 = false;
        if (scratchCardStatus != null && scratchCardStatus.equals(Zp.RFQ3AA8.HicDZW.eszJ2B0a.oZ7qYn())) {
            z10 = true;
        }
        scratchCardData.isScratchCard = z10;
        RedemptionMetaData redemptionMetaData = scratchCard.getRedemptionMetaData();
        String str8 = "";
        if (redemptionMetaData == null || (redemptionType = redemptionMetaData.getRedemptionType()) == null) {
            redemptionType = "";
        }
        scratchCardData.originalRedeemptionType = redemptionType;
        scratchCardData.redemptionType = "mgv";
        ScratchCardExtraInfo extraInfo = scratchCard.getExtraInfo();
        ScratchCardImagesList scratchCardImagesList2 = null;
        if ((extraInfo != null ? extraInfo.getDealIcon() : null) == null) {
            RedemptionMetaData redemptionMetaData2 = scratchCard.getRedemptionMetaData();
            if (redemptionMetaData2 != null) {
                dealIcon = redemptionMetaData2.getRedemptionIconUrl();
            } else {
                dealIcon = null;
            }
        } else {
            ScratchCardExtraInfo extraInfo2 = scratchCard.getExtraInfo();
            if (extraInfo2 != null) {
                dealIcon = extraInfo2.getDealIcon();
            } else {
                dealIcon = null;
            }
        }
        scratchCardData.mThumbnail = dealIcon;
        ScratchCardExtraInfo extraInfo3 = scratchCard.getExtraInfo();
        scratchCardData.dealsBgImageUrl = extraInfo3 != null ? extraInfo3.getBgImageUrl() : null;
        ScratchCardExtraInfo extraInfo4 = scratchCard.getExtraInfo();
        if (extraInfo4 == null || (dealBrand = extraInfo4.getDealBrand()) == null) {
            dealBrand = "";
        }
        scratchCardData.dealBrand = dealBrand;
        ScratchCardExtraInfo extraInfo5 = scratchCard.getExtraInfo();
        if (extraInfo5 == null || (dealValue = extraInfo5.getDealValue()) == null) {
            dealValue = "";
        }
        scratchCardData.dealValue = dealValue;
        RedemptionMetaData redemptionMetaData3 = scratchCard.getRedemptionMetaData();
        if (redemptionMetaData3 == null || (dealId = redemptionMetaData3.getDealId()) == null) {
            dealId = "";
        }
        scratchCardData.dealId = dealId;
        RedemptionMetaData redemptionMetaData4 = scratchCard.getRedemptionMetaData();
        if (redemptionMetaData4 == null || (clientId = redemptionMetaData4.getClientId()) == null) {
            clientId = "";
        }
        scratchCardData.clientId = clientId;
        RedemptionMetaData redemptionMetaData5 = scratchCard.getRedemptionMetaData();
        if (redemptionMetaData5 == null || (clientReferenceId = redemptionMetaData5.getClientReferenceId()) == null) {
            clientReferenceId = "";
        }
        scratchCardData.clientReferenceId = clientReferenceId;
        ScratchCardExtraInfo extraInfo6 = scratchCard.getExtraInfo();
        if (extraInfo6 == null || (validity_text = extraInfo6.getValidity_text()) == null) {
            validity_text = "";
        }
        scratchCardData.validUpto = validity_text;
        ScratchCardExtraInfo extraInfo7 = scratchCard.getExtraInfo();
        if (extraInfo7 == null || (str = extraInfo7.voucher_brand_description) == null) {
            str = "";
        }
        scratchCardData.voucher_brand_description = str;
        ScratchCardExtraInfo extraInfo8 = scratchCard.getExtraInfo();
        if (extraInfo8 == null || (str2 = extraInfo8.voucher_brand_description_img_url) == null) {
            str2 = "";
        }
        scratchCardData.voucher_brand_description_img_url = str2;
        ScratchCardExtraInfo extraInfo9 = scratchCard.getExtraInfo();
        if (extraInfo9 == null || (str3 = extraInfo9.why_buy_redemption_min_order_amount) == null) {
            str3 = "";
        }
        scratchCardData.why_buy_redemption_min_order_amount = str3;
        ScratchCardExtraInfo extraInfo10 = scratchCard.getExtraInfo();
        if (extraInfo10 == null || (str4 = extraInfo10.why_buy_redemption_min_order_amount_img_url) == null) {
            str4 = "";
        }
        scratchCardData.why_buy_redemption_min_order_amount_img_url = str4;
        ScratchCardExtraInfo extraInfo11 = scratchCard.getExtraInfo();
        if (extraInfo11 == null || (str5 = extraInfo11.why_buy_sale_acceptance) == null) {
            str5 = "";
        }
        scratchCardData.why_buy_sale_acceptance = str5;
        ScratchCardExtraInfo extraInfo12 = scratchCard.getExtraInfo();
        if (extraInfo12 != null && (str7 = extraInfo12.why_buy_sale_acceptance_img_url) != null) {
            str8 = str7;
        }
        scratchCardData.why_buy_sale_acceptance_img_url = str8;
        ScratchCardExtraInfo extraInfo13 = scratchCard.getExtraInfo();
        String str9 = extraInfo13 != null ? extraInfo13.bg_color_code : null;
        if (str9 == null || StringsKt.isBlank(str9)) {
            str6 = "#00B8F5";
        } else {
            ScratchCardExtraInfo extraInfo14 = scratchCard.getExtraInfo();
            str6 = extraInfo14 != null ? extraInfo14.bg_color_code : null;
        }
        scratchCardData.bg_color_code = str6;
        UnscratchedProperties unscratchedProperties = scratchCard.getUnscratchedProperties();
        if (unscratchedProperties == null || (strAkPTh9t = unscratchedProperties.getBgSkinImgUrl()) == null) {
            CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
            String id2 = scratchCard.getId();
            scratchCardImagesList = this.scratchCardImagesList;
            if (scratchCardImagesList == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scratchCardImagesList");
            } else {
                scratchCardImagesList2 = scratchCardImagesList;
            }
            strAkPTh9t = companion.akPTh9t(id2, scratchCardImagesList2);
        } else {
            if (TextUtils.isEmpty(strAkPTh9t)) {
                strAkPTh9t = null;
            }
            if (strAkPTh9t == null) {
                CommonMethods.Companion companion2 = CommonMethods.eszJ2B0a;
                String id3 = scratchCard.getId();
                scratchCardImagesList = this.scratchCardImagesList;
                if (scratchCardImagesList == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("scratchCardImagesList");
                } else {
                    scratchCardImagesList2 = scratchCardImagesList;
                }
                strAkPTh9t = companion2.akPTh9t(id3, scratchCardImagesList2);
            }
        }
        scratchCardData.scratch_card_image = strAkPTh9t;
        return scratchCardData;
    }

    public final void lAA5v0F() {
        this.adsSuccessCallback = new AfGFIA();
        this.adsApiTriggered = new AfGFIA();
        this.adsFailureCallback = new AfGFIA();
        this._scratchCardSingle = new AfGFIA();
        this.promoMergeCardSuccessCallback = new AfGFIA();
        this.promoMergeFailureCallback = new AfGFIA();
    }

    /* JADX INFO: renamed from: lJEvO, reason: from getter */
    public final AfGFIA getAdsApiTriggered() {
        return this.adsApiTriggered;
    }

    public final void lLajV96G() {
        this.sfExitItem = null;
        this.sfSelectedItem = null;
        this.sfSelectedTag = 0;
    }

    public final ScratchCardData lRish(U080F gratification) {
        String earnedText;
        String redemptionTypeIcon;
        String upperCase;
        String redemptionType;
        String redemptionType2;
        String frontendRedemptionType;
        ScratchCardData scratchCardData = new ScratchCardData();
        scratchCardData.state = Zp.RFQ3AA8.GU39Hcg.eszJ2B0a.aXYSYCVY();
        scratchCardData.isScratchCard = false;
        scratchCardData.isAssured = true;
        scratchCardData.luckyDraw = Boolean.FALSE;
        scratchCardData.isPostTransactionFlow = true;
        String str = "";
        if (gratification == null || (earnedText = gratification.getEarnedText()) == null) {
            earnedText = "";
        }
        scratchCardData.dealValue = earnedText;
        if (gratification != null && (frontendRedemptionType = gratification.getFrontendRedemptionType()) != null) {
            str = frontendRedemptionType;
        }
        scratchCardData.dealBrand = str;
        if (gratification == null || (redemptionTypeIcon = gratification.getRedemptionTypeIcon()) == null) {
            redemptionTypeIcon = "test";
        }
        scratchCardData.mThumbnail = redemptionTypeIcon;
        String upperCase2 = null;
        if (gratification == null || (redemptionType2 = gratification.getRedemptionType()) == null) {
            upperCase = null;
        } else {
            upperCase = redemptionType2.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        }
        scratchCardData.originalRedeemptionType = upperCase;
        if (gratification != null && (redemptionType = gratification.getRedemptionType()) != null) {
            upperCase2 = redemptionType.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
        }
        scratchCardData.redemptionType = upperCase2;
        return scratchCardData;
    }

    public final int lfkSI(String scratchCardId) {
        Intrinsics.checkNotNullParameter(scratchCardId, "scratchCardId");
        ArrayList arrayList = this.mScratchCardListData;
        if (arrayList != null) {
            int i10 = 0;
            for (Object obj : arrayList) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                if (Intrinsics.areEqual(((ScratchCardData) obj).scratchCardId, scratchCardId)) {
                    return i10;
                }
                i10 = i11;
            }
        }
        return 0;
    }

    public final String m8rcW6(int min, int max) {
        return String.valueOf(new SecureRandom().nextInt((max - min) + 1) + min);
    }

    public final ArrayList m9CVKvQy(Lx1jI stageObject) {
        String redemptionType;
        String redemptionType2;
        String redemptionType3;
        String redemptionType4;
        String redemptionType5;
        String redemptionType6;
        String redemptionType7;
        String bonusAmount;
        ArrayList<U080F> gratification = stageObject.getGratification();
        ArrayList arrayList = new ArrayList();
        Iterator<U080F> it2 = gratification.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            U080F next = it2.next();
            if (next.getScratchCardInfo() == null && ((redemptionType = next.getRedemptionType()) == null || redemptionType.equals("collectible") || next.getGameGratification() != null || (bonusAmount = next.getBonusAmount()) == null || !bonusAmount.equals("0"))) {
                String redemptionType8 = next.getRedemptionType();
                if ((redemptionType8 == null || !redemptionType8.equals(Zp.RFQ3AA8.W7Cnq5.eszJ2B0a.eszJ2B0a())) && (((redemptionType2 = next.getRedemptionType()) == null || !redemptionType2.equals(Zp.RFQ3AA8.W7Cnq5.eszJ2B0a.zDWsfFRp())) && (((redemptionType3 = next.getRedemptionType()) == null || !redemptionType3.equals("coins")) && (((redemptionType4 = next.getRedemptionType()) == null || !redemptionType4.equals(Zp.RFQ3AA8.W7Cnq5.eszJ2B0a.osx7Pl0E())) && (((redemptionType5 = next.getRedemptionType()) == null || !redemptionType5.equals("gvcashback")) && (((redemptionType6 = next.getRedemptionType()) == null || !redemptionType6.equals(Zp.RFQ3AA8.W7Cnq5.eszJ2B0a.ivfTYNl())) && ((redemptionType7 = next.getRedemptionType()) == null || !redemptionType7.equals("pgcashback")))))))) {
                    String redemptionType9 = next.getRedemptionType();
                    if (redemptionType9 == null || !redemptionType9.equals(Zp.RFQ3AA8.W7Cnq5.eszJ2B0a.aXYSYCVY())) {
                        String redemptionType10 = next.getRedemptionType();
                        if (redemptionType10 == null || !redemptionType10.equals(Zp.RFQ3AA8.W7Cnq5.eszJ2B0a.eLbhX59K())) {
                            String redemptionType11 = next.getRedemptionType();
                            if (redemptionType11 != null && redemptionType11.equals("collectible")) {
                                arrayList.add(lRish(next));
                            }
                        } else {
                            Intrinsics.checkNotNull(next);
                            arrayList.add(aaT6EaG(next));
                        }
                    } else {
                        Intrinsics.checkNotNull(next);
                        arrayList.add(jU0WYe(next));
                    }
                } else {
                    Intrinsics.checkNotNull(next);
                    arrayList.add(kHUok5hr(next));
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0061  */
    public final void mHsPVeZ1(Item item, int remainingCashback, int remainingCoins, int unscratchedCardCount, ArrayList dealBrandValues) {
        int i10;
        int i11;
        String itemSubtitle;
        int i12 = this.sfSelectedTag;
        if (i12 == 1 || i12 == 3 || i12 == 5 || i12 == 7) {
            i10 = remainingCashback;
            if (i10 >= this.sfExitCBThreshold) {
                i11 = remainingCoins;
            }
            itemSubtitle = item.getItemSubtitle();
            if (itemSubtitle == null) {
                itemSubtitle = "";
            }
            this.sfExitBsSubtitle = sisiEl(itemSubtitle, String.valueOf(unscratchedCardCount), String.valueOf(i11), String.valueOf(i10), CollectionsKt.joinToString$default(dealBrandValues, ", ", null, null, 0, null, null, 62, null));
        }
        i10 = remainingCashback;
        if (i12 == 2 || i12 == 6) {
            i11 = remainingCoins;
            if (i11 < this.sfExitCBPThreshold) {
            }
            itemSubtitle = item.getItemSubtitle();
            if (itemSubtitle == null) {
                itemSubtitle = "";
            }
            this.sfExitBsSubtitle = sisiEl(itemSubtitle, String.valueOf(unscratchedCardCount), String.valueOf(i11), String.valueOf(i10), CollectionsKt.joinToString$default(dealBrandValues, ", ", null, null, 0, null, null, 62, null));
        }
        i11 = remainingCoins;
        if (i12 != 4) {
            String str = item.getmName();
            if (str == null) {
                str = "";
            }
            this.sfExitBsSubtitle = sisiEl(str, String.valueOf(unscratchedCardCount), String.valueOf(i11), String.valueOf(i10), CollectionsKt.joinToString$default(dealBrandValues, ", ", null, null, 0, null, null, 62, null));
            return;
        }
        itemSubtitle = item.getItemSubtitle();
        if (itemSubtitle == null) {
            itemSubtitle = "";
        }
        this.sfExitBsSubtitle = sisiEl(itemSubtitle, String.valueOf(unscratchedCardCount), String.valueOf(i11), String.valueOf(i10), CollectionsKt.joinToString$default(dealBrandValues, ", ", null, null, 0, null, null, 62, null));
    }

    public final void mVdmkF() {
        int iEgsKh;
        int i10;
        int iEgsKh2;
        List<Item> items;
        int i11;
        SFJsonObject propertiesMap;
        SFJsonObject propertiesMap2;
        SFJsonObject propertiesMap3;
        SFJsonObject propertiesMap4;
        ArrayList arrayList = new ArrayList(2);
        View view = this.sfExitItem;
        if (view != null && (propertiesMap3 = view.getPropertiesMap()) != null && propertiesMap3.containsKey((Object) "cashback_sum")) {
            View view2 = this.sfExitItem;
            this.sfExitCBThreshold = (view2 == null || (propertiesMap4 = view2.getPropertiesMap()) == null) ? 1 : propertiesMap4.getInt("cashback_sum");
        }
        View view3 = this.sfExitItem;
        if (view3 != null && (propertiesMap = view3.getPropertiesMap()) != null && propertiesMap.containsKey((Object) "coins_sum")) {
            View view4 = this.sfExitItem;
            this.sfExitCBPThreshold = (view4 == null || (propertiesMap2 = view4.getPropertiesMap()) == null) ? 1 : propertiesMap2.getInt("coins_sum");
        }
        ArrayList<ScratchCardData> arrayList2 = this.mScratchCardListData;
        if (arrayList2 != null) {
            iEgsKh = 0;
            i10 = 0;
            iEgsKh2 = 0;
            for (ScratchCardData scratchCardData : arrayList2) {
                if (!scratchCardData.isCardScratched && !scratchCardData.isLockedCard && !scratchCardData.isAssured && !"SPIN_THE_WHEEL".equals(scratchCardData.redemptionType)) {
                    i10++;
                    CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
                    String originalRedeemptionType = scratchCardData.originalRedeemptionType;
                    Intrinsics.checkNotNullExpressionValue(originalRedeemptionType, "originalRedeemptionType");
                    if (companion.rCZ0V(originalRedeemptionType)) {
                        if (StringsKt.equals("COINS", scratchCardData.originalRedeemptionType, true)) {
                            iEgsKh2 += CommonUtility.eszJ2B0a.egsKh(scratchCardData.mCashBackAmount, 0);
                            this.sfSelectedTag |= 2;
                        } else {
                            iEgsKh += CommonUtility.eszJ2B0a.egsKh(scratchCardData.mCashBackAmount, 0);
                            this.sfSelectedTag |= 1;
                        }
                    } else if (StringsKt.equals(Zp.RFQ3AA8.N1vNRFSd.eszJ2B0a.ivfTYNl(), scratchCardData.originalRedeemptionType, true)) {
                        if (arrayList.size() < 2) {
                            String str = scratchCardData.dealBrand;
                            if (str == null) {
                                str = "";
                            }
                            if (!arrayList.contains(str)) {
                                String str2 = scratchCardData.dealBrand;
                                arrayList.add(str2 != null ? str2 : "");
                            }
                        }
                        this.sfSelectedTag |= 4;
                    }
                }
            }
        } else {
            iEgsKh = 0;
            i10 = 0;
            iEgsKh2 = 0;
        }
        this.exitUnscratchedScCount = i10;
        int i12 = this.sfExitCBThreshold;
        int i13 = iEgsKh - (i12 > 0 ? iEgsKh % i12 : 0);
        int i14 = this.sfExitCBPThreshold;
        int i15 = iEgsKh2 - (i14 > 0 ? iEgsKh2 % i14 : 0);
        View view5 = this.sfExitItem;
        if (view5 != null && (items = view5.getItems()) != null) {
            for (Item item : items) {
                if (Intrinsics.areEqual(String.valueOf(this.sfSelectedTag), item.getTag())) {
                    Intrinsics.checkNotNull(item);
                    i11 = i10;
                    iu8f9oI(item, i13, i15, i11, arrayList);
                    mHsPVeZ1(item, i13, i15, i11, arrayList);
                    this.sfSelectedItem = item;
                } else {
                    i11 = i10;
                }
                i10 = i11;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b4  */
    public final ScratchCardData mam7B(ScratchCard scratchCard) {
        String winningText;
        String flipText;
        ScratchCardImagesList scratchCardImagesList;
        String strAkPTh9t;
        String flipText2;
        RedemptionMetaData redemptionMetaData;
        RedemptionMetaData redemptionMetaData2;
        String scratchCardStatus;
        ScratchCardData scratchCardData = new ScratchCardData();
        scratchCardData.isBetterLuck = true;
        scratchCardData.isScratchCard = (scratchCard == null || (scratchCardStatus = scratchCard.getScratchCardStatus()) == null || !scratchCardStatus.equals(Zp.RFQ3AA8.HicDZW.eszJ2B0a.oZ7qYn())) ? false : true;
        ScratchCardImagesList scratchCardImagesList2 = null;
        scratchCardData.mThumbnail = (scratchCard == null || (redemptionMetaData2 = scratchCard.getRedemptionMetaData()) == null) ? null : redemptionMetaData2.getRedemptionIconUrl();
        scratchCardData.originalRedeemptionType = (scratchCard == null || (redemptionMetaData = scratchCard.getRedemptionMetaData()) == null) ? null : redemptionMetaData.getRedemptionType();
        String str = "";
        if (scratchCard == null || (winningText = scratchCard.getWinningText()) == null) {
            winningText = "";
        }
        scratchCardData.redemptionText = winningText;
        if (winningText.length() == 0) {
            if (scratchCard != null && (flipText2 = scratchCard.getFlipText()) != null) {
                str = flipText2;
            }
            scratchCardData.redemptionText = str;
        } else {
            String str2 = scratchCardData.redemptionText;
            if (scratchCard != null && (flipText = scratchCard.getFlipText()) != null) {
                str = flipText;
            }
            scratchCardData.redemptionText = str2 + "\n" + str;
        }
        scratchCardData.frontEndRedemptionType = scratchCard != null ? scratchCard.getFrontendRedemptionType() : null;
        UnscratchedProperties unscratchedProperties = scratchCard.getUnscratchedProperties();
        if (unscratchedProperties == null || (strAkPTh9t = unscratchedProperties.getBgSkinImgUrl()) == null) {
            CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
            String id2 = scratchCard.getId();
            scratchCardImagesList = this.scratchCardImagesList;
            if (scratchCardImagesList == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scratchCardImagesList");
            } else {
                scratchCardImagesList2 = scratchCardImagesList;
            }
            strAkPTh9t = companion.akPTh9t(id2, scratchCardImagesList2);
        } else {
            if (TextUtils.isEmpty(strAkPTh9t)) {
                strAkPTh9t = null;
            }
            if (strAkPTh9t == null) {
                CommonMethods.Companion companion2 = CommonMethods.eszJ2B0a;
                String id3 = scratchCard.getId();
                scratchCardImagesList = this.scratchCardImagesList;
                if (scratchCardImagesList == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("scratchCardImagesList");
                } else {
                    scratchCardImagesList2 = scratchCardImagesList;
                }
                strAkPTh9t = companion2.akPTh9t(id3, scratchCardImagesList2);
            }
        }
        scratchCardData.scratch_card_image = strAkPTh9t;
        Boolean dummyCard = scratchCard.getDummyCard();
        if (dummyCard == null) {
            dummyCard = Boolean.FALSE;
        }
        scratchCardData.isDummyCard = dummyCard;
        return scratchCardData;
    }

    /* JADX INFO: renamed from: mbqfW, reason: from getter */
    public final int getExitUnscratchedScCount() {
        return this.exitUnscratchedScCount;
    }

    public final String mnnFu() {
        MetaLayout metaLayout;
        String bgColor;
        View view = this.sfExitItem;
        return (view == null || (metaLayout = view.getmMetaLayout()) == null || (bgColor = metaLayout.getBgColor()) == null) ? "" : bgColor;
    }

    public final String mpAwBV(ScratchCard scratchCard) {
        ArrayList arrayList;
        ArrayList arrayList2 = this.mScratchCardList;
        if (arrayList2 == null || arrayList2.isEmpty() || (arrayList = this.mScratchCardList) == null) {
            return "";
        }
        int i10 = 0;
        for (Object obj : arrayList) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ScratchCard scratchCard2 = (ScratchCard) obj;
            String scratchCardStatus = scratchCard2.getScratchCardStatus();
            if (scratchCardStatus != null && scratchCardStatus.equals(Zp.RFQ3AA8.HicDZW.eszJ2B0a.dUI84()) && scratchCard2.getReferenceId().equals(scratchCard.getReferenceId())) {
                return String.valueOf(i10);
            }
            i10 = i11;
        }
        return "";
    }

    public final ScratchCardData mtvoSHYx(Context mContext, String cardSource, int min, int max) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(cardSource, "cardSource");
        ProtipData protipDataFIz14cTt = CommonUtility.eszJ2B0a.fIz14cTt(mContext);
        if (protipDataFIz14cTt == null) {
            return null;
        }
        ScratchCardData scratchCardData = new ScratchCardData();
        scratchCardData.isScratchCard = true;
        scratchCardData.originalRedeemptionType = "pro_tip";
        scratchCardData.redemptionType = "pro_tip";
        scratchCardData.mCashBackAmount = "1";
        scratchCardData.type = cardSource;
        scratchCardData.frontEndRedemptionType = "pro_tip";
        String iconUrl = protipDataFIz14cTt.getIconUrl();
        if (iconUrl == null) {
            iconUrl = "";
        }
        scratchCardData.mThumbnail = iconUrl;
        scratchCardData.scratchCardId = m8rcW6(min, max);
        String badge = protipDataFIz14cTt.getBadge();
        if (badge == null) {
            badge = "";
        }
        scratchCardData.dealBrand = badge;
        String title = protipDataFIz14cTt.getTitle();
        if (title == null) {
            title = "";
        }
        scratchCardData.dealValue = title;
        scratchCardData.addToMyVoucher = false;
        String ctaText = protipDataFIz14cTt.getCtaText();
        if (ctaText == null) {
            ctaText = "";
        }
        scratchCardData.redemptionCTA = ctaText;
        String ctaDeeplink = protipDataFIz14cTt.getCtaDeeplink();
        scratchCardData.redemptionCTADeeplink = ctaDeeplink != null ? ctaDeeplink : "";
        return scratchCardData;
    }

    /* JADX INFO: renamed from: nMgzJAb, reason: from getter */
    public final String getSfExitBsTitle() {
        return this.sfExitBsTitle;
    }

    /* JADX INFO: renamed from: nTsRtF9, reason: from getter */
    public final AfGFIA getAdsFailureCallback() {
        return this.adsFailureCallback;
    }

    public final ArrayList nuVNgEgU() {
        ArrayList arrayList = this.mScratchCardListData;
        return arrayList == null ? new ArrayList() : arrayList;
    }

    public final ZKBAd o8XBpFs() {
        return this._closeView;
    }

    public final void p5ixf7A(ScratchCard item, ScratchCardData it2) {
        String type;
        Boolean showExpiryTimer;
        String str;
        String lockedLuckyWithoutMegaReward;
        String lockedLuckyMegaReward;
        UnscratchedProperties unscratchedProperties;
        Boolean showExpiryTimer2;
        String cardHeadline = item.getCardHeadline();
        ScratchCardImagesList scratchCardImagesList = null;
        if (cardHeadline == null) {
            cardHeadline = null;
        }
        it2.cardHeadline = cardHeadline;
        Boolean luckyDraw = item.getLuckyDraw();
        if (luckyDraw == null) {
            luckyDraw = Boolean.FALSE;
        }
        it2.luckyDraw = luckyDraw;
        String redemptionMaxAmount = item.getRedemptionMaxAmount();
        if (redemptionMaxAmount == null) {
            redemptionMaxAmount = null;
        }
        it2.redemptionMaxAmount = redemptionMaxAmount;
        it2.scratchCardId = item.getId();
        it2.expireAt = item.getExpireAt();
        SourceMetaData sourceMetaData = item.getSourceMetaData();
        if (sourceMetaData == null || (type = sourceMetaData.getType()) == null) {
            type = "";
        }
        it2.type = type;
        it2.unscratchedProperties = item.getUnscratchedProperties();
        String referenceId = item.getReferenceId();
        it2.gratification_id = referenceId != null ? referenceId : "";
        ScratchCardImagesList scratchCardImagesList2 = this.scratchCardImagesList;
        if (scratchCardImagesList2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scratchCardImagesList");
            scratchCardImagesList2 = null;
        }
        boolean z10 = false;
        if (scratchCardImagesList2.isPPSFlow()) {
            it2.showExpiryTimer = (it2.luckyDraw.booleanValue() || (unscratchedProperties = item.getUnscratchedProperties()) == null || (showExpiryTimer2 = unscratchedProperties.getShowExpiryTimer()) == null) ? false : showExpiryTimer2.booleanValue();
        } else {
            UnscratchedProperties unscratchedProperties2 = item.getUnscratchedProperties();
            it2.showExpiryTimer = (unscratchedProperties2 == null || (showExpiryTimer = unscratchedProperties2.getShowExpiryTimer()) == null) ? false : showExpiryTimer.booleanValue();
        }
        if (it2.luckyDraw.booleanValue()) {
            String scratchCardStatus = item.getScratchCardStatus();
            if (scratchCardStatus != null && scratchCardStatus.equals(Zp.RFQ3AA8.HicDZW.eszJ2B0a.oZ7qYn())) {
                z10 = true;
            }
            ScratchCardImagesList scratchCardImagesList3 = this.scratchCardImagesList;
            if (scratchCardImagesList3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scratchCardImagesList");
                scratchCardImagesList3 = null;
            }
            if (!scratchCardImagesList3.isPPSFlow()) {
                UnscratchedProperties unscratchedProperties3 = it2.unscratchedProperties;
                if (unscratchedProperties3 == null || (str = unscratchedProperties3.rewardImageUrl) == null) {
                    String bgLockedSkinImgUrl = z10 ? null : null;
                    if (bgLockedSkinImgUrl == null) {
                        ScratchCardImagesList scratchCardImagesList4 = this.scratchCardImagesList;
                        if (scratchCardImagesList4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("scratchCardImagesList");
                        } else {
                            scratchCardImagesList = scratchCardImagesList4;
                        }
                        bgLockedSkinImgUrl = scratchCardImagesList.getLuckyDrawCard();
                    }
                    it2.scratch_card_image = bgLockedSkinImgUrl;
                    return;
                }
                if (str.length() == 0) {
                    String bgLockedSkinImgUrl2 = z10 ? null : null;
                    if (bgLockedSkinImgUrl2 == null) {
                        ScratchCardImagesList scratchCardImagesList5 = this.scratchCardImagesList;
                        if (scratchCardImagesList5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("scratchCardImagesList");
                        } else {
                            scratchCardImagesList = scratchCardImagesList5;
                        }
                        bgLockedSkinImgUrl2 = scratchCardImagesList.getLuckyDrawCard();
                    }
                    it2.scratch_card_image = bgLockedSkinImgUrl2;
                    return;
                }
                String bgLockedSkinImgUrl3 = z10 ? null : null;
                if (bgLockedSkinImgUrl3 == null) {
                    ScratchCardImagesList scratchCardImagesList6 = this.scratchCardImagesList;
                    if (scratchCardImagesList6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("scratchCardImagesList");
                    } else {
                        scratchCardImagesList = scratchCardImagesList6;
                    }
                    bgLockedSkinImgUrl3 = scratchCardImagesList.getLuckyDrawTop();
                }
                it2.scratch_card_image = bgLockedSkinImgUrl3;
                return;
            }
            UnscratchedProperties unscratchedProperties4 = it2.unscratchedProperties;
            String str2 = unscratchedProperties4 != null ? unscratchedProperties4.rewardImageUrl : null;
            if (str2 == null || str2.length() == 0) {
                UnscratchedProperties unscratchedProperties5 = it2.unscratchedProperties;
                String str3 = unscratchedProperties5 != null ? unscratchedProperties5.rewardInfo : null;
                if (str3 == null || str3.length() == 0) {
                    ScratchCardImagesList scratchCardImagesList7 = this.scratchCardImagesList;
                    if (z10) {
                        if (scratchCardImagesList7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("scratchCardImagesList");
                        } else {
                            scratchCardImagesList = scratchCardImagesList7;
                        }
                        lockedLuckyWithoutMegaReward = scratchCardImagesList.getUnScratchLuckyWithoutMegaReward();
                    } else {
                        if (scratchCardImagesList7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("scratchCardImagesList");
                        } else {
                            scratchCardImagesList = scratchCardImagesList7;
                        }
                        lockedLuckyWithoutMegaReward = scratchCardImagesList.getLockedLuckyWithoutMegaReward();
                    }
                    it2.scratch_card_image = lockedLuckyWithoutMegaReward;
                    return;
                }
            }
            ScratchCardImagesList scratchCardImagesList8 = this.scratchCardImagesList;
            if (z10) {
                if (scratchCardImagesList8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("scratchCardImagesList");
                } else {
                    scratchCardImagesList = scratchCardImagesList8;
                }
                lockedLuckyMegaReward = scratchCardImagesList.getUnScratchLuckyMegaReward();
            } else {
                if (scratchCardImagesList8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("scratchCardImagesList");
                } else {
                    scratchCardImagesList = scratchCardImagesList8;
                }
                lockedLuckyMegaReward = scratchCardImagesList.getLockedLuckyMegaReward();
            }
            it2.scratch_card_image = lockedLuckyMegaReward;
        }
    }

    public final void p9kPGd(final int position, ScratchCardData item) {
        Intrinsics.checkNotNullParameter(item, "item");
        ywA25jds().eLbhX59K(item).observeForever(new LNd998w(new Function1() { // from class: Ip.RFQ3AA8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ScratchCardViewModel.mVyDwN(position, this, (net.one97.paytm.vipcashback.helper.XbU7b) obj);
            }
        }));
    }

    /* JADX INFO: renamed from: pOWyalWZ, reason: from getter */
    public final AfGFIA getShowNetworkError() {
        return this.showNetworkError;
    }

    public final void pYrsb(String scratchCardId) {
        if (scratchCardId == null || scratchCardId.length() == 0) {
            return;
        }
        this.recentScratchedCardListIds.put(scratchCardId, Boolean.TRUE);
    }

    public final void qIyFhFZs(final ScratchCardFluxModel scratchCardFluxModel) {
        Intrinsics.checkNotNullParameter(scratchCardFluxModel, "scratchCardFluxModel");
        ArrayList arrayList = this.mScratchCardList;
        if (arrayList != null) {
            final Function1 function1 = new Function1() { // from class: Ip.LNd998w
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(ScratchCardViewModel.bxY7oY(scratchCardFluxModel, (ScratchCard) obj));
                }
            };
            arrayList.removeIf(new Predicate() { // from class: Ip.N1vNRFSd
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return ScratchCardViewModel.vvJ24K(function1, obj);
                }
            });
        }
        ArrayList arrayList2 = this.mScratchCardListData;
        if (arrayList2 != null) {
            final Function1 function2 = new Function1() { // from class: Ip.XbU7b
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(ScratchCardViewModel.eeLOeo0r(scratchCardFluxModel, (ScratchCardData) obj));
                }
            };
            arrayList2.removeIf(new Predicate() { // from class: Ip.W7Cnq5
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return ScratchCardViewModel.cC1u7(function2, obj);
                }
            });
        }
    }

    public final ZKBAd rFPiQv6() {
        return this._scratchCard;
    }

    public final void rGuJugJ(ScratchCardData scratchCardData) {
        Intrinsics.checkNotNullParameter(scratchCardData, "scratchCardData");
        net.one97.paytm.v2.repo.N1vNRFSd n1vNRFSdYwA25jds = ywA25jds();
        String str = scratchCardData.type;
        if (str == null) {
            str = "";
        }
        String strXh7Miikf = xh7Miikf(scratchCardData);
        if (strXh7Miikf == null) {
            strXh7Miikf = "";
        }
        String str2 = scratchCardData.gratification_id;
        n1vNRFSdYwA25jds.zDWsfFRp(str, strXh7Miikf, str2 != null ? str2 : "").observeForever(new MY3jR(scratchCardData, this));
    }

    /* JADX INFO: renamed from: rJZoEBN, reason: from getter */
    public final AfGFIA getAdsSuccessCallback() {
        return this.adsSuccessCallback;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:45:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c2  */
    public final ScratchCardData rJf1uA1G(ScratchCard scratchCard) {
        ScratchCardImagesList scratchCardImagesList;
        String lockedCard;
        String redemptionType;
        String redemptionType2;
        String redemptionType3;
        Intrinsics.checkNotNullParameter(scratchCard, "scratchCard");
        String displayType = scratchCard.getDisplayType();
        ScratchCardImagesList scratchCardImagesList2 = null;
        if (displayType != null && !StringsKt.equals(displayType, Zp.RFQ3AA8.LNd998w.eszJ2B0a.eszJ2B0a(), true)) {
            return null;
        }
        String scratchCardStatus = scratchCard.getScratchCardStatus();
        String str = "";
        if (scratchCardStatus != null && scratchCardStatus.equals(Zp.RFQ3AA8.HicDZW.eszJ2B0a.dUI84())) {
            ScratchCardData scratchCardData = new ScratchCardData();
            scratchCardData.isCustomType = true;
            scratchCardData.scratch_card_image = scratchCard.getBackgroundImage();
            RedemptionMetaData redemptionMetaData = scratchCard.getRedemptionMetaData();
            if (redemptionMetaData == null || (redemptionType2 = redemptionMetaData.getRedemptionType()) == null) {
                redemptionType2 = "";
            }
            scratchCardData.originalRedeemptionType = redemptionType2;
            RedemptionMetaData redemptionMetaData2 = scratchCard.getRedemptionMetaData();
            if (redemptionMetaData2 != null && (redemptionType3 = redemptionMetaData2.getRedemptionType()) != null) {
                str = redemptionType3;
            }
            scratchCardData.redemptionType = str;
            scratchCardData.refrenceId = scratchCard.getReferenceId();
            scratchCardData.bannerId = scratchCard.getId();
            scratchCardData.position = mpAwBV(scratchCard);
            scratchCardData.redemptionCTADeeplink = scratchCard.getRedemptionCtaDeeplink();
            return scratchCardData;
        }
        String scratchCardStatus2 = scratchCard.getScratchCardStatus();
        if (scratchCardStatus2 == null || !scratchCardStatus2.equals(Zp.RFQ3AA8.HicDZW.eszJ2B0a.zDWsfFRp())) {
            String redemptionType4 = scratchCard.getRedemptionType();
            if (redemptionType4 != null) {
                if (!"COLLECTIBLE".equals(redemptionType4) && !"SUPERCASH_GAME".equals(redemptionType4)) {
                    RedemptionMetaData redemptionMetaData3 = scratchCard.getRedemptionMetaData();
                    if (net.one97.paytm.referral.utility.RFQ3AA8.eszJ2B0a(redemptionMetaData3 != null ? redemptionMetaData3.getAmount() : null).equals("0")) {
                        return mam7B(scratchCard);
                    }
                }
                Zp.RFQ3AA8.N1vNRFSd.MY3jR mY3jR = Zp.RFQ3AA8.N1vNRFSd.eszJ2B0a;
                if (mY3jR.zDWsfFRp().equals(redemptionType4)) {
                    return dQccS3(scratchCard);
                }
                if (mY3jR.ivfTYNl().equals(redemptionType4) || mY3jR.eLbhX59K().equals(redemptionType4) || mY3jR.aXYSYCVY().equals(redemptionType4)) {
                    return hOufK(scratchCard);
                }
                if ("MGV".equals(redemptionType4)) {
                    return l7N8t(scratchCard);
                }
                if ("SUPERCASH_GAME".equals(redemptionType4)) {
                    return dalcauvV(scratchCard);
                }
                if (CommonMethods.eszJ2B0a.rCZ0V(redemptionType4)) {
                    return zY0gbzI(scratchCard);
                }
                if ("COLLECTIBLE".equals(redemptionType4)) {
                    return vtWRdB6(scratchCard);
                }
            }
            return null;
        }
        ScratchCardData scratchCardData2 = new ScratchCardData();
        scratchCardData2.isLockedCard = true;
        scratchCardData2.description = scratchCard.getUnlockText();
        RedemptionMetaData redemptionMetaData4 = scratchCard.getRedemptionMetaData();
        if (redemptionMetaData4 != null && (redemptionType = redemptionMetaData4.getRedemptionType()) != null) {
            str = redemptionType;
        }
        scratchCardData2.originalRedeemptionType = str;
        UnscratchedProperties unscratchedProperties = scratchCard.getUnscratchedProperties();
        if (unscratchedProperties == null || (lockedCard = unscratchedProperties.getBgLockedSkinImgUrl()) == null) {
            scratchCardImagesList = this.scratchCardImagesList;
            if (scratchCardImagesList == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scratchCardImagesList");
            } else {
                scratchCardImagesList2 = scratchCardImagesList;
            }
            lockedCard = scratchCardImagesList2.getLockedCard();
        } else {
            if (TextUtils.isEmpty(lockedCard)) {
                lockedCard = null;
            }
            if (lockedCard == null) {
                scratchCardImagesList = this.scratchCardImagesList;
                if (scratchCardImagesList == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("scratchCardImagesList");
                } else {
                    scratchCardImagesList2 = scratchCardImagesList;
                }
                lockedCard = scratchCardImagesList2.getLockedCard();
            }
        }
        scratchCardData2.scratch_card_image = lockedCard;
        scratchCardData2.unlocksAtTime = scratchCard.getUnlocksAt();
        return scratchCardData2;
    }

    public final ArrayList rOicYIrx(CashBackTxnOrderStatus response) {
        String upperCase;
        String upperCase2;
        Intrinsics.checkNotNullParameter(response, "response");
        Data data = response.getData();
        ArrayList<GratificationDataModel> gratificationDataModel = data != null ? data.getGratificationDataModel() : null;
        ArrayList arrayList = new ArrayList();
        if (response.getStatus() == 1) {
            ArrayList<SFMiYa> errors = response.getErrors();
            if ((errors != null ? errors.size() : 0) == 0 && gratificationDataModel != null && gratificationDataModel.size() > 0) {
                ScratchCardImagesList scratchCardImagesListOFBLnx7 = CommonMethods.eszJ2B0a.oFBLnx7();
                Iterator<GratificationDataModel> it2 = gratificationDataModel.iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                while (it2.hasNext()) {
                    GratificationDataModel next = it2.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    GratificationDataModel gratificationDataModel2 = next;
                    ScratchCardData scratchCardData = new ScratchCardData();
                    scratchCardData.isScratchCard = true;
                    scratchCardData.type = gratificationDataModel2.getType();
                    String redemptionType = gratificationDataModel2.getRedemptionType();
                    if (redemptionType != null) {
                        upperCase = redemptionType.toUpperCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                    } else {
                        upperCase = null;
                    }
                    scratchCardData.originalRedeemptionType = upperCase;
                    String redemptionType2 = gratificationDataModel2.getRedemptionType();
                    if (redemptionType2 != null) {
                        upperCase2 = redemptionType2.toUpperCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
                    } else {
                        upperCase2 = null;
                    }
                    scratchCardData.redemptionType = upperCase2;
                    scratchCardData.mCashBackAmount = net.one97.paytm.referral.utility.RFQ3AA8.eszJ2B0a(gratificationDataModel2.getBonusAmount());
                    String frontendRedemptionType = gratificationDataModel2.getFrontendRedemptionType();
                    if (frontendRedemptionType == null) {
                        frontendRedemptionType = "";
                    }
                    scratchCardData.frontEndRedemptionType = frontendRedemptionType;
                    String loyaltyTier = gratificationDataModel2.getLoyaltyTier();
                    if (loyaltyTier == null) {
                        loyaltyTier = "";
                    }
                    scratchCardData.loyaltyTier = loyaltyTier;
                    String redemptionIconUrl = gratificationDataModel2.getRedemptionIconUrl();
                    if (redemptionIconUrl == null) {
                        redemptionIconUrl = "";
                    }
                    scratchCardData.mThumbnail = redemptionIconUrl;
                    scratchCardData.scratch_card_image = CommonMethods.eszJ2B0a.akPTh9t(scratchCardData.scratchCardId, scratchCardImagesListOFBLnx7);
                    int iNextInt = new SecureRandom().nextInt(100000);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(iNextInt);
                    scratchCardData.scratchCardId = sb2.toString();
                    String earnedForText = gratificationDataModel2.getEarnedForText();
                    if (earnedForText == null) {
                        earnedForText = "";
                    }
                    scratchCardData.earnedForText = earnedForText;
                    String redemptionType3 = gratificationDataModel2.getRedemptionType();
                    if (redemptionType3 == null) {
                        redemptionType3 = "";
                    }
                    String upperCase3 = redemptionType3.toUpperCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(upperCase3, "toUpperCase(...)");
                    if ("SUPERCASH_GAME".equals(upperCase3) && gratificationDataModel2.getScratchCardData() == null) {
                        String sgOfferTitle = gratificationDataModel2.getSgOfferTitle();
                        if (sgOfferTitle == null) {
                            sgOfferTitle = "";
                        }
                        scratchCardData.dealValue = sgOfferTitle;
                        String frontendRedemptionType2 = gratificationDataModel2.getFrontendRedemptionType();
                        if (frontendRedemptionType2 == null) {
                            frontendRedemptionType2 = "";
                        }
                        scratchCardData.dealBrand = frontendRedemptionType2;
                        scratchCardData.dealsBgImageUrl = gratificationDataModel2.getSgBackgroundImageUrl();
                        String redemptionIconUrl2 = gratificationDataModel2.getRedemptionIconUrl();
                        scratchCardData.mThumbnail = redemptionIconUrl2 != null ? redemptionIconUrl2 : "";
                        scratchCardData.redemptionCTA = gratificationDataModel2.getSgCTAText();
                        scratchCardData.redemptionCTADeeplink = gratificationDataModel2.getSgCTADeeplink();
                        arrayList.add(scratchCardData);
                    } else if (Zp.RFQ3AA8.N1vNRFSd.eszJ2B0a.ivfTYNl().equals(upperCase3) && gratificationDataModel2.getScratchCardData() == null) {
                        scratchCardData.dealValue = gratificationDataModel2.getFrontendRedemptionType();
                        String dealValue = gratificationDataModel2.getDealValue();
                        if (dealValue == null) {
                            dealValue = "";
                        }
                        scratchCardData.dealValue = dealValue;
                        String dealBrand = gratificationDataModel2.getDealBrand();
                        if (dealBrand == null) {
                            dealBrand = "";
                        }
                        scratchCardData.dealBrand = dealBrand;
                        scratchCardData.dealId = gratificationDataModel2.getDealId();
                        scratchCardData.dealsBgImageUrl = gratificationDataModel2.getBgImageUrl();
                        String clientId = gratificationDataModel2.getClientId();
                        if (clientId == null) {
                            clientId = "";
                        }
                        scratchCardData.clientId = clientId;
                        String clientReferenceId = gratificationDataModel2.getClientReferenceId();
                        if (clientReferenceId == null) {
                            clientReferenceId = "";
                        }
                        scratchCardData.clientReferenceId = clientReferenceId;
                        String validityText = gratificationDataModel2.getValidityText();
                        if (validityText == null) {
                            validityText = "";
                        }
                        scratchCardData.validUpto = validityText;
                        String referenceId = gratificationDataModel2.getReferenceId();
                        if (referenceId == null) {
                            referenceId = "";
                        }
                        scratchCardData.gratification_id = referenceId;
                        scratchCardData.addToMyVoucher = false;
                        String brandDesc = gratificationDataModel2.getBrandDesc();
                        if (brandDesc == null) {
                            brandDesc = "";
                        }
                        scratchCardData.voucher_brand_description = brandDesc;
                        String brandDescImg = gratificationDataModel2.getBrandDescImg();
                        if (brandDescImg == null) {
                            brandDescImg = "";
                        }
                        scratchCardData.voucher_brand_description_img_url = brandDescImg;
                        String wbMinOrderAmount = gratificationDataModel2.getWbMinOrderAmount();
                        if (wbMinOrderAmount == null) {
                            wbMinOrderAmount = "";
                        }
                        scratchCardData.why_buy_redemption_min_order_amount = wbMinOrderAmount;
                        String wbMinOrderAmountImg = gratificationDataModel2.getWbMinOrderAmountImg();
                        if (wbMinOrderAmountImg == null) {
                            wbMinOrderAmountImg = "";
                        }
                        scratchCardData.why_buy_redemption_min_order_amount_img_url = wbMinOrderAmountImg;
                        String wbSaleAcceptance = gratificationDataModel2.getWbSaleAcceptance();
                        if (wbSaleAcceptance == null) {
                            wbSaleAcceptance = "";
                        }
                        scratchCardData.why_buy_sale_acceptance = wbSaleAcceptance;
                        String wbSaleAcceptanceImg = gratificationDataModel2.getWbSaleAcceptanceImg();
                        if (wbSaleAcceptanceImg == null) {
                            wbSaleAcceptanceImg = "";
                        }
                        scratchCardData.why_buy_sale_acceptance_img_url = wbSaleAcceptanceImg;
                        String wbApplicability = gratificationDataModel2.getWbApplicability();
                        if (wbApplicability == null) {
                            wbApplicability = "";
                        }
                        scratchCardData.why_buy_applicability = wbApplicability;
                        String wbApplicabilityImg = gratificationDataModel2.getWbApplicabilityImg();
                        if (wbApplicabilityImg == null) {
                            wbApplicabilityImg = "";
                        }
                        scratchCardData.why_buy_applicability_img_url = wbApplicabilityImg;
                        String wbUsageCondition = gratificationDataModel2.getWbUsageCondition();
                        if (wbUsageCondition == null) {
                            wbUsageCondition = "";
                        }
                        scratchCardData.why_buy_usagecondition = wbUsageCondition;
                        String wbUsageConditionImg = gratificationDataModel2.getWbUsageConditionImg();
                        scratchCardData.why_buy_usagecondition_img_url = wbUsageConditionImg != null ? wbUsageConditionImg : "";
                        scratchCardData.bg_color_code = gratificationDataModel2.getBgColorCode();
                        arrayList.add(scratchCardData);
                    }
                }
            }
        }
        return arrayList;
    }

    public final ZKBAd rjEcYLh() {
        return this._showError;
    }

    /* JADX INFO: renamed from: roOlr, reason: from getter */
    public final SFDataObserver getSfDataObserver() {
        return this.sfDataObserver;
    }

    /* JADX INFO: renamed from: sgsBv, reason: from getter */
    public final AfGFIA getIsRefreshCallBack() {
        return this.isRefreshCallBack;
    }

    public final String sisiEl(String text, String unscratchedCardCount, String coins, String cashback, String dealValues) {
        return StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace(text, "${CB_SC_COUNT}", unscratchedCardCount, true), "${CB_BRAND}", dealValues, false, 4, (Object) null), "${CB_TOTAL}", cashback.toString(), false, 4, (Object) null), "${CB_POINT_TOTAL}", coins.toString(), false, 4, (Object) null);
    }

    public final void sjlceay(ScratchCardModel response, ScratchCardData item, int position) {
        ScratchCard data = response.getData();
        if (response.getStatus() == 1) {
            if ((data != null ? data.getScratchCardStatus() : null) != null) {
                String scratchCardStatus = data != null ? data.getScratchCardStatus() : null;
                Zp.RFQ3AA8.HicDZW.MY3jR mY3jR = Zp.RFQ3AA8.HicDZW.eszJ2B0a;
                if (Intrinsics.areEqual(scratchCardStatus, mY3jR.eszJ2B0a()) || Intrinsics.areEqual(scratchCardStatus, mY3jR.aXYSYCVY())) {
                    return;
                }
                if (Intrinsics.areEqual(scratchCardStatus, mY3jR.eLbhX59K())) {
                    ArrayList arrayList = this.mScratchCardList;
                    if (arrayList != null) {
                        arrayList.remove(data);
                        return;
                    }
                    return;
                }
                this.adsApiTriggered.postValue(new Pair(Integer.valueOf(position), item));
                CommonUtility.eszJ2B0a.pIeOLUO0(true);
                net.one97.paytm.vipcashback.kmp.gmvstreak.W7Cnq5.eszJ2B0a.aXYSYCVY(true);
                ziEMq(data);
                return;
            }
        }
        if (response.getErrors() == null || response.getErrors().size() <= 0) {
            return;
        }
        AfGFIA afGFIA = this._showError;
        CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
        SFMiYa sFMiYa = response.getErrors().get(0);
        Intrinsics.checkNotNullExpressionValue(sFMiYa, "get(...)");
        afGFIA.setValue(companion.cn2fu(sFMiYa));
    }

    public final void t6NhO2(final int position, final ScratchCardData item, String screenName) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        net.one97.paytm.v2.repo.N1vNRFSd n1vNRFSdYwA25jds = ywA25jds();
        String str = item.type;
        if (str == null) {
            str = "";
        }
        String str2 = item.gratification_id;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = item.originalRedeemptionType;
        n1vNRFSdYwA25jds.aXYSYCVY(str, str2, str3 != null ? str3 : "", screenName).observeForever(new LNd998w(new Function1() { // from class: Ip.AAnYcst
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ScratchCardViewModel.bbHLTg0(this.njNibPNp, item, position, (net.one97.paytm.vipcashback.helper.XbU7b) obj);
            }
        }));
    }

    /* JADX INFO: renamed from: uGNMI, reason: from getter */
    public final AfGFIA getCashbackWonHighlight() {
        return this.cashbackWonHighlight;
    }

    public final void uahdTd(String dealIdsList) {
        Intrinsics.checkNotNullParameter(dealIdsList, "dealIdsList");
        this.dealIdsList = dealIdsList;
    }

    public final void um2Aw(int position, String txnId, String txnSoruce, String type, String referenceId, String redemptionType) {
        Intrinsics.checkNotNullParameter(txnId, "txnId");
        Intrinsics.checkNotNullParameter(txnSoruce, "txnSoruce");
        ywA25jds().eszJ2B0a(txnId, txnSoruce, type, referenceId, redemptionType).observeForever(new RFQ3AA8(position, this));
    }

    public final void vOPeUOp(String cardID, int position, ScratchCardData item, String screenName) {
        ArrayList arrayList;
        String str;
        Intrinsics.checkNotNullParameter(cardID, "cardID");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        ArrayList arrayList2 = this.mScratchCardListData;
        if (arrayList2 != null) {
            arrayList = new ArrayList();
            for (Object obj : arrayList2) {
                String str2 = ((ScratchCardData) obj).scratchCardId;
                if (str2 != null ? str2.equals(cardID) : false) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        if ((arrayList == null || arrayList.isEmpty()) || (str = ((ScratchCardData) arrayList.get(0)).scratchCardId) == null) {
            return;
        }
        ywA25jds().ivfTYNl(str, screenName).observeForever(new N1vNRFSd(item, position));
    }

    public final boolean vX83xAS8() {
        return this.sfExitItem != null;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0094  */
    /* JADX WARN: Code duplicated, block: B:49:0x009e  */
    /* JADX WARN: Code duplicated, block: B:79:0x0108  */
    /* JADX WARN: Code duplicated, block: B:81:0x0116  */
    /* JADX WARN: Code duplicated, block: B:84:0x011d  */
    public final ScratchCardData vtWRdB6(ScratchCard scratchCardInfo) {
        String redemptionType;
        String groupId;
        String str;
        ScratchCardImagesList scratchCardImagesList;
        String strAkPTh9t;
        String logo;
        String redemptionIconUrl2;
        String str2;
        String bgImage;
        String bgSkinImgUrl;
        RedemptionMetaData redemptionMetaData;
        RedemptionMetaData redemptionMetaData2;
        RedemptionMetaData redemptionMetaData3;
        String scratchCardStatus;
        ScratchCardData scratchCardData = new ScratchCardData();
        boolean z10 = false;
        if (scratchCardInfo != null && (scratchCardStatus = scratchCardInfo.getScratchCardStatus()) != null && scratchCardStatus.equals(Zp.RFQ3AA8.HicDZW.eszJ2B0a.oZ7qYn())) {
            z10 = true;
        }
        scratchCardData.isScratchCard = z10;
        String str3 = "";
        if (scratchCardInfo == null || (redemptionMetaData3 = scratchCardInfo.getRedemptionMetaData()) == null || (redemptionType = redemptionMetaData3.getRedemptionType()) == null) {
            redemptionType = "";
        }
        scratchCardData.originalRedeemptionType = redemptionType;
        scratchCardData.redemptionType = "collectible";
        scratchCardData.frontEndRedemptionType = scratchCardInfo != null ? scratchCardInfo.getFrontendRedemptionType() : null;
        if (scratchCardInfo == null || (redemptionMetaData2 = scratchCardInfo.getRedemptionMetaData()) == null || (groupId = redemptionMetaData2.getGroupId()) == null) {
            groupId = "";
        }
        scratchCardData.groupId = groupId;
        scratchCardData.mThumbnail = (scratchCardInfo == null || (redemptionMetaData = scratchCardInfo.getRedemptionMetaData()) == null) ? null : redemptionMetaData.getRedemptionIconUrl();
        scratchCardData.deeplink = scratchCardInfo.getRedemptionMetaData().getDeeplink();
        ScratchCardExtraInfo extraInfo = scratchCardInfo.getExtraInfo();
        if (extraInfo == null || (str = extraInfo.descriptiveImageURL) == null) {
            str = "";
        }
        scratchCardData.descriptiveImageURL = str;
        scratchCardData.mWinningText = scratchCardInfo.getWinningText();
        UnscratchedProperties unscratchedProperties = scratchCardInfo.getUnscratchedProperties();
        if (unscratchedProperties == null || (strAkPTh9t = unscratchedProperties.getBgSkinImgUrl()) == null) {
            CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
            String id2 = scratchCardInfo.getId();
            scratchCardImagesList = this.scratchCardImagesList;
            if (scratchCardImagesList == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scratchCardImagesList");
                scratchCardImagesList = null;
            }
            strAkPTh9t = companion.akPTh9t(id2, scratchCardImagesList);
        } else {
            if (TextUtils.isEmpty(strAkPTh9t)) {
                strAkPTh9t = null;
            }
            if (strAkPTh9t == null) {
                CommonMethods.Companion companion2 = CommonMethods.eszJ2B0a;
                String id3 = scratchCardInfo.getId();
                scratchCardImagesList = this.scratchCardImagesList;
                if (scratchCardImagesList == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("scratchCardImagesList");
                    scratchCardImagesList = null;
                }
                strAkPTh9t = companion2.akPTh9t(id3, scratchCardImagesList);
            }
        }
        scratchCardData.scratch_card_image = strAkPTh9t;
        RedemptionMetaData redemptionMetaData4 = scratchCardInfo.getRedemptionMetaData();
        if (redemptionMetaData4 == null || (logo = redemptionMetaData4.getLogo()) == null) {
            logo = "";
        }
        scratchCardData.logo = logo;
        RedemptionMetaData redemptionMetaData5 = scratchCardInfo.getRedemptionMetaData();
        if (redemptionMetaData5 == null || (redemptionIconUrl2 = redemptionMetaData5.getRedemptionIconUrl2()) == null) {
            redemptionIconUrl2 = "";
        }
        scratchCardData.redemptionIconUrl2 = redemptionIconUrl2;
        scratchCardData.winningText2 = scratchCardInfo.getWinningText2();
        scratchCardData.winningSubText = scratchCardInfo.getWinningSubText();
        ScratchCardExtraInfo extraInfo2 = scratchCardInfo.getExtraInfo();
        if (extraInfo2 == null || (str2 = extraInfo2.descriptiveImageUrl2) == null) {
            str2 = "";
        }
        scratchCardData.descriptiveImageUrl2 = str2;
        CommonMethods.Companion companion3 = CommonMethods.eszJ2B0a;
        if (companion3.m7KrVcu().containsKey(scratchCardData.groupId)) {
            UnscratchedProperties unscratchedProperties2 = scratchCardInfo.getUnscratchedProperties();
            if (unscratchedProperties2 == null || (bgSkinImgUrl = unscratchedProperties2.getBgSkinImgUrl()) == null) {
                net.one97.paytm.v2.features.cashbacklanding.model.LNd998w lNd998w = (net.one97.paytm.v2.features.cashbacklanding.model.LNd998w) companion3.m7KrVcu().get(scratchCardData.groupId);
                bgImage = lNd998w != null ? lNd998w.getBgImage() : null;
                if (bgImage != null) {
                    str3 = bgImage;
                }
            } else {
                if (TextUtils.isEmpty(bgSkinImgUrl)) {
                    bgSkinImgUrl = null;
                }
                if (bgSkinImgUrl == null) {
                    net.one97.paytm.v2.features.cashbacklanding.model.LNd998w lNd998w2 = (net.one97.paytm.v2.features.cashbacklanding.model.LNd998w) companion3.m7KrVcu().get(scratchCardData.groupId);
                    if (lNd998w2 != null) {
                    }
                    if (bgImage != null) {
                        str3 = bgImage;
                    }
                } else {
                    str3 = bgSkinImgUrl;
                }
            }
            scratchCardData.scratch_card_image = str3;
        }
        gSaZIdj(scratchCardData, scratchCardInfo);
        return scratchCardData;
    }

    /* JADX INFO: renamed from: wbdsoq, reason: from getter */
    public final int getSfSelectedTag() {
        return this.sfSelectedTag;
    }

    public final boolean xaBTL6e(String scratchCardId) {
        if (scratchCardId == null || scratchCardId.length() == 0) {
            return false;
        }
        Object orDefault = this.recentScratchedCardListIds.getOrDefault(scratchCardId, Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(orDefault, "getOrDefault(...)");
        return ((Boolean) orDefault).booleanValue();
    }

    public final String xh7Miikf(ScratchCardData scratchCardData) {
        Intrinsics.checkNotNullParameter(scratchCardData, "scratchCardData");
        ScratchCardData scratchCardData2 = scratchCardData.childScratchCardDataItem;
        return (scratchCardData2 == null && scratchCardData.childItem == null) ? scratchCardData.originalRedeemptionType : scratchCardData2.originalRedeemptionType;
    }

    /* JADX INFO: renamed from: xtQACAHT, reason: from getter */
    public final AfGFIA getPromoMergeCardSuccessCallback() {
        return this.promoMergeCardSuccessCallback;
    }

    /* JADX INFO: renamed from: yFlnvGrD, reason: from getter */
    public final AfGFIA get_scratchingDoneEvent() {
        return this._scratchingDoneEvent;
    }

    public final void ytuWpJ(ArrayList scratchCardList) {
        Intrinsics.checkNotNullParameter(scratchCardList, "scratchCardList");
        ArrayList arrayList = new ArrayList();
        Iterator it2 = scratchCardList.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            Object next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            ScratchCard scratchCard = (ScratchCard) next;
            ScratchCardData scratchCardDataRJf1uA1G = rJf1uA1G(scratchCard);
            if (scratchCardDataRJf1uA1G != null) {
                p5ixf7A(scratchCard, scratchCardDataRJf1uA1G);
                arrayList.add(scratchCardDataRJf1uA1G);
            }
        }
        if (this.mScratchCardList == null) {
            this.mScratchCardList = scratchCardList;
        }
        ArrayList arrayList2 = this.mScratchCardListData;
        if (arrayList2 == null) {
            this.mScratchCardListData = arrayList;
            this._scratchCard.setValue(arrayList);
        } else if (arrayList2 != null) {
            arrayList2.addAll(arrayList);
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x007d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0087  */
    /* JADX WARN: Code duplicated, block: B:68:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:70:0x00f8  */
    public final ScratchCardData zY0gbzI(ScratchCard scratchCardInfo) {
        String redemptionType;
        ScratchCardImagesList scratchCardImagesList;
        String strAkPTh9t;
        String redemptionType2;
        String redemptionType3;
        ScratchCardImagesList scratchCardImagesList2;
        String goldCard;
        RedemptionMetaData redemptionMetaData;
        String scratchCardStatus;
        ScratchCardData scratchCardData = new ScratchCardData();
        boolean z10 = false;
        if (scratchCardInfo != null && (scratchCardStatus = scratchCardInfo.getScratchCardStatus()) != null && scratchCardStatus.equals(Zp.RFQ3AA8.HicDZW.eszJ2B0a.oZ7qYn())) {
            z10 = true;
        }
        scratchCardData.isScratchCard = z10;
        if (scratchCardInfo == null || (redemptionMetaData = scratchCardInfo.getRedemptionMetaData()) == null || (redemptionType = redemptionMetaData.getRedemptionType()) == null) {
            redemptionType = "";
        }
        scratchCardData.originalRedeemptionType = redemptionType;
        scratchCardData.redemptionType = Zp.RFQ3AA8.W7Cnq5.eszJ2B0a.eszJ2B0a();
        String headerStrip = scratchCardInfo.getHeaderStrip();
        if (headerStrip == null) {
            headerStrip = "";
        }
        scratchCardData.headerStrip = headerStrip;
        String earnedFor = scratchCardInfo.getEarnedFor();
        scratchCardData.earnedForText = earnedFor != null ? earnedFor : "";
        RedemptionMetaData redemptionMetaData2 = scratchCardInfo.getRedemptionMetaData();
        scratchCardData.mCashBackAmount = net.one97.paytm.referral.utility.RFQ3AA8.eszJ2B0a(redemptionMetaData2 != null ? redemptionMetaData2.getAmount() : null);
        scratchCardData.frontEndRedemptionType = scratchCardInfo.getFrontendRedemptionType();
        UnscratchedProperties unscratchedProperties = scratchCardInfo.getUnscratchedProperties();
        if (unscratchedProperties == null || (strAkPTh9t = unscratchedProperties.getBgSkinImgUrl()) == null) {
            CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
            String id2 = scratchCardInfo.getId();
            scratchCardImagesList = this.scratchCardImagesList;
            if (scratchCardImagesList == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scratchCardImagesList");
                scratchCardImagesList = null;
            }
            strAkPTh9t = companion.akPTh9t(id2, scratchCardImagesList);
        } else {
            if (TextUtils.isEmpty(strAkPTh9t)) {
                strAkPTh9t = null;
            }
            if (strAkPTh9t == null) {
                CommonMethods.Companion companion2 = CommonMethods.eszJ2B0a;
                String id3 = scratchCardInfo.getId();
                scratchCardImagesList = this.scratchCardImagesList;
                if (scratchCardImagesList == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("scratchCardImagesList");
                    scratchCardImagesList = null;
                }
                strAkPTh9t = companion2.akPTh9t(id3, scratchCardImagesList);
            }
        }
        scratchCardData.scratch_card_image = strAkPTh9t;
        String redemptionType4 = scratchCardInfo.getRedemptionType();
        if (redemptionType4 != null && !redemptionType4.equals("COINS") && (redemptionType2 = scratchCardInfo.getRedemptionType()) != null && !redemptionType2.equals(Zp.RFQ3AA8.N1vNRFSd.eszJ2B0a.osx7Pl0E()) && (redemptionType3 = scratchCardInfo.getRedemptionType()) != null && !redemptionType3.equals("GOLDCOINS")) {
            ScratchCardImagesList scratchCardImagesList3 = this.scratchCardImagesList;
            if (scratchCardImagesList3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scratchCardImagesList");
                scratchCardImagesList3 = null;
            }
            if (!scratchCardImagesList3.isPPSFlow() && ygu2r(scratchCardData.mCashBackAmount) >= Tp.N1vNRFSd.eszJ2B0a.ydGaB1bU()) {
                UnscratchedProperties unscratchedProperties2 = scratchCardInfo.getUnscratchedProperties();
                if (unscratchedProperties2 == null || (goldCard = unscratchedProperties2.getBgSkinImgUrl()) == null) {
                    scratchCardImagesList2 = this.scratchCardImagesList;
                    if (scratchCardImagesList2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("scratchCardImagesList");
                        scratchCardImagesList2 = null;
                    }
                    goldCard = scratchCardImagesList2.getGoldCard();
                } else {
                    if (TextUtils.isEmpty(goldCard)) {
                        goldCard = null;
                    }
                    if (goldCard == null) {
                        scratchCardImagesList2 = this.scratchCardImagesList;
                        if (scratchCardImagesList2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("scratchCardImagesList");
                            scratchCardImagesList2 = null;
                        }
                        goldCard = scratchCardImagesList2.getGoldCard();
                    }
                }
                scratchCardData.scratch_card_image = goldCard;
                scratchCardData.isGoldCard = true;
            }
        }
        SourceMetaData sourceMetaData = scratchCardInfo.getSourceMetaData();
        scratchCardData.txnId = sourceMetaData != null ? sourceMetaData.getTxnId() : null;
        SourceMetaData sourceMetaData2 = scratchCardInfo.getSourceMetaData();
        scratchCardData.txnSource = sourceMetaData2 != null ? sourceMetaData2.getTxnSource() : null;
        return scratchCardData;
    }

    public final void ziEMq(ScratchCard scratchCard) {
        ArrayList arrayList = this.mScratchCardListData;
        if (arrayList != null) {
            ScratchCardData scratchCardData = new ScratchCardData();
            scratchCardData.scratchCardId = scratchCard.getId();
            String id2 = scratchCard.getId();
            if (id2 != null && id2.length() != 0) {
                this.recentScratchedCardListIds.put(id2, Boolean.TRUE);
                CommonUtility commonUtility = CommonUtility.eszJ2B0a;
                if (commonUtility.gA0EO()) {
                    commonUtility.zDWsfFRp(id2);
                }
            }
            int iIndexOf = arrayList.indexOf(scratchCardData);
            if (iIndexOf >= 0) {
                ((ScratchCardData) arrayList.get(iIndexOf)).isCardScratched = true;
                ((ScratchCardData) arrayList.get(iIndexOf)).expireAt = scratchCard.getExpireAt();
                ((ScratchCardData) arrayList.get(iIndexOf)).bottomSheetData = Db8eU7XV.eszJ2B0a.f4bPf();
                this._scratchCardSingle.setValue(arrayList.get(iIndexOf));
            }
        }
    }

    public final void znIff(final int position, final ScratchCardData item, String screenName) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        net.one97.paytm.v2.repo.N1vNRFSd n1vNRFSdYwA25jds = ywA25jds();
        String str = item.type;
        if (str == null) {
            str = "";
        }
        String str2 = item.gratification_id;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = item.originalRedeemptionType;
        n1vNRFSdYwA25jds.aXYSYCVY(str, str2, str3 != null ? str3 : "", screenName).observeForever(new LNd998w(new Function1() { // from class: Ip.MY3jR
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ScratchCardViewModel.mO2eijT(this.njNibPNp, item, position, (net.one97.paytm.vipcashback.helper.XbU7b) obj);
            }
        }));
    }

    /* JADX INFO: renamed from: zqwV0, reason: from getter */
    public final AfGFIA getDealAcceptanceApiResponse() {
        return this.dealAcceptanceApiResponse;
    }

    public final net.one97.paytm.v2.repo.N1vNRFSd ywA25jds() {
        net.one97.paytm.v2.repo.N1vNRFSd n1vNRFSd = this.repository;
        if (n1vNRFSd != null) {
            return n1vNRFSd;
        }
        Intrinsics.throwUninitializedPropertyAccessException(lLImZ.lLiMTMDlSNoyDom);
        return null;
    }
}
