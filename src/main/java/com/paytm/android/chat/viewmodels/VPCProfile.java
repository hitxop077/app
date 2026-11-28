package com.paytm.android.chat.viewmodels;

import android.app.Activity;
import android.content.Context;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.paytm.android.chat.base.BaseViewModel;
import com.paytm.android.chat.base.VPCBaseViewModelV2;
import com.paytm.android.chat.bean.ChatType;
import com.paytm.android.chat.bean.UserType;
import com.paytm.android.chat.data.db.room.entry.DBUserEntry;
import com.paytm.android.chat.data.models.channels.membersdata.ChannelMemberState;
import com.paytm.android.chat.data.models.users.payments.MobileNumberChatPayeeUser;
import com.paytm.android.chat.utils.AppUtilKt;
import com.paytm.android.chat.view.PayButtonView;
import com.paytm.network.utils.RedirectTrail;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.concurrent.internal.IXFl.pdEt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatUserType;
import net.one97.paytm.common.entity.chat.moneytransfer.ReceiverBankDetails;
import net.one97.paytm.common.entity.chat.moneytransfer.SubTitleDetails;
import net.one97.paytm.common.entity.chat.sourcetracker.MPCChatSourceTracker;
import net.one97.paytm.common.entity.wallet.chatintegration.MTSDKReceiverDetail;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.storefront.utils.GAUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000þ\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b0\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004¼\u0002½\u0002B\u00ad\u0001\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\u0006\u0010 \u001a\u00020\u001f\u0012\u0006\u0010\"\u001a\u00020!\u0012\u0006\u0010$\u001a\u00020#\u0012\u0006\u0010&\u001a\u00020%\u0012\b\b\u0001\u0010(\u001a\u00020'\u0012\b\b\u0001\u0010)\u001a\u00020'¢\u0006\u0004\b*\u0010+J\u000f\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020,H\u0002¢\u0006\u0004\b/\u0010.J\u0017\u00102\u001a\u00020,2\u0006\u00101\u001a\u000200H\u0002¢\u0006\u0004\b2\u00103J\u0018\u00106\u001a\u00020,2\u0006\u00105\u001a\u000204H\u0082@¢\u0006\u0004\b6\u00107J\u0018\u00109\u001a\u00020,2\u0006\u00108\u001a\u000200H\u0082@¢\u0006\u0004\b9\u0010:J#\u0010=\u001a\u000e\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u00020<0;2\u0006\u00101\u001a\u000200H\u0002¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020,H\u0002¢\u0006\u0004\b?\u0010.J\u0017\u0010B\u001a\u00020,2\u0006\u0010A\u001a\u00020@H\u0002¢\u0006\u0004\bB\u0010CJ\u000f\u0010D\u001a\u00020,H\u0002¢\u0006\u0004\bD\u0010.J\u0017\u0010G\u001a\u00020,2\u0006\u0010F\u001a\u00020EH\u0002¢\u0006\u0004\bG\u0010HJ\u0017\u0010K\u001a\u00020,2\u0006\u0010J\u001a\u00020IH\u0002¢\u0006\u0004\bK\u0010LJ\u0017\u0010N\u001a\u00020,2\u0006\u0010M\u001a\u00020IH\u0002¢\u0006\u0004\bN\u0010LJ\u000f\u0010O\u001a\u00020,H\u0002¢\u0006\u0004\bO\u0010.J\u000f\u0010P\u001a\u00020,H\u0002¢\u0006\u0004\bP\u0010.J\u000f\u0010Q\u001a\u00020,H\u0002¢\u0006\u0004\bQ\u0010.J%\u0010X\u001a\b\u0012\u0004\u0012\u00020W0V2\u0006\u0010S\u001a\u00020R2\u0006\u0010U\u001a\u00020TH\u0002¢\u0006\u0004\bX\u0010YJ\u0015\u0010\\\u001a\u00020,2\u0006\u0010[\u001a\u00020Z¢\u0006\u0004\b\\\u0010]J\r\u0010^\u001a\u000204¢\u0006\u0004\b^\u0010_J\u000f\u0010`\u001a\u0004\u0018\u000104¢\u0006\u0004\b`\u0010_J\r\u0010a\u001a\u00020,¢\u0006\u0004\ba\u0010.J\r\u0010b\u001a\u00020,¢\u0006\u0004\bb\u0010.J\r\u0010c\u001a\u00020,¢\u0006\u0004\bc\u0010.J\r\u0010d\u001a\u00020,¢\u0006\u0004\bd\u0010.J\r\u0010e\u001a\u00020,¢\u0006\u0004\be\u0010.J%\u0010h\u001a\u00020,2\u0006\u0010f\u001a\u0002042\u0006\u0010g\u001a\u0002042\u0006\u00101\u001a\u000200¢\u0006\u0004\bh\u0010iJE\u0010o\u001a\u00020,2\u0006\u0010k\u001a\u00020j2\u0006\u00101\u001a\u0002002\b\u0010l\u001a\u0004\u0018\u0001042\u0006\u0010m\u001a\u0002042\u0014\u0010n\u001a\u0010\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u000204\u0018\u00010;¢\u0006\u0004\bo\u0010pJ1\u0010u\u001a\u00020,2\b\u0010[\u001a\u0004\u0018\u00010Z2\u0006\u0010g\u001a\u0002042\b\u0010r\u001a\u0004\u0018\u00010q2\u0006\u0010t\u001a\u00020s¢\u0006\u0004\bu\u0010vJ\r\u0010w\u001a\u00020,¢\u0006\u0004\bw\u0010.J\u001d\u0010z\u001a\u00020,2\u0006\u0010x\u001a\u00020R2\u0006\u0010y\u001a\u00020T¢\u0006\u0004\bz\u0010{J\r\u0010|\u001a\u00020,¢\u0006\u0004\b|\u0010.J\r\u0010}\u001a\u00020,¢\u0006\u0004\b}\u0010.J\u0016\u0010\u007f\u001a\u00020,2\u0006\u0010~\u001a\u00020R¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u0018\u0010\u0081\u0001\u001a\u00020,2\u0006\u0010~\u001a\u00020R¢\u0006\u0006\b\u0081\u0001\u0010\u0080\u0001J\u0018\u0010\u0082\u0001\u001a\u00020,2\u0006\u0010~\u001a\u00020R¢\u0006\u0006\b\u0082\u0001\u0010\u0080\u0001J\u000f\u0010\u0083\u0001\u001a\u00020,¢\u0006\u0005\b\u0083\u0001\u0010.J\u0019\u0010\u0085\u0001\u001a\u00020,2\u0007\u0010\u0084\u0001\u001a\u000204¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J#\u0010\u008a\u0001\u001a\u00020,2\u0007\u0010\u0087\u0001\u001a\u0002042\b\u0010\u0089\u0001\u001a\u00030\u0088\u0001¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J\u0018\u0010\u008d\u0001\u001a\u00020,2\u0007\u0010\u008c\u0001\u001a\u00020@¢\u0006\u0005\b\u008d\u0001\u0010CJ\u000f\u0010\u008e\u0001\u001a\u00020,¢\u0006\u0005\b\u008e\u0001\u0010.J\u001a\u0010\u0091\u0001\u001a\u00020,2\b\u0010\u0090\u0001\u001a\u00030\u008f\u0001¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J\u000f\u0010\u0093\u0001\u001a\u00020,¢\u0006\u0005\b\u0093\u0001\u0010.J\u000f\u0010\u0094\u0001\u001a\u00020,¢\u0006\u0005\b\u0094\u0001\u0010.J\u000f\u0010\u0095\u0001\u001a\u00020,¢\u0006\u0005\b\u0095\u0001\u0010.R\u0016\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0097\u0001R\u0016\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0099\u0001R\u0016\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u009b\u0001R\u0016\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u009d\u0001R\u0016\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009e\u0001\u0010\u009f\u0001R\u0016\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b \u0001\u0010¡\u0001R\u0016\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¢\u0001\u0010£\u0001R\u0016\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¤\u0001\u0010¥\u0001R\u0016\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¦\u0001\u0010§\u0001R\u0016\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¨\u0001\u0010©\u0001R\u0016\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\b\n\u0006\bª\u0001\u0010«\u0001R\u0016\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¬\u0001\u0010\u00ad\u0001R\u0016\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b®\u0001\u0010¯\u0001R\u0016\u0010 \u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b°\u0001\u0010±\u0001R\u0016\u0010\"\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b²\u0001\u0010³\u0001R\u0016\u0010$\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b´\u0001\u0010µ\u0001R\u0016\u0010&\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¶\u0001\u0010·\u0001R\u0016\u0010(\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¸\u0001\u0010¹\u0001R\u0016\u0010)\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bº\u0001\u0010¹\u0001R*\u0010¿\u0001\u001a\u0004\u0018\u0001048\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b»\u0001\u0010¼\u0001\u001a\u0005\b½\u0001\u0010_\"\u0006\b¾\u0001\u0010\u0086\u0001R,\u0010Ç\u0001\u001a\u0005\u0018\u00010À\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÁ\u0001\u0010Â\u0001\u001a\u0006\bÃ\u0001\u0010Ä\u0001\"\u0006\bÅ\u0001\u0010Æ\u0001R-\u00101\u001a\u0004\u0018\u0001002\t\u0010È\u0001\u001a\u0004\u0018\u0001008\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\bÉ\u0001\u0010Ê\u0001\u001a\u0006\bË\u0001\u0010Ì\u0001R(\u0010Ï\u0001\u001a\u00020@8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bÍ\u0001\u0010Î\u0001\u001a\u0006\bÏ\u0001\u0010Ð\u0001\"\u0005\bÑ\u0001\u0010CR\u001e\u0010Õ\u0001\u001a\t\u0012\u0004\u0012\u00020@0Ò\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÓ\u0001\u0010Ô\u0001R#\u0010Û\u0001\u001a\t\u0012\u0004\u0012\u00020@0Ö\u00018\u0006¢\u0006\u0010\n\u0006\b×\u0001\u0010Ø\u0001\u001a\u0006\bÙ\u0001\u0010Ú\u0001R\u001f\u0010à\u0001\u001a\n\u0012\u0005\u0012\u00030Ý\u00010Ü\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÞ\u0001\u0010ß\u0001R$\u0010æ\u0001\u001a\n\u0012\u0005\u0012\u00030Ý\u00010á\u00018\u0006¢\u0006\u0010\n\u0006\bâ\u0001\u0010ã\u0001\u001a\u0006\bä\u0001\u0010å\u0001R\u001f\u0010é\u0001\u001a\n\u0012\u0005\u0012\u00030ç\u00010Ü\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bè\u0001\u0010ß\u0001R$\u0010ì\u0001\u001a\n\u0012\u0005\u0012\u00030ç\u00010á\u00018\u0006¢\u0006\u0010\n\u0006\bê\u0001\u0010ã\u0001\u001a\u0006\bë\u0001\u0010å\u0001R,\u0010ô\u0001\u001a\u0005\u0018\u00010í\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bî\u0001\u0010ï\u0001\u001a\u0006\bð\u0001\u0010ñ\u0001\"\u0006\bò\u0001\u0010ó\u0001R'\u0010f\u001a\u0002048\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bõ\u0001\u0010¼\u0001\u001a\u0005\bö\u0001\u0010_\"\u0006\b÷\u0001\u0010\u0086\u0001R\u0019\u0010ù\u0001\u001a\u00020@8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bø\u0001\u0010Î\u0001R\u001c\u0010ý\u0001\u001a\u0005\u0018\u00010ú\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bû\u0001\u0010ü\u0001R\u0018\u0010\u0081\u0002\u001a\u00030þ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÿ\u0001\u0010\u0080\u0002R)\u0010\u0087\u0002\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u0082\u00020V8FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b\u0083\u0002\u0010\u0084\u0002\u001a\u0006\b\u0085\u0002\u0010\u0086\u0002R/\u0010\u008d\u0002\u001a\b\u0012\u0004\u0012\u00020<0V8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0088\u0002\u0010\u0089\u0002\u001a\u0006\b\u008a\u0002\u0010\u0086\u0002\"\u0006\b\u008b\u0002\u0010\u008c\u0002R!\u0010\u0092\u0002\u001a\u00030\u008e\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u008f\u0002\u0010\u0084\u0002\u001a\u0006\b\u0090\u0002\u0010\u0091\u0002R\u0019\u0010\u0094\u0002\u001a\u00020@8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0093\u0002\u0010Î\u0001R\u0019\u0010\u0096\u0002\u001a\u00020@8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0095\u0002\u0010Î\u0001R\u0019\u0010\u0098\u0002\u001a\u00020@8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0097\u0002\u0010Î\u0001R\u0019\u0010\u009a\u0002\u001a\u00020@8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0099\u0002\u0010Î\u0001R\u001c\u0010\u009e\u0002\u001a\u0005\u0018\u00010\u009b\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009c\u0002\u0010\u009d\u0002R*\u0010¦\u0002\u001a\u00030\u009f\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b \u0002\u0010¡\u0002\u001a\u0006\b¢\u0002\u0010£\u0002\"\u0006\b¤\u0002\u0010¥\u0002R\u0019\u0010¨\u0002\u001a\u0002048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b§\u0002\u0010¼\u0001R\u0019\u0010ª\u0002\u001a\u00020@8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b©\u0002\u0010Î\u0001R,\u0010²\u0002\u001a\u0005\u0018\u00010«\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¬\u0002\u0010\u00ad\u0002\u001a\u0006\b®\u0002\u0010¯\u0002\"\u0006\b°\u0002\u0010±\u0002R2\u0010·\u0002\u001a\u000b\u0012\u0005\u0012\u00030³\u0002\u0018\u00010V8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b´\u0002\u0010\u0089\u0002\u001a\u0006\bµ\u0002\u0010\u0086\u0002\"\u0006\b¶\u0002\u0010\u008c\u0002R\u0017\u0010¹\u0002\u001a\u0002048\u0002X\u0082D¢\u0006\b\n\u0006\b¸\u0002\u0010¼\u0001R\u0018\u0010y\u001a\u00020T8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bº\u0002\u0010»\u0002¨\u0006¾\u0002"}, d2 = {"Lcom/paytm/android/chat/viewmodels/VPCProfile;", "Lcom/paytm/android/chat/base/VPCBaseViewModelV2;", "LY2/O5Z56VT6;", "Lcom/paytm/android/chat/AAnYcst;", "chatCommunicator", "LS2/MY3jR;", "sessionManager", "Lcom/paytm/android/chat/data/repository/RFQ3AA8;", "repository", "Lcom/paytm/android/chat/managers/connectivity/HicDZW;", "nexusManager", "Lcom/paytm/android/chat/managers/syncing/MY3jR;", "syncManager", "Lcom/paytm/android/chat/usecase/channel/Gyx10a;", "pinUnPinUseCase", "Lcom/paytm/android/chat/usecase/Gyx10a;", "resolvePaymentTransferDetail", "Lcom/paytm/android/chat/usecase/moneytransfer/W7Cnq5;", "preLoadMoneyTransfer", "Lcom/paytm/android/chat/usecase/moneytransfer/VVpVRy;", "updateBankName", "LR2/N1vNRFSd;", "analyticsManager", "Ld3/LNd998w;", "preloadMtAnalytics", "Lcom/paytm/android/chat/data/MY3jR;", "configStore", "Le3/LNd998w;", "utilityUseCase", "Lcom/paytm/android/chat/contact/GU39Hcg;", "contactManager", "Lcom/paytm/android/chat/data/repository/datastores/sharedPreference/MY3jR;", "sharedPrefUtils", "Lcom/paytm/android/chat/usecase/LNd998w;", "groupOperationsUseCase", "Lcom/paytm/android/chat/usecase/groups/JQAVH;", "generateAndShareLinkUseCase", "Lcom/paytm/android/chat/usecase/messaging/MY3jR;", "daakRolloutUseCase", "Lkotlinx/coroutines/UjGBKKw;", "ioDispatcher", "defaultDispatcher", "<init>", "(Lcom/paytm/android/chat/AAnYcst;LS2/MY3jR;Lcom/paytm/android/chat/data/repository/RFQ3AA8;Lcom/paytm/android/chat/managers/connectivity/HicDZW;Lcom/paytm/android/chat/managers/syncing/MY3jR;Lcom/paytm/android/chat/usecase/channel/Gyx10a;Lcom/paytm/android/chat/usecase/Gyx10a;Lcom/paytm/android/chat/usecase/moneytransfer/W7Cnq5;Lcom/paytm/android/chat/usecase/moneytransfer/VVpVRy;LR2/N1vNRFSd;Ld3/LNd998w;Lcom/paytm/android/chat/data/MY3jR;Le3/LNd998w;Lcom/paytm/android/chat/contact/GU39Hcg;Lcom/paytm/android/chat/data/repository/datastores/sharedPreference/MY3jR;Lcom/paytm/android/chat/usecase/LNd998w;Lcom/paytm/android/chat/usecase/groups/JQAVH;Lcom/paytm/android/chat/usecase/messaging/MY3jR;Lkotlinx/coroutines/UjGBKKw;Lkotlinx/coroutines/UjGBKKw;)V", "", "j7Fl83", "()V", "ovlLw", "Lw2/U080F;", "channel", "hvhb3", "(Lw2/U080F;)V", "", "url", "sisiEl", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mpcChannel", "p9kPGd", "(Lw2/U080F;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Lh2/TPlO3;", "sjlceay", "(Lw2/U080F;)Ljava/util/Map;", "e6rmnLZn", "", "shouldPin", "nMgzJAb", "(Z)V", "roOlr", "Lcom/paytm/android/chat/viewmodels/VPCProfile$MY3jR;", "payButtonState", "qIyFhFZs", "(Lcom/paytm/android/chat/viewmodels/VPCProfile$MY3jR;)V", "LY2/Gyx10a;", "state", "yTRok27e", "(LY2/Gyx10a;)V", "preLoadState", "x2wCHV", "rFPiQv6", "yFlnvGrD", "wbdsoq", "LY2/SFMiYa;", "tappedMember", "Lcom/paytm/android/chat/viewmodels/RFQ3AA8;", "currentMemberType", "", "Lf2/RFQ3AA8$MY3jR;", "mam7B", "(LY2/SFMiYa;Lcom/paytm/android/chat/viewmodels/RFQ3AA8;)Ljava/util/List;", "Landroid/app/Activity;", "activity", "jG8vLKI", "(Landroid/app/Activity;)V", "kD6QDVn", "()Ljava/lang/String;", "sgsBv", "xh7Miikf", "mHsPVeZ1", "aVvcBYIN", "jHZuq", "dalcauvV", "source", "id", "vX83xAS8", "(Ljava/lang/String;Ljava/lang/String;Lw2/U080F;)V", "Landroid/content/Context;", "context", "passedRefId", "payClickId", "extraInfo", "f65E22u", "(Landroid/content/Context;Lw2/U080F;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "Lnet/one97/paytm/common/entity/wallet/chatintegration/MTSDKReceiverDetail;", "receiverDetail", "Lnet/one97/paytm/common/entity/chat/sourcetracker/MPCChatSourceTracker;", "sourceTracker", "gQqCm", "(Landroid/app/Activity;Ljava/lang/String;Lnet/one97/paytm/common/entity/wallet/chatintegration/MTSDKReceiverDetail;Lnet/one97/paytm/common/entity/chat/sourcetracker/MPCChatSourceTracker;)V", "fgJ48", "data", "selfMemberType", "iu8f9oI", "(LY2/SFMiYa;Lcom/paytm/android/chat/viewmodels/RFQ3AA8;)V", "bJqVw", "cC1u7", "memberData", "lfkSI", "(LY2/SFMiYa;)V", "vZVj6pRS", "ahGz5t", "uahdTd", "name", "ywA25jds", "(Ljava/lang/String;)V", "message", "Lcom/paytm/android/chat/utils/UjGBKKw;", "snackBarVariant", "nuVNgEgU", "(Ljava/lang/String;Lcom/paytm/android/chat/utils/UjGBKKw;)V", "showPreview", "jU0WYe", "ziEMq", "LY2/JmXmcSi;", "linkedBankDetails", "jeZdGEk", "(LY2/JmXmcSi;)V", "bx8pGa", "gSaZIdj", "rjEcYLh", "zYD7SXW6", "LS2/MY3jR;", "xINpNt2d", "Lcom/paytm/android/chat/data/repository/RFQ3AA8;", "fdmP9GD", "Lcom/paytm/android/chat/managers/connectivity/HicDZW;", "vskcqLTQ", "Lcom/paytm/android/chat/managers/syncing/MY3jR;", "pz7TsV", "Lcom/paytm/android/chat/usecase/channel/Gyx10a;", "dNE3s", "Lcom/paytm/android/chat/usecase/Gyx10a;", "i2VlO", "Lcom/paytm/android/chat/usecase/moneytransfer/W7Cnq5;", "zigsCJW", "Lcom/paytm/android/chat/usecase/moneytransfer/VVpVRy;", "ca3iT", "LR2/N1vNRFSd;", "bBHqyf", "Ld3/LNd998w;", "xnFvJEz", "Lcom/paytm/android/chat/data/MY3jR;", "cOkM2", "Le3/LNd998w;", "sRtu3PUY", "Lcom/paytm/android/chat/contact/GU39Hcg;", "ytgMq", "Lcom/paytm/android/chat/data/repository/datastores/sharedPreference/MY3jR;", "lw3QOa", "Lcom/paytm/android/chat/usecase/LNd998w;", "qLTwSRg", "Lcom/paytm/android/chat/usecase/groups/JQAVH;", "kEFka3", "Lcom/paytm/android/chat/usecase/messaging/MY3jR;", "nhkrxQ", "Lkotlinx/coroutines/UjGBKKw;", "gzG2nSGx", "aunfN", "Ljava/lang/String;", "cSLNcU", "p7HVIC", "channelUrl", "Lnet/one97/paytm/common/entity/chat/moneytransfer/ChatPayeeUser;", "lxTJQA", "Lnet/one97/paytm/common/entity/chat/moneytransfer/ChatPayeeUser;", "mVdmkF", "()Lnet/one97/paytm/common/entity/chat/moneytransfer/ChatPayeeUser;", "adXMZ", "(Lnet/one97/paytm/common/entity/chat/moneytransfer/ChatPayeeUser;)V", "receiver", "value", "c7YX1WU9", "Lw2/U080F;", "pOWyalWZ", "()Lw2/U080F;", "unpHX", "Z", "isUTHMessagingEnabledForChannel", "()Z", "quq9gmL", "Lkotlinx/coroutines/flow/ItX6BnZf;", "jac3rpKK", "Lkotlinx/coroutines/flow/ItX6BnZf;", "_isLoading", "Lkotlinx/coroutines/flow/CWlPQz9u;", "egwiL", "Lkotlinx/coroutines/flow/CWlPQz9u;", "eeLOeo0r", "()Lkotlinx/coroutines/flow/CWlPQz9u;", "isLoading", "Lkotlinx/coroutines/flow/AliKj1I;", "Lcom/paytm/android/chat/viewmodels/VPCProfile$AAnYcst;", "hPPIn", "Lkotlinx/coroutines/flow/AliKj1I;", "_event", "Lkotlinx/coroutines/flow/Qq2TyU2J;", "tEbMphw", "Lkotlinx/coroutines/flow/Qq2TyU2J;", "m9CVKvQy", "()Lkotlinx/coroutines/flow/Qq2TyU2J;", GAUtil.EVENT, "Lcom/paytm/android/chat/viewmodels/W7Cnq5;", "vzUOf", "_snackBarEvent", "tsE7SX", "l7N8t", "snackBarEvent", "Lh2/MY3jR;", "rNBr2J6", "Lh2/MY3jR;", "c8t6q", "()Lh2/MY3jR;", "cD2sVQK", "(Lh2/MY3jR;)V", "launchParams", "gWHlGdCk", "getSource", "pVONR3", "mmRtg", "preLoadMTCalled", "Lkotlinx/coroutines/IDClkQ0;", "iAc5tE", "Lkotlinx/coroutines/IDClkQ0;", "paymentJob", "Lcom/paytm/android/chat/utils/GMtmhHQ;", "jjhZYMmG", "Lcom/paytm/android/chat/utils/GMtmhHQ;", "pssButtonState", "Lcom/paytm/android/chat/bean/UserType;", "xDFeab8G", "Lkotlin/Lazy;", "um2Aw", "()Ljava/util/List;", "tappableUserTypes", "kTQyJgB", "Ljava/util/List;", "rJf1uA1G", "setListOfGroupMembers", "(Ljava/util/List;)V", "listOfGroupMembers", "Lcom/paytm/android/chat/usecase/channel/ZKBAd;", "qfNLGfG", "smw6jwGK", "()Lcom/paytm/android/chat/usecase/channel/ZKBAd;", "profileUIGenerator", "iKLSkMU1", "isPinned", "pl7gz", "isBlocked", "dUMDR3", "isToggleStateCached", "utI2b6", "isPinCTAEnabled", "Lcom/paytm/android/chat/data/models/users/payments/MobileNumberChatPayeeUser;", "qIFPdAS", "Lcom/paytm/android/chat/data/models/users/payments/MobileNumberChatPayeeUser;", "mobileVpaUser", "", "rIHX3", "I", "hLnhOuCL", "()I", "puVo4fuE", "(I)V", "chatGroupMaxMembers", "rVVCuD", "groupProfileUserTypes", "jG3Kcwxd", "showIndianCountryCode", "Lh2/VVpVRy;", "pLwVUFgf", "Lh2/VVpVRy;", "b1ka9", "()Lh2/VVpVRy;", "setPreLoadBankDetails", "(Lh2/VVpVRy;)V", "preLoadBankDetails", "Lh2/RkdvoZ;", "x7Pg0Y", "ewis9", "lyNDS", "selfLinkedBanks", "lMYBjm1Z", "PROFILE_CHANNEL_HANDLER_ID", "fhDfH", "Lcom/paytm/android/chat/viewmodels/RFQ3AA8;", "AAnYcst", "MY3jR", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VPCProfile extends VPCBaseViewModelV2<Y2.O5Z56VT6> {

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public String channelUrl;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public final p097d3.LNd998w preloadMtAnalytics;

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public p672w2.U080F channel;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public final p126e3.LNd998w utilityUseCase;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public final R2.N1vNRFSd analyticsManager;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public final com.paytm.android.chat.usecase.Gyx10a resolvePaymentTransferDetail;

    /* JADX INFO: renamed from: dUMDR3, reason: from kotlin metadata */
    public boolean isToggleStateCached;

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public final kotlinx.coroutines.flow.CWlPQz9u isLoading;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final com.paytm.android.chat.managers.connectivity.HicDZW nexusManager;

    /* JADX INFO: renamed from: fhDfH, reason: from kotlin metadata */
    public com.paytm.android.chat.viewmodels.RFQ3AA8 selfMemberType;

    /* JADX INFO: renamed from: gWHlGdCk, reason: from kotlin metadata */
    public String source;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public final kotlinx.coroutines.UjGBKKw defaultDispatcher;

    /* JADX INFO: renamed from: hPPIn, reason: from kotlin metadata */
    public final kotlinx.coroutines.flow.AliKj1I _event;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public final com.paytm.android.chat.usecase.moneytransfer.W7Cnq5 preLoadMoneyTransfer;

    /* JADX INFO: renamed from: iAc5tE, reason: from kotlin metadata */
    public kotlinx.coroutines.IDClkQ0 paymentJob;

    /* JADX INFO: renamed from: iKLSkMU1, reason: from kotlin metadata */
    public boolean isPinned;

    /* JADX INFO: renamed from: jG3Kcwxd, reason: from kotlin metadata */
    public boolean showIndianCountryCode;

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public final kotlinx.coroutines.flow.ItX6BnZf _isLoading;

    /* JADX INFO: renamed from: jjhZYMmG, reason: from kotlin metadata */
    public final com.paytm.android.chat.utils.GMtmhHQ pssButtonState;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public final com.paytm.android.chat.usecase.messaging.MY3jR daakRolloutUseCase;

    /* JADX INFO: renamed from: kTQyJgB, reason: from kotlin metadata */
    public List listOfGroupMembers;

    /* JADX INFO: renamed from: lMYBjm1Z, reason: from kotlin metadata */
    public final String PROFILE_CHANNEL_HANDLER_ID;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public final com.paytm.android.chat.usecase.LNd998w groupOperationsUseCase;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public ChatPayeeUser receiver;

    /* JADX INFO: renamed from: mmRtg, reason: from kotlin metadata */
    public boolean preLoadMTCalled;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public final kotlinx.coroutines.UjGBKKw ioDispatcher;

    /* JADX INFO: renamed from: pLwVUFgf, reason: from kotlin metadata */
    public p217h2.VVpVRy preLoadBankDetails;

    /* JADX INFO: renamed from: pl7gz, reason: from kotlin metadata */
    public boolean isBlocked;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public final com.paytm.android.chat.usecase.channel.Gyx10a pinUnPinUseCase;

    /* JADX INFO: renamed from: qIFPdAS, reason: from kotlin metadata */
    public MobileNumberChatPayeeUser mobileVpaUser;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public final com.paytm.android.chat.usecase.groups.JQAVH generateAndShareLinkUseCase;

    /* JADX INFO: renamed from: qfNLGfG, reason: from kotlin metadata */
    public final Lazy profileUIGenerator;

    /* JADX INFO: renamed from: rIHX3, reason: from kotlin metadata */
    public int chatGroupMaxMembers;

    /* JADX INFO: renamed from: rNBr2J6, reason: from kotlin metadata */
    public p217h2.MY3jR launchParams;

    /* JADX INFO: renamed from: rVVCuD, reason: from kotlin metadata */
    public String groupProfileUserTypes;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public final com.paytm.android.chat.contact.GU39Hcg contactManager;

    /* JADX INFO: renamed from: tEbMphw, reason: from kotlin metadata */
    public final kotlinx.coroutines.flow.Qq2TyU2J event;

    /* JADX INFO: renamed from: tsE7SX, reason: from kotlin metadata */
    public final kotlinx.coroutines.flow.Qq2TyU2J snackBarEvent;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public boolean isUTHMessagingEnabledForChannel;

    /* JADX INFO: renamed from: utI2b6, reason: from kotlin metadata */
    public boolean isPinCTAEnabled;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final com.paytm.android.chat.managers.syncing.MY3jR syncManager;

    /* JADX INFO: renamed from: vzUOf, reason: from kotlin metadata */
    public final kotlinx.coroutines.flow.AliKj1I _snackBarEvent;

    /* JADX INFO: renamed from: x7Pg0Y, reason: from kotlin metadata */
    public List selfLinkedBanks;

    /* JADX INFO: renamed from: xDFeab8G, reason: from kotlin metadata */
    public final Lazy tappableUserTypes;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final com.paytm.android.chat.data.repository.RFQ3AA8 repository;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public final com.paytm.android.chat.data.MY3jR configStore;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public final com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR sharedPrefUtils;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final S2.MY3jR sessionManager;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public final com.paytm.android.chat.usecase.moneytransfer.VVpVRy updateBankName;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {

        /* JADX INFO: renamed from: com.paytm.android.chat.viewmodels.VPCProfile$AAnYcst$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1059AAnYcst implements AAnYcst {
            public final String aXYSYCVY;
            public final String eszJ2B0a;

            public C1059AAnYcst(String contactName, String phoneNumber) {
                Intrinsics.checkNotNullParameter(contactName, "contactName");
                Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
                this.eszJ2B0a = contactName;
                this.aXYSYCVY = phoneNumber;
            }

            public final String aXYSYCVY() {
                return this.aXYSYCVY;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C1059AAnYcst)) {
                    return false;
                }
                C1059AAnYcst c1059AAnYcst = (C1059AAnYcst) obj;
                return Intrinsics.areEqual(this.eszJ2B0a, c1059AAnYcst.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, c1059AAnYcst.aXYSYCVY);
            }

            public final String eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                return (this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode();
            }

            public String toString() {
                return "CreateNewContact(contactName=" + this.eszJ2B0a + ", phoneNumber=" + this.aXYSYCVY + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class Bv3FS implements AAnYcst {
            public static final Bv3FS eszJ2B0a = new Bv3FS();
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class GU39Hcg implements AAnYcst {
            public static final GU39Hcg eszJ2B0a = new GU39Hcg();
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class Gyx10a implements AAnYcst {
            public final int eszJ2B0a;

            public Gyx10a(int i10) {
                this.eszJ2B0a = i10;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Gyx10a) && this.eszJ2B0a == ((Gyx10a) obj).eszJ2B0a;
            }

            public final int eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                return Integer.hashCode(this.eszJ2B0a);
            }

            public String toString() {
                return "ToastEvent(messageRes=" + this.eszJ2B0a + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class HicDZW implements AAnYcst {
            public static final HicDZW eszJ2B0a = new HicDZW();
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class JQAVH implements AAnYcst {
            public final MTSDKReceiverDetail aXYSYCVY;
            public final String eszJ2B0a;

            public JQAVH(String id2, MTSDKReceiverDetail receiver) {
                Intrinsics.checkNotNullParameter(id2, "id");
                Intrinsics.checkNotNullParameter(receiver, "receiver");
                this.eszJ2B0a = id2;
                this.aXYSYCVY = receiver;
            }

            public final MTSDKReceiverDetail aXYSYCVY() {
                return this.aXYSYCVY;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof JQAVH)) {
                    return false;
                }
                JQAVH jqavh = (JQAVH) obj;
                return Intrinsics.areEqual(this.eszJ2B0a, jqavh.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, jqavh.aXYSYCVY);
            }

            public final String eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                return (this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode();
            }

            public String toString() {
                return "PayButtonClickEvent(id=" + this.eszJ2B0a + ", receiver=" + this.aXYSYCVY + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class LNd998w implements AAnYcst {
            public static final LNd998w eszJ2B0a = new LNd998w();
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class Lx1jI implements AAnYcst {
            public final DBUserEntry.ChatPaymentMetadata aXYSYCVY;
            public final p672w2.U080F eszJ2B0a;

            public Lx1jI(p672w2.U080F channel, DBUserEntry.ChatPaymentMetadata chatPaymentMetadata) {
                Intrinsics.checkNotNullParameter(channel, "channel");
                this.eszJ2B0a = channel;
                this.aXYSYCVY = chatPaymentMetadata;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Lx1jI)) {
                    return false;
                }
                Lx1jI lx1jI = (Lx1jI) obj;
                return Intrinsics.areEqual(this.eszJ2B0a, lx1jI.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, lx1jI.aXYSYCVY);
            }

            public final p672w2.U080F eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                int iHashCode = this.eszJ2B0a.hashCode() * 31;
                DBUserEntry.ChatPaymentMetadata chatPaymentMetadata = this.aXYSYCVY;
                return iHashCode + (chatPaymentMetadata == null ? 0 : chatPaymentMetadata.hashCode());
            }

            public String toString() {
                return "PreLoadMT(channel=" + this.eszJ2B0a + ", receiverChatPaymentMetadata=" + this.aXYSYCVY + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements AAnYcst {
            public final String eszJ2B0a;

            public MY3jR(String phoneNumber) {
                Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
                this.eszJ2B0a = phoneNumber;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof MY3jR) && Intrinsics.areEqual(this.eszJ2B0a, ((MY3jR) obj).eszJ2B0a);
            }

            public final String eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                return this.eszJ2B0a.hashCode();
            }

            public String toString() {
                return "AddToExistingContact(phoneNumber=" + this.eszJ2B0a + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class N1vNRFSd implements AAnYcst {
            public static final N1vNRFSd eszJ2B0a = new N1vNRFSd();
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 implements AAnYcst {
            public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class SFMiYa implements AAnYcst {
            public final boolean aXYSYCVY;
            public final int eszJ2B0a;

            public SFMiYa(int i10, boolean z10) {
                this.eszJ2B0a = i10;
                this.aXYSYCVY = z10;
            }

            public final boolean aXYSYCVY() {
                return this.aXYSYCVY;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof SFMiYa)) {
                    return false;
                }
                SFMiYa sFMiYa = (SFMiYa) obj;
                return this.eszJ2B0a == sFMiYa.eszJ2B0a && this.aXYSYCVY == sFMiYa.aXYSYCVY;
            }

            public final int eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                return (Integer.hashCode(this.eszJ2B0a) * 31) + Boolean.hashCode(this.aXYSYCVY);
            }

            public String toString() {
                return "SetStatusBarColorEvent(colorRes=" + this.eszJ2B0a + ", isLight=" + this.aXYSYCVY + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class U080F implements AAnYcst {
            public final com.paytm.android.chat.usecase.groups.NUIvmoc eszJ2B0a;

            public U080F(com.paytm.android.chat.usecase.groups.NUIvmoc inviteData) {
                Intrinsics.checkNotNullParameter(inviteData, "inviteData");
                this.eszJ2B0a = inviteData;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof U080F) && Intrinsics.areEqual(this.eszJ2B0a, ((U080F) obj).eszJ2B0a);
            }

            public final com.paytm.android.chat.usecase.groups.NUIvmoc eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                return this.eszJ2B0a.hashCode();
            }

            public String toString() {
                return "ShareInviteLink(inviteData=" + this.eszJ2B0a + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class VI3TfJlk implements AAnYcst {
            public static final VI3TfJlk eszJ2B0a = new VI3TfJlk();
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class VVpVRy implements AAnYcst {
            public static final VVpVRy eszJ2B0a = new VVpVRy();
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class W7Cnq5 implements AAnYcst {
            public final List aXYSYCVY;
            public final Y2.SFMiYa eszJ2B0a;

            public W7Cnq5(Y2.SFMiYa data, List listOfDataHolder) {
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(listOfDataHolder, "listOfDataHolder");
                this.eszJ2B0a = data;
                this.aXYSYCVY = listOfDataHolder;
            }

            public final List aXYSYCVY() {
                return this.aXYSYCVY;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof W7Cnq5)) {
                    return false;
                }
                W7Cnq5 w7Cnq5 = (W7Cnq5) obj;
                return Intrinsics.areEqual(this.eszJ2B0a, w7Cnq5.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, w7Cnq5.aXYSYCVY);
            }

            public final Y2.SFMiYa eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                return (this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode();
            }

            public String toString() {
                return "GroupMemberClickedEvent(data=" + this.eszJ2B0a + ", listOfDataHolder=" + this.aXYSYCVY + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class XbU7b implements AAnYcst {
            public final String eszJ2B0a;

            public XbU7b(String deepLink) {
                Intrinsics.checkNotNullParameter(deepLink, "deepLink");
                this.eszJ2B0a = deepLink;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof XbU7b) && Intrinsics.areEqual(this.eszJ2B0a, ((XbU7b) obj).eszJ2B0a);
            }

            public final String eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                return this.eszJ2B0a.hashCode();
            }

            public String toString() {
                return "FireDeepLinkEvent(deepLink=" + this.eszJ2B0a + ")";
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AXWzg4r implements kotlinx.coroutines.flow.JQAVH {
        public int njNibPNp;

        public AXWzg4r() {
        }

        @Override // kotlinx.coroutines.flow.JQAVH
        public Object emit(Object obj, Continuation continuation) {
            int i10 = this.njNibPNp;
            this.njNibPNp = i10 + 1;
            if (i10 < 0) {
                throw new ArithmeticException("Index overflow has happened");
            }
            p672w2.U080F u080f = (p672w2.U080F) obj;
            VPCProfile.this.channel = u080f;
            Object objP9kPGd = VPCProfile.this.p9kPGd(u080f, continuation);
            return objP9kPGd == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objP9kPGd : Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AfGFIA extends SuspendLambda implements Function2 {
        final /* synthetic */ Y2.SFMiYa $memberData;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AfGFIA(Y2.SFMiYa sFMiYa, Continuation<? super AfGFIA> continuation) {
            super(2, continuation);
            this.$memberData = sFMiYa;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCProfile.this.new AfGFIA(this.$memberData, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:23:0x0081 A[Catch: all -> 0x0025, TryCatch #0 {all -> 0x0025, blocks: (B:10:0x0020, B:21:0x0070, B:23:0x0081, B:25:0x0087, B:28:0x0097, B:27:0x008d), top: B:45:0x0020 }] */
        /* JADX WARN: Code duplicated, block: B:27:0x008d A[Catch: all -> 0x0025, TryCatch #0 {all -> 0x0025, blocks: (B:10:0x0020, B:21:0x0070, B:23:0x0081, B:25:0x0087, B:28:0x0097, B:27:0x008d), top: B:45:0x0020 }] */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x00db, code lost:
        
            if (r0.emit(r1, r14) == r11) goto L42;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                Method dump skipped, instruction units count: 225
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.viewmodels.VPCProfile.AfGFIA.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AfGFIA) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AliKj1I extends SuspendLambda implements Function2 {
        final /* synthetic */ Activity $activity;
        final /* synthetic */ String $id;
        final /* synthetic */ MTSDKReceiverDetail $receiverDetail;
        final /* synthetic */ MPCChatSourceTracker $sourceTracker;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ VPCProfile njNibPNp;

            public MY3jR(VPCProfile vPCProfile) {
                this.njNibPNp = vPCProfile;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public final Object emit(Y2.Gyx10a gyx10a, Continuation continuation) {
                this.njNibPNp.yTRok27e(gyx10a);
                this.njNibPNp.x2wCHV(gyx10a);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AliKj1I(Activity activity, String str, MTSDKReceiverDetail mTSDKReceiverDetail, MPCChatSourceTracker mPCChatSourceTracker, Continuation<? super AliKj1I> continuation) {
            super(2, continuation);
            this.$activity = activity;
            this.$id = str;
            this.$receiverDetail = mTSDKReceiverDetail;
            this.$sourceTracker = mPCChatSourceTracker;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCProfile.this.new AliKj1I(this.$activity, this.$id, this.$receiverDetail, this.$sourceTracker, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.HicDZW hicDZWAXYSYCVY = VPCProfile.this.preLoadMoneyTransfer.aXYSYCVY(this.$activity, androidx.lifecycle.CuakH3s9.eszJ2B0a(VPCProfile.this), this.$id, this.$receiverDetail, this.$sourceTracker);
                MY3jR mY3jR = new MY3jR(VPCProfile.this);
                this.label = 1;
                if (hicDZWAXYSYCVY.collect(mY3jR, this) == coroutine_suspended) {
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
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AliKj1I) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS extends SuspendLambda implements Function2 {
        final /* synthetic */ DBUserEntry.ChatPaymentMetadata $chatPaymentMetadata;
        final /* synthetic */ p672w2.U080F $mpcChannel;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Bv3FS(p672w2.U080F u080f, DBUserEntry.ChatPaymentMetadata chatPaymentMetadata, Continuation<? super Bv3FS> continuation) {
            super(2, continuation);
            this.$mpcChannel = u080f;
            this.$chatPaymentMetadata = chatPaymentMetadata;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCProfile.this.new Bv3FS(this.$mpcChannel, this.$chatPaymentMetadata, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.AliKj1I aliKj1I = VPCProfile.this._event;
                AAnYcst.Lx1jI lx1jI = new AAnYcst.Lx1jI(this.$mpcChannel, this.$chatPaymentMetadata);
                this.label = 1;
                if (aliKj1I.emit(lx1jI, this) == coroutine_suspended) {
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
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((Bv3FS) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class EY5bX extends SuspendLambda implements Function2 {
        final /* synthetic */ p672w2.U080F $channel;
        final /* synthetic */ Context $context;
        final /* synthetic */ Map<String, String> $extraInfo;
        final /* synthetic */ String $passedRefId;
        final /* synthetic */ String $payClickId;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ VPCProfile njNibPNp;

            public MY3jR(VPCProfile vPCProfile) {
                this.njNibPNp = vPCProfile;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public final Object emit(Y2.Gyx10a gyx10a, Continuation continuation) {
                this.njNibPNp.yTRok27e(gyx10a);
                this.njNibPNp.x2wCHV(gyx10a);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EY5bX(Context context, p672w2.U080F u080f, String str, String str2, Map<String, String> map, Continuation<? super EY5bX> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$channel = u080f;
            this.$passedRefId = str;
            this.$payClickId = str2;
            this.$extraInfo = map;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCProfile.this.new EY5bX(this.$context, this.$channel, this.$passedRefId, this.$payClickId, this.$extraInfo, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                p217h2.MY3jR launchParams = VPCProfile.this.getLaunchParams();
                kotlinx.coroutines.flow.HicDZW hicDZWELbhX59K = VPCProfile.this.preLoadMoneyTransfer.eLbhX59K(this.$context, androidx.lifecycle.CuakH3s9.eszJ2B0a(VPCProfile.this), this.$channel, this.$passedRefId, this.$payClickId, this.$extraInfo, launchParams != null ? launchParams.isVpaEntered() : false);
                MY3jR mY3jR = new MY3jR(VPCProfile.this);
                this.label = 1;
                if (hicDZWELbhX59K.collect(mY3jR, this) == coroutine_suspended) {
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
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((EY5bX) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GMtmhHQ extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $showPreview;
        int label;
        final /* synthetic */ VPCProfile this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GMtmhHQ(boolean z10, VPCProfile vPCProfile, Continuation<? super GMtmhHQ> continuation) {
            super(2, continuation);
            this.$showPreview = z10;
            this.this$0 = vPCProfile;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new GMtmhHQ(this.$showPreview, this.this$0, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0036, code lost:
        
            if (r6.emit(r1, r5) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0047, code lost:
        
            if (r6.emit(r1, r5) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0049, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r5.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1b
                if (r1 == r3) goto L17
                if (r1 != r2) goto Lf
                goto L17
            Lf:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L17:
                kotlin.ResultKt.throwOnFailure(r6)
                goto L4a
            L1b:
                kotlin.ResultKt.throwOnFailure(r6)
                boolean r6 = r5.$showPreview
                if (r6 == 0) goto L39
                com.paytm.android.chat.viewmodels.VPCProfile r6 = r5.this$0
                kotlinx.coroutines.flow.AliKj1I r6 = com.paytm.android.chat.viewmodels.VPCProfile.uGNMI(r6)
                com.paytm.android.chat.viewmodels.VPCProfile$AAnYcst$SFMiYa r1 = new com.paytm.android.chat.viewmodels.VPCProfile$AAnYcst$SFMiYa
                int r2 = com.paytm.android.chat.NUIvmoc.color_000000
                r4 = 0
                r1.<init>(r2, r4)
                r5.label = r3
                java.lang.Object r6 = r6.emit(r1, r5)
                if (r6 != r0) goto L4a
                goto L49
            L39:
                com.paytm.android.chat.viewmodels.VPCProfile r6 = r5.this$0
                kotlinx.coroutines.flow.AliKj1I r6 = com.paytm.android.chat.viewmodels.VPCProfile.uGNMI(r6)
                com.paytm.android.chat.viewmodels.VPCProfile$AAnYcst$Bv3FS r1 = com.paytm.android.chat.viewmodels.VPCProfile.AAnYcst.Bv3FS.eszJ2B0a
                r5.label = r2
                java.lang.Object r6 = r6.emit(r1, r5)
                if (r6 != r0) goto L4a
            L49:
                return r0
            L4a:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.viewmodels.VPCProfile.GMtmhHQ.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((GMtmhHQ) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends SuspendLambda implements Function2 {
            final /* synthetic */ p672w2.U080F $channel;
            int label;
            final /* synthetic */ VPCProfile this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(VPCProfile vPCProfile, p672w2.U080F u080f, Continuation<? super AAnYcst> continuation) {
                super(2, continuation);
                this.this$0 = vPCProfile;
                this.$channel = u080f;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AAnYcst(this.this$0, this.$channel, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    VPCProfile vPCProfile = this.this$0;
                    String strNZaGFW = this.$channel.nZaGFW();
                    this.label = 1;
                    if (vPCProfile.sisiEl(strNZaGFW, this) == coroutine_suspended) {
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
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ p672w2.U080F $channel;
            int label;
            final /* synthetic */ VPCProfile this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(VPCProfile vPCProfile, p672w2.U080F u080f, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = vPCProfile;
                this.$channel = u080f;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, this.$channel, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    VPCProfile vPCProfile = this.this$0;
                    p672w2.U080F u080f = this.$channel;
                    this.label = 1;
                    if (vPCProfile.p9kPGd(u080f, this) == coroutine_suspended) {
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
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public GU39Hcg(Continuation<? super GU39Hcg> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            GU39Hcg gU39Hcg = VPCProfile.this.new GU39Hcg(continuation);
            gU39Hcg.L$0 = obj;
            return gU39Hcg;
        }

        /* JADX WARN: Code duplicated, block: B:92:0x01de A[PHI: r2
  0x01de: PHI (r2v3 kotlinx.coroutines.QLaNltKD) = (r2v2 kotlinx.coroutines.QLaNltKD), (r2v10 kotlinx.coroutines.QLaNltKD) binds: [B:67:0x0142, B:90:0x01d5] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:94:0x01e3  */
        /* JADX WARN: Code duplicated, block: B:95:0x0212  */
        /* JADX WARN: Code restructure failed: missing block: B:76:0x01b2, code lost:
        
            if (r4 == r1) goto L97;
         */
        /* JADX WARN: Code restructure failed: missing block: B:96:0x0222, code lost:
        
            if (r2.emit(r4, r18) == r1) goto L97;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r19) {
            /*
                Method dump skipped, instruction units count: 552
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.viewmodels.VPCProfile.GU39Hcg.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((GU39Hcg) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Gyx10a extends SuspendLambda implements Function2 {
        final /* synthetic */ MY3jR $payButtonState;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Gyx10a(MY3jR mY3jR, Continuation<? super Gyx10a> continuation) {
            super(2, continuation);
            this.$payButtonState = mY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCProfile.this.new Gyx10a(this.$payButtonState, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.AliKj1I aliKj1I = VPCProfile.this._event;
                AAnYcst.JQAVH jqavh = new AAnYcst.JQAVH(((MY3jR.RFQ3AA8) this.$payButtonState).eszJ2B0a(), ((MY3jR.RFQ3AA8) this.$payButtonState).aXYSYCVY());
                this.label = 1;
                if (aliKj1I.emit(jqavh, this) == coroutine_suspended) {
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
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((Gyx10a) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class H8UuVVi extends SuspendLambda implements Function2 {
        int label;

        public H8UuVVi(Continuation<? super H8UuVVi> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCProfile.this.new H8UuVVi(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.AliKj1I aliKj1I = VPCProfile.this._event;
                AAnYcst.HicDZW hicDZW = AAnYcst.HicDZW.eszJ2B0a;
                this.label = 1;
                if (aliKj1I.emit(hicDZW, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            VPCProfile.this.e6rmnLZn();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((H8UuVVi) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends SuspendLambda implements Function2 {
        final /* synthetic */ Activity $activity;
        final /* synthetic */ p672w2.U080F $mChannel;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HicDZW(Activity activity, p672w2.U080F u080f, Continuation<? super HicDZW> continuation) {
            super(2, continuation);
            this.$activity = activity;
            this.$mChannel = u080f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCProfile.this.new HicDZW(this.$activity, this.$mChannel, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:34:0x010f, code lost:
        
            if (r0 == r11) goto L35;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r17) {
            /*
                Method dump skipped, instruction units count: 289
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.viewmodels.VPCProfile.HicDZW.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((HicDZW) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Y2.O5Z56VT6 invokeSuspend$lambda$1(Y2.O5Z56VT6 o5z56vt6, Y2.O5Z56VT6 o5z56vt7) {
            return o5z56vt6;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class I1KGSb0S extends SuspendLambda implements Function2 {
        final /* synthetic */ p672w2.U080F $it;
        final /* synthetic */ Y2.Gyx10a $preLoadState;
        final /* synthetic */ Y2.NUIvmoc $profileHeaderDetails;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public I1KGSb0S(Y2.NUIvmoc nUIvmoc, Y2.Gyx10a gyx10a, p672w2.U080F u080f, Continuation<? super I1KGSb0S> continuation) {
            super(2, continuation);
            this.$profileHeaderDetails = nUIvmoc;
            this.$preLoadState = gyx10a;
            this.$it = u080f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCProfile.this.new I1KGSb0S(this.$profileHeaderDetails, this.$preLoadState, this.$it, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x00dc  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z10;
            Object objOsx7Pl0E;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                com.paytm.android.chat.usecase.channel.ZKBAd zKBAdSmw6jwGK = VPCProfile.this.smw6jwGK();
                Y2.O5Z56VT6 o5z56vt6 = (Y2.O5Z56VT6) VPCProfile.this.getState().getValue();
                Y2.O5Z56VT6 o5z56vt6EszJ2B0a = o5z56vt6.eszJ2B0a((15351 & 1) != 0 ? o5z56vt6.eszJ2B0a : false, (15351 & 2) != 0 ? o5z56vt6.aXYSYCVY : false, (15351 & 4) != 0 ? o5z56vt6.eLbhX59K : false, (15351 & 8) != 0 ? o5z56vt6.zDWsfFRp : this.$profileHeaderDetails, (15351 & 16) != 0 ? o5z56vt6.ivfTYNl : null, (15351 & 32) != 0 ? o5z56vt6.osx7Pl0E : false, (15351 & 64) != 0 ? o5z56vt6.dUI84 : false, (15351 & 128) != 0 ? o5z56vt6.oZ7qYn : null, (15351 & 256) != 0 ? o5z56vt6.rjljd6i : false, (15351 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? o5z56vt6.zPJpxWz : false, (15351 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? o5z56vt6.qLLw0g : ((Y2.Gyx10a.AAnYcst) this.$preLoadState).rjljd6i(), (15351 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? o5z56vt6.q1ORKN : null, (15351 & 4096) != 0 ? o5z56vt6.uTIfLNK0 : false, (15351 & 8192) != 0 ? o5z56vt6.uYRSwDm : null);
                MobileNumberChatPayeeUser mobileNumberChatPayeeUser = VPCProfile.this.mobileVpaUser;
                p217h2.MY3jR launchParams = VPCProfile.this.getLaunchParams();
                SubTitleDetails subTitleDetails = launchParams != null ? launchParams.getSubTitleDetails() : null;
                p217h2.VVpVRy preLoadBankDetails = VPCProfile.this.getPreLoadBankDetails();
                Pair pair = new Pair(((Y2.O5Z56VT6) VPCProfile.this.getState().getValue()).zDWsfFRp().eLbhX59K(), Boxing.boxBoolean(CollectionsKt.listOf((Object[]) new com.paytm.android.chat.viewmodels.RFQ3AA8[]{com.paytm.android.chat.viewmodels.RFQ3AA8.Admin, com.paytm.android.chat.viewmodels.RFQ3AA8.SuperAdmin}).contains(VPCProfile.this.selfMemberType)));
                List selfLinkedBanks = VPCProfile.this.getSelfLinkedBanks();
                com.paytm.android.chat.viewmodels.RFQ3AA8 rfq3aa8 = VPCProfile.this.selfMemberType;
                p217h2.MY3jR launchParams2 = VPCProfile.this.getLaunchParams();
                if (launchParams2 == null || !launchParams2.isVpaEntered()) {
                    p217h2.MY3jR launchParams3 = VPCProfile.this.getLaunchParams();
                    if (launchParams3 != null ? Intrinsics.areEqual(launchParams3.isEnteredMobileNo(), Boxing.boxBoolean(true)) : false) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                } else {
                    z10 = true;
                }
                p672w2.U080F u080f = this.$it;
                this.label = 1;
                objOsx7Pl0E = zKBAdSmw6jwGK.osx7Pl0E(u080f, o5z56vt6EszJ2B0a, mobileNumberChatPayeeUser, subTitleDetails, preLoadBankDetails, selfLinkedBanks, pair, rfq3aa8, z10, this);
                if (objOsx7Pl0E == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objOsx7Pl0E = obj;
            }
            final Y2.O5Z56VT6 o5z56vt7 = (Y2.O5Z56VT6) objOsx7Pl0E;
            VPCProfile.this.pRC4y(new Function1() { // from class: com.paytm.android.chat.viewmodels.UhFXwfhx
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return VPCProfile.I1KGSb0S.invokeSuspend$lambda$0(o5z56vt7, (Y2.O5Z56VT6) obj2);
                }
            });
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((I1KGSb0S) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Y2.O5Z56VT6 invokeSuspend$lambda$0(Y2.O5Z56VT6 o5z56vt6, Y2.O5Z56VT6 o5z56vt7) {
            return o5z56vt6;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class IMpOqqn extends SuspendLambda implements Function2 {
        final /* synthetic */ String $id$inlined;
        final /* synthetic */ kotlinx.coroutines.flow.HicDZW $this_transform;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ kotlinx.coroutines.flow.JQAVH njNibPNp;
            public final /* synthetic */ String vo5p9AUA;

            /* JADX INFO: renamed from: com.paytm.android.chat.viewmodels.VPCProfile$IMpOqqn$MY3jR$MY3jR, reason: collision with other inner class name */
            public static final class C1060MY3jR extends ContinuationImpl {
                Object L$0;
                Object L$1;
                int label;
                /* synthetic */ Object result;

                public C1060MY3jR(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return MY3jR.this.emit(null, this);
                }
            }

            public MY3jR(kotlinx.coroutines.flow.JQAVH jqavh, String str) {
                this.vo5p9AUA = str;
                this.njNibPNp = jqavh;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX WARN: Code restructure failed: missing block: B:22:0x006a, code lost:
            
                if (r9.emit(r8, r0) == r1) goto L40;
             */
            /* JADX WARN: Code restructure failed: missing block: B:34:0x00ab, code lost:
            
                if (r9.emit(r8, r0) == r1) goto L40;
             */
            /* JADX WARN: Code restructure failed: missing block: B:39:0x00c9, code lost:
            
                if (r9.emit(r8, r0) == r1) goto L40;
             */
            @Override // kotlinx.coroutines.flow.JQAVH
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object emit(java.lang.Object r8, kotlin.coroutines.Continuation r9) {
                /*
                    Method dump skipped, instruction units count: 213
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.viewmodels.VPCProfile.IMpOqqn.MY3jR.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public IMpOqqn(kotlinx.coroutines.flow.HicDZW hicDZW, Continuation continuation, String str) {
            super(2, continuation);
            this.$this_transform = hicDZW;
            this.$id$inlined = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            IMpOqqn iMpOqqn = new IMpOqqn(this.$this_transform, continuation, this.$id$inlined);
            iMpOqqn.L$0 = obj;
            return iMpOqqn;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.JQAVH jqavh = (kotlinx.coroutines.flow.JQAVH) this.L$0;
                kotlinx.coroutines.flow.HicDZW hicDZW = this.$this_transform;
                MY3jR mY3jR = new MY3jR(jqavh, this.$id$inlined);
                this.label = 1;
                if (hicDZW.collect(mY3jR, this) == coroutine_suspended) {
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
        public final Object invoke(kotlinx.coroutines.flow.JQAVH jqavh, Continuation<? super Unit> continuation) {
            return ((IMpOqqn) create(jqavh, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class ItX6BnZf extends SuspendLambda implements Function2 {
        int I$0;
        Object L$0;
        int label;

        public ItX6BnZf(Continuation<? super ItX6BnZf> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Y2.O5Z56VT6 invokeSuspend$lambda$1$lambda$0(boolean z10, Y2.O5Z56VT6 o5z56vt6) {
            return o5z56vt6.eszJ2B0a((15351 & 1) != 0 ? o5z56vt6.eszJ2B0a : z10, (15351 & 2) != 0 ? o5z56vt6.aXYSYCVY : false, (15351 & 4) != 0 ? o5z56vt6.eLbhX59K : false, (15351 & 8) != 0 ? o5z56vt6.zDWsfFRp : null, (15351 & 16) != 0 ? o5z56vt6.ivfTYNl : null, (15351 & 32) != 0 ? o5z56vt6.osx7Pl0E : false, (15351 & 64) != 0 ? o5z56vt6.dUI84 : false, (15351 & 128) != 0 ? o5z56vt6.oZ7qYn : null, (15351 & 256) != 0 ? o5z56vt6.rjljd6i : false, (15351 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? o5z56vt6.zPJpxWz : false, (15351 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? o5z56vt6.qLLw0g : null, (15351 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? o5z56vt6.q1ORKN : null, (15351 & 4096) != 0 ? o5z56vt6.uTIfLNK0 : false, (15351 & 8192) != 0 ? o5z56vt6.uYRSwDm : null);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCProfile.this.new ItX6BnZf(continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r6v1 */
        /* JADX WARN: Type inference failed for: r6v2 */
        /* JADX WARN: Type inference failed for: r6v4 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            VPCProfile vPCProfile;
            ItX6BnZf itX6BnZf;
            ?? r10;
            VPCProfile vPCProfile2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 == 1) {
                    int i11 = this.I$0;
                    VPCProfile vPCProfile3 = (VPCProfile) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    itX6BnZf = this;
                    r10 = i11;
                    vPCProfile = vPCProfile3;
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    vPCProfile2 = (VPCProfile) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                vPCProfile2.isPinCTAEnabled = true;
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            p672w2.U080F channel = VPCProfile.this.getChannel();
            if (channel != null) {
                vPCProfile = VPCProfile.this;
                boolean z10 = !((Y2.O5Z56VT6) vPCProfile.getState().getValue()).yxejkub();
                HashMap map = new HashMap();
                map.put(channel.myMyVU(), Boxing.boxInt(-1));
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put(channel.myMyVU(), channel);
                com.paytm.android.chat.usecase.channel.Gyx10a gyx10a = vPCProfile.pinUnPinUseCase;
                this.L$0 = vPCProfile;
                this.I$0 = z10 ? 1 : 0;
                this.label = 1;
                itX6BnZf = this;
                obj = gyx10a.zDWsfFRp(z10, "Search", map, linkedHashMap, "ChatProfile", itX6BnZf);
                r10 = z10;
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
            com.paytm.android.chat.usecase.channel.Bv3FS bv3FS = (com.paytm.android.chat.usecase.channel.Bv3FS) obj;
            if (!(bv3FS instanceof com.paytm.android.chat.usecase.channel.Bv3FS.MY3jR)) {
                if (!(bv3FS instanceof com.paytm.android.chat.usecase.channel.Bv3FS.AAnYcst)) {
                    throw new NoWhenBranchMatchedException();
                }
                vPCProfile.nMgzJAb(r10 != 0);
                if (r10 != 0) {
                    vPCProfile.nuVNgEgU(vPCProfile.utilityUseCase.getString(com.paytm.android.chat.LksRT6.chat_module_toast_fav_user_success), com.paytm.android.chat.utils.UjGBKKw.SUCCESS);
                } else {
                    vPCProfile.nuVNgEgU(vPCProfile.utilityUseCase.getString(com.paytm.android.chat.LksRT6.chat_module_toast_unfav_user_success), com.paytm.android.chat.utils.UjGBKKw.SUCCESS);
                }
                final boolean z11 = r10 != 0;
                vPCProfile.pRC4y(new Function1() { // from class: com.paytm.android.chat.viewmodels.Sk4GIh
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return VPCProfile.ItX6BnZf.invokeSuspend$lambda$1$lambda$0(z11, (Y2.O5Z56VT6) obj2);
                    }
                });
                itX6BnZf.L$0 = vPCProfile;
                itX6BnZf.label = 2;
                if (kotlinx.coroutines.VX4rr.aXYSYCVY(300L, this) != coroutine_suspended) {
                    vPCProfile2 = vPCProfile;
                    vPCProfile2.isPinCTAEnabled = true;
                }
                return coroutine_suspended;
            }
            vPCProfile.isPinCTAEnabled = true;
            vPCProfile.nuVNgEgU(vPCProfile.utilityUseCase.q1ORKN(com.paytm.android.chat.LksRT6.chat_cannot_fav_more_than_five_chat_error, String.valueOf(vPCProfile.configStore.pGHyP())), com.paytm.android.chat.utils.UjGBKKw.ERROR);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((ItX6BnZf) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends SuspendLambda implements Function2 {
        int label;

        public JQAVH(Continuation<? super JQAVH> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCProfile.this.new JQAVH(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0059, code lost:
        
            if (r1.emit(r2, r5) == r0) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x006f, code lost:
        
            if (r6.emit(r1, r5) == r0) goto L24;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r5.label
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L22
                if (r1 == r4) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                goto L1a
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L1a:
                kotlin.ResultKt.throwOnFailure(r6)
                goto L72
            L1e:
                kotlin.ResultKt.throwOnFailure(r6)
                goto L3a
            L22:
                kotlin.ResultKt.throwOnFailure(r6)
                com.paytm.android.chat.viewmodels.VPCProfile r6 = com.paytm.android.chat.viewmodels.VPCProfile.this
                com.paytm.android.chat.usecase.groups.JQAVH r6 = com.paytm.android.chat.viewmodels.VPCProfile.rOicYIrx(r6)
                com.paytm.android.chat.viewmodels.VPCProfile r1 = com.paytm.android.chat.viewmodels.VPCProfile.this
                w2.U080F r1 = r1.getChannel()
                r5.label = r4
                java.lang.Object r6 = r6.eszJ2B0a(r1, r5)
                if (r6 != r0) goto L3a
                goto L71
            L3a:
                com.paytm.android.chat.usecase.groups.NUIvmoc r6 = (com.paytm.android.chat.usecase.groups.NUIvmoc) r6
                if (r6 == 0) goto L5c
                java.lang.String r1 = r6.aXYSYCVY()
                boolean r1 = kotlin.text.StringsKt.isBlank(r1)
                if (r1 != 0) goto L5c
                com.paytm.android.chat.viewmodels.VPCProfile r1 = com.paytm.android.chat.viewmodels.VPCProfile.this
                kotlinx.coroutines.flow.AliKj1I r1 = com.paytm.android.chat.viewmodels.VPCProfile.uGNMI(r1)
                com.paytm.android.chat.viewmodels.VPCProfile$AAnYcst$U080F r2 = new com.paytm.android.chat.viewmodels.VPCProfile$AAnYcst$U080F
                r2.<init>(r6)
                r5.label = r3
                java.lang.Object r6 = r1.emit(r2, r5)
                if (r6 != r0) goto L72
                goto L71
            L5c:
                com.paytm.android.chat.viewmodels.VPCProfile r6 = com.paytm.android.chat.viewmodels.VPCProfile.this
                kotlinx.coroutines.flow.AliKj1I r6 = com.paytm.android.chat.viewmodels.VPCProfile.uGNMI(r6)
                com.paytm.android.chat.viewmodels.VPCProfile$AAnYcst$Gyx10a r1 = new com.paytm.android.chat.viewmodels.VPCProfile$AAnYcst$Gyx10a
                int r3 = com.paytm.android.chat.LksRT6.some_went_wrong
                r1.<init>(r3)
                r5.label = r2
                java.lang.Object r6 = r6.emit(r1, r5)
                if (r6 != r0) goto L72
            L71:
                return r0
            L72:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.viewmodels.VPCProfile.JQAVH.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((JQAVH) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Jg4Z0Io9 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $contactName;
        final /* synthetic */ String $phoneNumber;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Jg4Z0Io9(String str, String str2, Continuation<? super Jg4Z0Io9> continuation) {
            super(2, continuation);
            this.$contactName = str;
            this.$phoneNumber = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCProfile.this.new Jg4Z0Io9(this.$contactName, this.$phoneNumber, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.AliKj1I aliKj1I = VPCProfile.this._event;
                AAnYcst.C1059AAnYcst c1059AAnYcst = new AAnYcst.C1059AAnYcst(this.$contactName, this.$phoneNumber);
                this.label = 1;
                if (aliKj1I.emit(c1059AAnYcst, this) == coroutine_suspended) {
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
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((Jg4Z0Io9) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JmXmcSi extends SuspendLambda implements Function2 {
        final /* synthetic */ String $phoneNumber;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JmXmcSi(String str, Continuation<? super JmXmcSi> continuation) {
            super(2, continuation);
            this.$phoneNumber = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCProfile.this.new JmXmcSi(this.$phoneNumber, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.AliKj1I aliKj1I = VPCProfile.this._event;
                AAnYcst.MY3jR mY3jR = new AAnYcst.MY3jR(this.$phoneNumber);
                this.label = 1;
                if (aliKj1I.emit(mY3jR, this) == coroutine_suspended) {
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
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((JmXmcSi) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ String $name;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(String str, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$name = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Y2.O5Z56VT6 invokeSuspend$lambda$2$lambda$1$lambda$0(Y2.NUIvmoc nUIvmoc, Y2.O5Z56VT6 o5z56vt6) {
            return o5z56vt6.eszJ2B0a((15351 & 1) != 0 ? o5z56vt6.eszJ2B0a : false, (15351 & 2) != 0 ? o5z56vt6.aXYSYCVY : false, (15351 & 4) != 0 ? o5z56vt6.eLbhX59K : false, (15351 & 8) != 0 ? o5z56vt6.zDWsfFRp : nUIvmoc, (15351 & 16) != 0 ? o5z56vt6.ivfTYNl : null, (15351 & 32) != 0 ? o5z56vt6.osx7Pl0E : false, (15351 & 64) != 0 ? o5z56vt6.dUI84 : false, (15351 & 128) != 0 ? o5z56vt6.oZ7qYn : null, (15351 & 256) != 0 ? o5z56vt6.rjljd6i : false, (15351 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? o5z56vt6.zPJpxWz : false, (15351 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? o5z56vt6.qLLw0g : null, (15351 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? o5z56vt6.q1ORKN : null, (15351 & 4096) != 0 ? o5z56vt6.uTIfLNK0 : false, (15351 & 8192) != 0 ? o5z56vt6.uYRSwDm : null);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCProfile.this.new LNd998w(this.$name, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objEszJ2B0a;
            String str;
            VPCProfile vPCProfile;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    String channelUrl = VPCProfile.this.getChannelUrl();
                    if (channelUrl != null) {
                        VPCProfile vPCProfile2 = VPCProfile.this;
                        String str2 = this.$name;
                        com.paytm.android.chat.usecase.LNd998w lNd998w = vPCProfile2.groupOperationsUseCase;
                        com.paytm.android.chat.usecase.MY3jR mY3jR = com.paytm.android.chat.usecase.MY3jR.RENAME_GROUP;
                        this.L$0 = vPCProfile2;
                        this.L$1 = str2;
                        this.label = 1;
                        objEszJ2B0a = com.paytm.android.chat.usecase.LNd998w.MY3jR.eszJ2B0a(lNd998w, mY3jR, channelUrl, "ChatProfile", str2, null, null, null, this, 112, null);
                        if (objEszJ2B0a == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        str = str2;
                        vPCProfile = vPCProfile2;
                    }
                    return Unit.INSTANCE;
                }
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                String str3 = (String) this.L$1;
                vPCProfile = (VPCProfile) this.L$0;
                ResultKt.throwOnFailure(obj);
                str = str3;
                objEszJ2B0a = obj;
                vPCProfile.nuVNgEgU(vPCProfile.utilityUseCase.getString(com.paytm.android.chat.LksRT6.chat_message_group_name_success), com.paytm.android.chat.utils.UjGBKKw.SUCCESS);
                final Y2.NUIvmoc nUIvmocAXYSYCVY = Y2.NUIvmoc.aXYSYCVY(((Y2.O5Z56VT6) vPCProfile.getState().getValue()).ivfTYNl(), str, null, null, false, null, null, null, null, false, false, false, false, false, false, null, false, false, 131070, null);
            } catch (Throwable unused) {
                VPCProfile vPCProfile3 = VPCProfile.this;
                vPCProfile3.nuVNgEgU(vPCProfile3.utilityUseCase.getString(com.paytm.android.chat.LksRT6.chat_message_group_name_failure), com.paytm.android.chat.utils.UjGBKKw.ERROR);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LksRT6 extends SuspendLambda implements Function2 {
        final /* synthetic */ Y2.SFMiYa $data;
        final /* synthetic */ List<f2.RFQ3AA8.MY3jR> $listOfDataHolder;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LksRT6(Y2.SFMiYa sFMiYa, List<f2.RFQ3AA8.MY3jR> list, Continuation<? super LksRT6> continuation) {
            super(2, continuation);
            this.$data = sFMiYa;
            this.$listOfDataHolder = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCProfile.this.new LksRT6(this.$data, this.$listOfDataHolder, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.AliKj1I aliKj1I = VPCProfile.this._event;
                AAnYcst.W7Cnq5 w7Cnq5 = new AAnYcst.W7Cnq5(this.$data, this.$listOfDataHolder);
                this.label = 1;
                if (aliKj1I.emit(w7Cnq5, this) == coroutine_suspended) {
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
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LksRT6) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public Lx1jI(Continuation<? super Lx1jI> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VPCProfile.this.p9kPGd(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst implements MY3jR {
            public static final AAnYcst eszJ2B0a = new AAnYcst();
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class LNd998w implements MY3jR {
            public final String aXYSYCVY;
            public final String eLbhX59K;
            public final String eszJ2B0a;

            public LNd998w(String source, String str, String errorType) {
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(errorType, "errorType");
                this.eszJ2B0a = source;
                this.aXYSYCVY = str;
                this.eLbhX59K = errorType;
            }

            public final String aXYSYCVY() {
                return this.eszJ2B0a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof LNd998w)) {
                    return false;
                }
                LNd998w lNd998w = (LNd998w) obj;
                return Intrinsics.areEqual(this.eszJ2B0a, lNd998w.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, lNd998w.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, lNd998w.eLbhX59K);
            }

            public final String eszJ2B0a() {
                return this.eLbhX59K;
            }

            public int hashCode() {
                int iHashCode = this.eszJ2B0a.hashCode() * 31;
                String str = this.aXYSYCVY;
                return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.eLbhX59K.hashCode();
            }

            public String toString() {
                return "StartPaymentFlowError(source=" + this.eszJ2B0a + ", message=" + this.aXYSYCVY + ", errorType=" + this.eLbhX59K + ")";
            }
        }

        /* JADX INFO: renamed from: com.paytm.android.chat.viewmodels.VPCProfile$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1061MY3jR implements MY3jR {
            public final String aXYSYCVY;
            public final boolean eszJ2B0a;

            public C1061MY3jR(boolean z10, String source) {
                Intrinsics.checkNotNullParameter(source, "source");
                this.eszJ2B0a = z10;
                this.aXYSYCVY = source;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C1061MY3jR)) {
                    return false;
                }
                C1061MY3jR c1061MY3jR = (C1061MY3jR) obj;
                return this.eszJ2B0a == c1061MY3jR.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, c1061MY3jR.aXYSYCVY);
            }

            public final String eszJ2B0a() {
                return this.aXYSYCVY;
            }

            public int hashCode() {
                return (Boolean.hashCode(this.eszJ2B0a) * 31) + this.aXYSYCVY.hashCode();
            }

            public String toString() {
                return "LoaderState(isUserInfoRetrieving=" + this.eszJ2B0a + ", source=" + this.aXYSYCVY + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 implements MY3jR {
            public final MTSDKReceiverDetail aXYSYCVY;
            public final String eLbhX59K;
            public final String eszJ2B0a;

            public RFQ3AA8(String source, MTSDKReceiverDetail receiver, String id2) {
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(receiver, "receiver");
                Intrinsics.checkNotNullParameter(id2, "id");
                this.eszJ2B0a = source;
                this.aXYSYCVY = receiver;
                this.eLbhX59K = id2;
            }

            public final MTSDKReceiverDetail aXYSYCVY() {
                return this.aXYSYCVY;
            }

            public final String eLbhX59K() {
                return this.eszJ2B0a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof RFQ3AA8)) {
                    return false;
                }
                RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
                return Intrinsics.areEqual(this.eszJ2B0a, rfq3aa8.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, rfq3aa8.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, rfq3aa8.eLbhX59K);
            }

            public final String eszJ2B0a() {
                return this.eLbhX59K;
            }

            public int hashCode() {
                return (((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode();
            }

            public String toString() {
                return "StartPaymentFlow(source=" + this.eszJ2B0a + ", receiver=" + this.aXYSYCVY + ", id=" + this.eLbhX59K + ")";
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        final /* synthetic */ String $it;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(String str, Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
            this.$it = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCProfile.this.new N1vNRFSd(this.$it, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x0054, code lost:
        
            if (r5.emit(r1, r4) == r0) goto L18;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r4.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r5)     // Catch: java.lang.Exception -> L57
                goto L5a
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L1a:
                kotlin.ResultKt.throwOnFailure(r5)     // Catch: java.lang.Exception -> L57
                goto L36
            L1e:
                kotlin.ResultKt.throwOnFailure(r5)
                com.paytm.android.chat.viewmodels.VPCProfile r5 = com.paytm.android.chat.viewmodels.VPCProfile.this     // Catch: java.lang.Exception -> L57
                com.paytm.android.chat.data.repository.RFQ3AA8 r5 = com.paytm.android.chat.viewmodels.VPCProfile.nTsRtF9(r5)     // Catch: java.lang.Exception -> L57
                java.lang.String r1 = r4.$it     // Catch: java.lang.Exception -> L57
                java.util.List r1 = kotlin.collections.CollectionsKt.listOf(r1)     // Catch: java.lang.Exception -> L57
                r4.label = r3     // Catch: java.lang.Exception -> L57
                java.lang.Object r5 = r5.oG3PNj(r1, r4)     // Catch: java.lang.Exception -> L57
                if (r5 != r0) goto L36
                goto L56
            L36:
                com.paytm.android.chat.viewmodels.VPCProfile r5 = com.paytm.android.chat.viewmodels.VPCProfile.this     // Catch: java.lang.Exception -> L57
                com.paytm.android.chat.usecase.channel.Gyx10a r5 = com.paytm.android.chat.viewmodels.VPCProfile.hOufK(r5)     // Catch: java.lang.Exception -> L57
                java.lang.String r1 = r4.$it     // Catch: java.lang.Exception -> L57
                r5.eszJ2B0a(r1)     // Catch: java.lang.Exception -> L57
                com.paytm.android.chat.viewmodels.VPCProfile r5 = com.paytm.android.chat.viewmodels.VPCProfile.this     // Catch: java.lang.Exception -> L57
                com.paytm.android.chat.viewmodels.VPCProfile.zY0gbzI(r5)     // Catch: java.lang.Exception -> L57
                com.paytm.android.chat.viewmodels.VPCProfile r5 = com.paytm.android.chat.viewmodels.VPCProfile.this     // Catch: java.lang.Exception -> L57
                kotlinx.coroutines.flow.AliKj1I r5 = com.paytm.android.chat.viewmodels.VPCProfile.uGNMI(r5)     // Catch: java.lang.Exception -> L57
                com.paytm.android.chat.viewmodels.VPCProfile$AAnYcst$GU39Hcg r1 = com.paytm.android.chat.viewmodels.VPCProfile.AAnYcst.GU39Hcg.eszJ2B0a     // Catch: java.lang.Exception -> L57
                r4.label = r2     // Catch: java.lang.Exception -> L57
                java.lang.Object r5 = r5.emit(r1, r4)     // Catch: java.lang.Exception -> L57
                if (r5 != r0) goto L5a
            L56:
                return r0
            L57:
                com.paytm.android.chat.viewmodels.OTtpwH.eszJ2B0a()
            L5a:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.viewmodels.VPCProfile.N1vNRFSd.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class NUIvmoc extends SuspendLambda implements Function2 {
        Object L$0;
        int label;

        public NUIvmoc(Continuation<? super NUIvmoc> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCProfile.this.new NUIvmoc(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:34:0x00a5, code lost:
        
            if (r0.emit(r1, r14) == r11) goto L35;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                r14 = this;
                java.lang.Object r11 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r14.label
                r12 = 2
                r1 = 1
                if (r0 == 0) goto L27
                if (r0 == r1) goto L1b
                if (r0 != r12) goto L13
                kotlin.ResultKt.throwOnFailure(r15)
                goto La8
            L13:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L1b:
                java.lang.Object r0 = r14.L$0
                r1 = r0
                com.paytm.android.chat.viewmodels.VPCProfile r1 = (com.paytm.android.chat.viewmodels.VPCProfile) r1
                kotlin.ResultKt.throwOnFailure(r15)     // Catch: java.lang.Throwable -> L25
                r0 = r15
                goto L52
            L25:
                r0 = move-exception
                goto L69
            L27:
                kotlin.ResultKt.throwOnFailure(r15)
                com.paytm.android.chat.viewmodels.VPCProfile r0 = com.paytm.android.chat.viewmodels.VPCProfile.this
                java.lang.String r2 = r0.getChannelUrl()
                if (r2 == 0) goto La8
                com.paytm.android.chat.viewmodels.VPCProfile r13 = com.paytm.android.chat.viewmodels.VPCProfile.this
                com.paytm.android.chat.usecase.LNd998w r0 = com.paytm.android.chat.viewmodels.VPCProfile.dQccS3(r13)     // Catch: java.lang.Throwable -> L67
                com.paytm.android.chat.usecase.MY3jR r3 = com.paytm.android.chat.usecase.MY3jR.EXIT_GROUP     // Catch: java.lang.Throwable -> L67
                r4 = r3
                java.lang.String r3 = "ChatProfile"
                r14.L$0 = r13     // Catch: java.lang.Throwable -> L67
                r14.label = r1     // Catch: java.lang.Throwable -> L67
                r1 = r4
                r4 = 0
                r5 = 0
                r6 = 0
                r7 = 0
                r9 = 120(0x78, float:1.68E-43)
                r10 = 0
                r8 = r14
                java.lang.Object r0 = com.paytm.android.chat.usecase.LNd998w.MY3jR.eszJ2B0a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L67
                if (r0 != r11) goto L51
                goto La7
            L51:
                r1 = r13
            L52:
                V2.Bv3FS r0 = (V2.Bv3FS) r0     // Catch: java.lang.Throwable -> L25
                e3.LNd998w r0 = com.paytm.android.chat.viewmodels.VPCProfile.eeGvX4e(r1)     // Catch: java.lang.Throwable -> L25
                int r2 = com.paytm.android.chat.LksRT6.chat_leave_group_success     // Catch: java.lang.Throwable -> L25
                java.lang.String r0 = r0.getString(r2)     // Catch: java.lang.Throwable -> L25
                com.paytm.android.chat.utils.UjGBKKw r2 = com.paytm.android.chat.utils.UjGBKKw.SUCCESS     // Catch: java.lang.Throwable -> L25
                r1.nuVNgEgU(r0, r2)     // Catch: java.lang.Throwable -> L25
                com.paytm.android.chat.viewmodels.VPCProfile.kHUok5hr(r1)     // Catch: java.lang.Throwable -> L25
                goto La8
            L67:
                r0 = move-exception
                r1 = r13
            L69:
                e3.LNd998w r2 = com.paytm.android.chat.viewmodels.VPCProfile.eeGvX4e(r1)
                int r3 = com.paytm.android.chat.LksRT6.chat_leave_group_error
                java.lang.String r2 = r2.getString(r3)
                com.paytm.android.chat.utils.UjGBKKw r3 = com.paytm.android.chat.utils.UjGBKKw.ERROR
                r1.nuVNgEgU(r2, r3)
                U2.MY3jR r0 = com.paytm.android.chat.utils.AppUtilKt.dUI84(r0)
                if (r0 == 0) goto La8
                int r2 = r0.getErrorCode()
                r3 = 410(0x19a, float:5.75E-43)
                if (r2 == r3) goto L96
                int r2 = r0.getErrorCode()
                r3 = 401(0x191, float:5.62E-43)
                if (r2 == r3) goto L96
                int r0 = r0.getErrorCode()
                r2 = 403(0x193, float:5.65E-43)
                if (r0 != r2) goto La8
            L96:
                kotlinx.coroutines.flow.AliKj1I r0 = com.paytm.android.chat.viewmodels.VPCProfile.uGNMI(r1)
                com.paytm.android.chat.viewmodels.VPCProfile$AAnYcst$VVpVRy r1 = com.paytm.android.chat.viewmodels.VPCProfile.AAnYcst.VVpVRy.eszJ2B0a
                r2 = 0
                r14.L$0 = r2
                r14.label = r12
                java.lang.Object r0 = r0.emit(r1, r14)
                if (r0 != r11) goto La8
            La7:
                return r11
            La8:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.viewmodels.VPCProfile.NUIvmoc.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((NUIvmoc) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class O5Z56VT6 extends SuspendLambda implements Function2 {
        final /* synthetic */ Y2.SFMiYa $memberData;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public O5Z56VT6(Y2.SFMiYa sFMiYa, Continuation<? super O5Z56VT6> continuation) {
            super(2, continuation);
            this.$memberData = sFMiYa;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCProfile.this.new O5Z56VT6(this.$memberData, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:23:0x0081 A[Catch: all -> 0x0025, TryCatch #0 {all -> 0x0025, blocks: (B:10:0x0020, B:21:0x0070, B:23:0x0081, B:25:0x0087, B:28:0x0097, B:27:0x008d), top: B:45:0x0020 }] */
        /* JADX WARN: Code duplicated, block: B:27:0x008d A[Catch: all -> 0x0025, TryCatch #0 {all -> 0x0025, blocks: (B:10:0x0020, B:21:0x0070, B:23:0x0081, B:25:0x0087, B:28:0x0097, B:27:0x008d), top: B:45:0x0020 }] */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x00db, code lost:
        
            if (r0.emit(r1, r14) == r11) goto L42;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                Method dump skipped, instruction units count: 225
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.viewmodels.VPCProfile.O5Z56VT6.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((O5Z56VT6) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class PGzD6265 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        public PGzD6265(Continuation<? super PGzD6265> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            PGzD6265 pGzD6265 = VPCProfile.this.new PGzD6265(continuation);
            pGzD6265.L$0 = obj;
            return pGzD6265;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(MY3jR mY3jR, Continuation<? super Unit> continuation) {
            return ((PGzD6265) create(mY3jR, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            VPCProfile.this.qIyFhFZs((MY3jR) this.L$0);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Qq2TyU2J extends SuspendLambda implements Function2 {
        int label;

        public Qq2TyU2J(Continuation<? super Qq2TyU2J> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCProfile.this.new Qq2TyU2J(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            VPCProfile vPCProfile = VPCProfile.this;
            vPCProfile.puVo4fuE(vPCProfile.configStore.oqgjooY());
            VPCProfile vPCProfile2 = VPCProfile.this;
            vPCProfile2.groupProfileUserTypes = vPCProfile2.configStore.rtsRj();
            VPCProfile vPCProfile3 = VPCProfile.this;
            vPCProfile3.showIndianCountryCode = vPCProfile3.configStore.oFBLnx7();
            VPCProfile.this.configStore.oyaOvpOs();
            VPCProfile.this.configStore.gGesuy64();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((Qq2TyU2J) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class RFQ3AA8 {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[com.paytm.android.chat.viewmodels.RFQ3AA8.values().length];
            try {
                iArr[com.paytm.android.chat.viewmodels.RFQ3AA8.SuperAdmin.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[com.paytm.android.chat.viewmodels.RFQ3AA8.Admin.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RNKsLmd extends SuspendLambda implements Function2 {
        final /* synthetic */ Y2.Gyx10a $preLoadState;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RNKsLmd(Y2.Gyx10a gyx10a, Continuation<? super RNKsLmd> continuation) {
            super(2, continuation);
            this.$preLoadState = gyx10a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCProfile.this.new RNKsLmd(this.$preLoadState, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                p672w2.U080F channel = VPCProfile.this.getChannel();
                if (channel == null) {
                    return Unit.INSTANCE;
                }
                com.paytm.android.chat.usecase.moneytransfer.VVpVRy vVpVRy = VPCProfile.this.updateBankName;
                String strQLLw0g = ((Y2.Gyx10a.AAnYcst) this.$preLoadState).qLLw0g();
                String strDUI84 = ((Y2.Gyx10a.AAnYcst) this.$preLoadState).dUI84();
                ChatUserType chatUserTypeZPJpxWz = ((Y2.Gyx10a.AAnYcst) this.$preLoadState).zPJpxWz();
                String strZDWsfFRp = ((Y2.Gyx10a.AAnYcst) this.$preLoadState).zDWsfFRp();
                this.label = 1;
                if (vVpVRy.eszJ2B0a(channel, strQLLw0g, strDUI84, chatUserTypeZPJpxWz, strZDWsfFRp, this) == coroutine_suspended) {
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
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RNKsLmd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RkdvoZ extends SuspendLambda implements Function2 {
        int label;

        public RkdvoZ(Continuation<? super RkdvoZ> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCProfile.this.new RkdvoZ(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.AliKj1I aliKj1I = VPCProfile.this._event;
                AAnYcst.VI3TfJlk vI3TfJlk = AAnYcst.VI3TfJlk.eszJ2B0a;
                this.label = 1;
                if (aliKj1I.emit(vI3TfJlk, this) == coroutine_suspended) {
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
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RkdvoZ) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class SFMiYa extends SuspendLambda implements Function2 {
        final /* synthetic */ p672w2.U080F $mpcChannel;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SFMiYa(p672w2.U080F u080f, Continuation<? super SFMiYa> continuation) {
            super(2, continuation);
            this.$mpcChannel = u080f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCProfile.this.new SFMiYa(this.$mpcChannel, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa8 = VPCProfile.this.repository;
            String strMyMyVU = this.$mpcChannel.myMyVU();
            this.label = 1;
            Object objZDWsfFRp = rfq3aa8.zDWsfFRp(strMyMyVU, this);
            return objZDWsfFRp == coroutine_suspended ? coroutine_suspended : objZDWsfFRp;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super List<p552s2.LNd998w>> continuation) {
            return ((SFMiYa) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class U080F extends SuspendLambda implements Function2 {
        final /* synthetic */ p672w2.U080F $mpcChannel;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public U080F(p672w2.U080F u080f, Continuation<? super U080F> continuation) {
            super(2, continuation);
            this.$mpcChannel = u080f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCProfile.this.new U080F(this.$mpcChannel, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa8 = VPCProfile.this.repository;
            String strMyMyVU = this.$mpcChannel.myMyVU();
            this.label = 1;
            Object objEImdmIyv = rfq3aa8.eImdmIyv(strMyMyVU, this);
            return objEImdmIyv == coroutine_suspended ? coroutine_suspended : objEImdmIyv;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super List<p552s2.XbU7b>> continuation) {
            return ((U080F) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VI3TfJlk extends SuspendLambda implements Function2 {
        int label;

        public VI3TfJlk(Continuation<? super VI3TfJlk> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCProfile.this.new VI3TfJlk(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.AliKj1I aliKj1I = VPCProfile.this._event;
                AAnYcst.VVpVRy vVpVRy = AAnYcst.VVpVRy.eszJ2B0a;
                this.label = 1;
                if (aliKj1I.emit(vVpVRy, this) == coroutine_suspended) {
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
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((VI3TfJlk) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VVpVRy extends SuspendLambda implements Function2 {
        final /* synthetic */ p672w2.U080F $mpcChannel;
        int label;
        final /* synthetic */ VPCProfile this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VVpVRy(p672w2.U080F u080f, VPCProfile vPCProfile, Continuation<? super VVpVRy> continuation) {
            super(2, continuation);
            this.$mpcChannel = u080f;
            this.this$0 = vPCProfile;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new VVpVRy(this.$mpcChannel, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                if (StringsKt.equals("p2c::self_transfer", this.$mpcChannel.fIz14cTt(), true)) {
                    kotlinx.coroutines.flow.AliKj1I aliKj1I = this.this$0._event;
                    AAnYcst.LNd998w lNd998w = AAnYcst.LNd998w.eszJ2B0a;
                    this.label = 1;
                    if (aliKj1I.emit(lNd998w, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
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
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((VVpVRy) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $message;
        final /* synthetic */ com.paytm.android.chat.utils.UjGBKKw $snackBarVariant;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(String str, com.paytm.android.chat.utils.UjGBKKw ujGBKKw, Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
            this.$message = str;
            this.$snackBarVariant = ujGBKKw;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCProfile.this.new W7Cnq5(this.$message, this.$snackBarVariant, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.AliKj1I aliKj1I = VPCProfile.this._snackBarEvent;
                com.paytm.android.chat.viewmodels.W7Cnq5 w7Cnq5 = new com.paytm.android.chat.viewmodels.W7Cnq5(this.$message, this.$snackBarVariant);
                this.label = 1;
                if (aliKj1I.emit(w7Cnq5, this) == coroutine_suspended) {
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
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XR9Xco extends SuspendLambda implements Function2 {
        int label;

        public XR9Xco(Continuation<? super XR9Xco> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCProfile.this.new XR9Xco(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.AliKj1I aliKj1I = VPCProfile.this._event;
                AAnYcst.RFQ3AA8 rfq3aa8 = AAnYcst.RFQ3AA8.eszJ2B0a;
                this.label = 1;
                if (aliKj1I.emit(rfq3aa8, this) == coroutine_suspended) {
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
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((XR9Xco) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        final /* synthetic */ Y2.SFMiYa $memberData;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(Y2.SFMiYa sFMiYa, Continuation<? super XbU7b> continuation) {
            super(2, continuation);
            this.$memberData = sFMiYa;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCProfile.this.new XbU7b(this.$memberData, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:23:0x0081 A[Catch: all -> 0x0025, TryCatch #0 {all -> 0x0025, blocks: (B:10:0x0020, B:21:0x0070, B:23:0x0081, B:25:0x0087, B:28:0x0097, B:27:0x008d), top: B:45:0x0020 }] */
        /* JADX WARN: Code duplicated, block: B:27:0x008d A[Catch: all -> 0x0025, TryCatch #0 {all -> 0x0025, blocks: (B:10:0x0020, B:21:0x0070, B:23:0x0081, B:25:0x0087, B:28:0x0097, B:27:0x008d), top: B:45:0x0020 }] */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x00db, code lost:
        
            if (r0.emit(r1, r14) == r11) goto L42;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                Method dump skipped, instruction units count: 225
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.viewmodels.VPCProfile.XbU7b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class ZKBAd extends SuspendLambda implements Function2 {
        final /* synthetic */ Y2.JmXmcSi $linkedBankDetails;
        int label;
        final /* synthetic */ VPCProfile this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ZKBAd(Y2.JmXmcSi jmXmcSi, VPCProfile vPCProfile, Continuation<? super ZKBAd> continuation) {
            super(2, continuation);
            this.$linkedBankDetails = jmXmcSi;
            this.this$0 = vPCProfile;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new ZKBAd(this.$linkedBankDetails, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String strFIz14cTt;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                String strEszJ2B0a = this.$linkedBankDetails.eszJ2B0a();
                if (!StringsKt.isBlank(strEszJ2B0a)) {
                    kotlinx.coroutines.flow.AliKj1I aliKj1I = this.this$0._event;
                    AAnYcst.XbU7b xbU7b = new AAnYcst.XbU7b("paytmmp://cash_wallet?featuretype=cash_ledger&tab=upi&accRefId=" + strEszJ2B0a);
                    this.label = 1;
                    if (aliKj1I.emit(xbU7b, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            R2.N1vNRFSd n1vNRFSd = this.this$0.analyticsManager;
            R2.W7Cnq5 w7Cnq5 = R2.W7Cnq5.CHAT_OPEN_BANK_PASSBOOK;
            p672w2.U080F channel = this.this$0.getChannel();
            if (channel == null || (strFIz14cTt = channel.fIz14cTt()) == null) {
                strFIz14cTt = "";
            }
            n1vNRFSd.rjljd6i("chat-profile-screen", w7Cnq5, strFIz14cTt);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((ZKBAd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VPCProfile(com.paytm.android.chat.AAnYcst chatCommunicator, S2.MY3jR sessionManager, com.paytm.android.chat.data.repository.RFQ3AA8 repository, com.paytm.android.chat.managers.connectivity.HicDZW nexusManager, com.paytm.android.chat.managers.syncing.MY3jR syncManager, com.paytm.android.chat.usecase.channel.Gyx10a gyx10a, com.paytm.android.chat.usecase.Gyx10a resolvePaymentTransferDetail, com.paytm.android.chat.usecase.moneytransfer.W7Cnq5 preLoadMoneyTransfer, com.paytm.android.chat.usecase.moneytransfer.VVpVRy updateBankName, R2.N1vNRFSd analyticsManager, p097d3.LNd998w preloadMtAnalytics, com.paytm.android.chat.data.MY3jR configStore, p126e3.LNd998w utilityUseCase, com.paytm.android.chat.contact.GU39Hcg contactManager, com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR sharedPrefUtils, com.paytm.android.chat.usecase.LNd998w groupOperationsUseCase, com.paytm.android.chat.usecase.groups.JQAVH generateAndShareLinkUseCase, com.paytm.android.chat.usecase.messaging.MY3jR daakRolloutUseCase, kotlinx.coroutines.UjGBKKw ioDispatcher, kotlinx.coroutines.UjGBKKw defaultDispatcher) {
        super(Y2.O5Z56VT6.yxejkub.eszJ2B0a(), chatCommunicator);
        Intrinsics.checkNotNullParameter(chatCommunicator, "chatCommunicator");
        Intrinsics.checkNotNullParameter(sessionManager, "sessionManager");
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(nexusManager, "nexusManager");
        Intrinsics.checkNotNullParameter(syncManager, "syncManager");
        Intrinsics.checkNotNullParameter(gyx10a, pdEt.DuYmdMl);
        Intrinsics.checkNotNullParameter(resolvePaymentTransferDetail, "resolvePaymentTransferDetail");
        Intrinsics.checkNotNullParameter(preLoadMoneyTransfer, "preLoadMoneyTransfer");
        Intrinsics.checkNotNullParameter(updateBankName, "updateBankName");
        Intrinsics.checkNotNullParameter(analyticsManager, "analyticsManager");
        Intrinsics.checkNotNullParameter(preloadMtAnalytics, "preloadMtAnalytics");
        Intrinsics.checkNotNullParameter(configStore, "configStore");
        Intrinsics.checkNotNullParameter(utilityUseCase, "utilityUseCase");
        Intrinsics.checkNotNullParameter(contactManager, "contactManager");
        Intrinsics.checkNotNullParameter(sharedPrefUtils, "sharedPrefUtils");
        Intrinsics.checkNotNullParameter(groupOperationsUseCase, "groupOperationsUseCase");
        Intrinsics.checkNotNullParameter(generateAndShareLinkUseCase, "generateAndShareLinkUseCase");
        Intrinsics.checkNotNullParameter(daakRolloutUseCase, "daakRolloutUseCase");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        Intrinsics.checkNotNullParameter(defaultDispatcher, "defaultDispatcher");
        this.sessionManager = sessionManager;
        this.repository = repository;
        this.nexusManager = nexusManager;
        this.syncManager = syncManager;
        this.pinUnPinUseCase = gyx10a;
        this.resolvePaymentTransferDetail = resolvePaymentTransferDetail;
        this.preLoadMoneyTransfer = preLoadMoneyTransfer;
        this.updateBankName = updateBankName;
        this.analyticsManager = analyticsManager;
        this.preloadMtAnalytics = preloadMtAnalytics;
        this.configStore = configStore;
        this.utilityUseCase = utilityUseCase;
        this.contactManager = contactManager;
        this.sharedPrefUtils = sharedPrefUtils;
        this.groupOperationsUseCase = groupOperationsUseCase;
        this.generateAndShareLinkUseCase = generateAndShareLinkUseCase;
        this.daakRolloutUseCase = daakRolloutUseCase;
        this.ioDispatcher = ioDispatcher;
        this.defaultDispatcher = defaultDispatcher;
        kotlinx.coroutines.flow.ItX6BnZf itX6BnZfEszJ2B0a = kotlinx.coroutines.flow.FsJiNjAN.eszJ2B0a(Boolean.TRUE);
        this._isLoading = itX6BnZfEszJ2B0a;
        this.isLoading = itX6BnZfEszJ2B0a;
        kotlinx.coroutines.flow.AliKj1I aliKj1IAXYSYCVY = kotlinx.coroutines.flow.RNKsLmd.aXYSYCVY(0, 0, null, 7, null);
        this._event = aliKj1IAXYSYCVY;
        this.event = aliKj1IAXYSYCVY;
        kotlinx.coroutines.flow.AliKj1I aliKj1IAXYSYCVY2 = kotlinx.coroutines.flow.RNKsLmd.aXYSYCVY(0, 0, null, 7, null);
        this._snackBarEvent = aliKj1IAXYSYCVY2;
        this.snackBarEvent = aliKj1IAXYSYCVY2;
        this.source = "";
        this.pssButtonState = new com.paytm.android.chat.utils.GMtmhHQ(false, false, configStore.nyeBEo(), configStore.n84TFkA9(), new Function0() { // from class: com.paytm.android.chat.viewmodels.C7hy1o
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(VPCProfile.lOS5q());
            }
        });
        this.tappableUserTypes = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.viewmodels.MNBnd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return VPCProfile.nDrscDv(this.njNibPNp);
            }
        });
        this.listOfGroupMembers = CollectionsKt.emptyList();
        this.profileUIGenerator = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.viewmodels.XaeRKn
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return VPCProfile.tsmgBj0M(this.njNibPNp);
            }
        });
        this.isPinCTAEnabled = true;
        this.groupProfileUserTypes = "";
        this.showIndianCountryCode = true;
        this.PROFILE_CHANNEL_HANDLER_ID = "CHANNEL_HANDLER_GROUP_CHANNEL_PROFILE";
        this.selfMemberType = com.paytm.android.chat.viewmodels.RFQ3AA8.Member;
        ovlLw();
        j7Fl83();
    }

    public static final Y2.O5Z56VT6 bxY7oY(Y2.NUIvmoc nUIvmoc, Y2.O5Z56VT6 it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return it2.eszJ2B0a((15351 & 1) != 0 ? it2.eszJ2B0a : false, (15351 & 2) != 0 ? it2.aXYSYCVY : false, (15351 & 4) != 0 ? it2.eLbhX59K : false, (15351 & 8) != 0 ? it2.zDWsfFRp : nUIvmoc, (15351 & 16) != 0 ? it2.ivfTYNl : null, (15351 & 32) != 0 ? it2.osx7Pl0E : false, (15351 & 64) != 0 ? it2.dUI84 : false, (15351 & 128) != 0 ? it2.oZ7qYn : null, (15351 & 256) != 0 ? it2.rjljd6i : false, (15351 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? it2.zPJpxWz : false, (15351 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? it2.qLLw0g : null, (15351 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? it2.q1ORKN : null, (15351 & 4096) != 0 ? it2.uTIfLNK0 : false, (15351 & 8192) != 0 ? it2.uYRSwDm : null);
    }

    public static final Y2.O5Z56VT6 dPwO8aR(boolean z10, Y2.O5Z56VT6 it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return it2.eszJ2B0a((15351 & 1) != 0 ? it2.eszJ2B0a : false, (15351 & 2) != 0 ? it2.aXYSYCVY : false, (15351 & 4) != 0 ? it2.eLbhX59K : false, (15351 & 8) != 0 ? it2.zDWsfFRp : null, (15351 & 16) != 0 ? it2.ivfTYNl : null, (15351 & 32) != 0 ? it2.osx7Pl0E : false, (15351 & 64) != 0 ? it2.dUI84 : false, (15351 & 128) != 0 ? it2.oZ7qYn : null, (15351 & 256) != 0 ? it2.rjljd6i : false, (15351 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? it2.zPJpxWz : false, (15351 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? it2.qLLw0g : null, (15351 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? it2.q1ORKN : null, (15351 & 4096) != 0 ? it2.uTIfLNK0 : !z10, (15351 & 8192) != 0 ? it2.uYRSwDm : null);
    }

    public static final Y2.O5Z56VT6 eexffCIX(VPCProfile vPCProfile, boolean z10, Y2.O5Z56VT6 it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        Y2.O5Z56VT6 o5z56vt6 = (Y2.O5Z56VT6) vPCProfile.getState().getValue();
        return o5z56vt6.eszJ2B0a((15351 & 1) != 0 ? o5z56vt6.eszJ2B0a : false, (15351 & 2) != 0 ? o5z56vt6.aXYSYCVY : false, (15351 & 4) != 0 ? o5z56vt6.eLbhX59K : false, (15351 & 8) != 0 ? o5z56vt6.zDWsfFRp : null, (15351 & 16) != 0 ? o5z56vt6.ivfTYNl : null, (15351 & 32) != 0 ? o5z56vt6.osx7Pl0E : false, (15351 & 64) != 0 ? o5z56vt6.dUI84 : false, (15351 & 128) != 0 ? o5z56vt6.oZ7qYn : null, (15351 & 256) != 0 ? o5z56vt6.rjljd6i : z10, (15351 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? o5z56vt6.zPJpxWz : false, (15351 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? o5z56vt6.qLLw0g : null, (15351 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? o5z56vt6.q1ORKN : null, (15351 & 4096) != 0 ? o5z56vt6.uTIfLNK0 : false, (15351 & 8192) != 0 ? o5z56vt6.uYRSwDm : null);
    }

    public static final Y2.O5Z56VT6 gW1Jxr(Y2.VVpVRy vVpVRy, Y2.O5Z56VT6 it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return it2.eszJ2B0a((15351 & 1) != 0 ? it2.eszJ2B0a : false, (15351 & 2) != 0 ? it2.aXYSYCVY : false, (15351 & 4) != 0 ? it2.eLbhX59K : false, (15351 & 8) != 0 ? it2.zDWsfFRp : null, (15351 & 16) != 0 ? it2.ivfTYNl : null, (15351 & 32) != 0 ? it2.osx7Pl0E : false, (15351 & 64) != 0 ? it2.dUI84 : false, (15351 & 128) != 0 ? it2.oZ7qYn : vVpVRy, (15351 & 256) != 0 ? it2.rjljd6i : false, (15351 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? it2.zPJpxWz : false, (15351 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? it2.qLLw0g : null, (15351 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? it2.q1ORKN : null, (15351 & 4096) != 0 ? it2.uTIfLNK0 : false, (15351 & 8192) != 0 ? it2.uYRSwDm : null);
    }

    public static final Y2.O5Z56VT6 i79wcYC(Y2.NUIvmoc nUIvmoc, Y2.O5Z56VT6 it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return it2.eszJ2B0a((15351 & 1) != 0 ? it2.eszJ2B0a : false, (15351 & 2) != 0 ? it2.aXYSYCVY : false, (15351 & 4) != 0 ? it2.eLbhX59K : false, (15351 & 8) != 0 ? it2.zDWsfFRp : nUIvmoc, (15351 & 16) != 0 ? it2.ivfTYNl : null, (15351 & 32) != 0 ? it2.osx7Pl0E : false, (15351 & 64) != 0 ? it2.dUI84 : false, (15351 & 128) != 0 ? it2.oZ7qYn : null, (15351 & 256) != 0 ? it2.rjljd6i : false, (15351 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? it2.zPJpxWz : false, (15351 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? it2.qLLw0g : null, (15351 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? it2.q1ORKN : null, (15351 & 4096) != 0 ? it2.uTIfLNK0 : false, (15351 & 8192) != 0 ? it2.uYRSwDm : null);
    }

    public static final Y2.O5Z56VT6 jbLylZb7(Y2.NUIvmoc nUIvmoc, Y2.O5Z56VT6 it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return it2.eszJ2B0a((15351 & 1) != 0 ? it2.eszJ2B0a : false, (15351 & 2) != 0 ? it2.aXYSYCVY : false, (15351 & 4) != 0 ? it2.eLbhX59K : false, (15351 & 8) != 0 ? it2.zDWsfFRp : nUIvmoc, (15351 & 16) != 0 ? it2.ivfTYNl : null, (15351 & 32) != 0 ? it2.osx7Pl0E : false, (15351 & 64) != 0 ? it2.dUI84 : false, (15351 & 128) != 0 ? it2.oZ7qYn : null, (15351 & 256) != 0 ? it2.rjljd6i : false, (15351 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? it2.zPJpxWz : false, (15351 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? it2.qLLw0g : null, (15351 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? it2.q1ORKN : null, (15351 & 4096) != 0 ? it2.uTIfLNK0 : false, (15351 & 8192) != 0 ? it2.uYRSwDm : null);
    }

    public static final boolean lOS5q() {
        return false;
    }

    public static final Y2.O5Z56VT6 mVyDwN(Y2.O5Z56VT6 o5z56vt6, Y2.O5Z56VT6 it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return o5z56vt6;
    }

    public static final List nDrscDv(VPCProfile vPCProfile) {
        JsonObject jsonObject = (JsonObject) AppUtilKt.sMxPLer().fromJson(vPCProfile.groupProfileUserTypes, JsonObject.class);
        if (jsonObject == null || !jsonObject.has("userTypes")) {
            return CollectionsKt.emptyList();
        }
        JsonArray asJsonArray = jsonObject.get("userTypes").getAsJsonArray();
        ArrayList arrayList = new ArrayList();
        Intrinsics.checkNotNull(asJsonArray);
        Iterator<JsonElement> it2 = asJsonArray.iterator();
        while (it2.hasNext()) {
            arrayList.add(UserType.INSTANCE.eszJ2B0a(Integer.valueOf(it2.next().getAsInt())));
        }
        return arrayList;
    }

    private final void ovlLw() {
        q621agW(this.ioDispatcher, new Qq2TyU2J(null));
    }

    public static final com.paytm.android.chat.usecase.channel.ZKBAd tsmgBj0M(VPCProfile vPCProfile) {
        return new com.paytm.android.chat.usecase.channel.ZKBAd(vPCProfile.contactManager, new com.paytm.android.chat.viewmodels.XbU7b(vPCProfile.configStore.oyaOvpOs(), vPCProfile.chatGroupMaxMembers, vPCProfile.configStore.gGesuy64()), vPCProfile.utilityUseCase, vPCProfile.configStore, vPCProfile.pssButtonState, vPCProfile.daakRolloutUseCase);
    }

    public static final Y2.O5Z56VT6 vOPeUOp(Y2.N1vNRFSd n1vNRFSd, Y2.O5Z56VT6 it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return it2.eszJ2B0a((15351 & 1) != 0 ? it2.eszJ2B0a : false, (15351 & 2) != 0 ? it2.aXYSYCVY : false, (15351 & 4) != 0 ? it2.eLbhX59K : false, (15351 & 8) != 0 ? it2.zDWsfFRp : null, (15351 & 16) != 0 ? it2.ivfTYNl : null, (15351 & 32) != 0 ? it2.osx7Pl0E : false, (15351 & 64) != 0 ? it2.dUI84 : false, (15351 & 128) != 0 ? it2.oZ7qYn : null, (15351 & 256) != 0 ? it2.rjljd6i : false, (15351 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? it2.zPJpxWz : false, (15351 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? it2.qLLw0g : null, (15351 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? it2.q1ORKN : n1vNRFSd, (15351 & 4096) != 0 ? it2.uTIfLNK0 : false, (15351 & 8192) != 0 ? it2.uYRSwDm : null);
    }

    public static final Y2.O5Z56VT6 vvJ24K(Y2.NUIvmoc nUIvmoc, Y2.O5Z56VT6 it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return it2.eszJ2B0a((15351 & 1) != 0 ? it2.eszJ2B0a : false, (15351 & 2) != 0 ? it2.aXYSYCVY : false, (15351 & 4) != 0 ? it2.eLbhX59K : false, (15351 & 8) != 0 ? it2.zDWsfFRp : nUIvmoc, (15351 & 16) != 0 ? it2.ivfTYNl : null, (15351 & 32) != 0 ? it2.osx7Pl0E : false, (15351 & 64) != 0 ? it2.dUI84 : false, (15351 & 128) != 0 ? it2.oZ7qYn : null, (15351 & 256) != 0 ? it2.rjljd6i : false, (15351 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? it2.zPJpxWz : false, (15351 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? it2.qLLw0g : null, (15351 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? it2.q1ORKN : null, (15351 & 4096) != 0 ? it2.uTIfLNK0 : false, (15351 & 8192) != 0 ? it2.uYRSwDm : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void x2wCHV(Y2.Gyx10a preLoadState) {
        if (preLoadState instanceof Y2.Gyx10a.AAnYcst) {
            BaseViewModel.wsnPLH(this, null, new RNKsLmd(preLoadState, null), 1, null);
            Y2.NUIvmoc nUIvmocAXYSYCVY = Y2.NUIvmoc.aXYSYCVY(((Y2.O5Z56VT6) getState().getValue()).ivfTYNl(), null, null, null, false, null, null, null, PayButtonView.MY3jR.PRIMARY, true, false, false, false, false, false, null, false, false, 130175, null);
            ReceiverBankDetails receiverBankDetailsOZ7qYn = ((Y2.Gyx10a.AAnYcst) preLoadState).oZ7qYn();
            if (receiverBankDetailsOZ7qYn != null) {
                this.preLoadBankDetails = new p217h2.VVpVRy(receiverBankDetailsOZ7qYn.getAccountNumber(), receiverBankDetailsOZ7qYn.getIfscCode());
            }
            p672w2.U080F u080f = this.channel;
            if (u080f != null) {
                BaseViewModel.wsnPLH(this, null, new I1KGSb0S(nUIvmocAXYSYCVY, preLoadState, u080f, null), 1, null);
                return;
            }
            return;
        }
        if (preLoadState instanceof Y2.Gyx10a.RFQ3AA8) {
            if (((Y2.Gyx10a.RFQ3AA8) preLoadState).eszJ2B0a()) {
                final Y2.NUIvmoc nUIvmocAXYSYCVY2 = Y2.NUIvmoc.aXYSYCVY(((Y2.O5Z56VT6) getState().getValue()).ivfTYNl(), null, null, null, false, null, null, null, PayButtonView.MY3jR.PRIMARY, false, true, false, false, false, false, null, false, false, 130175, null);
                pRC4y(new Function1() { // from class: com.paytm.android.chat.viewmodels.HUx1xD
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return VPCProfile.i79wcYC(nUIvmocAXYSYCVY2, (Y2.O5Z56VT6) obj);
                    }
                });
                return;
            }
            return;
        }
        if (!(preLoadState instanceof Y2.Gyx10a.MY3jR)) {
            if (!(preLoadState instanceof Y2.Gyx10a.LNd998w)) {
                throw new NoWhenBranchMatchedException();
            }
            return;
        }
        final Y2.NUIvmoc nUIvmocAXYSYCVY3 = Y2.NUIvmoc.aXYSYCVY(((Y2.O5Z56VT6) getState().getValue()).ivfTYNl(), null, null, null, false, null, null, null, PayButtonView.MY3jR.PRIMARY, true, false, false, false, false, false, null, false, false, 130175, null);
        pRC4y(new Function1() { // from class: com.paytm.android.chat.viewmodels.EfnyevO
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VPCProfile.jbLylZb7(nUIvmocAXYSYCVY3, (Y2.O5Z56VT6) obj);
            }
        });
        Y2.Gyx10a.MY3jR mY3jR = (Y2.Gyx10a.MY3jR) preLoadState;
        if (mY3jR.aXYSYCVY() == Y2.Lx1jI.UNKNOWN || mY3jR.eszJ2B0a() == null) {
            return;
        }
        nuVNgEgU(mY3jR.eszJ2B0a(), com.paytm.android.chat.utils.UjGBKKw.ERROR);
    }

    public final void aVvcBYIN() {
        String strEszJ2B0a;
        p701x2.LNd998w lNd998wOG3PNj;
        p672w2.U080F u080f = this.channel;
        if (u080f == null || (lNd998wOG3PNj = u080f.oG3PNj()) == null || (strEszJ2B0a = x2.N1vNRFSd.MY3jR.eszJ2B0a(lNd998wOG3PNj, null, 1, null)) == null) {
            strEszJ2B0a = "";
        }
        p672w2.U080F u080f2 = this.channel;
        String strAB0u11 = u080f2 != null ? u080f2.aB0u11() : null;
        if (strAB0u11 != null && !com.paytm.android.chat.Bv3FS.mTWLV(strAB0u11)) {
            int i10 = 0;
            while (true) {
                if (i10 >= strAB0u11.length()) {
                    strAB0u11 = null;
                    break;
                } else if (!Character.isDigit(strAB0u11.charAt(i10))) {
                    break;
                } else {
                    i10++;
                }
            }
        } else {
            strAB0u11 = null;
            break;
        }
        BaseViewModel.wsnPLH(this, null, new Jg4Z0Io9(strAB0u11 != null ? strAB0u11 : "", strEszJ2B0a, null), 1, null);
    }

    public final void adXMZ(ChatPayeeUser chatPayeeUser) {
        this.receiver = chatPayeeUser;
    }

    public final void ahGz5t(Y2.SFMiYa memberData) {
        Intrinsics.checkNotNullParameter(memberData, "memberData");
        BaseViewModel.wsnPLH(this, null, new O5Z56VT6(memberData, null), 1, null);
    }

    /* JADX INFO: renamed from: b1ka9, reason: from getter */
    public final p217h2.VVpVRy getPreLoadBankDetails() {
        return this.preLoadBankDetails;
    }

    public final void bJqVw() {
        BaseViewModel.wsnPLH(this, null, new RkdvoZ(null), 1, null);
    }

    public final void bx8pGa() {
        final boolean zMTWLV = ((Y2.O5Z56VT6) getState().getValue()).mTWLV();
        pRC4y(new Function1() { // from class: com.paytm.android.chat.viewmodels.GJpNs6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VPCProfile.dPwO8aR(zMTWLV, (Y2.O5Z56VT6) obj);
            }
        });
        if (zMTWLV) {
            return;
        }
        yFlnvGrD();
    }

    /* JADX INFO: renamed from: c8t6q, reason: from getter */
    public final p217h2.MY3jR getLaunchParams() {
        return this.launchParams;
    }

    public final void cC1u7() {
        BaseViewModel.wsnPLH(this, null, new NUIvmoc(null), 1, null);
    }

    public final void cD2sVQK(p217h2.MY3jR mY3jR) {
        this.launchParams = mY3jR;
    }

    /* JADX INFO: renamed from: cSLNcU, reason: from getter */
    public final String getChannelUrl() {
        return this.channelUrl;
    }

    public final void dalcauvV() {
        if (this.isPinCTAEnabled) {
            this.isPinCTAEnabled = false;
            q621agW(this.ioDispatcher, new ItX6BnZf(null));
        }
    }

    public final void e6rmnLZn() {
        String strFIz14cTt;
        R2.N1vNRFSd n1vNRFSd = this.analyticsManager;
        R2.W7Cnq5 w7Cnq5 = R2.W7Cnq5.CHAT_GET_HELP_FOR_CONTACT_CLICKED;
        p672w2.U080F u080f = this.channel;
        if (u080f == null || (strFIz14cTt = u080f.fIz14cTt()) == null) {
            strFIz14cTt = "";
        }
        R2.N1vNRFSd.qLLw0g(n1vNRFSd, "chat-home-screen", w7Cnq5, "chat-home-screen", strFIz14cTt, null, null, null, null, "Profile", null, null, 1776, null);
    }

    /* JADX INFO: renamed from: eeLOeo0r, reason: from getter */
    public final kotlinx.coroutines.flow.CWlPQz9u getIsLoading() {
        return this.isLoading;
    }

    /* JADX INFO: renamed from: ewis9, reason: from getter */
    public final List getSelfLinkedBanks() {
        return this.selfLinkedBanks;
    }

    public final void f65E22u(Context context, p672w2.U080F channel, String passedRefId, String payClickId, Map extraInfo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(payClickId, "payClickId");
        if (this.preLoadMTCalled) {
            return;
        }
        this.preLoadMTCalled = true;
        q621agW(this.ioDispatcher, new EY5bX(context, channel, passedRefId, payClickId, extraInfo, null));
    }

    public final void fgJ48() {
        List listSorted = CollectionsKt.sorted(this.listOfGroupMembers);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSorted, 10));
        Iterator it2 = listSorted.iterator();
        while (it2.hasNext()) {
            arrayList.add(com.paytm.android.chat.usecase.channel.EY5bX.aXYSYCVY((p217h2.TPlO3) it2.next(), this.showIndianCountryCode));
        }
        final Y2.VVpVRy vVpVRyAXYSYCVY = Y2.VVpVRy.aXYSYCVY(((Y2.O5Z56VT6) getState().getValue()).zDWsfFRp(), false, false, null, arrayList, true, false, 0, 102, null);
        pRC4y(new Function1() { // from class: com.paytm.android.chat.viewmodels.HTDmd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VPCProfile.gW1Jxr(vVpVRyAXYSYCVY, (Y2.O5Z56VT6) obj);
            }
        });
    }

    public final void gQqCm(Activity activity, String id2, MTSDKReceiverDetail receiverDetail, MPCChatSourceTracker sourceTracker) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(sourceTracker, "sourceTracker");
        if (activity == null || receiverDetail == null) {
            return;
        }
        kotlinx.coroutines.IDClkQ0 iDClkQ0 = this.paymentJob;
        if (iDClkQ0 != null) {
            kotlinx.coroutines.IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        this.paymentJob = q621agW(this.ioDispatcher, new AliKj1I(activity, id2, receiverDetail, sourceTracker, null));
    }

    public final void gSaZIdj() {
        wbdsoq();
        rjEcYLh();
    }

    /* JADX INFO: renamed from: hLnhOuCL, reason: from getter */
    public final int getChatGroupMaxMembers() {
        return this.chatGroupMaxMembers;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void hvhb3(p672w2.U080F channel) {
        p701x2.LNd998w lNd998wOG3PNj = channel.oG3PNj();
        R2.N1vNRFSd n1vNRFSd = this.analyticsManager;
        R2.W7Cnq5 w7Cnq5 = R2.W7Cnq5.CHAT_PROFILE_SCREEN_LOAD;
        String[] strArr = new String[6];
        strArr[0] = n1vNRFSd.jAM6dcNA(channel, null).getFirst();
        strArr[1] = this.source;
        strArr[2] = String.valueOf(!channel.r5PETn());
        strArr[3] = String.valueOf(!this.isUTHMessagingEnabledForChannel && x2.RFQ3AA8.MY3jR.eszJ2B0a(lNd998wOG3PNj, null, 1, null));
        String strOZ7qYn = x2.AAnYcst.MY3jR.oZ7qYn(lNd998wOG3PNj, null, 1, null);
        strArr[4] = String.valueOf(!(strOZ7qYn == null || StringsKt.isBlank(strOZ7qYn)));
        String strFIz14cTt = channel.fIz14cTt();
        if (strFIz14cTt == null) {
            strFIz14cTt = "N/A";
        }
        strArr[5] = strFIz14cTt;
        n1vNRFSd.rjljd6i("chat-profile-screen", w7Cnq5, strArr);
    }

    public final void iu8f9oI(Y2.SFMiYa data, com.paytm.android.chat.viewmodels.RFQ3AA8 selfMemberType) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(selfMemberType, "selfMemberType");
        BaseViewModel.wsnPLH(this, null, new LksRT6(data, mam7B(data, selfMemberType), null), 1, null);
    }

    public final void jG8vLKI(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        p672w2.U080F u080f = this.channel;
        if (u080f == null) {
            return;
        }
        q621agW(this.ioDispatcher, new HicDZW(activity, u080f, null));
    }

    public final void jHZuq() {
        String strEszJ2B0a;
        p701x2.LNd998w lNd998wOG3PNj;
        p672w2.U080F u080f = this.channel;
        if (u080f == null || (lNd998wOG3PNj = u080f.oG3PNj()) == null || (strEszJ2B0a = x2.N1vNRFSd.MY3jR.eszJ2B0a(lNd998wOG3PNj, null, 1, null)) == null) {
            strEszJ2B0a = "";
        }
        BaseViewModel.wsnPLH(this, null, new JmXmcSi(strEszJ2B0a, null), 1, null);
    }

    public final void jU0WYe(final boolean showPreview) {
        BaseViewModel.wsnPLH(this, null, new GMtmhHQ(showPreview, this, null), 1, null);
        pRC4y(new Function1() { // from class: com.paytm.android.chat.viewmodels.F2eIDhA8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VPCProfile.eexffCIX(this.njNibPNp, showPreview, (Y2.O5Z56VT6) obj);
            }
        });
    }

    public final void jeZdGEk(Y2.JmXmcSi linkedBankDetails) {
        Intrinsics.checkNotNullParameter(linkedBankDetails, "linkedBankDetails");
        BaseViewModel.wsnPLH(this, null, new ZKBAd(linkedBankDetails, this, null), 1, null);
    }

    public final String kD6QDVn() {
        return this.configStore.yiLiUsMh();
    }

    /* JADX INFO: renamed from: l7N8t, reason: from getter */
    public final kotlinx.coroutines.flow.Qq2TyU2J getSnackBarEvent() {
        return this.snackBarEvent;
    }

    public final void lfkSI(Y2.SFMiYa memberData) {
        Intrinsics.checkNotNullParameter(memberData, "memberData");
        BaseViewModel.wsnPLH(this, null, new XbU7b(memberData, null), 1, null);
    }

    public final void lyNDS(List list) {
        this.selfLinkedBanks = list;
    }

    /* JADX INFO: renamed from: m9CVKvQy, reason: from getter */
    public final kotlinx.coroutines.flow.Qq2TyU2J getEvent() {
        return this.event;
    }

    public final void mHsPVeZ1() {
        BaseViewModel.wsnPLH(this, null, new H8UuVVi(null), 1, null);
    }

    /* JADX INFO: renamed from: mVdmkF, reason: from getter */
    public final ChatPayeeUser getReceiver() {
        return this.receiver;
    }

    public final List mam7B(Y2.SFMiYa tappedMember, com.paytm.android.chat.viewmodels.RFQ3AA8 currentMemberType) {
        ArrayList arrayList = new ArrayList();
        int i10 = com.paytm.android.chat.AXWzg4r.chat_ic_close_circle;
        int i11 = com.paytm.android.chat.LksRT6.chat_remove_from_group;
        int i12 = com.paytm.android.chat.Gyx10a.textNegativeStrong;
        int i13 = com.paytm.android.chat.Gyx10a.iconNegativeStrong;
        f2.RFQ3AA8.MY3jR mY3jR = new f2.RFQ3AA8.MY3jR("Remove From Group", i10, "Remove From Group", i11, i12, i13, false, 64, null);
        f2.RFQ3AA8.MY3jR mY3jR2 = new f2.RFQ3AA8.MY3jR("Make Group Admin", com.paytm.android.chat.AXWzg4r.chat_ic_make_admin, "Make Group Admin", com.paytm.android.chat.LksRT6.chat_make_admin, 0, 0, false, 112, null);
        f2.RFQ3AA8.MY3jR mY3jR3 = new f2.RFQ3AA8.MY3jR("Dismiss as Admin", com.paytm.android.chat.AXWzg4r.chat_ic_remove_customer, "Dismiss as Admin", com.paytm.android.chat.LksRT6.chat_dismiss_as_admin, i12, i13, false, 64, null);
        int i14 = RFQ3AA8.eszJ2B0a[currentMemberType.ordinal()];
        if (i14 == 1) {
            if (tappedMember.rjljd6i()) {
                arrayList.add(mY3jR3);
            } else {
                arrayList.add(mY3jR2);
            }
            arrayList.add(mY3jR);
            return arrayList;
        }
        if (i14 != 2) {
            return arrayList;
        }
        if (tappedMember.zDWsfFRp() == com.paytm.android.chat.viewmodels.RFQ3AA8.SuperAdmin) {
            int i15 = com.paytm.android.chat.Gyx10a.textNeutralWeak;
            int i16 = com.paytm.android.chat.Gyx10a.iconNeutralWeak;
            arrayList.add(f2.RFQ3AA8.MY3jR.aXYSYCVY(mY3jR3, null, 0, null, 0, i15, i16, false, 15, null));
            arrayList.add(f2.RFQ3AA8.MY3jR.aXYSYCVY(mY3jR, null, 0, null, 0, i15, i16, false, 15, null));
            return arrayList;
        }
        if (tappedMember.rjljd6i()) {
            arrayList.add(mY3jR3);
        } else {
            arrayList.add(mY3jR2);
        }
        arrayList.add(mY3jR);
        return arrayList;
    }

    public final void nMgzJAb(boolean shouldPin) {
        p672w2.U080F u080f;
        p217h2.GU39Hcg gU39HcgCeTXybVl;
        ChatType chatTypeEszJ2B0a;
        String strName;
        String strFIz14cTt;
        R2.N1vNRFSd n1vNRFSd = this.analyticsManager;
        R2.W7Cnq5 w7Cnq5 = R2.W7Cnq5.PIN_CHAT_CLICK;
        p672w2.U080F u080f2 = this.channel;
        String str = ((u080f2 != null && u080f2.gGesuy64()) || (u080f = this.channel) == null || (gU39HcgCeTXybVl = u080f.ceTXybVl()) == null || (chatTypeEszJ2B0a = gU39HcgCeTXybVl.eszJ2B0a()) == null || (strName = chatTypeEszJ2B0a.name()) == null) ? "" : strName;
        p672w2.U080F u080f3 = this.channel;
        n1vNRFSd.rjljd6i("chat-home-screen", w7Cnq5, str, "", "", (u080f3 == null || (strFIz14cTt = u080f3.fIz14cTt()) == null) ? "" : strFIz14cTt, String.valueOf(shouldPin), "Profile");
    }

    public final void nuVNgEgU(String message, com.paytm.android.chat.utils.UjGBKKw snackBarVariant) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(snackBarVariant, "snackBarVariant");
        BaseViewModel.wsnPLH(this, null, new W7Cnq5(message, snackBarVariant, null), 1, null);
    }

    public final void p7HVIC(String str) {
        this.channelUrl = str;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:101:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:106:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:108:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:109:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:113:0x0306 A[LOOP:2: B:111:0x0300->B:113:0x0306, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:119:0x0342  */
    /* JADX WARN: Code duplicated, block: B:121:0x0346  */
    /* JADX WARN: Code duplicated, block: B:123:0x034a  */
    /* JADX WARN: Code duplicated, block: B:124:0x0357  */
    /* JADX WARN: Code duplicated, block: B:127:0x035c  */
    /* JADX WARN: Code duplicated, block: B:128:0x035f  */
    /* JADX WARN: Code duplicated, block: B:76:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:81:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:84:0x0242  */
    /* JADX WARN: Code duplicated, block: B:85:0x0247  */
    /* JADX WARN: Code duplicated, block: B:89:0x0264 A[LOOP:1: B:87:0x025e->B:89:0x0264, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code duplicated, block: B:95:0x029f  */
    /* JADX WARN: Code duplicated, block: B:97:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:98:0x02b0  */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x02c8, code lost:
    
        if (r2 == r3) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x036f, code lost:
    
        if (r2 == r3) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x038e, code lost:
    
        if (r1.emit(r2, r14) == r3) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x01ac, code lost:
    
        if (r4 == r3) goto L135;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object p9kPGd(p672w2.U080F r36, kotlin.coroutines.Continuation r37) {
        /*
            Method dump skipped, instruction units count: 916
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.viewmodels.VPCProfile.p9kPGd(w2.U080F, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: pOWyalWZ, reason: from getter */
    public final p672w2.U080F getChannel() {
        return this.channel;
    }

    public final void pVONR3(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.source = str;
    }

    public final void puVo4fuE(int i10) {
        this.chatGroupMaxMembers = i10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void qIyFhFZs(MY3jR payButtonState) {
        String strFIz14cTt;
        String strFIz14cTt2;
        String strFIz14cTt3;
        String str = "chat";
        String str2 = "N/A";
        if (payButtonState instanceof MY3jR.C1061MY3jR) {
            final Y2.NUIvmoc nUIvmocAXYSYCVY = Y2.NUIvmoc.aXYSYCVY(((Y2.O5Z56VT6) getState().getValue()).ivfTYNl(), null, null, null, false, null, null, null, PayButtonView.MY3jR.SECONDARY, false, true, false, false, false, false, null, false, false, 130175, null);
            pRC4y(new Function1() { // from class: com.paytm.android.chat.viewmodels.CadWAic
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return VPCProfile.bxY7oY(nUIvmocAXYSYCVY, (Y2.O5Z56VT6) obj);
                }
            });
            R2.W7Cnq5 w7Cnq5 = R2.W7Cnq5.PAY_CTA_CLICK_GETUSERINFO;
            p217h2.MY3jR mY3jR = this.launchParams;
            if (mY3jR != null && mY3jR.isFromMT()) {
                str = "MT";
            }
            R2.N1vNRFSd n1vNRFSd = this.analyticsManager;
            String[] strArr = new String[6];
            strArr[0] = n1vNRFSd.jAM6dcNA(this.channel, null).getFirst();
            strArr[1] = ((MY3jR.C1061MY3jR) payButtonState).eszJ2B0a();
            strArr[2] = SDKConstants.FALSE;
            strArr[3] = String.valueOf(this.syncManager.yxejkub());
            strArr[4] = str;
            p672w2.U080F u080f = this.channel;
            if (u080f != null && (strFIz14cTt3 = u080f.fIz14cTt()) != null) {
                str2 = strFIz14cTt3;
            }
            strArr[5] = str2;
            n1vNRFSd.rjljd6i("main-chat-screen", w7Cnq5, strArr);
            return;
        }
        if (Intrinsics.areEqual(payButtonState, MY3jR.AAnYcst.eszJ2B0a)) {
            BaseViewModel.wsnPLH(this, null, new VI3TfJlk(null), 1, null);
            return;
        }
        if (!(payButtonState instanceof MY3jR.LNd998w)) {
            if (!(payButtonState instanceof MY3jR.RFQ3AA8)) {
                throw new NoWhenBranchMatchedException();
            }
            BaseViewModel.wsnPLH(this, null, new Gyx10a(payButtonState, null), 1, null);
            R2.W7Cnq5 w7Cnq6 = R2.W7Cnq5.PAY_CTA_CLICK_SUCCESS;
            p217h2.MY3jR mY3jR2 = this.launchParams;
            String str3 = (mY3jR2 == null || !mY3jR2.isFromMT()) ? "Chat" : "MT";
            R2.N1vNRFSd n1vNRFSd2 = this.analyticsManager;
            String[] strArr2 = new String[6];
            strArr2[0] = n1vNRFSd2.jAM6dcNA(this.channel, null).getFirst();
            strArr2[1] = ((MY3jR.RFQ3AA8) payButtonState).eLbhX59K();
            strArr2[2] = SDKConstants.FALSE;
            strArr2[3] = String.valueOf(this.syncManager.yxejkub());
            strArr2[4] = str3;
            p672w2.U080F u080f2 = this.channel;
            if (u080f2 != null && (strFIz14cTt = u080f2.fIz14cTt()) != null) {
                str2 = strFIz14cTt;
            }
            strArr2[5] = str2;
            n1vNRFSd2.rjljd6i("main-chat-screen", w7Cnq6, strArr2);
            return;
        }
        final Y2.NUIvmoc nUIvmocAXYSYCVY2 = Y2.NUIvmoc.aXYSYCVY(((Y2.O5Z56VT6) getState().getValue()).ivfTYNl(), null, null, null, false, null, null, null, PayButtonView.MY3jR.PRIMARY, true, false, false, false, false, false, null, false, false, 130175, null);
        pRC4y(new Function1() { // from class: com.paytm.android.chat.viewmodels.MkXy0K3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VPCProfile.vvJ24K(nUIvmocAXYSYCVY2, (Y2.O5Z56VT6) obj);
            }
        });
        R2.W7Cnq5 w7Cnq7 = R2.W7Cnq5.PAY_CTA_CLICK_FAIL;
        p217h2.MY3jR mY3jR3 = this.launchParams;
        if (mY3jR3 != null && mY3jR3.isFromMT()) {
            str = "MT";
        }
        R2.N1vNRFSd n1vNRFSd3 = this.analyticsManager;
        String[] strArr3 = new String[6];
        strArr3[0] = n1vNRFSd3.jAM6dcNA(this.channel, null).getFirst();
        MY3jR.LNd998w lNd998w = (MY3jR.LNd998w) payButtonState;
        strArr3[1] = lNd998w.aXYSYCVY();
        strArr3[2] = lNd998w.eszJ2B0a();
        strArr3[3] = String.valueOf(this.syncManager.yxejkub());
        strArr3[4] = str;
        p672w2.U080F u080f3 = this.channel;
        if (u080f3 != null && (strFIz14cTt2 = u080f3.fIz14cTt()) != null) {
            str2 = strFIz14cTt2;
        }
        strArr3[5] = str2;
        n1vNRFSd3.rjljd6i("main-chat-screen", w7Cnq7, strArr3);
    }

    public final void quq9gmL(boolean z10) {
        this.isUTHMessagingEnabledForChannel = z10;
    }

    public final void rFPiQv6() {
        String str = this.channelUrl;
        if (str != null) {
            BaseViewModel.wsnPLH(this, null, new N1vNRFSd(str, null), 1, null);
        }
    }

    /* JADX INFO: renamed from: rJf1uA1G, reason: from getter */
    public final List getListOfGroupMembers() {
        return this.listOfGroupMembers;
    }

    public final void rjEcYLh() {
        BaseViewModel.wsnPLH(this, null, new JQAVH(null), 1, null);
    }

    public final void roOlr() {
        p672w2.U080F u080f;
        p217h2.GU39Hcg gU39HcgCeTXybVl;
        ChatType chatTypeEszJ2B0a;
        String strName;
        String strFIz14cTt;
        R2.N1vNRFSd n1vNRFSd = this.analyticsManager;
        R2.W7Cnq5 w7Cnq5 = R2.W7Cnq5.DELETE_CHAT_CONFIRM;
        p672w2.U080F u080f2 = this.channel;
        String str = ((u080f2 != null && u080f2.gGesuy64()) || (u080f = this.channel) == null || (gU39HcgCeTXybVl = u080f.ceTXybVl()) == null || (chatTypeEszJ2B0a = gU39HcgCeTXybVl.eszJ2B0a()) == null || (strName = chatTypeEszJ2B0a.name()) == null) ? "" : strName;
        p672w2.U080F u080f3 = this.channel;
        n1vNRFSd.rjljd6i("chat-home-screen", w7Cnq5, str, "", "", "", (u080f3 == null || (strFIz14cTt = u080f3.fIz14cTt()) == null) ? "" : strFIz14cTt, "Profile");
    }

    public final String sgsBv() {
        return com.paytm.android.chat.Bv3FS.gA0EO(this.configStore.n84TFkA9().getDeeplink());
    }

    public final Object sisiEl(String str, Continuation continuation) {
        Object objCollect = this.repository.pfHToxF(str).collect(new AXWzg4r(), continuation);
        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    public final Map sjlceay(p672w2.U080F channel) {
        String strAXYSYCVY;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        p217h2.TPlO3 tPlO3YRhi0ouT = channel.yRhi0ouT();
        if (tPlO3YRhi0ouT == null) {
            tPlO3YRhi0ouT = new p217h2.TPlO3(null, false, null, null, null, null, null, null, false, null, false, false, null, null, null, null, null, null, null, false, false, false, false, null, false, null, null, null, null, null, null, IntCompanionObject.MAX_VALUE, null);
        }
        tPlO3YRhi0ouT.fIz14cTt(this.utilityUseCase.getString(com.paytm.android.chat.LksRT6.chat_you));
        String strGA0EO = com.paytm.android.chat.Bv3FS.gA0EO(tPlO3YRhi0ouT.bsO5Vo());
        if (strGA0EO == null) {
            G2.VI3TfJlk vI3TfJlkRtsRj = tPlO3YRhi0ouT.rtsRj();
            strGA0EO = vI3TfJlkRtsRj != null ? vI3TfJlkRtsRj.e13FQ6() : null;
        }
        tPlO3YRhi0ouT.m7KrVcu(strGA0EO);
        G2.VI3TfJlk vI3TfJlkRtsRj2 = tPlO3YRhi0ouT.rtsRj();
        if (vI3TfJlkRtsRj2 == null || (strAXYSYCVY = vI3TfJlkRtsRj2.aXYSYCVY()) == null) {
            strAXYSYCVY = "";
        }
        linkedHashMap.put(strAXYSYCVY, tPlO3YRhi0ouT);
        for (Map.Entry entry : channel.htsFy().entrySet()) {
            String str = (String) entry.getKey();
            p217h2.TPlO3 tPlO3 = (p217h2.TPlO3) entry.getValue();
            G2.VI3TfJlk vI3TfJlkRtsRj3 = tPlO3.rtsRj();
            ChannelMemberState channelMemberStateANB31q = vI3TfJlkRtsRj3 != null ? vI3TfJlkRtsRj3.aNB31q() : null;
            if (channelMemberStateANB31q != null && channelMemberStateANB31q != ChannelMemberState.LEFT) {
                tPlO3.sgXstV(channel.oG3PNj().zPJpxWz(str));
                tPlO3.myMyVU(true);
                linkedHashMap.put(str, tPlO3);
            }
        }
        return linkedHashMap;
    }

    public final com.paytm.android.chat.usecase.channel.ZKBAd smw6jwGK() {
        return (com.paytm.android.chat.usecase.channel.ZKBAd) this.profileUIGenerator.getValue();
    }

    public final void uahdTd() {
        BaseViewModel.wsnPLH(this, null, new XR9Xco(null), 1, null);
    }

    public final List um2Aw() {
        return (List) this.tappableUserTypes.getValue();
    }

    public final void vX83xAS8(String source, String id2, p672w2.U080F channel) {
        Continuation continuation;
        String str;
        MPCChatSourceTracker source2;
        Map<String, String> extraInfo;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(channel, "channel");
        p217h2.MY3jR mY3jR = this.launchParams;
        ChatPayeeUser receiver = mY3jR != null ? mY3jR.getReceiver() : null;
        p217h2.MY3jR mY3jR2 = this.launchParams;
        IJRDataModel paymentOption = mY3jR2 != null ? mY3jR2.getPaymentOption() : null;
        p217h2.MY3jR mY3jR3 = this.launchParams;
        if (mY3jR3 == null || (source2 = mY3jR3.getSource()) == null || (extraInfo = source2.getExtraInfo()) == null) {
            continuation = null;
            str = null;
        } else {
            str = extraInfo.get("mte_cust_id_vpa_dont_use");
            continuation = null;
        }
        kotlinx.coroutines.flow.Lx1jI.ydGaB1bU(kotlinx.coroutines.flow.Lx1jI.rrOpSI(kotlinx.coroutines.flow.Lx1jI.egsKh(new IMpOqqn(com.paytm.android.chat.usecase.Gyx10a.MY3jR.eszJ2B0a(this.resolvePaymentTransferDetail, source, channel, paymentOption, null, receiver, null, false, null, Boolean.TRUE, str, false, 1224, null), continuation, id2)), new PGzD6265(continuation)), androidx.lifecycle.CuakH3s9.eszJ2B0a(this));
    }

    public final void vZVj6pRS(Y2.SFMiYa memberData) {
        Intrinsics.checkNotNullParameter(memberData, "memberData");
        BaseViewModel.wsnPLH(this, null, new AfGFIA(memberData, null), 1, null);
    }

    public final void wbdsoq() {
        R2.N1vNRFSd.uTIfLNK0(this.analyticsManager, "chat-profile-screen", R2.W7Cnq5.CHAT_INVITE_TO_GROUP_CTA_CLICK, new String[]{this.utilityUseCase.getString(com.paytm.android.chat.LksRT6.chat_invite_via_link)}, null, null, 24, null);
    }

    public final void xh7Miikf() {
        BaseViewModel.wsnPLH(this, null, new GU39Hcg(null), 1, null);
    }

    public final void yFlnvGrD() {
        String strFIz14cTt;
        R2.N1vNRFSd n1vNRFSd = this.analyticsManager;
        R2.W7Cnq5 w7Cnq5 = R2.W7Cnq5.CHAT_ACCOUNT_DETAILS_SECTION_CLICKED;
        p672w2.U080F u080f = this.channel;
        if (u080f == null || (strFIz14cTt = u080f.fIz14cTt()) == null) {
            strFIz14cTt = "";
        }
        n1vNRFSd.rjljd6i("chat-profile-screen", w7Cnq5, strFIz14cTt);
    }

    public final void yTRok27e(Y2.Gyx10a state) {
        String strFIz14cTt;
        p097d3.LNd998w lNd998w = this.preloadMtAnalytics;
        p672w2.U080F u080f = this.channel;
        if (u080f == null || (strFIz14cTt = u080f.fIz14cTt()) == null) {
            strFIz14cTt = "N/A";
        }
        String str = strFIz14cTt;
        p217h2.MY3jR mY3jR = this.launchParams;
        d3.LNd998w.MY3jR.eszJ2B0a(lNd998w, state, "chat-profile-screen", str, (mY3jR == null || !mY3jR.isFromMT()) ? "Chat" : "MT", this.syncManager.yxejkub(), "Profile", (String) this.analyticsManager.jAM6dcNA(this.channel, null).getFirst(), null, 128, null);
    }

    public final void ywA25jds(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        BaseViewModel.wsnPLH(this, null, new LNd998w(name, null), 1, null);
    }

    public final void ziEMq() {
        Y2.N1vNRFSd n1vNRFSdELbhX59K = ((Y2.O5Z56VT6) getState().getValue()).eLbhX59K();
        if (n1vNRFSdELbhX59K != null) {
            if (!n1vNRFSdELbhX59K.dUI84()) {
                yFlnvGrD();
            }
            final Y2.N1vNRFSd n1vNRFSdELbhX59K2 = Y2.N1vNRFSd.eLbhX59K(n1vNRFSdELbhX59K, null, null, false, !n1vNRFSdELbhX59K.dUI84(), 7, null);
            pRC4y(new Function1() { // from class: com.paytm.android.chat.viewmodels.B7jyquGm
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return VPCProfile.vOPeUOp(n1vNRFSdELbhX59K2, (Y2.O5Z56VT6) obj);
                }
            });
        }
    }

    private final void j7Fl83() {
    }
}
