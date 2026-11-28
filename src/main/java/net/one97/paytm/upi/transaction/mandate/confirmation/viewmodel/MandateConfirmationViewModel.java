package net.one97.paytm.upi.transaction.mandate.confirmation.viewmodel;

import Ej.UpiPluginCheckBalanceModel;
import Io.AuthMandateRequestModelPlugin;
import Io.CreateMandateRequestModelPlugin;
import Io.CreateRecurringMandateRequestModelPlugin;
import Io.MandateDefaultResponseModelPlugin;
import Mj.UpiBankPspDetail;
import Mj.UpiCredsAllowed;
import Mj.UpiMultiPspProfileResponse;
import Mj.UpiProfileDetail;
import Mj.UpiRespDetails;
import Mj.UpiSinglePspBankAccount;
import Zo.CreateMandateUiModelPlugin;
import android.app.Activity;
import android.app.Application;
import android.text.TextUtils;
import android.view.View;
import android.widget.CompoundButton;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.CuakH3s9;
import androidx.lifecycle.ZKBAd;
import com.airbnb.lottie.LottieAnimationView;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.MNBnd;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.flow.AliKj1I;
import kotlinx.coroutines.flow.RNKsLmd;
import net.one97.paytm.cllibsdk.analytics.AnalyticsEventBuilder;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.accountlinking.singlebank.view.activity.SingleBankLinkingActivity;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.model.ItX6BnZf;
import net.one97.paytm.pluginupi.common.model.SFMiYa;
import net.one97.paytm.pluginupi.common.utils.GMtmhHQ;
import net.one97.paytm.pluginupi.common.utils.Gyx10a;
import net.one97.paytm.pluginupi.common.utils.VVpVRy;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import net.one97.paytm.postpaymentsdk.util.constants.PostPaymentConstants;
import net.one97.paytm.upi.common.util.U080F;
import net.one97.paytm.upi.transaction.mandate.utils.Bv3FS;
import net.one97.paytm.upi.transaction.mandate.utils.Lx1jI;
import net.one97.paytm.upi.transaction.mandate.utils.MandateMpinHelper;
import p524r4.HicDZW;
import p746yj.EY5bX;
import p780zo.ValidateVpaRespDetails;
import p780zo.ValidateVpaResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000´\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u001d\u0018\u00002\u00020\u00012\u00020\u0002B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ5\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001c\u001a\u00020\u00172\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\u00172\u0006\u0010!\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020\u00152\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020\u00172\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0017H\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010.\u001a\u00020\u00172\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0011H\u0002¢\u0006\u0004\b0\u00101J;\u00106\u001a\u0004\u0018\u00010\u00112\u0006\u00102\u001a\u00020\u00142\u0006\u00103\u001a\u00020\u00112\u0006\u00104\u001a\u00020\u00152\u0006\u00105\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b6\u00107J\u0017\u0010:\u001a\u00020\u00172\u0006\u00109\u001a\u000208H\u0016¢\u0006\u0004\b:\u0010;J\u0015\u0010>\u001a\u00020\u00172\u0006\u0010=\u001a\u00020<¢\u0006\u0004\b>\u0010?J\r\u0010@\u001a\u00020<¢\u0006\u0004\b@\u0010AJ\u0015\u0010B\u001a\u00020\u00172\u0006\u0010%\u001a\u00020$¢\u0006\u0004\bB\u0010)J\r\u0010C\u001a\u00020$¢\u0006\u0004\bC\u0010DJ\r\u0010E\u001a\u00020\u0015¢\u0006\u0004\bE\u0010FJ\r\u0010G\u001a\u00020\u0015¢\u0006\u0004\bG\u0010FJ\r\u0010H\u001a\u00020<¢\u0006\u0004\bH\u0010AJ\u001d\u0010K\u001a\u00020\u00172\u0006\u0010I\u001a\u00020\u00112\u0006\u0010J\u001a\u00020\u0011¢\u0006\u0004\bK\u0010LJ)\u0010O\u001a\u00020\u00172\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010N\u001a\u0004\u0018\u00010M2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\bO\u0010PJ-\u0010X\u001a\u00020\u00172\u0006\u0010R\u001a\u00020Q2\u0006\u0010T\u001a\u00020S2\u0006\u0010V\u001a\u00020U2\u0006\u0010W\u001a\u00020\u0011¢\u0006\u0004\bX\u0010YJ%\u0010Z\u001a\u00020\u00172\u0006\u0010R\u001a\u00020Q2\u0006\u0010T\u001a\u00020S2\u0006\u0010V\u001a\u00020U¢\u0006\u0004\bZ\u0010[J\u0017\u0010]\u001a\u00020\u00172\b\u0010\\\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b]\u0010^J\u0015\u0010a\u001a\u00020\u00172\u0006\u0010`\u001a\u00020_¢\u0006\u0004\ba\u0010bJ\u001d\u0010c\u001a\u00020\u00172\u0006\u0010%\u001a\u00020$2\u0006\u0010W\u001a\u00020<¢\u0006\u0004\bc\u0010dJ%\u0010e\u001a\u00020\u00172\u0006\u0010%\u001a\u00020$2\u0006\u00102\u001a\u00020\u00142\u0006\u0010W\u001a\u00020<¢\u0006\u0004\be\u0010fJ\u000f\u0010g\u001a\u00020\u0017H\u0016¢\u0006\u0004\bg\u0010+J!\u0010j\u001a\u00020\u00172\u0006\u0010h\u001a\u00020\u00112\b\u0010i\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\bj\u0010LJ!\u0010k\u001a\u00020\u00172\u0006\u0010h\u001a\u00020\u00112\b\u0010i\u001a\u0004\u0018\u00010\u0011H\u0007¢\u0006\u0004\bk\u0010LJ\u001f\u0010m\u001a\u00020\u00172\u0006\u0010h\u001a\u00020\u00112\u0006\u0010l\u001a\u00020\u0011H\u0007¢\u0006\u0004\bm\u0010LJ\u0017\u0010n\u001a\u00020\u00172\u0006\u0010h\u001a\u00020\u0011H\u0007¢\u0006\u0004\bn\u0010#J\u001f\u0010o\u001a\u00020\u00172\u0006\u0010h\u001a\u00020\u00112\u0006\u0010l\u001a\u00020\u0011H\u0007¢\u0006\u0004\bo\u0010LJ\u0017\u0010r\u001a\u00020\u00172\u0006\u0010q\u001a\u00020pH\u0016¢\u0006\u0004\br\u0010sJ\r\u0010u\u001a\u00020t¢\u0006\u0004\bu\u0010vJ\u0015\u0010w\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u001a¢\u0006\u0004\bw\u0010xJ\u001f\u0010{\u001a\u00020\u00172\b\u0010`\u001a\u0004\u0018\u00010y2\u0006\u0010z\u001a\u00020\u0015¢\u0006\u0004\b{\u0010|J\u0016\u0010\u007f\u001a\u00020~2\u0006\u0010}\u001a\u00020y¢\u0006\u0005\b\u007f\u0010\u0080\u0001J0\u0010\u0085\u0001\u001a\u00020\u00172\u0006\u0010`\u001a\u00020_2\n\u0010\u0082\u0001\u001a\u0005\u0018\u00010\u0081\u00012\n\u0010\u0084\u0001\u001a\u0005\u0018\u00010\u0083\u0001¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001JU\u0010\u008a\u0001\u001a\u0014\u0012\u0004\u0012\u00020y0\u0088\u0001j\t\u0012\u0004\u0012\u00020y`\u0089\u00012\u000f\u0010\u0087\u0001\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u001a2\u0006\u00103\u001a\u00020\u00112\u0006\u00104\u001a\u00020\u00152\u0006\u00105\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J4\u0010\u008c\u0001\u001a\u0004\u0018\u00010\u00142\u0006\u00103\u001a\u00020\u00112\u0006\u00104\u001a\u00020\u00152\u0006\u00105\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001JE\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u00142\u000f\u0010\u008e\u0001\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u001a2\u0006\u00103\u001a\u00020\u00112\u0006\u00104\u001a\u00020\u00152\u0006\u00105\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J\u001c\u0010\u0093\u0001\u001a\u00030\u0092\u00012\t\b\u0002\u0010\u0091\u0001\u001a\u00020\u0015¢\u0006\u0006\b\u0093\u0001\u0010\u0094\u0001J\u001e\u0010\u0095\u0001\u001a\u00020\u00152\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020_0\u001a¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001J#\u0010\u0099\u0001\u001a\u00020\u00152\u0007\u00105\u001a\u00030\u0097\u00012\b\u0010\u0098\u0001\u001a\u00030\u0097\u0001¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001J\u000f\u0010\u009b\u0001\u001a\u00020\u0017¢\u0006\u0005\b\u009b\u0001\u0010+J\u000f\u0010\u009c\u0001\u001a\u00020\u0017¢\u0006\u0005\b\u009c\u0001\u0010+J\u000f\u0010\u009d\u0001\u001a\u00020\u0017¢\u0006\u0005\b\u009d\u0001\u0010+J\u000f\u0010\u009e\u0001\u001a\u00020\u0017¢\u0006\u0005\b\u009e\u0001\u0010+J\u000f\u0010\u009f\u0001\u001a\u00020\u0017¢\u0006\u0005\b\u009f\u0001\u0010+J\u000f\u0010 \u0001\u001a\u00020\u0017¢\u0006\u0005\b \u0001\u0010+J\u000f\u0010¡\u0001\u001a\u00020\u0017¢\u0006\u0005\b¡\u0001\u0010+J\u000f\u0010¢\u0001\u001a\u00020\u0017¢\u0006\u0005\b¢\u0001\u0010+J\u000f\u0010£\u0001\u001a\u00020\u0017¢\u0006\u0005\b£\u0001\u0010+J\u000f\u0010¤\u0001\u001a\u00020\u0017¢\u0006\u0005\b¤\u0001\u0010+J\u000f\u0010¥\u0001\u001a\u00020\u0017¢\u0006\u0005\b¥\u0001\u0010+R\u0016\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¦\u0001\u0010§\u0001R\u0016\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¨\u0001\u0010©\u0001R\u0016\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\b\n\u0006\bª\u0001\u0010«\u0001R\u0016\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¬\u0001\u0010\u00ad\u0001R\u001b\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\u0010\n\u0006\b®\u0001\u0010¯\u0001\u001a\u0006\b°\u0001\u0010±\u0001R/\u0010¶\u0001\u001a\u0018\u0012\u0013\u0012\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u001a\u0018\u00010³\u00010²\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b´\u0001\u0010µ\u0001R!\u0010¹\u0001\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b·\u0001\u0010¸\u0001R'\u0010»\u0001\u001a\u0012\u0012\r\u0012\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00110³\u00010²\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bº\u0001\u0010µ\u0001R\u0019\u0010¾\u0001\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¼\u0001\u0010½\u0001R\u001b\u0010Á\u0001\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¿\u0001\u0010À\u0001R\u0018\u0010%\u001a\u00020$8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÂ\u0001\u0010Ã\u0001R\u0018\u0010I\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÄ\u0001\u0010½\u0001R\u0018\u0010=\u001a\u00020<8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÅ\u0001\u0010Æ\u0001R\u0019\u0010È\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÇ\u0001\u0010À\u0001R(\u0010Ì\u0001\u001a\u0013\u0012\u000e\u0012\f\u0012\u0005\u0012\u00030Ê\u0001\u0018\u00010É\u00010²\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bË\u0001\u0010µ\u0001R9\u0010Ò\u0001\u001a\"\u0012\u0004\u0012\u00020\u0014\u0012\u0005\u0012\u00030Î\u00010Í\u0001j\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0005\u0012\u00030Î\u0001`Ï\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÐ\u0001\u0010Ñ\u0001R\u001b\u0010Õ\u0001\u001a\u0004\u0018\u00010y8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÓ\u0001\u0010Ô\u0001R\u001b\u0010Ø\u0001\u001a\u0004\u0018\u00010_8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÖ\u0001\u0010×\u0001R\u0017\u0010Ú\u0001\u001a\u00020\u00118\u0002X\u0082D¢\u0006\b\n\u0006\bÙ\u0001\u0010½\u0001R,\u0010â\u0001\u001a\u0005\u0018\u00010Û\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÜ\u0001\u0010Ý\u0001\u001a\u0006\bÞ\u0001\u0010ß\u0001\"\u0006\bà\u0001\u0010á\u0001R,\u0010ê\u0001\u001a\u0005\u0018\u00010ã\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bä\u0001\u0010å\u0001\u001a\u0006\bæ\u0001\u0010ç\u0001\"\u0006\bè\u0001\u0010é\u0001R%\u0010ì\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u0002080³\u00010²\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bë\u0001\u0010µ\u0001R*\u0010ò\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u0002080³\u00010í\u00018\u0006¢\u0006\u0010\n\u0006\bî\u0001\u0010ï\u0001\u001a\u0006\bð\u0001\u0010ñ\u0001R)\u0010ô\u0001\u001a\u0012\u0012\r\u0012\u000b\u0012\u0004\u0012\u00020\u0014\u0018\u00010³\u00010²\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bó\u0001\u0010µ\u0001R(\u0010÷\u0001\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bõ\u0001\u0010ö\u0001\u001a\u0005\b÷\u0001\u0010F\"\u0006\bø\u0001\u0010ù\u0001R(\u0010û\u0001\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bú\u0001\u0010ö\u0001\u001a\u0005\bû\u0001\u0010F\"\u0006\bü\u0001\u0010ù\u0001R\"\u0010\u0081\u0002\u001a\u0004\u0018\u00010\u00148FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\bý\u0001\u0010þ\u0001\u001a\u0006\bÿ\u0001\u0010\u0080\u0002R#\u0010\u0087\u0002\u001a\t\u0012\u0004\u0012\u00020y0\u0082\u00028\u0006¢\u0006\u0010\n\u0006\b\u0083\u0002\u0010\u0084\u0002\u001a\u0006\b\u0085\u0002\u0010\u0086\u0002R#\u0010\u008a\u0002\u001a\t\u0012\u0004\u0012\u00020_0\u0082\u00028\u0006¢\u0006\u0010\n\u0006\b\u0088\u0002\u0010\u0084\u0002\u001a\u0006\b\u0089\u0002\u0010\u0086\u0002R(\u0010\u008e\u0002\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u008b\u0002\u0010ö\u0001\u001a\u0005\b\u008c\u0002\u0010F\"\u0006\b\u008d\u0002\u0010ù\u0001R*\u0010\u0090\u0002\u001a\u0018\u0012\u0013\u0012\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u001a\u0018\u00010³\u00010í\u00018F¢\u0006\b\u001a\u0006\b\u008f\u0002\u0010ñ\u0001R$\u0010\u0092\u0002\u001a\u0012\u0012\r\u0012\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00110³\u00010í\u00018F¢\u0006\b\u001a\u0006\b\u0091\u0002\u0010ñ\u0001R\u0015\u00102\u001a\u0004\u0018\u00010\u00148F¢\u0006\b\u001a\u0006\b\u0093\u0002\u0010\u0080\u0002R%\u0010\u0095\u0002\u001a\u0013\u0012\u000e\u0012\f\u0012\u0005\u0012\u00030Ê\u0001\u0018\u00010É\u00010í\u00018F¢\u0006\b\u001a\u0006\b\u0094\u0002\u0010ñ\u0001R\u0016\u0010\u0098\u0002\u001a\u0004\u0018\u00010_8F¢\u0006\b\u001a\u0006\b\u0096\u0002\u0010\u0097\u0002R4\u0010\u009b\u0002\u001a\"\u0012\u0004\u0012\u00020\u0014\u0012\u0005\u0012\u00030Î\u00010Í\u0001j\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0005\u0012\u00030Î\u0001`Ï\u00018F¢\u0006\b\u001a\u0006\b\u0099\u0002\u0010\u009a\u0002R\u0016\u0010\u009e\u0002\u001a\u0004\u0018\u00010y8F¢\u0006\b\u001a\u0006\b\u009c\u0002\u0010\u009d\u0002¨\u0006\u009f\u0002"}, d2 = {"Lnet/one97/paytm/upi/transaction/mandate/confirmation/viewmodel/MandateConfirmationViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Lnet/one97/paytm/upi/transaction/mandate/utils/MandateMpinHelper$MY3jR;", "Landroid/app/Application;", CJRConstants.APP, "Lnet/one97/paytm/pluginupi/common/repository/GU39Hcg;", "upiProfileRepository", "LHo/AAnYcst;", "upiMandateRepository", "Lep/AAnYcst;", "upiRequestMoneyRepository", "Lnet/one97/paytm/upi/transaction/mandate/utils/MandateMpinHelper;", "mpinHelper", "<init>", "(Landroid/app/Application;Lnet/one97/paytm/pluginupi/common/repository/GU39Hcg;LHo/AAnYcst;Lep/AAnYcst;Lnet/one97/paytm/upi/transaction/mandate/utils/MandateMpinHelper;)V", "Landroid/app/Activity;", "activity", "", HicDZW.KEY_ACC_REF_ID, "Lkotlin/Function1;", "LMj/AXWzg4r;", "", "predicate", "", "o8XBpFs", "(Landroid/app/Activity;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "", "bankList", "pOWyalWZ", "(Ljava/util/List;)V", "Lnet/one97/paytm/pluginupi/AAnYcst;", "ygu2r", "()Lnet/one97/paytm/pluginupi/AAnYcst;", "message", "xtQACAHT", "(Ljava/lang/String;)V", "LBo/AAnYcst;", "confirmationUiModel", "t6NhO2", "(LBo/AAnYcst;)Z", "kHUok5hr", "(LBo/AAnYcst;)V", "e6rmnLZn", "()V", "LIo/MY3jR;", "authMandateRequestModel", "nMgzJAb", "(LIo/MY3jR;)V", "nTsRtF9", "()Ljava/lang/String;", "defaultBank", "type", "isIPOTxn", "amount", "lJEvO", "(LMj/AXWzg4r;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Lnet/one97/paytm/pluginupi/common/model/ItX6BnZf;", "userUpiDetails", "vBYu1", "(Lnet/one97/paytm/pluginupi/common/model/ItX6BnZf;)V", "LHj/LNd998w;", "mandateSource", "um2Aw", "(LHj/LNd998w;)V", "gUh8W", "()LHj/LNd998w;", "smw6jwGK", "aaT6EaG", "()LBo/AAnYcst;", "p9kPGd", "()Z", "j7Fl83", "mbqfW", "vpa", "intentData", "mVyDwN", "(Ljava/lang/String;Ljava/lang/String;)V", "LHj/XbU7b;", "mandateTransactionType", "rOicYIrx", "(Landroid/app/Activity;LHj/XbU7b;Ljava/lang/String;)V", "Lnet/one97/paytm/pluginupi/selectbank/data/models/MY3jR$MY3jR;", "provider", "Landroidx/fragment/app/Fragment;", "context", "", "addBankRequestCode", "source", "yFlnvGrD", "(Lnet/one97/paytm/pluginupi/selectbank/data/models/MY3jR$MY3jR;Landroidx/fragment/app/Fragment;ILjava/lang/String;)V", "kwniG", "(Lnet/one97/paytm/pluginupi/selectbank/data/models/MY3jR$MY3jR;Landroidx/fragment/app/Fragment;I)V", "bankAccount", "ewis9", "(LMj/AXWzg4r;)V", "LGo/AAnYcst;", "bankAccountUI", "mVdmkF", "(LGo/AAnYcst;)V", "xh7Miikf", "(LBo/AAnYcst;LHj/LNd998w;)V", "jG8vLKI", "(LBo/AAnYcst;LMj/AXWzg4r;LHj/LNd998w;)V", "rtsRj", "mpin", "txnId", "bzHsCEa", "bbHLTg0", "initiationMode", "znIff", "p5ixf7A", "mO2eijT", "Lnet/one97/paytm/upi/transaction/mandate/utils/Lx1jI;", AddMoneyConstants.THIRD_PARTY_ERROR, "oFBLnx7", "(Lnet/one97/paytm/upi/transaction/mandate/utils/Lx1jI;)V", "LZo/MY3jR;", "cS1hSU", "()LZo/MY3jR;", "rJZoEBN", "()Ljava/util/List;", "LGo/RFQ3AA8;", "isChecked", "ywA25jds", "(LGo/RFQ3AA8;Z)V", "data", "Landroid/widget/CompoundButton$OnCheckedChangeListener;", "rFPiQv6", "(LGo/RFQ3AA8;)Landroid/widget/CompoundButton$OnCheckedChangeListener;", "Lcom/airbnb/lottie/LottieAnimationView;", "progressBar", "Landroid/view/View;", SDKConstants.CTA_ID_CHECK_BALANCE, "nuVNgEgU", "(LGo/AAnYcst;Lcom/airbnb/lottie/LottieAnimationView;Landroid/view/View;)V", "list", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "vtWRdB6", "(Ljava/util/List;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)Ljava/util/ArrayList;", "m8rcW6", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)LMj/AXWzg4r;", "supportedBanks", "aJzbOa5L", "(Ljava/util/List;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)LMj/AXWzg4r;", "isSelectedByDefault", "LGo/MY3jR;", "zY0gbzI", "(Z)LGo/MY3jR;", "ytuWpJ", "(Ljava/util/List;)Z", "", "minAmount", "mtvoSHYx", "(DD)Z", "cSLNcU", "sjlceay", "hLnhOuCL", "m9CVKvQy", "c8t6q", "rJf1uA1G", "kD6QDVn", "mam7B", "rjEcYLh", "wbdsoq", "pYrsb", "njNibPNp", "Landroid/app/Application;", "vo5p9AUA", "Lnet/one97/paytm/pluginupi/common/repository/GU39Hcg;", "gmzPK", "LHo/AAnYcst;", "zYD7SXW6", "Lep/AAnYcst;", "xINpNt2d", "Lnet/one97/paytm/upi/transaction/mandate/utils/MandateMpinHelper;", "getMpinHelper", "()Lnet/one97/paytm/upi/transaction/mandate/utils/MandateMpinHelper;", "Landroidx/lifecycle/AfGFIA;", "LHo/MY3jR;", "fdmP9GD", "Landroidx/lifecycle/AfGFIA;", "_bankList", "vskcqLTQ", "Ljava/util/List;", "unfilterBankList", "pz7TsV", "_validateVPAResponse", "dNE3s", "Ljava/lang/String;", "_txnId", "i2VlO", "LMj/AXWzg4r;", "_defaultBank", "zigsCJW", "LBo/AAnYcst;", "ca3iT", "bBHqyf", "LHj/LNd998w;", "xnFvJEz", "_primaryBank", "Lnet/one97/paytm/upi/transaction/mandate/utils/GU39Hcg;", "LIo/W7Cnq5;", "cOkM2", "_authorizeMandateLiveData", "Ljava/util/HashMap;", "LEj/LNd998w;", "Lkotlin/collections/HashMap;", "sRtu3PUY", "Ljava/util/HashMap;", "_balanceMapper", "ytgMq", "LGo/RFQ3AA8;", "_selectedBankItemView", "lw3QOa", "LGo/AAnYcst;", "_selectedCheckBalanceBankAccountItem", "qLTwSRg", "deviceLinkErrorCode", "Lnet/one97/paytm/pluginupi/common/network/N1vNRFSd;", "kEFka3", "Lnet/one97/paytm/pluginupi/common/network/N1vNRFSd;", "fxjjp3L", "()Lnet/one97/paytm/pluginupi/common/network/N1vNRFSd;", "b1ka9", "(Lnet/one97/paytm/pluginupi/common/network/N1vNRFSd;)V", "authorizeError", "LMj/U080F;", "nhkrxQ", "LMj/U080F;", "getUpiMultiPspProfileResponse", "()LMj/U080F;", "setUpiMultiPspProfileResponse", "(LMj/U080F;)V", "upiMultiPspProfileResponse", "gzG2nSGx", "_openSetMpinScreen", "Landroidx/lifecycle/ZKBAd;", "aunfN", "Landroidx/lifecycle/ZKBAd;", "kYt7w", "()Landroidx/lifecycle/ZKBAd;", "openSetMpinScreen", "lxTJQA", "selectedBank", "c7YX1WU9", "Z", "isRecurring", "setRecurring", "(Z)V", "unpHX", "isFromH5", "sgsBv", "jac3rpKK", "Lkotlin/Lazy;", "eGN7m5", "()LMj/AXWzg4r;", "primaryBank", "Lkotlinx/coroutines/flow/AliKj1I;", "egwiL", "Lkotlinx/coroutines/flow/AliKj1I;", "lLajV96G", "()Lkotlinx/coroutines/flow/AliKj1I;", "bankAccountCallbackFlow", "hPPIn", "rGuJugJ", "checkBalanceAccountCallbackFlow", "tEbMphw", "getSendGTMBankList", "l7N8t", "sendGTMBankList", "lRish", "bankAccountList", "mpAwBV", "validateVpaResponse", "hOufK", "xaBTL6e", "authorizeMandateLiveData", "mnnFu", "()LGo/AAnYcst;", "selectedCheckBalanceBankAccountItem", "lAA5v0F", "()Ljava/util/HashMap;", "balanceMapper", "ahxwvx7", "()LGo/RFQ3AA8;", "selectedBankItemView", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MandateConfirmationViewModel extends AndroidViewModel implements MandateMpinHelper.MY3jR {

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public final ZKBAd openSetMpinScreen;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public Hj.LNd998w mandateSource;

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public boolean isRecurring;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public final AfGFIA _authorizeMandateLiveData;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public String vpa;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public String _txnId;

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public final AliKj1I bankAccountCallbackFlow;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public AfGFIA _bankList;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final Ho.AAnYcst upiMandateRepository;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public final AfGFIA _openSetMpinScreen;

    /* JADX INFO: renamed from: hPPIn, reason: from kotlin metadata */
    public final AliKj1I checkBalanceAccountCallbackFlow;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public UpiSinglePspBankAccount _defaultBank;

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public final Lazy primaryBank;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public net.one97.paytm.pluginupi.common.network.N1vNRFSd authorizeError;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public Go.AAnYcst _selectedCheckBalanceBankAccountItem;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public AfGFIA selectedBank;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public UpiMultiPspProfileResponse upiMultiPspProfileResponse;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final Application app;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public final AfGFIA _validateVPAResponse;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public final String deviceLinkErrorCode;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public HashMap _balanceMapper;

    /* JADX INFO: renamed from: tEbMphw, reason: from kotlin metadata */
    public boolean sendGTMBankList;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public boolean isFromH5;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final net.one97.paytm.pluginupi.common.repository.GU39Hcg upiProfileRepository;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public List unfilterBankList;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final MandateMpinHelper mpinHelper;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public UpiSinglePspBankAccount _primaryBank;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public Go.RFQ3AA8 _selectedBankItemView;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final p148ep.AAnYcst upiRequestMoneyRepository;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public Bo.AAnYcst confirmationUiModel;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Ho.AAnYcst.MY3jR {
        public AAnYcst() {
        }

        @Override // Ho.AAnYcst.MY3jR
        public void eszJ2B0a(SFMiYa response) {
            Intrinsics.checkNotNullParameter(response, "response");
            if (response instanceof MandateDefaultResponseModelPlugin) {
                MandateDefaultResponseModelPlugin mandateDefaultResponseModelPlugin = (MandateDefaultResponseModelPlugin) response;
                if (!Intrinsics.areEqual(Hj.MY3jR.FAILURE.getType(), mandateDefaultResponseModelPlugin.getStatus())) {
                    MandateConfirmationViewModel.this._authorizeMandateLiveData.setValue(new net.one97.paytm.upi.transaction.mandate.utils.GU39Hcg(Bv3FS.SUCCESS, response, null, false, 12, null));
                    return;
                }
                MandateConfirmationViewModel.this.b1ka9(new net.one97.paytm.pluginupi.common.network.N1vNRFSd("FAILURE", mandateDefaultResponseModelPlugin.getRespMessage()));
                if (!Intrinsics.areEqual(mandateDefaultResponseModelPlugin.getRespCode(), MandateConfirmationViewModel.this.deviceLinkErrorCode)) {
                    MandateConfirmationViewModel.this._authorizeMandateLiveData.setValue(new net.one97.paytm.upi.transaction.mandate.utils.GU39Hcg(Bv3FS.ERROR, null, new Lx1jI.MY3jR(mandateDefaultResponseModelPlugin.getRespMessage()), false, 10, null));
                } else {
                    ZTkvew3.rrOpSI();
                    MandateConfirmationViewModel.this._authorizeMandateLiveData.setValue(new net.one97.paytm.upi.transaction.mandate.utils.GU39Hcg(Bv3FS.ERROR, null, Lx1jI.RFQ3AA8.eszJ2B0a, false, 10, null));
                }
            }
        }

        @Override // Ho.AAnYcst.MY3jR
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            MandateConfirmationViewModel.this.b1ka9(n1vNRFSd);
            String str = n1vNRFSd != null ? n1vNRFSd.getmErrorCode() : null;
            if (str == null) {
                str = "";
            }
            if (Gyx10a.ydGaB1bU(str)) {
                MandateConfirmationViewModel.this._authorizeMandateLiveData.setValue(new net.one97.paytm.upi.transaction.mandate.utils.GU39Hcg(Bv3FS.ERROR, null, Lx1jI.JQAVH.eszJ2B0a, false, 10, null));
            } else {
                MandateConfirmationViewModel.this._authorizeMandateLiveData.setValue(new net.one97.paytm.upi.transaction.mandate.utils.GU39Hcg(Bv3FS.ERROR, null, Lx1jI.W7Cnq5.eszJ2B0a, false, 10, null));
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg implements net.one97.paytm.pluginupi.common.network.RFQ3AA8 {
        public final /* synthetic */ MandateConfirmationViewModel aXYSYCVY;
        public final /* synthetic */ String eszJ2B0a;

        public GU39Hcg(String str, MandateConfirmationViewModel mandateConfirmationViewModel) {
            this.eszJ2B0a = str;
            this.aXYSYCVY = mandateConfirmationViewModel;
        }

        @Override // net.one97.paytm.pluginupi.common.network.RFQ3AA8
        public void eszJ2B0a(IJRPaytmDataModel iJRPaytmDataModel) {
            String name;
            if (iJRPaytmDataModel instanceof ValidateVpaResponse) {
                ValidateVpaResponse validateVpaResponse = (ValidateVpaResponse) iJRPaytmDataModel;
                String respCode = validateVpaResponse.getRespCode();
                String str = "";
                if (respCode == null) {
                    respCode = "";
                }
                if (StringsKt.equals(validateVpaResponse.getStatus(), "success", true) && StringsKt.equals("0", respCode, true)) {
                    ValidateVpaRespDetails respDetails = validateVpaResponse.getRespDetails();
                    if (respDetails != null && (name = respDetails.getName()) != null) {
                        str = name;
                    }
                    if (!TextUtils.isEmpty(str)) {
                        ValidateVpaRespDetails respDetails2 = validateVpaResponse.getRespDetails();
                        if (respDetails2 != null) {
                            respDetails2.setVpa(this.eszJ2B0a);
                        }
                        this.aXYSYCVY._validateVPAResponse.postValue(Ho.MY3jR.C0074MY3jR.dUI84(Ho.MY3jR.ivfTYNl, str, false, 2, null));
                        return;
                    }
                }
            }
            this.aXYSYCVY._validateVPAResponse.postValue(Ho.MY3jR.C0074MY3jR.eLbhX59K(Ho.MY3jR.ivfTYNl, null, false, 2, null));
        }

        @Override // net.one97.paytm.pluginupi.common.network.RFQ3AA8
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            this.aXYSYCVY._validateVPAResponse.postValue(Ho.MY3jR.C0074MY3jR.eLbhX59K(Ho.MY3jR.ivfTYNl, null, false, 2, null));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements Ho.AAnYcst.MY3jR {
        public LNd998w() {
        }

        @Override // Ho.AAnYcst.MY3jR
        public void eszJ2B0a(SFMiYa response) {
            Intrinsics.checkNotNullParameter(response, "response");
            if (response instanceof MandateDefaultResponseModelPlugin) {
                MandateDefaultResponseModelPlugin mandateDefaultResponseModelPlugin = (MandateDefaultResponseModelPlugin) response;
                if (!Intrinsics.areEqual(Hj.MY3jR.FAILURE.getType(), mandateDefaultResponseModelPlugin.getStatus())) {
                    MandateConfirmationViewModel.this._authorizeMandateLiveData.setValue(new net.one97.paytm.upi.transaction.mandate.utils.GU39Hcg(Bv3FS.SUCCESS, response, null, false, 12, null));
                } else {
                    MandateConfirmationViewModel.this.b1ka9(new net.one97.paytm.pluginupi.common.network.N1vNRFSd("FAILURE", mandateDefaultResponseModelPlugin.getRespMessage()));
                    MandateConfirmationViewModel.this._authorizeMandateLiveData.setValue(new net.one97.paytm.upi.transaction.mandate.utils.GU39Hcg(Bv3FS.ERROR, null, new Lx1jI.MY3jR(mandateDefaultResponseModelPlugin.getRespMessage()), false, 10, null));
                }
            }
        }

        @Override // Ho.AAnYcst.MY3jR
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            MandateConfirmationViewModel.this.b1ka9(n1vNRFSd);
            String str = n1vNRFSd != null ? n1vNRFSd.getmErrorCode() : null;
            if (str == null) {
                str = "";
            }
            if (Gyx10a.ydGaB1bU(str)) {
                MandateConfirmationViewModel.this._authorizeMandateLiveData.setValue(new net.one97.paytm.upi.transaction.mandate.utils.GU39Hcg(Bv3FS.ERROR, null, Lx1jI.JQAVH.eszJ2B0a, false, 10, null));
            } else {
                MandateConfirmationViewModel.this._authorizeMandateLiveData.setValue(new net.one97.paytm.upi.transaction.mandate.utils.GU39Hcg(Bv3FS.ERROR, null, Lx1jI.W7Cnq5.eszJ2B0a, false, 10, null));
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[Hj.XbU7b.values().length];
            try {
                iArr[Hj.XbU7b.RECURRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Hj.XbU7b.ASBA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Hj.XbU7b.ONE_TIME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        final /* synthetic */ Go.RFQ3AA8 $it;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(Go.RFQ3AA8 rfq3aa8, Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
            this.$it = rfq3aa8;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MandateConfirmationViewModel.this.new N1vNRFSd(this.$it, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                MandateConfirmationViewModel.this._selectedBankItemView = this.$it;
                AliKj1I bankAccountCallbackFlow = MandateConfirmationViewModel.this.getBankAccountCallbackFlow();
                Go.RFQ3AA8 rfq3aa8 = this.$it;
                this.label = 1;
                if (bankAccountCallbackFlow.emit(rfq3aa8, this) == coroutine_suspended) {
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
    public static final class RFQ3AA8 implements Ho.AAnYcst.MY3jR {
        public RFQ3AA8() {
        }

        @Override // Ho.AAnYcst.MY3jR
        public void eszJ2B0a(SFMiYa response) {
            Intrinsics.checkNotNullParameter(response, "response");
            if (response instanceof MandateDefaultResponseModelPlugin) {
                MandateDefaultResponseModelPlugin mandateDefaultResponseModelPlugin = (MandateDefaultResponseModelPlugin) response;
                if (!Intrinsics.areEqual(Hj.MY3jR.FAILURE.getType(), mandateDefaultResponseModelPlugin.getStatus())) {
                    MandateConfirmationViewModel.this._authorizeMandateLiveData.setValue(new net.one97.paytm.upi.transaction.mandate.utils.GU39Hcg(Bv3FS.SUCCESS, response, null, false, 12, null));
                } else {
                    MandateConfirmationViewModel.this.b1ka9(new net.one97.paytm.pluginupi.common.network.N1vNRFSd("FAILURE", mandateDefaultResponseModelPlugin.getRespMessage()));
                    MandateConfirmationViewModel.this._authorizeMandateLiveData.setValue(new net.one97.paytm.upi.transaction.mandate.utils.GU39Hcg(Bv3FS.ERROR, null, new Lx1jI.MY3jR(mandateDefaultResponseModelPlugin.getRespMessage()), false, 10, null));
                }
            }
        }

        @Override // Ho.AAnYcst.MY3jR
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            MandateConfirmationViewModel.this.b1ka9(n1vNRFSd);
            String str = n1vNRFSd != null ? n1vNRFSd.getmErrorCode() : null;
            if (str == null) {
                str = "";
            }
            if (Gyx10a.ydGaB1bU(str)) {
                MandateConfirmationViewModel.this._authorizeMandateLiveData.setValue(new net.one97.paytm.upi.transaction.mandate.utils.GU39Hcg(Bv3FS.ERROR, null, Lx1jI.JQAVH.eszJ2B0a, false, 10, null));
            } else {
                MandateConfirmationViewModel.this._authorizeMandateLiveData.setValue(new net.one97.paytm.upi.transaction.mandate.utils.GU39Hcg(Bv3FS.ERROR, null, Lx1jI.W7Cnq5.eszJ2B0a, false, 10, null));
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {
        final /* synthetic */ Lx1jI $error;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ Lx1jI $error;
            int label;
            final /* synthetic */ MandateConfirmationViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(MandateConfirmationViewModel mandateConfirmationViewModel, Lx1jI lx1jI, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = mandateConfirmationViewModel;
                this.$error = lx1jI;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, this.$error, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.xtQACAHT("onFetchMpinError(error) - Main block - authorizeMandateLiveData.value update");
                this.this$0._authorizeMandateLiveData.setValue(new net.one97.paytm.upi.transaction.mandate.utils.GU39Hcg(Bv3FS.ERROR, null, this.$error, false, 10, null));
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(Lx1jI lx1jI, Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
            this.$error = lx1jI;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MandateConfirmationViewModel.this.new W7Cnq5(this.$error, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                MNBnd mNBndELbhX59K = Q5YIo.eLbhX59K();
                MY3jR mY3jR = new MY3jR(MandateConfirmationViewModel.this, this.$error, null);
                this.label = 1;
                if (kotlinx.coroutines.HicDZW.dUI84(mNBndELbhX59K, mY3jR, this) == coroutine_suspended) {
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
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        final /* synthetic */ Go.AAnYcst $it;
        int label;
        final /* synthetic */ MandateConfirmationViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(Go.AAnYcst aAnYcst, MandateConfirmationViewModel mandateConfirmationViewModel, Continuation<? super XbU7b> continuation) {
            super(2, continuation);
            this.$it = aAnYcst;
            this.this$0 = mandateConfirmationViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new XbU7b(this.$it, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.$it.rjljd6i()) {
                    this.$it.q1ORKN(true);
                    this.this$0._selectedCheckBalanceBankAccountItem = this.$it;
                }
                AliKj1I checkBalanceAccountCallbackFlow = this.this$0.getCheckBalanceAccountCallbackFlow();
                Go.AAnYcst aAnYcst = this.$it;
                this.label = 1;
                if (checkBalanceAccountCallbackFlow.emit(aAnYcst, this) == coroutine_suspended) {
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
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MandateConfirmationViewModel(Application app2, net.one97.paytm.pluginupi.common.repository.GU39Hcg upiProfileRepository, Ho.AAnYcst upiMandateRepository, p148ep.AAnYcst upiRequestMoneyRepository, MandateMpinHelper mpinHelper) {
        super(app2);
        Intrinsics.checkNotNullParameter(app2, "app");
        Intrinsics.checkNotNullParameter(upiProfileRepository, "upiProfileRepository");
        Intrinsics.checkNotNullParameter(upiMandateRepository, "upiMandateRepository");
        Intrinsics.checkNotNullParameter(upiRequestMoneyRepository, "upiRequestMoneyRepository");
        Intrinsics.checkNotNullParameter(mpinHelper, "mpinHelper");
        this.app = app2;
        this.upiProfileRepository = upiProfileRepository;
        this.upiMandateRepository = upiMandateRepository;
        this.upiRequestMoneyRepository = upiRequestMoneyRepository;
        this.mpinHelper = mpinHelper;
        this._bankList = new AfGFIA();
        this._validateVPAResponse = new AfGFIA();
        this._txnId = "";
        this.vpa = "";
        this._authorizeMandateLiveData = new AfGFIA();
        this._balanceMapper = new HashMap();
        this._selectedBankItemView = new Go.MY3jR(null, null, null, 7, null);
        this.deviceLinkErrorCode = "1006";
        AfGFIA afGFIA = new AfGFIA();
        this._openSetMpinScreen = afGFIA;
        this.openSetMpinScreen = afGFIA;
        this.selectedBank = new AfGFIA();
        this.primaryBank = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.upi.transaction.mandate.confirmation.viewmodel.RFQ3AA8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MandateConfirmationViewModel.roOlr(this.njNibPNp);
            }
        });
        this.bankAccountCallbackFlow = RNKsLmd.aXYSYCVY(0, 0, null, 7, null);
        this.checkBalanceAccountCallbackFlow = RNKsLmd.aXYSYCVY(0, 0, null, 7, null);
        mpinHelper.mTWLV(this);
    }

    public static final boolean dQccS3(Hj.XbU7b xbU7b, UpiSinglePspBankAccount bank) {
        Intrinsics.checkNotNullParameter(bank, "bank");
        UpiBankPspDetail pspLinkedAccount = bank.getPspLinkedAccount();
        ArrayList<String> bankAccountFeatureList = pspLinkedAccount != null ? pspLinkedAccount.getBankAccountFeatureList() : null;
        int i10 = xbU7b == null ? -1 : MY3jR.eszJ2B0a[xbU7b.ordinal()];
        if (i10 == -1) {
            return true;
        }
        if (i10 == 1) {
            return bankAccountFeatureList != null && bankAccountFeatureList.contains("SUBSCRIPTION");
        }
        if (i10 != 2) {
            if (i10 == 3) {
                return bankAccountFeatureList != null && bankAccountFeatureList.contains("OTM");
            }
            throw new NoWhenBranchMatchedException();
        }
        UpiBankPspDetail pspLinkedAccount2 = bank.getPspLinkedAccount();
        if (pspLinkedAccount2 != null) {
            return Intrinsics.areEqual(pspLinkedAccount2.isAsbaEnabled(), Boolean.TRUE);
        }
        return false;
    }

    public static final void eeGvX4e(MandateConfirmationViewModel mandateConfirmationViewModel) {
        mandateConfirmationViewModel._bankList.setValue(Ho.MY3jR.C0074MY3jR.eLbhX59K(Ho.MY3jR.ivfTYNl, new net.one97.paytm.pluginupi.common.network.N1vNRFSd(), false, 2, null));
    }

    public static final Unit jcL6PiUV(MandateConfirmationViewModel mandateConfirmationViewModel, Function1 function1, String str, GMtmhHQ it2) {
        String vpa;
        ArrayList arrayList;
        Go.AAnYcst aAnYcstDUI84;
        UpiProfileDetail upiProfileDetail;
        UpiProfileDetail upiProfileDetail2;
        Intrinsics.checkNotNullParameter(it2, "it");
        if (it2 instanceof GMtmhHQ.MY3jR) {
            mandateConfirmationViewModel.xtQACAHT("UpiPluginSdkInteractor.getUpiProfile - fail()");
            zqwV0(mandateConfirmationViewModel);
            return Unit.INSTANCE;
        }
        if (it2 instanceof GMtmhHQ.AAnYcst) {
            mandateConfirmationViewModel.xtQACAHT("UpiPluginSdkInteractor.getUpiProfile - success()");
            UpiMultiPspProfileResponse upiMultiPspProfileResponse = (UpiMultiPspProfileResponse) ((GMtmhHQ.AAnYcst) it2).eLbhX59K();
            mandateConfirmationViewModel.upiMultiPspProfileResponse = upiMultiPspProfileResponse;
            UpiRespDetails upiRespDetails = upiMultiPspProfileResponse.getUpiRespDetails();
            List<UpiSinglePspBankAccount> bankAccountList = (upiRespDetails == null || (upiProfileDetail2 = upiRespDetails.getUpiProfileDetail()) == null) ? null : upiProfileDetail2.getBankAccountList();
            mandateConfirmationViewModel.unfilterBankList = bankAccountList;
            if (mandateConfirmationViewModel.sendGTMBankList) {
                mandateConfirmationViewModel.pOWyalWZ(bankAccountList);
                mandateConfirmationViewModel.sendGTMBankList = false;
            }
            UpiRespDetails upiRespDetails2 = upiMultiPspProfileResponse.getUpiRespDetails();
            UpiSinglePspBankAccount primaryInstrument = (upiRespDetails2 == null || (upiProfileDetail = upiRespDetails2.getUpiProfileDetail()) == null) ? null : upiProfileDetail.getPrimaryInstrument();
            if (primaryInstrument == null) {
                mandateConfirmationViewModel.xtQACAHT("getBankList - primaryBank == null");
                zqwV0(mandateConfirmationViewModel);
                return Unit.INSTANCE;
            }
            mandateConfirmationViewModel._primaryBank = primaryInstrument;
            UpiBankPspDetail pspLinkedAccount = primaryInstrument.getPspLinkedAccount();
            if (pspLinkedAccount == null || (vpa = pspLinkedAccount.getVpa()) == null) {
                vpa = "";
            }
            mandateConfirmationViewModel.vpa = vpa;
            if (bankAccountList != null) {
                arrayList = new ArrayList();
                for (Object obj : bankAccountList) {
                    UpiSinglePspBankAccount upiSinglePspBankAccount = (UpiSinglePspBankAccount) obj;
                    boolean zBooleanValue = ((Boolean) function1.invoke(upiSinglePspBankAccount)).booleanValue();
                    if (str != null && !StringsKt.isBlank(str)) {
                        zBooleanValue = Intrinsics.areEqual(upiSinglePspBankAccount.getDerivedAccRefId(), str) && (((Boolean) function1.invoke(upiSinglePspBankAccount)).booleanValue() || mandateConfirmationViewModel.isFromH5);
                    }
                    if (zBooleanValue) {
                        arrayList.add(obj);
                    }
                }
            } else {
                arrayList = null;
            }
            if (arrayList == null || arrayList.isEmpty()) {
                mandateConfirmationViewModel.xtQACAHT("getBankList - defaultBankList.isNullOrEmpty");
                mandateConfirmationViewModel._defaultBank = null;
                mandateConfirmationViewModel._selectedBankItemView = new Go.MY3jR(null, null, null, 7, null);
            } else {
                mandateConfirmationViewModel.xtQACAHT("getBankList - defaultBank - " + arrayList.get(0));
                UpiSinglePspBankAccount upiSinglePspBankAccount2 = (UpiSinglePspBankAccount) arrayList.get(0);
                mandateConfirmationViewModel._defaultBank = upiSinglePspBankAccount2;
                if (upiSinglePspBankAccount2 != null) {
                    Application application = mandateConfirmationViewModel.app;
                    String derivedAccRefId = upiSinglePspBankAccount2 != null ? upiSinglePspBankAccount2.getDerivedAccRefId() : null;
                    UpiSinglePspBankAccount upiSinglePspBankAccount3 = mandateConfirmationViewModel._primaryBank;
                    if (upiSinglePspBankAccount3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("_primaryBank");
                        upiSinglePspBankAccount3 = null;
                    }
                    aAnYcstDUI84 = net.one97.paytm.upi.common.util.W7Cnq5.dUI84(upiSinglePspBankAccount2, application, StringsKt.equals(derivedAccRefId, upiSinglePspBankAccount3.getDerivedAccRefId(), true));
                } else {
                    aAnYcstDUI84 = null;
                }
                mandateConfirmationViewModel._selectedBankItemView = aAnYcstDUI84;
            }
            mandateConfirmationViewModel.xtQACAHT("getBankList - bankList -> " + arrayList);
            mandateConfirmationViewModel._bankList.setValue(Ho.MY3jR.C0074MY3jR.dUI84(Ho.MY3jR.ivfTYNl, arrayList, false, 2, null));
        }
        return Unit.INSTANCE;
    }

    public static final void lfkSI(MandateConfirmationViewModel mandateConfirmationViewModel, Go.RFQ3AA8 rfq3aa8, CompoundButton buttonView, boolean z10) {
        Intrinsics.checkNotNullParameter(buttonView, "buttonView");
        if (buttonView.isPressed()) {
            mandateConfirmationViewModel.ywA25jds(rfq3aa8, !z10);
            if (z10) {
                return;
            }
            buttonView.setChecked(true);
        }
    }

    public static final UpiSinglePspBankAccount roOlr(MandateConfirmationViewModel mandateConfirmationViewModel) {
        UpiSinglePspBankAccount upiSinglePspBankAccount = mandateConfirmationViewModel._primaryBank;
        if (upiSinglePspBankAccount == null) {
            return null;
        }
        if (upiSinglePspBankAccount != null) {
            return upiSinglePspBankAccount;
        }
        Intrinsics.throwUninitializedPropertyAccessException("_primaryBank");
        return null;
    }

    public static final Unit uGNMI(MandateConfirmationViewModel mandateConfirmationViewModel, Fragment fragment, net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR, int i10, GMtmhHQ it2) {
        String vpa;
        UpiProfileDetail upiProfileDetail;
        UpiProfileDetail upiProfileDetail2;
        Intrinsics.checkNotNullParameter(it2, "it");
        if (it2 instanceof GMtmhHQ.MY3jR) {
            eeGvX4e(mandateConfirmationViewModel);
            return Unit.INSTANCE;
        }
        if (it2 instanceof GMtmhHQ.AAnYcst) {
            UpiMultiPspProfileResponse upiMultiPspProfileResponse = (UpiMultiPspProfileResponse) ((GMtmhHQ.AAnYcst) it2).eLbhX59K();
            mandateConfirmationViewModel.upiMultiPspProfileResponse = upiMultiPspProfileResponse;
            UpiRespDetails upiRespDetails = upiMultiPspProfileResponse.getUpiRespDetails();
            UpiSinglePspBankAccount primaryInstrument = null;
            mandateConfirmationViewModel.unfilterBankList = (upiRespDetails == null || (upiProfileDetail2 = upiRespDetails.getUpiProfileDetail()) == null) ? null : upiProfileDetail2.getBankAccountList();
            UpiRespDetails upiRespDetails2 = upiMultiPspProfileResponse.getUpiRespDetails();
            if (upiRespDetails2 != null && (upiProfileDetail = upiRespDetails2.getUpiProfileDetail()) != null) {
                primaryInstrument = upiProfileDetail.getPrimaryInstrument();
            }
            if (primaryInstrument == null) {
                eeGvX4e(mandateConfirmationViewModel);
                return Unit.INSTANCE;
            }
            mandateConfirmationViewModel._primaryBank = primaryInstrument;
            UpiBankPspDetail pspLinkedAccount = primaryInstrument.getPspLinkedAccount();
            if (pspLinkedAccount == null || (vpa = pspLinkedAccount.getVpa()) == null) {
                vpa = "";
            }
            mandateConfirmationViewModel.vpa = vpa;
            if (vpa.length() != 0) {
                SingleBankLinkingActivity.Companion.q1ORKN(SingleBankLinkingActivity.INSTANCE, fragment, c1889MY3jR, mandateConfirmationViewModel.vpa, i10, null, 16, null);
            }
        }
        return Unit.INSTANCE;
    }

    public static final void zqwV0(MandateConfirmationViewModel mandateConfirmationViewModel) {
        mandateConfirmationViewModel.xtQACAHT("getProfileWithBankFilter - fail()");
        if (mandateConfirmationViewModel.sendGTMBankList) {
            mandateConfirmationViewModel.sendGTMBankList = false;
        }
        mandateConfirmationViewModel._bankList.setValue(Ho.MY3jR.C0074MY3jR.eLbhX59K(Ho.MY3jR.ivfTYNl, new net.one97.paytm.pluginupi.common.network.N1vNRFSd(), false, 2, null));
    }

    public final UpiSinglePspBankAccount aJzbOa5L(List supportedBanks, String type, boolean isIPOTxn, String amount, String accRefId) {
        String str;
        boolean z10;
        String str2;
        String str3;
        String strLJEvO;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(amount, "amount");
        UpiSinglePspBankAccount upiSinglePspBankAccount = get_defaultBank();
        Object obj = null;
        if (upiSinglePspBankAccount != null) {
            str = type;
            z10 = isIPOTxn;
            str2 = amount;
            str3 = accRefId;
            strLJEvO = lJEvO(upiSinglePspBankAccount, str, z10, str2, str3);
        } else {
            str = type;
            z10 = isIPOTxn;
            str2 = amount;
            str3 = accRefId;
            strLJEvO = null;
        }
        if (strLJEvO == null || StringsKt.isBlank(strLJEvO)) {
            return get_defaultBank();
        }
        if (supportedBanks == null) {
            return null;
        }
        for (Object obj2 : supportedBanks) {
            String strLJEvO2 = lJEvO((UpiSinglePspBankAccount) obj2, str, z10, str2, str3);
            if (strLJEvO2 == null || StringsKt.isBlank(strLJEvO2)) {
                obj = obj2;
                break;
            }
        }
        return (UpiSinglePspBankAccount) obj;
    }

    public final Bo.AAnYcst aaT6EaG() {
        Bo.AAnYcst aAnYcst = this.confirmationUiModel;
        if (aAnYcst != null) {
            return aAnYcst;
        }
        Intrinsics.throwUninitializedPropertyAccessException("confirmationUiModel");
        return null;
    }

    /* JADX INFO: renamed from: ahxwvx7, reason: from getter */
    public final Go.RFQ3AA8 get_selectedBankItemView() {
        return this._selectedBankItemView;
    }

    public final void b1ka9(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        this.authorizeError = n1vNRFSd;
    }

    public final void bbHLTg0(String mpin, String txnId) {
        Intrinsics.checkNotNullParameter(mpin, "mpin");
        Hj.LNd998w lNd998w = null;
        if (this.isRecurring) {
            Hj.LNd998w lNd998w2 = this.mandateSource;
            if (lNd998w2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mandateSource");
                lNd998w2 = null;
            }
            if (lNd998w2 == Hj.LNd998w.INTENT) {
                Bo.AAnYcst aAnYcst = this.confirmationUiModel;
                if (aAnYcst == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("confirmationUiModel");
                    aAnYcst = null;
                }
                if (!aAnYcst.isIPOTxn()) {
                    mO2eijT(mpin, nTsRtF9());
                    return;
                }
            }
        }
        Hj.LNd998w lNd998w3 = this.mandateSource;
        if (lNd998w3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateSource");
        } else {
            lNd998w = lNd998w3;
        }
        if (lNd998w == Hj.LNd998w.INTENT) {
            znIff(mpin, nTsRtF9());
        } else {
            p5ixf7A(mpin);
        }
    }

    @Override // net.one97.paytm.upi.transaction.mandate.utils.MandateMpinHelper.MY3jR
    public void bzHsCEa(String mpin, String txnId) {
        Intrinsics.checkNotNullParameter(mpin, "mpin");
        Bo.AAnYcst aAnYcst = this.confirmationUiModel;
        if (aAnYcst == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationUiModel");
            aAnYcst = null;
        }
        aAnYcst.setNpciTrustValue(net.one97.paytm.pluginupi.common.network.XbU7b.eszJ2B0a.qLLw0g(this.app.getApplicationContext()));
        bbHLTg0(mpin, txnId);
        e6rmnLZn();
    }

    public final void c8t6q() {
        EY5bX.eszJ2B0a.eszJ2B0a(this.app.getApplicationContext(), "", "UMN_copy_clicked", "/Automatic_Payment_create_post-transaction", "", "", "");
    }

    public final CreateMandateUiModelPlugin cS1hSU() {
        Bo.AAnYcst aAnYcst;
        UpiBankPspDetail pspLinkedAccount;
        UpiBankPspDetail pspLinkedAccount2;
        UpiSinglePspBankAccount upiSinglePspBankAccount = get_defaultBank();
        Bo.AAnYcst aAnYcst2 = this.confirmationUiModel;
        Bo.AAnYcst aAnYcst3 = null;
        if (aAnYcst2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationUiModel");
            aAnYcst2 = null;
        }
        String amount = aAnYcst2.getAmount();
        Bo.AAnYcst aAnYcst4 = this.confirmationUiModel;
        if (aAnYcst4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationUiModel");
            aAnYcst4 = null;
        }
        String payeeVpa = aAnYcst4.getPayeeVpa();
        Bo.AAnYcst aAnYcst5 = this.confirmationUiModel;
        if (aAnYcst5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationUiModel");
            aAnYcst5 = null;
        }
        String payeeName = aAnYcst5.getPayeeName();
        Bo.AAnYcst aAnYcst6 = this.confirmationUiModel;
        if (aAnYcst6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationUiModel");
            aAnYcst6 = null;
        }
        String comment = aAnYcst6.getComment();
        Bo.AAnYcst aAnYcst7 = this.confirmationUiModel;
        if (aAnYcst7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationUiModel");
            aAnYcst7 = null;
        }
        String mcc = aAnYcst7.getMcc();
        String vpa = (upiSinglePspBankAccount == null || (pspLinkedAccount2 = upiSinglePspBankAccount.getPspLinkedAccount()) == null) ? null : pspLinkedAccount2.getVpa();
        String ifsc = upiSinglePspBankAccount != null ? upiSinglePspBankAccount.getIfsc() : null;
        String bank = upiSinglePspBankAccount != null ? upiSinglePspBankAccount.getBank() : null;
        ArrayList<UpiCredsAllowed> upiCredsAllowed = (upiSinglePspBankAccount == null || (pspLinkedAccount = upiSinglePspBankAccount.getPspLinkedAccount()) == null) ? null : pspLinkedAccount.getUpiCredsAllowed();
        Bo.AAnYcst aAnYcst8 = this.confirmationUiModel;
        if (aAnYcst8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationUiModel");
            aAnYcst8 = null;
        }
        String startDate = aAnYcst8.getStartDate();
        Bo.AAnYcst aAnYcst9 = this.confirmationUiModel;
        if (aAnYcst9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationUiModel");
            aAnYcst9 = null;
        }
        String endDate = aAnYcst9.getEndDate();
        Bo.AAnYcst aAnYcst10 = this.confirmationUiModel;
        if (aAnYcst10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationUiModel");
            aAnYcst10 = null;
        }
        String umn = aAnYcst10.getUmn();
        Bo.AAnYcst aAnYcst11 = this.confirmationUiModel;
        if (aAnYcst11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationUiModel");
            aAnYcst11 = null;
        }
        String transactionRefId = aAnYcst11.getTransactionRefId();
        String derivedAccRefId = upiSinglePspBankAccount != null ? upiSinglePspBankAccount.getDerivedAccRefId() : null;
        Bo.AAnYcst aAnYcst12 = this.confirmationUiModel;
        if (aAnYcst12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationUiModel");
            aAnYcst12 = null;
        }
        List<String> operationsAllowed = aAnYcst12.getOperationsAllowed();
        Bo.AAnYcst aAnYcst13 = this.confirmationUiModel;
        if (aAnYcst13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationUiModel");
            aAnYcst = null;
        } else {
            aAnYcst = aAnYcst13;
        }
        Bo.AAnYcst aAnYcst14 = this.confirmationUiModel;
        if (aAnYcst14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationUiModel");
        } else {
            aAnYcst3 = aAnYcst14;
        }
        return new CreateMandateUiModelPlugin(amount, payeeVpa, payeeName, comment, mcc, null, SDKConstants.P2M, vpa, ifsc, bank, "", upiCredsAllowed, startDate, endDate, umn, transactionRefId, "", "", derivedAccRefId, null, null, operationsAllowed, aAnYcst, null, null, aAnYcst3.getNpciTrustValue(), 25165824, null);
    }

    public final void cSLNcU() {
        EY5bX.eszJ2B0a.eszJ2B0a(this.app.getApplicationContext(), "", "Proceed_to_add_another_bank", "/Automatic_Payment_create_cashier_screen", "", "", "");
    }

    public final void e6rmnLZn() {
        UpiBankPspDetail pspLinkedAccount;
        Bo.AAnYcst aAnYcst = this.confirmationUiModel;
        Bo.AAnYcst aAnYcst2 = null;
        if (aAnYcst == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationUiModel");
            aAnYcst = null;
        }
        ZTkvew3.osx7Pl0E(aAnYcst.getTransactionalAmount());
        Bo.AAnYcst aAnYcst3 = this.confirmationUiModel;
        if (aAnYcst3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationUiModel");
            aAnYcst3 = null;
        }
        aAnYcst3.getPayeeVpa();
        Bo.AAnYcst aAnYcst4 = this.confirmationUiModel;
        if (aAnYcst4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationUiModel");
            aAnYcst4 = null;
        }
        String payerVpa = aAnYcst4.getPayerVpa();
        if (payerVpa == null || StringsKt.isBlank(payerVpa)) {
            UpiSinglePspBankAccount upiSinglePspBankAccount = get_defaultBank();
            if (upiSinglePspBankAccount == null || (pspLinkedAccount = upiSinglePspBankAccount.getPspLinkedAccount()) == null) {
                return;
            }
            pspLinkedAccount.getVpa();
            return;
        }
        Bo.AAnYcst aAnYcst5 = this.confirmationUiModel;
        if (aAnYcst5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationUiModel");
        } else {
            aAnYcst2 = aAnYcst5;
        }
        aAnYcst2.getPayerVpa();
    }

    public final UpiSinglePspBankAccount eGN7m5() {
        return (UpiSinglePspBankAccount) this.primaryBank.getValue();
    }

    public final void ewis9(UpiSinglePspBankAccount bankAccount) {
        this._defaultBank = bankAccount;
    }

    /* JADX INFO: renamed from: fxjjp3L, reason: from getter */
    public final net.one97.paytm.pluginupi.common.network.N1vNRFSd getAuthorizeError() {
        return this.authorizeError;
    }

    public final Hj.LNd998w gUh8W() {
        Hj.LNd998w lNd998w = this.mandateSource;
        if (lNd998w != null) {
            return lNd998w;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mandateSource");
        return null;
    }

    public final void hLnhOuCL() {
        EY5bX.eszJ2B0a.eszJ2B0a(this.app.getApplicationContext(), "", "Close_post_transaction_clicked", "/Automatic_Payment_create_post-transaction", "", "", "");
    }

    /* JADX INFO: renamed from: hOufK, reason: from getter */
    public final UpiSinglePspBankAccount get_defaultBank() {
        return this._defaultBank;
    }

    public final boolean j7Fl83() {
        return this.confirmationUiModel != null;
    }

    public final void jG8vLKI(Bo.AAnYcst confirmationUiModel, UpiSinglePspBankAccount defaultBank, Hj.LNd998w source) {
        Intrinsics.checkNotNullParameter(confirmationUiModel, "confirmationUiModel");
        Intrinsics.checkNotNullParameter(defaultBank, "defaultBank");
        Intrinsics.checkNotNullParameter(source, "source");
        xtQACAHT("onH5ConfirmClick()");
        if (!t6NhO2(confirmationUiModel)) {
            xtQACAHT("checkIfPayerVpaPresent(confirmationUiModel).not() return");
            return;
        }
        this._defaultBank = defaultBank;
        this.isRecurring = Intrinsics.areEqual(U080F.eszJ2B0a.rjljd6i(confirmationUiModel.getType()), PostPaymentConstants.MANDATE_TYPE_RM);
        this.confirmationUiModel = confirmationUiModel;
        this.mandateSource = source;
        kHUok5hr(confirmationUiModel);
    }

    public final void kD6QDVn() {
        EY5bX.eszJ2B0a.eszJ2B0a(this.app.getApplicationContext(), "", "Need_help_clicked", "/Automatic_Payment_create_post-transaction", "", "", "");
    }

    public final void kHUok5hr(Bo.AAnYcst confirmationUiModel) {
        String strValueOf;
        String transactionRefId;
        String transactionId;
        String payerVpa;
        xtQACAHT("fetchMpin(confirmationUiModel)");
        UpiSinglePspBankAccount upiSinglePspBankAccount = get_defaultBank();
        if (upiSinglePspBankAccount == null) {
            return;
        }
        String strOsx7Pl0E = ZTkvew3.osx7Pl0E(confirmationUiModel.getTransactionalAmount());
        String payeeVpa = confirmationUiModel.getPayeeVpa();
        String str = payeeVpa == null ? "" : payeeVpa;
        if (this.isFromH5 || !((payerVpa = confirmationUiModel.getPayerVpa()) == null || StringsKt.isBlank(payerVpa))) {
            strValueOf = String.valueOf(confirmationUiModel.getPayerVpa());
        } else {
            UpiBankPspDetail pspLinkedAccount = upiSinglePspBankAccount.getPspLinkedAccount();
            strValueOf = pspLinkedAccount != null ? pspLinkedAccount.getVpa() : null;
        }
        String payeeName = confirmationUiModel.getPayeeName();
        if (payeeName == null) {
            payeeName = "";
        }
        String comment = confirmationUiModel.getComment();
        Hj.LNd998w lNd998w = this.mandateSource;
        if (lNd998w == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateSource");
            lNd998w = null;
        }
        Hj.LNd998w lNd998w2 = Hj.LNd998w.INTENT;
        if (lNd998w != lNd998w2 ? (transactionRefId = confirmationUiModel.getTransactionRefId()) == null : !((transactionId = confirmationUiModel.getTransactionId()) == null || StringsKt.isBlank(transactionId) ? (transactionRefId = ZTkvew3.fIz14cTt()) != null : (transactionRefId = confirmationUiModel.getTransactionId()) != null)) {
            transactionRefId = "";
        }
        this._txnId = transactionRefId;
        String mcc = confirmationUiModel.getMcc();
        String str2 = mcc != null ? mcc : "";
        String refUrl = confirmationUiModel.getRefUrl();
        if (refUrl == null) {
            refUrl = "https://paytm.com";
        }
        String str3 = refUrl;
        UpiBankPspDetail pspLinkedAccount2 = upiSinglePspBankAccount.getPspLinkedAccount();
        ArrayList<UpiCredsAllowed> upiCredsAllowed = pspLinkedAccount2 != null ? pspLinkedAccount2.getUpiCredsAllowed() : null;
        String bank = upiSinglePspBankAccount.getBank();
        String str4 = str2;
        Intrinsics.checkNotNull(strOsx7Pl0E);
        Intrinsics.checkNotNull(strValueOf);
        String maskedAccountNumber = upiSinglePspBankAccount.getMaskedAccountNumber();
        String str5 = this._txnId;
        Hj.LNd998w lNd998w3 = this.mandateSource;
        if (lNd998w3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateSource");
            lNd998w3 = null;
        }
        this.mpinHelper.uYRSwDm(new net.one97.paytm.upi.transaction.mandate.utils.MY3jR(strOsx7Pl0E, str, strValueOf, payeeName, comment, maskedAccountNumber, str5, str4, "", str3, upiCredsAllowed, bank, upiSinglePspBankAccount, "Create", lNd998w3 != lNd998w2));
    }

    /* JADX INFO: renamed from: kYt7w, reason: from getter */
    public final ZKBAd getOpenSetMpinScreen() {
        return this.openSetMpinScreen;
    }

    public final void kwniG(final net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR provider, final Fragment context, final int addBankRequestCode) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(context, "context");
        this._bankList.setValue(Ho.MY3jR.C0074MY3jR.ivfTYNl(Ho.MY3jR.ivfTYNl, false, 1, null));
        net.one97.paytm.pluginupi.GU39Hcg gU39Hcg = net.one97.paytm.pluginupi.GU39Hcg.eszJ2B0a;
        FragmentActivity fragmentActivityRequireActivity = context.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        gU39Hcg.sMxPLer(fragmentActivityRequireActivity, ygu2r(), new Function1() { // from class: net.one97.paytm.upi.transaction.mandate.confirmation.viewmodel.MY3jR
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MandateConfirmationViewModel.uGNMI(this.njNibPNp, context, provider, addBankRequestCode, (GMtmhHQ) obj);
            }
        });
    }

    public final void l7N8t(boolean z10) {
        this.sendGTMBankList = z10;
    }

    /* JADX INFO: renamed from: lAA5v0F, reason: from getter */
    public final HashMap get_balanceMapper() {
        return this._balanceMapper;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x006a  */
    /* JADX WARN: Code duplicated, block: B:33:0x0072 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x0074 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0076  */
    /* JADX WARN: Code duplicated, block: B:38:0x0080  */
    public final String lJEvO(UpiSinglePspBankAccount defaultBank, String type, boolean isIPOTxn, String amount, String accRefId) {
        String derivedAccRefId;
        if (accRefId != null && !StringsKt.isBlank(accRefId) && (derivedAccRefId = defaultBank.getDerivedAccRefId()) != null && !StringsKt.isBlank(derivedAccRefId) && accRefId != null && StringsKt.equals(accRefId, defaultBank.getDerivedAccRefId(), true)) {
            return null;
        }
        if (!StringsKt.equals(type, "ONETIME", true)) {
            StringsKt.equals(type, "OTM", true);
        }
        UpiGTMLoader.pv6OM().hob1ko();
        boolean zCsdTuPIG = UpiGTMLoader.pv6OM().csdTuPIG();
        UpiBankPspDetail pspLinkedAccount = defaultBank.getPspLinkedAccount();
        ArrayList<String> bankAccountFeatureList = pspLinkedAccount != null ? pspLinkedAccount.getBankAccountFeatureList() : null;
        if (StringsKt.equals(type, "ASBA", true)) {
            UpiBankPspDetail pspLinkedAccount2 = defaultBank.getPspLinkedAccount();
            if (!(pspLinkedAccount2 != null ? Intrinsics.areEqual(pspLinkedAccount2.isAsbaEnabled(), Boolean.TRUE) : false)) {
                if (bankAccountFeatureList != null) {
                    if (!isIPOTxn) {
                        return this.app.getString(net.one97.paytm.upi.Gyx10a.not_supported_for_scheduled_payments);
                    }
                    if (zCsdTuPIG) {
                        return this.app.getString(net.one97.paytm.upi.Gyx10a.not_supported_for_ipo_payments);
                    }
                } else {
                    if (!isIPOTxn) {
                        return this.app.getString(net.one97.paytm.upi.Gyx10a.not_supported_for_scheduled_payments);
                    }
                    if (zCsdTuPIG) {
                        return this.app.getString(net.one97.paytm.upi.Gyx10a.not_supported_for_ipo_payments);
                    }
                }
            }
        } else if (bankAccountFeatureList != null || !bankAccountFeatureList.contains(type)) {
            if (!isIPOTxn) {
                return this.app.getString(net.one97.paytm.upi.Gyx10a.not_supported_for_scheduled_payments);
            }
            if (zCsdTuPIG) {
                return this.app.getString(net.one97.paytm.upi.Gyx10a.not_supported_for_ipo_payments);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: lLajV96G, reason: from getter */
    public final AliKj1I getBankAccountCallbackFlow() {
        return this.bankAccountCallbackFlow;
    }

    public final ZKBAd lRish() {
        return this._bankList;
    }

    public final UpiSinglePspBankAccount m8rcW6(String type, boolean isIPOTxn, String amount, String accRefId) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(amount, "amount");
        UpiSinglePspBankAccount upiSinglePspBankAccount = get_defaultBank();
        String strLJEvO = upiSinglePspBankAccount != null ? lJEvO(upiSinglePspBankAccount, type, isIPOTxn, amount, accRefId) : null;
        if (strLJEvO == null || StringsKt.isBlank(strLJEvO)) {
            return get_defaultBank();
        }
        return null;
    }

    public final void m9CVKvQy() {
        EY5bX.eszJ2B0a.eszJ2B0a(this.app.getApplicationContext(), "", "RRN_copy_clicked", "/Automatic_Payment_create_post-transaction", "", "", "");
    }

    public final void mO2eijT(String mpin, String initiationMode) {
        String payerVpa;
        Bo.AAnYcst aAnYcst;
        Intrinsics.checkNotNullParameter(mpin, "mpin");
        Intrinsics.checkNotNullParameter(initiationMode, "initiationMode");
        this._authorizeMandateLiveData.setValue(new net.one97.paytm.upi.transaction.mandate.utils.GU39Hcg(Bv3FS.LOADING, null, null, false, 14, null));
        UpiSinglePspBankAccount upiSinglePspBankAccount = get_defaultBank();
        Intrinsics.checkNotNull(upiSinglePspBankAccount);
        if (this.isFromH5) {
            Bo.AAnYcst aAnYcst2 = this.confirmationUiModel;
            if (aAnYcst2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("confirmationUiModel");
                aAnYcst2 = null;
            }
            payerVpa = aAnYcst2.getPayerVpa();
        } else {
            payerVpa = this.vpa;
        }
        String str = this._txnId;
        String strC1pvtY = ZTkvew3.c1pvtY(this.app.getApplicationContext());
        Intrinsics.checkNotNullExpressionValue(strC1pvtY, "getDeviceId(...)");
        if (payerVpa == null) {
            payerVpa = "";
        }
        String ifsc = upiSinglePspBankAccount.getIfsc();
        Intrinsics.checkNotNull(ifsc);
        Bo.AAnYcst aAnYcst3 = this.confirmationUiModel;
        if (aAnYcst3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationUiModel");
            aAnYcst3 = null;
        }
        String payeeVpa = aAnYcst3.getPayeeVpa();
        Intrinsics.checkNotNull(payeeVpa);
        Bo.AAnYcst aAnYcst4 = this.confirmationUiModel;
        if (aAnYcst4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationUiModel");
            aAnYcst4 = null;
        }
        String payeeName = aAnYcst4.getPayeeName();
        Bo.AAnYcst aAnYcst5 = this.confirmationUiModel;
        if (aAnYcst5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationUiModel");
            aAnYcst5 = null;
        }
        String mcc = aAnYcst5.getMcc();
        if (mcc == null) {
            mcc = "";
        }
        Bo.AAnYcst aAnYcst6 = this.confirmationUiModel;
        if (aAnYcst6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationUiModel");
            aAnYcst6 = null;
        }
        String strOsx7Pl0E = ZTkvew3.osx7Pl0E(aAnYcst6.getAmount());
        Intrinsics.checkNotNullExpressionValue(strOsx7Pl0E, "convertToTwoPlaces(...)");
        Bo.AAnYcst aAnYcst7 = this.confirmationUiModel;
        if (aAnYcst7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationUiModel");
            aAnYcst7 = null;
        }
        String startDate = aAnYcst7.getStartDate();
        Intrinsics.checkNotNull(startDate);
        Bo.AAnYcst aAnYcst8 = this.confirmationUiModel;
        if (aAnYcst8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationUiModel");
            aAnYcst8 = null;
        }
        String endDate = aAnYcst8.getEndDate();
        Intrinsics.checkNotNull(endDate);
        Bo.AAnYcst aAnYcst9 = this.confirmationUiModel;
        if (aAnYcst9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationUiModel");
            aAnYcst9 = null;
        }
        String comment = aAnYcst9.getComment();
        Bo.AAnYcst aAnYcst10 = this.confirmationUiModel;
        if (aAnYcst10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationUiModel");
            aAnYcst10 = null;
        }
        String amountRule = aAnYcst10.getAmountRule();
        String str2 = amountRule == null ? "" : amountRule;
        Bo.AAnYcst aAnYcst11 = this.confirmationUiModel;
        if (aAnYcst11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationUiModel");
            aAnYcst11 = null;
        }
        String recurrencePattern = aAnYcst11.getRecurrencePattern();
        String str3 = recurrencePattern == null ? "" : recurrencePattern;
        Bo.AAnYcst aAnYcst12 = this.confirmationUiModel;
        if (aAnYcst12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationUiModel");
            aAnYcst12 = null;
        }
        String recurrenceRule = aAnYcst12.getRecurrenceRule();
        String str4 = recurrenceRule == null ? "" : recurrenceRule;
        Bo.AAnYcst aAnYcst13 = this.confirmationUiModel;
        if (aAnYcst13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationUiModel");
            aAnYcst13 = null;
        }
        String recurrenceType = aAnYcst13.getRecurrenceType();
        if (recurrenceType == null) {
            recurrenceType = "";
        }
        String derivedAccRefId = upiSinglePspBankAccount.getDerivedAccRefId();
        Intrinsics.checkNotNull(derivedAccRefId);
        String str5 = recurrenceType;
        Bo.AAnYcst aAnYcst14 = this.confirmationUiModel;
        if (aAnYcst14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationUiModel");
            aAnYcst14 = null;
        }
        String purpose = aAnYcst14.getPurpose();
        String str6 = purpose == null ? "" : purpose;
        Bo.AAnYcst aAnYcst15 = this.confirmationUiModel;
        if (aAnYcst15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationUiModel");
            aAnYcst15 = null;
        }
        String transactionRefId = aAnYcst15.getTransactionRefId();
        String str7 = transactionRefId != null ? transactionRefId : "";
        Bo.AAnYcst aAnYcst16 = this.confirmationUiModel;
        if (aAnYcst16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationUiModel");
            aAnYcst16 = null;
        }
        Bo.MY3jR extraIntentParams = aAnYcst16.getExtraIntentParams();
        String qrExpire = extraIntentParams != null ? extraIntentParams.getQrExpire() : null;
        Bo.AAnYcst aAnYcst17 = this.confirmationUiModel;
        if (aAnYcst17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationUiModel");
            aAnYcst17 = null;
        }
        Bo.MY3jR extraIntentParams2 = aAnYcst17.getExtraIntentParams();
        String qrTs = extraIntentParams2 != null ? extraIntentParams2.getQrTs() : null;
        Bo.AAnYcst aAnYcst18 = this.confirmationUiModel;
        if (aAnYcst18 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationUiModel");
            aAnYcst18 = null;
        }
        Bo.MY3jR extraIntentParams3 = aAnYcst18.getExtraIntentParams();
        String query = extraIntentParams3 != null ? extraIntentParams3.getQuery() : null;
        Bo.AAnYcst aAnYcst19 = this.confirmationUiModel;
        if (aAnYcst19 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationUiModel");
            aAnYcst19 = null;
        }
        Bo.MY3jR extraIntentParams4 = aAnYcst19.getExtraIntentParams();
        String minAmount = extraIntentParams4 != null ? extraIntentParams4.getMinAmount() : null;
        Bo.AAnYcst aAnYcst20 = this.confirmationUiModel;
        if (aAnYcst20 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationUiModel");
            aAnYcst20 = null;
        }
        String isRevocable = aAnYcst20.getIsRevocable();
        Bo.AAnYcst aAnYcst21 = this.confirmationUiModel;
        if (aAnYcst21 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationUiModel");
            aAnYcst = null;
        } else {
            aAnYcst = aAnYcst21;
        }
        this.upiMandateRepository.eszJ2B0a(new CreateRecurringMandateRequestModelPlugin(str, strC1pvtY, mpin, payerVpa, ifsc, "", payeeVpa, payeeName, mcc, strOsx7Pl0E, startDate, endDate, str2, comment, str5, str4, str3, derivedAccRefId, str6, initiationMode, str7, qrExpire, qrTs, query, minAmount, isRevocable, aAnYcst.getQrData()), new LNd998w());
    }

    public final void mVdmkF(Go.AAnYcst bankAccountUI) {
        List list;
        Object next;
        Intrinsics.checkNotNullParameter(bankAccountUI, "bankAccountUI");
        Ho.MY3jR mY3jR = (Ho.MY3jR) this._bankList.getValue();
        if (mY3jR != null && (list = (List) mY3jR.eszJ2B0a()) != null) {
            Iterator it2 = list.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!((UpiSinglePspBankAccount) next).equals(bankAccountUI.ivfTYNl()));
            UpiSinglePspBankAccount upiSinglePspBankAccount = (UpiSinglePspBankAccount) next;
            if (upiSinglePspBankAccount != null) {
                this._defaultBank = upiSinglePspBankAccount;
            }
        }
        this._selectedBankItemView = bankAccountUI;
    }

    public final void mVyDwN(String vpa, String intentData) {
        Intrinsics.checkNotNullParameter(vpa, "vpa");
        Intrinsics.checkNotNullParameter(intentData, "intentData");
        if (p497q7.LNd998w.dhljW(getApplication())) {
            Hj.LNd998w lNd998w = this.mandateSource;
            if (lNd998w == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mandateSource");
                lNd998w = null;
            }
            if (lNd998w == Hj.LNd998w.INTENT) {
                this.upiRequestMoneyRepository.eLbhX59K(new GU39Hcg(vpa, this), "", vpa, intentData, "");
                return;
            }
        }
        this._validateVPAResponse.postValue(Ho.MY3jR.C0074MY3jR.eLbhX59K(Ho.MY3jR.ivfTYNl, null, false, 2, null));
    }

    public final void mam7B() {
        EY5bX.eszJ2B0a.eszJ2B0a(this.app.getApplicationContext(), "", "Create_view_details_bottomsheet", "/Automatic_Payment_create_post-transaction", "", "", "");
    }

    public final Hj.LNd998w mbqfW() {
        Hj.LNd998w lNd998w = this.mandateSource;
        if (lNd998w == null) {
            return Hj.LNd998w.INTENT;
        }
        if (lNd998w != null) {
            return lNd998w;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mandateSource");
        return null;
    }

    /* JADX INFO: renamed from: mnnFu, reason: from getter */
    public final Go.AAnYcst get_selectedCheckBalanceBankAccountItem() {
        return this._selectedCheckBalanceBankAccountItem;
    }

    public final ZKBAd mpAwBV() {
        return this._validateVPAResponse;
    }

    public final boolean mtvoSHYx(double amount, double minAmount) {
        return minAmount <= amount && amount <= ZTkvew3.jdF33N(this.app);
    }

    public final void nMgzJAb(AuthMandateRequestModelPlugin authMandateRequestModel) {
        UpiBankPspDetail pspLinkedAccount;
        Bo.AAnYcst aAnYcst = this.confirmationUiModel;
        Bo.AAnYcst aAnYcst2 = null;
        if (aAnYcst == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationUiModel");
            aAnYcst = null;
        }
        ZTkvew3.osx7Pl0E(aAnYcst.getTransactionalAmount());
        Bo.AAnYcst aAnYcst3 = this.confirmationUiModel;
        if (aAnYcst3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationUiModel");
            aAnYcst3 = null;
        }
        aAnYcst3.getPayeeVpa();
        Bo.AAnYcst aAnYcst4 = this.confirmationUiModel;
        if (aAnYcst4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationUiModel");
            aAnYcst4 = null;
        }
        String payerVpa = aAnYcst4.getPayerVpa();
        if (payerVpa == null || StringsKt.isBlank(payerVpa)) {
            UpiSinglePspBankAccount upiSinglePspBankAccount = get_defaultBank();
            if (upiSinglePspBankAccount == null || (pspLinkedAccount = upiSinglePspBankAccount.getPspLinkedAccount()) == null) {
                return;
            }
            pspLinkedAccount.getVpa();
            return;
        }
        Bo.AAnYcst aAnYcst5 = this.confirmationUiModel;
        if (aAnYcst5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationUiModel");
        } else {
            aAnYcst2 = aAnYcst5;
        }
        aAnYcst2.getPayerVpa();
    }

    public final String nTsRtF9() {
        Hj.LNd998w lNd998w = this.mandateSource;
        Bo.AAnYcst aAnYcst = null;
        if (lNd998w == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateSource");
            lNd998w = null;
        }
        if (lNd998w != Hj.LNd998w.INTENT) {
            return "00";
        }
        Bo.AAnYcst aAnYcst2 = this.confirmationUiModel;
        if (aAnYcst2 == null) {
            return "04";
        }
        if (aAnYcst2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationUiModel");
        } else {
            aAnYcst = aAnYcst2;
        }
        return aAnYcst.isQRScanRequest() ? "13" : "04";
    }

    public final void nuVNgEgU(Go.AAnYcst bankAccountUI, LottieAnimationView progressBar, View checkBalance) {
        Intrinsics.checkNotNullParameter(bankAccountUI, "bankAccountUI");
        String strELbhX59K = bankAccountUI.eLbhX59K();
        if (strELbhX59K == null || StringsKt.isBlank(strELbhX59K)) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new XbU7b(bankAccountUI, this, null), 3, null);
        }
    }

    public final void o8XBpFs(Activity activity, final String accRefId, final Function1 predicate) {
        xtQACAHT("getProfileWithBankFilter()");
        this._bankList.setValue(Ho.MY3jR.C0074MY3jR.ivfTYNl(Ho.MY3jR.ivfTYNl, false, 1, null));
        net.one97.paytm.pluginupi.GU39Hcg.eszJ2B0a.sMxPLer(activity, ygu2r(), new Function1() { // from class: net.one97.paytm.upi.transaction.mandate.confirmation.viewmodel.N1vNRFSd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MandateConfirmationViewModel.jcL6PiUV(this.njNibPNp, predicate, accRefId, (GMtmhHQ) obj);
            }
        });
    }

    @Override // net.one97.paytm.upi.transaction.mandate.utils.MandateMpinHelper.MY3jR
    public void oFBLnx7(Lx1jI error) {
        String string;
        Lx1jI.N1vNRFSd n1vNRFSd;
        String strEszJ2B0a;
        Intrinsics.checkNotNullParameter(error, "error");
        xtQACAHT("onFetchMpinError(error) - " + error);
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd2 = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
        this.authorizeError = n1vNRFSd2;
        if (!(error instanceof Lx1jI.N1vNRFSd) || (strEszJ2B0a = (n1vNRFSd = (Lx1jI.N1vNRFSd) error).eszJ2B0a()) == null || strEszJ2B0a.length() == 0) {
            string = this.app.getString(net.one97.paytm.upi.Gyx10a.something_went_wrong);
            Intrinsics.checkNotNull(string);
        } else {
            string = n1vNRFSd.eszJ2B0a();
        }
        n1vNRFSd2.setAlertMessage(string);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new W7Cnq5(error, null), 3, null);
        Zj.N1vNRFSd.eszJ2B0a.eLbhX59K();
    }

    public final void p5ixf7A(String mpin) {
        String str;
        String derivedAccRefId;
        UpiBankPspDetail pspLinkedAccount;
        Intrinsics.checkNotNullParameter(mpin, "mpin");
        String vpa = null;
        this._authorizeMandateLiveData.setValue(new net.one97.paytm.upi.transaction.mandate.utils.GU39Hcg(Bv3FS.LOADING, null, null, false, 14, null));
        U080F u080f = U080F.eszJ2B0a;
        Bo.AAnYcst aAnYcst = this.confirmationUiModel;
        if (aAnYcst == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationUiModel");
            aAnYcst = null;
        }
        String strRjljd6i = u080f.rjljd6i(aAnYcst.getType());
        Bo.AAnYcst aAnYcst2 = this.confirmationUiModel;
        if (aAnYcst2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationUiModel");
            aAnYcst2 = null;
        }
        String transactionRefId = aAnYcst2.getTransactionRefId();
        Intrinsics.checkNotNull(transactionRefId);
        String strC1pvtY = ZTkvew3.c1pvtY(this.app);
        Intrinsics.checkNotNullExpressionValue(strC1pvtY, "getDeviceId(...)");
        String type = Hj.AAnYcst.APPROVE.getType();
        Bo.AAnYcst aAnYcst3 = this.confirmationUiModel;
        if (aAnYcst3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationUiModel");
            aAnYcst3 = null;
        }
        String umn = aAnYcst3.getUmn();
        String str2 = umn == null ? "" : umn;
        UpiSinglePspBankAccount upiSinglePspBankAccount = get_defaultBank();
        String ifsc = upiSinglePspBankAccount != null ? upiSinglePspBankAccount.getIfsc() : null;
        Intrinsics.checkNotNull(ifsc);
        Bo.AAnYcst aAnYcst4 = this.confirmationUiModel;
        if (aAnYcst4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationUiModel");
            aAnYcst4 = null;
        }
        String payerVpa = aAnYcst4.getPayerVpa();
        if (payerVpa == null) {
            UpiSinglePspBankAccount upiSinglePspBankAccount2 = get_defaultBank();
            if (upiSinglePspBankAccount2 != null && (pspLinkedAccount = upiSinglePspBankAccount2.getPspLinkedAccount()) != null) {
                vpa = pspLinkedAccount.getVpa();
            }
            str = vpa == null ? "" : vpa;
        } else {
            str = payerVpa;
        }
        UpiSinglePspBankAccount upiSinglePspBankAccount3 = get_defaultBank();
        AuthMandateRequestModelPlugin authMandateRequestModelPlugin = new AuthMandateRequestModelPlugin(transactionRefId, strC1pvtY, type, mpin, str2, ifsc, str, (upiSinglePspBankAccount3 == null || (derivedAccRefId = upiSinglePspBankAccount3.getDerivedAccRefId()) == null) ? "" : derivedAccRefId, strRjljd6i);
        nMgzJAb(authMandateRequestModelPlugin);
        this.upiMandateRepository.eLbhX59K(authMandateRequestModelPlugin, new AAnYcst());
    }

    public final boolean p9kPGd() {
        return this.confirmationUiModel != null;
    }

    public final void pOWyalWZ(List bankList) {
        List list = bankList;
        if (list == null || list.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : bankList) {
            if (((UpiSinglePspBankAccount) obj).getName() != null) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (true) {
            String str = "";
            if (!it2.hasNext()) {
                new AnalyticsEventBuilder("").action("Select_bank_screen").setLabels(new ArrayList<>(arrayList2)).verticalId("TPAP_UPI").send(this.app.getApplicationContext());
                return;
            }
            String name = ((UpiSinglePspBankAccount) it2.next()).getName();
            if (name != null) {
                str = name;
            }
            arrayList2.add(str);
        }
    }

    public final void pYrsb() {
        Hj.LNd998w lNd998w = this.mandateSource;
        Bo.AAnYcst aAnYcst = null;
        if (lNd998w == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateSource");
            lNd998w = null;
        }
        if (lNd998w == Hj.LNd998w.INTENT) {
            Bo.AAnYcst aAnYcst2 = this.confirmationUiModel;
            if (aAnYcst2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("confirmationUiModel");
                aAnYcst2 = null;
            }
            String transactionId = aAnYcst2.getTransactionId();
            if (transactionId == null || StringsKt.isBlank(transactionId)) {
                Bo.AAnYcst aAnYcst3 = this.confirmationUiModel;
                if (aAnYcst3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("confirmationUiModel");
                } else {
                    aAnYcst = aAnYcst3;
                }
                aAnYcst.setTransactionId(ZTkvew3.fIz14cTt());
            }
        }
    }

    public final CompoundButton.OnCheckedChangeListener rFPiQv6(final Go.RFQ3AA8 data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return new CompoundButton.OnCheckedChangeListener() { // from class: net.one97.paytm.upi.transaction.mandate.confirmation.viewmodel.LNd998w
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                MandateConfirmationViewModel.lfkSI(this.njNibPNp, data, compoundButton, z10);
            }
        };
    }

    /* JADX INFO: renamed from: rGuJugJ, reason: from getter */
    public final AliKj1I getCheckBalanceAccountCallbackFlow() {
        return this.checkBalanceAccountCallbackFlow;
    }

    /* JADX INFO: renamed from: rJZoEBN, reason: from getter */
    public final List getUnfilterBankList() {
        return this.unfilterBankList;
    }

    public final void rJf1uA1G() {
        EY5bX.eszJ2B0a.eszJ2B0a(this.app.getApplicationContext(), "", "View_passbook_clicked", "/Automatic_Payment_create_post-transaction", "", "", "");
    }

    public final void rOicYIrx(Activity activity, final Hj.XbU7b mandateTransactionType, String accRefId) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        xtQACAHT("getBankList() -  mandateTransactionType - " + mandateTransactionType + " - accRefid - " + accRefId);
        o8XBpFs(activity, accRefId, new Function1() { // from class: net.one97.paytm.upi.transaction.mandate.confirmation.viewmodel.AAnYcst
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(MandateConfirmationViewModel.dQccS3(mandateTransactionType, (UpiSinglePspBankAccount) obj));
            }
        });
    }

    public final void rjEcYLh() {
        this._authorizeMandateLiveData.postValue(null);
    }

    public final void sgsBv(boolean z10) {
        this.isFromH5 = z10;
    }

    public final void sjlceay() {
        EY5bX.eszJ2B0a.eszJ2B0a(this.app.getApplicationContext(), "", "Set_PIN", "/Automatic_Payment_create_cashier_screen", "", "", "");
    }

    public final void smw6jwGK(Bo.AAnYcst confirmationUiModel) {
        Intrinsics.checkNotNullParameter(confirmationUiModel, "confirmationUiModel");
        this.confirmationUiModel = confirmationUiModel;
    }

    public final boolean t6NhO2(Bo.AAnYcst confirmationUiModel) {
        String payerVpa = confirmationUiModel.getPayerVpa();
        if (payerVpa != null && payerVpa.length() != 0) {
            return true;
        }
        Application application = this.app;
        int i10 = net.one97.paytm.upi.Gyx10a.payer_vpa_missing;
        this.authorizeError = new net.one97.paytm.pluginupi.common.network.N1vNRFSd(application.getString(i10), this.app.getString(net.one97.paytm.upi.Gyx10a.pass_payer_vpa_msg));
        this._authorizeMandateLiveData.setValue(new net.one97.paytm.upi.transaction.mandate.utils.GU39Hcg(Bv3FS.ERROR, null, new Lx1jI.MY3jR(this.app.getString(i10)), false, 10, null));
        return false;
    }

    public final void um2Aw(Hj.LNd998w mandateSource) {
        Intrinsics.checkNotNullParameter(mandateSource, "mandateSource");
        this.mandateSource = mandateSource;
    }

    @Override // net.one97.paytm.upi.transaction.mandate.utils.MandateMpinHelper.MY3jR
    public void vBYu1(ItX6BnZf userUpiDetails) {
        Intrinsics.checkNotNullParameter(userUpiDetails, "userUpiDetails");
        this._openSetMpinScreen.postValue(Ho.MY3jR.C0074MY3jR.dUI84(Ho.MY3jR.ivfTYNl, userUpiDetails, false, 2, null));
    }

    public final ArrayList vtWRdB6(List list, String type, boolean isIPOTxn, String amount, String accRefId) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(amount, "amount");
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                UpiSinglePspBankAccount upiSinglePspBankAccount = (UpiSinglePspBankAccount) it2.next();
                Application application = this.app;
                String derivedAccRefId = upiSinglePspBankAccount.getDerivedAccRefId();
                UpiSinglePspBankAccount upiSinglePspBankAccount2 = this._defaultBank;
                Go.AAnYcst aAnYcstDUI84 = net.one97.paytm.upi.common.util.W7Cnq5.dUI84(upiSinglePspBankAccount, application, StringsKt.equals(derivedAccRefId, upiSinglePspBankAccount2 != null ? upiSinglePspBankAccount2.getDerivedAccRefId() : null, true));
                if (this._balanceMapper.containsKey(upiSinglePspBankAccount)) {
                    Application application2 = this.app;
                    int i10 = net.one97.paytm.upi.Gyx10a.upi_balance_is;
                    UpiPluginCheckBalanceModel upiPluginCheckBalanceModel = (UpiPluginCheckBalanceModel) this._balanceMapper.get(upiSinglePspBankAccount);
                    aAnYcstDUI84.zPJpxWz(application2.getString(i10, VVpVRy.ceTXybVl(String.valueOf(upiPluginCheckBalanceModel != null ? upiPluginCheckBalanceModel.getAvailableBalance() : null))));
                }
                String str = type;
                boolean z10 = isIPOTxn;
                String str2 = amount;
                String str3 = accRefId;
                aAnYcstDUI84.qLLw0g(lJEvO(upiSinglePspBankAccount, str, z10, str2, str3));
                arrayList.add(aAnYcstDUI84);
                type = str;
                isIPOTxn = z10;
                amount = str2;
                accRefId = str3;
            }
        }
        String str4 = accRefId;
        if (str4 == null || StringsKt.isBlank(str4)) {
            arrayList.add(zY0gbzI(arrayList.isEmpty()));
            return arrayList;
        }
        if (arrayList.isEmpty()) {
            arrayList.add(zY0gbzI(arrayList.isEmpty()));
        }
        return arrayList;
    }

    public final void wbdsoq() {
        this._bankList.postValue(null);
    }

    public final ZKBAd xaBTL6e() {
        return this._authorizeMandateLiveData;
    }

    public final void xh7Miikf(Bo.AAnYcst confirmationUiModel, Hj.LNd998w source) {
        Intrinsics.checkNotNullParameter(confirmationUiModel, "confirmationUiModel");
        Intrinsics.checkNotNullParameter(source, "source");
        if (get_defaultBank() == null) {
            return;
        }
        this.isRecurring = confirmationUiModel.getMandateTransactionType() == Hj.XbU7b.RECURRING;
        this.confirmationUiModel = confirmationUiModel;
        this.mandateSource = source;
        kHUok5hr(confirmationUiModel);
    }

    public final void yFlnvGrD(net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR provider, Fragment context, int addBankRequestCode, String source) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(source, "source");
        UpiSinglePspBankAccount upiSinglePspBankAccountEGN7m5 = eGN7m5();
        if (upiSinglePspBankAccountEGN7m5 == null) {
            kwniG(provider, context, addBankRequestCode);
            return;
        }
        SingleBankLinkingActivity.Companion companion = SingleBankLinkingActivity.INSTANCE;
        UpiBankPspDetail pspLinkedAccount = upiSinglePspBankAccountEGN7m5.getPspLinkedAccount();
        companion.dUI84(context, provider, pspLinkedAccount != null ? pspLinkedAccount.getVpa() : null, addBankRequestCode, Boolean.FALSE, source, "");
    }

    public final net.one97.paytm.pluginupi.AAnYcst ygu2r() {
        return new net.one97.paytm.pluginupi.AAnYcst("Mandate", "MandateFlow", "TPAP_MONEYTRANSFER", "Mandate", null, null, 48, null);
    }

    public final boolean ytuWpJ(List bankList) {
        Intrinsics.checkNotNullParameter(bankList, "bankList");
        ArrayList arrayList = new ArrayList();
        Iterator it2 = bankList.iterator();
        while (true) {
            boolean z10 = true;
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            String strOsx7Pl0E = ((Go.AAnYcst) next).osx7Pl0E();
            if (strOsx7Pl0E != null && !StringsKt.isBlank(strOsx7Pl0E)) {
                z10 = false;
            }
            if (!z10) {
                arrayList.add(next);
            }
        }
        return bankList.size() == arrayList.size();
    }

    public final void ywA25jds(Go.RFQ3AA8 bankAccountUI, boolean isChecked) {
        if (bankAccountUI == null || isChecked) {
            return;
        }
        bankAccountUI.aXYSYCVY(true);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new N1vNRFSd(bankAccountUI, null), 3, null);
    }

    public final Go.MY3jR zY0gbzI(boolean isSelectedByDefault) {
        Go.MY3jR mY3jR = new Go.MY3jR(this.app.getString(net.one97.paytm.upi.Gyx10a.txt_mandate_add_anpther_bank_account), this.app.getString(net.one97.paytm.upi.Gyx10a.txt_mandate_add_anpther_bank_account_desc), fc6oya3h.RFQ3AA8.osx7Pl0E(this.app, net.one97.paytm.upi.Lx1jI.ic_bhim));
        mY3jR.aXYSYCVY(isSelectedByDefault);
        return mY3jR;
    }

    public final void znIff(String mpin, String initiationMode) {
        String vpa;
        Bo.AAnYcst aAnYcst;
        Intrinsics.checkNotNullParameter(mpin, "mpin");
        Intrinsics.checkNotNullParameter(initiationMode, "initiationMode");
        this._authorizeMandateLiveData.setValue(new net.one97.paytm.upi.transaction.mandate.utils.GU39Hcg(Bv3FS.LOADING, null, null, false, 14, null));
        UpiSinglePspBankAccount upiSinglePspBankAccount = get_defaultBank();
        Intrinsics.checkNotNull(upiSinglePspBankAccount);
        if (this.isFromH5) {
            Bo.AAnYcst aAnYcst2 = this.confirmationUiModel;
            if (aAnYcst2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("confirmationUiModel");
                aAnYcst2 = null;
            }
            vpa = aAnYcst2.getPayerVpa();
        } else {
            UpiBankPspDetail pspLinkedAccount = upiSinglePspBankAccount.getPspLinkedAccount();
            vpa = pspLinkedAccount != null ? pspLinkedAccount.getVpa() : null;
        }
        String str = this._txnId;
        String strC1pvtY = ZTkvew3.c1pvtY(this.app);
        Intrinsics.checkNotNullExpressionValue(strC1pvtY, "getDeviceId(...)");
        if (vpa == null) {
            vpa = "";
        }
        String ifsc = upiSinglePspBankAccount.getIfsc();
        if (ifsc == null) {
            ifsc = "";
        }
        String derivedAccRefId = upiSinglePspBankAccount.getDerivedAccRefId();
        if (derivedAccRefId == null) {
            derivedAccRefId = "";
        }
        Bo.AAnYcst aAnYcst3 = this.confirmationUiModel;
        if (aAnYcst3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationUiModel");
            aAnYcst3 = null;
        }
        String payeeVpa = aAnYcst3.getPayeeVpa();
        if (payeeVpa == null) {
            payeeVpa = "";
        }
        Bo.AAnYcst aAnYcst4 = this.confirmationUiModel;
        if (aAnYcst4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationUiModel");
            aAnYcst4 = null;
        }
        String payeeName = aAnYcst4.getPayeeName();
        Bo.AAnYcst aAnYcst5 = this.confirmationUiModel;
        if (aAnYcst5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationUiModel");
            aAnYcst5 = null;
        }
        String mcc = aAnYcst5.getMcc();
        if (mcc == null) {
            mcc = "";
        }
        Bo.AAnYcst aAnYcst6 = this.confirmationUiModel;
        if (aAnYcst6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationUiModel");
            aAnYcst6 = null;
        }
        String amount = aAnYcst6.getAmount();
        Intrinsics.checkNotNull(amount);
        Bo.AAnYcst aAnYcst7 = this.confirmationUiModel;
        if (aAnYcst7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationUiModel");
            aAnYcst7 = null;
        }
        String isRevocable = aAnYcst7.getIsRevocable();
        Bo.AAnYcst aAnYcst8 = this.confirmationUiModel;
        if (aAnYcst8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationUiModel");
            aAnYcst8 = null;
        }
        String startDate = aAnYcst8.getStartDate();
        Intrinsics.checkNotNull(startDate);
        String str2 = derivedAccRefId;
        Bo.AAnYcst aAnYcst9 = this.confirmationUiModel;
        if (aAnYcst9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationUiModel");
            aAnYcst9 = null;
        }
        String endDate = aAnYcst9.getEndDate();
        Intrinsics.checkNotNull(endDate);
        Bo.AAnYcst aAnYcst10 = this.confirmationUiModel;
        if (aAnYcst10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationUiModel");
            aAnYcst10 = null;
        }
        String amountRule = aAnYcst10.getAmountRule();
        Intrinsics.checkNotNull(amountRule);
        Bo.AAnYcst aAnYcst11 = this.confirmationUiModel;
        if (aAnYcst11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationUiModel");
            aAnYcst11 = null;
        }
        String comment = aAnYcst11.getComment();
        Bo.AAnYcst aAnYcst12 = this.confirmationUiModel;
        if (aAnYcst12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationUiModel");
            aAnYcst12 = null;
        }
        String transactionRefId = aAnYcst12.getTransactionRefId();
        Bo.AAnYcst aAnYcst13 = this.confirmationUiModel;
        if (aAnYcst13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationUiModel");
            aAnYcst13 = null;
        }
        String purpose = aAnYcst13.getPurpose();
        String str3 = purpose != null ? purpose : "";
        Bo.AAnYcst aAnYcst14 = this.confirmationUiModel;
        if (aAnYcst14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationUiModel");
            aAnYcst = null;
        } else {
            aAnYcst = aAnYcst14;
        }
        this.upiMandateRepository.osx7Pl0E(new CreateMandateRequestModelPlugin(str, strC1pvtY, mpin, vpa, ifsc, str2, payeeVpa, payeeName, mcc, "ENTITY", "Y", amount, isRevocable, startDate, endDate, amountRule, comment, transactionRefId, str3, initiationMode, aAnYcst.getQrData()), new RFQ3AA8());
    }

    @Override // net.one97.paytm.upi.transaction.mandate.utils.MandateMpinHelper.MY3jR
    public void rtsRj() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void xtQACAHT(String message) {
    }
}
