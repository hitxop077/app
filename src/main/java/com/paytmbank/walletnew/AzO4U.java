package com.paytmbank.walletnew;

import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.os.Handler;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.FragmentActivity;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.gson.Gson;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.coreModel.PBPGTokenList;
import com.paytmbank.walletnew.p2b.data.source.SendMoneyToBankDataSource;
import com.paytmbank.walletnew.p2b.view.CustomView.P2bShimmerAnimationLayout;
import com.paytmbank.walletnew.p2b.view.activity.SendMoneyToBankActivity;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.utilitycommon.P2BHelper;
import com.paytmbank.walletnew.utilitycommon.P2bListenerProvider;
import com.paytmbank.walletnew.utilitycommon.i;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.wallet.CJRSendMoneyResponse;
import net.one97.paytm.common.entity.wallet.FeeDetailsBreakupList;
import net.one97.paytm.common.entity.wallet.P2BCommissionMetaObject;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0082\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\bX\n\u0002\u0018\u0002\n\u0002\bQ\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00060\u0001j\u0002`\u00022\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u001f\u0010\f\u001a\u00020\u00072\u000e\u0010\u000b\u001a\n\u0018\u00010\tj\u0004\u0018\u0001`\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0015\u001a\u00020\u00072\n\u0010\u0014\u001a\u00060\u0012j\u0002`\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0017\u0010\u0006J\u000f\u0010\u0018\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0018\u0010\u0006J\u0019\u0010\u001b\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001d\u0010\u0006J\u000f\u0010\u001e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001e\u0010\u0006J\u001f\u0010\u001f\u001a\u00020\u00072\u000e\u0010\u000b\u001a\n\u0018\u00010\tj\u0004\u0018\u0001`\nH\u0002¢\u0006\u0004\b\u001f\u0010\rJ\u001f\u0010#\u001a\u00020\u00072\u000e\u0010\"\u001a\n\u0018\u00010 j\u0004\u0018\u0001`!H\u0002¢\u0006\u0004\b#\u0010$J\u001f\u0010'\u001a\u00020\u00072\u000e\u0010\"\u001a\n\u0018\u00010%j\u0004\u0018\u0001`&H\u0002¢\u0006\u0004\b'\u0010(J\u001f\u0010,\u001a\u00020\u00072\u000e\u0010+\u001a\n\u0018\u00010)j\u0004\u0018\u0001`*H\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0007H\u0002¢\u0006\u0004\b.\u0010\u0006J\u000f\u0010/\u001a\u00020\u0007H\u0002¢\u0006\u0004\b/\u0010\u0006J\u000f\u00100\u001a\u00020\u0007H\u0002¢\u0006\u0004\b0\u0010\u0006J\u000f\u00101\u001a\u00020\u0007H\u0002¢\u0006\u0004\b1\u0010\u0006J\u0019\u00103\u001a\u00020\u00072\b\b\u0002\u00102\u001a\u00020\u000eH\u0002¢\u0006\u0004\b3\u0010\u0011J\u000f\u00104\u001a\u00020\u0007H\u0002¢\u0006\u0004\b4\u0010\u0006J\u000f\u00105\u001a\u00020\u0007H\u0002¢\u0006\u0004\b5\u0010\u0006J#\u00109\u001a\u00020\u00072\b\u00107\u001a\u0004\u0018\u0001062\b\u00108\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b9\u0010:J\u0017\u0010=\u001a\u00020\u00072\u0006\u0010<\u001a\u00020;H\u0002¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\u0007H\u0002¢\u0006\u0004\b?\u0010\u0006J\u000f\u0010A\u001a\u00020@H\u0002¢\u0006\u0004\bA\u0010BJ\u000f\u0010C\u001a\u00020\u0007H\u0002¢\u0006\u0004\bC\u0010\u0006J\u0015\u0010E\u001a\b\u0012\u0004\u0012\u00020\u000e0DH\u0002¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u00020\u0007H\u0016¢\u0006\u0004\bG\u0010\u0006J\u0019\u0010I\u001a\u00020\u00072\b\u0010H\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\bI\u0010\u001cJ-\u0010P\u001a\u0004\u0018\u00010\u00192\u0006\u0010K\u001a\u00020J2\b\u0010M\u001a\u0004\u0018\u00010L2\b\u0010O\u001a\u0004\u0018\u00010NH\u0016¢\u0006\u0004\bP\u0010QJ!\u0010R\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010O\u001a\u0004\u0018\u00010NH\u0016¢\u0006\u0004\bR\u0010SJ\u0017\u0010V\u001a\u00020\u00072\u0006\u0010U\u001a\u00020TH\u0016¢\u0006\u0004\bV\u0010WJ\u001f\u0010[\u001a\u00020\u00072\u0010\u0010Z\u001a\f\u0012\b\u0012\u00060Xj\u0002`Y0D¢\u0006\u0004\b[\u0010\\J\r\u0010]\u001a\u00020\u0007¢\u0006\u0004\b]\u0010\u0006R\u0018\u0010a\u001a\u0004\u0018\u00010^8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u0018\u0010e\u001a\u0004\u0018\u00010b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR$\u0010m\u001a\u0004\u0018\u00010f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bg\u0010h\u001a\u0004\bi\u0010j\"\u0004\bk\u0010lR$\u0010u\u001a\u0004\u0018\u00010n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bo\u0010p\u001a\u0004\bq\u0010r\"\u0004\bs\u0010tR$\u0010|\u001a\u0004\u0018\u0001068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bv\u0010w\u001a\u0004\bx\u0010y\"\u0004\bz\u0010{R'\u0010\u0082\u0001\u001a\u0004\u0018\u00010^8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b}\u0010`\u001a\u0004\b~\u0010\u007f\"\u0006\b\u0080\u0001\u0010\u0081\u0001R(\u0010\u0086\u0001\u001a\u0004\u0018\u0001068\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0083\u0001\u0010w\u001a\u0005\b\u0084\u0001\u0010y\"\u0005\b\u0085\u0001\u0010{R(\u0010\u008a\u0001\u001a\u0004\u0018\u0001068\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0087\u0001\u0010w\u001a\u0005\b\u0088\u0001\u0010y\"\u0005\b\u0089\u0001\u0010{R(\u0010\u008e\u0001\u001a\u0004\u0018\u0001068\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u008b\u0001\u0010w\u001a\u0005\b\u008c\u0001\u0010y\"\u0005\b\u008d\u0001\u0010{R(\u0010\u0092\u0001\u001a\u0004\u0018\u00010n8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u008f\u0001\u0010p\u001a\u0005\b\u0090\u0001\u0010r\"\u0005\b\u0091\u0001\u0010tR(\u0010\u0096\u0001\u001a\u0004\u0018\u00010n8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0093\u0001\u0010p\u001a\u0005\b\u0094\u0001\u0010r\"\u0005\b\u0095\u0001\u0010tR(\u0010\u009a\u0001\u001a\u0004\u0018\u0001068\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0097\u0001\u0010w\u001a\u0005\b\u0098\u0001\u0010y\"\u0005\b\u0099\u0001\u0010{R(\u0010\u009e\u0001\u001a\u0004\u0018\u0001068\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u009b\u0001\u0010w\u001a\u0005\b\u009c\u0001\u0010y\"\u0005\b\u009d\u0001\u0010{R(\u0010¢\u0001\u001a\u0004\u0018\u0001068\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u009f\u0001\u0010w\u001a\u0005\b \u0001\u0010y\"\u0005\b¡\u0001\u0010{R(\u0010¦\u0001\u001a\u0004\u0018\u0001068\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b£\u0001\u0010w\u001a\u0005\b¤\u0001\u0010y\"\u0005\b¥\u0001\u0010{R(\u0010ª\u0001\u001a\u0004\u0018\u0001068\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b§\u0001\u0010w\u001a\u0005\b¨\u0001\u0010y\"\u0005\b©\u0001\u0010{R(\u0010®\u0001\u001a\u0004\u0018\u0001068\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b«\u0001\u0010w\u001a\u0005\b¬\u0001\u0010y\"\u0005\b\u00ad\u0001\u0010{R)\u0010²\u0001\u001a\u0004\u0018\u00010^8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b¯\u0001\u0010`\u001a\u0005\b°\u0001\u0010\u007f\"\u0006\b±\u0001\u0010\u0081\u0001R(\u0010¶\u0001\u001a\u0004\u0018\u0001068\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b³\u0001\u0010w\u001a\u0005\b´\u0001\u0010y\"\u0005\bµ\u0001\u0010{R(\u0010º\u0001\u001a\u0004\u0018\u0001068\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b·\u0001\u0010w\u001a\u0005\b¸\u0001\u0010y\"\u0005\b¹\u0001\u0010{R(\u0010¾\u0001\u001a\u0004\u0018\u0001068\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b»\u0001\u0010w\u001a\u0005\b¼\u0001\u0010y\"\u0005\b½\u0001\u0010{R(\u0010Â\u0001\u001a\u0004\u0018\u00010n8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b¿\u0001\u0010p\u001a\u0005\bÀ\u0001\u0010r\"\u0005\bÁ\u0001\u0010tR(\u0010Æ\u0001\u001a\u0004\u0018\u00010n8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÃ\u0001\u0010p\u001a\u0005\bÄ\u0001\u0010r\"\u0005\bÅ\u0001\u0010tR,\u0010Î\u0001\u001a\u0005\u0018\u00010Ç\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÈ\u0001\u0010É\u0001\u001a\u0006\bÊ\u0001\u0010Ë\u0001\"\u0006\bÌ\u0001\u0010Í\u0001R,\u0010Ò\u0001\u001a\u0005\u0018\u00010Ç\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÏ\u0001\u0010É\u0001\u001a\u0006\bÐ\u0001\u0010Ë\u0001\"\u0006\bÑ\u0001\u0010Í\u0001R(\u0010Ö\u0001\u001a\u0004\u0018\u00010n8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÓ\u0001\u0010p\u001a\u0005\bÔ\u0001\u0010r\"\u0005\bÕ\u0001\u0010tR(\u0010Ú\u0001\u001a\u0004\u0018\u0001068\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b×\u0001\u0010w\u001a\u0005\bØ\u0001\u0010y\"\u0005\bÙ\u0001\u0010{R(\u0010Þ\u0001\u001a\u0004\u0018\u0001068\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÛ\u0001\u0010w\u001a\u0005\bÜ\u0001\u0010y\"\u0005\bÝ\u0001\u0010{R)\u0010â\u0001\u001a\u0004\u0018\u00010^8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\bß\u0001\u0010`\u001a\u0005\bà\u0001\u0010\u007f\"\u0006\bá\u0001\u0010\u0081\u0001R(\u0010æ\u0001\u001a\u0004\u0018\u0001068\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bã\u0001\u0010w\u001a\u0005\bä\u0001\u0010y\"\u0005\bå\u0001\u0010{R(\u0010ê\u0001\u001a\u0004\u0018\u0001068\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bç\u0001\u0010w\u001a\u0005\bè\u0001\u0010y\"\u0005\bé\u0001\u0010{R(\u0010î\u0001\u001a\u0004\u0018\u0001068\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bë\u0001\u0010w\u001a\u0005\bì\u0001\u0010y\"\u0005\bí\u0001\u0010{R(\u0010ò\u0001\u001a\u0004\u0018\u0001068\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bï\u0001\u0010w\u001a\u0005\bð\u0001\u0010y\"\u0005\bñ\u0001\u0010{R*\u0010ø\u0001\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bó\u0001\u0010ô\u0001\u001a\u0006\bõ\u0001\u0010ö\u0001\"\u0005\b÷\u0001\u0010\u0011R*\u0010ü\u0001\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bù\u0001\u0010ô\u0001\u001a\u0006\bú\u0001\u0010ö\u0001\"\u0005\bû\u0001\u0010\u0011R*\u0010\u0080\u0002\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bý\u0001\u0010ô\u0001\u001a\u0006\bþ\u0001\u0010ö\u0001\"\u0005\bÿ\u0001\u0010\u0011R*\u0010\u0084\u0002\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u0081\u0002\u0010ô\u0001\u001a\u0006\b\u0082\u0002\u0010ö\u0001\"\u0005\b\u0083\u0002\u0010\u0011R*\u0010\u0088\u0002\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u0085\u0002\u0010ô\u0001\u001a\u0006\b\u0086\u0002\u0010ö\u0001\"\u0005\b\u0087\u0002\u0010\u0011R*\u0010\u008c\u0002\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u0089\u0002\u0010ô\u0001\u001a\u0006\b\u008a\u0002\u0010ö\u0001\"\u0005\b\u008b\u0002\u0010\u0011R*\u0010\u0090\u0002\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u008d\u0002\u0010ô\u0001\u001a\u0006\b\u008e\u0002\u0010ö\u0001\"\u0005\b\u008f\u0002\u0010\u0011R*\u0010\u0094\u0002\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u0091\u0002\u0010ô\u0001\u001a\u0006\b\u0092\u0002\u0010ö\u0001\"\u0005\b\u0093\u0002\u0010\u0011R(\u0010\u0098\u0002\u001a\u0004\u0018\u0001068\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0095\u0002\u0010w\u001a\u0005\b\u0096\u0002\u0010y\"\u0005\b\u0097\u0002\u0010{R,\u0010 \u0002\u001a\u0005\u0018\u00010\u0099\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u009a\u0002\u0010\u009b\u0002\u001a\u0006\b\u009c\u0002\u0010\u009d\u0002\"\u0006\b\u009e\u0002\u0010\u009f\u0002R*\u0010¤\u0002\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b¡\u0002\u0010ô\u0001\u001a\u0006\b¢\u0002\u0010ö\u0001\"\u0005\b£\u0002\u0010\u0011R,\u0010¨\u0002\u001a\u0005\u0018\u00010Ç\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¥\u0002\u0010É\u0001\u001a\u0006\b¦\u0002\u0010Ë\u0001\"\u0006\b§\u0002\u0010Í\u0001R\u001c\u0010¬\u0002\u001a\u0005\u0018\u00010©\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bª\u0002\u0010«\u0002R\u0019\u0010¯\u0002\u001a\u00020@8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u00ad\u0002\u0010®\u0002R\u0017\u0010²\u0002\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b°\u0002\u0010±\u0002R\u001c\u0010¶\u0002\u001a\u0005\u0018\u00010³\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b´\u0002\u0010µ\u0002R\u001a\u0010¸\u0002\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b·\u0002\u0010wR\u001a\u0010º\u0002\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b¹\u0002\u0010wR\u001a\u0010¼\u0002\u001a\u0004\u0018\u00010n8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b»\u0002\u0010pR\u001c\u0010À\u0002\u001a\u0005\u0018\u00010½\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¾\u0002\u0010¿\u0002R\u001a\u0010Â\u0002\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bÁ\u0002\u0010wR\u001a\u0010Ä\u0002\u001a\u0004\u0018\u00010^8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bÃ\u0002\u0010`R\u001a\u0010Æ\u0002\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bÅ\u0002\u0010wR\u001a\u0010È\u0002\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bÇ\u0002\u0010wR\u001c\u0010Ê\u0002\u001a\u0005\u0018\u00010Ç\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÉ\u0002\u0010É\u0001R*\u0010Ò\u0002\u001a\u00030Ë\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÌ\u0002\u0010Í\u0002\u001a\u0006\bÎ\u0002\u0010Ï\u0002\"\u0006\bÐ\u0002\u0010Ñ\u0002¨\u0006Ó\u0002"}, d2 = {"Lcom/paytmbank/walletnew/AzO4U;", "Lcom/paytmbank/walletnew/W8ZYB;", "Lcom/paytmbank/walletnew/walletlibalias/WalletPaytmBankFragment;", "Landroid/view/View$OnClickListener;", "Lcom/paytmbank/walletnew/C7hy1o;", "<init>", "()V", "", "lF33E", "Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;", "Lcom/paytmbank/walletnew/walletlibalias/WalletNetworkCustomError;", AddMoneyConstants.THIRD_PARTY_ERROR, "ujRx4Hw0", "(Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;)V", "", "errorMsg", "showErrorDialog", "(Ljava/lang/String;)V", "Lnet/one97/paytm/common/entity/wallet/P2BCommissionMetaObject;", "Lcom/paytmbank/walletnew/walletlibalias/WalletP2BCommissionMetaObject;", "p2BCommissionMetaObject", "l67YuttP", "(Lnet/one97/paytm/common/entity/wallet/P2BCommissionMetaObject;)V", "showProgressBar", "hideProgressBar", "Landroid/view/View;", SFConstants.VIEW, p497q7.SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "(Landroid/view/View;)V", "mEx3H", "dxmdhl6", "egPsQi", "Lcom/paytmbank/walletnew/LuF0Mbnr;", "Lcom/paytmbank/walletnew/walletlibalias/WalletCJRP2bCheckTxnStatus;", "data", "awwDYus", "(Lcom/paytmbank/walletnew/LuF0Mbnr;)V", "Lcom/paytmbank/walletnew/PxxW8Q1;", "Lcom/paytmbank/walletnew/walletlibalias/WalletCJRP2BStatus;", "iQdQxA", "(Lcom/paytmbank/walletnew/PxxW8Q1;)V", "Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "Lcom/paytmbank/walletnew/walletlibalias/WalletIJRDataModel;", "mData", "wfoNLtWI", "(Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;)V", "ncaY0ovd", "zECWbFJ", "ekiPo", "yhZm6", "statusCode", "eLTtT", "tGEOvI2", "oBgel", "Landroid/widget/TextView;", "mTxnTime", "mTranTime", "kizXFy", "(Landroid/widget/TextView;Ljava/lang/String;)V", "", "totalTimeInSeconds", "ii763sXT", "(I)V", "k1LND7E1", "", "wPmIc", "()Z", "oXxpXY", "", "catQJwg", "()Ljava/util/List;", "v8p4FNN", "v", "onClick", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Lnet/one97/paytm/common/entity/wallet/FeeDetailsBreakupList;", "Lcom/paytmbank/walletnew/walletlibalias/WalletFeeDetailsBreakupList;", "feeDetailsBreakupLists", "zHXKq7", "(Ljava/util/List;)V", "zQo6G", "Landroid/widget/ImageView;", "njNibPNp", "Landroid/widget/ImageView;", "mCrossImg", "Landroid/app/Dialog;", "vo5p9AUA", "Landroid/app/Dialog;", "mProgressDialog", "Lcom/paytmbank/walletnew/r7;", "gmzPK", "Lcom/paytmbank/walletnew/r7;", "fNlKEW8", "()Lcom/paytmbank/walletnew/r7;", "setViewModel", "(Lcom/paytmbank/walletnew/r7;)V", "viewModel", "Landroidx/constraintlayout/widget/ConstraintLayout;", "zYD7SXW6", "Landroidx/constraintlayout/widget/ConstraintLayout;", "getStatusBannerCl", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "setStatusBannerCl", "(Landroidx/constraintlayout/widget/ConstraintLayout;)V", "statusBannerCl", "xINpNt2d", "Landroid/widget/TextView;", "getStatusMsgTv", "()Landroid/widget/TextView;", "setStatusMsgTv", "(Landroid/widget/TextView;)V", "statusMsgTv", "fdmP9GD", "getIvSuccess", "()Landroid/widget/ImageView;", "setIvSuccess", "(Landroid/widget/ImageView;)V", "ivSuccess", "vskcqLTQ", "getToTv", "setToTv", "toTv", "pz7TsV", "getTvAmountDetail", "setTvAmountDetail", "tvAmountDetail", "dNE3s", "getTvAmountInWordsDetal", "setTvAmountInWordsDetal", "tvAmountInWordsDetal", "i2VlO", "getSuccessTxnDetailContainer", "setSuccessTxnDetailContainer", "successTxnDetailContainer", "zigsCJW", "getFailedTxnDetailContainer", "setFailedTxnDetailContainer", "failedTxnDetailContainer", "ca3iT", "getTvToSource", "setTvToSource", "tvToSource", "bBHqyf", "getTvDeclaredAsSelf", "setTvDeclaredAsSelf", "tvDeclaredAsSelf", "xnFvJEz", "getTvAmountExcludingCharge", "setTvAmountExcludingCharge", "tvAmountExcludingCharge", "cOkM2", "getTvChargeLabel", "setTvChargeLabel", "tvChargeLabel", "sRtu3PUY", "getTvCharge", "setTvCharge", "tvCharge", "ytgMq", "getTvTotalPaid", "setTvTotalPaid", "tvTotalPaid", "lw3QOa", "getIvInfo", "setIvInfo", "ivInfo", "qLTwSRg", "getTvWalletTxnId", "setTvWalletTxnId", "tvWalletTxnId", "kEFka3", "getTvBankTxnId", "setTvBankTxnId", "tvBankTxnId", "nhkrxQ", "getTvDateTime", "setTvDateTime", "tvDateTime", "gzG2nSGx", "getPendingTxnDetailContainer", "setPendingTxnDetailContainer", "pendingTxnDetailContainer", "aunfN", "getPaymentDetailCL", "setPaymentDetailCL", "paymentDetailCL", "Landroid/widget/LinearLayout;", "lxTJQA", "Landroid/widget/LinearLayout;", "getOrderIdLl", "()Landroid/widget/LinearLayout;", "setOrderIdLl", "(Landroid/widget/LinearLayout;)V", "orderIdLl", "c7YX1WU9", "getLlPaymentDetails", "setLlPaymentDetails", "llPaymentDetails", "unpHX", "getSuccessBannerLargeCl", "setSuccessBannerLargeCl", "SuccessBannerLargeCl", "jac3rpKK", "getAmountInWords2Tv", "setAmountInWords2Tv", "amountInWords2Tv", "egwiL", "getViewDetailTv", "setViewDetailTv", "viewDetailTv", "hPPIn", "getIvShare", "setIvShare", "ivShare", "tEbMphw", "getTvPendingTitle", "setTvPendingTitle", "tvPendingTitle", "vzUOf", "getTvFailureTitle", "setTvFailureTitle", "tvFailureTitle", "tsE7SX", "getTvFailureMsg", "setTvFailureMsg", "tvFailureMsg", "rNBr2J6", "getTvTryAgain", "setTvTryAgain", "tvTryAgain", "gWHlGdCk", "Ljava/lang/String;", "getWalletTransactionID", "()Ljava/lang/String;", "setWalletTransactionID", "walletTransactionID", "mmRtg", "getBankTransactionId", "setBankTransactionId", "bankTransactionId", "iAc5tE", "getStatusMessage", "setStatusMessage", "statusMessage", "jjhZYMmG", "getPaymentStatus", "setPaymentStatus", SDKConstants.CUI_KEY_PAYMENT_STATUS, "xDFeab8G", "getAmountDisplayedValue", "setAmountDisplayedValue", "amountDisplayedValue", "kTQyJgB", "getInterestAmountDisplayedValue", "setInterestAmountDisplayedValue", "interestAmountDisplayedValue", "qfNLGfG", "getNetPayableAmountDisplayedValue", "setNetPayableAmountDisplayedValue", "netPayableAmountDisplayedValue", "iKLSkMU1", "getAmountInWords", "setAmountInWords", "amountInWords", "pl7gz", "getAmountTv1", "setAmountTv1", "amountTv1", "Lcom/paytmbank/walletnew/J7VuS2H;", "dUMDR3", "Lcom/paytmbank/walletnew/J7VuS2H;", "getListener", "()Lcom/paytmbank/walletnew/J7VuS2H;", "setListener", "(Lcom/paytmbank/walletnew/J7VuS2H;)V", "listener", "utI2b6", "getDisplayedBankInfo", "setDisplayedBankInfo", "displayedBankInfo", "qIFPdAS", "getLlDeclaredAsSelf", "setLlDeclaredAsSelf", "llDeclaredAsSelf", "Lcom/paytmbank/walletnew/p2b/view/CustomView/P2bShimmerAnimationLayout;", "rIHX3", "Lcom/paytmbank/walletnew/p2b/view/CustomView/P2bShimmerAnimationLayout;", "p2bStatusShimmerLayout", "rVVCuD", "Z", "showPollingTimer", "jG3Kcwxd", "I", "POLLING_TIME_IN_SECONDS", "Landroidx/constraintlayout/widget/Group;", "pLwVUFgf", "Landroidx/constraintlayout/widget/Group;", "gpPendingProgress", "x7Pg0Y", "mTvLargeBannerTitle", "lMYBjm1Z", "mPollingMessageText", "fhDfH", "mClPollingTimer", "Landroid/widget/ProgressBar;", "xKNXp", "Landroid/widget/ProgressBar;", "mProgressTimer", "w8CBmK", "mTvProgressText", "yTL1Gt", "ivBankLogo", "cYUiV", "mTvPendingSubtitle", "v89owQ", "mTvAmountSentToBankLabel", "pJRO5", "mSlabLayout", "Landroid/os/Handler;", "t6vEnjR", "Landroid/os/Handler;", "getHandler", "()Landroid/os/Handler;", "setHandler", "(Landroid/os/Handler;)V", "handler", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AzO4U extends W8ZYB implements View.OnClickListener, C7hy1o {

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public ConstraintLayout paymentDetailCL;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public TextView tvDeclaredAsSelf;

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public LinearLayout llPaymentDetails;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public TextView tvChargeLabel;

    /* JADX INFO: renamed from: cYUiV, reason: from kotlin metadata */
    public TextView mTvPendingSubtitle;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public TextView tvToSource;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public TextView tvAmountInWordsDetal;

    /* JADX INFO: renamed from: dUMDR3, reason: from kotlin metadata */
    public J7VuS2H listener;

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public TextView viewDetailTv;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public ImageView ivSuccess;

    /* JADX INFO: renamed from: fhDfH, reason: from kotlin metadata */
    public ConstraintLayout mClPollingTimer;

    /* JADX INFO: renamed from: gWHlGdCk, reason: from kotlin metadata */
    public String walletTransactionID;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public r7 viewModel;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public ConstraintLayout pendingTxnDetailContainer;

    /* JADX INFO: renamed from: hPPIn, reason: from kotlin metadata */
    public ImageView ivShare;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public ConstraintLayout successTxnDetailContainer;

    /* JADX INFO: renamed from: iAc5tE, reason: from kotlin metadata */
    public String statusMessage;

    /* JADX INFO: renamed from: iKLSkMU1, reason: from kotlin metadata */
    public String amountInWords;

    /* JADX INFO: renamed from: jG3Kcwxd, reason: from kotlin metadata */
    public final int POLLING_TIME_IN_SECONDS;

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public TextView amountInWords2Tv;

    /* JADX INFO: renamed from: jjhZYMmG, reason: from kotlin metadata */
    public String paymentStatus;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public TextView tvBankTxnId;

    /* JADX INFO: renamed from: kTQyJgB, reason: from kotlin metadata */
    public String interestAmountDisplayedValue;

    /* JADX INFO: renamed from: lMYBjm1Z, reason: from kotlin metadata */
    public TextView mPollingMessageText;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public ImageView ivInfo;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public LinearLayout orderIdLl;

    /* JADX INFO: renamed from: mmRtg, reason: from kotlin metadata */
    public String bankTransactionId;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public TextView tvDateTime;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public ImageView mCrossImg;

    /* JADX INFO: renamed from: pJRO5, reason: from kotlin metadata */
    public LinearLayout mSlabLayout;

    /* JADX INFO: renamed from: pLwVUFgf, reason: from kotlin metadata */
    public Group gpPendingProgress;

    /* JADX INFO: renamed from: pl7gz, reason: from kotlin metadata */
    public TextView amountTv1;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public TextView tvAmountDetail;

    /* JADX INFO: renamed from: qIFPdAS, reason: from kotlin metadata */
    public LinearLayout llDeclaredAsSelf;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public TextView tvWalletTxnId;

    /* JADX INFO: renamed from: qfNLGfG, reason: from kotlin metadata */
    public String netPayableAmountDisplayedValue;

    /* JADX INFO: renamed from: rIHX3, reason: from kotlin metadata */
    public P2bShimmerAnimationLayout p2bStatusShimmerLayout;

    /* JADX INFO: renamed from: rNBr2J6, reason: from kotlin metadata */
    public TextView tvTryAgain;

    /* JADX INFO: renamed from: rVVCuD, reason: from kotlin metadata */
    public boolean showPollingTimer;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public TextView tvCharge;

    /* JADX INFO: renamed from: t6vEnjR, reason: from kotlin metadata */
    public Handler handler;

    /* JADX INFO: renamed from: tEbMphw, reason: from kotlin metadata */
    public TextView tvPendingTitle;

    /* JADX INFO: renamed from: tsE7SX, reason: from kotlin metadata */
    public TextView tvFailureMsg;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public ConstraintLayout SuccessBannerLargeCl;

    /* JADX INFO: renamed from: utI2b6, reason: from kotlin metadata */
    public String displayedBankInfo;

    /* JADX INFO: renamed from: v89owQ, reason: from kotlin metadata */
    public TextView mTvAmountSentToBankLabel;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public Dialog mProgressDialog;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public TextView toTv;

    /* JADX INFO: renamed from: vzUOf, reason: from kotlin metadata */
    public TextView tvFailureTitle;

    /* JADX INFO: renamed from: w8CBmK, reason: from kotlin metadata */
    public TextView mTvProgressText;

    /* JADX INFO: renamed from: x7Pg0Y, reason: from kotlin metadata */
    public TextView mTvLargeBannerTitle;

    /* JADX INFO: renamed from: xDFeab8G, reason: from kotlin metadata */
    public String amountDisplayedValue;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public TextView statusMsgTv;

    /* JADX INFO: renamed from: xKNXp, reason: from kotlin metadata */
    public ProgressBar mProgressTimer;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public TextView tvAmountExcludingCharge;

    /* JADX INFO: renamed from: yTL1Gt, reason: from kotlin metadata */
    public ImageView ivBankLogo;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public TextView tvTotalPaid;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public ConstraintLayout statusBannerCl;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public ConstraintLayout failedTxnDetailContainer;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements SendMoneyToBankDataSource.IJRPaytmBankDataCallback {
        public AAnYcst() {
        }

        @Override // com.paytmbank.walletnew.p2b.data.source.SendMoneyToBankDataSource.IJRPaytmBankDataCallback
        public void onError(PBNetworkCustomError pBNetworkCustomError) {
            androidx.lifecycle.AfGFIA afGFIAKwniG;
            r7 viewModel = AzO4U.this.getViewModel();
            if (viewModel == null || (afGFIAKwniG = viewModel.kwniG()) == null) {
                return;
            }
            afGFIAKwniG.setValue(L6ItbIS.MY3jR.aXYSYCVY(L6ItbIS.ivfTYNl, pBNetworkCustomError, false, 2, null));
        }

        @Override // com.paytmbank.walletnew.p2b.data.source.SendMoneyToBankDataSource.IJRPaytmBankDataCallback
        public void onSuccess(PBNetworkDataModel pBNetworkDataModel) {
            r7 viewModel;
            if (pBNetworkDataModel instanceof PBPGTokenList) {
                String pgToken = P2bListenerProvider.INSTANCE.getP2bInteractionListener().getPgToken((PBPGTokenList) pBNetworkDataModel);
                if (TextUtils.isEmpty(pgToken) || (viewModel = AzO4U.this.getViewModel()) == null) {
                    return;
                }
                r7 viewModel2 = AzO4U.this.getViewModel();
                viewModel.n40GqHTQ(viewModel2 != null ? viewModel2.o8XBpFs() : null, pgToken);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends BottomSheetBehavior.W7Cnq5 {
        public final /* synthetic */ BottomSheetDialog eszJ2B0a;

        public LNd998w(BottomSheetDialog bottomSheetDialog) {
            this.eszJ2B0a = bottomSheetDialog;
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.W7Cnq5
        public void onSlide(View bottomSheet, float f10) {
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            BottomSheetDialog bottomSheetDialog = this.eszJ2B0a;
            if (bottomSheetDialog != null) {
                bottomSheetDialog.cancel();
            }
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.W7Cnq5
        public void onStateChanged(View bottomSheet, int i10) {
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[BhxfkcI.values().length];
            try {
                iArr[BhxfkcI.LOADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BhxfkcI.SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[BhxfkcI.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends ClickableSpan {
        public N1vNRFSd() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            Intrinsics.checkNotNullParameter(widget, "widget");
            FragmentActivity activity = AzO4U.this.getActivity();
            if (activity != null) {
                activity.finish();
            }
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            Intrinsics.checkNotNullParameter(ds2, "ds");
            super.updateDrawState(ds2);
            ds2.setColor(AzO4U.this.getResources().getColor(GOEop.p2b_blue));
            ds2.setUnderlineText(false);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements androidx.lifecycle.RNKsLmd {

        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class MY3jR {
            public static final /* synthetic */ int[] eszJ2B0a;

            static {
                int[] iArr = new int[BhxfkcI.values().length];
                try {
                    iArr[BhxfkcI.SUCCESS.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[BhxfkcI.ERROR.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                eszJ2B0a = iArr;
            }
        }

        public RFQ3AA8() {
        }

        @Override // androidx.lifecycle.RNKsLmd
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onChanged(L6ItbIS l6ItbIS) {
            BhxfkcI bhxfkcIELbhX59K = l6ItbIS != null ? l6ItbIS.eLbhX59K() : null;
            int i10 = bhxfkcIELbhX59K == null ? -1 : MY3jR.eszJ2B0a[bhxfkcIELbhX59K.ordinal()];
            if (i10 == 1) {
                AzO4U.this.awwDYus(l6ItbIS != null ? (LuF0Mbnr) l6ItbIS.eszJ2B0a() : null);
            } else {
                if (i10 != 2) {
                    return;
                }
                AzO4U.this.egPsQi(l6ItbIS != null ? l6ItbIS.aXYSYCVY() : null);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements Runnable {
        public XbU7b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AzO4U.this.zQo6G();
        }
    }

    public AzO4U() {
        P2bListenerProvider.Companion companion = P2bListenerProvider.INSTANCE;
        this.POLLING_TIME_IN_SECONDS = companion.getP2bInteractionListener().getIntFromGtm("w2bPostPayMaxPollingCount", 9) * companion.getP2bInteractionListener().getIntFromGtm("w2bPostPayPollingDuration", 5);
        this.handler = new Handler();
    }

    public static final void aDAs2Wj(BottomSheetDialog bottomSheetDialog, View view) {
        bottomSheetDialog.cancel();
    }

    public static final void bPMWP(AzO4U azO4U, L6ItbIS l6ItbIS) {
        BhxfkcI bhxfkcIELbhX59K = l6ItbIS != null ? l6ItbIS.eLbhX59K() : null;
        int i10 = bhxfkcIELbhX59K == null ? -1 : MY3jR.eszJ2B0a[bhxfkcIELbhX59K.ordinal()];
        if (i10 == 1) {
            azO4U.showProgressBar();
        } else if (i10 == 2) {
            azO4U.iQdQxA((PxxW8Q1) l6ItbIS.eszJ2B0a());
        } else {
            if (i10 != 3) {
                return;
            }
            azO4U.ujRx4Hw0(l6ItbIS.aXYSYCVY());
        }
    }

    public static final void cHqesYC(AzO4U azO4U, PBNetworkDataModel pBNetworkDataModel) {
        azO4U.wfoNLtWI(pBNetworkDataModel);
    }

    public static final void dtqdTx(p497q7.JmXmcSi jmXmcSi, View view) {
        jmXmcSi.dismiss();
    }

    public static final void eKMa02P(BottomSheetBehavior bottomSheetBehavior, AzO4U azO4U, DialogInterface dialogInterface) {
        bottomSheetBehavior.setState(4);
        CLofV.qLLw0g(azO4U.getActivity());
    }

    public static final void eYV4OT(AzO4U azO4U, View view) {
        azO4U.startActivity(new Intent(azO4U.getActivity(), (Class<?>) SendMoneyToBankActivity.class));
        FragmentActivity activity = azO4U.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    private final void hideProgressBar() {
        Dialog dialog;
        if (getActivity() == null) {
            return;
        }
        try {
            Dialog dialog2 = this.mProgressDialog;
            if (dialog2 != null) {
                Boolean boolValueOf = Boolean.valueOf(dialog2.isShowing());
                Intrinsics.checkNotNull(boolValueOf);
                if (!boolValueOf.booleanValue() || (dialog = this.mProgressDialog) == null) {
                    return;
                }
                dialog.dismiss();
            }
        } catch (Exception unused) {
        }
    }

    public static final void k5jtefQd(AzO4U azO4U, AzO4U azO4U2, int i10, Ref.IntRef intRef) {
        FragmentActivity activity = azO4U.getActivity();
        if (activity == null || activity.isFinishing() || activity.isDestroyed() || !azO4U2.isAdded()) {
            return;
        }
        ProgressBar progressBar = azO4U.mProgressTimer;
        if (progressBar != null) {
            progressBar.setProgress(i10 - intRef.element);
        }
        TextView textView = azO4U.mTvProgressText;
        if (textView != null) {
            textView.setText(String.valueOf(intRef.element));
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0098 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x009a  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f5 A[LOOP:0: B:14:0x002e->B:48:0x00f5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:51:0x00fb A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2, types: [android.widget.TextView] */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [android.view.View, android.widget.ImageView] */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [android.widget.TextView] */
    /* JADX WARN: Type inference failed for: r12v5 */
    private final void l67YuttP(final P2BCommissionMetaObject p2BCommissionMetaObject) {
        int size;
        int size2;
        int i10;
        int i11;
        List<FeeDetailsBreakupList> feeDetailsBreakupList = p2BCommissionMetaObject.getFeeDetailsBreakupList();
        if (getView() == null) {
            return;
        }
        View view = getView();
        ViewGroup viewGroup = null;
        LinearLayout linearLayout = view != null ? (LinearLayout) view.findViewById(IN53Wicu.slab_layout) : null;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
        }
        if (feeDetailsBreakupList == null || (size2 = (size = feeDetailsBreakupList.size()) - 1) < 0) {
            return;
        }
        int i12 = 0;
        while (true) {
            FeeDetailsBreakupList feeDetailsBreakupList2 = feeDetailsBreakupList.get(i12);
            if (feeDetailsBreakupList2 == null) {
                return;
            }
            View viewInflate = View.inflate(getContext(), UpCEL.p2b_amount_row, viewGroup);
            ?? r10 = viewInflate != null ? (TextView) viewInflate.findViewById(IN53Wicu.tv_fee_item_label_item) : viewGroup;
            ?? r11 = viewInflate != null ? (ImageView) viewInflate.findViewById(IN53Wicu.iv_info_icon_item) : viewGroup;
            ?? r12 = viewInflate != null ? (TextView) viewInflate.findViewById(IN53Wicu.tv_fee_item) : viewGroup;
            if (i12 == 0) {
                i10 = size;
                if (Double.compare(feeDetailsBreakupList2.getSlabFeePercentage().doubleValue(), 0) != 0) {
                    if (r11 != 0) {
                        r11.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.UHqI2W
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                AzO4U.verQq(this.njNibPNp, p2BCommissionMetaObject, view2);
                            }
                        });
                    }
                }
                i11 = i10;
                if (i11 > 1) {
                    if (r10 != 0) {
                        r10.setText(getString(KOcix7AQ.p2b_fee_with_interest_slab, feeDetailsBreakupList2.getSlabTxnAmount().toString(), feeDetailsBreakupList2.getSlabFeePercentage().toString()));
                    }
                } else if (r10 != 0) {
                    r10.setText(getString(KOcix7AQ.p2b_fee_with_interest_new, feeDetailsBreakupList2.getSlabFeePercentage().toString()));
                }
                if (r12 != 0) {
                    Double slabFeeAmount = feeDetailsBreakupList2.getSlabFeeAmount();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(slabFeeAmount);
                    r12.setText(CLofV.c1pvtY(sb2.toString(), getString(KOcix7AQ.p2b_rupee_prefix)));
                }
                if (linearLayout != null) {
                    linearLayout.addView(viewInflate);
                }
                if (i12 != size2) {
                    return;
                }
                i12++;
                size = i11;
                viewGroup = null;
            } else {
                i10 = size;
            }
            if (r11 != 0) {
                r11.setVisibility(8);
            }
            i11 = i10;
            if (i11 > 1) {
                if (r10 != 0) {
                    r10.setText(getString(KOcix7AQ.p2b_fee_with_interest_slab, feeDetailsBreakupList2.getSlabTxnAmount().toString(), feeDetailsBreakupList2.getSlabFeePercentage().toString()));
                }
            } else if (r10 != 0) {
                r10.setText(getString(KOcix7AQ.p2b_fee_with_interest_new, feeDetailsBreakupList2.getSlabFeePercentage().toString()));
            }
            if (r12 != 0) {
                Double slabFeeAmount2 = feeDetailsBreakupList2.getSlabFeeAmount();
                StringBuilder sb3 = new StringBuilder();
                sb3.append(slabFeeAmount2);
                r12.setText(CLofV.c1pvtY(sb3.toString(), getString(KOcix7AQ.p2b_rupee_prefix)));
            }
            if (linearLayout != null) {
                linearLayout.addView(viewInflate);
            }
            if (i12 != size2) {
                return;
            }
            i12++;
            size = i11;
            viewGroup = null;
        }
    }

    private final void lF33E() {
        androidx.lifecycle.AfGFIA afGFIAKwniG;
        androidx.lifecycle.AfGFIA afGFIAEeGvX4e;
        androidx.lifecycle.AfGFIA afGFIAZqwV0;
        r7 r7Var = this.viewModel;
        if (r7Var != null && (afGFIAZqwV0 = r7Var.zqwV0()) != null) {
            afGFIAZqwV0.observe(getViewLifecycleOwner(), new androidx.lifecycle.RNKsLmd() { // from class: com.paytmbank.walletnew.C6rRTDh
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    AzO4U.cHqesYC(this.njNibPNp, (PBNetworkDataModel) obj);
                }
            });
        }
        r7 r7Var2 = this.viewModel;
        if (r7Var2 != null && (afGFIAEeGvX4e = r7Var2.eeGvX4e()) != null) {
            afGFIAEeGvX4e.observe(getViewLifecycleOwner(), new androidx.lifecycle.RNKsLmd() { // from class: com.paytmbank.walletnew.NqXWPXt
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    AzO4U.bPMWP(this.njNibPNp, (L6ItbIS) obj);
                }
            });
        }
        r7 r7Var3 = this.viewModel;
        if (r7Var3 == null || (afGFIAKwniG = r7Var3.kwniG()) == null) {
            return;
        }
        afGFIAKwniG.observe(getViewLifecycleOwner(), new RFQ3AA8());
    }

    public static final void nZA6mbkU(BottomSheetDialog bottomSheetDialog, View view) {
        bottomSheetDialog.cancel();
    }

    public static /* synthetic */ void oTNo2(AzO4U azO4U, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = "";
        }
        azO4U.eLTtT(str);
    }

    public static final void rVUZ0kT(AzO4U azO4U, AzO4U azO4U2) {
        FragmentActivity activity = azO4U.getActivity();
        if (activity == null || activity.isFinishing() || activity.isDestroyed() || !azO4U2.isAdded()) {
            return;
        }
        azO4U.tGEOvI2();
        r7 r7Var = azO4U.viewModel;
        if (r7Var != null) {
            r7Var.vY04b();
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
        jmXmcSi.eLbhX59K(-1, getString(KOcix7AQ.p2b_ok), new View.OnClickListener() { // from class: com.paytmbank.walletnew.JZ4KMq4i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AzO4U.dtqdTx(jmXmcSi, view);
            }
        });
        jmXmcSi.show();
    }

    private final void showProgressBar() {
        Dialog dialog;
        if (getActivity() == null) {
            return;
        }
        try {
            if (this.mProgressDialog == null) {
                P2BHelper.Companion companion = P2BHelper.INSTANCE;
                FragmentActivity fragmentActivityRequireActivity = requireActivity();
                Intrinsics.checkNotNull(fragmentActivityRequireActivity);
                this.mProgressDialog = companion.getWalletStyleProgressDialog(fragmentActivityRequireActivity);
            }
            Dialog dialog2 = this.mProgressDialog;
            if (dialog2 != null) {
                Boolean boolValueOf = Boolean.valueOf(dialog2.isShowing());
                Intrinsics.checkNotNull(boolValueOf);
                if (boolValueOf.booleanValue() || (dialog = this.mProgressDialog) == null) {
                    return;
                }
                dialog.show();
            }
        } catch (Exception unused) {
        }
    }

    public static final void sxFvHXY(final AzO4U azO4U, final int i10) {
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = i10;
        while (intRef.element > 0 && azO4U.showPollingTimer) {
            azO4U.handler.post(new Runnable() { // from class: com.paytmbank.walletnew.YYBmBDqQ
                @Override // java.lang.Runnable
                public final void run() {
                    AzO4U.k5jtefQd(this.njNibPNp, azO4U, i10, intRef);
                }
            });
            intRef.element--;
            try {
                Thread.sleep(1000L);
            } catch (InterruptedException unused) {
            }
        }
        if (azO4U.showPollingTimer) {
            azO4U.handler.post(new Runnable() { // from class: com.paytmbank.walletnew.Snb3EJ
                @Override // java.lang.Runnable
                public final void run() {
                    AzO4U.rVUZ0kT(this.njNibPNp, azO4U);
                }
            });
        }
    }

    private final void ujRx4Hw0(PBNetworkCustomError error) {
        hideProgressBar();
        if (error == null) {
            showErrorDialog(null);
            return;
        }
        String strValueOf = String.valueOf(error.getStatusCode());
        if (StringsKt.equals("401", strValueOf, true) || StringsKt.equals("403", strValueOf, true) || StringsKt.equals("410", strValueOf, true)) {
            P2bListenerProvider.INSTANCE.getP2bInteractionListener().showSessionTimeoutAlert(getActivity(), null, null, new PBNetworkCustomError(), false, true);
        } else {
            showErrorDialog(error.getAlertMessage());
        }
    }

    public static final void verQq(AzO4U azO4U, P2BCommissionMetaObject p2BCommissionMetaObject, View view) {
        List<FeeDetailsBreakupList> feeDetailsBreakupList = p2BCommissionMetaObject.getFeeDetailsBreakupList();
        Intrinsics.checkNotNullExpressionValue(feeDetailsBreakupList, "getFeeDetailsBreakupList(...)");
        azO4U.zHXKq7(feeDetailsBreakupList);
    }

    public final void a(View view) {
        this.mSlabLayout = view != null ? (LinearLayout) view.findViewById(IN53Wicu.slab_layout) : null;
        this.mCrossImg = view != null ? (ImageView) view.findViewById(IN53Wicu.cross_iv) : null;
        this.statusBannerCl = view != null ? (ConstraintLayout) view.findViewById(IN53Wicu.statusBannerCl) : null;
        this.statusMsgTv = view != null ? (TextView) view.findViewById(IN53Wicu.statusMsgTv) : null;
        this.ivSuccess = view != null ? (ImageView) view.findViewById(IN53Wicu.iv_success) : null;
        this.toTv = view != null ? (TextView) view.findViewById(IN53Wicu.toTv) : null;
        this.tvAmountDetail = view != null ? (TextView) view.findViewById(IN53Wicu.tv_amount_details) : null;
        this.tvAmountInWordsDetal = view != null ? (TextView) view.findViewById(IN53Wicu.amount_in_words_details) : null;
        this.successTxnDetailContainer = view != null ? (ConstraintLayout) view.findViewById(IN53Wicu.successTxnDetailContainer) : null;
        this.pendingTxnDetailContainer = view != null ? (ConstraintLayout) view.findViewById(IN53Wicu.pendingTxnDetailContainer) : null;
        this.failedTxnDetailContainer = view != null ? (ConstraintLayout) view.findViewById(IN53Wicu.failedTxnDetailContainer) : null;
        this.paymentDetailCL = view != null ? (ConstraintLayout) view.findViewById(IN53Wicu.paymentDetailCL) : null;
        this.orderIdLl = view != null ? (LinearLayout) view.findViewById(IN53Wicu.orderIdLl) : null;
        this.tvToSource = view != null ? (TextView) view.findViewById(IN53Wicu.tv_to_source) : null;
        this.tvDeclaredAsSelf = view != null ? (TextView) view.findViewById(IN53Wicu.tv_declared_as_self) : null;
        this.tvAmountExcludingCharge = view != null ? (TextView) view.findViewById(IN53Wicu.tv_amount_excluding_charge) : null;
        this.tvChargeLabel = view != null ? (TextView) view.findViewById(IN53Wicu.paymentChargesTitleTv) : null;
        this.tvCharge = view != null ? (TextView) view.findViewById(IN53Wicu.tv_charge_payable) : null;
        this.tvTotalPaid = view != null ? (TextView) view.findViewById(IN53Wicu.tv_total_paid) : null;
        ImageView imageView = view != null ? (ImageView) view.findViewById(IN53Wicu.iv_info) : null;
        this.ivInfo = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(this);
        }
        this.tvWalletTxnId = view != null ? (TextView) view.findViewById(IN53Wicu.tv_wallet_txn_id) : null;
        this.tvBankTxnId = view != null ? (TextView) view.findViewById(IN53Wicu.tv_bank_txn_id) : null;
        this.tvDateTime = view != null ? (TextView) view.findViewById(IN53Wicu.tv_date_time) : null;
        this.SuccessBannerLargeCl = view != null ? (ConstraintLayout) view.findViewById(IN53Wicu.SuccessBannerLargeCl) : null;
        this.amountInWords2Tv = view != null ? (TextView) view.findViewById(IN53Wicu.amountInWords2Tv) : null;
        TextView textView = view != null ? (TextView) view.findViewById(IN53Wicu.viewDetailTv) : null;
        this.viewDetailTv = textView;
        if (textView != null) {
            textView.setOnClickListener(this);
        }
        this.llPaymentDetails = view != null ? (LinearLayout) view.findViewById(IN53Wicu.ll_payment_details) : null;
        this.amountTv1 = view != null ? (TextView) view.findViewById(IN53Wicu.amountTv1) : null;
        ImageView imageView2 = view != null ? (ImageView) view.findViewById(IN53Wicu.iv_share) : null;
        this.ivShare = imageView2;
        if (imageView2 != null) {
            imageView2.setOnClickListener(this);
        }
        this.tvPendingTitle = view != null ? (TextView) view.findViewById(IN53Wicu.pendingTitleTv) : null;
        this.tvFailureMsg = view != null ? (TextView) view.findViewById(IN53Wicu.failureSubTitleTv) : null;
        this.tvFailureTitle = view != null ? (TextView) view.findViewById(IN53Wicu.failureTitleTv) : null;
        TextView textView2 = view != null ? (TextView) view.findViewById(IN53Wicu.tryAgainTv) : null;
        this.tvTryAgain = textView2;
        if (textView2 != null) {
            textView2.setOnClickListener(this);
        }
        this.llDeclaredAsSelf = view != null ? (LinearLayout) view.findViewById(IN53Wicu.ll_declared_as_self) : null;
        this.p2bStatusShimmerLayout = view != null ? (P2bShimmerAnimationLayout) view.findViewById(IN53Wicu.status_shimmer_layout) : null;
        this.gpPendingProgress = view != null ? (Group) view.findViewById(IN53Wicu.gp_pending_progress) : null;
        this.mTvLargeBannerTitle = view != null ? (TextView) view.findViewById(IN53Wicu.textview1) : null;
        this.mPollingMessageText = view != null ? (TextView) view.findViewById(IN53Wicu.pollingTextMessage) : null;
        this.mClPollingTimer = view != null ? (ConstraintLayout) view.findViewById(IN53Wicu.polling_timer_container) : null;
        this.mProgressTimer = view != null ? (ProgressBar) view.findViewById(IN53Wicu.timerProgressBar) : null;
        this.mTvProgressText = view != null ? (TextView) view.findViewById(IN53Wicu.timerCountTextView) : null;
        this.ivBankLogo = view != null ? (ImageView) view.findViewById(IN53Wicu.iv_bank_icon) : null;
        this.mTvPendingSubtitle = view != null ? (TextView) view.findViewById(IN53Wicu.pendingSubTitleTv) : null;
        this.mTvAmountSentToBankLabel = view != null ? (TextView) view.findViewById(IN53Wicu.tv_amount_sent_to_bank) : null;
        ImageView imageView3 = this.mCrossImg;
        if (imageView3 != null) {
            imageView3.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.ADvy6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    AzO4U.eYV4OT(this.njNibPNp, view2);
                }
            });
        }
    }

    public final void awwDYus(LuF0Mbnr data) {
        net.one97.paytm.P2B.AAnYcst aAnYcstA;
        ArrayList<net.one97.paytm.P2B.RFQ3AA8> txnList;
        k1LND7E1();
        net.one97.paytm.P2B.RFQ3AA8 rfq3aa8 = (data == null || (aAnYcstA = data.a()) == null || (txnList = aAnYcstA.getTxnList()) == null) ? null : txnList.get(0);
        if (rfq3aa8 == null) {
            tGEOvI2();
            return;
        }
        if (TextUtils.isEmpty(rfq3aa8.getMessage()) || !StringsKt.equals(rfq3aa8.getMessage(), "SUCCESS", true)) {
            if (TextUtils.isEmpty(rfq3aa8.getMessage()) || !StringsKt.equals(rfq3aa8.getMessage(), "FAILURE", true)) {
                tGEOvI2();
                return;
            } else {
                oTNo2(this, null, 1, null);
                return;
            }
        }
        ncaY0ovd();
        r7 r7Var = this.viewModel;
        if (r7Var != null) {
            r7Var.pRC4y(r7Var.o8XBpFs());
        }
    }

    public final List catQJwg() {
        try {
            String stringfromGTM = P2bListenerProvider.INSTANCE.getP2bInteractionListener().getStringfromGTM("p2bPostTxnErrorCodeListForAllowLimit", "[\"AL_0007\"]");
            if (TextUtils.isEmpty(stringfromGTM)) {
                return new ArrayList(0);
            }
            String[] strArr = (String[]) new Gson().fromJson(stringfromGTM, String[].class);
            Intrinsics.checkNotNull(strArr);
            return ArraysKt.asList(strArr);
        } catch (Exception unused) {
            return new ArrayList(0);
        }
    }

    public final void dxmdhl6() {
        r7 r7Var;
        if (!isAdded() || (r7Var = this.viewModel) == null) {
            return;
        }
        r7Var.pYrsb();
    }

    public final void eLTtT(String statusCode) {
        String string;
        ConstraintLayout constraintLayout = this.statusBannerCl;
        if (constraintLayout != null) {
            constraintLayout.setBackgroundColor(Color.parseColor("#fd5c5c"));
        }
        TextView textView = this.statusMsgTv;
        if (textView != null) {
            textView.setText(getString(KOcix7AQ.p2b_money_sent_failure));
        }
        ImageView imageView = this.ivSuccess;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        LinearLayout linearLayout = this.llPaymentDetails;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        ConstraintLayout constraintLayout2 = this.paymentDetailCL;
        if (constraintLayout2 != null) {
            constraintLayout2.setVisibility(8);
        }
        ConstraintLayout constraintLayout3 = this.SuccessBannerLargeCl;
        if (constraintLayout3 != null) {
            constraintLayout3.setVisibility(8);
        }
        ConstraintLayout constraintLayout4 = this.successTxnDetailContainer;
        if (constraintLayout4 != null) {
            constraintLayout4.setVisibility(8);
        }
        ConstraintLayout constraintLayout5 = this.pendingTxnDetailContainer;
        if (constraintLayout5 != null) {
            constraintLayout5.setVisibility(8);
        }
        ConstraintLayout constraintLayout6 = this.failedTxnDetailContainer;
        if (constraintLayout6 != null) {
            constraintLayout6.setVisibility(0);
        }
        J7VuS2H j7VuS2H = this.listener;
        if (j7VuS2H != null) {
            j7VuS2H.ivfTYNl(true, false);
        }
        oBgel();
        if (catQJwg().contains(statusCode)) {
            string = getString(KOcix7AQ.p2b_transfer_failed_amount_allowed_limit_title);
        } else {
            r7 r7Var = this.viewModel;
            if (CLofV.eTQUrp(r7Var != null ? r7Var.rOicYIrx() : null)) {
                string = getString(KOcix7AQ.p2b_request_declined);
            } else {
                int i10 = KOcix7AQ.p2b_request_declined_by_bank;
                r7 r7Var2 = this.viewModel;
                string = getString(i10, r7Var2 != null ? r7Var2.rOicYIrx() : null);
            }
        }
        Intrinsics.checkNotNull(string);
        TextView textView2 = this.tvFailureTitle;
        if (textView2 != null) {
            textView2.setText(string);
        }
        TextView textView3 = this.tvFailureMsg;
        if (textView3 != null) {
            textView3.setText(this.statusMessage);
        }
        J7VuS2H j7VuS2H2 = this.listener;
        if (j7VuS2H2 != null) {
            j7VuS2H2.k85yoboL(Boolean.FALSE);
        }
        J7VuS2H j7VuS2H3 = this.listener;
        if (j7VuS2H3 != null) {
            j7VuS2H3.b(false);
        }
    }

    public final void egPsQi(PBNetworkCustomError error) {
        tGEOvI2();
        String string = error != null ? Integer.valueOf(error.getStatusCode()).toString() : null;
        if (StringsKt.equals("401", string, true) || StringsKt.equals("403", string, true) || StringsKt.equals("410", string, true)) {
            P2bListenerProvider.INSTANCE.getP2bInteractionListener().showSessionTimeoutAlert(getActivity(), null, null, new PBNetworkCustomError(), false, true);
        }
    }

    public final void ekiPo() {
        androidx.lifecycle.AfGFIA afGFIAKwniG;
        r7 r7Var = this.viewModel;
        if (r7Var != null && (afGFIAKwniG = r7Var.kwniG()) != null) {
            afGFIAKwniG.setValue(L6ItbIS.MY3jR.zDWsfFRp(L6ItbIS.ivfTYNl, false, 1, null));
        }
        i.eszJ2B0a.aXYSYCVY(getActivity(), new AAnYcst());
    }

    /* JADX INFO: renamed from: fNlKEW8, reason: from getter */
    public final r7 getViewModel() {
        return this.viewModel;
    }

    public final void iQdQxA(PxxW8Q1 data) {
        CkUmZ9 ckUmZ9A;
        hideProgressBar();
        if (!((data == null || (ckUmZ9A = data.a()) == null) ? false : ckUmZ9A.d())) {
            showErrorDialog(null);
            return;
        }
        Intent intent = new Intent(getActivity(), (Class<?>) SendMoneyToBankActivity.class);
        intent.putExtra(p497q7.SFMiYa.P2BStatus, data);
        intent.setFlags(67108864);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.startActivity(intent);
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            activity2.finish();
        }
    }

    public final void ii763sXT(final int totalTimeInSeconds) {
        if (getActivity() == null) {
            return;
        }
        ProgressBar progressBar = this.mProgressTimer;
        if (progressBar != null) {
            progressBar.setMax(totalTimeInSeconds);
        }
        oXxpXY();
        new Thread(new Runnable() { // from class: com.paytmbank.walletnew.MOPaxc
            @Override // java.lang.Runnable
            public final void run() {
                AzO4U.sxFvHXY(this.njNibPNp, totalTimeInSeconds);
            }
        }).start();
    }

    public final void k1LND7E1() {
        if (getActivity() == null) {
            return;
        }
        this.showPollingTimer = false;
        ConstraintLayout constraintLayout = this.mClPollingTimer;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(8);
        }
    }

    public final void kizXFy(TextView mTxnTime, String mTranTime) {
        if (TextUtils.isEmpty(mTranTime)) {
            if (mTxnTime != null) {
                mTxnTime.setText(p497q7.Lx1jI.wZvYQ(Long.valueOf(System.currentTimeMillis()), "hh:mm a, dd MMM yyyy"));
            }
        } else if (mTxnTime != null) {
            mTxnTime.setText(p497q7.Lx1jI.hLnhOuCL(mTranTime, "yyyy-MM-dd HH:mm:ss", "hh:mm a, dd MMM yyyy"));
        }
    }

    public final void mEx3H() {
        r7 r7Var = this.viewModel;
        String strLRish = r7Var != null ? r7Var.lRish() : null;
        int i10 = KOcix7AQ.p2b_rupee_prefix;
        this.amountDisplayedValue = CLofV.c1pvtY(strLRish, getString(i10));
        r7 r7Var2 = this.viewModel;
        this.interestAmountDisplayedValue = CLofV.c1pvtY(String.valueOf(r7Var2 != null ? r7Var2.kYt7w() : null), getString(i10));
        r7 r7Var3 = this.viewModel;
        this.netPayableAmountDisplayedValue = CLofV.c1pvtY(r7Var3 != null ? r7Var3.rJZoEBN() : null, getString(i10));
        int i11 = KOcix7AQ.p2b_rupees_only;
        r7 r7Var4 = this.viewModel;
        this.amountInWords = getString(i11, CLofV.dUI84(r7Var4 != null ? r7Var4.lRish() : null));
        String string = getString(KOcix7AQ.p2b_acc_number_initial, "");
        r7 r7Var5 = this.viewModel;
        String strROicYIrx = r7Var5 != null ? r7Var5.rOicYIrx() : null;
        r7 r7Var6 = this.viewModel;
        this.displayedBankInfo = CLofV.zPJpxWz(string, strROicYIrx, r7Var6 != null ? r7Var6.lAA5v0F() : null, 4, 2);
    }

    public final void ncaY0ovd() {
        P2bShimmerAnimationLayout p2bShimmerAnimationLayout;
        J7VuS2H j7VuS2H = this.listener;
        if (j7VuS2H != null) {
            j7VuS2H.ivfTYNl(false, false);
        }
        LinearLayout linearLayout = this.llPaymentDetails;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        ConstraintLayout constraintLayout = this.SuccessBannerLargeCl;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(0);
        }
        Context context = getContext();
        if (context != null && (p2bShimmerAnimationLayout = this.p2bStatusShimmerLayout) != null) {
            p2bShimmerAnimationLayout.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, GOEop.p2b_status_green));
        }
        TextView textView = this.amountTv1;
        if (textView != null) {
            textView.setText(this.amountDisplayedValue);
        }
        TextView textView2 = this.amountInWords2Tv;
        if (textView2 != null) {
            textView2.setText(this.amountInWords);
        }
        J7VuS2H j7VuS2H2 = this.listener;
        if (j7VuS2H2 != null) {
            j7VuS2H2.k85yoboL(Boolean.FALSE);
        }
        P2bShimmerAnimationLayout p2bShimmerAnimationLayout2 = this.p2bStatusShimmerLayout;
        if (p2bShimmerAnimationLayout2 != null) {
            p2bShimmerAnimationLayout2.aXYSYCVY();
        }
        Group group = this.gpPendingProgress;
        if (group != null) {
            group.setVisibility(0);
        }
        J7VuS2H j7VuS2H3 = this.listener;
        if (j7VuS2H3 != null) {
            j7VuS2H3.b(false);
        }
        TextView textView3 = this.mTvLargeBannerTitle;
        if (textView3 != null) {
            textView3.setText(getString(KOcix7AQ.p2b_money_sen_sucessfully));
        }
    }

    public final void oBgel() {
        Boolean boolFxjjp3L;
        PxxW8Q1 pxxW8Q1EGN7m5;
        CkUmZ9 ckUmZ9A;
        P2BCommissionMetaObject p2BCommissionMetaObjectB;
        TextView textView = this.toTv;
        if (textView != null) {
            int i10 = KOcix7AQ.p2b_to_name;
            r7 r7Var = this.viewModel;
            textView.setText(getString(i10, r7Var != null ? r7Var.nTsRtF9() : null));
        }
        TextView textView2 = this.tvAmountDetail;
        if (textView2 != null) {
            textView2.setText(this.amountDisplayedValue);
        }
        TextView textView3 = this.tvToSource;
        if (textView3 != null) {
            textView3.setText(this.displayedBankInfo);
        }
        TextView textView4 = this.tvAmountInWordsDetal;
        if (textView4 != null) {
            textView4.setText(this.amountInWords);
        }
        TextView textView5 = this.tvAmountExcludingCharge;
        if (textView5 != null) {
            textView5.setText(this.amountDisplayedValue);
        }
        TextView textView6 = this.tvTotalPaid;
        if (textView6 != null) {
            textView6.setText(this.netPayableAmountDisplayedValue);
        }
        r7 r7Var2 = this.viewModel;
        if (r7Var2 != null && (pxxW8Q1EGN7m5 = r7Var2.eGN7m5()) != null && (ckUmZ9A = pxxW8Q1EGN7m5.a()) != null && (p2BCommissionMetaObjectB = ckUmZ9A.b()) != null) {
            l67YuttP(p2BCommissionMetaObjectB);
        }
        if (TextUtils.isEmpty(this.walletTransactionID)) {
            TextView textView7 = this.tvWalletTxnId;
            if (textView7 != null) {
                textView7.setVisibility(8);
            }
        } else {
            TextView textView8 = this.tvWalletTxnId;
            if (textView8 != null) {
                textView8.setVisibility(0);
            }
            TextView textView9 = this.tvWalletTxnId;
            if (textView9 != null) {
                textView9.setText(getString(KOcix7AQ.p2b_wallet_tran_id, this.walletTransactionID));
            }
        }
        if (TextUtils.isEmpty(this.bankTransactionId)) {
            TextView textView10 = this.tvBankTxnId;
            if (textView10 != null) {
                textView10.setVisibility(8);
            }
        } else {
            TextView textView11 = this.tvBankTxnId;
            if (textView11 != null) {
                textView11.setVisibility(0);
            }
            TextView textView12 = this.tvBankTxnId;
            if (textView12 != null) {
                textView12.setText(getString(KOcix7AQ.p2b_bank_txn_id, this.bankTransactionId));
            }
        }
        r7 r7Var3 = this.viewModel;
        if (r7Var3 != null && (boolFxjjp3L = r7Var3.fxjjp3L()) != null) {
            if (boolFxjjp3L.booleanValue()) {
                LinearLayout linearLayout = this.llDeclaredAsSelf;
                if (linearLayout != null) {
                    linearLayout.setVisibility(0);
                }
            } else {
                LinearLayout linearLayout2 = this.llDeclaredAsSelf;
                if (linearLayout2 != null) {
                    linearLayout2.setVisibility(8);
                }
            }
        }
        r7 r7Var4 = this.viewModel;
        if (TextUtils.isEmpty(r7Var4 != null ? r7Var4.rOicYIrx() : null)) {
            TextView textView13 = this.mTvAmountSentToBankLabel;
            if (textView13 != null) {
                textView13.setText(getString(KOcix7AQ.p2b_amount_sent_to_bank, getString(KOcix7AQ.p2b_default_bank_txt)));
            }
        } else {
            TextView textView14 = this.mTvAmountSentToBankLabel;
            if (textView14 != null) {
                int i11 = KOcix7AQ.p2b_amount_sent_to_bank;
                r7 r7Var5 = this.viewModel;
                textView14.setText(getString(i11, r7Var5 != null ? r7Var5.rOicYIrx() : null));
            }
        }
        TextView textView15 = this.tvDateTime;
        r7 r7Var6 = this.viewModel;
        kizXFy(textView15, r7Var6 != null ? r7Var6.gUh8W() : null);
    }

    public final void oXxpXY() {
        TextView textView;
        if (getActivity() == null || (textView = this.mPollingMessageText) == null) {
            return;
        }
        textView.setText(getString(KOcix7AQ.p2b_polling_payment_request_text));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (context instanceof J7VuS2H) {
            this.listener = (J7VuS2H) context;
        }
        J7VuS2H j7VuS2H = this.listener;
        if (j7VuS2H != null) {
            j7VuS2H.pv6OM(this);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v10) {
        Integer numValueOf = v10 != null ? Integer.valueOf(v10.getId()) : null;
        int i10 = IN53Wicu.viewDetailTv;
        if (numValueOf != null && numValueOf.intValue() == i10) {
            yhZm6();
            return;
        }
        int i11 = IN53Wicu.iv_share;
        if (numValueOf != null && numValueOf.intValue() == i11) {
            J7VuS2H j7VuS2H = this.listener;
            if (j7VuS2H != null) {
                j7VuS2H.shareScreen();
                return;
            }
            return;
        }
        int i12 = IN53Wicu.tryAgainTv;
        if (numValueOf != null && numValueOf.intValue() == i12) {
            dxmdhl6();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(UpCEL.p2b_fragment_post_detail_view, container, false);
        a(viewInflate);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        r7 r7Var;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            androidx.lifecycle.KpPYc30.MY3jR.C0606MY3jR c0606MY3jR = androidx.lifecycle.KpPYc30.MY3jR.Companion;
            Application application = activity.getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
            r7Var = (r7) new androidx.lifecycle.KpPYc30(activity, c0606MY3jR.eszJ2B0a(application)).eszJ2B0a(r7.class);
        } else {
            r7Var = null;
        }
        this.viewModel = r7Var;
        mEx3H();
        lF33E();
    }

    public final void tGEOvI2() {
        ConstraintLayout constraintLayout = this.statusBannerCl;
        if (constraintLayout != null) {
            constraintLayout.setBackgroundColor(Color.parseColor("#ffa000"));
        }
        TextView textView = this.statusMsgTv;
        if (textView != null) {
            textView.setText(getString(KOcix7AQ.p2b_money_sent_pending));
        }
        ImageView imageView = this.ivSuccess;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        LinearLayout linearLayout = this.llPaymentDetails;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        ConstraintLayout constraintLayout2 = this.paymentDetailCL;
        if (constraintLayout2 != null) {
            constraintLayout2.setVisibility(0);
        }
        ConstraintLayout constraintLayout3 = this.SuccessBannerLargeCl;
        if (constraintLayout3 != null) {
            constraintLayout3.setVisibility(8);
        }
        ConstraintLayout constraintLayout4 = this.successTxnDetailContainer;
        if (constraintLayout4 != null) {
            constraintLayout4.setVisibility(8);
        }
        ConstraintLayout constraintLayout5 = this.pendingTxnDetailContainer;
        if (constraintLayout5 != null) {
            constraintLayout5.setVisibility(0);
        }
        ConstraintLayout constraintLayout6 = this.failedTxnDetailContainer;
        if (constraintLayout6 != null) {
            constraintLayout6.setVisibility(8);
        }
        J7VuS2H j7VuS2H = this.listener;
        if (j7VuS2H != null) {
            j7VuS2H.ivfTYNl(true, false);
        }
        oBgel();
        r7 r7Var = this.viewModel;
        if (CLofV.eTQUrp(r7Var != null ? r7Var.rOicYIrx() : null)) {
            TextView textView2 = this.tvPendingTitle;
            if (textView2 != null) {
                textView2.setText(getString(KOcix7AQ.p2b_confirmation_pending_from_bank, getString(KOcix7AQ.p2b_default_bank_txt)));
            }
        } else {
            TextView textView3 = this.tvPendingTitle;
            if (textView3 != null) {
                int i10 = KOcix7AQ.p2b_confirmation_pending_from_bank;
                r7 r7Var2 = this.viewModel;
                textView3.setText(getString(i10, r7Var2 != null ? r7Var2.rOicYIrx() : null));
            }
        }
        J7VuS2H j7VuS2H2 = this.listener;
        if (j7VuS2H2 != null) {
            j7VuS2H2.k85yoboL(Boolean.FALSE);
        }
        J7VuS2H j7VuS2H3 = this.listener;
        if (j7VuS2H3 != null) {
            j7VuS2H3.b(false);
        }
        r7 r7Var3 = this.viewModel;
        CLofV.uYRSwDm(getContext(), this.ivBankLogo, r7Var3 != null ? r7Var3.m8rcW6() : null);
        TextView textView4 = this.mTvPendingSubtitle;
        if (textView4 != null) {
            textView4.setText(getString(KOcix7AQ.p2b_pending_message, this.netPayableAmountDisplayedValue));
        }
    }

    @Override // com.paytmbank.walletnew.C7hy1o
    public void v8p4FNN() {
        ncaY0ovd();
    }

    public final boolean wPmIc() {
        androidx.lifecycle.AfGFIA afGFIAKwniG;
        L6ItbIS l6ItbIS;
        BhxfkcI bhxfkcIELbhX59K;
        r7 r7Var = this.viewModel;
        return (r7Var == null || (afGFIAKwniG = r7Var.kwniG()) == null || (l6ItbIS = (L6ItbIS) afGFIAKwniG.getValue()) == null || (bhxfkcIELbhX59K = l6ItbIS.eLbhX59K()) == null || bhxfkcIELbhX59K != BhxfkcI.LOADING) ? false : true;
    }

    public final void wfoNLtWI(PBNetworkDataModel mData) {
        String strC;
        if (mData != null) {
            if (mData instanceof Ln4GY) {
                Ln4GY ln4GY = (Ln4GY) mData;
                CJRSendMoneyResponse cJRSendMoneyResponseA = ln4GY.a();
                this.statusMessage = ln4GY.d();
                this.paymentStatus = ln4GY.b();
                strC = ln4GY.c();
                if (cJRSendMoneyResponseA != null) {
                    this.walletTransactionID = cJRSendMoneyResponseA.getwalletSysTransactionID();
                    this.bankTransactionId = cJRSendMoneyResponseA.getBankTransactionId();
                }
            } else if (mData instanceof M5kWDf) {
                M5kWDf m5kWDf = (M5kWDf) mData;
                CJRSendMoneyResponse cJRSendMoneyResponseA2 = m5kWDf.a();
                this.statusMessage = m5kWDf.d();
                this.paymentStatus = m5kWDf.b();
                strC = m5kWDf.c();
                if (cJRSendMoneyResponseA2 != null) {
                    this.walletTransactionID = cJRSendMoneyResponseA2.getwalletSysTransactionID();
                    this.bankTransactionId = cJRSendMoneyResponseA2.getBankTransactionId();
                }
            } else {
                strC = "";
            }
            r7 r7Var = this.viewModel;
            if (r7Var != null) {
                r7Var.hOufK(this.walletTransactionID);
            }
            r7 r7Var2 = this.viewModel;
            if (r7Var2 != null) {
                r7Var2.t6NhO2(this.bankTransactionId);
            }
            tGEOvI2();
            if (TextUtils.isEmpty(this.paymentStatus)) {
                return;
            }
            if (StringsKt.equals$default(this.paymentStatus, "PENDING", false, 2, null)) {
                if (TextUtils.isEmpty(this.walletTransactionID)) {
                    tGEOvI2();
                    return;
                } else {
                    zECWbFJ();
                    return;
                }
            }
            if (StringsKt.equals$default(this.paymentStatus, "FAILURE", false, 2, null)) {
                eLTtT(strC);
                return;
            }
            r7 r7Var3 = this.viewModel;
            if (r7Var3 != null) {
                r7Var3.pRC4y(r7Var3.o8XBpFs());
            }
            ncaY0ovd();
        }
    }

    public final void yhZm6() {
        ConstraintLayout constraintLayout = this.statusBannerCl;
        if (constraintLayout != null) {
            constraintLayout.setBackgroundColor(Color.parseColor("#21c17a"));
        }
        TextView textView = this.statusMsgTv;
        if (textView != null) {
            textView.setText(getString(KOcix7AQ.p2b_money_sen_sucessfully));
        }
        ImageView imageView = this.ivSuccess;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        LinearLayout linearLayout = this.llPaymentDetails;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        ConstraintLayout constraintLayout2 = this.paymentDetailCL;
        if (constraintLayout2 != null) {
            constraintLayout2.setVisibility(0);
        }
        ConstraintLayout constraintLayout3 = this.SuccessBannerLargeCl;
        if (constraintLayout3 != null) {
            constraintLayout3.setVisibility(8);
        }
        ConstraintLayout constraintLayout4 = this.successTxnDetailContainer;
        if (constraintLayout4 != null) {
            constraintLayout4.setVisibility(0);
        }
        ConstraintLayout constraintLayout5 = this.pendingTxnDetailContainer;
        if (constraintLayout5 != null) {
            constraintLayout5.setVisibility(8);
        }
        ConstraintLayout constraintLayout6 = this.failedTxnDetailContainer;
        if (constraintLayout6 != null) {
            constraintLayout6.setVisibility(8);
        }
        oBgel();
        J7VuS2H j7VuS2H = this.listener;
        if (j7VuS2H != null) {
            j7VuS2H.ivfTYNl(true, true);
        }
        J7VuS2H j7VuS2H2 = this.listener;
        if (j7VuS2H2 != null) {
            j7VuS2H2.k85yoboL(Boolean.TRUE);
        }
        J7VuS2H j7VuS2H3 = this.listener;
        if (j7VuS2H3 != null) {
            j7VuS2H3.b(false);
        }
    }

    public final void zECWbFJ() {
        P2bShimmerAnimationLayout p2bShimmerAnimationLayout;
        J7VuS2H j7VuS2H = this.listener;
        if (j7VuS2H != null) {
            j7VuS2H.ivfTYNl(false, false);
        }
        LinearLayout linearLayout = this.llPaymentDetails;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        ConstraintLayout constraintLayout = this.SuccessBannerLargeCl;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(0);
        }
        Context context = getContext();
        if (context != null && (p2bShimmerAnimationLayout = this.p2bStatusShimmerLayout) != null) {
            p2bShimmerAnimationLayout.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, GOEop.p2b_color_ffa400));
        }
        P2bShimmerAnimationLayout p2bShimmerAnimationLayout2 = this.p2bStatusShimmerLayout;
        if (p2bShimmerAnimationLayout2 != null) {
            p2bShimmerAnimationLayout2.eszJ2B0a();
        }
        TextView textView = this.amountTv1;
        if (textView != null) {
            textView.setText(this.amountDisplayedValue);
        }
        TextView textView2 = this.amountInWords2Tv;
        if (textView2 != null) {
            textView2.setText(this.amountInWords);
        }
        J7VuS2H j7VuS2H2 = this.listener;
        if (j7VuS2H2 != null) {
            j7VuS2H2.k85yoboL(Boolean.FALSE);
        }
        Group group = this.gpPendingProgress;
        if (group != null) {
            group.setVisibility(8);
        }
        new Handler().post(new XbU7b());
        ekiPo();
        J7VuS2H j7VuS2H3 = this.listener;
        if (j7VuS2H3 != null) {
            j7VuS2H3.b(true);
        }
        TextView textView3 = this.mTvLargeBannerTitle;
        if (textView3 != null) {
            textView3.setText(getString(KOcix7AQ.p2b_pending_processing));
        }
    }

    public final void zHXKq7(List feeDetailsBreakupLists) {
        Double dLJEvO;
        Intrinsics.checkNotNullParameter(feeDetailsBreakupLists, "feeDetailsBreakupLists");
        r7 r7Var = this.viewModel;
        String strIvfTYNl = (r7Var == null || (dLJEvO = r7Var.lJEvO()) == null) ? null : CLofV.ivfTYNl(dLJEvO.doubleValue());
        CLofV.qLLw0g(getActivity());
        View viewInflate = getLayoutInflater().inflate(UpCEL.p2b_informatory_popup, (ViewGroup) null);
        Context context = getContext();
        final BottomSheetDialog bottomSheetDialog = context != null ? new BottomSheetDialog(context, G3aFYR0.p2bAppBottomSheetDialogTheme) : null;
        if (bottomSheetDialog != null) {
            bottomSheetDialog.setContentView(viewInflate);
        }
        Object parent = viewInflate.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
        final BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from((View) parent);
        Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "from(...)");
        if (bottomSheetDialog != null) {
            bottomSheetDialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.paytmbank.walletnew.Ktngtl
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    AzO4U.eKMa02P(bottomSheetBehaviorFrom, this, dialogInterface);
                }
            });
        }
        bottomSheetBehaviorFrom.setBottomSheetCallback(new LNd998w(bottomSheetDialog));
        bottomSheetBehaviorFrom.setState(3);
        bottomSheetBehaviorFrom.setPeekHeight(p497q7.Lx1jI.leZeY(getActivity()));
        Window window = bottomSheetDialog != null ? bottomSheetDialog.getWindow() : null;
        Intrinsics.checkNotNull(window);
        window.setSoftInputMode(16);
        if (bottomSheetDialog != null) {
            bottomSheetDialog.show();
        }
        int i10 = IN53Wicu.iv_cross;
        viewInflate.findViewById(i10).setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.JEBZG
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AzO4U.nZA6mbkU(bottomSheetDialog, view);
            }
        });
        viewInflate.findViewById(IN53Wicu.tv_i_understand).setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.ArYew
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AzO4U.aDAs2Wj(bottomSheetDialog, view);
            }
        });
        TextView textView = (TextView) viewInflate.findViewById(IN53Wicu.tv_title);
        TextView textView2 = (TextView) viewInflate.findViewById(IN53Wicu.tv_info_via_money_transfer);
        TextView textView3 = (TextView) viewInflate.findViewById(IN53Wicu.tv_pop_up_text);
        TextView textView4 = (TextView) viewInflate.findViewById(IN53Wicu.tv_rbi_guideline);
        ImageView imageView = (ImageView) viewInflate.findViewById(IN53Wicu.iv_transfer_flow);
        ImageView imageView2 = (ImageView) viewInflate.findViewById(i10);
        imageView2.setColorFilter(imageView2.getContext().getColor(GOEop.icon_dark_medium_emphasis), PorterDuff.Mode.SRC_IN);
        if (feeDetailsBreakupLists.size() > 1) {
            textView.setText(getString(KOcix7AQ.p2b_slab_heading));
            textView4.setText(com.paytmbank.walletnew.utilitycommon.N1vNRFSd.eszJ2B0a.eszJ2B0a(getContext(), feeDetailsBreakupLists));
        } else {
            textView.setText(getString(KOcix7AQ.p2b_interest_charge, strIvfTYNl));
            textView4.setText(getString(KOcix7AQ.p2b_rbi_guideline, strIvfTYNl));
        }
        textView3.setVisibility(8);
        textView4.setVisibility(0);
        textView2.setVisibility(0);
        imageView.setVisibility(0);
        try {
            int i11 = KOcix7AQ.p2b_recommend_via_money_transfer;
            String string = getString(i11);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            SpannableString spannableString = new SpannableString(string);
            String string2 = getString(KOcix7AQ.p2b_money_transfer);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            int iIndexOf$default = StringsKt.indexOf$default((CharSequence) string, string2, 0, false, 6, (Object) null);
            if (iIndexOf$default > 0) {
                spannableString.setSpan(new N1vNRFSd(), iIndexOf$default, getString(i11).length(), 33);
                textView2.setMovementMethod(LinkMovementMethod.getInstance());
            }
            textView2.setText(spannableString);
        } catch (Exception unused) {
        }
    }

    public final void zQo6G() {
        if (getActivity() == null || this.showPollingTimer || !wPmIc()) {
            return;
        }
        this.showPollingTimer = true;
        ConstraintLayout constraintLayout = this.mClPollingTimer;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(0);
        }
        ii763sXT(this.POLLING_TIME_IN_SECONDS);
    }
}
