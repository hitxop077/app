package com.paytm.android.ebd.viewmodel;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.compose.foundation.lazy.mVyI.YXAkFhvmrjl;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.CuakH3s9;
import androidx.lifecycle.ZKBAd;
import androidx.paging.CWlPQz9u;
import androidx.paging.Kuh1mAB7;
import com.android.volley.NetworkResponse;
import com.paytm.android.ebd.data.EBDConfirmBottomSheetData;
import com.paytm.android.ebd.utils.BcXKTU;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.IJRPaytmDataModel;
import easypay.manager.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;
import kotlinx.coroutines.flow.AliKj1I;
import kotlinx.coroutines.flow.FsJiNjAN;
import kotlinx.coroutines.flow.ItX6BnZf;
import kotlinx.coroutines.flow.Qq2TyU2J;
import kotlinx.coroutines.flow.RNKsLmd;
import net.one97.paytm.common.entity.chat.content.ChatChannelQuery;
import net.one97.paytm.common.entity.chat.content.model.ChannelCustomType;
import net.one97.paytm.common.entity.chat.content.model.EPCChannelFishnetOptions;
import net.one97.paytm.common.entity.chat.content.model.EPCChannelFishnetResult;
import net.one97.paytm.common.entity.chat.content.model.MPCChatChannel;
import net.one97.paytm.common.entity.chat.moneytransfer.BankChatPayeeUser;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatBankBeneficiary;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatBankBeneficiaryWithAccRefId;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatMTResult;
import net.one97.paytm.common.entity.chat.moneytransfer.LastMessage;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import p497q7.SFMiYa;
import p553s3.BankIfscDetails;
import p553s3.ValidateVpaRespDetails;
import p553s3.ValidateVpaResponse;
import p760z3.VI3TfJlk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000®\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\bh\n\u0002\u0010\t\n\u0002\b(\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \u008e\u00032\u00020\u0001:\u0006\u008f\u0003\u0090\u0003\u0091\u0003BU\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0001\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u0018J\u0019\u0010\u001c\u001a\u00020\u00162\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002¢\u0006\u0004\b \u0010!Ju\u0010-\u001a\u00020\u00162\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u001a2\u0018\b\u0002\u0010)\u001a\u0012\u0012\u0004\u0012\u00020%\u0012\u0006\u0012\u0004\u0018\u00010\u001a\u0018\u00010(2\u0018\b\u0002\u0010+\u001a\u0012\u0012\u0004\u0012\u00020%\u0012\u0006\u0012\u0004\u0018\u00010*\u0018\u00010(2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010%H\u0002¢\u0006\u0004\b-\u0010.J\u0019\u00100\u001a\u00020\u00162\b\u0010/\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b0\u0010\u001dJ\u000f\u00101\u001a\u00020\u0016H\u0002¢\u0006\u0004\b1\u0010\u0018J\u0019\u00103\u001a\u00020\u001a2\b\u0010/\u001a\u0004\u0018\u000102H\u0002¢\u0006\u0004\b3\u00104J\u0015\u00107\u001a\u00020\u00162\u0006\u00106\u001a\u000205¢\u0006\u0004\b7\u00108J\u0015\u0010:\u001a\u00020\u00162\u0006\u00109\u001a\u00020%¢\u0006\u0004\b:\u0010;J\r\u0010<\u001a\u00020\u0016¢\u0006\u0004\b<\u0010\u0018J\u0019\u0010@\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020?0>0=¢\u0006\u0004\b@\u0010AJ\u0019\u0010C\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020B0>0=¢\u0006\u0004\bC\u0010AJ\u000f\u0010D\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\bD\u0010EJ\u0017\u0010G\u001a\u00020\u00162\b\u0010F\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\bG\u0010\u001dJ\u000f\u0010H\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\bH\u0010EJ!\u0010K\u001a\u00020\u00162\b\u0010I\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010J\u001a\u00020%¢\u0006\u0004\bK\u0010LJ\r\u0010M\u001a\u00020%¢\u0006\u0004\bM\u0010NJ\u000f\u0010O\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\bO\u0010EJ\u0017\u0010Q\u001a\u00020\u00162\b\u0010P\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\bQ\u0010\u001dJ\u0017\u0010S\u001a\u00020\u00162\b\u0010R\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\bS\u0010\u001dJ\u000f\u0010T\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\bT\u0010EJ\u0017\u0010V\u001a\u00020\u00162\b\u0010U\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\bV\u0010\u001dJ\u000f\u0010W\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\bW\u0010EJ\u0015\u0010X\u001a\u00020\u00162\u0006\u0010R\u001a\u00020\u001a¢\u0006\u0004\bX\u0010\u001dJ!\u0010[\u001a\u00020\u00162\u0006\u0010Y\u001a\u00020\u001a2\b\b\u0002\u0010Z\u001a\u00020\u001aH\u0007¢\u0006\u0004\b[\u0010\\J\u0015\u0010^\u001a\u00020\u00162\u0006\u0010]\u001a\u00020%¢\u0006\u0004\b^\u0010;J\u0017\u0010`\u001a\u00020%2\b\u0010_\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b`\u0010aJ\u0015\u0010c\u001a\u00020\u00162\u0006\u0010b\u001a\u00020\u001a¢\u0006\u0004\bc\u0010\u001dJ\u001d\u0010f\u001a\u00020\u00162\u0006\u0010e\u001a\u00020d2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\bf\u0010gJ\r\u0010h\u001a\u00020\u0016¢\u0006\u0004\bh\u0010\u0018J\r\u0010i\u001a\u00020\u0016¢\u0006\u0004\bi\u0010\u0018J\u0015\u0010j\u001a\u00020d2\u0006\u0010e\u001a\u00020d¢\u0006\u0004\bj\u0010kJ\r\u0010l\u001a\u00020\u0016¢\u0006\u0004\bl\u0010\u0018J!\u0010n\u001a\u00020\u001a2\b\u0010F\u001a\u0004\u0018\u00010\u001a2\b\u0010m\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\bn\u0010oJ\u0015\u0010q\u001a\u00020\u00162\u0006\u0010p\u001a\u00020\u001a¢\u0006\u0004\bq\u0010\u001dJ\u000f\u0010s\u001a\u0004\u0018\u00010r¢\u0006\u0004\bs\u0010tJ)\u0010w\u001a\u00020\u00162\u0006\u0010&\u001a\u00020%2\u0012\u0010v\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001f0u\"\u00020\u001f¢\u0006\u0004\bw\u0010xJm\u0010z\u001a\u00020\u00162\u0006\u0010y\u001a\u00020\u001f2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u001a2\u0018\b\u0002\u0010)\u001a\u0012\u0012\u0004\u0012\u00020%\u0012\u0006\u0012\u0004\u0018\u00010\u001a\u0018\u00010(2\u0018\b\u0002\u0010+\u001a\u0012\u0012\u0004\u0012\u00020%\u0012\u0006\u0012\u0004\u0018\u00010*\u0018\u00010(2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010%¢\u0006\u0004\bz\u0010{J\r\u0010|\u001a\u00020\u0016¢\u0006\u0004\b|\u0010\u0018J\r\u0010}\u001a\u00020\u0016¢\u0006\u0004\b}\u0010\u0018J\r\u0010~\u001a\u00020\u0016¢\u0006\u0004\b~\u0010\u0018J\u001c\u0010\u0082\u0001\u001a\u0005\u0018\u00010\u0081\u00012\u0007\u0010\u0080\u0001\u001a\u00020\u007f¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\u001d\u0010\u0086\u0001\u001a\u0005\u0018\u00010\u0081\u00012\b\u0010\u0085\u0001\u001a\u00030\u0084\u0001¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J\u001c\u0010\u0089\u0001\u001a\u0005\u0018\u00010\u0088\u00012\u0007\u0010\u0080\u0001\u001a\u00020\u007f¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001R\u0016\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R\u0016\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R\u0016\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001R\u0016\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R\u0016\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R\u0016\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001R\u0016\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0098\u0001R\u0016\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u009a\u0001R'\u0010\u009f\u0001\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b\u009b\u0001\u0010\u009c\u0001\u001a\u0005\b\u009d\u0001\u0010N\"\u0005\b\u009e\u0001\u0010;R'\u0010£\u0001\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b \u0001\u0010\u009c\u0001\u001a\u0005\b¡\u0001\u0010N\"\u0005\b¢\u0001\u0010;R$\u0010§\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020?0>0¤\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¥\u0001\u0010¦\u0001R$\u0010©\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020B0>0¤\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¨\u0001\u0010¦\u0001R'\u0010«\u0001\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bª\u0001\u0010\u009c\u0001\u001a\u0005\b«\u0001\u0010N\"\u0005\b¬\u0001\u0010;R)\u0010±\u0001\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b\u00ad\u0001\u0010®\u0001\u001a\u0005\b¯\u0001\u0010E\"\u0005\b°\u0001\u0010\u001dR2\u0010¸\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u0081\u00010\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b²\u0001\u0010³\u0001\u001a\u0006\b´\u0001\u0010µ\u0001\"\u0006\b¶\u0001\u0010·\u0001R(\u0010m\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b¹\u0001\u0010®\u0001\u001a\u0005\bº\u0001\u0010E\"\u0005\b»\u0001\u0010\u001dR1\u0010¿\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¼\u0001\u0010³\u0001\u001a\u0006\b½\u0001\u0010µ\u0001\"\u0006\b¾\u0001\u0010·\u0001R)\u0010Ã\u0001\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bÀ\u0001\u0010®\u0001\u001a\u0005\bÁ\u0001\u0010E\"\u0005\bÂ\u0001\u0010\u001dR)\u0010Ç\u0001\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bÄ\u0001\u0010®\u0001\u001a\u0005\bÅ\u0001\u0010E\"\u0005\bÆ\u0001\u0010\u001dR)\u0010Ë\u0001\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bÈ\u0001\u0010®\u0001\u001a\u0005\bÉ\u0001\u0010E\"\u0005\bÊ\u0001\u0010\u001dR\u001f\u0010Í\u0001\u001a\b\u0012\u0004\u0012\u00020%0\"8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÌ\u0001\u0010³\u0001R!\u0010Ñ\u0001\u001a\b\u0012\u0004\u0012\u00020%0=8\u0006¢\u0006\u000f\n\u0006\bÎ\u0001\u0010Ï\u0001\u001a\u0005\bÐ\u0001\u0010AR'\u0010Õ\u0001\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bÒ\u0001\u0010\u009c\u0001\u001a\u0005\bÓ\u0001\u0010N\"\u0005\bÔ\u0001\u0010;R\u0019\u0010×\u0001\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÖ\u0001\u0010\u009c\u0001R'\u0010Ù\u0001\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bØ\u0001\u0010\u009c\u0001\u001a\u0005\bÙ\u0001\u0010N\"\u0005\bÚ\u0001\u0010;R)\u0010á\u0001\u001a\u00020d8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÛ\u0001\u0010Ü\u0001\u001a\u0006\bÝ\u0001\u0010Þ\u0001\"\u0006\bß\u0001\u0010à\u0001R'\u0010å\u0001\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bâ\u0001\u0010\u009c\u0001\u001a\u0005\bã\u0001\u0010N\"\u0005\bä\u0001\u0010;R)\u0010é\u0001\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bæ\u0001\u0010®\u0001\u001a\u0005\bç\u0001\u0010E\"\u0005\bè\u0001\u0010\u001dR'\u0010ë\u0001\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bê\u0001\u0010\u009c\u0001\u001a\u0005\bë\u0001\u0010N\"\u0005\bì\u0001\u0010;R'\u0010ð\u0001\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bí\u0001\u0010\u009c\u0001\u001a\u0005\bî\u0001\u0010N\"\u0005\bï\u0001\u0010;R)\u0010ô\u0001\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bñ\u0001\u0010®\u0001\u001a\u0005\bò\u0001\u0010E\"\u0005\bó\u0001\u0010\u001dR8\u0010ù\u0001\u001a\u0011\u0012\r\u0012\u000b õ\u0001*\u0004\u0018\u00010%0%0\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bö\u0001\u0010³\u0001\u001a\u0006\b÷\u0001\u0010µ\u0001\"\u0006\bø\u0001\u0010·\u0001R8\u0010ý\u0001\u001a\u0011\u0012\r\u0012\u000b õ\u0001*\u0004\u0018\u00010%0%0\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bú\u0001\u0010³\u0001\u001a\u0006\bû\u0001\u0010µ\u0001\"\u0006\bü\u0001\u0010·\u0001R8\u0010\u0081\u0002\u001a\u0011\u0012\r\u0012\u000b õ\u0001*\u0004\u0018\u00010%0%0\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bþ\u0001\u0010³\u0001\u001a\u0006\bÿ\u0001\u0010µ\u0001\"\u0006\b\u0080\u0002\u0010·\u0001R'\u0010\u0083\u0002\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b\u0082\u0002\u0010\u009c\u0001\u001a\u0005\b\u0083\u0002\u0010N\"\u0005\b\u0084\u0002\u0010;R8\u0010\u0088\u0002\u001a\u0011\u0012\r\u0012\u000b õ\u0001*\u0004\u0018\u00010%0%0\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0085\u0002\u0010³\u0001\u001a\u0006\b\u0086\u0002\u0010µ\u0001\"\u0006\b\u0087\u0002\u0010·\u0001R8\u0010\u008c\u0002\u001a\u0011\u0012\r\u0012\u000b õ\u0001*\u0004\u0018\u00010%0%0\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0089\u0002\u0010³\u0001\u001a\u0006\b\u008a\u0002\u0010µ\u0001\"\u0006\b\u008b\u0002\u0010·\u0001R*\u0010\u0094\u0002\u001a\u00030\u008d\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u008e\u0002\u0010\u008f\u0002\u001a\u0006\b\u0090\u0002\u0010\u0091\u0002\"\u0006\b\u0092\u0002\u0010\u0093\u0002R'\u0010\u0098\u0002\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b\u0095\u0002\u0010\u009c\u0001\u001a\u0005\b\u0096\u0002\u0010N\"\u0005\b\u0097\u0002\u0010;R8\u0010\u009c\u0002\u001a\u0011\u0012\r\u0012\u000b õ\u0001*\u0004\u0018\u00010%0%0\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0099\u0002\u0010³\u0001\u001a\u0006\b\u009a\u0002\u0010µ\u0001\"\u0006\b\u009b\u0002\u0010·\u0001R\"\u0010\u009f\u0002\u001a\b\u0012\u0004\u0012\u00020#0\"8\u0006¢\u0006\u0010\n\u0006\b\u009d\u0002\u0010³\u0001\u001a\u0006\b\u009e\u0002\u0010µ\u0001R\"\u0010¢\u0002\u001a\b\u0012\u0004\u0012\u00020#0\"8\u0006¢\u0006\u0010\n\u0006\b \u0002\u0010³\u0001\u001a\u0006\b¡\u0002\u0010µ\u0001R\"\u0010¥\u0002\u001a\b\u0012\u0004\u0012\u00020#0\"8\u0006¢\u0006\u0010\n\u0006\b£\u0002\u0010³\u0001\u001a\u0006\b¤\u0002\u0010µ\u0001R\"\u0010¨\u0002\u001a\b\u0012\u0004\u0012\u00020#0\"8\u0006¢\u0006\u0010\n\u0006\b¦\u0002\u0010³\u0001\u001a\u0006\b§\u0002\u0010µ\u0001R\"\u0010«\u0002\u001a\b\u0012\u0004\u0012\u00020#0\"8\u0006¢\u0006\u0010\n\u0006\b©\u0002\u0010³\u0001\u001a\u0006\bª\u0002\u0010µ\u0001R\"\u0010®\u0002\u001a\b\u0012\u0004\u0012\u00020#0\"8\u0006¢\u0006\u0010\n\u0006\b¬\u0002\u0010³\u0001\u001a\u0006\b\u00ad\u0002\u0010µ\u0001R'\u0010°\u0002\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b¯\u0002\u0010\u009c\u0001\u001a\u0005\b°\u0002\u0010N\"\u0005\b±\u0002\u0010;R/\u0010µ\u0002\u001a\b\u0012\u0004\u0012\u00020\u001a0\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b²\u0002\u0010³\u0001\u001a\u0006\b³\u0002\u0010µ\u0001\"\u0006\b´\u0002\u0010·\u0001R0\u0010º\u0002\u001a\t\u0012\u0005\u0012\u00030¶\u00020\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b·\u0002\u0010³\u0001\u001a\u0006\b¸\u0002\u0010µ\u0001\"\u0006\b¹\u0002\u0010·\u0001R/\u0010¾\u0002\u001a\b\u0012\u0004\u0012\u00020%0\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b»\u0002\u0010³\u0001\u001a\u0006\b¼\u0002\u0010µ\u0001\"\u0006\b½\u0002\u0010·\u0001R1\u0010Â\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¿\u0002\u0010³\u0001\u001a\u0006\bÀ\u0002\u0010µ\u0001\"\u0006\bÁ\u0002\u0010·\u0001R1\u0010Æ\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÃ\u0002\u0010³\u0001\u001a\u0006\bÄ\u0002\u0010µ\u0001\"\u0006\bÅ\u0002\u0010·\u0001R/\u0010Ê\u0002\u001a\b\u0012\u0004\u0012\u00020%0\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÇ\u0002\u0010³\u0001\u001a\u0006\bÈ\u0002\u0010µ\u0001\"\u0006\bÉ\u0002\u0010·\u0001R/\u0010Î\u0002\u001a\b\u0012\u0004\u0012\u00020%0\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bË\u0002\u0010³\u0001\u001a\u0006\bÌ\u0002\u0010µ\u0001\"\u0006\bÍ\u0002\u0010·\u0001R/\u0010Ò\u0002\u001a\b\u0012\u0004\u0012\u00020%0\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÏ\u0002\u0010³\u0001\u001a\u0006\bÐ\u0002\u0010µ\u0001\"\u0006\bÑ\u0002\u0010·\u0001R/\u0010Ö\u0002\u001a\b\u0012\u0004\u0012\u00020%0\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÓ\u0002\u0010³\u0001\u001a\u0006\bÔ\u0002\u0010µ\u0001\"\u0006\bÕ\u0002\u0010·\u0001R#\u0010Ü\u0002\u001a\t\u0012\u0004\u0012\u00020%0×\u00028\u0006¢\u0006\u0010\n\u0006\bØ\u0002\u0010Ù\u0002\u001a\u0006\bÚ\u0002\u0010Û\u0002R+\u0010ß\u0002\u001a\u0011\u0012\r\u0012\u000b õ\u0001*\u0004\u0018\u00010%0%0\"8\u0006¢\u0006\u0010\n\u0006\bÝ\u0002\u0010³\u0001\u001a\u0006\bÞ\u0002\u0010µ\u0001R+\u0010â\u0002\u001a\u0011\u0012\r\u0012\u000b õ\u0001*\u0004\u0018\u00010\u001a0\u001a0\"8\u0006¢\u0006\u0010\n\u0006\bà\u0002\u0010³\u0001\u001a\u0006\bá\u0002\u0010µ\u0001R#\u0010æ\u0002\u001a\t\u0012\u0004\u0012\u00020%0¤\u00018\u0006¢\u0006\u0010\n\u0006\bã\u0002\u0010¦\u0001\u001a\u0006\bä\u0002\u0010å\u0002R(\u0010í\u0002\u001a\n\u0012\u0005\u0012\u00030è\u00020ç\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bé\u0002\u0010ê\u0002\u001a\u0006\bë\u0002\u0010ì\u0002R!\u0010ò\u0002\u001a\u00030î\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bï\u0002\u0010ê\u0002\u001a\u0006\bð\u0002\u0010ñ\u0002R&\u0010ø\u0002\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030õ\u00020ô\u00020ó\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bö\u0002\u0010÷\u0002R+\u0010þ\u0002\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030õ\u00020ô\u00020ù\u00028\u0006¢\u0006\u0010\n\u0006\bú\u0002\u0010û\u0002\u001a\u0006\bü\u0002\u0010ý\u0002R\u001e\u0010\u0080\u0003\u001a\t\u0012\u0004\u0012\u00020d0ó\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÿ\u0002\u0010÷\u0002R#\u0010\u0083\u0003\u001a\t\u0012\u0004\u0012\u00020d0ù\u00028\u0006¢\u0006\u0010\n\u0006\b\u0081\u0003\u0010û\u0002\u001a\u0006\b\u0082\u0003\u0010ý\u0002R'\u0010\u0087\u0003\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b\u0084\u0003\u0010\u009c\u0001\u001a\u0005\b\u0085\u0003\u0010N\"\u0005\b\u0086\u0003\u0010;R\u001c\u0010\u008b\u0003\u001a\u0005\u0018\u00010\u0088\u00038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0003\u0010\u008a\u0003R\u0013\u0010\u008d\u0003\u001a\u00020\u001a8F¢\u0006\u0007\u001a\u0005\b\u008c\u0003\u0010E¨\u0006\u0092\u0003"}, d2 = {"Lcom/paytm/android/ebd/viewmodel/EBDViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/content/Context;", "context", "Landroid/app/Application;", "application", "LH3/MY3jR;", "configStore", "LK3/MY3jR;", "prefs", "Lt3/MY3jR;", "ebdRepository", "LJ3/MY3jR;", "sessionManager", "LO3/RFQ3AA8;", "communicator", "Lcom/paytm/android/pd/common/manager/utility/MY3jR;", "utility", "Lkotlinx/coroutines/UjGBKKw;", "ioDispatcher", "<init>", "(Landroid/content/Context;Landroid/app/Application;LH3/MY3jR;LK3/MY3jR;Lt3/MY3jR;LJ3/MY3jR;LO3/RFQ3AA8;Lcom/paytm/android/pd/common/manager/utility/MY3jR;Lkotlinx/coroutines/UjGBKKw;)V", "", "c8t6q", "()V", "sjlceay", "", "helperLabel", "vvJ24K", "(Ljava/lang/String;)V", "", "Lq3/RFQ3AA8;", "aaT6EaG", "()Ljava/util/List;", "Landroidx/lifecycle/AfGFIA;", "Lcom/paytm/android/ebd/viewmodel/EBDViewModel$RFQ3AA8;", "viewStateLiveData", "", SFMiYa.WEEX_VIEW_VISIBLE_KEY, "text", "Lkotlin/Pair;", "showError", "Landroid/text/SpannableStringBuilder;", "showHelper", "isFieldEnabled", "xaBTL6e", "(Landroidx/lifecycle/AfGFIA;Ljava/lang/Boolean;Ljava/lang/String;Lkotlin/Pair;Lkotlin/Pair;Ljava/lang/Boolean;)V", "message", "p9kPGd", "fxjjp3L", "Lnet/one97/paytm/common/entity/chat/moneytransfer/LastMessage;", "eGN7m5", "(Lnet/one97/paytm/common/entity/chat/moneytransfer/LastMessage;)Ljava/lang/String;", "Lnet/one97/paytm/common/entity/chat/content/model/MPCChatChannel;", "channel", "mVyDwN", "(Lnet/one97/paytm/common/entity/chat/content/model/MPCChatChannel;)V", "show", "cD2sVQK", "(Z)V", "ahGz5t", "Landroidx/lifecycle/ZKBAd;", "Lq3/N1vNRFSd;", "Lq3/W7Cnq5;", "kD6QDVn", "()Landroidx/lifecycle/ZKBAd;", "Lcom/paytm/android/ebd/viewmodel/EBDViewModel$AAnYcst;", "aJzbOa5L", "rJZoEBN", "()Ljava/lang/String;", Constants.EVENTS_BANK_NAME, "iu8f9oI", "ywA25jds", "name", "isVpaVerified", "dPwO8aR", "(Ljava/lang/String;Z)V", "ewis9", "()Z", "rOicYIrx", "numberString", "vOPeUOp", "ifsc", "gQqCm", "ygu2r", p524r4.HicDZW.KEY_ACC_REF_ID, "ziEMq", "lRish", "quq9gmL", "vpa", "verificationType", "fgJ48", "(Ljava/lang/String;Ljava/lang/String;)V", "showDialog", "eexffCIX", "manualIFSC", "rJf1uA1G", "(Ljava/lang/String;)Z", "errorLabel", "puVo4fuE", "", "ifscLength", "m9CVKvQy", "(ILjava/lang/String;)V", "jU0WYe", "eeLOeo0r", "zY0gbzI", "(I)I", "bxY7oY", "branchName", "lAA5v0F", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "errorMessage", "qIyFhFZs", "Lcom/paytm/android/ebd/data/EBDConfirmBottomSheetData;", "uGNMI", "()Lcom/paytm/android/ebd/data/EBDConfirmBottomSheetData;", "", "fields", "jbLylZb7", "(Z[Lq3/RFQ3AA8;)V", "field", "lyNDS", "(Lq3/RFQ3AA8;Ljava/lang/Boolean;Ljava/lang/String;Lkotlin/Pair;Lkotlin/Pair;Ljava/lang/Boolean;)V", "vtWRdB6", "sisiEl", "adXMZ", "Landroid/content/Intent;", SDKConstants.PUSH_FROM_INTENT, "Ls3/MY3jR;", "m8rcW6", "(Landroid/content/Intent;)Ls3/MY3jR;", "Landroid/os/Bundle;", ScanNPayPaymentsConstants.KEY_BUNDLE, "lJEvO", "(Landroid/os/Bundle;)Ls3/MY3jR;", "Ls3/AAnYcst;", "nTsRtF9", "(Landroid/content/Intent;)Ls3/AAnYcst;", "njNibPNp", "Landroid/content/Context;", "vo5p9AUA", "LH3/MY3jR;", "gmzPK", "LK3/MY3jR;", "zYD7SXW6", "Lt3/MY3jR;", "xINpNt2d", "LJ3/MY3jR;", "fdmP9GD", "LO3/RFQ3AA8;", "vskcqLTQ", "Lcom/paytm/android/pd/common/manager/utility/MY3jR;", "pz7TsV", "Lkotlinx/coroutines/UjGBKKw;", "dNE3s", "Z", "getVerifyIfscCAlledFromBottomSheet", "i79wcYC", "verifyIfscCAlledFromBottomSheet", "i2VlO", "mbqfW", "bJqVw", "hadFocusOnPause", "Lcom/paytm/android/ebd/utils/SFMiYa;", "zigsCJW", "Lcom/paytm/android/ebd/utils/SFMiYa;", "vpaState", "ca3iT", "ifscState", "bBHqyf", "isVerifiedAPICalled", "x2wCHV", "xnFvJEz", "Ljava/lang/String;", "mtvoSHYx", "dalcauvV", "ifscLabel", "cOkM2", "Landroidx/lifecycle/AfGFIA;", "rGuJugJ", "()Landroidx/lifecycle/AfGFIA;", "setAccountProvider", "(Landroidx/lifecycle/AfGFIA;)V", "accountProvider", "sRtu3PUY", "getBranchName", "gSaZIdj", "ytgMq", "mpAwBV", "setIfscApiBankName", "ifscApiBankName", "lw3QOa", "getPayeeName", "bx8pGa", "payeeName", "qLTwSRg", "getBankIfsc", "mHsPVeZ1", "bankIfsc", "kEFka3", "getVpaStateApiResponseCode", "hvhb3", "vpaStateApiResponseCode", "nhkrxQ", "_openEASScreenLiveData", "gzG2nSGx", "Landroidx/lifecycle/ZKBAd;", "j7Fl83", "openEASScreenLiveData", "aunfN", "smw6jwGK", "setIFSCVerified", "isIFSCVerified", "lxTJQA", "isIfscEdited", "c7YX1WU9", "isBackspaceClickedOnAccountNumber", "aVvcBYIN", "unpHX", "I", "hLnhOuCL", "()I", "yTRok27e", "(I)V", "totalCharBeforeCursorEnter", "jac3rpKK", "mVdmkF", "jeZdGEk", "isNumericPad", "egwiL", "pOWyalWZ", "tsmgBj0M", "spaceFormattedAccountNumber", "hPPIn", "isBackspaceClickedOnIFSC", "uahdTd", "tEbMphw", "l7N8t", "setValidIfsc", "isValidIfsc", "vzUOf", "getIfscErrorTypeAnalytics", "vX83xAS8", "ifscErrorTypeAnalytics", "kotlin.jvm.PlatformType", "tsE7SX", "nuVNgEgU", "setShowBankNameAndOptions", "showBankNameAndOptions", "rNBr2J6", "b1ka9", "setDefaultIfscFlow", "isDefaultIfscFlow", "gWHlGdCk", "um2Aw", "setValidIfscAndAccountFlow", "isValidIfscAndAccountFlow", "mmRtg", "isVpaVerifiedReceiverName", "p7HVIC", "iAc5tE", "e6rmnLZn", "setShowLoader", "showLoader", "jjhZYMmG", "yFlnvGrD", "setShowFindIfscBtn", "showFindIfscBtn", "", "xDFeab8G", "J", "cSLNcU", "()J", "lOS5q", "(J)V", "timeTakenByValidateAPI", "kTQyJgB", "cS1hSU", "jHZuq", "allowFieldChangesFromApi", "qfNLGfG", "roOlr", "setShowFindIfscGtm", "showFindIfscGtm", "iKLSkMU1", "gUh8W", "bankNameLiveData", "pl7gz", "dQccS3", "accountNumberLiveData", "dUMDR3", "xtQACAHT", "ifscLiveData", "utI2b6", "getAccRefIdLiveData", "accRefIdLiveData", "qIFPdAS", "rFPiQv6", "receiverNameLiveData", "rIHX3", "getSaveDetailsLiveData", "saveDetailsLiveData", "rVVCuD", "isValidateVpaApiCallCompleted", "vZVj6pRS", "jG3Kcwxd", "o8XBpFs", "setCopiedTextBs", "copiedTextBs", "Landroid/text/SpannableString;", "pLwVUFgf", "zqwV0", "setCopiedTextFormatted", "copiedTextFormatted", "x7Pg0Y", "wbdsoq", "setShowPaste", "showPaste", "lMYBjm1Z", "lLajV96G", "setAccNoCopyPaste", "accNoCopyPaste", "fhDfH", "ytuWpJ", "setIfscCopyPaste", "ifscCopyPaste", "xKNXp", "jG8vLKI", "setShowCopyPasteBanner", "showCopyPasteBanner", "w8CBmK", "xh7Miikf", "setShowCopiedTextBox", "showCopiedTextBox", "yTL1Gt", "rjEcYLh", "setShowShimmerView", "showShimmerView", "cYUiV", "nMgzJAb", "setShowNoBankError", "showNoBankError", "Lkotlinx/coroutines/flow/ItX6BnZf;", "v89owQ", "Lkotlinx/coroutines/flow/ItX6BnZf;", "hOufK", "()Lkotlinx/coroutines/flow/ItX6BnZf;", "areRecentAvailable", "pJRO5", "mam7B", "isCopyPasteNewBannerVisible", "t6vEnjR", "ahxwvx7", "copyPasteNewBannerUrl", "gCEutX", "jcL6PiUV", "()Lcom/paytm/android/ebd/utils/SFMiYa;", "copyPasteBannerVisibility", "", "Lnet/one97/paytm/common/entity/chat/content/model/ChannelCustomType;", "fuOP47Cb", "Lkotlin/Lazy;", "lfkSI", "()Ljava/util/Set;", "recentsCustomTypesSet", "LC3/LNd998w;", "rpQQ1bZ", "kYt7w", "()LC3/LNd998w;", "chatChannelProvider", "Lkotlinx/coroutines/flow/AliKj1I;", "Landroidx/paging/CWlPQz9u;", "Lu3/MY3jR;", "j22Ow9vN", "Lkotlinx/coroutines/flow/AliKj1I;", "_chatsList", "Lkotlinx/coroutines/flow/Qq2TyU2J;", "e6J7pX", "Lkotlinx/coroutines/flow/Qq2TyU2J;", "kwniG", "()Lkotlinx/coroutines/flow/Qq2TyU2J;", "chatsList", "n9X1Hwmn", "_favError", "fUgw8K", "mnnFu", "favError", "vuQglJb", "sgsBv", "ovlLw", "isRecentVisibilityEventInvoked", "Lkotlinx/coroutines/IDClkQ0;", "iSYsk6K", "Lkotlinx/coroutines/IDClkQ0;", "recentsJob", "eeGvX4e", "cleanedAccountNumber", "p6iT88D", "AAnYcst", "RFQ3AA8", "MY3jR", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EBDViewModel extends AndroidViewModel {
    public static final int wF4dOnYr = 8;

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public boolean isIFSCVerified;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public boolean isVerifiedAPICalled;

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public boolean isBackspaceClickedOnAccountNumber;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public AfGFIA accountProvider;

    /* JADX INFO: renamed from: cYUiV, reason: from kotlin metadata */
    public AfGFIA showNoBankError;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public final com.paytm.android.ebd.utils.SFMiYa ifscState;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public boolean verifyIfscCAlledFromBottomSheet;

    /* JADX INFO: renamed from: dUMDR3, reason: from kotlin metadata */
    public final AfGFIA ifscLiveData;

    /* JADX INFO: renamed from: e6J7pX, reason: from kotlin metadata */
    public final Qq2TyU2J chatsList;

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public String spaceFormattedAccountNumber;

    /* JADX INFO: renamed from: fUgw8K, reason: from kotlin metadata */
    public final Qq2TyU2J favError;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final O3.RFQ3AA8 communicator;

    /* JADX INFO: renamed from: fhDfH, reason: from kotlin metadata */
    public AfGFIA ifscCopyPaste;

    /* JADX INFO: renamed from: fuOP47Cb, reason: from kotlin metadata */
    public final Lazy recentsCustomTypesSet;

    /* JADX INFO: renamed from: gCEutX, reason: from kotlin metadata */
    public final com.paytm.android.ebd.utils.SFMiYa copyPasteBannerVisibility;

    /* JADX INFO: renamed from: gWHlGdCk, reason: from kotlin metadata */
    public AfGFIA isValidIfscAndAccountFlow;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final K3.MY3jR prefs;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public final ZKBAd openEASScreenLiveData;

    /* JADX INFO: renamed from: hPPIn, reason: from kotlin metadata */
    public boolean isBackspaceClickedOnIFSC;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public boolean hadFocusOnPause;

    /* JADX INFO: renamed from: iAc5tE, reason: from kotlin metadata */
    public AfGFIA showLoader;

    /* JADX INFO: renamed from: iKLSkMU1, reason: from kotlin metadata */
    public final AfGFIA bankNameLiveData;

    /* JADX INFO: renamed from: iSYsk6K, reason: from kotlin metadata */
    public IDClkQ0 recentsJob;

    /* JADX INFO: renamed from: j22Ow9vN, reason: from kotlin metadata */
    public final AliKj1I _chatsList;

    /* JADX INFO: renamed from: jG3Kcwxd, reason: from kotlin metadata */
    public AfGFIA copiedTextBs;

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public boolean isNumericPad;

    /* JADX INFO: renamed from: jjhZYMmG, reason: from kotlin metadata */
    public AfGFIA showFindIfscBtn;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public String vpaStateApiResponseCode;

    /* JADX INFO: renamed from: kTQyJgB, reason: from kotlin metadata */
    public boolean allowFieldChangesFromApi;

    /* JADX INFO: renamed from: lMYBjm1Z, reason: from kotlin metadata */
    public AfGFIA accNoCopyPaste;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public String payeeName;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public boolean isIfscEdited;

    /* JADX INFO: renamed from: mmRtg, reason: from kotlin metadata */
    public boolean isVpaVerifiedReceiverName;

    /* JADX INFO: renamed from: n9X1Hwmn, reason: from kotlin metadata */
    public final AliKj1I _favError;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public AfGFIA _openEASScreenLiveData;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: pJRO5, reason: from kotlin metadata */
    public final AfGFIA isCopyPasteNewBannerVisible;

    /* JADX INFO: renamed from: pLwVUFgf, reason: from kotlin metadata */
    public AfGFIA copiedTextFormatted;

    /* JADX INFO: renamed from: pl7gz, reason: from kotlin metadata */
    public final AfGFIA accountNumberLiveData;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public final UjGBKKw ioDispatcher;

    /* JADX INFO: renamed from: qIFPdAS, reason: from kotlin metadata */
    public final AfGFIA receiverNameLiveData;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public String bankIfsc;

    /* JADX INFO: renamed from: qfNLGfG, reason: from kotlin metadata */
    public AfGFIA showFindIfscGtm;

    /* JADX INFO: renamed from: rIHX3, reason: from kotlin metadata */
    public final AfGFIA saveDetailsLiveData;

    /* JADX INFO: renamed from: rNBr2J6, reason: from kotlin metadata */
    public AfGFIA isDefaultIfscFlow;

    /* JADX INFO: renamed from: rVVCuD, reason: from kotlin metadata */
    public boolean isValidateVpaApiCallCompleted;

    /* JADX INFO: renamed from: rpQQ1bZ, reason: from kotlin metadata */
    public final Lazy chatChannelProvider;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public String branchName;

    /* JADX INFO: renamed from: t6vEnjR, reason: from kotlin metadata */
    public final AfGFIA copyPasteNewBannerUrl;

    /* JADX INFO: renamed from: tEbMphw, reason: from kotlin metadata */
    public boolean isValidIfsc;

    /* JADX INFO: renamed from: tsE7SX, reason: from kotlin metadata */
    public AfGFIA showBankNameAndOptions;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public int totalCharBeforeCursorEnter;

    /* JADX INFO: renamed from: utI2b6, reason: from kotlin metadata */
    public final AfGFIA accRefIdLiveData;

    /* JADX INFO: renamed from: v89owQ, reason: from kotlin metadata */
    public final ItX6BnZf areRecentAvailable;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final H3.MY3jR configStore;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final com.paytm.android.pd.common.manager.utility.MY3jR utility;

    /* JADX INFO: renamed from: vuQglJb, reason: from kotlin metadata */
    public boolean isRecentVisibilityEventInvoked;

    /* JADX INFO: renamed from: vzUOf, reason: from kotlin metadata */
    public String ifscErrorTypeAnalytics;

    /* JADX INFO: renamed from: w8CBmK, reason: from kotlin metadata */
    public AfGFIA showCopiedTextBox;

    /* JADX INFO: renamed from: x7Pg0Y, reason: from kotlin metadata */
    public AfGFIA showPaste;

    /* JADX INFO: renamed from: xDFeab8G, reason: from kotlin metadata */
    public long timeTakenByValidateAPI;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final J3.MY3jR sessionManager;

    /* JADX INFO: renamed from: xKNXp, reason: from kotlin metadata */
    public AfGFIA showCopyPasteBanner;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public String ifscLabel;

    /* JADX INFO: renamed from: yTL1Gt, reason: from kotlin metadata */
    public AfGFIA showShimmerView;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public AfGFIA ifscApiBankName;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final p583t3.MY3jR ebdRepository;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public final com.paytm.android.ebd.utils.SFMiYa vpaState;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public final p553s3.RFQ3AA8 eszJ2B0a;

        public AAnYcst(p553s3.RFQ3AA8 cjrBankDetails) {
            Intrinsics.checkNotNullParameter(cjrBankDetails, "cjrBankDetails");
            this.eszJ2B0a = cjrBankDetails;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof AAnYcst) && Intrinsics.areEqual(this.eszJ2B0a, ((AAnYcst) obj).eszJ2B0a);
        }

        public final p553s3.RFQ3AA8 eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "UPIIfscVerifyModel(cjrBankDetails=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ EBDViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(EBDViewModel eBDViewModel, Continuation<? super AAnYcst> continuation) {
                super(2, continuation);
                this.this$0 = eBDViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AAnYcst(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.getIsCopyPasteNewBannerVisible().setValue(Boxing.boxBoolean(false));
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ EBDViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(EBDViewModel eBDViewModel, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = eBDViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                String lightImageUrl;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.getIsCopyPasteNewBannerVisible().setValue(Boxing.boxBoolean(true));
                AfGFIA copyPasteNewBannerUrl = this.this$0.getCopyPasteNewBannerUrl();
                String str = "";
                if (!p497q7.LNd998w.akPTh9t().booleanValue() ? (lightImageUrl = this.this$0.configStore.o2Yc6s8().getLightImageUrl()) != null : (lightImageUrl = this.this$0.configStore.o2Yc6s8().getDarkImageUrl()) != null) {
                    str = lightImageUrl;
                }
                copyPasteNewBannerUrl.setValue(str);
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ EBDViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public RFQ3AA8(EBDViewModel eBDViewModel, Continuation<? super RFQ3AA8> continuation) {
                super(2, continuation);
                this.this$0 = eBDViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new RFQ3AA8(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.getCopyPasteBannerVisibility().setValue(Boxing.boxBoolean(Intrinsics.areEqual(this.this$0.getIsCopyPasteNewBannerVisible().getValue(), Boxing.boxBoolean(true))));
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public GU39Hcg(Continuation<? super GU39Hcg> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EBDViewModel.this.new GU39Hcg(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:42:0x010c, code lost:
        
            if (kotlinx.coroutines.HicDZW.dUI84(r2, r4, r16) == r1) goto L43;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r17) {
            /*
                Method dump skipped, instruction units count: 274
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.ebd.viewmodel.EBDViewModel.GU39Hcg.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((GU39Hcg) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends SuspendLambda implements Function2 {
        final /* synthetic */ MPCChatChannel $channel;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HicDZW(MPCChatChannel mPCChatChannel, Continuation<? super HicDZW> continuation) {
            super(2, continuation);
            this.$channel = mPCChatChannel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EBDViewModel.this.new HicDZW(this.$channel, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x006f, code lost:
        
            if (r12.emit(r1, r11) == r0) goto L22;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r11.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L21
                if (r1 == r3) goto L1c
                if (r1 != r2) goto L14
                kotlin.ResultKt.throwOnFailure(r12)
                r10 = r11
                goto L99
            L14:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r0)
                throw r12
            L1c:
                kotlin.ResultKt.throwOnFailure(r12)
                r10 = r11
                goto L4d
            L21:
                kotlin.ResultKt.throwOnFailure(r12)
                com.paytm.android.ebd.viewmodel.EBDViewModel r12 = com.paytm.android.ebd.viewmodel.EBDViewModel.this
                O3.RFQ3AA8 r4 = com.paytm.android.ebd.viewmodel.EBDViewModel.pRC4y(r12)
                net.one97.paytm.common.entity.chat.content.model.MPCChatChannel r12 = r11.$channel
                java.util.List r5 = kotlin.collections.CollectionsKt.listOf(r12)
                net.one97.paytm.common.entity.chat.content.model.MPCChatChannel r12 = r11.$channel
                boolean r12 = r12.isPinned
                if (r12 == 0) goto L3a
                net.one97.paytm.common.entity.chat.content.model.PinUnpinOperation r12 = net.one97.paytm.common.entity.chat.content.model.PinUnpinOperation.UNPIN
            L38:
                r6 = r12
                goto L3d
            L3a:
                net.one97.paytm.common.entity.chat.content.model.PinUnpinOperation r12 = net.one97.paytm.common.entity.chat.content.model.PinUnpinOperation.PIN
                goto L38
            L3d:
                com.paytm.network.CJRCommonNetworkCall$VerticalId r7 = com.paytm.network.CJRCommonNetworkCall.VerticalId.PAYTM_DISCOVERY
                r11.label = r3
                java.lang.String r8 = "to_bank_ebd_2"
                java.lang.String r9 = "ebd_recents"
                r10 = r11
                java.lang.Object r12 = r4.kOOHmYh(r5, r6, r7, r8, r9, r10)
                if (r12 != r0) goto L4d
                goto L71
            L4d:
                java.lang.Boolean r12 = (java.lang.Boolean) r12
                boolean r12 = r12.booleanValue()
                if (r12 != 0) goto L72
                com.paytm.android.ebd.viewmodel.EBDViewModel r12 = com.paytm.android.ebd.viewmodel.EBDViewModel.this
                kotlinx.coroutines.flow.AliKj1I r12 = com.paytm.android.ebd.viewmodel.EBDViewModel.bbHLTg0(r12)
                com.paytm.android.ebd.viewmodel.EBDViewModel r1 = com.paytm.android.ebd.viewmodel.EBDViewModel.this
                H3.MY3jR r1 = com.paytm.android.ebd.viewmodel.EBDViewModel.n40GqHTQ(r1)
                int r1 = r1.oZ7qYn()
                java.lang.Integer r1 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r1)
                r10.label = r2
                java.lang.Object r12 = r12.emit(r1, r11)
                if (r12 != r0) goto L99
            L71:
                return r0
            L72:
                net.one97.paytm.common.entity.chat.content.model.MPCChatChannel r12 = r10.$channel
                boolean r12 = r12.isPinned
                if (r12 != 0) goto L99
                com.paytm.android.ebd.viewmodel.EBDViewModel r12 = com.paytm.android.ebd.viewmodel.EBDViewModel.this
                H3.MY3jR r12 = com.paytm.android.ebd.viewmodel.EBDViewModel.n40GqHTQ(r12)
                I3.GU39Hcg r12 = r12.yxejkub()
                java.lang.Boolean r12 = r12.getIsEnable()
                java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
                boolean r12 = kotlin.jvm.internal.Intrinsics.areEqual(r12, r0)
                if (r12 == 0) goto L99
                com.paytm.android.ebd.viewmodel.EBDViewModel r12 = com.paytm.android.ebd.viewmodel.EBDViewModel.this
                com.paytm.android.pd.common.manager.utility.MY3jR r12 = com.paytm.android.ebd.viewmodel.EBDViewModel.p5ixf7A(r12)
                r12.mTWLV()
            L99:
                kotlin.Unit r12 = kotlin.Unit.INSTANCE
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.ebd.viewmodel.EBDViewModel.HicDZW.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((HicDZW) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends SuspendLambda implements Function2 {
        final /* synthetic */ String $ifsc;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JQAVH(String str, Continuation<? super JQAVH> continuation) {
            super(2, continuation);
            this.$ifsc = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EBDViewModel.this.new JQAVH(this.$ifsc, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                p583t3.MY3jR mY3jR = EBDViewModel.this.ebdRepository;
                String str = this.$ifsc;
                this.label = 1;
                obj = mY3jR.aXYSYCVY(str, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            com.paytm.android.pd.common.network.N1vNRFSd n1vNRFSd = (com.paytm.android.pd.common.network.N1vNRFSd) obj;
            if (n1vNRFSd instanceof com.paytm.android.pd.common.network.N1vNRFSd.AAnYcst) {
                p553s3.RFQ3AA8 rfq3aa8 = (p553s3.RFQ3AA8) ((com.paytm.android.pd.common.network.N1vNRFSd.AAnYcst) n1vNRFSd).eszJ2B0a();
                EBDViewModel.this.p9kPGd("IFSC validated successfully " + rfq3aa8);
                EBDViewModel.this.ifscState.postValue(q3.N1vNRFSd.MY3jR.osx7Pl0E(p493q3.N1vNRFSd.ivfTYNl, new AAnYcst(rfq3aa8), false, 2, null));
            } else {
                if (!(n1vNRFSd instanceof com.paytm.android.pd.common.network.N1vNRFSd.MY3jR)) {
                    throw new NoWhenBranchMatchedException();
                }
                com.paytm.android.pd.common.network.N1vNRFSd.MY3jR mY3jR2 = (com.paytm.android.pd.common.network.N1vNRFSd.MY3jR) n1vNRFSd;
                EBDViewModel.this.p9kPGd("Error validating IFSC: " + mY3jR2.eLbhX59K());
                if (Intrinsics.areEqual(mY3jR2.eszJ2B0a(), SFMiYa.NETWORK_ERROR_CODE)) {
                    EBDViewModel.this.eexffCIX(true);
                } else {
                    EBDViewModel.this.ifscState.postValue(q3.N1vNRFSd.MY3jR.aXYSYCVY(p493q3.N1vNRFSd.ivfTYNl, new com.paytm.android.ebd.utils.MY3jR(mY3jR2.eszJ2B0a(), "Error validating IFSC: " + mY3jR2.eLbhX59K()), false, 2, null));
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((JQAVH) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class LNd998w {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[p493q3.RFQ3AA8.values().length];
            try {
                iArr[p493q3.RFQ3AA8.BANK_ACCOUNT_NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p493q3.RFQ3AA8.BANK_NAME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[p493q3.RFQ3AA8.IFSC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[p493q3.RFQ3AA8.RECEIVER_NAME.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[p493q3.RFQ3AA8.SAVE_DETAILS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI extends SuspendLambda implements Function2 {
        final /* synthetic */ String $verificationType;
        final /* synthetic */ String $vpa;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements p583t3.MY3jR.InterfaceC2254MY3jR {
            public final /* synthetic */ String aXYSYCVY;
            public final /* synthetic */ EBDViewModel eszJ2B0a;

            public MY3jR(EBDViewModel eBDViewModel, String str) {
                this.eszJ2B0a = eBDViewModel;
                this.aXYSYCVY = str;
            }

            @Override // p583t3.MY3jR.InterfaceC2254MY3jR
            public void aXYSYCVY(com.paytm.android.ebd.utils.MY3jR mY3jR) {
                NetworkResponse networkResponse;
                this.eszJ2B0a.lOS5q(System.currentTimeMillis() - this.eszJ2B0a.getTimeTakenByValidateAPI());
                this.eszJ2B0a.vZVj6pRS(true);
                if (mY3jR != null) {
                    mY3jR.setValue(this.aXYSYCVY);
                }
                Integer numValueOf = null;
                this.eszJ2B0a.vpaState.postValue(q3.N1vNRFSd.MY3jR.aXYSYCVY(p493q3.N1vNRFSd.ivfTYNl, mY3jR, false, 2, null));
                EBDViewModel eBDViewModel = this.eszJ2B0a;
                if (mY3jR != null && (networkResponse = mY3jR.networkResponse) != null) {
                    numValueOf = Integer.valueOf(networkResponse.statusCode);
                }
                eBDViewModel.hvhb3(String.valueOf(numValueOf));
                if (Intrinsics.areEqual(this.aXYSYCVY, "bank")) {
                    this.eszJ2B0a.x2wCHV(true);
                }
            }

            @Override // p583t3.MY3jR.InterfaceC2254MY3jR
            public void eLbhX59K() {
                this.eszJ2B0a.lOS5q(System.currentTimeMillis() - this.eszJ2B0a.getTimeTakenByValidateAPI());
                this.eszJ2B0a.eexffCIX(false);
                if (Intrinsics.areEqual(this.aXYSYCVY, "bank")) {
                    this.eszJ2B0a.x2wCHV(true);
                }
                this.eszJ2B0a.vpaState.postValue(q3.N1vNRFSd.MY3jR.aXYSYCVY(p493q3.N1vNRFSd.ivfTYNl, null, false, 2, null));
            }

            @Override // p583t3.MY3jR.InterfaceC2254MY3jR
            public void eszJ2B0a(IJRPaytmDataModel iJRPaytmDataModel) {
                this.eszJ2B0a.lOS5q(System.currentTimeMillis() - this.eszJ2B0a.getTimeTakenByValidateAPI());
                this.eszJ2B0a.vZVj6pRS(true);
                ValidateVpaResponse validateVpaResponseRjljd6i = this.eszJ2B0a.ebdRepository.rjljd6i(iJRPaytmDataModel);
                if (validateVpaResponseRjljd6i != null) {
                    String respCode = validateVpaResponseRjljd6i.getRespCode();
                    if (respCode == null) {
                        respCode = "";
                    }
                    String str = respCode;
                    this.eszJ2B0a.hvhb3(str);
                    if (StringsKt.equals(validateVpaResponseRjljd6i.getStatus(), "success", true) && StringsKt.equals("0", str, true)) {
                        ValidateVpaRespDetails respDetails = validateVpaResponseRjljd6i.getRespDetails();
                        String strCeTXybVl = com.paytm.android.ebd.utils.HicDZW.ceTXybVl(respDetails != null ? respDetails.getName() : null);
                        this.eszJ2B0a.vpaState.postValue(q3.N1vNRFSd.MY3jR.osx7Pl0E(p493q3.N1vNRFSd.ivfTYNl, new p493q3.W7Cnq5(strCeTXybVl.length() == 0 ? 1 : 0, strCeTXybVl, str, "", null, null, null, false, this.aXYSYCVY), false, 2, null));
                    } else if (Intrinsics.areEqual("37", str)) {
                        this.eszJ2B0a.vpaState.postValue(q3.N1vNRFSd.MY3jR.osx7Pl0E(p493q3.N1vNRFSd.ivfTYNl, new p493q3.W7Cnq5(1, "", str, "", null, null, null, false, this.aXYSYCVY), false, 2, null));
                    } else {
                        this.eszJ2B0a.vpaState.postValue(q3.N1vNRFSd.MY3jR.osx7Pl0E(p493q3.N1vNRFSd.ivfTYNl, new p493q3.W7Cnq5(2, "", str, "", null, null, null, false, this.aXYSYCVY), false, 2, null));
                    }
                }
                if (Intrinsics.areEqual(this.aXYSYCVY, "bank")) {
                    this.eszJ2B0a.x2wCHV(true);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Lx1jI(String str, String str2, Continuation<? super Lx1jI> continuation) {
            super(2, continuation);
            this.$vpa = str;
            this.$verificationType = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EBDViewModel.this.new Lx1jI(this.$vpa, this.$verificationType, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                p583t3.MY3jR mY3jR = EBDViewModel.this.ebdRepository;
                String str = this.$vpa;
                MY3jR mY3jR2 = new MY3jR(EBDViewModel.this, this.$verificationType);
                this.label = 1;
                if (mY3jR.eLbhX59K(str, "", "AddBankAccountOrUPI", mY3jR2, this) == coroutine_suspended) {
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
            return ((Lx1jI) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends SuspendLambda implements Function3 {
            /* synthetic */ Object L$0;
            /* synthetic */ Object L$1;
            int label;
            final /* synthetic */ EBDViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(EBDViewModel eBDViewModel, Continuation<? super AAnYcst> continuation) {
                super(3, continuation);
                this.this$0 = eBDViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                p614u3.MY3jR mY3jR = (p614u3.MY3jR) this.L$0;
                p614u3.MY3jR mY3jR2 = (p614u3.MY3jR) this.L$1;
                if (mY3jR != null || mY3jR2 == null) {
                    return null;
                }
                return new u3.MY3jR.AAnYcst(this.this$0.utility.getString(VI3TfJlk.ebd_recent_chats));
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(p614u3.MY3jR mY3jR, p614u3.MY3jR mY3jR2, Continuation<? super p614u3.MY3jR> continuation) {
                AAnYcst aAnYcst = new AAnYcst(this.this$0, continuation);
                aAnYcst.L$0 = mY3jR;
                aAnYcst.L$1 = mY3jR2;
                return aAnYcst.invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class LNd998w implements kotlinx.coroutines.flow.HicDZW {
            public final /* synthetic */ kotlinx.coroutines.flow.HicDZW njNibPNp;
            public final /* synthetic */ EBDViewModel vo5p9AUA;

            /* JADX INFO: compiled from: Obfuscated */
            public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
                public final /* synthetic */ kotlinx.coroutines.flow.JQAVH njNibPNp;
                public final /* synthetic */ EBDViewModel vo5p9AUA;

                /* JADX INFO: renamed from: com.paytm.android.ebd.viewmodel.EBDViewModel$N1vNRFSd$LNd998w$MY3jR$MY3jR, reason: collision with other inner class name */
                public static final class C1071MY3jR extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public C1071MY3jR(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return MY3jR.this.emit(null, this);
                    }
                }

                public MY3jR(kotlinx.coroutines.flow.JQAVH jqavh, EBDViewModel eBDViewModel) {
                    this.njNibPNp = jqavh;
                    this.vo5p9AUA = eBDViewModel;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.JQAVH
                public final Object emit(Object obj, Continuation continuation) {
                    C1071MY3jR c1071MY3jR;
                    if (continuation instanceof C1071MY3jR) {
                        c1071MY3jR = (C1071MY3jR) continuation;
                        int i10 = c1071MY3jR.label;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c1071MY3jR.label = i10 - Integer.MIN_VALUE;
                        } else {
                            c1071MY3jR = new C1071MY3jR(continuation);
                        }
                    } else {
                        c1071MY3jR = new C1071MY3jR(continuation);
                    }
                    Object obj2 = c1071MY3jR.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i11 = c1071MY3jR.label;
                    if (i11 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        kotlinx.coroutines.flow.JQAVH jqavh = this.njNibPNp;
                        CWlPQz9u cWlPQz9uELbhX59K = Kuh1mAB7.eLbhX59K(Kuh1mAB7.zDWsfFRp((CWlPQz9u) obj, new MY3jR(this.vo5p9AUA, null)), null, new AAnYcst(this.vo5p9AUA, null), 1, null);
                        c1071MY3jR.label = 1;
                        if (jqavh.emit(cWlPQz9uELbhX59K, c1071MY3jR) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }

            public LNd998w(kotlinx.coroutines.flow.HicDZW hicDZW, EBDViewModel eBDViewModel) {
                this.njNibPNp = hicDZW;
                this.vo5p9AUA = eBDViewModel;
            }

            @Override // kotlinx.coroutines.flow.HicDZW
            public Object collect(kotlinx.coroutines.flow.JQAVH jqavh, Continuation continuation) {
                Object objCollect = this.njNibPNp.collect(new MY3jR(jqavh, this.vo5p9AUA), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ EBDViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(EBDViewModel eBDViewModel, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = eBDViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                MY3jR mY3jR = new MY3jR(this.this$0, continuation);
                mY3jR.L$0 = obj;
                return mY3jR;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                MPCChatChannel mPCChatChannel = (MPCChatChannel) this.L$0;
                return new p614u3.MY3jR.C2276MY3jR(mPCChatChannel, this.this$0.eGN7m5(mPCChatChannel.lastMessage), this.this$0.utility.eLbhX59K(mPCChatChannel.channelName));
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(MPCChatChannel mPCChatChannel, Continuation<? super p614u3.MY3jR.C2276MY3jR> continuation) {
                return ((MY3jR) create(mPCChatChannel, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ EBDViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public RFQ3AA8(EBDViewModel eBDViewModel, Continuation<? super RFQ3AA8> continuation) {
                super(2, continuation);
                this.this$0 = eBDViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                RFQ3AA8 rfq3aa8 = new RFQ3AA8(this.this$0, continuation);
                rfq3aa8.L$0 = obj;
                return rfq3aa8;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CWlPQz9u cWlPQz9u, Continuation<? super Unit> continuation) {
                return ((RFQ3AA8) create(cWlPQz9u, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    CWlPQz9u cWlPQz9u = (CWlPQz9u) this.L$0;
                    AliKj1I aliKj1I = this.this$0._chatsList;
                    this.label = 1;
                    if (aliKj1I.emit(cWlPQz9u, this) == coroutine_suspended) {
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
        }

        public N1vNRFSd(Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            N1vNRFSd n1vNRFSd = EBDViewModel.this.new N1vNRFSd(continuation);
            n1vNRFSd.L$0 = obj;
            return n1vNRFSd;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.HicDZW hicDZWEszJ2B0a = androidx.paging.XbU7b.eszJ2B0a(new LNd998w(EBDViewModel.this.kYt7w().eLbhX59K(), EBDViewModel.this), (QLaNltKD) this.L$0);
                RFQ3AA8 rfq3aa8 = new RFQ3AA8(EBDViewModel.this, null);
                this.label = 1;
                if (kotlinx.coroutines.flow.Lx1jI.qLLw0g(hicDZWEszJ2B0a, rfq3aa8, this) == coroutine_suspended) {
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
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $accNo;
        final /* synthetic */ String $bankName;
        final /* synthetic */ String $ifsc;
        final /* synthetic */ String $receiverName;
        int label;
        final /* synthetic */ EBDViewModel this$0;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ ChatMTResult<ChatBankBeneficiaryWithAccRefId> $result;
            int label;
            final /* synthetic */ EBDViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(ChatMTResult<ChatBankBeneficiaryWithAccRefId> chatMTResult, EBDViewModel eBDViewModel, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$result = chatMTResult;
                this.this$0 = eBDViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.$result, this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    String accRefId = ((ChatBankBeneficiaryWithAccRefId) ((ChatMTResult.Success) this.$result).getData()).getAccRefId();
                    ((ChatBankBeneficiaryWithAccRefId) ((ChatMTResult.Success) this.$result).getData()).getMaskedAccNumber();
                    ((ChatBankBeneficiaryWithAccRefId) ((ChatMTResult.Success) this.$result).getData()).getIfsc();
                    ((ChatBankBeneficiaryWithAccRefId) ((ChatMTResult.Success) this.$result).getData()).getBankName();
                    ((ChatBankBeneficiaryWithAccRefId) ((ChatMTResult.Success) this.$result).getData()).getName();
                    this.this$0.ziEMq(accRefId);
                    this.this$0._openEASScreenLiveData.postValue(Boxing.boxBoolean(true));
                    p583t3.MY3jR mY3jR = this.this$0.ebdRepository;
                    BankChatPayeeUser bankChatPayeeUser = new BankChatPayeeUser(((ChatBankBeneficiaryWithAccRefId) ((ChatMTResult.Success) this.$result).getData()).getAccRefId(), ((ChatBankBeneficiaryWithAccRefId) ((ChatMTResult.Success) this.$result).getData()).getBankName(), ((ChatBankBeneficiaryWithAccRefId) ((ChatMTResult.Success) this.$result).getData()).getAccRefId(), ((ChatBankBeneficiaryWithAccRefId) ((ChatMTResult.Success) this.$result).getData()).getMaskedAccNumber(), ((ChatBankBeneficiaryWithAccRefId) ((ChatMTResult.Success) this.$result).getData()).getName(), null, null, ((ChatBankBeneficiaryWithAccRefId) ((ChatMTResult.Success) this.$result).getData()).getIfsc(), null, null);
                    EPCChannelFishnetOptions ePCChannelFishnetOptions = EPCChannelFishnetOptions.EXISTING;
                    this.label = 1;
                    obj = mY3jR.qLLw0g(bankChatPayeeUser, ePCChannelFishnetOptions, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                EPCChannelFishnetResult ePCChannelFishnetResult = (EPCChannelFishnetResult) obj;
                p463p3.MY3jR.aXYSYCVY(this.this$0.context, "to_bank_ebd_2", "ebd_registerBnf_called", "mt_p2p_ebd", "accref_id_found ", "", String.valueOf(ePCChannelFishnetResult != EPCChannelFishnetResult.NOT_IN_ROLLOUT), String.valueOf(ePCChannelFishnetResult == EPCChannelFishnetResult.SUCCESS), "");
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(String str, String str2, String str3, String str4, EBDViewModel eBDViewModel, Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
            this.$accNo = str;
            this.$ifsc = str2;
            this.$bankName = str3;
            this.$receiverName = str4;
            this.this$0 = eBDViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new W7Cnq5(this.$accNo, this.$ifsc, this.$bankName, this.$receiverName, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                p583t3.MY3jR mY3jR = this.this$0.ebdRepository;
                ChatBankBeneficiary chatBankBeneficiary = new ChatBankBeneficiary(this.$accNo, this.$ifsc, this.$bankName, this.$receiverName, null);
                this.label = 1;
                obj = mY3jR.eszJ2B0a(chatBankBeneficiary, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            ChatMTResult chatMTResult = (ChatMTResult) obj;
            if (chatMTResult instanceof ChatMTResult.Error) {
                ChatMTResult.Error error = (ChatMTResult.Error) chatMTResult;
                error.getErrorMessage();
                p463p3.MY3jR.aXYSYCVY(this.this$0.context, "to_bank_ebd_2", "ebd_registerBnf_called", "mt_p2p_ebd", "error_found ", String.valueOf(error.getErrorCode()), "N/A", "N/A", "");
                O3.RFQ3AA8 rfq3aa8 = this.this$0.communicator;
                Context context = this.this$0.context;
                String errorMessage = error.getErrorMessage();
                if (errorMessage == null) {
                    errorMessage = "Error";
                }
                rfq3aa8.sMxPLer(context, errorMessage, "AddBankAccount", "fetchAccRefIdFromChat", Boxing.boxInt(error.getErrorCode()));
                this.this$0.ziEMq(null);
                this.this$0._openEASScreenLiveData.postValue(Boxing.boxBoolean(true));
            } else {
                if (!(chatMTResult instanceof ChatMTResult.Success)) {
                    throw new NoWhenBranchMatchedException();
                }
                kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this.this$0), null, null, new MY3jR(chatMTResult, this.this$0, null), 3, null);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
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
            return EBDViewModel.this.new XbU7b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            EBDViewModel.this._openEASScreenLiveData.postValue(Boxing.boxBoolean(true));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EBDViewModel(Context context, Application application, H3.MY3jR configStore, K3.MY3jR prefs, p583t3.MY3jR ebdRepository, J3.MY3jR sessionManager, O3.RFQ3AA8 communicator, com.paytm.android.pd.common.manager.utility.MY3jR utility, UjGBKKw ioDispatcher) {
        super(application);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(configStore, "configStore");
        Intrinsics.checkNotNullParameter(prefs, "prefs");
        Intrinsics.checkNotNullParameter(ebdRepository, "ebdRepository");
        Intrinsics.checkNotNullParameter(sessionManager, "sessionManager");
        Intrinsics.checkNotNullParameter(communicator, "communicator");
        Intrinsics.checkNotNullParameter(utility, "utility");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        this.context = context;
        this.configStore = configStore;
        this.prefs = prefs;
        this.ebdRepository = ebdRepository;
        this.sessionManager = sessionManager;
        this.communicator = communicator;
        this.utility = utility;
        this.ioDispatcher = ioDispatcher;
        this.vpaState = new com.paytm.android.ebd.utils.SFMiYa();
        this.ifscState = new com.paytm.android.ebd.utils.SFMiYa();
        this.accountProvider = new AfGFIA();
        this.ifscApiBankName = new AfGFIA(null);
        Boolean bool = Boolean.FALSE;
        AfGFIA afGFIA = new AfGFIA(bool);
        this._openEASScreenLiveData = afGFIA;
        this.openEASScreenLiveData = afGFIA;
        this.isNumericPad = true;
        this.showBankNameAndOptions = new AfGFIA(bool);
        this.isDefaultIfscFlow = new AfGFIA(bool);
        this.isValidIfscAndAccountFlow = new AfGFIA(bool);
        this.showLoader = new AfGFIA(bool);
        this.showFindIfscBtn = new AfGFIA(bool);
        this.allowFieldChangesFromApi = true;
        this.showFindIfscGtm = new AfGFIA(bool);
        int i10 = 511;
        DefaultConstructorMarker defaultConstructorMarker = null;
        String str = null;
        CharSequence charSequence = null;
        boolean z10 = false;
        String str2 = null;
        Boolean bool2 = null;
        String str3 = null;
        boolean z11 = false;
        boolean z12 = false;
        boolean z13 = false;
        this.bankNameLiveData = new AfGFIA(new RFQ3AA8(str, charSequence, z10, str2, bool2, str3, z11, z12, z13, i10, defaultConstructorMarker));
        this.accountNumberLiveData = new AfGFIA(new RFQ3AA8(str, charSequence, z10, str2, bool2, str3, z11, z12, z13, i10, defaultConstructorMarker));
        this.ifscLiveData = new AfGFIA(new RFQ3AA8(str, charSequence, z10, str2, bool2, str3, z11, z12, z13, i10, defaultConstructorMarker));
        this.accRefIdLiveData = new AfGFIA(new RFQ3AA8(str, charSequence, z10, str2, bool2, str3, z11, z12, z13, i10, defaultConstructorMarker));
        this.receiverNameLiveData = new AfGFIA(new RFQ3AA8(str, charSequence, z10, str2, bool2, str3, z11, z12, z13, i10, defaultConstructorMarker));
        this.saveDetailsLiveData = new AfGFIA(new RFQ3AA8(str, charSequence, z10, str2, bool2, str3, z11, z12, z13, i10, defaultConstructorMarker));
        this.copiedTextBs = new AfGFIA("");
        this.copiedTextFormatted = new AfGFIA();
        Boolean bool3 = Boolean.TRUE;
        this.showPaste = new AfGFIA(bool3);
        this.accNoCopyPaste = new AfGFIA(null);
        this.ifscCopyPaste = new AfGFIA(null);
        this.showCopyPasteBanner = new AfGFIA(bool3);
        this.showCopiedTextBox = new AfGFIA(bool);
        this.showShimmerView = new AfGFIA(bool);
        this.showNoBankError = new AfGFIA(bool);
        this.areRecentAvailable = FsJiNjAN.eszJ2B0a(bool);
        this.isCopyPasteNewBannerVisible = new AfGFIA(bool);
        this.copyPasteNewBannerUrl = new AfGFIA("");
        this.copyPasteBannerVisibility = new com.paytm.android.ebd.utils.SFMiYa();
        this.recentsCustomTypesSet = LazyKt.lazy(new Function0() { // from class: com.paytm.android.ebd.viewmodel.MY3jR
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return EBDViewModel.cC1u7(this.njNibPNp);
            }
        });
        this.chatChannelProvider = LazyKt.lazy(new Function0() { // from class: com.paytm.android.ebd.viewmodel.AAnYcst
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return EBDViewModel.kHUok5hr(this.njNibPNp);
            }
        });
        AliKj1I aliKj1IAXYSYCVY = RNKsLmd.aXYSYCVY(1, 0, null, 6, null);
        this._chatsList = aliKj1IAXYSYCVY;
        this.chatsList = aliKj1IAXYSYCVY;
        AliKj1I aliKj1IAXYSYCVY2 = RNKsLmd.aXYSYCVY(0, 0, null, 7, null);
        this._favError = aliKj1IAXYSYCVY2;
        this.favError = aliKj1IAXYSYCVY2;
        fxjjp3L();
        c8t6q();
    }

    public static final Set cC1u7(EBDViewModel eBDViewModel) {
        List<String> customTypes = eBDViewModel.configStore.gbFHS2().getCustomTypes();
        if (customTypes != null) {
            List<String> list = customTypes;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList.add(ChannelCustomType.INSTANCE.custom((String) it2.next()));
            }
            Set set = CollectionsKt.toSet(arrayList);
            if (set != null) {
                return set;
            }
        }
        return SetsKt.setOf(ChannelCustomType.Bank.INSTANCE);
    }

    public static /* synthetic */ void f65E22u(EBDViewModel eBDViewModel, String str, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        eBDViewModel.dPwO8aR(str, z10);
    }

    public static /* synthetic */ void gW1Jxr(EBDViewModel eBDViewModel, String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = "";
        }
        eBDViewModel.fgJ48(str, str2);
    }

    public static final C3.LNd998w kHUok5hr(EBDViewModel eBDViewModel) {
        O3.RFQ3AA8 rfq3aa8 = eBDViewModel.communicator;
        CJRCommonNetworkCall.VerticalId verticalId = CJRCommonNetworkCall.VerticalId.PAYTM_DISCOVERY;
        ChatChannelQuery.Builder builder = new ChatChannelQuery.Builder();
        builder.customTypes = eBDViewModel.lfkSI();
        builder.pageSize = 20;
        builder.enablePlaceholder = true;
        builder.limit = IntCompanionObject.MAX_VALUE;
        builder.shouldFetchLastMessage = true;
        builder.isFromChat = false;
        builder.shouldShowIndianCountryCode = eBDViewModel.configStore.sVizei();
        Unit unit = Unit.INSTANCE;
        return rfq3aa8.asrpyB(verticalId, builder.build());
    }

    public static /* synthetic */ void pVONR3(EBDViewModel eBDViewModel, p493q3.RFQ3AA8 rfq3aa8, Boolean bool, String str, Pair pair, Pair pair2, Boolean bool2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            bool = null;
        }
        if ((i10 & 4) != 0) {
            str = null;
        }
        if ((i10 & 8) != 0) {
            pair = null;
        }
        if ((i10 & 16) != 0) {
            pair2 = null;
        }
        if ((i10 & 32) != 0) {
            bool2 = null;
        }
        eBDViewModel.lyNDS(rfq3aa8, bool, str, pair, pair2, bool2);
    }

    public final ZKBAd aJzbOa5L() {
        return this.ifscState;
    }

    public final void aVvcBYIN(boolean z10) {
        this.isBackspaceClickedOnAccountNumber = z10;
    }

    public final List aaT6EaG() {
        return CollectionsKt.listOf((Object[]) new p493q3.RFQ3AA8[]{p493q3.RFQ3AA8.BANK_ACCOUNT_NUMBER, p493q3.RFQ3AA8.BANK_NAME, p493q3.RFQ3AA8.IFSC, p493q3.RFQ3AA8.RECEIVER_NAME, p493q3.RFQ3AA8.SAVE_DETAILS});
    }

    public final void adXMZ() {
        this.prefs.q1ORKN(System.currentTimeMillis());
    }

    public final void ahGz5t() {
        this.isVerifiedAPICalled = false;
    }

    /* JADX INFO: renamed from: ahxwvx7, reason: from getter */
    public final AfGFIA getCopyPasteNewBannerUrl() {
        return this.copyPasteNewBannerUrl;
    }

    /* JADX INFO: renamed from: b1ka9, reason: from getter */
    public final AfGFIA getIsDefaultIfscFlow() {
        return this.isDefaultIfscFlow;
    }

    public final void bJqVw(boolean z10) {
        this.hadFocusOnPause = z10;
    }

    public final void bx8pGa(String str) {
        this.payeeName = str;
    }

    public final void bxY7oY() {
        this.isIFSCVerified = true;
        String strLAA5v0F = lAA5v0F((String) this.ifscApiBankName.getValue(), this.branchName);
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) this.ifscLiveData.getValue();
        if (rfq3aa8 != null) {
            rfq3aa8.zPJpxWz(Boolean.FALSE);
            rfq3aa8.q1ORKN(strLAA5v0F);
            rfq3aa8.uTIfLNK0(true);
        }
        iu8f9oI((String) this.ifscApiBankName.getValue());
        com.paytm.android.ebd.utils.HicDZW.egsKh(this.ifscLiveData);
        this.isValidIfsc = true;
        this.ifscErrorTypeAnalytics = (Intrinsics.areEqual(this.isDefaultIfscFlow.getValue(), Boolean.TRUE) && this.isIfscEdited) ? BcXKTU.eszJ2B0a.r1Qlf() : BcXKTU.eszJ2B0a.znIff();
    }

    public final void c8t6q() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), Q5YIo.aXYSYCVY(), null, new GU39Hcg(null), 2, null);
    }

    public final void cD2sVQK(boolean show) {
        this.showShimmerView.setValue(Boolean.valueOf(show));
    }

    /* JADX INFO: renamed from: cS1hSU, reason: from getter */
    public final boolean getAllowFieldChangesFromApi() {
        return this.allowFieldChangesFromApi;
    }

    /* JADX INFO: renamed from: cSLNcU, reason: from getter */
    public final long getTimeTakenByValidateAPI() {
        return this.timeTakenByValidateAPI;
    }

    public final void dPwO8aR(String name, boolean isVpaVerified) {
        this.isVpaVerifiedReceiverName = (name == null || name.length() == 0 || !isVpaVerified) ? false : true;
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) this.receiverNameLiveData.getValue();
        if (rfq3aa8 != null) {
            rfq3aa8.yxejkub(com.paytm.android.ebd.utils.HicDZW.ceTXybVl(name));
        }
        com.paytm.android.ebd.utils.HicDZW.egsKh(this.receiverNameLiveData);
    }

    /* JADX INFO: renamed from: dQccS3, reason: from getter */
    public final AfGFIA getAccountNumberLiveData() {
        return this.accountNumberLiveData;
    }

    public final void dalcauvV(String str) {
        this.ifscLabel = str;
    }

    /* JADX INFO: renamed from: e6rmnLZn, reason: from getter */
    public final AfGFIA getShowLoader() {
        return this.showLoader;
    }

    public final String eeGvX4e() {
        String strReplace$default = StringsKt.replace$default(com.paytm.android.ebd.utils.HicDZW.ceTXybVl(rOicYIrx()), " ", "", false, 4, (Object) null);
        int length = strReplace$default.length() - 1;
        int i10 = 0;
        boolean z10 = false;
        while (i10 <= length) {
            boolean z11 = Intrinsics.compare((int) strReplace$default.charAt(!z10 ? i10 : length), 32) <= 0;
            if (z10) {
                if (!z11) {
                    break;
                }
                length--;
            } else if (z11) {
                i10++;
            } else {
                z10 = true;
            }
        }
        return strReplace$default.subSequence(i10, length + 1).toString();
    }

    public final void eeLOeo0r() {
        boolean zAreEqual = Intrinsics.areEqual(this.isDefaultIfscFlow.getValue(), Boolean.TRUE);
        this.isIFSCVerified = zAreEqual;
        if (zAreEqual) {
            return;
        }
        jU0WYe();
    }

    public final void eexffCIX(boolean showDialog) {
        com.paytm.android.ebd.utils.MY3jR mY3jR = new com.paytm.android.ebd.utils.MY3jR();
        mY3jR.setValue(showDialog ? "NETWORK_ERROR_SHOW_DIALOG" : null);
        mY3jR.setmErrorCode(SFMiYa.NETWORK_ERROR_CODE);
        this.vpaState.postValue(q3.N1vNRFSd.MY3jR.aXYSYCVY(p493q3.N1vNRFSd.ivfTYNl, mY3jR, false, 2, null));
    }

    public final boolean ewis9() {
        String strYwA25jds;
        if (!this.communicator.pGHyP("nonEditableVerifiedName") || (strYwA25jds = ywA25jds()) == null || strYwA25jds.length() == 0 || !this.isVpaVerifiedReceiverName) {
            return true;
        }
        try {
            return new Regex(this.configStore.rD35B()).matches(strYwA25jds);
        } catch (Exception e10) {
            e10.getMessage();
            Ac.HicDZW.zDWsfFRp(e10);
            return false;
        }
    }

    public final void fgJ48(String vpa, String verificationType) {
        Intrinsics.checkNotNullParameter(vpa, "vpa");
        Intrinsics.checkNotNullParameter(verificationType, "verificationType");
        this.vpaState.setValue(q3.N1vNRFSd.MY3jR.zDWsfFRp(p493q3.N1vNRFSd.ivfTYNl, false, 1, null));
        this.allowFieldChangesFromApi = true;
        this.timeTakenByValidateAPI = System.currentTimeMillis();
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), this.ioDispatcher, null, new Lx1jI(vpa, verificationType, null), 2, null);
    }

    public final void fxjjp3L() {
        IDClkQ0 iDClkQ0 = this.recentsJob;
        if (iDClkQ0 == null || (iDClkQ0 != null && iDClkQ0.yxejkub())) {
            this.recentsJob = kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), Q5YIo.aXYSYCVY(), null, new N1vNRFSd(null), 2, null);
        }
    }

    public final void gQqCm(String ifsc) {
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) this.ifscLiveData.getValue();
        if (rfq3aa8 != null) {
            rfq3aa8.yxejkub(com.paytm.android.ebd.utils.HicDZW.ceTXybVl(ifsc));
        }
        com.paytm.android.ebd.utils.HicDZW.egsKh(this.ifscLiveData);
    }

    public final void gSaZIdj(String str) {
        this.branchName = str;
    }

    /* JADX INFO: renamed from: gUh8W, reason: from getter */
    public final AfGFIA getBankNameLiveData() {
        return this.bankNameLiveData;
    }

    /* JADX INFO: renamed from: hLnhOuCL, reason: from getter */
    public final int getTotalCharBeforeCursorEnter() {
        return this.totalCharBeforeCursorEnter;
    }

    /* JADX INFO: renamed from: hOufK, reason: from getter */
    public final ItX6BnZf getAreRecentAvailable() {
        return this.areRecentAvailable;
    }

    public final void hvhb3(String str) {
        this.vpaStateApiResponseCode = str;
    }

    public final void i79wcYC(boolean z10) {
        this.verifyIfscCAlledFromBottomSheet = z10;
    }

    public final void iu8f9oI(String bankName) {
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) this.bankNameLiveData.getValue();
        if (rfq3aa8 != null) {
            rfq3aa8.yxejkub(com.paytm.android.ebd.utils.HicDZW.ceTXybVl(bankName));
        }
        com.paytm.android.ebd.utils.HicDZW.egsKh(this.bankNameLiveData);
    }

    /* JADX INFO: renamed from: j7Fl83, reason: from getter */
    public final ZKBAd getOpenEASScreenLiveData() {
        return this.openEASScreenLiveData;
    }

    /* JADX INFO: renamed from: jG8vLKI, reason: from getter */
    public final AfGFIA getShowCopyPasteBanner() {
        return this.showCopyPasteBanner;
    }

    public final void jHZuq(boolean z10) {
        this.allowFieldChangesFromApi = z10;
    }

    public final void jU0WYe() {
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) this.ifscLiveData.getValue();
        if (rfq3aa8 != null) {
            rfq3aa8.zPJpxWz(Boolean.FALSE);
            rfq3aa8.rjljd6i(null);
            rfq3aa8.uTIfLNK0(false);
        }
        com.paytm.android.ebd.utils.HicDZW.egsKh(this.ifscLiveData);
    }

    public final void jbLylZb7(boolean visible, p493q3.RFQ3AA8... fields) {
        Intrinsics.checkNotNullParameter(fields, "fields");
        for (p493q3.RFQ3AA8 rfq3aa8 : aaT6EaG()) {
            if (ArraysKt.contains(fields, rfq3aa8)) {
                pVONR3(this, rfq3aa8, Boolean.valueOf(visible), null, null, null, null, 60, null);
            } else {
                pVONR3(this, rfq3aa8, Boolean.valueOf(!visible), null, null, null, null, 60, null);
            }
        }
    }

    /* JADX INFO: renamed from: jcL6PiUV, reason: from getter */
    public final com.paytm.android.ebd.utils.SFMiYa getCopyPasteBannerVisibility() {
        return this.copyPasteBannerVisibility;
    }

    public final void jeZdGEk(boolean z10) {
        this.isNumericPad = z10;
    }

    public final ZKBAd kD6QDVn() {
        return this.vpaState;
    }

    public final C3.LNd998w kYt7w() {
        return (C3.LNd998w) this.chatChannelProvider.getValue();
    }

    /* JADX INFO: renamed from: kwniG, reason: from getter */
    public final Qq2TyU2J getChatsList() {
        return this.chatsList;
    }

    /* JADX INFO: renamed from: l7N8t, reason: from getter */
    public final boolean getIsValidIfsc() {
        return this.isValidIfsc;
    }

    public final String lAA5v0F(String bankName, String branchName) {
        String string = bankName != null ? StringsKt.trim((CharSequence) bankName).toString() : null;
        if (string != null && string.length() != 0) {
            String string2 = branchName != null ? StringsKt.trim((CharSequence) branchName).toString() : null;
            if (string2 != null && string2.length() != 0) {
                return (bankName != null ? StringsKt.trim((CharSequence) bankName).toString() : null) + ", " + (branchName != null ? StringsKt.trim((CharSequence) branchName).toString() : null);
            }
        }
        String string3 = bankName != null ? StringsKt.trim((CharSequence) bankName).toString() : null;
        if (string3 == null || string3.length() == 0) {
            String string4 = branchName != null ? StringsKt.trim((CharSequence) branchName).toString() : null;
            if (string4 != null && string4.length() != 0) {
                return String.valueOf(branchName != null ? StringsKt.trim((CharSequence) branchName).toString() : null);
            }
        }
        String string5 = bankName != null ? StringsKt.trim((CharSequence) bankName).toString() : null;
        if (string5 == null || string5.length() == 0) {
            return "";
        }
        String string6 = branchName != null ? StringsKt.trim((CharSequence) branchName).toString() : null;
        if (string6 == null || string6.length() == 0) {
            return String.valueOf(bankName != null ? StringsKt.trim((CharSequence) bankName).toString() : null);
        }
        return "";
    }

    public final p553s3.MY3jR lJEvO(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        return this.ebdRepository.oZ7qYn(bundle);
    }

    /* JADX INFO: renamed from: lLajV96G, reason: from getter */
    public final AfGFIA getAccNoCopyPaste() {
        return this.accNoCopyPaste;
    }

    public final void lOS5q(long j10) {
        this.timeTakenByValidateAPI = j10;
    }

    public final String lRish() {
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) this.accRefIdLiveData.getValue();
        if (rfq3aa8 != null) {
            return rfq3aa8.zDWsfFRp();
        }
        return null;
    }

    public final Set lfkSI() {
        return (Set) this.recentsCustomTypesSet.getValue();
    }

    public final void lyNDS(p493q3.RFQ3AA8 field, Boolean visible, String text, Pair showError, Pair showHelper, Boolean isFieldEnabled) {
        Intrinsics.checkNotNullParameter(field, "field");
        int i10 = LNd998w.eszJ2B0a[field.ordinal()];
        if (i10 == 1) {
            xaBTL6e(this.accountNumberLiveData, visible, text, showError, showHelper, isFieldEnabled);
            return;
        }
        if (i10 == 2) {
            xaBTL6e(this.bankNameLiveData, visible, text, showError, showHelper, isFieldEnabled);
            return;
        }
        if (i10 == 3) {
            xaBTL6e(this.ifscLiveData, visible, text, showError, showHelper, isFieldEnabled);
        } else if (i10 == 4) {
            xaBTL6e(this.receiverNameLiveData, visible, text, showError, showHelper, isFieldEnabled);
        } else {
            if (i10 != 5) {
                return;
            }
            xaBTL6e(this.saveDetailsLiveData, visible, text, showError, showHelper, isFieldEnabled);
        }
    }

    public final p553s3.MY3jR m8rcW6(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        return this.ebdRepository.dUI84(intent);
    }

    public final void m9CVKvQy(int ifscLength, String helperLabel) {
        Intrinsics.checkNotNullParameter(helperLabel, "helperLabel");
        if (ifscLength == 0) {
            this.isIfscEdited = false;
            this.showFindIfscBtn.setValue(Boolean.TRUE);
            eeLOeo0r();
        } else if (ifscLength == 11) {
            this.isIfscEdited = true;
            sjlceay();
        } else {
            this.isIfscEdited = true;
            this.showFindIfscBtn.setValue(Boolean.TRUE);
            vvJ24K(helperLabel);
        }
    }

    public final void mHsPVeZ1(String str) {
        this.bankIfsc = str;
    }

    /* JADX INFO: renamed from: mVdmkF, reason: from getter */
    public final boolean getIsNumericPad() {
        return this.isNumericPad;
    }

    public final void mVyDwN(MPCChatChannel channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new HicDZW(channel, null), 3, null);
    }

    /* JADX INFO: renamed from: mam7B, reason: from getter */
    public final AfGFIA getIsCopyPasteNewBannerVisible() {
        return this.isCopyPasteNewBannerVisible;
    }

    /* JADX INFO: renamed from: mbqfW, reason: from getter */
    public final boolean getHadFocusOnPause() {
        return this.hadFocusOnPause;
    }

    /* JADX INFO: renamed from: mnnFu, reason: from getter */
    public final Qq2TyU2J getFavError() {
        return this.favError;
    }

    /* JADX INFO: renamed from: mpAwBV, reason: from getter */
    public final AfGFIA getIfscApiBankName() {
        return this.ifscApiBankName;
    }

    /* JADX INFO: renamed from: mtvoSHYx, reason: from getter */
    public final String getIfscLabel() {
        return this.ifscLabel;
    }

    /* JADX INFO: renamed from: nMgzJAb, reason: from getter */
    public final AfGFIA getShowNoBankError() {
        return this.showNoBankError;
    }

    public final BankIfscDetails nTsRtF9(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        return this.ebdRepository.oyaOvpOs(intent);
    }

    /* JADX INFO: renamed from: nuVNgEgU, reason: from getter */
    public final AfGFIA getShowBankNameAndOptions() {
        return this.showBankNameAndOptions;
    }

    /* JADX INFO: renamed from: o8XBpFs, reason: from getter */
    public final AfGFIA getCopiedTextBs() {
        return this.copiedTextBs;
    }

    public final void ovlLw(boolean z10) {
        this.isRecentVisibilityEventInvoked = z10;
    }

    public final void p7HVIC(boolean z10) {
        this.isVpaVerifiedReceiverName = z10;
    }

    /* JADX INFO: renamed from: pOWyalWZ, reason: from getter */
    public final String getSpaceFormattedAccountNumber() {
        return this.spaceFormattedAccountNumber;
    }

    public final void puVo4fuE(String errorLabel) {
        Intrinsics.checkNotNullParameter(errorLabel, "errorLabel");
        pVONR3(this, p493q3.RFQ3AA8.IFSC, null, null, new Pair(Boolean.TRUE, errorLabel), new Pair(Boolean.FALSE, null), null, 38, null);
    }

    public final void qIyFhFZs(String errorMessage) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        this.isIFSCVerified = false;
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) this.ifscLiveData.getValue();
        if (rfq3aa8 != null) {
            rfq3aa8.uTIfLNK0(false);
            rfq3aa8.q1ORKN(null);
            rfq3aa8.rjljd6i(errorMessage);
            rfq3aa8.zPJpxWz(Boolean.TRUE);
        }
        com.paytm.android.ebd.utils.HicDZW.egsKh(this.ifscLiveData);
        this.isValidIfsc = false;
    }

    public final void quq9gmL(String ifsc) {
        Intrinsics.checkNotNullParameter(ifsc, "ifsc");
        this.ifscState.setValue(q3.N1vNRFSd.MY3jR.zDWsfFRp(p493q3.N1vNRFSd.ivfTYNl, false, 1, null));
        p9kPGd("verifyIfscCalled");
        this.allowFieldChangesFromApi = true;
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), this.ioDispatcher, null, new JQAVH(ifsc, null), 2, null);
    }

    /* JADX INFO: renamed from: rFPiQv6, reason: from getter */
    public final AfGFIA getReceiverNameLiveData() {
        return this.receiverNameLiveData;
    }

    /* JADX INFO: renamed from: rGuJugJ, reason: from getter */
    public final AfGFIA getAccountProvider() {
        return this.accountProvider;
    }

    public final String rJZoEBN() {
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) this.bankNameLiveData.getValue();
        if (rfq3aa8 != null) {
            return rfq3aa8.zDWsfFRp();
        }
        return null;
    }

    public final boolean rJf1uA1G(String manualIFSC) {
        String str;
        String str2 = this.bankIfsc;
        if (str2 == null || str2.length() == 0 || (str = this.bankIfsc) == null || str.length() != 4 || manualIFSC == null || manualIFSC.length() != 11) {
            return true;
        }
        String strSubstring = manualIFSC.substring(0, 4);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return StringsKt.equals(this.bankIfsc, strSubstring, true);
    }

    public final String rOicYIrx() {
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) this.accountNumberLiveData.getValue();
        if (rfq3aa8 != null) {
            return rfq3aa8.zDWsfFRp();
        }
        return null;
    }

    /* JADX INFO: renamed from: rjEcYLh, reason: from getter */
    public final AfGFIA getShowShimmerView() {
        return this.showShimmerView;
    }

    /* JADX INFO: renamed from: roOlr, reason: from getter */
    public final AfGFIA getShowFindIfscGtm() {
        return this.showFindIfscGtm;
    }

    /* JADX INFO: renamed from: sgsBv, reason: from getter */
    public final boolean getIsRecentVisibilityEventInvoked() {
        return this.isRecentVisibilityEventInvoked;
    }

    public final void sisiEl() {
        this.isRecentVisibilityEventInvoked = false;
    }

    public final void sjlceay() {
        String str;
        if (this.isIFSCVerified) {
            return;
        }
        if (!this.verifyIfscCAlledFromBottomSheet && (str = this.ifscLabel) != null) {
            quq9gmL(str);
        }
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) this.ifscLiveData.getValue();
        if (rfq3aa8 != null) {
            rfq3aa8.zPJpxWz(Boolean.FALSE);
        }
        com.paytm.android.ebd.utils.HicDZW.egsKh(this.ifscLiveData);
    }

    /* JADX INFO: renamed from: smw6jwGK, reason: from getter */
    public final boolean getIsIFSCVerified() {
        return this.isIFSCVerified;
    }

    public final void tsmgBj0M(String str) {
        this.spaceFormattedAccountNumber = str;
    }

    public final EBDConfirmBottomSheetData uGNMI() {
        String strEeGvX4e = eeGvX4e();
        String strRJZoEBN = rJZoEBN();
        String strYgu2r = ygu2r();
        String strYwA25jds = ywA25jds();
        if (strEeGvX4e.length() == 0 || strRJZoEBN == null || strRJZoEBN.length() == 0 || strYgu2r == null || strYgu2r.length() == 0 || strYwA25jds == null || strYwA25jds.length() == 0) {
            return null;
        }
        Boolean bool = (Boolean) this.isDefaultIfscFlow.getValue();
        return new EBDConfirmBottomSheetData(strEeGvX4e, strRJZoEBN, strYgu2r, bool != null ? bool.booleanValue() : false, strYwA25jds, this.isVpaVerifiedReceiverName);
    }

    public final void uahdTd(boolean z10) {
        this.isBackspaceClickedOnIFSC = z10;
    }

    /* JADX INFO: renamed from: um2Aw, reason: from getter */
    public final AfGFIA getIsValidIfscAndAccountFlow() {
        return this.isValidIfscAndAccountFlow;
    }

    public final void vOPeUOp(String numberString) {
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) this.accountNumberLiveData.getValue();
        if (rfq3aa8 != null) {
            rfq3aa8.yxejkub(com.paytm.android.ebd.utils.HicDZW.ceTXybVl(numberString));
        }
        com.paytm.android.ebd.utils.HicDZW.egsKh(this.accountNumberLiveData);
    }

    public final void vX83xAS8(String str) {
        this.ifscErrorTypeAnalytics = str;
    }

    public final void vZVj6pRS(boolean z10) {
        this.isValidateVpaApiCallCompleted = z10;
    }

    public final void vtWRdB6() {
        String strYgu2r;
        String strRJZoEBN;
        String strYwA25jds;
        if (!this.communicator.pGHyP("EBD_REGEISTER_BENEF")) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), Q5YIo.eszJ2B0a(), null, new XbU7b(null), 2, null);
            return;
        }
        String strEeGvX4e = eeGvX4e();
        if (strEeGvX4e.length() == 0 || (strYgu2r = ygu2r()) == null || (strRJZoEBN = rJZoEBN()) == null || (strYwA25jds = ywA25jds()) == null) {
            return;
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new W7Cnq5(strEeGvX4e, strYgu2r, strRJZoEBN, strYwA25jds, this, null), 3, null);
    }

    public final void vvJ24K(String helperLabel) {
        this.isIFSCVerified = false;
        AfGFIA afGFIA = this.isValidIfscAndAccountFlow;
        Boolean bool = Boolean.FALSE;
        afGFIA.setValue(bool);
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) this.ifscLiveData.getValue();
        if (rfq3aa8 != null) {
            rfq3aa8.zPJpxWz(bool);
        }
        ahGz5t();
        RFQ3AA8 rfq3aa9 = (RFQ3AA8) this.ifscLiveData.getValue();
        if (rfq3aa9 != null) {
            rfq3aa9.q1ORKN(helperLabel);
            rfq3aa9.uTIfLNK0(true);
        }
        com.paytm.android.ebd.utils.HicDZW.egsKh(this.ifscLiveData);
        this.isValidIfsc = false;
    }

    /* JADX INFO: renamed from: wbdsoq, reason: from getter */
    public final AfGFIA getShowPaste() {
        return this.showPaste;
    }

    public final void x2wCHV(boolean z10) {
        this.isVerifiedAPICalled = z10;
    }

    public final void xaBTL6e(AfGFIA viewStateLiveData, Boolean visible, String text, Pair showError, Pair showHelper, Boolean isFieldEnabled) {
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) viewStateLiveData.getValue();
        boolean z10 = false;
        if (rfq3aa8 != null) {
            if (text != null && !Intrinsics.areEqual(rfq3aa8.zDWsfFRp(), text)) {
                rfq3aa8.yxejkub(text);
                z10 = true;
            }
            if (visible != null && !Intrinsics.areEqual(Boolean.valueOf(rfq3aa8.oZ7qYn()), visible)) {
                rfq3aa8.mTWLV(visible.booleanValue());
                z10 = true;
            }
            if (showError != null) {
                if (!Intrinsics.areEqual(rfq3aa8.eszJ2B0a(), showError.getSecond())) {
                    rfq3aa8.rjljd6i((String) showError.getSecond());
                    z10 = true;
                }
                if (!Intrinsics.areEqual(rfq3aa8.ivfTYNl(), showError.getFirst())) {
                    rfq3aa8.zPJpxWz((Boolean) showError.getFirst());
                    z10 = true;
                }
            }
            if (showHelper != null) {
                if (!Intrinsics.areEqual(rfq3aa8.aXYSYCVY(), showHelper.getSecond())) {
                    rfq3aa8.q1ORKN((CharSequence) showHelper.getSecond());
                    z10 = true;
                }
                if (rfq3aa8.dUI84() != ((Boolean) showHelper.getFirst()).booleanValue()) {
                    rfq3aa8.uTIfLNK0(((Boolean) showHelper.getFirst()).booleanValue());
                    z10 = true;
                }
            }
            if (isFieldEnabled != null) {
                rfq3aa8.qLLw0g(isFieldEnabled.booleanValue());
                z10 = true;
            }
        }
        if (z10) {
            com.paytm.android.ebd.utils.HicDZW.egsKh(viewStateLiveData);
        }
    }

    /* JADX INFO: renamed from: xh7Miikf, reason: from getter */
    public final AfGFIA getShowCopiedTextBox() {
        return this.showCopiedTextBox;
    }

    /* JADX INFO: renamed from: xtQACAHT, reason: from getter */
    public final AfGFIA getIfscLiveData() {
        return this.ifscLiveData;
    }

    /* JADX INFO: renamed from: yFlnvGrD, reason: from getter */
    public final AfGFIA getShowFindIfscBtn() {
        return this.showFindIfscBtn;
    }

    public final void yTRok27e(int i10) {
        this.totalCharBeforeCursorEnter = i10;
    }

    public final String ygu2r() {
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) this.ifscLiveData.getValue();
        if (rfq3aa8 != null) {
            return rfq3aa8.zDWsfFRp();
        }
        return null;
    }

    /* JADX INFO: renamed from: ytuWpJ, reason: from getter */
    public final AfGFIA getIfscCopyPaste() {
        return this.ifscCopyPaste;
    }

    public final String ywA25jds() {
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) this.receiverNameLiveData.getValue();
        if (rfq3aa8 != null) {
            return rfq3aa8.zDWsfFRp();
        }
        return null;
    }

    public final int zY0gbzI(int ifscLength) {
        if (ifscLength < 0 || ifscLength >= 12) {
            return 0;
        }
        return 11 - ifscLength;
    }

    public final void ziEMq(String accRefId) {
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) this.accRefIdLiveData.getValue();
        if (rfq3aa8 != null) {
            rfq3aa8.yxejkub(com.paytm.android.ebd.utils.HicDZW.ceTXybVl(accRefId));
        }
        com.paytm.android.ebd.utils.HicDZW.egsKh(this.accRefIdLiveData);
    }

    /* JADX INFO: renamed from: zqwV0, reason: from getter */
    public final AfGFIA getCopiedTextFormatted() {
        return this.copiedTextFormatted;
    }

    public final String eGN7m5(LastMessage message) {
        String strQ1ORKN;
        String lowerCase;
        if (message != null && message.getIsHidden()) {
            return "";
        }
        if (!(message instanceof LastMessage.PaymentMessage)) {
            return message instanceof LastMessage.OtherMessage ? ((LastMessage.OtherMessage) message).getPreviewText() : "";
        }
        LastMessage.PaymentMessage paymentMessage = (LastMessage.PaymentMessage) message;
        String strOZ7qYn = com.paytm.android.pd.tomobile.HicDZW.eszJ2B0a.oZ7qYn(paymentMessage.getAmount());
        if (paymentMessage.isSender()) {
            int txnStatus = paymentMessage.getTxnStatus();
            if (txnStatus != 0) {
                strQ1ORKN = txnStatus != 1 ? this.utility.q1ORKN(VI3TfJlk.ebd_last_payment_sent_pending, strOZ7qYn) : this.utility.q1ORKN(VI3TfJlk.ebd_last_payment_sent_failed, strOZ7qYn);
            } else {
                strQ1ORKN = this.utility.q1ORKN(VI3TfJlk.ebd_last_payment_sent_success_re, strOZ7qYn);
            }
        } else {
            int txnStatus2 = paymentMessage.getTxnStatus();
            if (txnStatus2 != 0) {
                strQ1ORKN = txnStatus2 != 1 ? this.utility.q1ORKN(VI3TfJlk.ebd_last_payment_received_pending, strOZ7qYn) : this.utility.q1ORKN(VI3TfJlk.ebd_last_payment_received_failed, strOZ7qYn);
            } else {
                strQ1ORKN = this.utility.q1ORKN(VI3TfJlk.ebd_last_payment_received_success_re, strOZ7qYn);
            }
        }
        com.paytm.android.ebd.utils.RFQ3AA8 rfq3aa8WZvYQ = com.paytm.android.ebd.utils.HicDZW.wZvYQ(paymentMessage.getTxnTimestamp());
        if (rfq3aa8WZvYQ.aXYSYCVY()) {
            lowerCase = this.utility.getString(VI3TfJlk.ebd_at) + " " + rfq3aa8WZvYQ.eszJ2B0a();
        } else if (rfq3aa8WZvYQ.eLbhX59K()) {
            lowerCase = rfq3aa8WZvYQ.eszJ2B0a().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, YXAkFhvmrjl.OoinohIwsIKB);
        } else {
            lowerCase = this.utility.getString(VI3TfJlk.ebd_on) + " " + rfq3aa8WZvYQ.eszJ2B0a();
        }
        return strQ1ORKN + " " + lowerCase;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
        public CharSequence aXYSYCVY;
        public boolean dUI84;
        public boolean eLbhX59K;
        public String eszJ2B0a;
        public Boolean ivfTYNl;
        public boolean oZ7qYn;
        public String osx7Pl0E;
        public boolean rjljd6i;
        public String zDWsfFRp;

        public RFQ3AA8(String str, CharSequence charSequence, boolean z10, String str2, Boolean bool, String str3, boolean z11, boolean z12, boolean z13) {
            this.eszJ2B0a = str;
            this.aXYSYCVY = charSequence;
            this.eLbhX59K = z10;
            this.zDWsfFRp = str2;
            this.ivfTYNl = bool;
            this.osx7Pl0E = str3;
            this.dUI84 = z11;
            this.oZ7qYn = z12;
            this.rjljd6i = z13;
        }

        public final CharSequence aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public final boolean dUI84() {
            return this.eLbhX59K;
        }

        public final String eLbhX59K() {
            return this.osx7Pl0E;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RFQ3AA8)) {
                return false;
            }
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, rfq3aa8.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, rfq3aa8.aXYSYCVY) && this.eLbhX59K == rfq3aa8.eLbhX59K && Intrinsics.areEqual(this.zDWsfFRp, rfq3aa8.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, rfq3aa8.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, rfq3aa8.osx7Pl0E) && this.dUI84 == rfq3aa8.dUI84 && this.oZ7qYn == rfq3aa8.oZ7qYn && this.rjljd6i == rfq3aa8.rjljd6i;
        }

        public final String eszJ2B0a() {
            return this.zDWsfFRp;
        }

        public int hashCode() {
            String str = this.eszJ2B0a;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            CharSequence charSequence = this.aXYSYCVY;
            int iHashCode2 = (((iHashCode + (charSequence == null ? 0 : charSequence.hashCode())) * 31) + Boolean.hashCode(this.eLbhX59K)) * 31;
            String str2 = this.zDWsfFRp;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            Boolean bool = this.ivfTYNl;
            int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
            String str3 = this.osx7Pl0E;
            return ((((((iHashCode4 + (str3 != null ? str3.hashCode() : 0)) * 31) + Boolean.hashCode(this.dUI84)) * 31) + Boolean.hashCode(this.oZ7qYn)) * 31) + Boolean.hashCode(this.rjljd6i);
        }

        public final Boolean ivfTYNl() {
            return this.ivfTYNl;
        }

        public final void mTWLV(boolean z10) {
            this.oZ7qYn = z10;
        }

        public final boolean oZ7qYn() {
            return this.oZ7qYn;
        }

        public final boolean osx7Pl0E() {
            return this.rjljd6i;
        }

        public final void q1ORKN(CharSequence charSequence) {
            this.aXYSYCVY = charSequence;
        }

        public final void qLLw0g(boolean z10) {
            this.rjljd6i = z10;
        }

        public final void rjljd6i(String str) {
            this.zDWsfFRp = str;
        }

        public String toString() {
            String str = this.eszJ2B0a;
            CharSequence charSequence = this.aXYSYCVY;
            return "ViewManagerLiveData(text=" + str + ", helper=" + ((Object) charSequence) + ", isHelperEnabled=" + this.eLbhX59K + ", error=" + this.zDWsfFRp + ", isErrorEnabled=" + this.ivfTYNl + ", hint=" + this.osx7Pl0E + ", isHintEnabled=" + this.dUI84 + ", isVisible=" + this.oZ7qYn + ", isFieldEnabled=" + this.rjljd6i + ")";
        }

        public final void uTIfLNK0(boolean z10) {
            this.eLbhX59K = z10;
        }

        public final void uYRSwDm(String str) {
            this.osx7Pl0E = str;
        }

        public final void yxejkub(String str) {
            this.eszJ2B0a = str;
        }

        public final String zDWsfFRp() {
            return this.eszJ2B0a;
        }

        public final void zPJpxWz(Boolean bool) {
            this.ivfTYNl = bool;
        }

        public /* synthetic */ RFQ3AA8(String str, CharSequence charSequence, boolean z10, String str2, Boolean bool, String str3, boolean z11, boolean z12, boolean z13, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : charSequence, (i10 & 4) != 0 ? false : z10, (i10 & 8) != 0 ? null : str2, (i10 & 16) != 0 ? Boolean.FALSE : bool, (i10 & 32) != 0 ? null : str3, (i10 & 64) != 0 ? false : z11, (i10 & 128) != 0 ? true : z12, (i10 & 256) != 0 ? true : z13);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void p9kPGd(String message) {
    }
}
