package V9;

import Z9.Ic4QO;
import Z9.KeEzd6Yp;
import Z9.N5qkh45;
import Z9.Ncz6mJ;
import android.app.Activity;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.ViewFlipper;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.exoplayer2.WRf.SMGb;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.firebase.remoteconfig.ktx.rt.DxFIWmn;
import com.google.gson.Gson;
import com.paytm.android.pd.common.activities.Gje.fhlIYZ;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import klo.yui.bnm.NativeInteractor;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.concurrent.ThreadsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.utils.SFConstants;
import p021ai.protectt.app.security.R;
import p021ai.protectt.app.security.attestation.RkpDetection;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.AppProtecttInteractor;
import p021ai.protectt.app.security.main.AppProtecttInteractorContract;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.AdaptiveConfigResponse;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.ChannelDetails;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.InstalledAppMetaData;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Language;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Response;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class CuakH3s9 {
    public static Button aNB31q;
    public static xu.N1vNRFSd ajI4U;
    public static xu.N1vNRFSd akPTh9t;
    public static KpPYc30 ax4dV;
    public static xu.N1vNRFSd baBvqf;
    public static Button bsO5Vo;
    public static RecyclerView bzHsCEa;
    public static Button c1pvtY;
    public static TextView ceTXybVl;
    public static xu.N1vNRFSd cn2fu;
    public static TextView d3penA;
    public static BottomSheetDialog dUI84;
    public static xu.N1vNRFSd dhljW;
    public static xu.N1vNRFSd e13FQ6;
    public static RadioGroup eImdmIyv;
    public static RadioButton eTQUrp;
    public static TextView egsKh;
    public static TextView f4bPf;
    public static ConstraintLayout fIz14cTt;
    public static CardView fk0tr;
    public static CardView gA0EO;
    public static TextView gOqrBax;
    public static xu.N1vNRFSd gbFHS2;
    public static TextView hOK23P5;
    public static xu.N1vNRFSd htsFy;
    public static xu.N1vNRFSd iQPti;
    public static BottomSheetDialog ivfTYNl;
    public static Button jAM6dcNA;
    public static RecyclerView jNLC3lHE;
    public static TextView jdF33N;
    public static CardView kOOHmYh;
    public static TextView m7KrVcu;
    public static RadioButton mK94T;
    public static CardView mTWLV;
    public static TextView myMyVU;
    public static CheckBox n84TFkA9;
    public static CheckBox nyeBEo;
    public static xu.N1vNRFSd oFBLnx7;
    public static xu.N1vNRFSd oqgjooY;
    public static BottomSheetDialog osx7Pl0E;
    public static ImageView oyaOvpOs;
    public static xu.N1vNRFSd pXVfQS;
    public static HicDZW q1ORKN;
    public static xu.N1vNRFSd qCP0O;
    public static CheckBox rJCQt16;
    public static CuakH3s9 rjljd6i;
    public static TextView rrOpSI;
    public static TextView rtsRj;
    public static Button sMxPLer;
    public static Button sVizei;
    public static CheckBox sgXstV;
    public static xu.N1vNRFSd supclA;
    public static CardView uTIfLNK0;
    public static ConstraintLayout uYRSwDm;
    public static CardView wZvYQ;
    public static RecyclerView wtGiK9b;
    public static xu.N1vNRFSd yRhi0ouT;
    public static Button ydGaB1bU;
    public static Button yiLiUsMh;
    public static ViewFlipper yxejkub;
    public static CardView z3luKc;
    public static RecyclerView zDWsfFRp;
    public static Response zgyCN88q;
    public static xu.N1vNRFSd zlPyDfl;
    public final Map aXYSYCVY;
    public View eszJ2B0a;
    public static final ArrayList eLbhX59K = new ArrayList();
    public static final HashMap oZ7qYn = new HashMap();
    public static final ArrayList zPJpxWz = new ArrayList();
    public static final ArrayList qLLw0g = new ArrayList();
    public static final ArrayList rCZ0V = new ArrayList();
    public static final ArrayList pGHyP = new ArrayList();

    public CuakH3s9() {
        rjljd6i = this;
        this.aXYSYCVY = MapsKt.mapOf(TuplesKt.to("ap_white", Integer.valueOf(Color.parseColor("#FFFFFFFF"))), TuplesKt.to("ap_blue", Integer.valueOf(Color.parseColor("#004880"))), TuplesKt.to("ap_gray", Integer.valueOf(Color.parseColor("#808080"))), TuplesKt.to("ap_appNameTextColor", Integer.valueOf(Color.parseColor("#000000"))));
    }

    /* JADX WARN: Code duplicated, block: B:405:0x08ef A[Catch: Exception -> 0x0939, TryCatch #1 {Exception -> 0x0939, blocks: (B:3:0x0012, B:5:0x0016, B:7:0x001f, B:8:0x0027, B:16:0x0186, B:19:0x020f, B:20:0x0213, B:23:0x0220, B:24:0x0224, B:27:0x0231, B:28:0x0235, B:30:0x024e, B:31:0x0251, B:33:0x0264, B:34:0x0267, B:36:0x0277, B:37:0x027a, B:39:0x028a, B:40:0x028d, B:42:0x02a6, B:44:0x02ac, B:47:0x02b5, B:48:0x02b9, B:50:0x02c9, B:52:0x02cf, B:55:0x02d8, B:56:0x02dc, B:58:0x02ec, B:60:0x02f2, B:63:0x02fb, B:64:0x02ff, B:66:0x030f, B:68:0x0315, B:70:0x031c, B:71:0x0322, B:74:0x033e, B:75:0x0342, B:77:0x034d, B:78:0x0353, B:80:0x035e, B:81:0x0364, B:86:0x0392, B:89:0x03ad, B:91:0x03b1, B:92:0x03b5, B:94:0x03bc, B:95:0x03c0, B:97:0x03c8, B:98:0x03cc, B:100:0x03d4, B:101:0x03d8, B:103:0x03df, B:104:0x03e3, B:106:0x03ee, B:107:0x03f2, B:173:0x053a, B:177:0x0543, B:179:0x054b, B:181:0x054f, B:182:0x0553, B:414:0x0911, B:416:0x0918, B:418:0x091e, B:420:0x092e, B:183:0x0561, B:188:0x0570, B:194:0x0581, B:205:0x05ae, B:216:0x05db, B:227:0x0609, B:238:0x0638, B:249:0x0665, B:260:0x0694, B:271:0x06c3, B:282:0x06f2, B:293:0x0721, B:304:0x0750, B:315:0x077f, B:326:0x07ae, B:337:0x07dd, B:348:0x080a, B:359:0x0839, B:370:0x0866, B:381:0x0893, B:392:0x08bf, B:395:0x08c6, B:397:0x08ce, B:399:0x08d6, B:401:0x08da, B:402:0x08de, B:384:0x089a, B:386:0x08a2, B:388:0x08aa, B:390:0x08ae, B:391:0x08b2, B:373:0x086d, B:375:0x0875, B:377:0x087d, B:379:0x0881, B:380:0x0885, B:362:0x0840, B:364:0x0848, B:366:0x0850, B:368:0x0854, B:369:0x0858, B:351:0x0811, B:353:0x0819, B:355:0x0823, B:357:0x0827, B:358:0x082b, B:340:0x07e4, B:342:0x07ec, B:344:0x07f4, B:346:0x07f8, B:347:0x07fc, B:329:0x07b5, B:331:0x07bd, B:333:0x07c7, B:335:0x07cb, B:336:0x07cf, B:318:0x0786, B:320:0x078e, B:322:0x0798, B:324:0x079c, B:325:0x07a0, B:307:0x0757, B:309:0x075f, B:311:0x0769, B:313:0x076d, B:314:0x0771, B:296:0x0728, B:298:0x0730, B:300:0x073a, B:302:0x073e, B:303:0x0742, B:285:0x06f9, B:287:0x0701, B:289:0x070b, B:291:0x070f, B:292:0x0713, B:274:0x06ca, B:276:0x06d2, B:278:0x06dc, B:280:0x06e0, B:281:0x06e4, B:263:0x069b, B:265:0x06a3, B:267:0x06ad, B:269:0x06b1, B:270:0x06b5, B:252:0x066c, B:254:0x0674, B:256:0x067e, B:258:0x0682, B:259:0x0686, B:241:0x063f, B:243:0x0647, B:245:0x064f, B:247:0x0653, B:248:0x0657, B:230:0x0610, B:232:0x0618, B:234:0x0622, B:236:0x0626, B:237:0x062a, B:219:0x05e2, B:221:0x05e9, B:223:0x05f3, B:225:0x05f7, B:226:0x05fb, B:208:0x05b5, B:210:0x05bd, B:212:0x05c5, B:214:0x05c9, B:215:0x05cd, B:197:0x0588, B:199:0x0590, B:201:0x0598, B:203:0x059c, B:204:0x05a0, B:191:0x0577, B:403:0x08eb, B:405:0x08ef, B:407:0x08f3, B:408:0x08f7, B:410:0x0901, B:413:0x090c, B:412:0x0907, B:186:0x0568, B:108:0x0404, B:110:0x0408, B:111:0x040c, B:113:0x0439, B:114:0x043d, B:116:0x045b, B:117:0x045f, B:119:0x0465, B:121:0x0469, B:122:0x046d, B:124:0x0473, B:126:0x0477, B:127:0x047b, B:129:0x0485, B:131:0x0489, B:132:0x048d, B:140:0x04b3, B:142:0x04ba, B:143:0x04be, B:145:0x04c6, B:146:0x04ca, B:148:0x04d3, B:149:0x04d7, B:151:0x04de, B:152:0x04e2, B:154:0x04ea, B:155:0x04ee, B:157:0x04f5, B:158:0x04f9, B:160:0x0501, B:161:0x0505, B:133:0x0491, B:135:0x0495, B:136:0x0499, B:138:0x04a6, B:139:0x04aa, B:162:0x050d, B:165:0x0513, B:166:0x0517, B:168:0x051e, B:169:0x0522, B:171:0x052e, B:172:0x0532, B:85:0x037f, B:15:0x0177, B:82:0x0377, B:10:0x0163, B:12:0x016e), top: B:427:0x0012, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:407:0x08f3 A[Catch: Exception -> 0x0939, TryCatch #1 {Exception -> 0x0939, blocks: (B:3:0x0012, B:5:0x0016, B:7:0x001f, B:8:0x0027, B:16:0x0186, B:19:0x020f, B:20:0x0213, B:23:0x0220, B:24:0x0224, B:27:0x0231, B:28:0x0235, B:30:0x024e, B:31:0x0251, B:33:0x0264, B:34:0x0267, B:36:0x0277, B:37:0x027a, B:39:0x028a, B:40:0x028d, B:42:0x02a6, B:44:0x02ac, B:47:0x02b5, B:48:0x02b9, B:50:0x02c9, B:52:0x02cf, B:55:0x02d8, B:56:0x02dc, B:58:0x02ec, B:60:0x02f2, B:63:0x02fb, B:64:0x02ff, B:66:0x030f, B:68:0x0315, B:70:0x031c, B:71:0x0322, B:74:0x033e, B:75:0x0342, B:77:0x034d, B:78:0x0353, B:80:0x035e, B:81:0x0364, B:86:0x0392, B:89:0x03ad, B:91:0x03b1, B:92:0x03b5, B:94:0x03bc, B:95:0x03c0, B:97:0x03c8, B:98:0x03cc, B:100:0x03d4, B:101:0x03d8, B:103:0x03df, B:104:0x03e3, B:106:0x03ee, B:107:0x03f2, B:173:0x053a, B:177:0x0543, B:179:0x054b, B:181:0x054f, B:182:0x0553, B:414:0x0911, B:416:0x0918, B:418:0x091e, B:420:0x092e, B:183:0x0561, B:188:0x0570, B:194:0x0581, B:205:0x05ae, B:216:0x05db, B:227:0x0609, B:238:0x0638, B:249:0x0665, B:260:0x0694, B:271:0x06c3, B:282:0x06f2, B:293:0x0721, B:304:0x0750, B:315:0x077f, B:326:0x07ae, B:337:0x07dd, B:348:0x080a, B:359:0x0839, B:370:0x0866, B:381:0x0893, B:392:0x08bf, B:395:0x08c6, B:397:0x08ce, B:399:0x08d6, B:401:0x08da, B:402:0x08de, B:384:0x089a, B:386:0x08a2, B:388:0x08aa, B:390:0x08ae, B:391:0x08b2, B:373:0x086d, B:375:0x0875, B:377:0x087d, B:379:0x0881, B:380:0x0885, B:362:0x0840, B:364:0x0848, B:366:0x0850, B:368:0x0854, B:369:0x0858, B:351:0x0811, B:353:0x0819, B:355:0x0823, B:357:0x0827, B:358:0x082b, B:340:0x07e4, B:342:0x07ec, B:344:0x07f4, B:346:0x07f8, B:347:0x07fc, B:329:0x07b5, B:331:0x07bd, B:333:0x07c7, B:335:0x07cb, B:336:0x07cf, B:318:0x0786, B:320:0x078e, B:322:0x0798, B:324:0x079c, B:325:0x07a0, B:307:0x0757, B:309:0x075f, B:311:0x0769, B:313:0x076d, B:314:0x0771, B:296:0x0728, B:298:0x0730, B:300:0x073a, B:302:0x073e, B:303:0x0742, B:285:0x06f9, B:287:0x0701, B:289:0x070b, B:291:0x070f, B:292:0x0713, B:274:0x06ca, B:276:0x06d2, B:278:0x06dc, B:280:0x06e0, B:281:0x06e4, B:263:0x069b, B:265:0x06a3, B:267:0x06ad, B:269:0x06b1, B:270:0x06b5, B:252:0x066c, B:254:0x0674, B:256:0x067e, B:258:0x0682, B:259:0x0686, B:241:0x063f, B:243:0x0647, B:245:0x064f, B:247:0x0653, B:248:0x0657, B:230:0x0610, B:232:0x0618, B:234:0x0622, B:236:0x0626, B:237:0x062a, B:219:0x05e2, B:221:0x05e9, B:223:0x05f3, B:225:0x05f7, B:226:0x05fb, B:208:0x05b5, B:210:0x05bd, B:212:0x05c5, B:214:0x05c9, B:215:0x05cd, B:197:0x0588, B:199:0x0590, B:201:0x0598, B:203:0x059c, B:204:0x05a0, B:191:0x0577, B:403:0x08eb, B:405:0x08ef, B:407:0x08f3, B:408:0x08f7, B:410:0x0901, B:413:0x090c, B:412:0x0907, B:186:0x0568, B:108:0x0404, B:110:0x0408, B:111:0x040c, B:113:0x0439, B:114:0x043d, B:116:0x045b, B:117:0x045f, B:119:0x0465, B:121:0x0469, B:122:0x046d, B:124:0x0473, B:126:0x0477, B:127:0x047b, B:129:0x0485, B:131:0x0489, B:132:0x048d, B:140:0x04b3, B:142:0x04ba, B:143:0x04be, B:145:0x04c6, B:146:0x04ca, B:148:0x04d3, B:149:0x04d7, B:151:0x04de, B:152:0x04e2, B:154:0x04ea, B:155:0x04ee, B:157:0x04f5, B:158:0x04f9, B:160:0x0501, B:161:0x0505, B:133:0x0491, B:135:0x0495, B:136:0x0499, B:138:0x04a6, B:139:0x04aa, B:162:0x050d, B:165:0x0513, B:166:0x0517, B:168:0x051e, B:169:0x0522, B:171:0x052e, B:172:0x0532, B:85:0x037f, B:15:0x0177, B:82:0x0377, B:10:0x0163, B:12:0x016e), top: B:427:0x0012, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:412:0x0907 A[Catch: Exception -> 0x0939, TryCatch #1 {Exception -> 0x0939, blocks: (B:3:0x0012, B:5:0x0016, B:7:0x001f, B:8:0x0027, B:16:0x0186, B:19:0x020f, B:20:0x0213, B:23:0x0220, B:24:0x0224, B:27:0x0231, B:28:0x0235, B:30:0x024e, B:31:0x0251, B:33:0x0264, B:34:0x0267, B:36:0x0277, B:37:0x027a, B:39:0x028a, B:40:0x028d, B:42:0x02a6, B:44:0x02ac, B:47:0x02b5, B:48:0x02b9, B:50:0x02c9, B:52:0x02cf, B:55:0x02d8, B:56:0x02dc, B:58:0x02ec, B:60:0x02f2, B:63:0x02fb, B:64:0x02ff, B:66:0x030f, B:68:0x0315, B:70:0x031c, B:71:0x0322, B:74:0x033e, B:75:0x0342, B:77:0x034d, B:78:0x0353, B:80:0x035e, B:81:0x0364, B:86:0x0392, B:89:0x03ad, B:91:0x03b1, B:92:0x03b5, B:94:0x03bc, B:95:0x03c0, B:97:0x03c8, B:98:0x03cc, B:100:0x03d4, B:101:0x03d8, B:103:0x03df, B:104:0x03e3, B:106:0x03ee, B:107:0x03f2, B:173:0x053a, B:177:0x0543, B:179:0x054b, B:181:0x054f, B:182:0x0553, B:414:0x0911, B:416:0x0918, B:418:0x091e, B:420:0x092e, B:183:0x0561, B:188:0x0570, B:194:0x0581, B:205:0x05ae, B:216:0x05db, B:227:0x0609, B:238:0x0638, B:249:0x0665, B:260:0x0694, B:271:0x06c3, B:282:0x06f2, B:293:0x0721, B:304:0x0750, B:315:0x077f, B:326:0x07ae, B:337:0x07dd, B:348:0x080a, B:359:0x0839, B:370:0x0866, B:381:0x0893, B:392:0x08bf, B:395:0x08c6, B:397:0x08ce, B:399:0x08d6, B:401:0x08da, B:402:0x08de, B:384:0x089a, B:386:0x08a2, B:388:0x08aa, B:390:0x08ae, B:391:0x08b2, B:373:0x086d, B:375:0x0875, B:377:0x087d, B:379:0x0881, B:380:0x0885, B:362:0x0840, B:364:0x0848, B:366:0x0850, B:368:0x0854, B:369:0x0858, B:351:0x0811, B:353:0x0819, B:355:0x0823, B:357:0x0827, B:358:0x082b, B:340:0x07e4, B:342:0x07ec, B:344:0x07f4, B:346:0x07f8, B:347:0x07fc, B:329:0x07b5, B:331:0x07bd, B:333:0x07c7, B:335:0x07cb, B:336:0x07cf, B:318:0x0786, B:320:0x078e, B:322:0x0798, B:324:0x079c, B:325:0x07a0, B:307:0x0757, B:309:0x075f, B:311:0x0769, B:313:0x076d, B:314:0x0771, B:296:0x0728, B:298:0x0730, B:300:0x073a, B:302:0x073e, B:303:0x0742, B:285:0x06f9, B:287:0x0701, B:289:0x070b, B:291:0x070f, B:292:0x0713, B:274:0x06ca, B:276:0x06d2, B:278:0x06dc, B:280:0x06e0, B:281:0x06e4, B:263:0x069b, B:265:0x06a3, B:267:0x06ad, B:269:0x06b1, B:270:0x06b5, B:252:0x066c, B:254:0x0674, B:256:0x067e, B:258:0x0682, B:259:0x0686, B:241:0x063f, B:243:0x0647, B:245:0x064f, B:247:0x0653, B:248:0x0657, B:230:0x0610, B:232:0x0618, B:234:0x0622, B:236:0x0626, B:237:0x062a, B:219:0x05e2, B:221:0x05e9, B:223:0x05f3, B:225:0x05f7, B:226:0x05fb, B:208:0x05b5, B:210:0x05bd, B:212:0x05c5, B:214:0x05c9, B:215:0x05cd, B:197:0x0588, B:199:0x0590, B:201:0x0598, B:203:0x059c, B:204:0x05a0, B:191:0x0577, B:403:0x08eb, B:405:0x08ef, B:407:0x08f3, B:408:0x08f7, B:410:0x0901, B:413:0x090c, B:412:0x0907, B:186:0x0568, B:108:0x0404, B:110:0x0408, B:111:0x040c, B:113:0x0439, B:114:0x043d, B:116:0x045b, B:117:0x045f, B:119:0x0465, B:121:0x0469, B:122:0x046d, B:124:0x0473, B:126:0x0477, B:127:0x047b, B:129:0x0485, B:131:0x0489, B:132:0x048d, B:140:0x04b3, B:142:0x04ba, B:143:0x04be, B:145:0x04c6, B:146:0x04ca, B:148:0x04d3, B:149:0x04d7, B:151:0x04de, B:152:0x04e2, B:154:0x04ea, B:155:0x04ee, B:157:0x04f5, B:158:0x04f9, B:160:0x0501, B:161:0x0505, B:133:0x0491, B:135:0x0495, B:136:0x0499, B:138:0x04a6, B:139:0x04aa, B:162:0x050d, B:165:0x0513, B:166:0x0517, B:168:0x051e, B:169:0x0522, B:171:0x052e, B:172:0x0532, B:85:0x037f, B:15:0x0177, B:82:0x0377, B:10:0x0163, B:12:0x016e), top: B:427:0x0012, inners: #0, #2 }] */
    public static final void aB0u11(final CuakH3s9 this$0, final Response response) {
        String str;
        CardView cardView;
        String blockListApp;
        Button button;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(response, "$response");
        try {
            BottomSheetDialog bottomSheetDialog = ivfTYNl;
            if (bottomSheetDialog != null) {
                Intrinsics.checkNotNull(bottomSheetDialog);
                if (bottomSheetDialog.isShowing()) {
                    BottomSheetDialog bottomSheetDialog2 = ivfTYNl;
                    Intrinsics.checkNotNull(bottomSheetDialog2);
                    bottomSheetDialog2.dismiss();
                }
            }
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            int identifier = NVYHbAY.yDLVZ().getResources().getIdentifier("ap_layout_b_ui", "layout", NVYHbAY.yDLVZ().getPackageName());
            AppProtecttInteractor.Companion companion = AppProtecttInteractor.INSTANCE;
            View viewInflate = LayoutInflater.from(companion.getCurrentActivity()).inflate(identifier, (ViewGroup) null);
            this$0.getClass();
            View viewFindViewById = viewInflate.findViewById(pfHToxF("ap_tv_threat_title_b"));
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            d3penA = (TextView) viewFindViewById;
            View viewFindViewById2 = viewInflate.findViewById(pfHToxF("ap_tv_description_navigation_title_b"));
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            f4bPf = (TextView) viewFindViewById2;
            View viewFindViewById3 = viewInflate.findViewById(pfHToxF("ap_tv_recommendation_text_b"));
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            myMyVU = (TextView) viewFindViewById3;
            View viewFindViewById4 = viewInflate.findViewById(pfHToxF("ap_cb_accept_risk_b"));
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            sgXstV = (CheckBox) viewFindViewById4;
            View viewFindViewById5 = viewInflate.findViewById(pfHToxF("ap_btn_fix_issue_b"));
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            sVizei = (Button) viewFindViewById5;
            View viewFindViewById6 = viewInflate.findViewById(pfHToxF("ap_close_app_b"));
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
            ydGaB1bU = (Button) viewFindViewById6;
            View viewFindViewById7 = viewInflate.findViewById(pfHToxF("ap_skip_btn_b"));
            Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
            aNB31q = (Button) viewFindViewById7;
            View viewFindViewById8 = viewInflate.findViewById(pfHToxF("ap_cl_card_view"));
            Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
            fIz14cTt = (ConstraintLayout) viewFindViewById8;
            View viewFindViewById9 = viewInflate.findViewById(pfHToxF("ap_cl_btns"));
            Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
            View viewFindViewById10 = viewInflate.findViewById(pfHToxF("ap_cl_back_button"));
            Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
            bzHsCEa = (RecyclerView) viewInflate.findViewById(pfHToxF("ap_rv_black_listed_apps_b"));
            View viewFindViewById11 = viewInflate.findViewById(pfHToxF("ap_cv_black_listed_apps_b"));
            Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
            kOOHmYh = (CardView) viewFindViewById11;
            Activity currentActivity = companion.getCurrentActivity();
            Intrinsics.checkNotNull(currentActivity);
            osx7Pl0E = new BottomSheetDialog(currentActivity);
            HashMap map = oZ7qYn;
            Activity currentActivity2 = companion.getCurrentActivity();
            Intrinsics.checkNotNull(currentActivity2);
            String str2 = currentActivity2.getClass().getName() + "2";
            BottomSheetDialog bottomSheetDialog3 = osx7Pl0E;
            Intrinsics.checkNotNull(bottomSheetDialog3);
            map.put(str2, bottomSheetDialog3);
            BottomSheetDialog bottomSheetDialog4 = osx7Pl0E;
            Intrinsics.checkNotNull(bottomSheetDialog4);
            bottomSheetDialog4.setCancelable(false);
            BottomSheetDialog bottomSheetDialog5 = osx7Pl0E;
            Intrinsics.checkNotNull(bottomSheetDialog5);
            bottomSheetDialog5.setContentView(viewInflate);
            if (KeEzd6Yp.rjljd6i) {
                try {
                    BottomSheetDialog bottomSheetDialog6 = osx7Pl0E;
                    Intrinsics.checkNotNull(bottomSheetDialog6);
                    Window window = bottomSheetDialog6.getWindow();
                    if (window != null) {
                        window.setFlags(8192, 8192);
                        Unit unit = Unit.INSTANCE;
                    }
                } catch (Exception e10) {
                    LogUtil.error$default(LogUtil.INSTANCE, DxFIWmn.QWB, e10.toString(), null, 4, null);
                }
            }
            View viewFindViewById12 = viewInflate.findViewById(pfHToxF("ap_radioGroupYesNo"));
            Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
            eImdmIyv = (RadioGroup) viewFindViewById12;
            View viewFindViewById13 = viewInflate.findViewById(pfHToxF("ap_radioButtonYes"));
            Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
            mK94T = (RadioButton) viewFindViewById13;
            View viewFindViewById14 = viewInflate.findViewById(pfHToxF("ap_radioButtonNo"));
            Intrinsics.checkNotNullExpressionValue(viewFindViewById14, "findViewById(...)");
            eTQUrp = (RadioButton) viewFindViewById14;
            View viewFindViewById15 = viewInflate.findViewById(pfHToxF("ap_checkbox_skip"));
            Intrinsics.checkNotNullExpressionValue(viewFindViewById15, "findViewById(...)");
            nyeBEo = (CheckBox) viewFindViewById15;
            View viewFindViewById16 = viewInflate.findViewById(pfHToxF("ap_cv_question"));
            Intrinsics.checkNotNullExpressionValue(viewFindViewById16, "findViewById(...)");
            z3luKc = (CardView) viewFindViewById16;
            gOqrBax = (TextView) viewInflate.findViewById(pfHToxF("ap_user_question"));
            View viewFindViewById17 = viewInflate.findViewById(pfHToxF("ap_nested_scrollView_b"));
            Intrinsics.checkNotNullExpressionValue(viewFindViewById17, "findViewById(...)");
            NestedScrollView nestedScrollView = (NestedScrollView) viewFindViewById17;
            View viewFindViewById18 = viewInflate.findViewById(pfHToxF("ap_tv_detail_scroll_hint"));
            Intrinsics.checkNotNullExpressionValue(viewFindViewById18, "findViewById(...)");
            TextView hintTextView = (TextView) viewFindViewById18;
            Button button2 = sVizei;
            if (button2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("b_go_set_btn");
                button2 = null;
            }
            Wg91SLQ.eLbhX59K(button2, R.dimen.ap_btn_fix_issue_b_text_size, R.dimen.ap_btn_fix_issue_b_height, 0);
            Button button3 = ydGaB1bU;
            if (button3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("b_blk_btn");
                button3 = null;
            }
            Wg91SLQ.eLbhX59K(button3, R.dimen.ap_close_app_b_text_size, R.dimen.ap_close_app_b_height, 0);
            Button button4 = aNB31q;
            if (button4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("b_skip_btn");
                button4 = null;
            }
            Wg91SLQ.eLbhX59K(button4, R.dimen.ap_skip_btn_b_text_size, R.dimen.ap_skip_btn_b_height, 0);
            LogUtil logUtil = LogUtil.INSTANCE;
            AdaptiveConfigResponse adaptiveConfigResponse = (AdaptiveConfigResponse) KeEzd6Yp.eszJ2B0a().get(response.getVulnerabilityCode());
            if (adaptiveConfigResponse != null) {
                adaptiveConfigResponse.getConditionaltitle();
            }
            logUtil.getClass();
            AdaptiveConfigResponse adaptiveConfigResponse2 = (AdaptiveConfigResponse) KeEzd6Yp.eszJ2B0a().get(response.getVulnerabilityCode());
            if (adaptiveConfigResponse2 != null) {
                adaptiveConfigResponse2.getConditionalmsg();
            }
            AdaptiveConfigResponse adaptiveConfigResponse3 = (AdaptiveConfigResponse) KeEzd6Yp.eszJ2B0a().get(response.getVulnerabilityCode());
            if (adaptiveConfigResponse3 != null) {
                adaptiveConfigResponse3.getYesmessage();
            }
            AdaptiveConfigResponse adaptiveConfigResponse4 = (AdaptiveConfigResponse) KeEzd6Yp.eszJ2B0a().get(response.getVulnerabilityCode());
            if (adaptiveConfigResponse4 != null) {
                adaptiveConfigResponse4.getNomessage();
            }
            Language languageOsx7Pl0E = Ncz6mJ.osx7Pl0E(response);
            TextView textView = gOqrBax;
            Intrinsics.checkNotNull(textView);
            AdaptiveConfigResponse adaptiveConfigResponse5 = (AdaptiveConfigResponse) KeEzd6Yp.eszJ2B0a().get(response.getVulnerabilityCode());
            textView.setText(adaptiveConfigResponse5 != null ? adaptiveConfigResponse5.getConditionaltitle() : null);
            RadioButton radioButton = mK94T;
            if (radioButton == null) {
                Intrinsics.throwUninitializedPropertyAccessException("radioButtonYes");
                radioButton = null;
            }
            AdaptiveConfigResponse adaptiveConfigResponse6 = (AdaptiveConfigResponse) KeEzd6Yp.eszJ2B0a().get(response.getVulnerabilityCode());
            radioButton.setText(adaptiveConfigResponse6 != null ? adaptiveConfigResponse6.getYesmessage() : null);
            RadioButton radioButton2 = eTQUrp;
            if (radioButton2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("radioButtonNo");
                radioButton2 = null;
            }
            AdaptiveConfigResponse adaptiveConfigResponse7 = (AdaptiveConfigResponse) KeEzd6Yp.eszJ2B0a().get(response.getVulnerabilityCode());
            radioButton2.setText(adaptiveConfigResponse7 != null ? adaptiveConfigResponse7.getNomessage() : null);
            CheckBox checkBox = nyeBEo;
            if (checkBox == null) {
                Intrinsics.throwUninitializedPropertyAccessException("checkbox_skip");
                checkBox = null;
            }
            AdaptiveConfigResponse adaptiveConfigResponse8 = (AdaptiveConfigResponse) KeEzd6Yp.eszJ2B0a().get(response.getVulnerabilityCode());
            checkBox.setText(adaptiveConfigResponse8 != null ? adaptiveConfigResponse8.getConditionalmsg() : null);
            TextView textView2 = d3penA;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("b_tittle");
                textView2 = null;
            }
            String title = languageOsx7Pl0E.getTitle();
            Intrinsics.checkNotNull(title);
            textView2.setText(StringsKt.substringBefore$default(title, "!", (String) null, 2, (Object) null));
            TextView textView3 = f4bPf;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("b_msg");
                textView3 = null;
            }
            textView3.setText(languageOsx7Pl0E.getMsg());
            TextView textView4 = myMyVU;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("b_recom");
                textView4 = null;
            }
            textView4.setText(languageOsx7Pl0E.getRecommendation());
            CheckBox checkBox2 = sgXstV;
            if (checkBox2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("b_check_box");
                checkBox2 = null;
            }
            checkBox2.setVisibility(8);
            BottomSheetDialog bottomSheetDialog7 = osx7Pl0E;
            Intrinsics.checkNotNull(bottomSheetDialog7);
            BottomSheetBehavior<FrameLayout> behavior = bottomSheetDialog7.getBehavior();
            Intrinsics.checkNotNullExpressionValue(behavior, "getBehavior(...)");
            try {
                Intrinsics.checkNotNull(viewInflate);
                oyaOvpOs(viewInflate, "ap_tv_description_navigation_title_b");
            } catch (Exception e11) {
                LogUtil.error$default(LogUtil.INSTANCE, DxFIWmn.QWB, e11.toString(), null, 4, null);
            }
            Set setKeySet = KeEzd6Yp.eszJ2B0a().keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
            if (CollectionsKt.contains(setKeySet, response.getVulnerabilityCode())) {
                CardView cardView2 = z3luKc;
                if (cardView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cv_question");
                    cardView2 = null;
                }
                cardView2.setVisibility(0);
                Activity context = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                Intrinsics.checkNotNull(context);
                Intrinsics.checkNotNullParameter(context, "context");
                str = "b_blk_btn";
                behavior.setPeekHeight((int) (((double) context.getResources().getDisplayMetrics().heightPixels) * 0.8d));
                ConstraintLayout constraintLayout = fIz14cTt;
                if (constraintLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cl_card_view");
                    constraintLayout = null;
                }
                constraintLayout.getLayoutParams().height = (int) (((double) behavior.getPeekHeight()) * 0.5d);
                eImdmIyv(hintTextView, nestedScrollView);
                behavior.getPeekHeight();
                behavior.setDraggable(false);
                RadioButton radioButton3 = mK94T;
                if (radioButton3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("radioButtonYes");
                    radioButton3 = null;
                }
                if (!radioButton3.isChecked()) {
                    RadioButton radioButton4 = eTQUrp;
                    if (radioButton4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("radioButtonNo");
                        radioButton4 = null;
                    }
                    if (!radioButton4.isChecked()) {
                        Button button5 = ydGaB1bU;
                        if (button5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException(str);
                            button5 = null;
                        }
                        button5.setEnabled(false);
                        if (jNLC3lHE()) {
                            Button button6 = ydGaB1bU;
                            if (button6 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException(str);
                                button6 = null;
                            }
                            button6.setVisibility(8);
                        } else {
                            Button button7 = ydGaB1bU;
                            if (button7 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException(str);
                                button7 = null;
                            }
                            button7.setBackgroundResource(pfHToxF("ap_disable_blockbtn_border"));
                            Button button8 = ydGaB1bU;
                            if (button8 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException(str);
                                button8 = null;
                            }
                            button8.setTextColor(this$0.zDWsfFRp("ap_gray"));
                        }
                        D4KLUvX.eszJ2B0a();
                        TextView textView5 = f4bPf;
                        if (textView5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("b_msg");
                            textView5 = null;
                        }
                        textView5.setMaxLines(4);
                        TextView textView6 = f4bPf;
                        if (textView6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("b_msg");
                            textView6 = null;
                        }
                        textView6.setEllipsize(TextUtils.TruncateAt.END);
                        CheckBox checkBox3 = nyeBEo;
                        if (checkBox3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("checkbox_skip");
                            checkBox3 = null;
                        }
                        checkBox3.setVisibility(4);
                        CheckBox checkBox4 = nyeBEo;
                        if (checkBox4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("checkbox_skip");
                            checkBox4 = null;
                        }
                        checkBox4.setChecked(false);
                        Button button9 = aNB31q;
                        if (button9 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("b_skip_btn");
                            button9 = null;
                        }
                        this$0.n84TFkA9(button9);
                        Button button10 = aNB31q;
                        if (button10 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("b_skip_btn");
                            button10 = null;
                        }
                        button10.setEnabled(false);
                        TextView textView7 = f4bPf;
                        if (textView7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("b_msg");
                            textView7 = null;
                        }
                        textView7.setOnClickListener(new View.OnClickListener() { // from class: V9.ZnYtB8l
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                CuakH3s9.rtsRj(view);
                            }
                        });
                    }
                }
                RadioGroup radioGroup = eImdmIyv;
                if (radioGroup == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("radioGroupContainer");
                    radioGroup = null;
                }
                radioGroup.clearCheck();
                RadioGroup radioGroup2 = eImdmIyv;
                if (radioGroup2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("radioGroupContainer");
                    radioGroup2 = null;
                }
                radioGroup2.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: V9.DrXCNOo9
                    @Override // android.widget.RadioGroup.OnCheckedChangeListener
                    public final void onCheckedChanged(RadioGroup radioGroup3, int i10) {
                        CuakH3s9.uTIfLNK0(this.njNibPNp, radioGroup3, i10);
                    }
                });
                Button button11 = aNB31q;
                if (button11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("b_skip_btn");
                    button11 = null;
                }
                button11.setOnClickListener(new View.OnClickListener() { // from class: V9.B7egvu
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        CuakH3s9.zgyCN88q(this.njNibPNp, response, view);
                    }
                });
            } else {
                Button button12 = sVizei;
                if (button12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("b_go_set_btn");
                    button12 = null;
                }
                button12.setVisibility(8);
                Button button13 = ydGaB1bU;
                if (button13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("b_blk_btn");
                    button13 = null;
                }
                button13.setVisibility(0);
                Button button14 = ydGaB1bU;
                if (button14 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("b_blk_btn");
                    button14 = null;
                }
                button14.setEnabled(true);
                Button button15 = aNB31q;
                if (button15 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("b_skip_btn");
                    button15 = null;
                }
                button15.setVisibility(8);
                CardView cardView3 = z3luKc;
                if (cardView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cv_question");
                    cardView3 = null;
                }
                cardView3.setVisibility(8);
                behavior.setDraggable(false);
                ConstraintLayout constraintLayout2 = fIz14cTt;
                if (constraintLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cl_card_view");
                    constraintLayout2 = null;
                }
                constraintLayout2.getLayoutParams().height = -2;
                Intrinsics.checkNotNullParameter(hintTextView, "hintTextView");
                hintTextView.setVisibility(8);
                str = "b_blk_btn";
            }
            Integer vulnerabilityCode = response.getVulnerabilityCode();
            if (vulnerabilityCode != null && vulnerabilityCode.intValue() == 215) {
                CardView cardView4 = kOOHmYh;
                if (cardView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cvBlackListedAppsBlock");
                    cardView4 = null;
                }
                cardView4.setVisibility(0);
                RecyclerView recyclerView = bzHsCEa;
                Intrinsics.checkNotNull(recyclerView);
                asrpyB(response, recyclerView);
            } else {
                Integer vulnerabilityCode2 = response.getVulnerabilityCode();
                if (vulnerabilityCode2 == null || vulnerabilityCode2.intValue() != 12) {
                    Integer vulnerabilityCode3 = response.getVulnerabilityCode();
                    if (vulnerabilityCode3 == null || vulnerabilityCode3.intValue() != 1089) {
                        Integer vulnerabilityCode4 = response.getVulnerabilityCode();
                        if (vulnerabilityCode4 == null || vulnerabilityCode4.intValue() != 35 || Z9.ANa7XE.ivfTYNl.isEmpty()) {
                            Integer vulnerabilityCode5 = response.getVulnerabilityCode();
                            if (vulnerabilityCode5 == null || vulnerabilityCode5.intValue() != 44 || Z9.ANa7XE.osx7Pl0E.isEmpty()) {
                                Integer vulnerabilityCode6 = response.getVulnerabilityCode();
                                if (vulnerabilityCode6 == null || vulnerabilityCode6.intValue() != 6 || Z9.ANa7XE.zgyCN88q().isEmpty()) {
                                    Integer vulnerabilityCode7 = response.getVulnerabilityCode();
                                    if (vulnerabilityCode7 == null || vulnerabilityCode7.intValue() != 1025 || Z9.ANa7XE.zgyCN88q().isEmpty()) {
                                        Integer vulnerabilityCode8 = response.getVulnerabilityCode();
                                        if (vulnerabilityCode8 == null || vulnerabilityCode8.intValue() != 1084 || Z9.ANa7XE.n84TFkA9.isEmpty()) {
                                            Integer vulnerabilityCode9 = response.getVulnerabilityCode();
                                            if (vulnerabilityCode9 == null || vulnerabilityCode9.intValue() != 1032 || Z9.ANa7XE.yRhi0ouT().isEmpty()) {
                                                Integer vulnerabilityCode10 = response.getVulnerabilityCode();
                                                if (vulnerabilityCode10 == null || vulnerabilityCode10.intValue() != 1033 || Z9.ANa7XE.pv6OM().isEmpty()) {
                                                    Integer vulnerabilityCode11 = response.getVulnerabilityCode();
                                                    if (vulnerabilityCode11 == null || vulnerabilityCode11.intValue() != 1075 || Z9.ANa7XE.yRhi0ouT().isEmpty()) {
                                                        Integer vulnerabilityCode12 = response.getVulnerabilityCode();
                                                        if (vulnerabilityCode12 == null || vulnerabilityCode12.intValue() != 1076 || Z9.ANa7XE.pv6OM().isEmpty()) {
                                                            Integer vulnerabilityCode13 = response.getVulnerabilityCode();
                                                            if (vulnerabilityCode13 == null || vulnerabilityCode13.intValue() != 1031 || Z9.ANa7XE.nCkWf().isEmpty()) {
                                                                Integer vulnerabilityCode14 = response.getVulnerabilityCode();
                                                                if (vulnerabilityCode14 == null || vulnerabilityCode14.intValue() != 1074 || Z9.ANa7XE.nCkWf().isEmpty()) {
                                                                    Integer vulnerabilityCode15 = response.getVulnerabilityCode();
                                                                    if (vulnerabilityCode15 == null || vulnerabilityCode15.intValue() != 1037 || Z9.ANa7XE.aB0u11().isEmpty()) {
                                                                        Integer vulnerabilityCode16 = response.getVulnerabilityCode();
                                                                        if (vulnerabilityCode16 == null || vulnerabilityCode16.intValue() != 1077 || Z9.ANa7XE.aB0u11().isEmpty()) {
                                                                            Integer vulnerabilityCode17 = response.getVulnerabilityCode();
                                                                            if (vulnerabilityCode17 == null || vulnerabilityCode17.intValue() != 1038 || Z9.ANa7XE.zPJpxWz.isEmpty()) {
                                                                                Integer vulnerabilityCode18 = response.getVulnerabilityCode();
                                                                                if (vulnerabilityCode18 == null || vulnerabilityCode18.intValue() != 1061 || Z9.ANa7XE.e13FQ6().isEmpty()) {
                                                                                    Integer vulnerabilityCode19 = response.getVulnerabilityCode();
                                                                                    if (vulnerabilityCode19 == null || vulnerabilityCode19.intValue() != 1040 || Z9.ANa7XE.uTIfLNK0.isEmpty()) {
                                                                                        Integer vulnerabilityCode20 = response.getVulnerabilityCode();
                                                                                        if (vulnerabilityCode20 == null || vulnerabilityCode20.intValue() != 1039 || Z9.ANa7XE.uYRSwDm.isEmpty()) {
                                                                                            Integer vulnerabilityCode21 = response.getVulnerabilityCode();
                                                                                            if (vulnerabilityCode21 == null || vulnerabilityCode21.intValue() != 1041 || Z9.ANa7XE.yxejkub.isEmpty()) {
                                                                                                Integer vulnerabilityCode22 = response.getVulnerabilityCode();
                                                                                                if (vulnerabilityCode22 != null && vulnerabilityCode22.intValue() == 1103 && !Z9.ANa7XE.q1ORKN.isEmpty()) {
                                                                                                    CardView cardView5 = kOOHmYh;
                                                                                                    if (cardView5 == null) {
                                                                                                        Intrinsics.throwUninitializedPropertyAccessException("cvBlackListedAppsBlock");
                                                                                                        cardView5 = null;
                                                                                                    }
                                                                                                    cardView5.setVisibility(0);
                                                                                                    RecyclerView recyclerView2 = bzHsCEa;
                                                                                                    Intrinsics.checkNotNull(recyclerView2);
                                                                                                    this$0.yiLiUsMh(response, recyclerView2);
                                                                                                }
                                                                                            } else {
                                                                                                CardView cardView6 = kOOHmYh;
                                                                                                if (cardView6 == null) {
                                                                                                    Intrinsics.throwUninitializedPropertyAccessException("cvBlackListedAppsBlock");
                                                                                                    cardView6 = null;
                                                                                                }
                                                                                                cardView6.setVisibility(0);
                                                                                                RecyclerView recyclerView3 = bzHsCEa;
                                                                                                Intrinsics.checkNotNull(recyclerView3);
                                                                                                aXYSYCVY(response, recyclerView3);
                                                                                            }
                                                                                        } else {
                                                                                            CardView cardView7 = kOOHmYh;
                                                                                            if (cardView7 == null) {
                                                                                                Intrinsics.throwUninitializedPropertyAccessException("cvBlackListedAppsBlock");
                                                                                                cardView7 = null;
                                                                                            }
                                                                                            cardView7.setVisibility(0);
                                                                                            RecyclerView recyclerView4 = bzHsCEa;
                                                                                            Intrinsics.checkNotNull(recyclerView4);
                                                                                            baBvqf(response, recyclerView4);
                                                                                        }
                                                                                    } else {
                                                                                        CardView cardView8 = kOOHmYh;
                                                                                        if (cardView8 == null) {
                                                                                            Intrinsics.throwUninitializedPropertyAccessException("cvBlackListedAppsBlock");
                                                                                            cardView8 = null;
                                                                                        }
                                                                                        cardView8.setVisibility(0);
                                                                                        RecyclerView recyclerView5 = bzHsCEa;
                                                                                        Intrinsics.checkNotNull(recyclerView5);
                                                                                        r5PETn(response, recyclerView5);
                                                                                    }
                                                                                } else {
                                                                                    CardView cardView9 = kOOHmYh;
                                                                                    if (cardView9 == null) {
                                                                                        Intrinsics.throwUninitializedPropertyAccessException("cvBlackListedAppsBlock");
                                                                                        cardView9 = null;
                                                                                    }
                                                                                    cardView9.setVisibility(0);
                                                                                    RecyclerView recyclerView6 = bzHsCEa;
                                                                                    Intrinsics.checkNotNull(recyclerView6);
                                                                                    gbFHS2(response, recyclerView6);
                                                                                }
                                                                            } else {
                                                                                CardView cardView10 = kOOHmYh;
                                                                                if (cardView10 == null) {
                                                                                    Intrinsics.throwUninitializedPropertyAccessException("cvBlackListedAppsBlock");
                                                                                    cardView10 = null;
                                                                                }
                                                                                cardView10.setVisibility(0);
                                                                                RecyclerView recyclerView7 = bzHsCEa;
                                                                                Intrinsics.checkNotNull(recyclerView7);
                                                                                m7KrVcu(response, recyclerView7);
                                                                            }
                                                                        } else {
                                                                            CardView cardView11 = kOOHmYh;
                                                                            if (cardView11 == null) {
                                                                                Intrinsics.throwUninitializedPropertyAccessException("cvBlackListedAppsBlock");
                                                                                cardView11 = null;
                                                                            }
                                                                            cardView11.setVisibility(0);
                                                                            RecyclerView recyclerView8 = bzHsCEa;
                                                                            Intrinsics.checkNotNull(recyclerView8);
                                                                            hOK23P5(response, recyclerView8);
                                                                        }
                                                                    } else {
                                                                        CardView cardView12 = kOOHmYh;
                                                                        if (cardView12 == null) {
                                                                            Intrinsics.throwUninitializedPropertyAccessException("cvBlackListedAppsBlock");
                                                                            cardView12 = null;
                                                                        }
                                                                        cardView12.setVisibility(0);
                                                                        RecyclerView recyclerView9 = bzHsCEa;
                                                                        Intrinsics.checkNotNull(recyclerView9);
                                                                        hOK23P5(response, recyclerView9);
                                                                    }
                                                                } else {
                                                                    CardView cardView13 = kOOHmYh;
                                                                    if (cardView13 == null) {
                                                                        Intrinsics.throwUninitializedPropertyAccessException("cvBlackListedAppsBlock");
                                                                        cardView13 = null;
                                                                    }
                                                                    cardView13.setVisibility(0);
                                                                    RecyclerView recyclerView10 = bzHsCEa;
                                                                    Intrinsics.checkNotNull(recyclerView10);
                                                                    fk0tr(response, recyclerView10);
                                                                }
                                                            } else {
                                                                CardView cardView14 = kOOHmYh;
                                                                if (cardView14 == null) {
                                                                    Intrinsics.throwUninitializedPropertyAccessException("cvBlackListedAppsBlock");
                                                                    cardView14 = null;
                                                                }
                                                                cardView14.setVisibility(0);
                                                                RecyclerView recyclerView11 = bzHsCEa;
                                                                Intrinsics.checkNotNull(recyclerView11);
                                                                fk0tr(response, recyclerView11);
                                                            }
                                                        } else {
                                                            CardView cardView15 = kOOHmYh;
                                                            if (cardView15 == null) {
                                                                Intrinsics.throwUninitializedPropertyAccessException("cvBlackListedAppsBlock");
                                                                cardView15 = null;
                                                            }
                                                            cardView15.setVisibility(0);
                                                            RecyclerView recyclerView12 = bzHsCEa;
                                                            Intrinsics.checkNotNull(recyclerView12);
                                                            ydGaB1bU(response, recyclerView12);
                                                        }
                                                    } else {
                                                        CardView cardView16 = kOOHmYh;
                                                        if (cardView16 == null) {
                                                            Intrinsics.throwUninitializedPropertyAccessException("cvBlackListedAppsBlock");
                                                            cardView16 = null;
                                                        }
                                                        cardView16.setVisibility(0);
                                                        RecyclerView recyclerView13 = bzHsCEa;
                                                        Intrinsics.checkNotNull(recyclerView13);
                                                        sVizei(response, recyclerView13);
                                                    }
                                                } else {
                                                    CardView cardView17 = kOOHmYh;
                                                    if (cardView17 == null) {
                                                        Intrinsics.throwUninitializedPropertyAccessException("cvBlackListedAppsBlock");
                                                        cardView17 = null;
                                                    }
                                                    cardView17.setVisibility(0);
                                                    RecyclerView recyclerView14 = bzHsCEa;
                                                    Intrinsics.checkNotNull(recyclerView14);
                                                    ydGaB1bU(response, recyclerView14);
                                                }
                                            } else {
                                                CardView cardView18 = kOOHmYh;
                                                if (cardView18 == null) {
                                                    Intrinsics.throwUninitializedPropertyAccessException("cvBlackListedAppsBlock");
                                                    cardView18 = null;
                                                }
                                                cardView18.setVisibility(0);
                                                RecyclerView recyclerView15 = bzHsCEa;
                                                Intrinsics.checkNotNull(recyclerView15);
                                                sVizei(response, recyclerView15);
                                            }
                                        } else {
                                            CardView cardView19 = kOOHmYh;
                                            if (cardView19 == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("cvBlackListedAppsBlock");
                                                cardView19 = null;
                                            }
                                            cardView19.setVisibility(0);
                                            RecyclerView recyclerView16 = bzHsCEa;
                                            Intrinsics.checkNotNull(recyclerView16);
                                            kOOHmYh(response, recyclerView16);
                                        }
                                    } else {
                                        CardView cardView20 = kOOHmYh;
                                        if (cardView20 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("cvBlackListedAppsBlock");
                                            cardView20 = null;
                                        }
                                        cardView20.setVisibility(0);
                                        RecyclerView recyclerView17 = bzHsCEa;
                                        Intrinsics.checkNotNull(recyclerView17);
                                        rCZ0V(response, recyclerView17);
                                    }
                                } else {
                                    CardView cardView21 = kOOHmYh;
                                    if (cardView21 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("cvBlackListedAppsBlock");
                                        cardView21 = null;
                                    }
                                    cardView21.setVisibility(0);
                                    RecyclerView recyclerView18 = bzHsCEa;
                                    Intrinsics.checkNotNull(recyclerView18);
                                    rCZ0V(response, recyclerView18);
                                }
                            } else {
                                CardView cardView22 = kOOHmYh;
                                if (cardView22 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("cvBlackListedAppsBlock");
                                    cardView22 = null;
                                }
                                cardView22.setVisibility(0);
                                RecyclerView recyclerView19 = bzHsCEa;
                                Intrinsics.checkNotNull(recyclerView19);
                                jAM6dcNA(response, recyclerView19);
                            }
                        } else {
                            CardView cardView23 = kOOHmYh;
                            if (cardView23 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("cvBlackListedAppsBlock");
                                cardView23 = null;
                            }
                            cardView23.setVisibility(0);
                            RecyclerView recyclerView20 = bzHsCEa;
                            Intrinsics.checkNotNull(recyclerView20);
                            nZaGFW(response, recyclerView20);
                        }
                    } else if (Gq.MY3jR.osx7Pl0E != null) {
                        cardView = kOOHmYh;
                        if (cardView == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("cvBlackListedAppsBlock");
                            cardView = null;
                        }
                        cardView.setVisibility(0);
                        blockListApp = response.getBlockListApp();
                        if (blockListApp != null) {
                            response.setBlockListApp(Gq.MY3jR.osx7Pl0E);
                        } else {
                            response.setBlockListApp(Gq.MY3jR.osx7Pl0E);
                        }
                        htsFy(response, bzHsCEa);
                    }
                } else if (Gq.MY3jR.osx7Pl0E != null) {
                    cardView = kOOHmYh;
                    if (cardView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("cvBlackListedAppsBlock");
                        cardView = null;
                    }
                    cardView.setVisibility(0);
                    blockListApp = response.getBlockListApp();
                    if (blockListApp != null || blockListApp.length() == 0) {
                        response.setBlockListApp(Gq.MY3jR.osx7Pl0E);
                    }
                    htsFy(response, bzHsCEa);
                }
            }
            this$0.eszJ2B0a(response);
            Button button16 = ydGaB1bU;
            if (button16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(str);
                button = null;
            } else {
                button = button16;
            }
            button.setOnClickListener(new View.OnClickListener() { // from class: V9.Db8eU7XV
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CuakH3s9.mTWLV(response, this$0, view);
                }
            });
            Activity currentActivity3 = AppProtecttInteractor.INSTANCE.getCurrentActivity();
            if (currentActivity3 != null) {
                currentActivity3.runOnUiThread(new Runnable() { // from class: V9.TPlO3
                    @Override // java.lang.Runnable
                    public final void run() {
                        CuakH3s9.sxIF4R1(response, this$0);
                    }
                });
                Unit unit2 = Unit.INSTANCE;
            }
        } catch (Exception e12) {
            LogUtil.INSTANCE.error(DxFIWmn.QWB, e12.toString(), e12);
        }
    }

    public static void aNB31q() {
        ViewFlipper viewFlipper = yxejkub;
        if (viewFlipper != null) {
            Intrinsics.checkNotNull(viewFlipper);
            viewFlipper.setDisplayedChild(0);
        } else {
            ConstraintLayout constraintLayout = uYRSwDm;
            if (constraintLayout != null) {
                constraintLayout.setVisibility(0);
            }
            D4KLUvX.osx7Pl0E().setVisibility(8);
        }
    }

    public static void aXYSYCVY(final Response response, final RecyclerView recyclerView) {
        try {
            Activity currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity();
            Intrinsics.checkNotNull(currentActivity);
            currentActivity.runOnUiThread(new Runnable() { // from class: V9.Qq2TyU2J
                @Override // java.lang.Runnable
                public final void run() {
                    CuakH3s9.gGesuy64(response, recyclerView);
                }
            });
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "RecyclerViewInteractor", e10.toString(), null, 4, null);
        }
    }

    public static final void ajI4U(Response response, RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(response, "$response");
        Intrinsics.checkNotNullParameter(recyclerView, "$recyclerView");
        qCP0O = new xu.N1vNRFSd(response);
        ArrayList arrayList = Z9.ANa7XE.qLLw0g;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                String str = (String) obj;
                xu.N1vNRFSd n1vNRFSd = qCP0O;
                Intrinsics.checkNotNull(n1vNRFSd);
                if (!n1vNRFSd.fdmP9GD.contains(str)) {
                    xu.N1vNRFSd n1vNRFSd2 = qCP0O;
                    Intrinsics.checkNotNull(n1vNRFSd2);
                    n1vNRFSd2.fdmP9GD.add(str);
                }
            }
        }
        NVYHbAY nVYHbAY = N5ObrQe.zhrt;
        recyclerView.setLayoutManager(new LinearLayoutManager(NVYHbAY.yDLVZ()));
        recyclerView.setAdapter(qCP0O);
        xu.N1vNRFSd n1vNRFSd3 = qCP0O;
        Intrinsics.checkNotNull(n1vNRFSd3);
        n1vNRFSd3.notifyDataSetChanged();
    }

    public static void asrpyB(final Response response, final RecyclerView recyclerView) {
        try {
            Activity currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity();
            Intrinsics.checkNotNull(currentActivity);
            currentActivity.runOnUiThread(new Runnable() { // from class: V9.EY5bX
                @Override // java.lang.Runnable
                public final void run() {
                    CuakH3s9.bzHsCEa(response, recyclerView);
                }
            });
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "RecyclerViewInteractor", e10.toString(), null, 4, null);
        }
    }

    public static final void bJd1xA(CuakH3s9 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Ic4QO ic4QO = N5ObrQe.b21f;
        Intrinsics.checkNotNull(ic4QO);
        int iIntValue = ((Number) CollectionsKt.first((List) N5ObrQe.gDixC)).intValue();
        ic4QO.getClass();
        this$0.pv6OM(Ic4QO.eszJ2B0a(iIntValue));
    }

    public static void baBvqf(final Response response, final RecyclerView recyclerView) {
        try {
            Activity currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity();
            Intrinsics.checkNotNull(currentActivity);
            currentActivity.runOnUiThread(new Runnable() { // from class: V9.ECK8f
                @Override // java.lang.Runnable
                public final void run() {
                    CuakH3s9.jdF33N(response, recyclerView);
                }
            });
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "RecyclerViewInteractor", e10.toString(), null, 4, null);
        }
    }

    public static void bsO5Vo(Button button, String str) {
        int iPIeOLUO0 = pIeOLUO0(str);
        if (iPIeOLUO0 != 0) {
            button.setText(button.getContext().getString(iPIeOLUO0));
        }
    }

    public static final void bzHsCEa(Response response, RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(response, "$response");
        Intrinsics.checkNotNullParameter(recyclerView, "$recyclerView");
        akPTh9t = new xu.N1vNRFSd(response);
        String blockListApp = response.getBlockListApp();
        Intrinsics.checkNotNull(blockListApp);
        D4KLUvX.aXYSYCVY(blockListApp);
        ArrayList arrayList = rCZ0V;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                String str = (String) obj;
                if (Z9.ANa7XE.sVizei().contains(str)) {
                    xu.N1vNRFSd n1vNRFSd = akPTh9t;
                    Intrinsics.checkNotNull(n1vNRFSd);
                    if (!n1vNRFSd.fdmP9GD.contains(str)) {
                        D4KLUvX.aXYSYCVY(str);
                    }
                }
            }
        }
        NVYHbAY nVYHbAY = N5ObrQe.zhrt;
        recyclerView.setLayoutManager(new LinearLayoutManager(NVYHbAY.yDLVZ()));
        recyclerView.setAdapter(akPTh9t);
    }

    public static final void c1pvtY(TextView hintTextView, View view, int i10, int i11, int i12, int i13) {
        Intrinsics.checkNotNullParameter(hintTextView, "$hintTextView");
        if (view.canScrollVertically(1)) {
            hintTextView.setVisibility(0);
        } else {
            hintTextView.setVisibility(8);
        }
    }

    public static void cNOKsX() {
        List<ActivityManager.AppTask> appTasks;
        try {
            Iterator<Activity> it2 = AppProtecttInteractor.INSTANCE.getAddRunningActivity().iterator();
            while (it2.hasNext()) {
                it2.next().finish();
            }
            Activity currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity();
            Object systemService = currentActivity != null ? currentActivity.getSystemService("activity") : null;
            ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
            if (activityManager != null && (appTasks = activityManager.getAppTasks()) != null) {
                Iterator<T> it3 = appTasks.iterator();
                while (it3.hasNext()) {
                    ((ActivityManager.AppTask) it3.next()).finishAndRemoveTask();
                }
            }
            System.exit(0);
            throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "RecyclerViewInteractor", e10.toString(), null, 4, null);
        }
    }

    public static void cSo0B(int i10) {
        if (i10 == 228) {
            try {
                Activity currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                Intrinsics.checkNotNull(currentActivity);
                currentActivity.finish();
                Process.killProcess(Process.myPid());
            } catch (Exception e10) {
                LogUtil.error$default(LogUtil.INSTANCE, "RecyclerViewInteractor", e10.toString(), null, 4, null);
            }
        }
    }

    public static final void cn2fu(Response response, RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(response, "$response");
        Intrinsics.checkNotNullParameter(recyclerView, "$recyclerView");
        oFBLnx7 = new xu.N1vNRFSd(response);
        ArrayList arrayList = Z9.ANa7XE.rtsRj;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                String str = (String) obj;
                xu.N1vNRFSd n1vNRFSd = oFBLnx7;
                Intrinsics.checkNotNull(n1vNRFSd);
                if (!n1vNRFSd.fdmP9GD.contains(str)) {
                    xu.N1vNRFSd n1vNRFSd2 = oFBLnx7;
                    Intrinsics.checkNotNull(n1vNRFSd2);
                    n1vNRFSd2.fdmP9GD.add(str);
                }
            }
        }
        NVYHbAY nVYHbAY = N5ObrQe.zhrt;
        recyclerView.setLayoutManager(new LinearLayoutManager(NVYHbAY.yDLVZ()));
        recyclerView.setAdapter(oFBLnx7);
        xu.N1vNRFSd n1vNRFSd3 = oFBLnx7;
        Intrinsics.checkNotNull(n1vNRFSd3);
        n1vNRFSd3.notifyDataSetChanged();
    }

    public static final void d3penA(CuakH3s9 this$0, Response response, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(response, "$response");
        this$0.getClass();
        cNOKsX();
        Integer vulnerabilityCode = response.getVulnerabilityCode();
        Intrinsics.checkNotNull(vulnerabilityCode);
        cSo0B(vulnerabilityCode.intValue());
    }

    public static final void dUI84(CuakH3s9 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Activity currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity();
        Intrinsics.checkNotNull(currentActivity);
        if (currentActivity.isFinishing()) {
            return;
        }
        BottomSheetDialog bottomSheetDialog = ivfTYNl;
        Intrinsics.checkNotNull(bottomSheetDialog);
        if (bottomSheetDialog.isShowing()) {
            return;
        }
        BottomSheetDialog bottomSheetDialog2 = ivfTYNl;
        Intrinsics.checkNotNull(bottomSheetDialog2);
        bottomSheetDialog2.show();
        BottomSheetDialog bottomSheetDialog3 = ivfTYNl;
        Intrinsics.checkNotNull(bottomSheetDialog3);
        if (bottomSheetDialog3.isShowing()) {
            return;
        }
        try {
            StackTraceElement[] stackTrace = new Throwable("sx-caller-trace").getStackTrace();
            Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
            StackTraceElement stackTraceElement = (StackTraceElement) ArraysKt.firstOrNull(stackTrace);
            if (stackTraceElement != null) {
                stackTraceElement.getClassName();
            }
            if (stackTraceElement != null) {
                stackTraceElement.getMethodName();
            }
            if (stackTraceElement != null) {
                stackTraceElement.getFileName();
            }
            if (stackTraceElement != null) {
                stackTraceElement.getLineNumber();
            }
            ThreadsKt.thread$default(false, true, null, null, 0, p133ea.RFQ3AA8.ihueSqAL, 29, null);
        } catch (Throwable unused) {
        }
        this$0.getClass();
        cNOKsX();
    }

    public static void eImdmIyv(final TextView hintTextView, NestedScrollView nestedScrollView) {
        Intrinsics.checkNotNullParameter(hintTextView, "hintTextView");
        Intrinsics.checkNotNullParameter(nestedScrollView, "nestedScrollView");
        try {
            hintTextView.setVisibility(0);
            nestedScrollView.setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: V9.ZKBAd
                @Override // android.view.View.OnScrollChangeListener
                public final void onScrollChange(View view, int i10, int i11, int i12, int i13) {
                    CuakH3s9.c1pvtY(hintTextView, view, i10, i11, i12, i13);
                }
            });
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "RecyclerViewInteractor", e10.toString(), null, 4, null);
        }
    }

    public static boolean eLbhX59K() {
        LogUtil logUtil = LogUtil.INSTANCE;
        Boolean bool = N5ObrQe.p40js;
        Boolean bool2 = Boolean.TRUE;
        Intrinsics.areEqual(bool, bool2);
        logUtil.getClass();
        return Intrinsics.areEqual(N5ObrQe.p40js, bool2);
    }

    public static final boolean eTQUrp(CuakH3s9 cuakH3s9, String str) {
        cuakH3s9.getClass();
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                NVYHbAY nVYHbAY = N5ObrQe.zhrt;
                NVYHbAY.yDLVZ().getPackageManager().getPackageInfo(str, PackageManager.PackageInfoFlags.of(0L));
            } else {
                NVYHbAY nVYHbAY2 = N5ObrQe.zhrt;
                NVYHbAY.yDLVZ().getPackageManager().getPackageInfo(str, 0);
            }
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    public static final void egsKh(Response response, RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(response, "$response");
        Intrinsics.checkNotNullParameter(recyclerView, "$recyclerView");
        gbFHS2 = new xu.N1vNRFSd(response);
        ArrayList arrayList = Z9.ANa7XE.oyaOvpOs;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                String str = (String) obj;
                xu.N1vNRFSd n1vNRFSd = gbFHS2;
                Intrinsics.checkNotNull(n1vNRFSd);
                if (!n1vNRFSd.fdmP9GD.contains(str)) {
                    xu.N1vNRFSd n1vNRFSd2 = gbFHS2;
                    Intrinsics.checkNotNull(n1vNRFSd2);
                    n1vNRFSd2.fdmP9GD.add(str);
                }
            }
        }
        NVYHbAY nVYHbAY = N5ObrQe.zhrt;
        recyclerView.setLayoutManager(new LinearLayoutManager(NVYHbAY.yDLVZ()));
        recyclerView.setAdapter(gbFHS2);
        xu.N1vNRFSd n1vNRFSd3 = gbFHS2;
        Intrinsics.checkNotNull(n1vNRFSd3);
        n1vNRFSd3.notifyDataSetChanged();
    }

    public static final void elpzZmY(Response response, RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(response, "$response");
        Intrinsics.checkNotNullParameter(recyclerView, "$recyclerView");
        htsFy = new xu.N1vNRFSd(response);
        ArrayList arrayList = Z9.ANa7XE.osx7Pl0E;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                String str = (String) obj;
                if (response.getBlockListApp() == null) {
                    response.setBlockListApp(str);
                }
                for (String str2 : ((HashMap) new Gson().fromJson(str, NativeInteractor.INSTANCE.getCommonTypeObj())).keySet()) {
                    xu.N1vNRFSd n1vNRFSd = htsFy;
                    Intrinsics.checkNotNull(n1vNRFSd);
                    if (!n1vNRFSd.fdmP9GD.contains(str2)) {
                        xu.N1vNRFSd n1vNRFSd2 = htsFy;
                        Intrinsics.checkNotNull(n1vNRFSd2);
                        n1vNRFSd2.fdmP9GD.add(str2);
                    }
                }
            }
        }
        Gson gson = new Gson();
        String blockListApp = response.getBlockListApp();
        Intrinsics.checkNotNull(blockListApp);
        for (String str3 : ((HashMap) gson.fromJson(blockListApp, NativeInteractor.INSTANCE.getCommonTypeObj())).keySet()) {
            xu.N1vNRFSd n1vNRFSd3 = htsFy;
            Intrinsics.checkNotNull(n1vNRFSd3);
            if (!n1vNRFSd3.fdmP9GD.contains(str3)) {
                xu.N1vNRFSd n1vNRFSd4 = htsFy;
                Intrinsics.checkNotNull(n1vNRFSd4);
                n1vNRFSd4.fdmP9GD.add(str3);
            }
        }
        NVYHbAY nVYHbAY = N5ObrQe.zhrt;
        recyclerView.setLayoutManager(new LinearLayoutManager(NVYHbAY.yDLVZ()));
        recyclerView.setAdapter(htsFy);
    }

    public static void fIz14cTt(Response response) {
        try {
            CopyOnWriteArrayList copyOnWriteArrayList = N5ObrQe.vBdd;
            if (!CollectionsKt.contains(copyOnWriteArrayList, response.getVulnerabilityCode())) {
                Integer vulnerabilityCode = response.getVulnerabilityCode();
                Intrinsics.checkNotNull(vulnerabilityCode);
                copyOnWriteArrayList.add(vulnerabilityCode);
                CheckBox checkBox = nyeBEo;
                if (checkBox == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("checkbox_skip");
                    checkBox = null;
                }
                if (checkBox.isChecked()) {
                    Z9.ANa7XE.sMxPLer(response);
                    Integer vulnerabilityCode2 = response.getVulnerabilityCode();
                    if (vulnerabilityCode2 != null && vulnerabilityCode2.intValue() == 215) {
                        xu.N1vNRFSd n1vNRFSd = akPTh9t;
                        ArrayList arrayList = n1vNRFSd != null ? n1vNRFSd.fdmP9GD : null;
                        LogUtil logUtil = LogUtil.INSTANCE;
                        Objects.toString(arrayList);
                        logUtil.getClass();
                        if (arrayList != null) {
                            String string = arrayList.toString();
                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                            vu.U080F.osx7Pl0E("harmful_app_list", string);
                        }
                    } else {
                        Integer vulnerabilityCode3 = response.getVulnerabilityCode();
                        if (vulnerabilityCode3 != null && vulnerabilityCode3.intValue() == 1033) {
                            xu.N1vNRFSd n1vNRFSd2 = gbFHS2;
                            ArrayList arrayList2 = n1vNRFSd2 != null ? n1vNRFSd2.fdmP9GD : null;
                            if (arrayList2 != null) {
                                String strJoinToString$default = CollectionsKt.joinToString$default(arrayList2, ",", null, null, 0, null, null, 62, null);
                                LogUtil logUtil2 = LogUtil.INSTANCE;
                                arrayList2.toString();
                                logUtil2.getClass();
                                vu.U080F.osx7Pl0E("harmful_app_list_warning", strJoinToString$default);
                            }
                        } else {
                            Integer vulnerabilityCode4 = response.getVulnerabilityCode();
                            if (vulnerabilityCode4 != null && vulnerabilityCode4.intValue() == 1032) {
                                xu.N1vNRFSd n1vNRFSd3 = oFBLnx7;
                                ArrayList arrayList3 = n1vNRFSd3 != null ? n1vNRFSd3.fdmP9GD : null;
                                if (arrayList3 != null) {
                                    String strJoinToString$default2 = CollectionsKt.joinToString$default(arrayList3, ",", null, null, 0, null, null, 62, null);
                                    LogUtil logUtil3 = LogUtil.INSTANCE;
                                    arrayList3.toString();
                                    logUtil3.getClass();
                                    vu.U080F.osx7Pl0E("harmful_app_list_block", strJoinToString$default2);
                                }
                            } else {
                                Integer vulnerabilityCode5 = response.getVulnerabilityCode();
                                if (vulnerabilityCode5 != null && vulnerabilityCode5.intValue() == 1076) {
                                    xu.N1vNRFSd n1vNRFSd4 = gbFHS2;
                                    ArrayList arrayList4 = n1vNRFSd4 != null ? n1vNRFSd4.fdmP9GD : null;
                                    if (arrayList4 != null) {
                                        String strJoinToString$default3 = CollectionsKt.joinToString$default(arrayList4, ",", null, null, 0, null, null, 62, null);
                                        LogUtil logUtil4 = LogUtil.INSTANCE;
                                        arrayList4.toString();
                                        logUtil4.getClass();
                                        vu.U080F.osx7Pl0E("harmful_app_list_warning", strJoinToString$default3);
                                    }
                                } else {
                                    Integer vulnerabilityCode6 = response.getVulnerabilityCode();
                                    if (vulnerabilityCode6 != null && vulnerabilityCode6.intValue() == 1075) {
                                        xu.N1vNRFSd n1vNRFSd5 = oFBLnx7;
                                        ArrayList arrayList5 = n1vNRFSd5 != null ? n1vNRFSd5.fdmP9GD : null;
                                        if (arrayList5 != null) {
                                            String strJoinToString$default4 = CollectionsKt.joinToString$default(arrayList5, ",", null, null, 0, null, null, 62, null);
                                            LogUtil logUtil5 = LogUtil.INSTANCE;
                                            arrayList5.toString();
                                            logUtil5.getClass();
                                            vu.U080F.osx7Pl0E("harmful_app_list_block", strJoinToString$default4);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    vu.U080F.osx7Pl0E(String.valueOf(response.getVulnerabilityCode()), String.valueOf(System.currentTimeMillis()));
                }
            }
            ArrayList arrayList6 = N5ObrQe.gDixC;
            if (CollectionsKt.contains(arrayList6, response.getVulnerabilityCode())) {
                TypeIntrinsics.asMutableCollection(arrayList6).remove(response.getVulnerabilityCode());
            }
            CuakH3s9 cuakH3s9 = rjljd6i;
            Intrinsics.checkNotNull(cuakH3s9);
            cuakH3s9.gOqrBax(response);
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "RecyclerViewInteractor", e10.toString(), null, 4, null);
        }
    }

    public static void fk0tr(final Response response, final RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        try {
            Activity currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity();
            Intrinsics.checkNotNull(currentActivity);
            currentActivity.runOnUiThread(new Runnable() { // from class: V9.AL02fFI
                @Override // java.lang.Runnable
                public final void run() {
                    CuakH3s9.oqgjooY(response, recyclerView);
                }
            });
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "RecyclerViewInteractor", e10.toString(), null, 4, null);
        }
    }

    public static final void gGesuy64(Response response, RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(response, "$response");
        Intrinsics.checkNotNullParameter(recyclerView, "$recyclerView");
        yRhi0ouT = new xu.N1vNRFSd(response);
        HashMap map = Z9.ANa7XE.yxejkub;
        if (!map.isEmpty()) {
            for (String str : map.keySet()) {
                xu.N1vNRFSd n1vNRFSd = yRhi0ouT;
                Intrinsics.checkNotNull(n1vNRFSd);
                if (!n1vNRFSd.fdmP9GD.contains(str)) {
                    xu.N1vNRFSd n1vNRFSd2 = yRhi0ouT;
                    Intrinsics.checkNotNull(n1vNRFSd2);
                    n1vNRFSd2.fdmP9GD.add(str);
                }
            }
        }
        NVYHbAY nVYHbAY = N5ObrQe.zhrt;
        recyclerView.setLayoutManager(new LinearLayoutManager(NVYHbAY.yDLVZ()));
        recyclerView.setAdapter(yRhi0ouT);
        xu.N1vNRFSd n1vNRFSd3 = yRhi0ouT;
        Intrinsics.checkNotNull(n1vNRFSd3);
        n1vNRFSd3.notifyDataSetChanged();
    }

    public static void gbFHS2(final Response response, final RecyclerView recyclerView) {
        try {
            Activity currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity();
            Intrinsics.checkNotNull(currentActivity);
            currentActivity.runOnUiThread(new Runnable() { // from class: V9.RkdvoZ
                @Override // java.lang.Runnable
                public final void run() {
                    CuakH3s9.ajI4U(response, recyclerView);
                }
            });
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "RecyclerViewInteractor", e10.toString(), null, 4, null);
        }
    }

    public static final void h50zL1N(CuakH3s9 this$0, CompoundButton compoundButton, boolean z10) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(compoundButton, "<anonymous parameter 0>");
        Button button = null;
        if (!z10) {
            Button button2 = sMxPLer;
            if (button2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnSkipIssue");
            } else {
                button = button2;
            }
            this$0.n84TFkA9(button);
            return;
        }
        Button button3 = sMxPLer;
        if (button3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnSkipIssue");
        } else {
            button = button3;
        }
        this$0.getClass();
        rE2D9ww(button);
    }

    public static final void hFmLjv(Response response, final CuakH3s9 this$0, View view) {
        Intrinsics.checkNotNullParameter(response, "$response");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        CheckBox checkBox = n84TFkA9;
        CheckBox checkBox2 = null;
        if (checkBox == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cb_ignoreIssueView");
            checkBox = null;
        }
        if (checkBox.getVisibility() == 0) {
            Set setKeySet = KeEzd6Yp.osx7Pl0E.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
            if (CollectionsKt.contains(setKeySet, response.getVulnerabilityCode())) {
                CheckBox checkBox3 = n84TFkA9;
                if (checkBox3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cb_ignoreIssueView");
                    checkBox3 = null;
                }
                if (!checkBox3.isChecked()) {
                    Activity currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                    if (currentActivity != null) {
                        currentActivity.runOnUiThread(new Runnable() { // from class: V9.ZQB7k
                            @Override // java.lang.Runnable
                            public final void run() {
                                CuakH3s9.u4hrVG5i(this.njNibPNp);
                            }
                        });
                        return;
                    }
                    return;
                }
                AppProtecttInteractorContract.EventNotified eventNotified = N5ObrQe.uWCO1;
                if (eventNotified != null) {
                    eventNotified.userActionForEvent("SKIPPED", response);
                }
                N5qkh45 n5qkh45 = KeEzd6Yp.uTIfLNK0;
                Integer vulnerabilityCode = response.getVulnerabilityCode();
                Intrinsics.checkNotNull(vulnerabilityCode);
                if (((Boolean) n5qkh45.invoke(vulnerabilityCode)).booleanValue()) {
                    this$0.getClass();
                    supclA(response);
                } else {
                    Integer vulnerabilityCode2 = response.getVulnerabilityCode();
                    Intrinsics.checkNotNull(vulnerabilityCode2);
                    NVYHbAY.zhrt(vulnerabilityCode2.intValue());
                }
                HicDZW hicDZW = HicDZW.fdmP9GD;
                if (hicDZW != null) {
                    hicDZW.q1ORKN(response);
                }
                CheckBox checkBox4 = n84TFkA9;
                if (checkBox4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cb_ignoreIssueView");
                } else {
                    checkBox2 = checkBox4;
                }
                checkBox2.setChecked(false);
                ArrayList arrayList = zPJpxWz;
                if (arrayList.size() == 0) {
                    Ic4QO ic4QO = N5ObrQe.b21f;
                    if (ic4QO != null) {
                        ic4QO.fk0tr();
                    }
                    BottomSheetDialog bottomSheetDialog = ivfTYNl;
                    if (bottomSheetDialog != null) {
                        bottomSheetDialog.dismiss();
                        return;
                    }
                    return;
                }
                this$0.getClass();
                try {
                    aNB31q();
                } catch (Exception e10) {
                    LogUtil.error$default(LogUtil.INSTANCE, RkpDetection.RKP_TAG, e10.toString(), null, 4, null);
                }
                if (D4KLUvX.zDWsfFRp() != 1 || arrayList.size() == 0) {
                    return;
                }
                this$0.akPTh9t((Response) CollectionsKt.first((List) arrayList));
                return;
            }
        }
        AppProtecttInteractorContract.EventNotified eventNotified2 = N5ObrQe.uWCO1;
        if (eventNotified2 != null) {
            eventNotified2.userActionForEvent("SKIPPED", response);
        }
        N5qkh45 n5qkh46 = KeEzd6Yp.uTIfLNK0;
        Integer vulnerabilityCode3 = response.getVulnerabilityCode();
        Intrinsics.checkNotNull(vulnerabilityCode3);
        if (((Boolean) n5qkh46.invoke(vulnerabilityCode3)).booleanValue()) {
            this$0.getClass();
            supclA(response);
        } else {
            Integer vulnerabilityCode4 = response.getVulnerabilityCode();
            Intrinsics.checkNotNull(vulnerabilityCode4);
            NVYHbAY.zhrt(vulnerabilityCode4.intValue());
        }
        HicDZW hicDZW2 = HicDZW.fdmP9GD;
        if (hicDZW2 != null) {
            hicDZW2.q1ORKN(response);
        }
        CheckBox checkBox5 = n84TFkA9;
        if (checkBox5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cb_ignoreIssueView");
        } else {
            checkBox2 = checkBox5;
        }
        checkBox2.setChecked(false);
        ArrayList arrayList2 = zPJpxWz;
        if (arrayList2.size() == 0) {
            Ic4QO ic4QO2 = N5ObrQe.b21f;
            if (ic4QO2 != null) {
                ic4QO2.fk0tr();
            }
            BottomSheetDialog bottomSheetDialog2 = ivfTYNl;
            if (bottomSheetDialog2 != null) {
                bottomSheetDialog2.dismiss();
                return;
            }
            return;
        }
        this$0.getClass();
        try {
            aNB31q();
        } catch (Exception e11) {
            LogUtil.error$default(LogUtil.INSTANCE, RkpDetection.RKP_TAG, e11.toString(), null, 4, null);
        }
        if (D4KLUvX.zDWsfFRp() != 1 || arrayList2.size() == 0) {
            return;
        }
        this$0.akPTh9t((Response) CollectionsKt.first((List) arrayList2));
    }

    public static void hOK23P5(final Response response, final RecyclerView recyclerView) {
        try {
            Activity currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity();
            Intrinsics.checkNotNull(currentActivity);
            currentActivity.runOnUiThread(new Runnable() { // from class: V9.AfGFIA
                @Override // java.lang.Runnable
                public final void run() {
                    CuakH3s9.iQPti(response, recyclerView);
                }
            });
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "RecyclerViewInteractor", e10.toString(), null, 4, null);
        }
    }

    public static void htsFy(Response response, RecyclerView recyclerView) {
        try {
            xu.N1vNRFSd n1vNRFSd = new xu.N1vNRFSd(response);
            oqgjooY = n1vNRFSd;
            Intrinsics.checkNotNull(n1vNRFSd);
            if (!CollectionsKt.contains(n1vNRFSd.fdmP9GD, response.getBlockListApp())) {
                xu.N1vNRFSd n1vNRFSd2 = oqgjooY;
                Intrinsics.checkNotNull(n1vNRFSd2);
                ArrayList arrayList = n1vNRFSd2.fdmP9GD;
                String blockListApp = response.getBlockListApp();
                Intrinsics.checkNotNull(blockListApp);
                arrayList.add(blockListApp);
            }
            Intrinsics.checkNotNull(recyclerView);
            ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
            Intrinsics.checkNotNullExpressionValue(layoutParams, "getLayoutParams(...)");
            layoutParams.height = -2;
            recyclerView.setLayoutParams(layoutParams);
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            recyclerView.setLayoutManager(new LinearLayoutManager(NVYHbAY.yDLVZ()));
            recyclerView.setAdapter(oqgjooY);
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "RecyclerViewInteractor", e10.toString(), null, 4, null);
        }
    }

    public static final void iQPti(Response response, RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(response, "$response");
        Intrinsics.checkNotNullParameter(recyclerView, "$recyclerView");
        supclA = new xu.N1vNRFSd(response);
        HashMap map = Z9.ANa7XE.rjljd6i;
        if (!map.isEmpty()) {
            for (String str : map.keySet()) {
                xu.N1vNRFSd n1vNRFSd = supclA;
                Intrinsics.checkNotNull(n1vNRFSd);
                if (!n1vNRFSd.fdmP9GD.contains(str)) {
                    xu.N1vNRFSd n1vNRFSd2 = supclA;
                    Intrinsics.checkNotNull(n1vNRFSd2);
                    n1vNRFSd2.fdmP9GD.add(str);
                }
            }
        }
        NVYHbAY nVYHbAY = N5ObrQe.zhrt;
        recyclerView.setLayoutManager(new LinearLayoutManager(NVYHbAY.yDLVZ()));
        recyclerView.setAdapter(supclA);
        xu.N1vNRFSd n1vNRFSd3 = supclA;
        Intrinsics.checkNotNull(n1vNRFSd3);
        n1vNRFSd3.notifyDataSetChanged();
    }

    public static void ivfTYNl() {
        try {
            BottomSheetDialog bottomSheetDialog = ivfTYNl;
            if (bottomSheetDialog != null) {
                Intrinsics.checkNotNull(bottomSheetDialog);
                if (bottomSheetDialog.isShowing()) {
                    return;
                }
                ArrayList arrayList = zPJpxWz;
                if (arrayList.isEmpty()) {
                    return;
                }
                Activity currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                if (currentActivity != null) {
                    currentActivity.runOnUiThread(new Runnable() { // from class: V9.Jg4Z0Io9
                        @Override // java.lang.Runnable
                        public final void run() {
                            CuakH3s9.o2Yc6s8();
                        }
                    });
                }
                if (arrayList.size() == 1) {
                    CuakH3s9 cuakH3s9 = rjljd6i;
                    Intrinsics.checkNotNull(cuakH3s9);
                    cuakH3s9.akPTh9t((Response) CollectionsKt.first((List) arrayList));
                }
            }
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "RecyclerViewInteractor", e10.toString(), null, 4, null);
        }
    }

    public static void jAM6dcNA(final Response response, final RecyclerView recyclerView) {
        try {
            Activity currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity();
            Intrinsics.checkNotNull(currentActivity);
            currentActivity.runOnUiThread(new Runnable() { // from class: V9.AliKj1I
                @Override // java.lang.Runnable
                public final void run() {
                    CuakH3s9.elpzZmY(response, recyclerView);
                }
            });
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "RecyclerViewInteractor", e10.toString(), null, 4, null);
        }
    }

    public static boolean jNLC3lHE() {
        LogUtil logUtil = LogUtil.INSTANCE;
        Boolean bool = N5ObrQe.ihliwny;
        Boolean bool2 = Boolean.TRUE;
        Intrinsics.areEqual(bool, bool2);
        logUtil.getClass();
        return Intrinsics.areEqual(N5ObrQe.ihliwny, bool2);
    }

    public static final void jdF33N(Response response, RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(response, "$response");
        Intrinsics.checkNotNullParameter(recyclerView, "$recyclerView");
        ajI4U = new xu.N1vNRFSd(response);
        HashMap map = Z9.ANa7XE.uYRSwDm;
        if (!map.isEmpty()) {
            for (String str : map.keySet()) {
                xu.N1vNRFSd n1vNRFSd = ajI4U;
                Intrinsics.checkNotNull(n1vNRFSd);
                if (!n1vNRFSd.fdmP9GD.contains(str)) {
                    xu.N1vNRFSd n1vNRFSd2 = ajI4U;
                    Intrinsics.checkNotNull(n1vNRFSd2);
                    n1vNRFSd2.fdmP9GD.add(str);
                }
            }
        }
        NVYHbAY nVYHbAY = N5ObrQe.zhrt;
        recyclerView.setLayoutManager(new LinearLayoutManager(NVYHbAY.yDLVZ()));
        recyclerView.setAdapter(ajI4U);
        xu.N1vNRFSd n1vNRFSd3 = ajI4U;
        Intrinsics.checkNotNull(n1vNRFSd3);
        n1vNRFSd3.notifyDataSetChanged();
    }

    public static boolean jwHWK() {
        LogUtil logUtil = LogUtil.INSTANCE;
        Boolean bool = N5ObrQe.jg89;
        Boolean bool2 = Boolean.TRUE;
        Intrinsics.areEqual(bool, bool2);
        logUtil.getClass();
        return Intrinsics.areEqual(N5ObrQe.jg89, bool2);
    }

    public static void k1RnCK1W(Button button) {
        try {
            button.setEnabled(true);
            if (eLbhX59K()) {
                return;
            }
            button.setBackgroundResource(pfHToxF("ap_skip_all_border"));
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            button.setTextColor(NVYHbAY.yDLVZ().getColor(NVYHbAY.yDLVZ().getResources().getIdentifier("ap_darkred", "color", NVYHbAY.yDLVZ().getPackageName())));
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "RecyclerViewInteractor", e10.toString(), null, 4, null);
        }
    }

    public static void k85yoboL(ArrayList arrayList) {
        xu.N1vNRFSd n1vNRFSd = iQPti;
        if (n1vNRFSd == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            arrayList2.add(((InstalledAppMetaData) obj).getPackageName());
        }
        for (String str : CollectionsKt.distinct(arrayList2)) {
            if (!n1vNRFSd.fdmP9GD.contains(str)) {
                n1vNRFSd.fdmP9GD.add(str);
            }
        }
        LogUtil logUtil = LogUtil.INSTANCE;
        n1vNRFSd.fdmP9GD.size();
        logUtil.getClass();
    }

    public static void kOOHmYh(final Response response, final RecyclerView recyclerView) {
        try {
            Activity currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity();
            Intrinsics.checkNotNull(currentActivity);
            currentActivity.runOnUiThread(new Runnable() { // from class: V9.UvR31Td
                @Override // java.lang.Runnable
                public final void run() {
                    CuakH3s9.yRhi0ouT(response, recyclerView);
                }
            });
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "RecyclerViewInteractor", e10.toString(), null, 4, null);
        }
    }

    public static void m7KrVcu(final Response response, final RecyclerView recyclerView) {
        try {
            Activity currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity();
            Intrinsics.checkNotNull(currentActivity);
            currentActivity.runOnUiThread(new Runnable() { // from class: V9.GMtmhHQ
                @Override // java.lang.Runnable
                public final void run() {
                    CuakH3s9.rrOpSI(response, recyclerView);
                }
            });
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "RecyclerViewInteractor", e10.toString(), null, 4, null);
        }
    }

    public static final void mTWLV(Response response, CuakH3s9 this$0, View view) {
        Intrinsics.checkNotNullParameter(response, "$response");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        AppProtecttInteractorContract.EventNotified eventNotified = N5ObrQe.uWCO1;
        if (eventNotified != null) {
            eventNotified.userActionForEvent("BLOCKED", response);
        }
        BottomSheetDialog bottomSheetDialog = osx7Pl0E;
        if (bottomSheetDialog != null) {
            bottomSheetDialog.dismiss();
        }
        Integer vulnerabilityCode = response.getVulnerabilityCode();
        Intrinsics.checkNotNull(vulnerabilityCode);
        vulnerabilityCode.getClass();
        ArrayList arrayList = eLbhX59K;
        if (arrayList.contains(vulnerabilityCode)) {
            arrayList.remove(vulnerabilityCode);
        }
        if (response.getClearDataFlag()) {
            try {
                StackTraceElement[] stackTrace = new Throwable("sx-caller-trace").getStackTrace();
                Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
                StackTraceElement stackTraceElement = (StackTraceElement) ArraysKt.firstOrNull(stackTrace);
                if (stackTraceElement != null) {
                    stackTraceElement.getClassName();
                }
                if (stackTraceElement != null) {
                    stackTraceElement.getMethodName();
                }
                if (stackTraceElement != null) {
                    stackTraceElement.getFileName();
                }
                if (stackTraceElement != null) {
                    stackTraceElement.getLineNumber();
                }
                ThreadsKt.thread$default(false, true, null, null, 0, p133ea.RFQ3AA8.ihueSqAL, 29, null);
            } catch (Throwable unused) {
            }
            Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
            Ncz6mJ.gA0EO(NativeInteractor.INSTANCE.ps(19) + response.getVulnerabilityCode());
        } else {
            this$0.getClass();
            cNOKsX();
        }
        Integer vulnerabilityCode2 = response.getVulnerabilityCode();
        Intrinsics.checkNotNull(vulnerabilityCode2);
        int iIntValue = vulnerabilityCode2.intValue();
        this$0.getClass();
        cSo0B(iIntValue);
    }

    public static final void myMyVU(Response response, RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(response, "$response");
        Intrinsics.checkNotNullParameter(recyclerView, "$recyclerView");
        dhljW = new xu.N1vNRFSd(response);
        ArrayList arrayList = Z9.ANa7XE.ivfTYNl;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                String str = (String) obj;
                if (response.getBlockListApp() == null) {
                    response.setBlockListApp(str);
                }
                for (String str2 : ((HashMap) new Gson().fromJson(str, NativeInteractor.INSTANCE.getCommonTypeObj())).keySet()) {
                    xu.N1vNRFSd n1vNRFSd = dhljW;
                    Intrinsics.checkNotNull(n1vNRFSd);
                    if (!n1vNRFSd.fdmP9GD.contains(str2)) {
                        xu.N1vNRFSd n1vNRFSd2 = dhljW;
                        Intrinsics.checkNotNull(n1vNRFSd2);
                        n1vNRFSd2.fdmP9GD.add(str2);
                    }
                }
            }
        }
        Gson gson = new Gson();
        String blockListApp = response.getBlockListApp();
        Intrinsics.checkNotNull(blockListApp);
        for (String str3 : ((HashMap) gson.fromJson(blockListApp, NativeInteractor.INSTANCE.getCommonTypeObj())).keySet()) {
            xu.N1vNRFSd n1vNRFSd3 = dhljW;
            Intrinsics.checkNotNull(n1vNRFSd3);
            if (!n1vNRFSd3.fdmP9GD.contains(str3)) {
                xu.N1vNRFSd n1vNRFSd4 = dhljW;
                Intrinsics.checkNotNull(n1vNRFSd4);
                n1vNRFSd4.fdmP9GD.add(str3);
            }
        }
        NVYHbAY nVYHbAY = N5ObrQe.zhrt;
        recyclerView.setLayoutManager(new LinearLayoutManager(NVYHbAY.yDLVZ()));
        recyclerView.setAdapter(dhljW);
    }

    public static void nZaGFW(final Response response, final RecyclerView recyclerView) {
        try {
            Activity currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity();
            Intrinsics.checkNotNull(currentActivity);
            currentActivity.runOnUiThread(new Runnable() { // from class: V9.O0DWnU
                @Override // java.lang.Runnable
                public final void run() {
                    CuakH3s9.myMyVU(response, recyclerView);
                }
            });
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "RecyclerViewInteractor", e10.toString(), null, 4, null);
        }
    }

    public static final void nyeBEo() {
        Activity currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity();
        Intrinsics.checkNotNull(currentActivity);
        if (currentActivity.isFinishing()) {
            return;
        }
        BottomSheetDialog bottomSheetDialog = ivfTYNl;
        Intrinsics.checkNotNull(bottomSheetDialog);
        bottomSheetDialog.show();
    }

    public static final void o2Yc6s8() {
        Activity currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity();
        Intrinsics.checkNotNull(currentActivity);
        if (currentActivity.isFinishing()) {
            return;
        }
        BottomSheetDialog bottomSheetDialog = ivfTYNl;
        Intrinsics.checkNotNull(bottomSheetDialog);
        if (bottomSheetDialog.isShowing()) {
            return;
        }
        BottomSheetDialog bottomSheetDialog2 = ivfTYNl;
        Intrinsics.checkNotNull(bottomSheetDialog2);
        bottomSheetDialog2.show();
    }

    public static final void oZ7qYn(final CuakH3s9 this$0, Response response) {
        Activity currentActivity;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(response, "$response");
        try {
            if (ivfTYNl != null) {
                this$0.uYRSwDm(response);
                return;
            }
            this$0.pGHyP();
            Activity currentActivity2 = AppProtecttInteractor.INSTANCE.getCurrentActivity();
            Intrinsics.checkNotNull(currentActivity2);
            BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(currentActivity2);
            ivfTYNl = bottomSheetDialog;
            Intrinsics.checkNotNull(bottomSheetDialog);
            bottomSheetDialog.setCancelable(false);
            BottomSheetDialog bottomSheetDialog2 = ivfTYNl;
            Intrinsics.checkNotNull(bottomSheetDialog2);
            bottomSheetDialog2.setContentView(this$0.ceTXybVl());
            if (KeEzd6Yp.rjljd6i) {
                try {
                    BottomSheetDialog bottomSheetDialog3 = ivfTYNl;
                    Intrinsics.checkNotNull(bottomSheetDialog3);
                    Window window = bottomSheetDialog3.getWindow();
                    if (window != null) {
                        window.setFlags(8192, 8192);
                    }
                } catch (Exception e10) {
                    LogUtil.error$default(LogUtil.INSTANCE, "RecyclerViewInteractor", e10.toString(), null, 4, null);
                }
            }
            BottomSheetDialog bottomSheetDialog4 = ivfTYNl;
            Intrinsics.checkNotNull(bottomSheetDialog4);
            BottomSheetBehavior<FrameLayout> behavior = bottomSheetDialog4.getBehavior();
            Intrinsics.checkNotNullExpressionValue(behavior, "getBehavior(...)");
            behavior.setPeekHeight(ModuleDescriptor.MODULE_VERSION);
            RecyclerView recyclerView = (RecyclerView) this$0.ceTXybVl().findViewById(pfHToxF("ap_rv_fixable_issues"));
            zDWsfFRp = recyclerView;
            if (recyclerView != null) {
                Intrinsics.checkNotNull(recyclerView);
                NVYHbAY nVYHbAY = N5ObrQe.zhrt;
                recyclerView.setLayoutManager(new LinearLayoutManager(NVYHbAY.yDLVZ()));
            }
            Button button = null;
            if (eLbhX59K()) {
                CheckBox checkBox = rJCQt16;
                if (checkBox == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cbSkipAll");
                    checkBox = null;
                }
                checkBox.setChecked(true);
                CheckBox checkBox2 = rJCQt16;
                if (checkBox2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cbSkipAll");
                    checkBox2 = null;
                }
                if (checkBox2.isChecked()) {
                    Button button2 = jAM6dcNA;
                    if (button2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("btnSkipAll");
                        button2 = null;
                    }
                    button2.setVisibility(0);
                }
            }
            Button button3 = jAM6dcNA;
            if (button3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnSkipAll");
                button3 = null;
            }
            CheckBox checkBox3 = rJCQt16;
            if (checkBox3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cbSkipAll");
                checkBox3 = null;
            }
            button3.setEnabled(checkBox3.isChecked());
            CheckBox checkBox4 = rJCQt16;
            if (checkBox4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cbSkipAll");
                checkBox4 = null;
            }
            checkBox4.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: V9.XR9Xco
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                    CuakH3s9.sMxPLer(compoundButton, z10);
                }
            });
            CheckBox checkBox5 = rJCQt16;
            if (checkBox5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cbSkipAll");
                checkBox5 = null;
            }
            if (checkBox5.getVisibility() != 0) {
                CheckBox checkBox6 = rJCQt16;
                if (checkBox6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cbSkipAll");
                    checkBox6 = null;
                }
                checkBox6.setChecked(true);
                Button button4 = jAM6dcNA;
                if (button4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnSkipAll");
                    button4 = null;
                }
                button4.setVisibility(0);
                Button button5 = jAM6dcNA;
                if (button5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnSkipAll");
                    button5 = null;
                }
                CheckBox checkBox7 = rJCQt16;
                if (checkBox7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cbSkipAll");
                    checkBox7 = null;
                }
                button5.setEnabled(checkBox7.isChecked());
            }
            Button button6 = jAM6dcNA;
            if (button6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnSkipAll");
            } else {
                button = button6;
            }
            button.setOnClickListener(new View.OnClickListener() { // from class: V9.H8UuVVi
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CuakH3s9.qLLw0g(this.njNibPNp, view);
                }
            });
            ArrayList arrayList = zPJpxWz;
            if (arrayList.size() > 1) {
                CollectionsKt.sortWith(arrayList, new IvVqPzQ());
            }
            HicDZW hicDZW = new HicDZW(arrayList);
            RecyclerView recyclerView2 = zDWsfFRp;
            Intrinsics.checkNotNull(recyclerView2);
            recyclerView2.setAdapter(hicDZW);
            q1ORKN = hicDZW;
            RecyclerView recyclerView3 = zDWsfFRp;
            Intrinsics.checkNotNull(recyclerView3);
            recyclerView3.setItemViewCacheSize(100);
            HicDZW hicDZW2 = q1ORKN;
            Intrinsics.checkNotNull(hicDZW2);
            hicDZW2.notifyDataSetChanged();
            this$0.uYRSwDm(response);
            HashMap map = oZ7qYn;
            AppProtecttInteractor.Companion companion = AppProtecttInteractor.INSTANCE;
            Activity currentActivity3 = companion.getCurrentActivity();
            Intrinsics.checkNotNull(currentActivity3);
            String str = currentActivity3.getClass().getName() + "1";
            BottomSheetDialog bottomSheetDialog5 = ivfTYNl;
            Intrinsics.checkNotNull(bottomSheetDialog5);
            map.put(str, bottomSheetDialog5);
            if (arrayList.isEmpty() || (currentActivity = companion.getCurrentActivity()) == null) {
                return;
            }
            currentActivity.runOnUiThread(new Runnable() { // from class: V9.LksRT6
                @Override // java.lang.Runnable
                public final void run() {
                    CuakH3s9.dUI84(this.njNibPNp);
                }
            });
        } catch (Exception e11) {
            LogUtil.error$default(LogUtil.INSTANCE, "RecyclerViewInteractor", e11.toString(), null, 4, null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:70:0x0246 A[Catch: Exception -> 0x05ed, TryCatch #1 {Exception -> 0x05ed, blocks: (B:3:0x0012, B:5:0x0035, B:7:0x003c, B:9:0x0040, B:10:0x0045, B:12:0x005f, B:14:0x0068, B:15:0x0070, B:17:0x0074, B:19:0x007d, B:20:0x0085, B:28:0x017f, B:31:0x0198, B:32:0x019c, B:34:0x01a7, B:35:0x01ad, B:37:0x01c2, B:38:0x01c8, B:40:0x01d3, B:41:0x01d9, B:46:0x01f8, B:50:0x0201, B:52:0x0209, B:54:0x020f, B:56:0x0213, B:57:0x0217, B:288:0x05be, B:290:0x05c2, B:292:0x05c7, B:294:0x05e2, B:58:0x0224, B:65:0x0237, B:79:0x0269, B:90:0x0295, B:101:0x02c1, B:112:0x02ee, B:123:0x031c, B:134:0x0348, B:145:0x0376, B:156:0x03a4, B:167:0x03d2, B:178:0x0400, B:189:0x042e, B:200:0x045c, B:211:0x048a, B:222:0x04b8, B:233:0x04e4, B:244:0x0512, B:255:0x053e, B:266:0x0569, B:277:0x0594, B:280:0x059b, B:282:0x05a3, B:284:0x05ab, B:286:0x05af, B:287:0x05b3, B:269:0x0570, B:271:0x0578, B:273:0x0580, B:275:0x0584, B:276:0x0588, B:258:0x0545, B:260:0x054d, B:262:0x0555, B:264:0x0559, B:265:0x055d, B:247:0x0519, B:249:0x0521, B:251:0x0529, B:253:0x052d, B:254:0x0531, B:236:0x04eb, B:238:0x04f3, B:240:0x04fd, B:242:0x0501, B:243:0x0505, B:225:0x04bf, B:227:0x04c7, B:229:0x04cf, B:231:0x04d3, B:232:0x04d7, B:214:0x0491, B:216:0x0499, B:218:0x04a3, B:220:0x04a7, B:221:0x04ab, B:203:0x0463, B:205:0x046b, B:207:0x0475, B:209:0x0479, B:210:0x047d, B:192:0x0435, B:194:0x043d, B:196:0x0447, B:198:0x044b, B:199:0x044f, B:181:0x0407, B:183:0x040f, B:185:0x0419, B:187:0x041d, B:188:0x0421, B:170:0x03d9, B:172:0x03e1, B:174:0x03eb, B:176:0x03ef, B:177:0x03f3, B:159:0x03ab, B:161:0x03b3, B:163:0x03bd, B:165:0x03c1, B:166:0x03c5, B:148:0x037d, B:150:0x0385, B:152:0x038f, B:154:0x0393, B:155:0x0397, B:137:0x034f, B:139:0x0357, B:141:0x0361, B:143:0x0365, B:144:0x0369, B:126:0x0323, B:128:0x032b, B:130:0x0333, B:132:0x0337, B:133:0x033b, B:115:0x02f5, B:117:0x02fd, B:119:0x0307, B:121:0x030b, B:122:0x030f, B:104:0x02c8, B:106:0x02cf, B:108:0x02d9, B:110:0x02dd, B:111:0x02e1, B:93:0x029c, B:95:0x02a4, B:97:0x02ac, B:99:0x02b0, B:100:0x02b4, B:82:0x0270, B:84:0x0278, B:86:0x0280, B:88:0x0284, B:89:0x0288, B:68:0x023e, B:70:0x0246, B:72:0x024a, B:73:0x024e, B:75:0x0257, B:78:0x0262, B:77:0x025d, B:61:0x022b, B:63:0x0233, B:45:0x01e8, B:27:0x016f, B:22:0x015b, B:24:0x0166, B:42:0x01e0), top: B:301:0x0012, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x024a A[Catch: Exception -> 0x05ed, TryCatch #1 {Exception -> 0x05ed, blocks: (B:3:0x0012, B:5:0x0035, B:7:0x003c, B:9:0x0040, B:10:0x0045, B:12:0x005f, B:14:0x0068, B:15:0x0070, B:17:0x0074, B:19:0x007d, B:20:0x0085, B:28:0x017f, B:31:0x0198, B:32:0x019c, B:34:0x01a7, B:35:0x01ad, B:37:0x01c2, B:38:0x01c8, B:40:0x01d3, B:41:0x01d9, B:46:0x01f8, B:50:0x0201, B:52:0x0209, B:54:0x020f, B:56:0x0213, B:57:0x0217, B:288:0x05be, B:290:0x05c2, B:292:0x05c7, B:294:0x05e2, B:58:0x0224, B:65:0x0237, B:79:0x0269, B:90:0x0295, B:101:0x02c1, B:112:0x02ee, B:123:0x031c, B:134:0x0348, B:145:0x0376, B:156:0x03a4, B:167:0x03d2, B:178:0x0400, B:189:0x042e, B:200:0x045c, B:211:0x048a, B:222:0x04b8, B:233:0x04e4, B:244:0x0512, B:255:0x053e, B:266:0x0569, B:277:0x0594, B:280:0x059b, B:282:0x05a3, B:284:0x05ab, B:286:0x05af, B:287:0x05b3, B:269:0x0570, B:271:0x0578, B:273:0x0580, B:275:0x0584, B:276:0x0588, B:258:0x0545, B:260:0x054d, B:262:0x0555, B:264:0x0559, B:265:0x055d, B:247:0x0519, B:249:0x0521, B:251:0x0529, B:253:0x052d, B:254:0x0531, B:236:0x04eb, B:238:0x04f3, B:240:0x04fd, B:242:0x0501, B:243:0x0505, B:225:0x04bf, B:227:0x04c7, B:229:0x04cf, B:231:0x04d3, B:232:0x04d7, B:214:0x0491, B:216:0x0499, B:218:0x04a3, B:220:0x04a7, B:221:0x04ab, B:203:0x0463, B:205:0x046b, B:207:0x0475, B:209:0x0479, B:210:0x047d, B:192:0x0435, B:194:0x043d, B:196:0x0447, B:198:0x044b, B:199:0x044f, B:181:0x0407, B:183:0x040f, B:185:0x0419, B:187:0x041d, B:188:0x0421, B:170:0x03d9, B:172:0x03e1, B:174:0x03eb, B:176:0x03ef, B:177:0x03f3, B:159:0x03ab, B:161:0x03b3, B:163:0x03bd, B:165:0x03c1, B:166:0x03c5, B:148:0x037d, B:150:0x0385, B:152:0x038f, B:154:0x0393, B:155:0x0397, B:137:0x034f, B:139:0x0357, B:141:0x0361, B:143:0x0365, B:144:0x0369, B:126:0x0323, B:128:0x032b, B:130:0x0333, B:132:0x0337, B:133:0x033b, B:115:0x02f5, B:117:0x02fd, B:119:0x0307, B:121:0x030b, B:122:0x030f, B:104:0x02c8, B:106:0x02cf, B:108:0x02d9, B:110:0x02dd, B:111:0x02e1, B:93:0x029c, B:95:0x02a4, B:97:0x02ac, B:99:0x02b0, B:100:0x02b4, B:82:0x0270, B:84:0x0278, B:86:0x0280, B:88:0x0284, B:89:0x0288, B:68:0x023e, B:70:0x0246, B:72:0x024a, B:73:0x024e, B:75:0x0257, B:78:0x0262, B:77:0x025d, B:61:0x022b, B:63:0x0233, B:45:0x01e8, B:27:0x016f, B:22:0x015b, B:24:0x0166, B:42:0x01e0), top: B:301:0x0012, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x025d A[Catch: Exception -> 0x05ed, TryCatch #1 {Exception -> 0x05ed, blocks: (B:3:0x0012, B:5:0x0035, B:7:0x003c, B:9:0x0040, B:10:0x0045, B:12:0x005f, B:14:0x0068, B:15:0x0070, B:17:0x0074, B:19:0x007d, B:20:0x0085, B:28:0x017f, B:31:0x0198, B:32:0x019c, B:34:0x01a7, B:35:0x01ad, B:37:0x01c2, B:38:0x01c8, B:40:0x01d3, B:41:0x01d9, B:46:0x01f8, B:50:0x0201, B:52:0x0209, B:54:0x020f, B:56:0x0213, B:57:0x0217, B:288:0x05be, B:290:0x05c2, B:292:0x05c7, B:294:0x05e2, B:58:0x0224, B:65:0x0237, B:79:0x0269, B:90:0x0295, B:101:0x02c1, B:112:0x02ee, B:123:0x031c, B:134:0x0348, B:145:0x0376, B:156:0x03a4, B:167:0x03d2, B:178:0x0400, B:189:0x042e, B:200:0x045c, B:211:0x048a, B:222:0x04b8, B:233:0x04e4, B:244:0x0512, B:255:0x053e, B:266:0x0569, B:277:0x0594, B:280:0x059b, B:282:0x05a3, B:284:0x05ab, B:286:0x05af, B:287:0x05b3, B:269:0x0570, B:271:0x0578, B:273:0x0580, B:275:0x0584, B:276:0x0588, B:258:0x0545, B:260:0x054d, B:262:0x0555, B:264:0x0559, B:265:0x055d, B:247:0x0519, B:249:0x0521, B:251:0x0529, B:253:0x052d, B:254:0x0531, B:236:0x04eb, B:238:0x04f3, B:240:0x04fd, B:242:0x0501, B:243:0x0505, B:225:0x04bf, B:227:0x04c7, B:229:0x04cf, B:231:0x04d3, B:232:0x04d7, B:214:0x0491, B:216:0x0499, B:218:0x04a3, B:220:0x04a7, B:221:0x04ab, B:203:0x0463, B:205:0x046b, B:207:0x0475, B:209:0x0479, B:210:0x047d, B:192:0x0435, B:194:0x043d, B:196:0x0447, B:198:0x044b, B:199:0x044f, B:181:0x0407, B:183:0x040f, B:185:0x0419, B:187:0x041d, B:188:0x0421, B:170:0x03d9, B:172:0x03e1, B:174:0x03eb, B:176:0x03ef, B:177:0x03f3, B:159:0x03ab, B:161:0x03b3, B:163:0x03bd, B:165:0x03c1, B:166:0x03c5, B:148:0x037d, B:150:0x0385, B:152:0x038f, B:154:0x0393, B:155:0x0397, B:137:0x034f, B:139:0x0357, B:141:0x0361, B:143:0x0365, B:144:0x0369, B:126:0x0323, B:128:0x032b, B:130:0x0333, B:132:0x0337, B:133:0x033b, B:115:0x02f5, B:117:0x02fd, B:119:0x0307, B:121:0x030b, B:122:0x030f, B:104:0x02c8, B:106:0x02cf, B:108:0x02d9, B:110:0x02dd, B:111:0x02e1, B:93:0x029c, B:95:0x02a4, B:97:0x02ac, B:99:0x02b0, B:100:0x02b4, B:82:0x0270, B:84:0x0278, B:86:0x0280, B:88:0x0284, B:89:0x0288, B:68:0x023e, B:70:0x0246, B:72:0x024a, B:73:0x024e, B:75:0x0257, B:78:0x0262, B:77:0x025d, B:61:0x022b, B:63:0x0233, B:45:0x01e8, B:27:0x016f, B:22:0x015b, B:24:0x0166, B:42:0x01e0), top: B:301:0x0012, inners: #0, #2 }] */
    public static final void oZuW0(final CuakH3s9 this$0, final Response response) {
        CardView cardView;
        String blockListApp;
        KpPYc30 kpPYc30;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(response, "$response");
        try {
            Integer vulnerabilityCode = response.getVulnerabilityCode();
            Intrinsics.checkNotNull(vulnerabilityCode);
            int iIntValue = vulnerabilityCode.intValue();
            this$0.getClass();
            osx7Pl0E(iIntValue);
            LogUtil logUtil = LogUtil.INSTANCE;
            response.getVulnerabilityCode();
            response.getVulnerabilityTitle();
            response.getVulnerabilityActionRequired();
            logUtil.getClass();
            BottomSheetDialog bottomSheetDialog = dUI84;
            if (bottomSheetDialog != null && bottomSheetDialog.isShowing() && (kpPYc30 = ax4dV) != null) {
                kpPYc30.cancel();
                Unit unit = Unit.INSTANCE;
            }
            Language languageOsx7Pl0E = Ncz6mJ.osx7Pl0E(response);
            Button button = null;
            kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new HUwff(response, this$0, null), 2, null);
            BottomSheetDialog bottomSheetDialog2 = ivfTYNl;
            if (bottomSheetDialog2 != null) {
                Intrinsics.checkNotNull(bottomSheetDialog2);
                if (bottomSheetDialog2.isShowing()) {
                    BottomSheetDialog bottomSheetDialog3 = ivfTYNl;
                    Intrinsics.checkNotNull(bottomSheetDialog3);
                    bottomSheetDialog3.dismiss();
                }
            }
            BottomSheetDialog bottomSheetDialog4 = osx7Pl0E;
            if (bottomSheetDialog4 != null) {
                Intrinsics.checkNotNull(bottomSheetDialog4);
                if (bottomSheetDialog4.isShowing()) {
                    BottomSheetDialog bottomSheetDialog5 = osx7Pl0E;
                    Intrinsics.checkNotNull(bottomSheetDialog5);
                    bottomSheetDialog5.dismiss();
                }
            }
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            int identifier = NVYHbAY.yDLVZ().getResources().getIdentifier("ap_layout_fc_ui", "layout", NVYHbAY.yDLVZ().getPackageName());
            AppProtecttInteractor.Companion companion = AppProtecttInteractor.INSTANCE;
            View viewInflate = LayoutInflater.from(companion.getCurrentActivity()).inflate(identifier, (ViewGroup) null);
            View viewFindViewById = viewInflate.findViewById(pfHToxF("ap_tv_threat_title_c"));
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            m7KrVcu = (TextView) viewFindViewById;
            View viewFindViewById2 = viewInflate.findViewById(pfHToxF("ap_tv_description_navigation_title_c"));
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            rrOpSI = (TextView) viewFindViewById2;
            View viewFindViewById3 = viewInflate.findViewById(pfHToxF("ap_tv_recommendation_text_c"));
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            hOK23P5 = (TextView) viewFindViewById3;
            View viewFindViewById4 = viewInflate.findViewById(pfHToxF("ap_close_app_c"));
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            yiLiUsMh = (Button) viewFindViewById4;
            jNLC3lHE = (RecyclerView) viewInflate.findViewById(pfHToxF("ap_rv_black_listed_apps_c"));
            View viewFindViewById5 = viewInflate.findViewById(pfHToxF("ap_cv_black_listed_apps_c"));
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            wZvYQ = (CardView) viewFindViewById5;
            Activity currentActivity = companion.getCurrentActivity();
            Intrinsics.checkNotNull(currentActivity);
            dUI84 = new BottomSheetDialog(currentActivity);
            HashMap map = oZ7qYn;
            Activity currentActivity2 = companion.getCurrentActivity();
            Intrinsics.checkNotNull(currentActivity2);
            String str = currentActivity2.getClass().getName() + "3";
            BottomSheetDialog bottomSheetDialog6 = dUI84;
            Intrinsics.checkNotNull(bottomSheetDialog6);
            map.put(str, bottomSheetDialog6);
            BottomSheetDialog bottomSheetDialog7 = dUI84;
            Intrinsics.checkNotNull(bottomSheetDialog7);
            bottomSheetDialog7.setCancelable(false);
            BottomSheetDialog bottomSheetDialog8 = dUI84;
            Intrinsics.checkNotNull(bottomSheetDialog8);
            bottomSheetDialog8.setContentView(viewInflate);
            if (KeEzd6Yp.rjljd6i) {
                try {
                    BottomSheetDialog bottomSheetDialog9 = dUI84;
                    Intrinsics.checkNotNull(bottomSheetDialog9);
                    Window window = bottomSheetDialog9.getWindow();
                    if (window != null) {
                        window.setFlags(8192, 8192);
                        Unit unit2 = Unit.INSTANCE;
                    }
                } catch (Exception e10) {
                    LogUtil.error$default(LogUtil.INSTANCE, "RecyclerViewInteractor", e10.toString(), null, 4, null);
                }
            }
            BottomSheetDialog bottomSheetDialog10 = dUI84;
            Intrinsics.checkNotNull(bottomSheetDialog10);
            BottomSheetBehavior<FrameLayout> behavior = bottomSheetDialog10.getBehavior();
            Intrinsics.checkNotNullExpressionValue(behavior, "getBehavior(...)");
            behavior.setPeekHeight(ModuleDescriptor.MODULE_VERSION);
            Button button2 = yiLiUsMh;
            if (button2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("c_blk_btn");
                button2 = null;
            }
            Wg91SLQ.eLbhX59K(button2, R.dimen.ap_close_app_c_text_size, R.dimen.ap_close_app_c_height, 0);
            TextView textView = m7KrVcu;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("c_tittle");
                textView = null;
            }
            String title = languageOsx7Pl0E.getTitle();
            Intrinsics.checkNotNull(title);
            textView.setText(StringsKt.substringBefore$default(title, "!", (String) null, 2, (Object) null));
            TextView textView2 = rrOpSI;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("c_msg");
                textView2 = null;
            }
            textView2.setText(languageOsx7Pl0E.getMsg());
            TextView textView3 = hOK23P5;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("c_recom");
                textView3 = null;
            }
            textView3.setText(languageOsx7Pl0E.getRecommendation());
            try {
                Intrinsics.checkNotNull(viewInflate);
                oyaOvpOs(viewInflate, "ap_tv_description_navigation_title_c");
            } catch (Exception e11) {
                LogUtil.error$default(LogUtil.INSTANCE, "RecyclerViewInteractor", e11.toString(), null, 4, null);
            }
            Integer vulnerabilityCode2 = response.getVulnerabilityCode();
            if (vulnerabilityCode2 == null || vulnerabilityCode2.intValue() != 215 || response.getBlockListApp() == null) {
                Integer vulnerabilityCode3 = response.getVulnerabilityCode();
                if (vulnerabilityCode3 == null || vulnerabilityCode3.intValue() != 12 || Gq.MY3jR.osx7Pl0E == null) {
                    Integer vulnerabilityCode4 = response.getVulnerabilityCode();
                    if (vulnerabilityCode4 != null && vulnerabilityCode4.intValue() == 1089) {
                        cardView = wZvYQ;
                        if (cardView == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("cvBlackListedAppsClose");
                            cardView = null;
                        }
                        cardView.setVisibility(0);
                        blockListApp = response.getBlockListApp();
                        if (blockListApp != null) {
                            response.setBlockListApp(Gq.MY3jR.osx7Pl0E);
                        } else {
                            response.setBlockListApp(Gq.MY3jR.osx7Pl0E);
                        }
                        htsFy(response, jNLC3lHE);
                    } else {
                        Integer vulnerabilityCode5 = response.getVulnerabilityCode();
                        if (vulnerabilityCode5 == null || vulnerabilityCode5.intValue() != 35 || Z9.ANa7XE.ivfTYNl.isEmpty()) {
                            Integer vulnerabilityCode6 = response.getVulnerabilityCode();
                            if (vulnerabilityCode6 == null || vulnerabilityCode6.intValue() != 44 || Z9.ANa7XE.osx7Pl0E.isEmpty()) {
                                Integer vulnerabilityCode7 = response.getVulnerabilityCode();
                                if (vulnerabilityCode7 == null || vulnerabilityCode7.intValue() != 6 || Z9.ANa7XE.zgyCN88q().isEmpty()) {
                                    Integer vulnerabilityCode8 = response.getVulnerabilityCode();
                                    if (vulnerabilityCode8 == null || vulnerabilityCode8.intValue() != 1025 || Z9.ANa7XE.zgyCN88q().isEmpty()) {
                                        Integer vulnerabilityCode9 = response.getVulnerabilityCode();
                                        if (vulnerabilityCode9 == null || vulnerabilityCode9.intValue() != 1084 || Z9.ANa7XE.n84TFkA9.isEmpty()) {
                                            Integer vulnerabilityCode10 = response.getVulnerabilityCode();
                                            if (vulnerabilityCode10 == null || vulnerabilityCode10.intValue() != 1032 || Z9.ANa7XE.yRhi0ouT().isEmpty()) {
                                                Integer vulnerabilityCode11 = response.getVulnerabilityCode();
                                                if (vulnerabilityCode11 == null || vulnerabilityCode11.intValue() != 1033 || Z9.ANa7XE.pv6OM().isEmpty()) {
                                                    Integer vulnerabilityCode12 = response.getVulnerabilityCode();
                                                    if (vulnerabilityCode12 == null || vulnerabilityCode12.intValue() != 1075 || Z9.ANa7XE.yRhi0ouT().isEmpty()) {
                                                        Integer vulnerabilityCode13 = response.getVulnerabilityCode();
                                                        if (vulnerabilityCode13 == null || vulnerabilityCode13.intValue() != 1076 || Z9.ANa7XE.pv6OM().isEmpty()) {
                                                            Integer vulnerabilityCode14 = response.getVulnerabilityCode();
                                                            if (vulnerabilityCode14 == null || vulnerabilityCode14.intValue() != 1031 || Z9.ANa7XE.nCkWf().isEmpty()) {
                                                                Integer vulnerabilityCode15 = response.getVulnerabilityCode();
                                                                if (vulnerabilityCode15 == null || vulnerabilityCode15.intValue() != 1074 || Z9.ANa7XE.nCkWf().isEmpty()) {
                                                                    Integer vulnerabilityCode16 = response.getVulnerabilityCode();
                                                                    if (vulnerabilityCode16 == null || vulnerabilityCode16.intValue() != 1037 || Z9.ANa7XE.aB0u11().isEmpty()) {
                                                                        Integer vulnerabilityCode17 = response.getVulnerabilityCode();
                                                                        if (vulnerabilityCode17 == null || vulnerabilityCode17.intValue() != 1077 || Z9.ANa7XE.aB0u11().isEmpty()) {
                                                                            Integer vulnerabilityCode18 = response.getVulnerabilityCode();
                                                                            if (vulnerabilityCode18 == null || vulnerabilityCode18.intValue() != 1038 || Z9.ANa7XE.zPJpxWz.isEmpty()) {
                                                                                Integer vulnerabilityCode19 = response.getVulnerabilityCode();
                                                                                if (vulnerabilityCode19 == null || vulnerabilityCode19.intValue() != 1061 || Z9.ANa7XE.e13FQ6().isEmpty()) {
                                                                                    Integer vulnerabilityCode20 = response.getVulnerabilityCode();
                                                                                    if (vulnerabilityCode20 == null || vulnerabilityCode20.intValue() != 1040 || Z9.ANa7XE.uTIfLNK0.isEmpty()) {
                                                                                        Integer vulnerabilityCode21 = response.getVulnerabilityCode();
                                                                                        if (vulnerabilityCode21 == null || vulnerabilityCode21.intValue() != 1039 || Z9.ANa7XE.uYRSwDm.isEmpty()) {
                                                                                            Integer vulnerabilityCode22 = response.getVulnerabilityCode();
                                                                                            if (vulnerabilityCode22 == null || vulnerabilityCode22.intValue() != 1041 || Z9.ANa7XE.yxejkub.isEmpty()) {
                                                                                                Integer vulnerabilityCode23 = response.getVulnerabilityCode();
                                                                                                if (vulnerabilityCode23 != null && vulnerabilityCode23.intValue() == 1103 && !Z9.ANa7XE.q1ORKN.isEmpty()) {
                                                                                                    CardView cardView2 = wZvYQ;
                                                                                                    if (cardView2 == null) {
                                                                                                        Intrinsics.throwUninitializedPropertyAccessException("cvBlackListedAppsClose");
                                                                                                        cardView2 = null;
                                                                                                    }
                                                                                                    cardView2.setVisibility(0);
                                                                                                    RecyclerView recyclerView = jNLC3lHE;
                                                                                                    Intrinsics.checkNotNull(recyclerView);
                                                                                                    this$0.yiLiUsMh(response, recyclerView);
                                                                                                }
                                                                                            } else {
                                                                                                CardView cardView3 = wZvYQ;
                                                                                                if (cardView3 == null) {
                                                                                                    Intrinsics.throwUninitializedPropertyAccessException("cvBlackListedAppsClose");
                                                                                                    cardView3 = null;
                                                                                                }
                                                                                                cardView3.setVisibility(0);
                                                                                                RecyclerView recyclerView2 = jNLC3lHE;
                                                                                                Intrinsics.checkNotNull(recyclerView2);
                                                                                                aXYSYCVY(response, recyclerView2);
                                                                                            }
                                                                                        } else {
                                                                                            CardView cardView4 = wZvYQ;
                                                                                            if (cardView4 == null) {
                                                                                                Intrinsics.throwUninitializedPropertyAccessException("cvBlackListedAppsClose");
                                                                                                cardView4 = null;
                                                                                            }
                                                                                            cardView4.setVisibility(0);
                                                                                            RecyclerView recyclerView3 = jNLC3lHE;
                                                                                            Intrinsics.checkNotNull(recyclerView3);
                                                                                            baBvqf(response, recyclerView3);
                                                                                        }
                                                                                    } else {
                                                                                        CardView cardView5 = wZvYQ;
                                                                                        if (cardView5 == null) {
                                                                                            Intrinsics.throwUninitializedPropertyAccessException("cvBlackListedAppsClose");
                                                                                            cardView5 = null;
                                                                                        }
                                                                                        cardView5.setVisibility(0);
                                                                                        RecyclerView recyclerView4 = jNLC3lHE;
                                                                                        Intrinsics.checkNotNull(recyclerView4);
                                                                                        r5PETn(response, recyclerView4);
                                                                                    }
                                                                                } else {
                                                                                    CardView cardView6 = wZvYQ;
                                                                                    if (cardView6 == null) {
                                                                                        Intrinsics.throwUninitializedPropertyAccessException("cvBlackListedAppsClose");
                                                                                        cardView6 = null;
                                                                                    }
                                                                                    cardView6.setVisibility(0);
                                                                                    RecyclerView recyclerView5 = jNLC3lHE;
                                                                                    Intrinsics.checkNotNull(recyclerView5);
                                                                                    gbFHS2(response, recyclerView5);
                                                                                }
                                                                            } else {
                                                                                CardView cardView7 = wZvYQ;
                                                                                if (cardView7 == null) {
                                                                                    Intrinsics.throwUninitializedPropertyAccessException("cvBlackListedAppsClose");
                                                                                    cardView7 = null;
                                                                                }
                                                                                cardView7.setVisibility(0);
                                                                                RecyclerView recyclerView6 = jNLC3lHE;
                                                                                Intrinsics.checkNotNull(recyclerView6);
                                                                                m7KrVcu(response, recyclerView6);
                                                                            }
                                                                        } else {
                                                                            CardView cardView8 = wZvYQ;
                                                                            if (cardView8 == null) {
                                                                                Intrinsics.throwUninitializedPropertyAccessException("cvBlackListedAppsClose");
                                                                                cardView8 = null;
                                                                            }
                                                                            cardView8.setVisibility(0);
                                                                            RecyclerView recyclerView7 = jNLC3lHE;
                                                                            Intrinsics.checkNotNull(recyclerView7);
                                                                            hOK23P5(response, recyclerView7);
                                                                        }
                                                                    } else {
                                                                        CardView cardView9 = wZvYQ;
                                                                        if (cardView9 == null) {
                                                                            Intrinsics.throwUninitializedPropertyAccessException("cvBlackListedAppsClose");
                                                                            cardView9 = null;
                                                                        }
                                                                        cardView9.setVisibility(0);
                                                                        RecyclerView recyclerView8 = jNLC3lHE;
                                                                        Intrinsics.checkNotNull(recyclerView8);
                                                                        hOK23P5(response, recyclerView8);
                                                                    }
                                                                } else {
                                                                    CardView cardView10 = wZvYQ;
                                                                    if (cardView10 == null) {
                                                                        Intrinsics.throwUninitializedPropertyAccessException("cvBlackListedAppsClose");
                                                                        cardView10 = null;
                                                                    }
                                                                    cardView10.setVisibility(0);
                                                                    RecyclerView recyclerView9 = jNLC3lHE;
                                                                    Intrinsics.checkNotNull(recyclerView9);
                                                                    fk0tr(response, recyclerView9);
                                                                }
                                                            } else {
                                                                CardView cardView11 = wZvYQ;
                                                                if (cardView11 == null) {
                                                                    Intrinsics.throwUninitializedPropertyAccessException("cvBlackListedAppsClose");
                                                                    cardView11 = null;
                                                                }
                                                                cardView11.setVisibility(0);
                                                                RecyclerView recyclerView10 = jNLC3lHE;
                                                                Intrinsics.checkNotNull(recyclerView10);
                                                                fk0tr(response, recyclerView10);
                                                            }
                                                        } else {
                                                            CardView cardView12 = wZvYQ;
                                                            if (cardView12 == null) {
                                                                Intrinsics.throwUninitializedPropertyAccessException("cvBlackListedAppsClose");
                                                                cardView12 = null;
                                                            }
                                                            cardView12.setVisibility(0);
                                                            RecyclerView recyclerView11 = jNLC3lHE;
                                                            Intrinsics.checkNotNull(recyclerView11);
                                                            ydGaB1bU(response, recyclerView11);
                                                        }
                                                    } else {
                                                        CardView cardView13 = wZvYQ;
                                                        if (cardView13 == null) {
                                                            Intrinsics.throwUninitializedPropertyAccessException("cvBlackListedAppsClose");
                                                            cardView13 = null;
                                                        }
                                                        cardView13.setVisibility(0);
                                                        RecyclerView recyclerView12 = jNLC3lHE;
                                                        Intrinsics.checkNotNull(recyclerView12);
                                                        sVizei(response, recyclerView12);
                                                    }
                                                } else {
                                                    CardView cardView14 = wZvYQ;
                                                    if (cardView14 == null) {
                                                        Intrinsics.throwUninitializedPropertyAccessException("cvBlackListedAppsClose");
                                                        cardView14 = null;
                                                    }
                                                    cardView14.setVisibility(0);
                                                    RecyclerView recyclerView13 = jNLC3lHE;
                                                    Intrinsics.checkNotNull(recyclerView13);
                                                    ydGaB1bU(response, recyclerView13);
                                                }
                                            } else {
                                                CardView cardView15 = wZvYQ;
                                                if (cardView15 == null) {
                                                    Intrinsics.throwUninitializedPropertyAccessException("cvBlackListedAppsClose");
                                                    cardView15 = null;
                                                }
                                                cardView15.setVisibility(0);
                                                RecyclerView recyclerView14 = jNLC3lHE;
                                                Intrinsics.checkNotNull(recyclerView14);
                                                sVizei(response, recyclerView14);
                                            }
                                        } else {
                                            CardView cardView16 = wZvYQ;
                                            if (cardView16 == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("cvBlackListedAppsClose");
                                                cardView16 = null;
                                            }
                                            cardView16.setVisibility(0);
                                            RecyclerView recyclerView15 = jNLC3lHE;
                                            Intrinsics.checkNotNull(recyclerView15);
                                            kOOHmYh(response, recyclerView15);
                                        }
                                    } else {
                                        CardView cardView17 = wZvYQ;
                                        if (cardView17 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("cvBlackListedAppsClose");
                                            cardView17 = null;
                                        }
                                        cardView17.setVisibility(0);
                                        RecyclerView recyclerView16 = jNLC3lHE;
                                        Intrinsics.checkNotNull(recyclerView16);
                                        rCZ0V(response, recyclerView16);
                                    }
                                } else {
                                    CardView cardView18 = wZvYQ;
                                    if (cardView18 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("cvBlackListedAppsClose");
                                        cardView18 = null;
                                    }
                                    cardView18.setVisibility(0);
                                    RecyclerView recyclerView17 = jNLC3lHE;
                                    Intrinsics.checkNotNull(recyclerView17);
                                    rCZ0V(response, recyclerView17);
                                }
                            } else {
                                CardView cardView19 = wZvYQ;
                                if (cardView19 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("cvBlackListedAppsClose");
                                    cardView19 = null;
                                }
                                cardView19.setVisibility(0);
                                RecyclerView recyclerView18 = jNLC3lHE;
                                Intrinsics.checkNotNull(recyclerView18);
                                jAM6dcNA(response, recyclerView18);
                            }
                        } else {
                            CardView cardView20 = wZvYQ;
                            if (cardView20 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("cvBlackListedAppsClose");
                                cardView20 = null;
                            }
                            cardView20.setVisibility(0);
                            RecyclerView recyclerView19 = jNLC3lHE;
                            Intrinsics.checkNotNull(recyclerView19);
                            nZaGFW(response, recyclerView19);
                        }
                    }
                } else {
                    cardView = wZvYQ;
                    if (cardView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("cvBlackListedAppsClose");
                        cardView = null;
                    }
                    cardView.setVisibility(0);
                    blockListApp = response.getBlockListApp();
                    if (blockListApp != null || blockListApp.length() == 0) {
                        response.setBlockListApp(Gq.MY3jR.osx7Pl0E);
                    }
                    htsFy(response, jNLC3lHE);
                }
            } else {
                CardView cardView21 = wZvYQ;
                if (cardView21 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cvBlackListedAppsClose");
                    cardView21 = null;
                }
                cardView21.setVisibility(0);
                RecyclerView recyclerView20 = jNLC3lHE;
                Intrinsics.checkNotNull(recyclerView20);
                asrpyB(response, recyclerView20);
            }
            Button button3 = yiLiUsMh;
            if (button3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("c_blk_btn");
            } else {
                button = button3;
            }
            KpPYc30 kpPYc31 = new KpPYc30(button.getText(), response, this$0, response.getForceCloseTime());
            ax4dV = kpPYc31;
            kpPYc31.start();
            Activity currentActivity3 = AppProtecttInteractor.INSTANCE.getCurrentActivity();
            if (currentActivity3 != null) {
                currentActivity3.runOnUiThread(new Runnable() { // from class: V9.JmXmcSi
                    @Override // java.lang.Runnable
                    public final void run() {
                        CuakH3s9.yxejkub(response, this$0);
                    }
                });
                Unit unit3 = Unit.INSTANCE;
            }
        } catch (Exception e12) {
            LogUtil.error$default(LogUtil.INSTANCE, "RecyclerViewInteractor", e12.toString(), null, 4, null);
        }
    }

    public static final void oqgjooY(Response response, RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(response, "$response");
        Intrinsics.checkNotNullParameter(recyclerView, "$recyclerView");
        zlPyDfl = new xu.N1vNRFSd(response);
        ArrayList arrayList = Z9.ANa7XE.jAM6dcNA;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                String str = (String) obj;
                xu.N1vNRFSd n1vNRFSd = zlPyDfl;
                Intrinsics.checkNotNull(n1vNRFSd);
                if (!n1vNRFSd.fdmP9GD.contains(str)) {
                    xu.N1vNRFSd n1vNRFSd2 = zlPyDfl;
                    Intrinsics.checkNotNull(n1vNRFSd2);
                    n1vNRFSd2.fdmP9GD.add(str);
                }
            }
        }
        NVYHbAY nVYHbAY = N5ObrQe.zhrt;
        recyclerView.setLayoutManager(new LinearLayoutManager(NVYHbAY.yDLVZ()));
        recyclerView.setAdapter(zlPyDfl);
        xu.N1vNRFSd n1vNRFSd3 = zlPyDfl;
        Intrinsics.checkNotNull(n1vNRFSd3);
        n1vNRFSd3.notifyDataSetChanged();
    }

    public static void osx7Pl0E(int i10) {
        try {
            if (tf9n8a5.O5Z56VT6.zPJpxWz().zhrt) {
                try {
                    String strEszJ2B0a = p164fa.AAnYcst.eszJ2B0a();
                    NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
                    nativeInteractor.setCloseRuleResultAESKey(strEszJ2B0a);
                    ChannelDetails channelDetails = N5ObrQe.sf5h;
                    nativeInteractor.setCloseRuleResultRsaKey(p164fa.AAnYcst.eLbhX59K(strEszJ2B0a, p164fa.AAnYcst.osx7Pl0E(channelDetails != null ? channelDetails.getPublickey() : null)));
                    zu.AL02fFI aL02fFI = N5ObrQe.hVQe;
                    if (aL02fFI != null) {
                        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new zu.LNd998w(null, i10, aL02fFI, null), 2, null);
                    }
                } catch (Exception e10) {
                    LogUtil.error$default(LogUtil.INSTANCE, "RecyclerViewInteractor", e10.toString(), null, 4, null);
                }
            }
        } catch (Exception e11) {
            LogUtil.error$default(LogUtil.INSTANCE, "RecyclerViewInteractor", e11.toString(), null, 4, null);
        }
    }

    public static int pIeOLUO0(String str) {
        try {
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            return NVYHbAY.yDLVZ().getResources().getIdentifier(str, "string", NVYHbAY.yDLVZ().getPackageName());
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "RecyclerViewInteractor", e10.toString(), null, 4, null);
            return 0;
        }
    }

    public static int pfHToxF(String str) {
        try {
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            return NVYHbAY.yDLVZ().getResources().getIdentifier(str, "id", NVYHbAY.yDLVZ().getPackageName());
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "RecyclerViewInteractor", e10.toString(), null, 4, null);
            return 0;
        }
    }

    public static final void pwNLHN6(CuakH3s9 this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getClass();
        aNB31q();
        Button button = c1pvtY;
        Button button2 = null;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btn_Close");
            button = null;
        }
        button.setVisibility(8);
        if (eLbhX59K()) {
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            int identifier = NVYHbAY.yDLVZ().getResources().getIdentifier("ap_darkred", "color", NVYHbAY.yDLVZ().getPackageName());
            Button button3 = sMxPLer;
            if (button3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnSkipIssue");
                button3 = null;
            }
            button3.setEnabled(false);
            Button button4 = sMxPLer;
            if (button4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnSkipIssue");
                button4 = null;
            }
            button4.setVisibility(8);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadius(12.0f);
            gradientDrawable.setColor(NVYHbAY.yDLVZ().getResources().getColorStateList(identifier));
            Button button5 = sMxPLer;
            if (button5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnSkipIssue");
                button5 = null;
            }
            button5.setBackground(gradientDrawable);
            Button button6 = sMxPLer;
            if (button6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnSkipIssue");
            } else {
                button2 = button6;
            }
            button2.setTextColor(this$0.zDWsfFRp("ap_white"));
            zlPyDfl();
        }
    }

    public static final void q1ORKN(CuakH3s9 this$0, CompoundButton compoundButton, boolean z10) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(compoundButton, "<anonymous parameter 0>");
        Button button = null;
        if (!z10) {
            Button button2 = ydGaB1bU;
            if (button2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("b_blk_btn");
                button2 = null;
            }
            button2.setVisibility(8);
            this$0.getClass();
            if (eLbhX59K()) {
                NVYHbAY nVYHbAY = N5ObrQe.zhrt;
                int identifier = NVYHbAY.yDLVZ().getResources().getIdentifier("ap_darkred", "color", NVYHbAY.yDLVZ().getPackageName());
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(0);
                gradientDrawable.setCornerRadius(12.0f);
                gradientDrawable.setColor(NVYHbAY.yDLVZ().getResources().getColorStateList(identifier));
                Button button3 = ydGaB1bU;
                if (button3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("b_blk_btn");
                    button3 = null;
                }
                button3.setBackground(gradientDrawable);
                Button button4 = ydGaB1bU;
                if (button4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("b_blk_btn");
                    button4 = null;
                }
                button4.setTextColor(this$0.zDWsfFRp("ap_white"));
                Button button5 = ydGaB1bU;
                if (button5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("b_blk_btn");
                } else {
                    button = button5;
                }
                Wg91SLQ.eszJ2B0a(button, R.dimen.ap_close_app_b_text_size);
                return;
            }
            return;
        }
        Button button6 = ydGaB1bU;
        if (button6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("b_blk_btn");
            button6 = null;
        }
        button6.setVisibility(0);
        this$0.getClass();
        if (!eLbhX59K()) {
            Button button7 = sVizei;
            if (button7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("b_go_set_btn");
            } else {
                button = button7;
            }
            Wg91SLQ.eszJ2B0a(button, R.dimen.ap_btn_fix_issue_b_text_size_compact);
            return;
        }
        Button button8 = sVizei;
        if (button8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("b_go_set_btn");
            button8 = null;
        }
        Wg91SLQ.eszJ2B0a(button8, R.dimen.ap_btn_fix_issue_b_text_size);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(0);
        gradientDrawable2.setCornerRadius(12.0f);
        gradientDrawable2.setStroke(2, this$0.zDWsfFRp("ap_blue"));
        Button button9 = ydGaB1bU;
        if (button9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("b_blk_btn");
            button9 = null;
        }
        button9.setBackground(gradientDrawable2);
        Button button10 = ydGaB1bU;
        if (button10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("b_blk_btn");
            button10 = null;
        }
        button10.setTextColor(this$0.zDWsfFRp("ap_blue"));
        Button button11 = ydGaB1bU;
        if (button11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("b_blk_btn");
        } else {
            button = button11;
        }
        Wg91SLQ.eszJ2B0a(button, R.dimen.ap_close_app_b_text_size);
        zlPyDfl();
    }

    public static final void qLLw0g(CuakH3s9 this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getClass();
        int i10 = 0;
        if (!eLbhX59K()) {
            CheckBox checkBox = rJCQt16;
            if (checkBox == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cbSkipAll");
                checkBox = null;
            }
            checkBox.setChecked(false);
        }
        try {
            ArrayList arrayList = zPJpxWz;
            int size = arrayList.size();
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                Response response = (Response) obj;
                AppProtecttInteractorContract.EventNotified eventNotified = N5ObrQe.uWCO1;
                if (eventNotified != null) {
                    eventNotified.userActionForEvent("SKIPPED", response);
                }
                Integer vulnerabilityCode = response.getVulnerabilityCode();
                Intrinsics.checkNotNull(vulnerabilityCode);
                NVYHbAY.zhrt(vulnerabilityCode.intValue());
            }
            zPJpxWz.clear();
            HicDZW hicDZW = q1ORKN;
            if (hicDZW != null) {
                hicDZW.notifyDataSetChanged();
            }
            Ic4QO ic4QO = N5ObrQe.b21f;
            Intrinsics.checkNotNull(ic4QO);
            Activity currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity();
            Intrinsics.checkNotNull(currentActivity);
            ic4QO.getClass();
            Ic4QO.mTWLV(currentActivity);
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "RecyclerViewInteractor", e10.toString(), null, 4, null);
        }
    }

    public static void r5PETn(final Response response, final RecyclerView recyclerView) {
        try {
            Activity currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity();
            Intrinsics.checkNotNull(currentActivity);
            currentActivity.runOnUiThread(new Runnable() { // from class: V9.RNKsLmd
                @Override // java.lang.Runnable
                public final void run() {
                    CuakH3s9.z3luKc(response, recyclerView);
                }
            });
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "RecyclerViewInteractor", e10.toString(), null, 4, null);
        }
    }

    public static void rCZ0V(final Response response, final RecyclerView recyclerView) {
        try {
            Activity currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity();
            Intrinsics.checkNotNull(currentActivity);
            currentActivity.runOnUiThread(new Runnable() { // from class: V9.PGzD6265
                @Override // java.lang.Runnable
                public final void run() {
                    CuakH3s9.wZvYQ(response, recyclerView);
                }
            });
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "RecyclerViewInteractor", e10.toString(), null, 4, null);
        }
    }

    public static final void rD35B(CuakH3s9 this$0, Response response, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(response, "$response");
        this$0.pXVfQS(response);
    }

    public static void rE2D9ww(Button btn) {
        Intrinsics.checkNotNullParameter(btn, "btn");
        try {
            if (jNLC3lHE()) {
                NVYHbAY nVYHbAY = N5ObrQe.zhrt;
                int identifier = NVYHbAY.yDLVZ().getResources().getIdentifier("ap_skip_all_border", "drawable", NVYHbAY.yDLVZ().getPackageName());
                if (identifier != 0) {
                    btn.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(NVYHbAY.yDLVZ(), identifier));
                    return;
                }
                return;
            }
            if (jwHWK()) {
                NVYHbAY nVYHbAY2 = N5ObrQe.zhrt;
                int identifier2 = NVYHbAY.yDLVZ().getResources().getIdentifier("ap_skip_all_background", "drawable", NVYHbAY.yDLVZ().getPackageName());
                if (identifier2 != 0) {
                    btn.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(NVYHbAY.yDLVZ(), identifier2));
                    btn.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(NVYHbAY.yDLVZ(), NVYHbAY.yDLVZ().getResources().getIdentifier("white", "color", NVYHbAY.yDLVZ().getPackageName())));
                    return;
                }
                return;
            }
            if (eLbhX59K()) {
                return;
            }
            NVYHbAY nVYHbAY3 = N5ObrQe.zhrt;
            int identifier3 = NVYHbAY.yDLVZ().getResources().getIdentifier("ap_skip_all_border", "drawable", NVYHbAY.yDLVZ().getPackageName());
            if (identifier3 != 0) {
                btn.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(NVYHbAY.yDLVZ(), identifier3));
                btn.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(NVYHbAY.yDLVZ(), NVYHbAY.yDLVZ().getResources().getIdentifier("ap_darkred", "color", NVYHbAY.yDLVZ().getPackageName())));
            }
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "RecyclerViewInteractor", e10.toString(), null, 4, null);
        }
    }

    public static final void rJCQt16(Response response, CuakH3s9 this$0, CompoundButton compoundButton, boolean z10) {
        Intrinsics.checkNotNullParameter(response, "$response");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(compoundButton, "<anonymous parameter 0>");
        Set setKeySet = KeEzd6Yp.osx7Pl0E.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        if (CollectionsKt.contains(setKeySet, response.getVulnerabilityCode())) {
            Button button = null;
            if (z10) {
                Button button2 = sMxPLer;
                if (button2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnSkipIssue");
                    button2 = null;
                }
                button2.setEnabled(true);
                Button button3 = sMxPLer;
                if (button3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnSkipIssue");
                    button3 = null;
                }
                button3.setVisibility(0);
                this$0.getClass();
                zlPyDfl();
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(0);
                gradientDrawable.setCornerRadius(12.0f);
                gradientDrawable.setStroke(2, this$0.zDWsfFRp("ap_blue"));
                Button button4 = sMxPLer;
                if (button4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnSkipIssue");
                    button4 = null;
                }
                button4.setBackground(gradientDrawable);
                Button button5 = sMxPLer;
                if (button5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnSkipIssue");
                } else {
                    button = button5;
                }
                button.setTextColor(this$0.zDWsfFRp("ap_blue"));
                zlPyDfl();
                return;
            }
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            int identifier = NVYHbAY.yDLVZ().getResources().getIdentifier("ap_btn_disable_gray_bg", "color", NVYHbAY.yDLVZ().getPackageName());
            Button button6 = sMxPLer;
            if (button6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnSkipIssue");
                button6 = null;
            }
            button6.setEnabled(true);
            Button button7 = sMxPLer;
            if (button7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnSkipIssue");
                button7 = null;
            }
            button7.setVisibility(0);
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setShape(0);
            gradientDrawable2.setCornerRadius(12.0f);
            gradientDrawable2.setColor(NVYHbAY.yDLVZ().getResources().getColorStateList(identifier));
            Button button8 = sMxPLer;
            if (button8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnSkipIssue");
                button8 = null;
            }
            button8.setBackground(gradientDrawable2);
            Button button9 = sMxPLer;
            if (button9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnSkipIssue");
            } else {
                button = button9;
            }
            button.setTextColor(this$0.zDWsfFRp("ap_white"));
            zlPyDfl();
        }
    }

    public static final void rjljd6i(CuakH3s9 this$0, Response response, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(response, "$response");
        this$0.pXVfQS(response);
    }

    public static final void rrOpSI(Response response, RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(response, "$response");
        Intrinsics.checkNotNullParameter(recyclerView, "$recyclerView");
        cn2fu = new xu.N1vNRFSd(response);
        ArrayList arrayList = Z9.ANa7XE.zPJpxWz;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                String str = (String) obj;
                xu.N1vNRFSd n1vNRFSd = cn2fu;
                Intrinsics.checkNotNull(n1vNRFSd);
                if (!n1vNRFSd.fdmP9GD.contains(str)) {
                    xu.N1vNRFSd n1vNRFSd2 = cn2fu;
                    Intrinsics.checkNotNull(n1vNRFSd2);
                    n1vNRFSd2.fdmP9GD.add(str);
                }
            }
        }
        NVYHbAY nVYHbAY = N5ObrQe.zhrt;
        recyclerView.setLayoutManager(new LinearLayoutManager(NVYHbAY.yDLVZ()));
        recyclerView.setAdapter(cn2fu);
        xu.N1vNRFSd n1vNRFSd3 = cn2fu;
        Intrinsics.checkNotNull(n1vNRFSd3);
        n1vNRFSd3.notifyDataSetChanged();
    }

    public static final void rtsRj(View view) {
        TextView textView = f4bPf;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("b_msg");
            textView = null;
        }
        if (textView.getMaxLines() == 4) {
            TextView textView3 = f4bPf;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("b_msg");
                textView3 = null;
            }
            textView3.setMaxLines(IntCompanionObject.MAX_VALUE);
            TextView textView4 = f4bPf;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("b_msg");
                textView4 = null;
            }
            textView4.setEllipsize(null);
            return;
        }
        TextView textView5 = f4bPf;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("b_msg");
            textView5 = null;
        }
        textView5.setMaxLines(4);
        TextView textView6 = f4bPf;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("b_msg");
        } else {
            textView2 = textView6;
        }
        textView2.setEllipsize(TextUtils.TruncateAt.END);
    }

    public static final void rxiMtKDl(View view) {
        TextView textView = egsKh;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tv_threatDesc");
            textView = null;
        }
        if (textView.getMaxLines() == 3) {
            TextView textView3 = egsKh;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tv_threatDesc");
                textView3 = null;
            }
            textView3.setMaxLines(IntCompanionObject.MAX_VALUE);
            TextView textView4 = egsKh;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tv_threatDesc");
                textView4 = null;
            }
            textView4.setEllipsize(null);
            return;
        }
        TextView textView5 = egsKh;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tv_threatDesc");
            textView5 = null;
        }
        textView5.setMaxLines(3);
        TextView textView6 = egsKh;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tv_threatDesc");
        } else {
            textView2 = textView6;
        }
        textView2.setEllipsize(TextUtils.TruncateAt.END);
    }

    public static final void sMxPLer(CompoundButton compoundButton, boolean z10) {
        Intrinsics.checkNotNullParameter(compoundButton, "<anonymous parameter 0>");
        CheckBox checkBox = null;
        if (z10) {
            Button button = jAM6dcNA;
            if (button == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnSkipAll");
                button = null;
            }
            button.setVisibility(0);
            Button button2 = jAM6dcNA;
            if (button2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnSkipAll");
                button2 = null;
            }
            CheckBox checkBox2 = rJCQt16;
            if (checkBox2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cbSkipAll");
            } else {
                checkBox = checkBox2;
            }
            button2.setEnabled(checkBox.isChecked());
            return;
        }
        Button button3 = jAM6dcNA;
        if (button3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnSkipAll");
            button3 = null;
        }
        button3.setVisibility(8);
        Button button4 = jAM6dcNA;
        if (button4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnSkipAll");
            button4 = null;
        }
        CheckBox checkBox3 = rJCQt16;
        if (checkBox3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cbSkipAll");
        } else {
            checkBox = checkBox3;
        }
        button4.setEnabled(checkBox.isChecked());
    }

    public static void sVizei(final Response response, final RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        try {
            Activity currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity();
            Intrinsics.checkNotNull(currentActivity);
            currentActivity.runOnUiThread(new Runnable() { // from class: V9.VX4rr
                @Override // java.lang.Runnable
                public final void run() {
                    CuakH3s9.cn2fu(response, recyclerView);
                }
            });
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "RecyclerViewInteractor", e10.toString(), null, 4, null);
        }
    }

    public static final void sgCXktTD(CuakH3s9 this$0, Response response, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(response, "$response");
        this$0.pXVfQS(response);
    }

    public static void sgXstV(Button button) {
        try {
            button.setBackgroundResource(pfHToxF("ap_disable_blockbtn_border"));
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            button.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(NVYHbAY.yDLVZ(), NVYHbAY.yDLVZ().getResources().getIdentifier("ap_darkred", "color", NVYHbAY.yDLVZ().getPackageName())));
            button.setEnabled(true);
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "RecyclerViewInteractor", e10.toString(), null, 4, null);
        }
    }

    public static void supclA(Response response) {
        try {
            CopyOnWriteArrayList copyOnWriteArrayList = N5ObrQe.vBdd;
            if (CollectionsKt.contains(copyOnWriteArrayList, response.getVulnerabilityCode())) {
                return;
            }
            Integer vulnerabilityCode = response.getVulnerabilityCode();
            Intrinsics.checkNotNull(vulnerabilityCode);
            copyOnWriteArrayList.add(vulnerabilityCode);
            CheckBox checkBox = nyeBEo;
            if (checkBox == null) {
                Intrinsics.throwUninitializedPropertyAccessException("checkbox_skip");
                checkBox = null;
            }
            if (checkBox.isChecked()) {
                Z9.ANa7XE.sMxPLer(response);
                Integer vulnerabilityCode2 = response.getVulnerabilityCode();
                if (vulnerabilityCode2 != null && vulnerabilityCode2.intValue() == 215) {
                    xu.N1vNRFSd n1vNRFSd = akPTh9t;
                    ArrayList arrayList = n1vNRFSd != null ? n1vNRFSd.fdmP9GD : null;
                    LogUtil logUtil = LogUtil.INSTANCE;
                    Objects.toString(arrayList);
                    logUtil.getClass();
                    if (arrayList != null) {
                        String string = arrayList.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        vu.U080F.osx7Pl0E("harmful_app_list", string);
                    }
                } else {
                    Integer vulnerabilityCode3 = response.getVulnerabilityCode();
                    if (vulnerabilityCode3 != null && vulnerabilityCode3.intValue() == 1033) {
                        xu.N1vNRFSd n1vNRFSd2 = gbFHS2;
                        ArrayList arrayList2 = n1vNRFSd2 != null ? n1vNRFSd2.fdmP9GD : null;
                        if (arrayList2 != null) {
                            String strJoinToString$default = CollectionsKt.joinToString$default(arrayList2, ",", null, null, 0, null, null, 62, null);
                            LogUtil logUtil2 = LogUtil.INSTANCE;
                            arrayList2.toString();
                            logUtil2.getClass();
                            vu.U080F.osx7Pl0E("harmful_app_list_warning", strJoinToString$default);
                        }
                    } else {
                        Integer vulnerabilityCode4 = response.getVulnerabilityCode();
                        if (vulnerabilityCode4 != null && vulnerabilityCode4.intValue() == 1032) {
                            xu.N1vNRFSd n1vNRFSd3 = oFBLnx7;
                            ArrayList arrayList3 = n1vNRFSd3 != null ? n1vNRFSd3.fdmP9GD : null;
                            if (arrayList3 != null) {
                                String strJoinToString$default2 = CollectionsKt.joinToString$default(arrayList3, ",", null, null, 0, null, null, 62, null);
                                LogUtil logUtil3 = LogUtil.INSTANCE;
                                arrayList3.toString();
                                logUtil3.getClass();
                                vu.U080F.osx7Pl0E("harmful_app_list_block", strJoinToString$default2);
                            }
                        } else {
                            Integer vulnerabilityCode5 = response.getVulnerabilityCode();
                            if (vulnerabilityCode5 != null && vulnerabilityCode5.intValue() == 1076) {
                                xu.N1vNRFSd n1vNRFSd4 = gbFHS2;
                                ArrayList arrayList4 = n1vNRFSd4 != null ? n1vNRFSd4.fdmP9GD : null;
                                if (arrayList4 != null) {
                                    String strJoinToString$default3 = CollectionsKt.joinToString$default(arrayList4, ",", null, null, 0, null, null, 62, null);
                                    LogUtil logUtil4 = LogUtil.INSTANCE;
                                    arrayList4.toString();
                                    logUtil4.getClass();
                                    vu.U080F.osx7Pl0E("harmful_app_list_warning", strJoinToString$default3);
                                }
                            } else {
                                Integer vulnerabilityCode6 = response.getVulnerabilityCode();
                                if (vulnerabilityCode6 != null && vulnerabilityCode6.intValue() == 1075) {
                                    xu.N1vNRFSd n1vNRFSd5 = oFBLnx7;
                                    ArrayList arrayList5 = n1vNRFSd5 != null ? n1vNRFSd5.fdmP9GD : null;
                                    if (arrayList5 != null) {
                                        String strJoinToString$default4 = CollectionsKt.joinToString$default(arrayList5, ",", null, null, 0, null, null, 62, null);
                                        LogUtil logUtil5 = LogUtil.INSTANCE;
                                        arrayList5.toString();
                                        logUtil5.getClass();
                                        vu.U080F.osx7Pl0E("harmful_app_list_block", strJoinToString$default4);
                                    }
                                }
                            }
                        }
                    }
                }
                vu.U080F.osx7Pl0E(String.valueOf(response.getVulnerabilityCode()), String.valueOf(System.currentTimeMillis()));
            }
            D4KLUvX.eszJ2B0a();
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "RecyclerViewInteractor", e10.toString(), null, 4, null);
        }
    }

    public static final void sxIF4R1(Response response, CuakH3s9 this$0) {
        Intrinsics.checkNotNullParameter(response, "$response");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Activity currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity();
        Intrinsics.checkNotNull(currentActivity);
        if (currentActivity.isFinishing()) {
            return;
        }
        BottomSheetDialog bottomSheetDialog = osx7Pl0E;
        Intrinsics.checkNotNull(bottomSheetDialog);
        if (bottomSheetDialog.isShowing()) {
            return;
        }
        BottomSheetDialog bottomSheetDialog2 = osx7Pl0E;
        Intrinsics.checkNotNull(bottomSheetDialog2);
        bottomSheetDialog2.show();
        Integer vulnerabilityCode = response.getVulnerabilityCode();
        Intrinsics.checkNotNull(vulnerabilityCode);
        vulnerabilityCode.getClass();
        ArrayList arrayList = eLbhX59K;
        if (!arrayList.contains(vulnerabilityCode)) {
            arrayList.add(vulnerabilityCode);
        }
        BottomSheetDialog bottomSheetDialog3 = osx7Pl0E;
        Intrinsics.checkNotNull(bottomSheetDialog3);
        if (bottomSheetDialog3.isShowing()) {
            return;
        }
        try {
            StackTraceElement[] stackTrace = new Throwable("sx-caller-trace").getStackTrace();
            Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
            StackTraceElement stackTraceElement = (StackTraceElement) ArraysKt.firstOrNull(stackTrace);
            if (stackTraceElement != null) {
                stackTraceElement.getClassName();
            }
            if (stackTraceElement != null) {
                stackTraceElement.getMethodName();
            }
            if (stackTraceElement != null) {
                stackTraceElement.getFileName();
            }
            if (stackTraceElement != null) {
                stackTraceElement.getLineNumber();
            }
            ThreadsKt.thread$default(false, true, null, null, 0, p133ea.RFQ3AA8.ihueSqAL, 29, null);
        } catch (Throwable unused) {
        }
        this$0.getClass();
        cNOKsX();
        Integer vulnerabilityCode2 = response.getVulnerabilityCode();
        Intrinsics.checkNotNull(vulnerabilityCode2);
        cSo0B(vulnerabilityCode2.intValue());
    }

    public static final void u4hrVG5i(CuakH3s9 this$0) {
        String string;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        AppProtecttInteractor.Companion companion = AppProtecttInteractor.INSTANCE;
        Activity currentActivity = companion.getCurrentActivity();
        this$0.getClass();
        int iPIeOLUO0 = pIeOLUO0("ap_check_the_checkbox_hint");
        if (iPIeOLUO0 == 0) {
            string = "";
        } else {
            Context currentActivity2 = companion.getCurrentActivity();
            if (currentActivity2 == null) {
                NVYHbAY nVYHbAY = N5ObrQe.zhrt;
                currentActivity2 = NVYHbAY.yDLVZ();
            }
            string = currentActivity2.getString(iPIeOLUO0);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        Toast.makeText(currentActivity, string, 0).show();
    }

    public static final void uTIfLNK0(CuakH3s9 this$0, RadioGroup radioGroup, int i10) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(radioGroup, "radioGroup");
        RadioButton radioButton = mK94T;
        Button button = null;
        if (radioButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("radioButtonYes");
            radioButton = null;
        }
        if (i10 != radioButton.getId()) {
            RadioButton radioButton2 = eTQUrp;
            if (radioButton2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("radioButtonNo");
                radioButton2 = null;
            }
            if (i10 == radioButton2.getId()) {
                this$0.getClass();
                try {
                    Button button2 = ydGaB1bU;
                    if (button2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("b_blk_btn");
                        button2 = null;
                    }
                    button2.setVisibility(8);
                    Button button3 = aNB31q;
                    if (button3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("b_skip_btn");
                        button3 = null;
                    }
                    button3.setVisibility(0);
                    Button button4 = aNB31q;
                    if (button4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("b_skip_btn");
                        button4 = null;
                    }
                    button4.setEnabled(true);
                    Button button5 = aNB31q;
                    if (button5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("b_skip_btn");
                        button5 = null;
                    }
                    rE2D9ww(button5);
                    CheckBox checkBox = nyeBEo;
                    if (checkBox == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("checkbox_skip");
                    } else {
                        button = checkBox;
                    }
                    button.setVisibility(0);
                    return;
                } catch (Exception e10) {
                    LogUtil.error$default(LogUtil.INSTANCE, "RecyclerViewInteractor", e10.toString(), null, 4, null);
                    return;
                }
            }
            return;
        }
        this$0.getClass();
        try {
            if (jNLC3lHE()) {
                Button button6 = ydGaB1bU;
                if (button6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("b_blk_btn");
                    button6 = null;
                }
                button6.setEnabled(true);
            } else {
                Button button7 = ydGaB1bU;
                if (button7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("b_blk_btn");
                    button7 = null;
                }
                k1RnCK1W(button7);
            }
            if (eLbhX59K()) {
                NVYHbAY nVYHbAY = N5ObrQe.zhrt;
                int identifier = NVYHbAY.yDLVZ().getResources().getIdentifier("ap_skip_all_border", "drawable", NVYHbAY.yDLVZ().getPackageName());
                if (identifier != 0) {
                    Drawable drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(NVYHbAY.yDLVZ(), identifier);
                    Button button8 = ydGaB1bU;
                    if (button8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("b_blk_btn");
                        button8 = null;
                    }
                    button8.setBackground(drawableOsx7Pl0E);
                    Button button9 = ydGaB1bU;
                    if (button9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("b_blk_btn");
                        button9 = null;
                    }
                    button9.setTextColor(this$0.zDWsfFRp("ap_white"));
                    Button button10 = ydGaB1bU;
                    if (button10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("b_blk_btn");
                        button10 = null;
                    }
                    Wg91SLQ.eszJ2B0a(button10, R.dimen.ap_close_app_b_text_size);
                }
            }
            D4KLUvX.eszJ2B0a();
            Button button11 = ydGaB1bU;
            if (button11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("b_blk_btn");
                button11 = null;
            }
            button11.setVisibility(0);
            Button button12 = aNB31q;
            if (button12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("b_skip_btn");
            } else {
                button = button12;
            }
            button.setVisibility(8);
        } catch (Exception e11) {
            LogUtil.error$default(LogUtil.INSTANCE, "RecyclerViewInteractor", e11.toString(), null, 4, null);
        }
    }

    public static final void wZvYQ(Response response, RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(response, "$response");
        Intrinsics.checkNotNullParameter(recyclerView, "$recyclerView");
        pXVfQS = new xu.N1vNRFSd(response);
        ArrayList arrayList = Z9.ANa7XE.dUI84;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                String str = (String) obj;
                xu.N1vNRFSd n1vNRFSd = pXVfQS;
                Intrinsics.checkNotNull(n1vNRFSd);
                if (!n1vNRFSd.fdmP9GD.contains(str)) {
                    xu.N1vNRFSd n1vNRFSd2 = pXVfQS;
                    Intrinsics.checkNotNull(n1vNRFSd2);
                    n1vNRFSd2.fdmP9GD.add(str);
                }
            }
        }
        NVYHbAY nVYHbAY = N5ObrQe.zhrt;
        recyclerView.setLayoutManager(new LinearLayoutManager(NVYHbAY.yDLVZ()));
        recyclerView.setAdapter(pXVfQS);
        xu.N1vNRFSd n1vNRFSd3 = pXVfQS;
        Intrinsics.checkNotNull(n1vNRFSd3);
        n1vNRFSd3.notifyDataSetChanged();
    }

    public static final void xAepMXB(CuakH3s9 this$0, RadioGroup radioGroup, int i10) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(radioGroup, "radioGroup");
        RadioButton radioButton = mK94T;
        Button button = null;
        if (radioButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("radioButtonYes");
            radioButton = null;
        }
        if (i10 == radioButton.getId()) {
            this$0.getClass();
            try {
                Button button2 = c1pvtY;
                if (button2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btn_Close");
                    button2 = null;
                }
                k1RnCK1W(button2);
                D4KLUvX.eszJ2B0a();
                Button button3 = c1pvtY;
                if (button3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btn_Close");
                    button3 = null;
                }
                button3.setVisibility(0);
                if (jNLC3lHE()) {
                    Button button4 = c1pvtY;
                    if (button4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("btn_Close");
                        button4 = null;
                    }
                    sgXstV(button4);
                } else {
                    Button button5 = c1pvtY;
                    if (button5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("btn_Close");
                        button5 = null;
                    }
                    rE2D9ww(button5);
                }
                Button button6 = sMxPLer;
                if (button6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnSkipIssue");
                } else {
                    button = button6;
                }
                button.setVisibility(8);
                return;
            } catch (Exception e10) {
                LogUtil.error$default(LogUtil.INSTANCE, "RecyclerViewInteractor", e10.toString(), null, 4, null);
                return;
            }
        }
        RadioButton radioButton2 = eTQUrp;
        if (radioButton2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("radioButtonNo");
            radioButton2 = null;
        }
        if (i10 == radioButton2.getId()) {
            this$0.getClass();
            try {
                Button button7 = c1pvtY;
                if (button7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btn_Close");
                    button7 = null;
                }
                button7.setVisibility(8);
                CheckBox checkBox = nyeBEo;
                if (checkBox == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("checkbox_skip");
                    checkBox = null;
                }
                checkBox.setVisibility(0);
                Button button8 = sMxPLer;
                if (button8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnSkipIssue");
                    button8 = null;
                }
                button8.setVisibility(0);
                Button button9 = sMxPLer;
                if (button9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnSkipIssue");
                    button9 = null;
                }
                button9.setEnabled(true);
                Button button10 = sMxPLer;
                if (button10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnSkipIssue");
                } else {
                    button = button10;
                }
                rE2D9ww(button);
            } catch (Exception e11) {
                LogUtil.error$default(LogUtil.INSTANCE, "RecyclerViewInteractor", e11.toString(), null, 4, null);
            }
        }
    }

    public static final void yRhi0ouT(Response response, RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(response, "$response");
        Intrinsics.checkNotNullParameter(recyclerView, "$recyclerView");
        baBvqf = new xu.N1vNRFSd(response);
        ArrayList arrayList = Z9.ANa7XE.n84TFkA9;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                String str = (String) obj;
                xu.N1vNRFSd n1vNRFSd = baBvqf;
                Intrinsics.checkNotNull(n1vNRFSd);
                if (!n1vNRFSd.fdmP9GD.contains(str)) {
                    xu.N1vNRFSd n1vNRFSd2 = baBvqf;
                    Intrinsics.checkNotNull(n1vNRFSd2);
                    n1vNRFSd2.fdmP9GD.add(str);
                }
            }
        }
        NVYHbAY nVYHbAY = N5ObrQe.zhrt;
        recyclerView.setLayoutManager(new LinearLayoutManager(NVYHbAY.yDLVZ()));
        recyclerView.setAdapter(baBvqf);
        xu.N1vNRFSd n1vNRFSd3 = baBvqf;
        Intrinsics.checkNotNull(n1vNRFSd3);
        n1vNRFSd3.notifyDataSetChanged();
    }

    public static void ydGaB1bU(final Response response, final RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        try {
            Activity currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity();
            Intrinsics.checkNotNull(currentActivity);
            currentActivity.runOnUiThread(new Runnable() { // from class: V9.I1KGSb0S
                @Override // java.lang.Runnable
                public final void run() {
                    CuakH3s9.egsKh(response, recyclerView);
                }
            });
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "RecyclerViewInteractor", e10.toString(), null, 4, null);
        }
    }

    public static final void yxejkub(Response response, CuakH3s9 this$0) {
        Intrinsics.checkNotNullParameter(response, "$response");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Activity currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity();
        Intrinsics.checkNotNull(currentActivity);
        if (currentActivity.isFinishing()) {
            return;
        }
        BottomSheetDialog bottomSheetDialog = dUI84;
        Intrinsics.checkNotNull(bottomSheetDialog);
        if (bottomSheetDialog.isShowing()) {
            return;
        }
        BottomSheetDialog bottomSheetDialog2 = dUI84;
        Intrinsics.checkNotNull(bottomSheetDialog2);
        bottomSheetDialog2.show();
        Integer vulnerabilityCode = response.getVulnerabilityCode();
        Intrinsics.checkNotNull(vulnerabilityCode);
        vulnerabilityCode.getClass();
        ArrayList arrayList = eLbhX59K;
        if (!arrayList.contains(vulnerabilityCode)) {
            arrayList.add(vulnerabilityCode);
        }
        BottomSheetDialog bottomSheetDialog3 = dUI84;
        Intrinsics.checkNotNull(bottomSheetDialog3);
        if (bottomSheetDialog3.isShowing()) {
            return;
        }
        try {
            StackTraceElement[] stackTrace = new Throwable("sx-caller-trace").getStackTrace();
            Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
            StackTraceElement stackTraceElement = (StackTraceElement) ArraysKt.firstOrNull(stackTrace);
            if (stackTraceElement != null) {
                stackTraceElement.getClassName();
            }
            if (stackTraceElement != null) {
                stackTraceElement.getMethodName();
            }
            if (stackTraceElement != null) {
                stackTraceElement.getFileName();
            }
            if (stackTraceElement != null) {
                stackTraceElement.getLineNumber();
            }
            ThreadsKt.thread$default(false, true, null, null, 0, p133ea.RFQ3AA8.ihueSqAL, 29, null);
        } catch (Throwable unused) {
        }
        this$0.getClass();
        cNOKsX();
    }

    public static final void z3luKc(Response response, RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(response, "$response");
        Intrinsics.checkNotNullParameter(recyclerView, "$recyclerView");
        e13FQ6 = new xu.N1vNRFSd(response);
        HashMap map = Z9.ANa7XE.uTIfLNK0;
        if (!map.isEmpty()) {
            for (String str : map.keySet()) {
                xu.N1vNRFSd n1vNRFSd = e13FQ6;
                Intrinsics.checkNotNull(n1vNRFSd);
                if (!n1vNRFSd.fdmP9GD.contains(str)) {
                    xu.N1vNRFSd n1vNRFSd2 = e13FQ6;
                    Intrinsics.checkNotNull(n1vNRFSd2);
                    n1vNRFSd2.fdmP9GD.add(str);
                }
            }
        }
        NVYHbAY nVYHbAY = N5ObrQe.zhrt;
        recyclerView.setLayoutManager(new LinearLayoutManager(NVYHbAY.yDLVZ()));
        recyclerView.setAdapter(e13FQ6);
        xu.N1vNRFSd n1vNRFSd3 = e13FQ6;
        Intrinsics.checkNotNull(n1vNRFSd3);
        n1vNRFSd3.notifyDataSetChanged();
    }

    public static final void zPJpxWz(CuakH3s9 this$0, Response response, RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(response, "$response");
        Intrinsics.checkNotNullParameter(recyclerView, "$recyclerView");
        this$0.getClass();
        iQPti = new xu.N1vNRFSd(response);
        LogUtil.INSTANCE.getClass();
        ArrayList arrayList = Z9.ANa7XE.q1ORKN;
        if (arrayList.isEmpty()) {
            Integer vulnerabilityCode = response.getVulnerabilityCode();
            if (vulnerabilityCode != null) {
                Ncz6mJ.oyaOvpOs(vulnerabilityCode.intValue(), null);
            }
        } else {
            this$0.mK94T(arrayList);
            k85yoboL(arrayList);
        }
        NVYHbAY nVYHbAY = N5ObrQe.zhrt;
        recyclerView.setLayoutManager(new LinearLayoutManager(NVYHbAY.yDLVZ()));
        recyclerView.setAdapter(iQPti);
        xu.N1vNRFSd n1vNRFSd = iQPti;
        if (n1vNRFSd != null) {
            n1vNRFSd.notifyDataSetChanged();
        }
    }

    public static final void zgyCN88q(CuakH3s9 this$0, Response response, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(response, "$response");
        this$0.getClass();
        fIz14cTt(response);
    }

    public static void zlPyDfl() {
        try {
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            Context contextYDLVZ = NVYHbAY.yDLVZ();
            Intrinsics.checkNotNullParameter(contextYDLVZ, "<this>");
            Intrinsics.checkNotNullParameter("AppProtecttBtnFixIssue", "name");
            int identifier = contextYDLVZ.getResources().getIdentifier("AppProtecttBtnFixIssue", "style", contextYDLVZ.getPackageName());
            Button button = null;
            if (identifier != 0) {
                Button button2 = bsO5Vo;
                if (button2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnFixIssue");
                    button2 = null;
                }
                button2.setTextAppearance(identifier);
            }
            Button button3 = bsO5Vo;
            if (button3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnFixIssue");
                button3 = null;
            }
            Wg91SLQ.eszJ2B0a(button3, R.dimen.ap_btn_fix_issue_text_size);
            if (identifier != 0) {
                boolean z10 = false;
                try {
                    TypedArray typedArrayObtainStyledAttributes = NVYHbAY.yDLVZ().obtainStyledAttributes(identifier, new int[]{android.R.attr.textColor});
                    Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
                    try {
                        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(0);
                        typedArrayObtainStyledAttributes.recycle();
                        z10 = zHasValue;
                    } catch (Throwable th2) {
                        typedArrayObtainStyledAttributes.recycle();
                        throw th2;
                    }
                } catch (Exception e10) {
                    LogUtil.error$default(LogUtil.INSTANCE, "AlertButtonDimens", e10.toString(), null, 4, null);
                }
                if (z10) {
                    return;
                }
            }
            Button button4 = bsO5Vo;
            if (button4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnFixIssue");
            } else {
                button = button4;
            }
            NVYHbAY nVYHbAY2 = N5ObrQe.zhrt;
            button.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(NVYHbAY.yDLVZ(), R.color.ap_btn_fix_issue_text_color));
        } catch (Exception e11) {
            LogUtil.error$default(LogUtil.INSTANCE, "AlertButtonDimens", e11.toString(), null, 4, null);
        }
    }

    public final void akPTh9t(Response response) {
        Intrinsics.checkNotNullParameter(response, "response");
        try {
            ImageView imageView = null;
            if (D4KLUvX.zDWsfFRp() != 0 && D4KLUvX.zDWsfFRp() != 1) {
                aNB31q();
                ImageView imageView2 = oyaOvpOs;
                if (imageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivBackButtonFixIssuesView");
                } else {
                    imageView = imageView2;
                }
                imageView.setVisibility(0);
                return;
            }
            ViewFlipper viewFlipper = yxejkub;
            if (viewFlipper != null) {
                Intrinsics.checkNotNull(viewFlipper);
                viewFlipper.setDisplayedChild(1);
            } else {
                ConstraintLayout constraintLayout = uYRSwDm;
                if (constraintLayout != null) {
                    constraintLayout.setVisibility(8);
                }
                D4KLUvX.osx7Pl0E().setVisibility(0);
            }
            ImageView imageView3 = oyaOvpOs;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivBackButtonFixIssuesView");
            } else {
                imageView = imageView3;
            }
            imageView.setVisibility(8);
            e13FQ6(response);
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "RecyclerViewInteractor", e10.toString(), null, 4, null);
        }
    }

    public final void ax4dV(final Response response) {
        Intrinsics.checkNotNullParameter(response, "response");
        Activity currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity();
        if (currentActivity != null) {
            currentActivity.runOnUiThread(new Runnable() { // from class: V9.ZTkvew3
                @Override // java.lang.Runnable
                public final void run() {
                    CuakH3s9.oZuW0(this.njNibPNp, response);
                }
            });
        }
    }

    public final View ceTXybVl() {
        View view = this.eszJ2B0a;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException(SFConstants.VIEW);
        return null;
    }

    public final void dhljW() {
        try {
            ArrayList arrayList = pGHyP;
            ArrayList arrayList2 = qLLw0g;
            arrayList.addAll(arrayList2);
            List listDistinct = CollectionsKt.distinct(arrayList);
            if (listDistinct.isEmpty()) {
                return;
            }
            zPJpxWz.clear();
            HicDZW hicDZW = q1ORKN;
            if (hicDZW != null) {
                hicDZW.notifyDataSetChanged();
            }
            BottomSheetDialog bottomSheetDialog = ivfTYNl;
            if (bottomSheetDialog != null) {
                Intrinsics.checkNotNull(bottomSheetDialog);
                bottomSheetDialog.dismiss();
            }
            ivfTYNl = null;
            arrayList2.clear();
            List listMinus = CollectionsKt.minus((Iterable) listDistinct, (Iterable) N5ObrQe.vBdd);
            if (listMinus.isEmpty()) {
                return;
            }
            Iterator it2 = listMinus.iterator();
            while (it2.hasNext()) {
                int iIntValue = ((Number) it2.next()).intValue();
                if (iIntValue == 215) {
                    p104db.ItX6BnZf itX6BnZf = p104db.ItX6BnZf.zDWsfFRp;
                    Intrinsics.checkNotNull(itX6BnZf);
                    Ic4QO ic4QO = N5ObrQe.b21f;
                    Intrinsics.checkNotNull(ic4QO);
                    ic4QO.getClass();
                    Rule ruleGA0EO = Ic4QO.gA0EO(p497q7.SFMiYa.REQUEST_CODE_PROMO_ADD_MONEY);
                    Intrinsics.checkNotNull(ruleGA0EO);
                    itX6BnZf.rjljd6i(ruleGA0EO, "SecondScreen");
                } else {
                    kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new BcXKTU(iIntValue, this, null), 2, null);
                }
            }
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "RecyclerViewInteractor", e10.toString(), null, 4, null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:199:0x0463 A[Catch: Exception -> 0x00dc, TryCatch #1 {Exception -> 0x00dc, blocks: (B:3:0x000d, B:5:0x00d5, B:13:0x00ee, B:16:0x00f9, B:17:0x00fd, B:19:0x0104, B:20:0x0108, B:22:0x010f, B:23:0x0115, B:27:0x0127, B:29:0x0145, B:31:0x0149, B:32:0x014f, B:33:0x015e, B:36:0x0173, B:38:0x0177, B:39:0x017b, B:41:0x0182, B:42:0x0186, B:44:0x018d, B:45:0x0191, B:56:0x01b6, B:58:0x01ba, B:59:0x01c0, B:62:0x01d7, B:63:0x01db, B:68:0x01fe, B:71:0x0219, B:73:0x021d, B:74:0x0221, B:76:0x0228, B:77:0x022c, B:79:0x0235, B:81:0x0239, B:82:0x023d, B:83:0x0240, B:85:0x0256, B:87:0x025a, B:88:0x025e, B:89:0x0261, B:91:0x0265, B:92:0x0269, B:94:0x0270, B:95:0x0274, B:97:0x027e, B:98:0x0282, B:172:0x0400, B:174:0x0407, B:175:0x040d, B:179:0x041e, B:181:0x0426, B:183:0x042c, B:185:0x0430, B:186:0x0434, B:421:0x07e7, B:423:0x07eb, B:425:0x07f1, B:187:0x0441, B:194:0x0454, B:208:0x0486, B:219:0x04b2, B:230:0x04de, B:241:0x050b, B:252:0x0539, B:263:0x0565, B:274:0x0593, B:285:0x05c1, B:296:0x05ef, B:307:0x061d, B:318:0x064b, B:329:0x0679, B:340:0x06a7, B:351:0x06d5, B:362:0x0701, B:373:0x072f, B:384:0x075b, B:395:0x0786, B:406:0x07b1, B:417:0x07dc, B:419:0x07e0, B:420:0x07e4, B:409:0x07b8, B:411:0x07c0, B:413:0x07c8, B:415:0x07cc, B:416:0x07d0, B:398:0x078d, B:400:0x0795, B:402:0x079d, B:404:0x07a1, B:405:0x07a5, B:387:0x0762, B:389:0x076a, B:391:0x0772, B:393:0x0776, B:394:0x077a, B:376:0x0736, B:378:0x073e, B:380:0x0746, B:382:0x074a, B:383:0x074e, B:365:0x0708, B:367:0x0710, B:369:0x071a, B:371:0x071e, B:372:0x0722, B:354:0x06dc, B:356:0x06e4, B:358:0x06ec, B:360:0x06f0, B:361:0x06f4, B:343:0x06ae, B:345:0x06b6, B:347:0x06c0, B:349:0x06c4, B:350:0x06c8, B:332:0x0680, B:334:0x0688, B:336:0x0692, B:338:0x0696, B:339:0x069a, B:321:0x0652, B:323:0x065a, B:325:0x0664, B:327:0x0668, B:328:0x066c, B:310:0x0624, B:312:0x062c, B:314:0x0636, B:316:0x063a, B:317:0x063e, B:299:0x05f6, B:301:0x05fe, B:303:0x0608, B:305:0x060c, B:306:0x0610, B:288:0x05c8, B:290:0x05d0, B:292:0x05da, B:294:0x05de, B:295:0x05e2, B:277:0x059a, B:279:0x05a2, B:281:0x05ac, B:283:0x05b0, B:284:0x05b4, B:266:0x056c, B:268:0x0574, B:270:0x057e, B:272:0x0582, B:273:0x0586, B:255:0x0540, B:257:0x0548, B:259:0x0550, B:261:0x0554, B:262:0x0558, B:244:0x0512, B:246:0x051a, B:248:0x0524, B:250:0x0528, B:251:0x052c, B:233:0x04e5, B:235:0x04ec, B:237:0x04f6, B:239:0x04fa, B:240:0x04fe, B:222:0x04b9, B:224:0x04c1, B:226:0x04c9, B:228:0x04cd, B:229:0x04d1, B:211:0x048d, B:213:0x0495, B:215:0x049d, B:217:0x04a1, B:218:0x04a5, B:197:0x045b, B:199:0x0463, B:201:0x0467, B:202:0x046b, B:204:0x0474, B:207:0x047f, B:206:0x047a, B:190:0x0448, B:192:0x0450, B:99:0x0296, B:101:0x029a, B:102:0x029e, B:104:0x02ca, B:105:0x02ce, B:107:0x0302, B:109:0x0308, B:112:0x0311, B:113:0x0315, B:115:0x0325, B:117:0x032b, B:120:0x0334, B:121:0x0338, B:123:0x0348, B:125:0x034e, B:127:0x0355, B:128:0x035b, B:130:0x036b, B:132:0x0371, B:135:0x037a, B:136:0x037e, B:138:0x0385, B:139:0x0389, B:141:0x038f, B:143:0x0393, B:144:0x0397, B:146:0x039d, B:148:0x03a3, B:150:0x03a7, B:151:0x03ab, B:152:0x03ae, B:154:0x03b2, B:155:0x03b6, B:157:0x03bd, B:158:0x03c1, B:160:0x03cb, B:161:0x03cf, B:163:0x03d7, B:164:0x03db, B:166:0x03e4, B:167:0x03e8, B:168:0x03f0, B:170:0x03f4, B:171:0x03f8, B:67:0x01ed, B:46:0x0195, B:48:0x0199, B:49:0x019d, B:51:0x01a4, B:52:0x01a8, B:54:0x01af, B:55:0x01b3, B:8:0x00df, B:12:0x00e7, B:11:0x00e4, B:64:0x01e2), top: B:431:0x000d, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:201:0x0467 A[Catch: Exception -> 0x00dc, TryCatch #1 {Exception -> 0x00dc, blocks: (B:3:0x000d, B:5:0x00d5, B:13:0x00ee, B:16:0x00f9, B:17:0x00fd, B:19:0x0104, B:20:0x0108, B:22:0x010f, B:23:0x0115, B:27:0x0127, B:29:0x0145, B:31:0x0149, B:32:0x014f, B:33:0x015e, B:36:0x0173, B:38:0x0177, B:39:0x017b, B:41:0x0182, B:42:0x0186, B:44:0x018d, B:45:0x0191, B:56:0x01b6, B:58:0x01ba, B:59:0x01c0, B:62:0x01d7, B:63:0x01db, B:68:0x01fe, B:71:0x0219, B:73:0x021d, B:74:0x0221, B:76:0x0228, B:77:0x022c, B:79:0x0235, B:81:0x0239, B:82:0x023d, B:83:0x0240, B:85:0x0256, B:87:0x025a, B:88:0x025e, B:89:0x0261, B:91:0x0265, B:92:0x0269, B:94:0x0270, B:95:0x0274, B:97:0x027e, B:98:0x0282, B:172:0x0400, B:174:0x0407, B:175:0x040d, B:179:0x041e, B:181:0x0426, B:183:0x042c, B:185:0x0430, B:186:0x0434, B:421:0x07e7, B:423:0x07eb, B:425:0x07f1, B:187:0x0441, B:194:0x0454, B:208:0x0486, B:219:0x04b2, B:230:0x04de, B:241:0x050b, B:252:0x0539, B:263:0x0565, B:274:0x0593, B:285:0x05c1, B:296:0x05ef, B:307:0x061d, B:318:0x064b, B:329:0x0679, B:340:0x06a7, B:351:0x06d5, B:362:0x0701, B:373:0x072f, B:384:0x075b, B:395:0x0786, B:406:0x07b1, B:417:0x07dc, B:419:0x07e0, B:420:0x07e4, B:409:0x07b8, B:411:0x07c0, B:413:0x07c8, B:415:0x07cc, B:416:0x07d0, B:398:0x078d, B:400:0x0795, B:402:0x079d, B:404:0x07a1, B:405:0x07a5, B:387:0x0762, B:389:0x076a, B:391:0x0772, B:393:0x0776, B:394:0x077a, B:376:0x0736, B:378:0x073e, B:380:0x0746, B:382:0x074a, B:383:0x074e, B:365:0x0708, B:367:0x0710, B:369:0x071a, B:371:0x071e, B:372:0x0722, B:354:0x06dc, B:356:0x06e4, B:358:0x06ec, B:360:0x06f0, B:361:0x06f4, B:343:0x06ae, B:345:0x06b6, B:347:0x06c0, B:349:0x06c4, B:350:0x06c8, B:332:0x0680, B:334:0x0688, B:336:0x0692, B:338:0x0696, B:339:0x069a, B:321:0x0652, B:323:0x065a, B:325:0x0664, B:327:0x0668, B:328:0x066c, B:310:0x0624, B:312:0x062c, B:314:0x0636, B:316:0x063a, B:317:0x063e, B:299:0x05f6, B:301:0x05fe, B:303:0x0608, B:305:0x060c, B:306:0x0610, B:288:0x05c8, B:290:0x05d0, B:292:0x05da, B:294:0x05de, B:295:0x05e2, B:277:0x059a, B:279:0x05a2, B:281:0x05ac, B:283:0x05b0, B:284:0x05b4, B:266:0x056c, B:268:0x0574, B:270:0x057e, B:272:0x0582, B:273:0x0586, B:255:0x0540, B:257:0x0548, B:259:0x0550, B:261:0x0554, B:262:0x0558, B:244:0x0512, B:246:0x051a, B:248:0x0524, B:250:0x0528, B:251:0x052c, B:233:0x04e5, B:235:0x04ec, B:237:0x04f6, B:239:0x04fa, B:240:0x04fe, B:222:0x04b9, B:224:0x04c1, B:226:0x04c9, B:228:0x04cd, B:229:0x04d1, B:211:0x048d, B:213:0x0495, B:215:0x049d, B:217:0x04a1, B:218:0x04a5, B:197:0x045b, B:199:0x0463, B:201:0x0467, B:202:0x046b, B:204:0x0474, B:207:0x047f, B:206:0x047a, B:190:0x0448, B:192:0x0450, B:99:0x0296, B:101:0x029a, B:102:0x029e, B:104:0x02ca, B:105:0x02ce, B:107:0x0302, B:109:0x0308, B:112:0x0311, B:113:0x0315, B:115:0x0325, B:117:0x032b, B:120:0x0334, B:121:0x0338, B:123:0x0348, B:125:0x034e, B:127:0x0355, B:128:0x035b, B:130:0x036b, B:132:0x0371, B:135:0x037a, B:136:0x037e, B:138:0x0385, B:139:0x0389, B:141:0x038f, B:143:0x0393, B:144:0x0397, B:146:0x039d, B:148:0x03a3, B:150:0x03a7, B:151:0x03ab, B:152:0x03ae, B:154:0x03b2, B:155:0x03b6, B:157:0x03bd, B:158:0x03c1, B:160:0x03cb, B:161:0x03cf, B:163:0x03d7, B:164:0x03db, B:166:0x03e4, B:167:0x03e8, B:168:0x03f0, B:170:0x03f4, B:171:0x03f8, B:67:0x01ed, B:46:0x0195, B:48:0x0199, B:49:0x019d, B:51:0x01a4, B:52:0x01a8, B:54:0x01af, B:55:0x01b3, B:8:0x00df, B:12:0x00e7, B:11:0x00e4, B:64:0x01e2), top: B:431:0x000d, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:206:0x047a A[Catch: Exception -> 0x00dc, TryCatch #1 {Exception -> 0x00dc, blocks: (B:3:0x000d, B:5:0x00d5, B:13:0x00ee, B:16:0x00f9, B:17:0x00fd, B:19:0x0104, B:20:0x0108, B:22:0x010f, B:23:0x0115, B:27:0x0127, B:29:0x0145, B:31:0x0149, B:32:0x014f, B:33:0x015e, B:36:0x0173, B:38:0x0177, B:39:0x017b, B:41:0x0182, B:42:0x0186, B:44:0x018d, B:45:0x0191, B:56:0x01b6, B:58:0x01ba, B:59:0x01c0, B:62:0x01d7, B:63:0x01db, B:68:0x01fe, B:71:0x0219, B:73:0x021d, B:74:0x0221, B:76:0x0228, B:77:0x022c, B:79:0x0235, B:81:0x0239, B:82:0x023d, B:83:0x0240, B:85:0x0256, B:87:0x025a, B:88:0x025e, B:89:0x0261, B:91:0x0265, B:92:0x0269, B:94:0x0270, B:95:0x0274, B:97:0x027e, B:98:0x0282, B:172:0x0400, B:174:0x0407, B:175:0x040d, B:179:0x041e, B:181:0x0426, B:183:0x042c, B:185:0x0430, B:186:0x0434, B:421:0x07e7, B:423:0x07eb, B:425:0x07f1, B:187:0x0441, B:194:0x0454, B:208:0x0486, B:219:0x04b2, B:230:0x04de, B:241:0x050b, B:252:0x0539, B:263:0x0565, B:274:0x0593, B:285:0x05c1, B:296:0x05ef, B:307:0x061d, B:318:0x064b, B:329:0x0679, B:340:0x06a7, B:351:0x06d5, B:362:0x0701, B:373:0x072f, B:384:0x075b, B:395:0x0786, B:406:0x07b1, B:417:0x07dc, B:419:0x07e0, B:420:0x07e4, B:409:0x07b8, B:411:0x07c0, B:413:0x07c8, B:415:0x07cc, B:416:0x07d0, B:398:0x078d, B:400:0x0795, B:402:0x079d, B:404:0x07a1, B:405:0x07a5, B:387:0x0762, B:389:0x076a, B:391:0x0772, B:393:0x0776, B:394:0x077a, B:376:0x0736, B:378:0x073e, B:380:0x0746, B:382:0x074a, B:383:0x074e, B:365:0x0708, B:367:0x0710, B:369:0x071a, B:371:0x071e, B:372:0x0722, B:354:0x06dc, B:356:0x06e4, B:358:0x06ec, B:360:0x06f0, B:361:0x06f4, B:343:0x06ae, B:345:0x06b6, B:347:0x06c0, B:349:0x06c4, B:350:0x06c8, B:332:0x0680, B:334:0x0688, B:336:0x0692, B:338:0x0696, B:339:0x069a, B:321:0x0652, B:323:0x065a, B:325:0x0664, B:327:0x0668, B:328:0x066c, B:310:0x0624, B:312:0x062c, B:314:0x0636, B:316:0x063a, B:317:0x063e, B:299:0x05f6, B:301:0x05fe, B:303:0x0608, B:305:0x060c, B:306:0x0610, B:288:0x05c8, B:290:0x05d0, B:292:0x05da, B:294:0x05de, B:295:0x05e2, B:277:0x059a, B:279:0x05a2, B:281:0x05ac, B:283:0x05b0, B:284:0x05b4, B:266:0x056c, B:268:0x0574, B:270:0x057e, B:272:0x0582, B:273:0x0586, B:255:0x0540, B:257:0x0548, B:259:0x0550, B:261:0x0554, B:262:0x0558, B:244:0x0512, B:246:0x051a, B:248:0x0524, B:250:0x0528, B:251:0x052c, B:233:0x04e5, B:235:0x04ec, B:237:0x04f6, B:239:0x04fa, B:240:0x04fe, B:222:0x04b9, B:224:0x04c1, B:226:0x04c9, B:228:0x04cd, B:229:0x04d1, B:211:0x048d, B:213:0x0495, B:215:0x049d, B:217:0x04a1, B:218:0x04a5, B:197:0x045b, B:199:0x0463, B:201:0x0467, B:202:0x046b, B:204:0x0474, B:207:0x047f, B:206:0x047a, B:190:0x0448, B:192:0x0450, B:99:0x0296, B:101:0x029a, B:102:0x029e, B:104:0x02ca, B:105:0x02ce, B:107:0x0302, B:109:0x0308, B:112:0x0311, B:113:0x0315, B:115:0x0325, B:117:0x032b, B:120:0x0334, B:121:0x0338, B:123:0x0348, B:125:0x034e, B:127:0x0355, B:128:0x035b, B:130:0x036b, B:132:0x0371, B:135:0x037a, B:136:0x037e, B:138:0x0385, B:139:0x0389, B:141:0x038f, B:143:0x0393, B:144:0x0397, B:146:0x039d, B:148:0x03a3, B:150:0x03a7, B:151:0x03ab, B:152:0x03ae, B:154:0x03b2, B:155:0x03b6, B:157:0x03bd, B:158:0x03c1, B:160:0x03cb, B:161:0x03cf, B:163:0x03d7, B:164:0x03db, B:166:0x03e4, B:167:0x03e8, B:168:0x03f0, B:170:0x03f4, B:171:0x03f8, B:67:0x01ed, B:46:0x0195, B:48:0x0199, B:49:0x019d, B:51:0x01a4, B:52:0x01a8, B:54:0x01af, B:55:0x01b3, B:8:0x00df, B:12:0x00e7, B:11:0x00e4, B:64:0x01e2), top: B:431:0x000d, inners: #0 }] */
    public final void e13FQ6(final Response response) {
        CardView cardView;
        String blockListApp;
        Button button;
        Intrinsics.checkNotNullParameter(response, "response");
        try {
            BottomSheetDialog bottomSheetDialog = ivfTYNl;
            Intrinsics.checkNotNull(bottomSheetDialog);
            BottomSheetBehavior<FrameLayout> behavior = bottomSheetDialog.getBehavior();
            Intrinsics.checkNotNullExpressionValue(behavior, "getBehavior(...)");
            View viewFindViewById = ceTXybVl().findViewById(pfHToxF("ap_radioGroupYesNo"));
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            eImdmIyv = (RadioGroup) viewFindViewById;
            View viewFindViewById2 = ceTXybVl().findViewById(pfHToxF("ap_radioButtonYes"));
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            mK94T = (RadioButton) viewFindViewById2;
            View viewFindViewById3 = ceTXybVl().findViewById(pfHToxF("ap_radioButtonNo"));
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            eTQUrp = (RadioButton) viewFindViewById3;
            View viewFindViewById4 = ceTXybVl().findViewById(pfHToxF("ap_checkbox_skip"));
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            nyeBEo = (CheckBox) viewFindViewById4;
            View viewFindViewById5 = ceTXybVl().findViewById(pfHToxF("ap_cv_question"));
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            z3luKc = (CardView) viewFindViewById5;
            gOqrBax = (TextView) ceTXybVl().findViewById(pfHToxF("ap_user_question"));
            View viewFindViewById6 = ceTXybVl().findViewById(pfHToxF("ap_cl_card_view"));
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
            fIz14cTt = (ConstraintLayout) viewFindViewById6;
            NestedScrollView nestedScrollView = (NestedScrollView) ceTXybVl().findViewById(pfHToxF("ap_nested_scrollView"));
            TextView hintTextView = (TextView) ceTXybVl().findViewById(pfHToxF("ap_tv_detail_scroll_hint"));
            ViewFlipper viewFlipper = yxejkub;
            if (viewFlipper != null) {
                Intrinsics.checkNotNull(viewFlipper);
                viewFlipper.setDisplayedChild(1);
            } else {
                ConstraintLayout constraintLayout = uYRSwDm;
                if (constraintLayout != null) {
                    constraintLayout.setVisibility(8);
                }
                D4KLUvX.osx7Pl0E().setVisibility(0);
            }
            Language languageOsx7Pl0E = Ncz6mJ.osx7Pl0E(response);
            Button button2 = sMxPLer;
            if (button2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnSkipIssue");
                button2 = null;
            }
            button2.setEnabled(true);
            Button button3 = sMxPLer;
            if (button3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnSkipIssue");
                button3 = null;
            }
            button3.setVisibility(0);
            TextView textView = ceTXybVl;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recommendationText");
                textView = null;
            }
            textView.setText(languageOsx7Pl0E.getRecommendation());
            String str = eLbhX59K() ? "ap_blue" : "ap_bgblue";
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            int identifier = NVYHbAY.yDLVZ().getResources().getIdentifier(str, "color", NVYHbAY.yDLVZ().getPackageName());
            if (!eLbhX59K()) {
                CardView cardView2 = gA0EO;
                if (cardView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cl_navdesc");
                    cardView2 = null;
                }
                cardView2.setBackgroundTintList(NVYHbAY.yDLVZ().getResources().getColorStateList(identifier));
            }
            Set setKeySet = KeEzd6Yp.osx7Pl0E.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
            if (CollectionsKt.contains(setKeySet, response.getVulnerabilityCode())) {
                CheckBox checkBox = n84TFkA9;
                if (checkBox == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cb_ignoreIssueView");
                    checkBox = null;
                }
                checkBox.setVisibility(0);
                CheckBox checkBox2 = n84TFkA9;
                if (checkBox2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cb_ignoreIssueView");
                    checkBox2 = null;
                }
                checkBox2.setChecked(false);
                Button button4 = sMxPLer;
                if (button4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnSkipIssue");
                    button4 = null;
                }
                n84TFkA9(button4);
            } else {
                CheckBox checkBox3 = n84TFkA9;
                if (checkBox3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cb_ignoreIssueView");
                    checkBox3 = null;
                }
                checkBox3.setVisibility(8);
                CheckBox checkBox4 = n84TFkA9;
                if (checkBox4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cb_ignoreIssueView");
                    checkBox4 = null;
                }
                checkBox4.setChecked(false);
                Button button5 = sMxPLer;
                if (button5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnSkipIssue");
                    button5 = null;
                }
                rE2D9ww(button5);
            }
            TextView textView2 = jdF33N;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tv_threatTitle");
                textView2 = null;
            }
            String title = languageOsx7Pl0E.getTitle();
            Intrinsics.checkNotNull(title);
            textView2.setText(StringsKt.substringBefore$default(title, "!", (String) null, 2, (Object) null));
            TextView textView3 = egsKh;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tv_threatDesc");
                textView3 = null;
            }
            textView3.setText(languageOsx7Pl0E.getMsg());
            try {
                oyaOvpOs(ceTXybVl(), "ap_tv_description_navigation_title");
            } catch (Exception e10) {
                LogUtil.error$default(LogUtil.INSTANCE, "RecyclerViewInteractor", e10.toString(), null, 4, null);
            }
            Set setKeySet2 = KeEzd6Yp.eszJ2B0a().keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet2, "<get-keys>(...)");
            if (CollectionsKt.contains(setKeySet2, response.getVulnerabilityCode())) {
                CardView cardView3 = z3luKc;
                if (cardView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cv_question");
                    cardView3 = null;
                }
                cardView3.setVisibility(0);
                Activity context = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                Intrinsics.checkNotNull(context);
                Intrinsics.checkNotNullParameter(context, "context");
                behavior.setPeekHeight((int) (((double) context.getResources().getDisplayMetrics().heightPixels) * 0.8d));
                ConstraintLayout constraintLayout2 = fIz14cTt;
                if (constraintLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cl_card_view");
                    constraintLayout2 = null;
                }
                constraintLayout2.getLayoutParams().height = (int) (((double) behavior.getPeekHeight()) * 0.5d);
                behavior.getPeekHeight();
                behavior.setDraggable(false);
                Intrinsics.checkNotNull(hintTextView);
                Intrinsics.checkNotNull(nestedScrollView);
                eImdmIyv(hintTextView, nestedScrollView);
                TextView textView4 = gOqrBax;
                Intrinsics.checkNotNull(textView4);
                AdaptiveConfigResponse adaptiveConfigResponse = (AdaptiveConfigResponse) KeEzd6Yp.eszJ2B0a().get(response.getVulnerabilityCode());
                textView4.setText(adaptiveConfigResponse != null ? adaptiveConfigResponse.getConditionaltitle() : null);
                RadioButton radioButton = mK94T;
                if (radioButton == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("radioButtonYes");
                    radioButton = null;
                }
                AdaptiveConfigResponse adaptiveConfigResponse2 = (AdaptiveConfigResponse) KeEzd6Yp.eszJ2B0a().get(response.getVulnerabilityCode());
                radioButton.setText(adaptiveConfigResponse2 != null ? adaptiveConfigResponse2.getYesmessage() : null);
                RadioButton radioButton2 = eTQUrp;
                if (radioButton2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("radioButtonNo");
                    radioButton2 = null;
                }
                AdaptiveConfigResponse adaptiveConfigResponse3 = (AdaptiveConfigResponse) KeEzd6Yp.eszJ2B0a().get(response.getVulnerabilityCode());
                radioButton2.setText(adaptiveConfigResponse3 != null ? adaptiveConfigResponse3.getNomessage() : null);
                CheckBox checkBox5 = nyeBEo;
                if (checkBox5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("checkbox_skip");
                    checkBox5 = null;
                }
                AdaptiveConfigResponse adaptiveConfigResponse4 = (AdaptiveConfigResponse) KeEzd6Yp.eszJ2B0a().get(response.getVulnerabilityCode());
                checkBox5.setText(adaptiveConfigResponse4 != null ? adaptiveConfigResponse4.getConditionalmsg() : null);
                RadioGroup radioGroup = eImdmIyv;
                if (radioGroup == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("radioGroupContainer");
                    radioGroup = null;
                }
                radioGroup.clearCheck();
                RadioButton radioButton3 = mK94T;
                if (radioButton3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("radioButtonYes");
                    radioButton3 = null;
                }
                if (!radioButton3.isChecked()) {
                    RadioButton radioButton4 = eTQUrp;
                    if (radioButton4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("radioButtonNo");
                        radioButton4 = null;
                    }
                    if (!radioButton4.isChecked()) {
                        if (jNLC3lHE()) {
                            Button button6 = c1pvtY;
                            if (button6 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("btn_Close");
                                button6 = null;
                            }
                            jQ1un5PA(button6);
                        }
                        Button button7 = sMxPLer;
                        if (button7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("btnSkipIssue");
                            button7 = null;
                        }
                        n84TFkA9(button7);
                        Button button8 = sMxPLer;
                        if (button8 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("btnSkipIssue");
                            button8 = null;
                        }
                        button8.setEnabled(false);
                        D4KLUvX.eszJ2B0a();
                        TextView textView5 = egsKh;
                        if (textView5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tv_threatDesc");
                            textView5 = null;
                        }
                        textView5.setMaxLines(3);
                        TextView textView6 = egsKh;
                        if (textView6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tv_threatDesc");
                            textView6 = null;
                        }
                        textView6.setEllipsize(TextUtils.TruncateAt.END);
                        TextView textView7 = egsKh;
                        if (textView7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tv_threatDesc");
                            textView7 = null;
                        }
                        textView7.setOnClickListener(new View.OnClickListener() { // from class: V9.Gyx10a
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                CuakH3s9.rxiMtKDl(view);
                            }
                        });
                    }
                }
                RadioGroup radioGroup2 = eImdmIyv;
                if (radioGroup2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("radioGroupContainer");
                    radioGroup2 = null;
                }
                radioGroup2.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: V9.NUIvmoc
                    @Override // android.widget.RadioGroup.OnCheckedChangeListener
                    public final void onCheckedChanged(RadioGroup radioGroup3, int i10) {
                        CuakH3s9.xAepMXB(this.njNibPNp, radioGroup3, i10);
                    }
                });
            } else {
                Button button9 = c1pvtY;
                if (button9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btn_Close");
                    button9 = null;
                }
                button9.setVisibility(0);
                Button button10 = c1pvtY;
                if (button10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btn_Close");
                    button10 = null;
                }
                button10.setEnabled(true);
                if (jNLC3lHE()) {
                    Button button11 = c1pvtY;
                    if (button11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("btn_Close");
                        button11 = null;
                    }
                    sgXstV(button11);
                }
                D4KLUvX.eszJ2B0a();
                Set setKeySet3 = KeEzd6Yp.osx7Pl0E.keySet();
                Intrinsics.checkNotNullExpressionValue(setKeySet3, "<get-keys>(...)");
                if (!CollectionsKt.contains(setKeySet3, response.getVulnerabilityCode())) {
                    Button button12 = sMxPLer;
                    if (button12 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("btnSkipIssue");
                        button12 = null;
                    }
                    rE2D9ww(button12);
                }
                Button button13 = sMxPLer;
                if (button13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnSkipIssue");
                    button13 = null;
                }
                button13.setVisibility(0);
                CardView cardView4 = z3luKc;
                if (cardView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cv_question");
                    cardView4 = null;
                }
                cardView4.setVisibility(8);
                behavior.setDraggable(false);
                ConstraintLayout constraintLayout3 = fIz14cTt;
                if (constraintLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cl_card_view");
                    constraintLayout3 = null;
                }
                constraintLayout3.getLayoutParams().height = -2;
                Intrinsics.checkNotNull(hintTextView);
                Intrinsics.checkNotNullParameter(hintTextView, "hintTextView");
                hintTextView.setVisibility(8);
            }
            oG3PNj(response);
            ImageView imageView = oyaOvpOs;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivBackButtonFixIssuesView");
                imageView = null;
            }
            imageView.setOnClickListener(new View.OnClickListener() { // from class: V9.O5Z56VT6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CuakH3s9.pwNLHN6(this.njNibPNp, view);
                }
            });
            Integer vulnerabilityCode = response.getVulnerabilityCode();
            if (vulnerabilityCode == null || vulnerabilityCode.intValue() != 215 || response.getBlockListApp() == null) {
                Integer vulnerabilityCode2 = response.getVulnerabilityCode();
                if (vulnerabilityCode2 == null || vulnerabilityCode2.intValue() != 12 || Gq.MY3jR.osx7Pl0E == null) {
                    Integer vulnerabilityCode3 = response.getVulnerabilityCode();
                    if (vulnerabilityCode3 != null && vulnerabilityCode3.intValue() == 1089) {
                        cardView = mTWLV;
                        if (cardView == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("cvBlackListedApps");
                            cardView = null;
                        }
                        cardView.setVisibility(0);
                        blockListApp = response.getBlockListApp();
                        if (blockListApp != null) {
                            response.setBlockListApp(Gq.MY3jR.osx7Pl0E);
                        } else {
                            response.setBlockListApp(Gq.MY3jR.osx7Pl0E);
                        }
                        htsFy(response, wtGiK9b);
                    } else {
                        Integer vulnerabilityCode4 = response.getVulnerabilityCode();
                        if (vulnerabilityCode4 == null || vulnerabilityCode4.intValue() != 35 || Z9.ANa7XE.ivfTYNl.isEmpty()) {
                            Integer vulnerabilityCode5 = response.getVulnerabilityCode();
                            if (vulnerabilityCode5 == null || vulnerabilityCode5.intValue() != 44 || Z9.ANa7XE.osx7Pl0E.isEmpty()) {
                                Integer vulnerabilityCode6 = response.getVulnerabilityCode();
                                if (vulnerabilityCode6 == null || vulnerabilityCode6.intValue() != 6 || Z9.ANa7XE.zgyCN88q().isEmpty()) {
                                    Integer vulnerabilityCode7 = response.getVulnerabilityCode();
                                    if (vulnerabilityCode7 == null || vulnerabilityCode7.intValue() != 1025 || Z9.ANa7XE.zgyCN88q().isEmpty()) {
                                        Integer vulnerabilityCode8 = response.getVulnerabilityCode();
                                        if (vulnerabilityCode8 == null || vulnerabilityCode8.intValue() != 1084 || Z9.ANa7XE.n84TFkA9.isEmpty()) {
                                            Integer vulnerabilityCode9 = response.getVulnerabilityCode();
                                            if (vulnerabilityCode9 == null || vulnerabilityCode9.intValue() != 1032 || Z9.ANa7XE.yRhi0ouT().isEmpty()) {
                                                Integer vulnerabilityCode10 = response.getVulnerabilityCode();
                                                if (vulnerabilityCode10 == null || vulnerabilityCode10.intValue() != 1075 || Z9.ANa7XE.yRhi0ouT().isEmpty()) {
                                                    Integer vulnerabilityCode11 = response.getVulnerabilityCode();
                                                    if (vulnerabilityCode11 == null || vulnerabilityCode11.intValue() != 1033 || Z9.ANa7XE.pv6OM().isEmpty()) {
                                                        Integer vulnerabilityCode12 = response.getVulnerabilityCode();
                                                        if (vulnerabilityCode12 == null || vulnerabilityCode12.intValue() != 1076 || Z9.ANa7XE.pv6OM().isEmpty()) {
                                                            Integer vulnerabilityCode13 = response.getVulnerabilityCode();
                                                            if (vulnerabilityCode13 == null || vulnerabilityCode13.intValue() != 1031 || Z9.ANa7XE.nCkWf().isEmpty()) {
                                                                Integer vulnerabilityCode14 = response.getVulnerabilityCode();
                                                                if (vulnerabilityCode14 == null || vulnerabilityCode14.intValue() != 1074 || Z9.ANa7XE.nCkWf().isEmpty()) {
                                                                    Integer vulnerabilityCode15 = response.getVulnerabilityCode();
                                                                    if (vulnerabilityCode15 == null || vulnerabilityCode15.intValue() != 1037 || Z9.ANa7XE.aB0u11().isEmpty()) {
                                                                        Integer vulnerabilityCode16 = response.getVulnerabilityCode();
                                                                        if (vulnerabilityCode16 == null || vulnerabilityCode16.intValue() != 1077 || Z9.ANa7XE.aB0u11().isEmpty()) {
                                                                            Integer vulnerabilityCode17 = response.getVulnerabilityCode();
                                                                            if (vulnerabilityCode17 == null || vulnerabilityCode17.intValue() != 1038 || Z9.ANa7XE.zPJpxWz.isEmpty()) {
                                                                                Integer vulnerabilityCode18 = response.getVulnerabilityCode();
                                                                                if (vulnerabilityCode18 == null || vulnerabilityCode18.intValue() != 1061 || Z9.ANa7XE.e13FQ6().isEmpty()) {
                                                                                    Integer vulnerabilityCode19 = response.getVulnerabilityCode();
                                                                                    if (vulnerabilityCode19 == null || vulnerabilityCode19.intValue() != 1040 || Z9.ANa7XE.uTIfLNK0.isEmpty()) {
                                                                                        Integer vulnerabilityCode20 = response.getVulnerabilityCode();
                                                                                        if (vulnerabilityCode20 == null || vulnerabilityCode20.intValue() != 1039 || Z9.ANa7XE.uYRSwDm.isEmpty()) {
                                                                                            Integer vulnerabilityCode21 = response.getVulnerabilityCode();
                                                                                            if (vulnerabilityCode21 == null || vulnerabilityCode21.intValue() != 1041 || Z9.ANa7XE.yxejkub.isEmpty()) {
                                                                                                Integer vulnerabilityCode22 = response.getVulnerabilityCode();
                                                                                                if (vulnerabilityCode22 == null || vulnerabilityCode22.intValue() != 1103 || Z9.ANa7XE.q1ORKN.isEmpty()) {
                                                                                                    CardView cardView5 = mTWLV;
                                                                                                    if (cardView5 == null) {
                                                                                                        Intrinsics.throwUninitializedPropertyAccessException("cvBlackListedApps");
                                                                                                        cardView5 = null;
                                                                                                    }
                                                                                                    cardView5.setVisibility(8);
                                                                                                } else {
                                                                                                    CardView cardView6 = mTWLV;
                                                                                                    if (cardView6 == null) {
                                                                                                        Intrinsics.throwUninitializedPropertyAccessException("cvBlackListedApps");
                                                                                                        cardView6 = null;
                                                                                                    }
                                                                                                    cardView6.setVisibility(0);
                                                                                                    RecyclerView recyclerView = wtGiK9b;
                                                                                                    Intrinsics.checkNotNull(recyclerView);
                                                                                                    yiLiUsMh(response, recyclerView);
                                                                                                }
                                                                                            } else {
                                                                                                CardView cardView7 = mTWLV;
                                                                                                if (cardView7 == null) {
                                                                                                    Intrinsics.throwUninitializedPropertyAccessException("cvBlackListedApps");
                                                                                                    cardView7 = null;
                                                                                                }
                                                                                                cardView7.setVisibility(0);
                                                                                                RecyclerView recyclerView2 = wtGiK9b;
                                                                                                Intrinsics.checkNotNull(recyclerView2);
                                                                                                aXYSYCVY(response, recyclerView2);
                                                                                            }
                                                                                        } else {
                                                                                            CardView cardView8 = mTWLV;
                                                                                            if (cardView8 == null) {
                                                                                                Intrinsics.throwUninitializedPropertyAccessException("cvBlackListedApps");
                                                                                                cardView8 = null;
                                                                                            }
                                                                                            cardView8.setVisibility(0);
                                                                                            RecyclerView recyclerView3 = wtGiK9b;
                                                                                            Intrinsics.checkNotNull(recyclerView3);
                                                                                            baBvqf(response, recyclerView3);
                                                                                        }
                                                                                    } else {
                                                                                        CardView cardView9 = mTWLV;
                                                                                        if (cardView9 == null) {
                                                                                            Intrinsics.throwUninitializedPropertyAccessException("cvBlackListedApps");
                                                                                            cardView9 = null;
                                                                                        }
                                                                                        cardView9.setVisibility(0);
                                                                                        RecyclerView recyclerView4 = wtGiK9b;
                                                                                        Intrinsics.checkNotNull(recyclerView4);
                                                                                        r5PETn(response, recyclerView4);
                                                                                    }
                                                                                } else {
                                                                                    CardView cardView10 = mTWLV;
                                                                                    if (cardView10 == null) {
                                                                                        Intrinsics.throwUninitializedPropertyAccessException("cvBlackListedApps");
                                                                                        cardView10 = null;
                                                                                    }
                                                                                    cardView10.setVisibility(0);
                                                                                    RecyclerView recyclerView5 = wtGiK9b;
                                                                                    Intrinsics.checkNotNull(recyclerView5);
                                                                                    gbFHS2(response, recyclerView5);
                                                                                }
                                                                            } else {
                                                                                CardView cardView11 = mTWLV;
                                                                                if (cardView11 == null) {
                                                                                    Intrinsics.throwUninitializedPropertyAccessException("cvBlackListedApps");
                                                                                    cardView11 = null;
                                                                                }
                                                                                cardView11.setVisibility(0);
                                                                                RecyclerView recyclerView6 = wtGiK9b;
                                                                                Intrinsics.checkNotNull(recyclerView6);
                                                                                m7KrVcu(response, recyclerView6);
                                                                            }
                                                                        } else {
                                                                            CardView cardView12 = mTWLV;
                                                                            if (cardView12 == null) {
                                                                                Intrinsics.throwUninitializedPropertyAccessException("cvBlackListedApps");
                                                                                cardView12 = null;
                                                                            }
                                                                            cardView12.setVisibility(0);
                                                                            RecyclerView recyclerView7 = wtGiK9b;
                                                                            Intrinsics.checkNotNull(recyclerView7);
                                                                            hOK23P5(response, recyclerView7);
                                                                        }
                                                                    } else {
                                                                        CardView cardView13 = mTWLV;
                                                                        if (cardView13 == null) {
                                                                            Intrinsics.throwUninitializedPropertyAccessException("cvBlackListedApps");
                                                                            cardView13 = null;
                                                                        }
                                                                        cardView13.setVisibility(0);
                                                                        RecyclerView recyclerView8 = wtGiK9b;
                                                                        Intrinsics.checkNotNull(recyclerView8);
                                                                        hOK23P5(response, recyclerView8);
                                                                    }
                                                                } else {
                                                                    CardView cardView14 = mTWLV;
                                                                    if (cardView14 == null) {
                                                                        Intrinsics.throwUninitializedPropertyAccessException("cvBlackListedApps");
                                                                        cardView14 = null;
                                                                    }
                                                                    cardView14.setVisibility(0);
                                                                    RecyclerView recyclerView9 = wtGiK9b;
                                                                    Intrinsics.checkNotNull(recyclerView9);
                                                                    fk0tr(response, recyclerView9);
                                                                }
                                                            } else {
                                                                CardView cardView15 = mTWLV;
                                                                if (cardView15 == null) {
                                                                    Intrinsics.throwUninitializedPropertyAccessException("cvBlackListedApps");
                                                                    cardView15 = null;
                                                                }
                                                                cardView15.setVisibility(0);
                                                                RecyclerView recyclerView10 = wtGiK9b;
                                                                Intrinsics.checkNotNull(recyclerView10);
                                                                fk0tr(response, recyclerView10);
                                                            }
                                                        } else {
                                                            CardView cardView16 = mTWLV;
                                                            if (cardView16 == null) {
                                                                Intrinsics.throwUninitializedPropertyAccessException("cvBlackListedApps");
                                                                cardView16 = null;
                                                            }
                                                            cardView16.setVisibility(0);
                                                            RecyclerView recyclerView11 = wtGiK9b;
                                                            Intrinsics.checkNotNull(recyclerView11);
                                                            ydGaB1bU(response, recyclerView11);
                                                        }
                                                    } else {
                                                        CardView cardView17 = mTWLV;
                                                        if (cardView17 == null) {
                                                            Intrinsics.throwUninitializedPropertyAccessException("cvBlackListedApps");
                                                            cardView17 = null;
                                                        }
                                                        cardView17.setVisibility(0);
                                                        RecyclerView recyclerView12 = wtGiK9b;
                                                        Intrinsics.checkNotNull(recyclerView12);
                                                        ydGaB1bU(response, recyclerView12);
                                                    }
                                                } else {
                                                    CardView cardView18 = mTWLV;
                                                    if (cardView18 == null) {
                                                        Intrinsics.throwUninitializedPropertyAccessException("cvBlackListedApps");
                                                        cardView18 = null;
                                                    }
                                                    cardView18.setVisibility(0);
                                                    RecyclerView recyclerView13 = wtGiK9b;
                                                    Intrinsics.checkNotNull(recyclerView13);
                                                    sVizei(response, recyclerView13);
                                                }
                                            } else {
                                                CardView cardView19 = mTWLV;
                                                if (cardView19 == null) {
                                                    Intrinsics.throwUninitializedPropertyAccessException("cvBlackListedApps");
                                                    cardView19 = null;
                                                }
                                                cardView19.setVisibility(0);
                                                RecyclerView recyclerView14 = wtGiK9b;
                                                Intrinsics.checkNotNull(recyclerView14);
                                                sVizei(response, recyclerView14);
                                            }
                                        } else {
                                            CardView cardView20 = mTWLV;
                                            if (cardView20 == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("cvBlackListedApps");
                                                cardView20 = null;
                                            }
                                            cardView20.setVisibility(0);
                                            RecyclerView recyclerView15 = wtGiK9b;
                                            Intrinsics.checkNotNull(recyclerView15);
                                            kOOHmYh(response, recyclerView15);
                                        }
                                    } else {
                                        CardView cardView21 = mTWLV;
                                        if (cardView21 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("cvBlackListedApps");
                                            cardView21 = null;
                                        }
                                        cardView21.setVisibility(0);
                                        RecyclerView recyclerView16 = wtGiK9b;
                                        Intrinsics.checkNotNull(recyclerView16);
                                        rCZ0V(response, recyclerView16);
                                    }
                                } else {
                                    CardView cardView22 = mTWLV;
                                    if (cardView22 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("cvBlackListedApps");
                                        cardView22 = null;
                                    }
                                    cardView22.setVisibility(0);
                                    RecyclerView recyclerView17 = wtGiK9b;
                                    Intrinsics.checkNotNull(recyclerView17);
                                    rCZ0V(response, recyclerView17);
                                }
                            } else {
                                CardView cardView23 = mTWLV;
                                if (cardView23 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("cvBlackListedApps");
                                    cardView23 = null;
                                }
                                cardView23.setVisibility(0);
                                RecyclerView recyclerView18 = wtGiK9b;
                                Intrinsics.checkNotNull(recyclerView18);
                                jAM6dcNA(response, recyclerView18);
                            }
                        } else {
                            CardView cardView24 = mTWLV;
                            if (cardView24 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("cvBlackListedApps");
                                cardView24 = null;
                            }
                            cardView24.setVisibility(0);
                            RecyclerView recyclerView19 = wtGiK9b;
                            Intrinsics.checkNotNull(recyclerView19);
                            nZaGFW(response, recyclerView19);
                        }
                    }
                } else {
                    cardView = mTWLV;
                    if (cardView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("cvBlackListedApps");
                        cardView = null;
                    }
                    cardView.setVisibility(0);
                    blockListApp = response.getBlockListApp();
                    if (blockListApp != null || blockListApp.length() == 0) {
                        response.setBlockListApp(Gq.MY3jR.osx7Pl0E);
                    }
                    htsFy(response, wtGiK9b);
                }
            } else {
                CardView cardView25 = mTWLV;
                if (cardView25 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cvBlackListedApps");
                    cardView25 = null;
                }
                cardView25.setVisibility(0);
                RecyclerView recyclerView20 = wtGiK9b;
                Intrinsics.checkNotNull(recyclerView20);
                asrpyB(response, recyclerView20);
            }
            Button button14 = sMxPLer;
            if (button14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnSkipIssue");
                button = null;
            } else {
                button = button14;
            }
            button.setOnClickListener(new View.OnClickListener() { // from class: V9.AXWzg4r
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CuakH3s9.hFmLjv(response, this, view);
                }
            });
        } catch (Exception e11) {
            LogUtil.error$default(LogUtil.INSTANCE, "RecyclerViewInteractor", e11.toString(), null, 4, null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x008d A[Catch: Exception -> 0x0059, TryCatch #0 {Exception -> 0x0059, blocks: (B:3:0x0002, B:5:0x004d, B:8:0x0054, B:11:0x005c, B:16:0x006d, B:22:0x007b, B:24:0x007f, B:25:0x0083, B:30:0x0096, B:32:0x009a, B:34:0x009f, B:19:0x0074, B:26:0x0089, B:28:0x008d, B:29:0x0091, B:14:0x0067), top: B:38:0x0002 }] */
    public final void eszJ2B0a(final Response response) {
        Button button;
        try {
            if (CollectionsKt.contains(CollectionsKt.arrayListOf(30, 25, 44, 41, 31, 24, 35, 5, 217, 11), response.getVulnerabilityCode())) {
                Button button2 = sVizei;
                Button button3 = null;
                if (button2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("b_go_set_btn");
                    button2 = null;
                }
                button2.setVisibility(0);
                Integer vulnerabilityCode = response.getVulnerabilityCode();
                if (vulnerabilityCode != null && vulnerabilityCode.intValue() == 5) {
                    button = sVizei;
                    if (button == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("b_go_set_btn");
                        button = null;
                    }
                    bsO5Vo(button, "ap_navigate_playstore_text");
                } else {
                    Integer vulnerabilityCode2 = response.getVulnerabilityCode();
                    if (vulnerabilityCode2 != null && vulnerabilityCode2.intValue() == 217) {
                        button = sVizei;
                        if (button == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("b_go_set_btn");
                            button = null;
                        }
                        bsO5Vo(button, "ap_navigate_playstore_text");
                    } else {
                        Button button4 = sVizei;
                        if (button4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("b_go_set_btn");
                            button4 = null;
                        }
                        bsO5Vo(button4, "ap_navigate_settings_text");
                    }
                }
                Button button5 = sVizei;
                if (button5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("b_go_set_btn");
                } else {
                    button3 = button5;
                }
                button3.setOnClickListener(new View.OnClickListener() { // from class: V9.ItX6BnZf
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        CuakH3s9.rjljd6i(this.njNibPNp, response, view);
                    }
                });
            }
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "RecyclerViewInteractor", e10.toString(), null, 4, null);
        }
    }

    public final void f4bPf(final Response response) {
        Intrinsics.checkNotNullParameter(response, "response");
        Activity currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity();
        if (currentActivity != null) {
            currentActivity.runOnUiThread(new Runnable() { // from class: V9.IMpOqqn
                @Override // java.lang.Runnable
                public final void run() {
                    CuakH3s9.oZ7qYn(this.njNibPNp, response);
                }
            });
        }
    }

    public final void gA0EO(Response response) {
        Intrinsics.checkNotNullParameter(response, "response");
        try {
            LogUtil logUtil = LogUtil.INSTANCE;
            response.getVulnerabilityCode();
            response.getVulnerabilityActionRequired();
            logUtil.getClass();
            oFBLnx7(response);
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "RecyclerViewInteractor", e10.toString(), null, 4, null);
        }
    }

    public final void gOqrBax(Response response) {
        Intrinsics.checkNotNullParameter(response, "response");
        try {
            Integer vulnerabilityCode = response.getVulnerabilityCode();
            Intrinsics.checkNotNull(vulnerabilityCode);
            vulnerabilityCode.getClass();
            ArrayList arrayList = eLbhX59K;
            if (arrayList.contains(vulnerabilityCode)) {
                arrayList.remove(vulnerabilityCode);
            }
            BottomSheetDialog bottomSheetDialog = osx7Pl0E;
            if (bottomSheetDialog != null) {
                bottomSheetDialog.dismiss();
            }
            if (N5ObrQe.gDixC.isEmpty()) {
                dhljW();
                return;
            }
            Activity currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity();
            Intrinsics.checkNotNull(currentActivity);
            currentActivity.runOnUiThread(new Runnable() { // from class: V9.UjGBKKw
                @Override // java.lang.Runnable
                public final void run() {
                    CuakH3s9.bJd1xA(this.njNibPNp);
                }
            });
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "RecyclerViewInteractor", e10.toString(), null, 4, null);
        }
    }

    public final void jQ1un5PA(Button button) {
        try {
            button.setBackgroundResource(pfHToxF("ap_disable_blockbtn_border"));
            button.setTextColor(zDWsfFRp("ap_gray"));
            button.setEnabled(false);
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "RecyclerViewInteractor", e10.toString(), null, 4, null);
        }
    }

    public final void mK94T(ArrayList arrayList) {
        ArrayList arrayList2;
        CollectionsKt.removeAll((List) arrayList, (Function1) new IJQvNt(this));
        LogUtil logUtil = LogUtil.INSTANCE;
        arrayList.size();
        logUtil.getClass();
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            arrayList3.add(((InstalledAppMetaData) obj).getPackageName());
        }
        Set set = CollectionsKt.toSet(arrayList3);
        xu.N1vNRFSd n1vNRFSd = iQPti;
        if (n1vNRFSd == null || (arrayList2 = n1vNRFSd.fdmP9GD) == null) {
            return;
        }
        CollectionsKt.removeAll((List) arrayList2, (Function1) new FjjWA4N(set));
    }

    public final void n84TFkA9(Button btn) {
        Intrinsics.checkNotNullParameter(btn, "btn");
        try {
            if (jNLC3lHE()) {
                NVYHbAY nVYHbAY = N5ObrQe.zhrt;
                int identifier = NVYHbAY.yDLVZ().getResources().getIdentifier("ap_btn_disable_gray_bg", "drawable", NVYHbAY.yDLVZ().getPackageName());
                if (identifier != 0) {
                    btn.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(NVYHbAY.yDLVZ(), identifier));
                    return;
                }
                return;
            }
            if (eLbhX59K()) {
                return;
            }
            NVYHbAY nVYHbAY2 = N5ObrQe.zhrt;
            int identifier2 = NVYHbAY.yDLVZ().getResources().getIdentifier("ap_btn_disable_gray_outline", "drawable", NVYHbAY.yDLVZ().getPackageName());
            if (identifier2 != 0) {
                btn.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(NVYHbAY.yDLVZ(), identifier2));
                btn.setTextColor(zDWsfFRp("ap_gray"));
            }
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "RecyclerViewInteractor", e10.toString(), null, 4, null);
        }
    }

    public final void oFBLnx7(Response response) {
        BottomSheetDialog bottomSheetDialog;
        BottomSheetDialog bottomSheetDialog2;
        try {
            String vulnerabilityActionRequired = response.getVulnerabilityActionRequired();
            NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
            if (!Intrinsics.areEqual(vulnerabilityActionRequired, nativeInteractor.str37())) {
                if (Intrinsics.areEqual(vulnerabilityActionRequired, nativeInteractor.str400())) {
                    Integer vulnerabilityCode = response.getVulnerabilityCode();
                    Intrinsics.checkNotNull(vulnerabilityCode);
                    osx7Pl0E(vulnerabilityCode.intValue());
                    LogUtil logUtil = LogUtil.INSTANCE;
                    response.getVulnerabilityCode();
                    response.getVulnerabilityTitle();
                    response.getVulnerabilityActionRequired();
                    logUtil.getClass();
                    String strStr46 = nativeInteractor.str46();
                    String redirecturl = response.getRedirecturl();
                    Intrinsics.checkNotNull(redirecturl);
                    if (StringsKt.contains$default((CharSequence) redirecturl, (CharSequence) strStr46, false, 2, (Object) null)) {
                        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new CpUzy(response, null), 2, null);
                        return;
                    }
                    return;
                }
                if (Intrinsics.areEqual(vulnerabilityActionRequired, nativeInteractor.str308())) {
                    if (zgyCN88q == null) {
                        zgyCN88q = response;
                        ax4dV(response);
                        return;
                    }
                    return;
                }
                if (Intrinsics.areEqual(vulnerabilityActionRequired, nativeInteractor.str36())) {
                    tV9jQB5(response);
                    return;
                } else {
                    if (Intrinsics.areEqual(vulnerabilityActionRequired, nativeInteractor.str38())) {
                        LogUtil logUtil2 = LogUtil.INSTANCE;
                        response.getVulnerabilityCode();
                        response.getVulnerabilityActionRequired();
                        logUtil2.getClass();
                        return;
                    }
                    return;
                }
            }
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            Integer vulnerabilityCode2 = response.getVulnerabilityCode();
            Intrinsics.checkNotNull(vulnerabilityCode2);
            vulnerabilityCode2.getClass();
            ArrayList arrayList = N5ObrQe.weTnm;
            if (!arrayList.contains(vulnerabilityCode2)) {
                arrayList.add(vulnerabilityCode2);
            }
            boolean z10 = N5ObrQe.esfD;
            if (!z10 && zgyCN88q == null) {
                f4bPf(response);
                return;
            }
            if (z10) {
                BottomSheetDialog bottomSheetDialog3 = ivfTYNl;
                if (bottomSheetDialog3 != null) {
                    Intrinsics.checkNotNull(bottomSheetDialog3);
                    if (bottomSheetDialog3.isShowing()) {
                        uYRSwDm(response);
                        return;
                    }
                }
                BottomSheetDialog bottomSheetDialog4 = ivfTYNl;
                if (bottomSheetDialog4 != null) {
                    Intrinsics.checkNotNull(bottomSheetDialog4);
                    if (!bottomSheetDialog4.isShowing() && (bottomSheetDialog2 = osx7Pl0E) != null) {
                        Intrinsics.checkNotNull(bottomSheetDialog2);
                        if (!bottomSheetDialog2.isShowing()) {
                            Activity currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                            if (currentActivity != null) {
                                currentActivity.runOnUiThread(new Runnable() { // from class: V9.Q5YIo
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        CuakH3s9.nyeBEo();
                                    }
                                });
                            }
                            uYRSwDm(response);
                            return;
                        }
                    }
                }
                if (ivfTYNl == null && (bottomSheetDialog = osx7Pl0E) != null) {
                    Intrinsics.checkNotNull(bottomSheetDialog);
                    if (!bottomSheetDialog.isShowing()) {
                        f4bPf(response);
                        return;
                    }
                }
                ArrayList arrayList2 = pGHyP;
                if (CollectionsKt.contains(arrayList2, response.getVulnerabilityCode())) {
                    return;
                }
                Integer vulnerabilityCode3 = response.getVulnerabilityCode();
                Intrinsics.checkNotNull(vulnerabilityCode3);
                arrayList2.add(vulnerabilityCode3);
            }
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "RecyclerViewInteractor", e10.toString(), null, 4, null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x009b A[Catch: Exception -> 0x008f, TryCatch #0 {Exception -> 0x008f, blocks: (B:3:0x0004, B:6:0x005d, B:9:0x006b, B:14:0x0078, B:20:0x0086, B:22:0x008a, B:25:0x0093, B:30:0x00a2, B:32:0x00a6, B:33:0x00aa, B:35:0x00b1, B:36:0x00b7, B:38:0x00c3, B:39:0x00c7, B:41:0x00ce, B:43:0x00d3, B:17:0x007f, B:26:0x0097, B:28:0x009b, B:29:0x009f, B:12:0x0072, B:45:0x00dc, B:47:0x00e0, B:48:0x00e4, B:50:0x00eb, B:52:0x00f0, B:54:0x00f4, B:57:0x0105, B:62:0x0112, B:68:0x0120, B:70:0x0124, B:71:0x0128, B:76:0x0137, B:78:0x013b, B:79:0x013f, B:81:0x0146, B:82:0x014a, B:85:0x0157, B:87:0x015b, B:88:0x015f, B:90:0x0166, B:91:0x016a, B:93:0x0171, B:94:0x0175, B:96:0x017c, B:97:0x0180, B:99:0x0187, B:100:0x018b, B:102:0x0192, B:103:0x0196, B:105:0x019c, B:107:0x01a0, B:108:0x01a4, B:110:0x01ab, B:111:0x01af, B:113:0x01ce, B:114:0x01d2, B:116:0x01d9, B:117:0x01dd, B:118:0x01e7, B:120:0x01eb, B:121:0x01ef, B:144:0x024d, B:146:0x0251, B:148:0x0256, B:122:0x01f8, B:124:0x01fc, B:125:0x0200, B:127:0x0207, B:128:0x020b, B:130:0x0212, B:131:0x0216, B:133:0x021d, B:134:0x0221, B:136:0x0228, B:137:0x022c, B:139:0x0233, B:140:0x0237, B:142:0x0241, B:143:0x0245, B:65:0x0119, B:72:0x012c, B:74:0x0130, B:75:0x0134, B:60:0x010c, B:150:0x025f, B:152:0x0263, B:153:0x0267, B:155:0x026e, B:156:0x0272, B:158:0x0279, B:159:0x027d, B:161:0x0286, B:163:0x028a, B:164:0x028e, B:169:0x029d, B:171:0x02a1, B:173:0x02a6, B:165:0x0292, B:167:0x0296, B:168:0x029a), top: B:177:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0130 A[Catch: Exception -> 0x008f, TryCatch #0 {Exception -> 0x008f, blocks: (B:3:0x0004, B:6:0x005d, B:9:0x006b, B:14:0x0078, B:20:0x0086, B:22:0x008a, B:25:0x0093, B:30:0x00a2, B:32:0x00a6, B:33:0x00aa, B:35:0x00b1, B:36:0x00b7, B:38:0x00c3, B:39:0x00c7, B:41:0x00ce, B:43:0x00d3, B:17:0x007f, B:26:0x0097, B:28:0x009b, B:29:0x009f, B:12:0x0072, B:45:0x00dc, B:47:0x00e0, B:48:0x00e4, B:50:0x00eb, B:52:0x00f0, B:54:0x00f4, B:57:0x0105, B:62:0x0112, B:68:0x0120, B:70:0x0124, B:71:0x0128, B:76:0x0137, B:78:0x013b, B:79:0x013f, B:81:0x0146, B:82:0x014a, B:85:0x0157, B:87:0x015b, B:88:0x015f, B:90:0x0166, B:91:0x016a, B:93:0x0171, B:94:0x0175, B:96:0x017c, B:97:0x0180, B:99:0x0187, B:100:0x018b, B:102:0x0192, B:103:0x0196, B:105:0x019c, B:107:0x01a0, B:108:0x01a4, B:110:0x01ab, B:111:0x01af, B:113:0x01ce, B:114:0x01d2, B:116:0x01d9, B:117:0x01dd, B:118:0x01e7, B:120:0x01eb, B:121:0x01ef, B:144:0x024d, B:146:0x0251, B:148:0x0256, B:122:0x01f8, B:124:0x01fc, B:125:0x0200, B:127:0x0207, B:128:0x020b, B:130:0x0212, B:131:0x0216, B:133:0x021d, B:134:0x0221, B:136:0x0228, B:137:0x022c, B:139:0x0233, B:140:0x0237, B:142:0x0241, B:143:0x0245, B:65:0x0119, B:72:0x012c, B:74:0x0130, B:75:0x0134, B:60:0x010c, B:150:0x025f, B:152:0x0263, B:153:0x0267, B:155:0x026e, B:156:0x0272, B:158:0x0279, B:159:0x027d, B:161:0x0286, B:163:0x028a, B:164:0x028e, B:169:0x029d, B:171:0x02a1, B:173:0x02a6, B:165:0x0292, B:167:0x0296, B:168:0x029a), top: B:177:0x0004 }] */
    public final void oG3PNj(final Response response) {
        Button button;
        Button button2;
        try {
            ArrayList arrayListArrayListOf = CollectionsKt.arrayListOf(30, 25, 44, 41, 31, 24, 35, 5, 217, 11);
            Button button3 = null;
            if (Intrinsics.areEqual(response.getVulnerabilityActionRequired(), NativeInteractor.INSTANCE.str36())) {
                if (!CollectionsKt.contains(arrayListArrayListOf, response.getVulnerabilityCode())) {
                    Button button4 = sVizei;
                    if (button4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("b_go_set_btn");
                        button4 = null;
                    }
                    button4.setVisibility(8);
                    Button button5 = ydGaB1bU;
                    if (button5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("b_blk_btn");
                    } else {
                        button3 = button5;
                    }
                    button3.setVisibility(0);
                    return;
                }
                Integer vulnerabilityCode = response.getVulnerabilityCode();
                if (vulnerabilityCode != null && vulnerabilityCode.intValue() == 5) {
                    button2 = sVizei;
                    if (button2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("b_go_set_btn");
                        button2 = null;
                    }
                    bsO5Vo(button2, "ap_navigate_playstore_text");
                } else {
                    Integer vulnerabilityCode2 = response.getVulnerabilityCode();
                    if (vulnerabilityCode2 != null && vulnerabilityCode2.intValue() == 217) {
                        button2 = sVizei;
                        if (button2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("b_go_set_btn");
                            button2 = null;
                        }
                        bsO5Vo(button2, "ap_navigate_playstore_text");
                    } else {
                        Button button6 = sVizei;
                        if (button6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("b_go_set_btn");
                            button6 = null;
                        }
                        bsO5Vo(button6, "ap_navigate_settings_text");
                    }
                }
                Button button7 = ydGaB1bU;
                if (button7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("b_blk_btn");
                    button7 = null;
                }
                button7.setVisibility(8);
                CheckBox checkBox = sgXstV;
                if (checkBox == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("b_check_box");
                    checkBox = null;
                }
                checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: V9.QLaNltKD
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                        CuakH3s9.q1ORKN(this.njNibPNp, compoundButton, z10);
                    }
                });
                Button button8 = sVizei;
                if (button8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("b_go_set_btn");
                    button8 = null;
                }
                button8.setVisibility(0);
                Button button9 = sVizei;
                if (button9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("b_go_set_btn");
                } else {
                    button3 = button9;
                }
                button3.setOnClickListener(new View.OnClickListener() { // from class: V9.YcaGN
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        CuakH3s9.rD35B(this.njNibPNp, response, view);
                    }
                });
                return;
            }
            if (!CollectionsKt.contains(arrayListArrayListOf, response.getVulnerabilityCode())) {
                Button button10 = sMxPLer;
                if (button10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnSkipIssue");
                    button10 = null;
                }
                button10.setVisibility(0);
                Button button11 = sMxPLer;
                if (button11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnSkipIssue");
                    button11 = null;
                }
                button11.setEnabled(true);
                Button button12 = bsO5Vo;
                if (button12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnFixIssue");
                    button12 = null;
                }
                button12.setVisibility(8);
                if (eLbhX59K()) {
                    Button button13 = c1pvtY;
                    if (button13 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("btn_Close");
                        button13 = null;
                    }
                    button13.setVisibility(8);
                } else {
                    Button button14 = c1pvtY;
                    if (button14 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("btn_Close");
                        button14 = null;
                    }
                    button14.setVisibility(0);
                }
                Button button15 = c1pvtY;
                if (button15 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btn_Close");
                } else {
                    button3 = button15;
                }
                button3.setOnClickListener(new View.OnClickListener() { // from class: V9.Kuh1mAB7
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        CuakH3s9.d3penA(this.njNibPNp, response, view);
                    }
                });
                return;
            }
            Integer vulnerabilityCode3 = response.getVulnerabilityCode();
            if (vulnerabilityCode3 != null && vulnerabilityCode3.intValue() == 5) {
                button = bsO5Vo;
                if (button == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnFixIssue");
                    button = null;
                }
                bsO5Vo(button, "ap_navigate_playstore_text");
            } else {
                Integer vulnerabilityCode4 = response.getVulnerabilityCode();
                if (vulnerabilityCode4 != null && vulnerabilityCode4.intValue() == 217) {
                    button = bsO5Vo;
                    if (button == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("btnFixIssue");
                        button = null;
                    }
                    bsO5Vo(button, "ap_navigate_playstore_text");
                } else {
                    Button button16 = bsO5Vo;
                    if (button16 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("btnFixIssue");
                        button16 = null;
                    }
                    bsO5Vo(button16, "ap_navigate_settings_text");
                }
            }
            Button button17 = sMxPLer;
            if (button17 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnSkipIssue");
                button17 = null;
            }
            button17.setVisibility(8);
            Button button18 = sMxPLer;
            if (button18 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnSkipIssue");
                button18 = null;
            }
            button18.setEnabled(false);
            if (eLbhX59K()) {
                Button button19 = bsO5Vo;
                if (button19 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnFixIssue");
                    button19 = null;
                }
                button19.setVisibility(0);
                Button button20 = c1pvtY;
                if (button20 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btn_Close");
                    button20 = null;
                }
                button20.setVisibility(8);
                CardView cardView = fk0tr;
                if (cardView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cl_hint");
                    cardView = null;
                }
                cardView.setVisibility(0);
                CheckBox checkBox2 = n84TFkA9;
                if (checkBox2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cb_ignoreIssueView");
                    checkBox2 = null;
                }
                checkBox2.setVisibility(8);
                CheckBox checkBox3 = n84TFkA9;
                if (checkBox3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cb_ignoreIssueView");
                    checkBox3 = null;
                }
                checkBox3.setChecked(true);
                CheckBox checkBox4 = n84TFkA9;
                if (checkBox4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cb_ignoreIssueView");
                    checkBox4 = null;
                }
                if (checkBox4.isChecked()) {
                    Button button21 = sMxPLer;
                    if (button21 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("btnSkipIssue");
                        button21 = null;
                    }
                    button21.setVisibility(0);
                    Button button22 = sMxPLer;
                    if (button22 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("btnSkipIssue");
                        button22 = null;
                    }
                    button22.setEnabled(true);
                    zlPyDfl();
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setShape(0);
                    gradientDrawable.setCornerRadius(12.0f);
                    gradientDrawable.setStroke(2, zDWsfFRp("ap_blue"));
                    Button button23 = sMxPLer;
                    if (button23 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("btnSkipIssue");
                        button23 = null;
                    }
                    button23.setBackground(gradientDrawable);
                    Button button24 = sMxPLer;
                    if (button24 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("btnSkipIssue");
                        button24 = null;
                    }
                    button24.setTextColor(zDWsfFRp("ap_blue"));
                    zlPyDfl();
                }
                CheckBox checkBox5 = n84TFkA9;
                if (checkBox5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cb_ignoreIssueView");
                    checkBox5 = null;
                }
                checkBox5.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: V9.CWlPQz9u
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                        CuakH3s9.rJCQt16(response, this, compoundButton, z10);
                    }
                });
            } else {
                CheckBox checkBox6 = n84TFkA9;
                if (checkBox6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cb_ignoreIssueView");
                    checkBox6 = null;
                }
                checkBox6.setChecked(false);
                Button button25 = bsO5Vo;
                if (button25 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnFixIssue");
                    button25 = null;
                }
                button25.setVisibility(0);
                Button button26 = c1pvtY;
                if (button26 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btn_Close");
                    button26 = null;
                }
                button26.setVisibility(8);
                CardView cardView2 = fk0tr;
                if (cardView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cl_hint");
                    cardView2 = null;
                }
                cardView2.setVisibility(0);
                Button button27 = sMxPLer;
                if (button27 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnSkipIssue");
                    button27 = null;
                }
                button27.setVisibility(0);
                Button button28 = sMxPLer;
                if (button28 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnSkipIssue");
                    button28 = null;
                }
                button28.setEnabled(true);
                zlPyDfl();
                CheckBox checkBox7 = n84TFkA9;
                if (checkBox7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cb_ignoreIssueView");
                    checkBox7 = null;
                }
                checkBox7.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: V9.BgOcqi
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                        CuakH3s9.h50zL1N(this.njNibPNp, compoundButton, z10);
                    }
                });
            }
            Button button29 = bsO5Vo;
            if (button29 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnFixIssue");
            } else {
                button3 = button29;
            }
            button3.setOnClickListener(new View.OnClickListener() { // from class: V9.FsJiNjAN
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CuakH3s9.sgCXktTD(this.njNibPNp, response, view);
                }
            });
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "RecyclerViewInteractor", e10.toString(), null, 4, null);
        }
    }

    public final void pXVfQS(Response response) {
        ComponentName componentNameResolveActivity;
        Intrinsics.checkNotNullParameter(response, "response");
        try {
            Integer vulnerabilityCode = response.getVulnerabilityCode();
            int iIntValue = vulnerabilityCode != null ? vulnerabilityCode.intValue() : -1;
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            Intent intentEszJ2B0a = tf9n8a5.ZKBAd.eszJ2B0a(iIntValue, NVYHbAY.yDLVZ());
            CheckBox checkBox = null;
            if (intentEszJ2B0a != null) {
                Activity currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                Intrinsics.checkNotNull(currentActivity);
                componentNameResolveActivity = intentEszJ2B0a.resolveActivity(currentActivity.getPackageManager());
            } else {
                componentNameResolveActivity = null;
            }
            if (intentEszJ2B0a != null && componentNameResolveActivity != null) {
                Activity currentActivity2 = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                Intrinsics.checkNotNull(currentActivity2);
                currentActivity2.startActivity(intentEszJ2B0a);
                return;
            }
            LogUtil.INSTANCE.getClass();
            Button button = bsO5Vo;
            if (button == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnFixIssue");
                button = null;
            }
            button.setVisibility(8);
            CheckBox checkBox2 = n84TFkA9;
            if (checkBox2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cb_ignoreIssueView");
            } else {
                checkBox = checkBox2;
            }
            checkBox.setVisibility(8);
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "RecyclerViewInteractor", e10.toString(), null, 4, null);
        }
    }

    public final void pv6OM(Response response) {
        Intrinsics.checkNotNullParameter(response, "response");
        try {
            wtGiK9b(response);
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "RecyclerViewInteractor", e10.toString(), null, 4, null);
        }
    }

    public final void qCP0O() {
        try {
            LogUtil logUtil = LogUtil.INSTANCE;
            Response response = zgyCN88q;
            ArrayList arrayList = N5ObrQe.gDixC;
            Objects.toString(response);
            Objects.toString(arrayList);
            logUtil.getClass();
            Response response2 = zgyCN88q;
            if (response2 != null) {
                Intrinsics.checkNotNull(response2);
                ax4dV(response2);
                return;
            }
            if (arrayList.isEmpty()) {
                dhljW();
                return;
            }
            if (!arrayList.contains(Integer.valueOf(p497q7.SFMiYa.REQUEST_CODE_PROMO_ADD_MONEY))) {
                Ic4QO ic4QO = N5ObrQe.b21f;
                Intrinsics.checkNotNull(ic4QO);
                int iIntValue = ((Number) CollectionsKt.first((List) arrayList)).intValue();
                ic4QO.getClass();
                pv6OM(Ic4QO.eszJ2B0a(iIntValue));
                return;
            }
            p104db.ItX6BnZf itX6BnZf = p104db.ItX6BnZf.zDWsfFRp;
            Intrinsics.checkNotNull(itX6BnZf);
            Ic4QO ic4QO2 = N5ObrQe.b21f;
            Intrinsics.checkNotNull(ic4QO2);
            ic4QO2.getClass();
            Rule ruleGA0EO = Ic4QO.gA0EO(p497q7.SFMiYa.REQUEST_CODE_PROMO_ADD_MONEY);
            Intrinsics.checkNotNull(ruleGA0EO);
            itX6BnZf.rjljd6i(ruleGA0EO, "SecondScreen");
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "RecyclerViewInteractor", e10.toString(), null, 4, null);
        }
    }

    public final void tV9jQB5(Response response) {
        BottomSheetDialog bottomSheetDialog;
        try {
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            Integer vulnerabilityCode = response.getVulnerabilityCode();
            Intrinsics.checkNotNull(vulnerabilityCode);
            vulnerabilityCode.getClass();
            ArrayList arrayList = N5ObrQe.gDixC;
            if (!arrayList.contains(vulnerabilityCode)) {
                arrayList.add(vulnerabilityCode);
            }
            if (!N5ObrQe.esfD && zgyCN88q == null) {
                N5ObrQe.esfD = true;
                pv6OM(response);
                return;
            }
            Integer vulnerabilityCode2 = response.getVulnerabilityCode();
            if (vulnerabilityCode2 != null && vulnerabilityCode2.intValue() == 215) {
                BottomSheetDialog bottomSheetDialog2 = osx7Pl0E;
                if (bottomSheetDialog2 != null) {
                    Intrinsics.checkNotNull(bottomSheetDialog2);
                    if (bottomSheetDialog2.isShowing()) {
                        BottomSheetDialog bottomSheetDialog3 = osx7Pl0E;
                        Intrinsics.checkNotNull(bottomSheetDialog3);
                        bottomSheetDialog3.dismiss();
                        Integer vulnerabilityCode3 = response.getVulnerabilityCode();
                        Intrinsics.checkNotNull(vulnerabilityCode3);
                        vulnerabilityCode3.getClass();
                        ArrayList arrayList2 = eLbhX59K;
                        if (arrayList2.contains(vulnerabilityCode3)) {
                            arrayList2.remove(vulnerabilityCode3);
                        }
                        pv6OM(response);
                        return;
                    }
                    return;
                }
                return;
            }
            if (!CollectionsKt.contains(arrayList, response.getVulnerabilityCode()) || (bottomSheetDialog = osx7Pl0E) == null) {
                return;
            }
            Intrinsics.checkNotNull(bottomSheetDialog);
            if (bottomSheetDialog.isShowing()) {
                return;
            }
            pv6OM(response);
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "RecyclerViewInteractor", e10.toString(), null, 4, null);
        }
    }

    public final void uYRSwDm(Response response) {
        Intrinsics.checkNotNullParameter(response, "response");
        try {
            ArrayList arrayList = qLLw0g;
            if (CollectionsKt.contains(arrayList, response.getVulnerabilityCode())) {
                return;
            }
            zPJpxWz.add(response);
            Integer vulnerabilityCode = response.getVulnerabilityCode();
            Intrinsics.checkNotNull(vulnerabilityCode);
            arrayList.add(vulnerabilityCode);
            if (q1ORKN != null) {
                ivfTYNl();
                HicDZW hicDZW = q1ORKN;
                Intrinsics.checkNotNull(hicDZW);
                hicDZW.notifyDataSetChanged();
                akPTh9t(response);
            }
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "RecyclerViewInteractor", e10.toString(), null, 4, null);
        }
    }

    public final void wtGiK9b(final Response response) {
        Activity currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity();
        if (currentActivity != null) {
            currentActivity.runOnUiThread(new Runnable() { // from class: V9.VI3TfJlk
                @Override // java.lang.Runnable
                public final void run() {
                    CuakH3s9.aB0u11(this.njNibPNp, response);
                }
            });
        }
    }

    public final void yiLiUsMh(final Response response, final RecyclerView recyclerView) {
        try {
            LogUtil.INSTANCE.getClass();
            Activity currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity();
            if (currentActivity != null) {
                currentActivity.runOnUiThread(new Runnable() { // from class: V9.QChIE25g
                    @Override // java.lang.Runnable
                    public final void run() {
                        CuakH3s9.zPJpxWz(this.njNibPNp, response, recyclerView);
                    }
                });
            }
        } catch (Exception e10) {
            LogUtil logUtil = LogUtil.INSTANCE;
            LogUtil.error$default(logUtil, "RecyclerViewInteractor", e10.toString(), null, 4, null);
            e10.getMessage();
            logUtil.getClass();
        }
    }

    public final int zDWsfFRp(String str) {
        NVYHbAY nVYHbAY = N5ObrQe.zhrt;
        int identifier = NVYHbAY.yDLVZ().getResources().getIdentifier(str, "color", NVYHbAY.yDLVZ().getPackageName());
        if (identifier != 0) {
            LogUtil.INSTANCE.getClass();
            return fc6oya3h.RFQ3AA8.eLbhX59K(NVYHbAY.yDLVZ(), identifier);
        }
        LogUtil.INSTANCE.getClass();
        Integer num = (Integer) this.aXYSYCVY.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    public static void oyaOvpOs(View view, String str) {
        try {
            TextView textView = (TextView) view.findViewById(pfHToxF("ap_tv_new_text_view"));
            if (N5ObrQe.geak == null) {
                textView.setVisibility(4);
                return;
            }
            TextView textView2 = (TextView) view.findViewById(pfHToxF(str));
            textView.setVisibility(0);
            textView2.getViewTreeObserver().addOnGlobalLayoutListener(new AAnYcst(textView2, textView, view));
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, fhlIYZ.hKaeUaUcNpq, e10.toString(), null, 4, null);
        }
    }

    public final void pGHyP() {
        try {
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            Button button = null;
            View viewInflate = LayoutInflater.from(AppProtecttInteractor.INSTANCE.getCurrentActivity()).inflate(NVYHbAY.yDLVZ().getResources().getIdentifier("ap_layout_new_bottom_sheet", "layout", NVYHbAY.yDLVZ().getPackageName()), (ViewGroup) null);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            Intrinsics.checkNotNullParameter(viewInflate, "<set-?>");
            this.eszJ2B0a = viewInflate;
            yxejkub = (ViewFlipper) ceTXybVl().findViewById(pfHToxF("ap_flipper"));
            uYRSwDm = (ConstraintLayout) ceTXybVl().findViewById(pfHToxF("ap_cl_issues_list"));
            View viewFindViewById = ceTXybVl().findViewById(pfHToxF("ap_cl_fix_issue"));
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            CardView cardView = (CardView) viewFindViewById;
            Intrinsics.checkNotNullParameter(cardView, "<set-?>");
            uTIfLNK0 = cardView;
            View viewFindViewById2 = ceTXybVl().findViewById(pfHToxF("ap_cv_black_listed_apps"));
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            mTWLV = (CardView) viewFindViewById2;
            View viewFindViewById3 = ceTXybVl().findViewById(pfHToxF("ap_tv_issues_found_count"));
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            rtsRj = (TextView) viewFindViewById3;
            View viewFindViewById4 = ceTXybVl().findViewById(pfHToxF("ap_ll_iv_back_button"));
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            oyaOvpOs = (ImageView) viewFindViewById4;
            View viewFindViewById5 = ceTXybVl().findViewById(pfHToxF("ap_cb_accept_risk"));
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            n84TFkA9 = (CheckBox) viewFindViewById5;
            View viewFindViewById6 = ceTXybVl().findViewById(pfHToxF("ap_cb_skip_all"));
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
            rJCQt16 = (CheckBox) viewFindViewById6;
            View viewFindViewById7 = ceTXybVl().findViewById(pfHToxF("ap_btn_skip_all"));
            Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
            jAM6dcNA = (Button) viewFindViewById7;
            View viewFindViewById8 = ceTXybVl().findViewById(pfHToxF(SMGb.ePhaxQQVhmXBM));
            Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
            bsO5Vo = (Button) viewFindViewById8;
            View viewFindViewById9 = ceTXybVl().findViewById(pfHToxF("ap_btn_skip_issue"));
            Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
            sMxPLer = (Button) viewFindViewById9;
            View viewFindViewById10 = ceTXybVl().findViewById(pfHToxF("ap_close_app"));
            Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
            c1pvtY = (Button) viewFindViewById10;
            View viewFindViewById11 = ceTXybVl().findViewById(pfHToxF("ap_tv_threat_title"));
            Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
            jdF33N = (TextView) viewFindViewById11;
            View viewFindViewById12 = ceTXybVl().findViewById(pfHToxF("ap_cv_navigation_description"));
            Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
            gA0EO = (CardView) viewFindViewById12;
            View viewFindViewById13 = ceTXybVl().findViewById(pfHToxF("ap_cv_hint"));
            Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
            fk0tr = (CardView) viewFindViewById13;
            View viewFindViewById14 = ceTXybVl().findViewById(pfHToxF("ap_tv_description_navigation_title"));
            Intrinsics.checkNotNullExpressionValue(viewFindViewById14, "findViewById(...)");
            egsKh = (TextView) viewFindViewById14;
            wtGiK9b = (RecyclerView) ceTXybVl().findViewById(pfHToxF("ap_rv_black_listed_apps"));
            View viewFindViewById15 = ceTXybVl().findViewById(pfHToxF("ap_tv_recommendation_text"));
            Intrinsics.checkNotNullExpressionValue(viewFindViewById15, "findViewById(...)");
            ceTXybVl = (TextView) viewFindViewById15;
            Button button2 = jAM6dcNA;
            if (button2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnSkipAll");
                button2 = null;
            }
            Wg91SLQ.eLbhX59K(button2, R.dimen.ap_btn_skip_all_text_size, R.dimen.ap_btn_skip_all_height, R.dimen.ap_btn_skip_all_width);
            Button button3 = bsO5Vo;
            if (button3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnFixIssue");
                button3 = null;
            }
            Wg91SLQ.eLbhX59K(button3, R.dimen.ap_btn_fix_issue_text_size, R.dimen.ap_btn_fix_issue_height, 0);
            Button button4 = sMxPLer;
            if (button4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnSkipIssue");
                button4 = null;
            }
            Wg91SLQ.eLbhX59K(button4, R.dimen.ap_btn_skip_issue_text_size, R.dimen.ap_btn_skip_issue_height, 0);
            Button button5 = c1pvtY;
            if (button5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btn_Close");
            } else {
                button = button5;
            }
            Wg91SLQ.eLbhX59K(button, R.dimen.ap_close_app_text_size, R.dimen.ap_close_app_height, 0);
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "RecyclerViewInteractor", e10.toString(), null, 4, null);
        }
    }
}
