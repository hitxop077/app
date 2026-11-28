package net.one97.storefront.databinding;

import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.paytm.common.views.ShimmerFrameLayout;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.generated.callback.OnClickListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.ItemCTA;
import net.one97.storefront.modal.sfcommon.ViewTab;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewbindings.CommonAccessibilityBindings;
import net.one97.storefront.view.viewbindings.CommonColorBindings;
import net.one97.storefront.view.viewbindings.CommonTextBindings;
import net.one97.storefront.view.viewbindings.RecoWidgetViewBindings;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class LytButton2xBindingImpl extends LytButton2xBinding implements OnClickListener.Listener {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback21;
    private final View.OnClickListener mCallback22;
    private final View.OnClickListener mCallback23;
    private final View.OnClickListener mCallback24;
    private long mDirtyFlags;
    private long mDirtyFlags_1;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.gl_start, 18);
        sparseIntArray.put(R.id.gl_end, 19);
        sparseIntArray.put(R.id.gl_top, 20);
        sparseIntArray.put(R.id.gl_bottom, 21);
        sparseIntArray.put(R.id.end_barrier, 22);
        sparseIntArray.put(R.id.header_image_view, 23);
        sparseIntArray.put(R.id.button_2x_views, 24);
        sparseIntArray.put(R.id.shimmer_button, 25);
        sparseIntArray.put(R.id.shimmer_ll, 26);
    }

    public LytButton2xBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 27, sIncludes, sViewsWithIds));
    }

    private boolean onChangeItem1Model(Item item, int i10) {
        if (i10 == BR._all) {
            synchronized (this) {
                this.mDirtyFlags |= 4;
            }
            return true;
        }
        if (i10 != BR.mTitle) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 128;
        }
        return true;
    }

    private boolean onChangeItem2Model(Item item, int i10) {
        if (i10 == BR._all) {
            synchronized (this) {
                this.mDirtyFlags |= 2;
            }
            return true;
        }
        if (i10 != BR.mTitle) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 64;
        }
        return true;
    }

    private boolean onChangeView(net.one97.storefront.modal.sfcommon.View view, int i10) {
        if (i10 == BR._all) {
            synchronized (this) {
                this.mDirtyFlags |= 1;
            }
            return true;
        }
        if (i10 != BR.title) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 32;
        }
        return true;
    }

    @Override // net.one97.storefront.generated.callback.OnClickListener.Listener
    public final void _internalCallbackOnClick(int i10, View view) {
        if (i10 == 1) {
            ClickableRVChildViewHolder clickableRVChildViewHolder = this.mHandler;
            Item item = this.mItem1Model;
            if (clickableRVChildViewHolder != null) {
                clickableRVChildViewHolder.handleDeepLink(item, 0);
                return;
            }
            return;
        }
        if (i10 == 2) {
            ClickableRVChildViewHolder clickableRVChildViewHolder2 = this.mHandler;
            Item item2 = this.mItem1Model;
            net.one97.storefront.modal.sfcommon.View view2 = this.mView;
            if (clickableRVChildViewHolder2 != null) {
                clickableRVChildViewHolder2.refreshWidget(view2, item2);
                return;
            }
            return;
        }
        if (i10 == 3) {
            ClickableRVChildViewHolder clickableRVChildViewHolder3 = this.mHandler;
            Item item3 = this.mItem2Model;
            if (clickableRVChildViewHolder3 != null) {
                clickableRVChildViewHolder3.handleDeepLink(item3, 1);
                return;
            }
            return;
        }
        if (i10 != 4) {
            return;
        }
        ClickableRVChildViewHolder clickableRVChildViewHolder4 = this.mHandler;
        net.one97.storefront.modal.sfcommon.View view3 = this.mView;
        Item item4 = this.mItem2Model;
        if (clickableRVChildViewHolder4 != null) {
            clickableRVChildViewHolder4.refreshWidget(view3, item4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x018a  */
    /* JADX WARN: Code duplicated, block: B:101:0x018f  */
    /* JADX WARN: Code duplicated, block: B:103:0x0192  */
    /* JADX WARN: Code duplicated, block: B:104:0x0197  */
    /* JADX WARN: Code duplicated, block: B:111:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:112:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:115:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:117:0x01fd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:118:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:119:0x0208  */
    /* JADX WARN: Code duplicated, block: B:121:0x020e  */
    /* JADX WARN: Code duplicated, block: B:122:0x0213  */
    /* JADX WARN: Code duplicated, block: B:124:0x0217  */
    /* JADX WARN: Code duplicated, block: B:125:0x021c  */
    /* JADX WARN: Code duplicated, block: B:128:0x0224 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:131:0x0234  */
    /* JADX WARN: Code duplicated, block: B:134:0x0241 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:135:0x0243  */
    /* JADX WARN: Code duplicated, block: B:136:0x0254  */
    /* JADX WARN: Code duplicated, block: B:138:0x025a  */
    /* JADX WARN: Code duplicated, block: B:139:0x025d  */
    /* JADX WARN: Code duplicated, block: B:142:0x0264 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:143:0x0266  */
    /* JADX WARN: Code duplicated, block: B:144:0x026b  */
    /* JADX WARN: Code duplicated, block: B:147:0x0279 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:148:0x027b  */
    /* JADX WARN: Code duplicated, block: B:150:0x0284  */
    /* JADX WARN: Code duplicated, block: B:153:0x02b5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:154:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:155:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:157:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:158:0x02df  */
    /* JADX WARN: Code duplicated, block: B:159:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:162:0x030b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:163:0x030d  */
    /* JADX WARN: Code duplicated, block: B:165:0x0318  */
    /* JADX WARN: Code duplicated, block: B:168:0x0322 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:170:0x0329  */
    /* JADX WARN: Code duplicated, block: B:173:0x0333  */
    /* JADX WARN: Code duplicated, block: B:177:0x033c A[PHI: r44
  0x033c: PHI (r44v20 boolean) = (r44v8 boolean), (r44v23 boolean) binds: [B:179:0x0347, B:176:0x033a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:178:0x033f  */
    /* JADX WARN: Code duplicated, block: B:180:0x0349  */
    /* JADX WARN: Code duplicated, block: B:183:0x0354  */
    /* JADX WARN: Code duplicated, block: B:185:0x035e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:186:0x0360  */
    /* JADX WARN: Code duplicated, block: B:188:0x0368  */
    /* JADX WARN: Code duplicated, block: B:191:0x0377  */
    /* JADX WARN: Code duplicated, block: B:193:0x037d  */
    /* JADX WARN: Code duplicated, block: B:196:0x0386  */
    /* JADX WARN: Code duplicated, block: B:197:0x038d  */
    /* JADX WARN: Code duplicated, block: B:200:0x0397 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:201:0x0399  */
    /* JADX WARN: Code duplicated, block: B:202:0x039c  */
    /* JADX WARN: Code duplicated, block: B:205:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:207:0x03a5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:208:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:209:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:212:0x03b9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:213:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:215:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:217:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:218:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:220:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:223:0x03df A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:224:0x03e1  */
    /* JADX WARN: Code duplicated, block: B:225:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:227:0x03e8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:228:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:230:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:232:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:233:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:235:0x0406  */
    /* JADX WARN: Code duplicated, block: B:238:0x0411 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:240:0x0414  */
    /* JADX WARN: Code duplicated, block: B:243:0x0419  */
    /* JADX WARN: Code duplicated, block: B:245:0x041d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:246:0x041f  */
    /* JADX WARN: Code duplicated, block: B:248:0x0425  */
    /* JADX WARN: Code duplicated, block: B:251:0x042f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:252:0x0431  */
    /* JADX WARN: Code duplicated, block: B:254:0x043a  */
    /* JADX WARN: Code duplicated, block: B:256:0x0443  */
    /* JADX WARN: Code duplicated, block: B:257:0x0446  */
    /* JADX WARN: Code duplicated, block: B:259:0x044d  */
    /* JADX WARN: Code duplicated, block: B:262:0x045a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:264:0x045d  */
    /* JADX WARN: Code duplicated, block: B:266:0x0461 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:267:0x0463  */
    /* JADX WARN: Code duplicated, block: B:269:0x046b  */
    /* JADX WARN: Code duplicated, block: B:271:0x0473  */
    /* JADX WARN: Code duplicated, block: B:272:0x0475  */
    /* JADX WARN: Code duplicated, block: B:273:0x0477  */
    /* JADX WARN: Code duplicated, block: B:276:0x0480 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:278:0x0483  */
    /* JADX WARN: Code duplicated, block: B:280:0x0488  */
    /* JADX WARN: Code duplicated, block: B:283:0x0490 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:284:0x0492  */
    /* JADX WARN: Code duplicated, block: B:285:0x0495  */
    /* JADX WARN: Code duplicated, block: B:287:0x049e  */
    /* JADX WARN: Code duplicated, block: B:290:0x04ac  */
    /* JADX WARN: Code duplicated, block: B:293:0x04b3 A[PHI: r15 r32
  0x04b3: PHI (r15v17 java.lang.String) = (r15v4 java.lang.String), (r15v3 java.lang.String) binds: [B:305:0x04e4, B:291:0x04b0] A[DONT_GENERATE, DONT_INLINE]
  0x04b3: PHI (r32v19 boolean) = (r32v5 boolean), (r32v4 boolean) binds: [B:305:0x04e4, B:291:0x04b0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:295:0x04ba  */
    /* JADX WARN: Code duplicated, block: B:297:0x04c5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:298:0x04c7  */
    /* JADX WARN: Code duplicated, block: B:301:0x04d6  */
    /* JADX WARN: Code duplicated, block: B:304:0x04e0  */
    /* JADX WARN: Code duplicated, block: B:307:0x04e8  */
    /* JADX WARN: Code duplicated, block: B:309:0x04ee A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:310:0x04f0  */
    /* JADX WARN: Code duplicated, block: B:312:0x04fb  */
    /* JADX WARN: Code duplicated, block: B:315:0x0503 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:316:0x0505  */
    /* JADX WARN: Code duplicated, block: B:318:0x0512  */
    /* JADX WARN: Code duplicated, block: B:321:0x051b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:323:0x051e  */
    /* JADX WARN: Code duplicated, block: B:326:0x0525 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:328:0x0528  */
    /* JADX WARN: Code duplicated, block: B:330:0x052f  */
    /* JADX WARN: Code duplicated, block: B:333:0x053a  */
    /* JADX WARN: Code duplicated, block: B:336:0x0549 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:337:0x054b  */
    /* JADX WARN: Code duplicated, block: B:339:0x0551  */
    /* JADX WARN: Code duplicated, block: B:342:0x0560  */
    /* JADX WARN: Code duplicated, block: B:344:0x0565 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:346:0x0568  */
    /* JADX WARN: Code duplicated, block: B:349:0x056d  */
    /* JADX WARN: Code duplicated, block: B:351:0x0571 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:352:0x0573  */
    /* JADX WARN: Code duplicated, block: B:354:0x057b  */
    /* JADX WARN: Code duplicated, block: B:356:0x0583  */
    /* JADX WARN: Code duplicated, block: B:357:0x0586  */
    /* JADX WARN: Code duplicated, block: B:359:0x058a  */
    /* JADX WARN: Code duplicated, block: B:360:0x058d  */
    /* JADX WARN: Code duplicated, block: B:362:0x059c  */
    /* JADX WARN: Code duplicated, block: B:365:0x05aa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:367:0x05ad  */
    /* JADX WARN: Code duplicated, block: B:369:0x05b1  */
    /* JADX WARN: Code duplicated, block: B:370:0x05b4  */
    /* JADX WARN: Code duplicated, block: B:372:0x05b8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:373:0x05ba  */
    /* JADX WARN: Code duplicated, block: B:375:0x05c2  */
    /* JADX WARN: Code duplicated, block: B:378:0x05ce A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:379:0x05d0  */
    /* JADX WARN: Code duplicated, block: B:381:0x05d5  */
    /* JADX WARN: Code duplicated, block: B:383:0x05da  */
    /* JADX WARN: Code duplicated, block: B:384:0x05dd  */
    /* JADX WARN: Code duplicated, block: B:386:0x05e1  */
    /* JADX WARN: Code duplicated, block: B:387:0x05e4  */
    /* JADX WARN: Code duplicated, block: B:389:0x05ed  */
    /* JADX WARN: Code duplicated, block: B:392:0x05fa A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:394:0x05fd  */
    /* JADX WARN: Code duplicated, block: B:397:0x0605 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:399:0x0608  */
    /* JADX WARN: Code duplicated, block: B:401:0x060d  */
    /* JADX WARN: Code duplicated, block: B:404:0x0615 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:405:0x0617  */
    /* JADX WARN: Code duplicated, block: B:407:0x061b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:408:0x061d  */
    /* JADX WARN: Code duplicated, block: B:410:0x0622  */
    /* JADX WARN: Code duplicated, block: B:412:0x062a  */
    /* JADX WARN: Code duplicated, block: B:413:0x062d  */
    /* JADX WARN: Code duplicated, block: B:415:0x0636  */
    /* JADX WARN: Code duplicated, block: B:418:0x0641 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:419:0x0643  */
    /* JADX WARN: Code duplicated, block: B:421:0x0649  */
    /* JADX WARN: Code duplicated, block: B:425:0x065c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:426:0x065e  */
    /* JADX WARN: Code duplicated, block: B:428:0x0664  */
    /* JADX WARN: Code duplicated, block: B:430:0x066f  */
    /* JADX WARN: Code duplicated, block: B:433:0x0677 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:435:0x067a  */
    /* JADX WARN: Code duplicated, block: B:437:0x067e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:438:0x0680  */
    /* JADX WARN: Code duplicated, block: B:440:0x0685  */
    /* JADX WARN: Code duplicated, block: B:442:0x068a  */
    /* JADX WARN: Code duplicated, block: B:443:0x068d  */
    /* JADX WARN: Code duplicated, block: B:445:0x0694  */
    /* JADX WARN: Code duplicated, block: B:448:0x069d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:450:0x06a0  */
    /* JADX WARN: Code duplicated, block: B:452:0x06a4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:453:0x06a6  */
    /* JADX WARN: Code duplicated, block: B:455:0x06ac  */
    /* JADX WARN: Code duplicated, block: B:457:0x06b2  */
    /* JADX WARN: Code duplicated, block: B:458:0x06b5  */
    /* JADX WARN: Code duplicated, block: B:460:0x06ba  */
    /* JADX WARN: Code duplicated, block: B:463:0x06c2  */
    /* JADX WARN: Code duplicated, block: B:464:0x06e3  */
    /* JADX WARN: Code duplicated, block: B:467:0x06ed  */
    /* JADX WARN: Code duplicated, block: B:469:0x071d  */
    /* JADX WARN: Code duplicated, block: B:470:0x0723  */
    /* JADX WARN: Code duplicated, block: B:473:0x072a  */
    /* JADX WARN: Code duplicated, block: B:476:0x074f  */
    /* JADX WARN: Code duplicated, block: B:477:0x0782  */
    /* JADX WARN: Code duplicated, block: B:480:0x0792  */
    /* JADX WARN: Code duplicated, block: B:483:0x07a7  */
    /* JADX WARN: Code duplicated, block: B:486:0x07cb  */
    /* JADX WARN: Code duplicated, block: B:489:0x0803  */
    /* JADX WARN: Code duplicated, block: B:491:0x0838  */
    /* JADX WARN: Code duplicated, block: B:494:0x0843  */
    /* JADX WARN: Code duplicated, block: B:495:0x086e  */
    /* JADX WARN: Code duplicated, block: B:498:0x0876  */
    /* JADX WARN: Code duplicated, block: B:500:0x087c  */
    /* JADX WARN: Code duplicated, block: B:504:0x0890  */
    /* JADX WARN: Code duplicated, block: B:511:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:62:0x00da A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:64:0x00df  */
    /* JADX WARN: Code duplicated, block: B:66:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:67:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ea A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:71:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:74:0x00fa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:77:0x0102  */
    /* JADX WARN: Code duplicated, block: B:80:0x010c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:81:0x010e  */
    /* JADX WARN: Code duplicated, block: B:82:0x0118  */
    /* JADX WARN: Code duplicated, block: B:84:0x0125  */
    /* JADX WARN: Code duplicated, block: B:85:0x0136  */
    /* JADX WARN: Code duplicated, block: B:91:0x0146  */
    /* JADX WARN: Code duplicated, block: B:93:0x0169  */
    /* JADX WARN: Code duplicated, block: B:96:0x017a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:97:0x017c  */
    /* JADX WARN: Code duplicated, block: B:98:0x0185  */
    /* JADX WARN: Instruction removed from duplicated block: B:177:0x033c, please report this as an issue */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        long j11;
        String str;
        int i10;
        ViewTab viewTab;
        String imageUrl;
        boolean z10;
        int i11;
        String str2;
        long j12;
        String str3;
        boolean z11;
        String str4;
        String str5;
        int i12;
        String str6;
        boolean z12;
        ItemCTA cta;
        String imageUrl2;
        String label;
        String labelTextColor;
        long j13;
        String str7;
        String str8;
        int i13;
        String str9;
        String str10;
        ItemCTA cta2;
        String label2;
        String imageUrl3;
        boolean z13;
        String str11;
        boolean zIsEmpty;
        boolean z14;
        String url;
        boolean zIsEmpty2;
        boolean z15;
        boolean zIsEmpty3;
        boolean z16;
        boolean z17;
        long j14;
        boolean z18;
        int i14;
        long j15;
        int i15;
        boolean z19;
        long j16;
        long j17;
        int i16;
        long j18;
        int i17;
        String str12;
        String str13;
        long j19;
        boolean z20;
        String str14;
        boolean z21;
        long j20;
        String str15;
        boolean z22;
        String str16;
        String str17;
        int i18;
        int i19;
        long j21;
        int i20;
        int i21;
        String str18;
        long j22;
        int i22;
        boolean z23;
        long j23;
        int i23;
        long j24;
        int i24;
        int i25;
        int i26;
        CustomAction customAction;
        CustomAction customAction2;
        String str19;
        int i27;
        long j25;
        int i28;
        long j26;
        int i29;
        long j27;
        boolean z24;
        int i30;
        int i31;
        long j28;
        long j29;
        int i32;
        int i33;
        long j30;
        String str20;
        long j31;
        int i34;
        long j32;
        long j33;
        int i35;
        long j34;
        int i36;
        long j35;
        long j36;
        String textColor;
        ItemCTA cta3;
        String imageUrl4;
        String labelTextColor2;
        String str21;
        String str22;
        boolean z25;
        long j37;
        String str23;
        int i37;
        Item.LayoutData layout;
        long j38;
        String str24;
        String str25;
        boolean z26;
        Item.LayoutData layout2;
        String textColor2;
        long j39;
        String title;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
            j11 = this.mDirtyFlags_1;
            this.mDirtyFlags_1 = 0L;
        }
        net.one97.storefront.modal.sfcommon.View view = this.mView;
        Item item = this.mItem2Model;
        CustomAction customAction3 = this.mCustomAction;
        Item item2 = this.mItem1Model;
        if ((305 & j10) != 0) {
            long j40 = j10 & 289;
            if (j40 != 0) {
                title = view != null ? view.getTitle() : null;
                boolean zIsEmpty4 = TextUtils.isEmpty(title);
                if (j40 != 0) {
                    j10 |= !zIsEmpty4 ? 4611686018427387904L : 2305843009213693952L;
                }
                i10 = !zIsEmpty4 ? 0 : 8;
            } else {
                i10 = 0;
                title = null;
            }
            long j41 = j10 & 273;
            if (j41 != 0) {
                viewTab = view != null ? view.getViewTab() : null;
                long j42 = j10 & 257;
                String label3 = (j42 == 0 || viewTab == null) ? null : viewTab.getLabel();
                imageUrl = viewTab != null ? viewTab.getImageUrl() : null;
                z10 = viewTab != null;
                if (j41 != 0) {
                    j11 = z10 ? j11 | 64 : j11 | 32;
                }
                if (j42 != 0) {
                    boolean zIsEmpty5 = TextUtils.isEmpty(imageUrl);
                    if (j42 != 0) {
                        j10 |= !zIsEmpty5 ? 16384L : 8192L;
                    }
                    str = title;
                    i11 = !zIsEmpty5 ? 0 : 4;
                    str2 = label3;
                } else {
                    str = title;
                    str2 = label3;
                    i11 = 0;
                }
            } else {
                str = title;
            }
            if ((j10 & 338) != 0) {
                j38 = j10 & 322;
                if (j38 != 0) {
                    if (item == null) {
                        z26 = true;
                    } else {
                        z26 = false;
                    }
                    if (item != null) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (j38 != 0) {
                        if (z26) {
                            j10 |= 268435456;
                        } else {
                            j10 |= 134217728;
                        }
                    }
                    if ((j10 & 322) != 0) {
                        if (z12) {
                            j39 = 1074790400;
                        } else {
                            j39 = 537395200;
                        }
                        j10 |= j39;
                    }
                    if ((j10 & 258) != 0) {
                        if (z12) {
                            j10 |= 68719476736L;
                            j11 |= 16;
                        } else {
                            j10 |= 34359738368L;
                            j11 |= 8;
                        }
                    }
                    if (item != null) {
                        String str26 = item.getmTitle();
                        str25 = item.getmName();
                        j12 = 64;
                        str24 = str26;
                    } else {
                        j12 = 64;
                        str24 = null;
                        str25 = null;
                    }
                    if ((j10 & 258) != 0 || z12) {
                        i12 = 0;
                    } else {
                        i12 = 8;
                    }
                    str3 = (str24 + " ") + str25;
                } else {
                    j12 = 64;
                    str3 = null;
                    str24 = null;
                    str25 = null;
                    i12 = 0;
                    z26 = false;
                    z12 = false;
                }
                if ((j10 & 274) != 0) {
                    if (item != null) {
                        layout2 = item.getLayout();
                        cta = item.getCta();
                    } else {
                        layout2 = null;
                        cta = null;
                    }
                    if (layout2 != null) {
                        textColor2 = layout2.getTextColor();
                    } else {
                        textColor2 = null;
                    }
                    if (cta != null) {
                        imageUrl2 = cta.getImageUrl();
                    } else {
                        imageUrl2 = null;
                    }
                    if ((j10 & 258) != 0 || cta == null) {
                        String str27 = str25;
                        str4 = str24;
                        z11 = z26;
                        str6 = textColor2;
                        str5 = str27;
                    } else {
                        label = cta.getLabel();
                        String str28 = str25;
                        str4 = str24;
                        z11 = z26;
                        str6 = textColor2;
                        str5 = str28;
                        labelTextColor = cta.getLabelTextColor();
                    }
                } else {
                    str5 = str25;
                    cta = null;
                    imageUrl2 = null;
                    label = null;
                    labelTextColor = null;
                    str4 = str24;
                    z11 = z26;
                    str6 = null;
                }
                if ((j10 & 404) != 0) {
                    if ((j10 & 276) != 0) {
                        if (item2 != null) {
                            layout = item2.getLayout();
                            cta3 = item2.getCta();
                        } else {
                            layout = null;
                            cta3 = null;
                        }
                        if (layout != null) {
                            textColor = layout.getTextColor();
                        } else {
                            textColor = null;
                        }
                        if (cta3 != null) {
                            imageUrl4 = cta3.getImageUrl();
                        } else {
                            imageUrl4 = null;
                        }
                        if ((j10 & 260) == 0 && cta3 != null) {
                            label2 = cta3.getLabel();
                            labelTextColor2 = cta3.getLabelTextColor();
                        }
                        if ((j10 & 388) != 0) {
                            if (item2 != null) {
                                String str29 = item2.getmTitle();
                                long j43 = j10;
                                str21 = item2.getmName();
                                j13 = j43;
                                str22 = str29;
                            } else {
                                j13 = j10;
                                str21 = null;
                                str22 = null;
                            }
                            if (item2 != null) {
                                z25 = true;
                            } else {
                                z25 = false;
                            }
                            if ((j13 & 260) != 0) {
                                if (z25) {
                                    j13 |= 18014398509481984L;
                                    j11 |= 4096;
                                } else {
                                    j13 |= 9007199254740992L;
                                    j11 |= 2048;
                                }
                            }
                            if ((j13 & 388) != 0) {
                                if (z25) {
                                    j13 |= 1152921504606846976L;
                                    j11 |= 256;
                                } else {
                                    j13 |= 576460752303423488L;
                                    j11 |= 128;
                                }
                            }
                            z13 = z25;
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(str22);
                            j37 = j11;
                            sb2.append(" ");
                            str23 = sb2.toString() + str21;
                            if ((j13 & 260) != 0) {
                                if (z13) {
                                    i37 = 0;
                                } else {
                                    i37 = 8;
                                }
                                ItemCTA itemCTA = cta3;
                                str10 = str21;
                                str7 = str23;
                                str8 = textColor;
                                str9 = str22;
                                i13 = i37;
                                j11 = j37;
                                str11 = labelTextColor2;
                                imageUrl3 = imageUrl4;
                                cta2 = itemCTA;
                            } else {
                                j11 = j37;
                                str11 = labelTextColor2;
                                imageUrl3 = imageUrl4;
                                cta2 = cta3;
                                str10 = str21;
                                str7 = str23;
                                str8 = textColor;
                                str9 = str22;
                                i13 = 0;
                            }
                        } else {
                            j13 = j10;
                            str8 = textColor;
                            str11 = labelTextColor2;
                            str7 = null;
                            i13 = 0;
                            str9 = null;
                            z13 = false;
                            imageUrl3 = imageUrl4;
                            cta2 = cta3;
                            str10 = null;
                        }
                    } else {
                        textColor = null;
                        cta3 = null;
                        imageUrl4 = null;
                    }
                    label2 = null;
                    labelTextColor2 = null;
                    if ((j10 & 388) != 0) {
                        if (item2 != null) {
                            String str210 = item2.getmTitle();
                            long j44 = j10;
                            str21 = item2.getmName();
                            j13 = j44;
                            str22 = str210;
                        } else {
                            j13 = j10;
                            str21 = null;
                            str22 = null;
                        }
                        if (item2 != null) {
                            z25 = true;
                        } else {
                            z25 = false;
                        }
                        if ((j13 & 260) != 0) {
                            if (z25) {
                                j13 |= 18014398509481984L;
                                j11 |= 4096;
                            } else {
                                j13 |= 9007199254740992L;
                                j11 |= 2048;
                            }
                        }
                        if ((j13 & 388) != 0) {
                            if (z25) {
                                j13 |= 1152921504606846976L;
                                j11 |= 256;
                            } else {
                                j13 |= 576460752303423488L;
                                j11 |= 128;
                            }
                        }
                        z13 = z25;
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(str22);
                        j37 = j11;
                        sb3.append(" ");
                        str23 = sb3.toString() + str21;
                        if ((j13 & 260) != 0) {
                            if (z13) {
                                i37 = 0;
                            } else {
                                i37 = 8;
                            }
                            ItemCTA itemCTA2 = cta3;
                            str10 = str21;
                            str7 = str23;
                            str8 = textColor;
                            str9 = str22;
                            i13 = i37;
                            j11 = j37;
                            str11 = labelTextColor2;
                            imageUrl3 = imageUrl4;
                            cta2 = itemCTA2;
                        } else {
                            j11 = j37;
                            str11 = labelTextColor2;
                            imageUrl3 = imageUrl4;
                            cta2 = cta3;
                            str10 = str21;
                            str7 = str23;
                            str8 = textColor;
                            str9 = str22;
                            i13 = 0;
                        }
                    } else {
                        j13 = j10;
                        str8 = textColor;
                        str11 = labelTextColor2;
                        str7 = null;
                        i13 = 0;
                        str9 = null;
                        z13 = false;
                        imageUrl3 = imageUrl4;
                        cta2 = cta3;
                        str10 = null;
                    }
                } else {
                    j13 = j10;
                    str7 = null;
                    str8 = null;
                    i13 = 0;
                    str9 = null;
                    str10 = null;
                    cta2 = null;
                    label2 = null;
                    imageUrl3 = null;
                    z13 = false;
                    str11 = null;
                }
                if ((j11 & 16) != 0) {
                    if (item != null) {
                        str5 = item.getmName();
                    }
                    zIsEmpty = TextUtils.isEmpty(str5);
                    z14 = !zIsEmpty;
                } else {
                    zIsEmpty = false;
                    z14 = false;
                }
                if ((j11 & j12) != 0 || viewTab == null) {
                    url = null;
                } else {
                    url = viewTab.getUrl();
                }
                if ((j13 & 1152921504606846976L) == 0 || (j11 & 256) != 0) {
                    zIsEmpty2 = TextUtils.isEmpty(str9);
                    z15 = (j11 & 256) != 0 ? !zIsEmpty2 : false;
                    if ((j13 & 1209008128) != 0) {
                        zIsEmpty3 = TextUtils.isEmpty(str4);
                        if ((j13 & 134217728) != 0) {
                            if (zIsEmpty3) {
                                j36 = 17179869184L;
                            } else {
                                j36 = 8589934592L;
                            }
                            j13 |= j36;
                        }
                        z16 = (j13 & 1073741824) != 0 ? !zIsEmpty3 : false;
                        if ((j13 & 18014398509481984L) != 0) {
                            z17 = !TextUtils.isEmpty(str10);
                        } else {
                            z17 = false;
                        }
                        j14 = j13 & 322;
                        if (j14 != 0) {
                            if (z12) {
                                z18 = zIsEmpty3;
                            } else {
                                z18 = false;
                            }
                            if (!z12) {
                                z16 = false;
                            }
                            if (j14 != 0) {
                                if (z18) {
                                    j13 |= 4096;
                                    j11 |= 1;
                                } else {
                                    j13 |= -9223372036854773760L;
                                }
                            }
                            if ((j13 & 322) != 0) {
                                if (z16) {
                                    j35 = 4672924418048L;
                                } else {
                                    j35 = 2336462209024L;
                                }
                                j13 |= j35;
                            }
                            if (z16) {
                                i36 = 0;
                            } else {
                                i36 = 4;
                            }
                            i14 = i36;
                        } else {
                            z16 = false;
                            z18 = false;
                            i14 = 0;
                        }
                        j15 = j13 & 260;
                        if (j15 != 0) {
                            if (z13) {
                                z19 = z17;
                            } else {
                                z19 = false;
                            }
                            if (j15 != 0) {
                                if (z19) {
                                    j34 = 1099528404992L;
                                } else {
                                    j34 = 549764202496L;
                                }
                                j13 |= j34;
                            }
                            if (z19) {
                                i35 = 0;
                            } else {
                                i35 = 4;
                            }
                            i15 = i35;
                        } else {
                            i15 = 0;
                            z19 = false;
                        }
                        j16 = j13 & 388;
                        if (j16 != 0) {
                            if (!z13) {
                                zIsEmpty2 = false;
                            }
                            if (!z13) {
                                z15 = false;
                            }
                            if (j16 != 0) {
                                if (zIsEmpty2) {
                                    j33 = 67109888;
                                } else {
                                    j33 = 33554944;
                                }
                                j13 |= j33;
                            }
                            if ((j13 & 388) != 0) {
                                if (z15) {
                                    j13 |= 4503599627370496L;
                                    j32 = 4;
                                } else {
                                    j13 |= 2251799813685248L;
                                    j32 = 2;
                                }
                                j11 |= j32;
                            }
                            if (z15) {
                                i34 = 0;
                            } else {
                                i34 = 4;
                            }
                            j17 = j11;
                            i16 = i34;
                        } else {
                            j17 = j11;
                            i16 = 0;
                            zIsEmpty2 = false;
                            z15 = false;
                        }
                        j18 = j13 & 258;
                        if (j18 != 0) {
                            if (!z12) {
                                z14 = false;
                            }
                            if (j18 != 0) {
                                if (z14) {
                                    j31 = 17592186109952L;
                                } else {
                                    j31 = 8796093054976L;
                                }
                                j13 |= j31;
                            }
                            if (z14) {
                                i17 = 0;
                            } else {
                                i17 = 4;
                            }
                        } else {
                            i17 = 0;
                            z14 = false;
                        }
                        if ((j13 & 273) != 0) {
                            if (!z10) {
                                url = "";
                            }
                            str12 = url;
                        } else {
                            str12 = null;
                        }
                        if ((j13 & 260) != 0) {
                            if (z19) {
                                str20 = str10;
                            } else {
                                str20 = null;
                            }
                            str13 = str20;
                        } else {
                            str13 = null;
                        }
                        if ((j13 & 17609365917696L) == 0 || (j17 & 1) != 0) {
                            if ((j13 & 17609365913600L) != 0) {
                                if (item != null) {
                                    str5 = item.getmName();
                                }
                                if ((j13 & 17179869184L) != 0) {
                                    zIsEmpty = TextUtils.isEmpty(str5);
                                }
                            }
                            j19 = j13 & 4096;
                            if (j19 == 0 || (j17 & 1) != 0) {
                                if (item != null) {
                                    cta = item.getCta();
                                }
                                if (j19 != 0) {
                                    if (cta != null) {
                                        label = cta.getLabel();
                                    }
                                    z20 = !TextUtils.isEmpty(label);
                                } else {
                                    z20 = false;
                                }
                                if ((j17 & 1) != 0) {
                                    if (cta != null) {
                                        imageUrl2 = cta.getImageUrl();
                                    }
                                    z21 = !TextUtils.isEmpty(imageUrl2);
                                    str14 = label;
                                } else {
                                    str14 = label;
                                }
                            } else {
                                str14 = label;
                                z20 = false;
                            }
                            z21 = false;
                        } else {
                            str14 = label;
                            z20 = false;
                            z21 = false;
                        }
                        if ((j13 & 322) != 0 || !z16) {
                            str4 = null;
                        }
                        j20 = j13 & 388;
                        if (j20 != 0) {
                            if (!z15) {
                                str9 = null;
                            }
                            str15 = str9;
                        } else {
                            str15 = null;
                        }
                        if ((j13 & 1024) != 0) {
                            z17 = !TextUtils.isEmpty(str10);
                        }
                        if ((j13 & 67108864) != 0) {
                            if (item2 != null) {
                                cta2 = item2.getCta();
                            }
                            if (cta2 != null) {
                                label2 = cta2.getLabel();
                            }
                            z22 = !TextUtils.isEmpty(label2);
                        } else {
                            z22 = false;
                        }
                        str16 = str4;
                        str17 = label2;
                        if (j20 != 0) {
                            if (!zIsEmpty2) {
                                z17 = false;
                            }
                            if (!zIsEmpty2) {
                                z22 = false;
                            }
                            if (j20 != 0) {
                                if (z22) {
                                    j30 = 70368748371968L;
                                } else {
                                    j30 = 35184374185984L;
                                }
                                j13 |= j30;
                            }
                            if (z17) {
                                i32 = 0;
                            } else {
                                i32 = 8;
                            }
                            if (z22) {
                                i33 = 0;
                            } else {
                                i33 = 8;
                            }
                            i18 = i32;
                            i19 = i33;
                        } else {
                            i18 = 0;
                            i19 = 0;
                            z22 = false;
                        }
                        j21 = j13 & 322;
                        if (j21 != 0) {
                            if (!z18) {
                                z20 = false;
                            }
                            if (z18) {
                                z24 = z21;
                            } else {
                                z24 = false;
                            }
                            if (j21 != 0) {
                                if (z20) {
                                    j29 = 288230380446679040L;
                                } else {
                                    j29 = 144115190223339520L;
                                }
                                j13 |= j29;
                            }
                            if ((j13 & 322) != 0) {
                                if (z24) {
                                    j28 = 72057594037927936L;
                                } else {
                                    j28 = 36028797018963968L;
                                }
                                j13 |= j28;
                            }
                            if (z20) {
                                i30 = 0;
                            } else {
                                i30 = 8;
                            }
                            if (z24) {
                                i31 = 0;
                            } else {
                                i31 = 8;
                            }
                            i21 = i31;
                            i20 = i30;
                        } else {
                            i20 = 0;
                            z20 = false;
                            i21 = 0;
                        }
                        if ((j13 & 134217728) != 0 || !zIsEmpty3) {
                            zIsEmpty = false;
                        }
                        if ((j13 & 258) != 0) {
                            if (!z14) {
                                str5 = null;
                            }
                            str18 = str5;
                        } else {
                            str18 = null;
                        }
                        j22 = j13 & 322;
                        if (j22 != 0) {
                            if (z11) {
                                zIsEmpty = true;
                            }
                            if (j22 != 0) {
                                if (zIsEmpty) {
                                    j27 = 281474976710656L;
                                } else {
                                    j27 = 140737488355328L;
                                }
                                j13 |= j27;
                            }
                            if (zIsEmpty) {
                                i29 = 4;
                            } else {
                                i29 = 0;
                            }
                            i22 = i29;
                        } else {
                            i22 = 0;
                        }
                        if ((j13 & 288230376151711744L) != 0) {
                            if (item != null) {
                                cta = item.getCta();
                            }
                            if (cta != null) {
                                imageUrl2 = cta.getImageUrl();
                            }
                            z21 = !TextUtils.isEmpty(imageUrl2);
                        }
                        if ((j13 & 4194304) != 0) {
                            if (item2 != null) {
                                cta2 = item2.getCta();
                            }
                            if (cta2 != null) {
                                imageUrl3 = cta2.getImageUrl();
                            }
                            z23 = !TextUtils.isEmpty(imageUrl3);
                        } else {
                            z23 = false;
                        }
                        j23 = j13 & 388;
                        if (j23 != 0) {
                            if (!z22) {
                                z23 = false;
                            }
                            if (j23 != 0) {
                                if (z23) {
                                    j26 = 1125899906842624L;
                                } else {
                                    j26 = 562949953421312L;
                                }
                                j13 |= j26;
                            }
                            if (z23) {
                                i28 = 0;
                            } else {
                                i28 = 8;
                            }
                            i23 = i28;
                        } else {
                            i23 = 0;
                        }
                        j24 = j13 & 322;
                        if (j24 != 0) {
                            if (!z20) {
                                z21 = false;
                            }
                            if (j24 != 0) {
                                if (z21) {
                                    j25 = 262144;
                                } else {
                                    j25 = 131072;
                                }
                                j13 |= j25;
                            }
                            if (z21) {
                                i27 = 0;
                            } else {
                                i27 = 8;
                            }
                            i24 = i27;
                        } else {
                            i24 = 0;
                        }
                        if ((j13 & 256) != 0) {
                            this.cashbackOverlay.setOnClickListener(this.mCallback21);
                            this.cashbackRefreshOverlay.setOnClickListener(this.mCallback22);
                            this.expiryOverlay.setOnClickListener(this.mCallback23);
                            this.expiryRefreshOverlay.setOnClickListener(this.mCallback24);
                        }
                        if ((j13 & 260) != 0) {
                            this.cashbackOverlay.setVisibility(i13);
                            cozkde5.XbU7b.osx7Pl0E(this.cashbackPointsRefresh, str17);
                            AppCompatTextView appCompatTextView = this.cashbackPointsRefresh;
                            RecoWidgetViewBindings.setSubtitleColor(appCompatTextView, str11, VI3TfJlk.getColorFromResource(appCompatTextView, R.color.blue), 0, false, null, false);
                            cozkde5.XbU7b.osx7Pl0E(this.cashbackPointsText, str13);
                            this.cashbackPointsText.setVisibility(i15);
                            i25 = 4;
                            if (VI3TfJlk.getBuildSdkInt() >= 4) {
                                this.cashbackRefreshOverlay.setContentDescription(str17);
                            }
                        } else {
                            i25 = 4;
                        }
                        if ((j13 & 388) != 0) {
                            CommonAccessibilityBindings.setAccessibilityItemContentDescription(this.cashbackOverlay, item2, str7, null);
                            this.cashbackPointsRefresh.setVisibility(i19);
                            this.cashbackPointsRefreshIcon.setVisibility(i23);
                            cozkde5.XbU7b.osx7Pl0E(this.cashbackPointsValue, str15);
                            this.cashbackPointsValue.setVisibility(i16);
                            this.cashbackRefreshOverlay.setVisibility(i18);
                        }
                        if ((j13 & 276) != 0) {
                            i26 = i12;
                            ClickableRVChildViewHolder.setImageUrl(this.cashbackPointsRefreshIcon, imageUrl3, 0, false, false, 0, null, false, customAction3, true);
                            AppCompatTextView appCompatTextView2 = this.cashbackPointsText;
                            customAction = customAction3;
                            RecoWidgetViewBindings.setSubtitleColor(appCompatTextView2, str8, VI3TfJlk.getColorFromResource(appCompatTextView2, R.color.title_color_regular), VI3TfJlk.getColorFromResource(this.cashbackPointsText, R.color.title_color_dark), false, customAction, false);
                        } else {
                            i26 = i12;
                            customAction = customAction3;
                        }
                        if ((j13 & 272) != 0) {
                            CommonTextBindings.setTitleTextThemeWithoutFontChange(this.cashbackPointsValue, customAction);
                            CommonTextBindings.setTitleTextThemeWithoutFontChange(this.expiryPointsValue, customAction);
                            CommonTextBindings.setTitleTextThemeWithoutFontChange(this.viewName, customAction);
                        }
                        if ((j13 & 289) != 0) {
                            CommonAccessibilityBindings.setAccessibilityTitleContentDescription(this.clParent, view, str);
                            this.emptyView.setVisibility(i10);
                            this.impressionLogic.setVisibility(i10);
                            cozkde5.XbU7b.osx7Pl0E(this.viewName, str);
                            this.viewName.setVisibility(i10);
                            CommonAccessibilityBindings.setTitleContentDescription(this.viewName, str);
                        }
                        if ((j13 & 322) != 0) {
                            this.divider.setVisibility(i22);
                            CommonAccessibilityBindings.setAccessibilityItemContentDescription(this.expiryOverlay, item, str3, null);
                            this.expiryPointsRefresh.setVisibility(i20);
                            this.expiryPointsRefreshIcon.setVisibility(i24);
                            cozkde5.XbU7b.osx7Pl0E(this.expiryPointsValue, str16);
                            this.expiryPointsValue.setVisibility(i14);
                            this.expiryRefreshOverlay.setVisibility(i21);
                        }
                        if ((j13 & 258) != 0) {
                            this.expiryOverlay.setVisibility(i26);
                            str19 = str14;
                            cozkde5.XbU7b.osx7Pl0E(this.expiryPointsRefresh, str19);
                            AppCompatTextView appCompatTextView3 = this.expiryPointsRefresh;
                            RecoWidgetViewBindings.setSubtitleColor(appCompatTextView3, labelTextColor, VI3TfJlk.getColorFromResource(appCompatTextView3, R.color.blue), 0, false, null, false);
                            cozkde5.XbU7b.osx7Pl0E(this.expiryPointsText, str18);
                            this.expiryPointsText.setVisibility(i17);
                            if (VI3TfJlk.getBuildSdkInt() >= i25) {
                                this.expiryRefreshOverlay.setContentDescription(str19);
                            }
                        }
                        if ((j13 & 274) != 0) {
                            customAction2 = customAction;
                            ClickableRVChildViewHolder.setImageUrl(this.expiryPointsRefreshIcon, imageUrl2, 0, false, false, 0, null, false, customAction2, true);
                            AppCompatTextView appCompatTextView4 = this.expiryPointsText;
                            RecoWidgetViewBindings.setSubtitleColor(appCompatTextView4, str6, VI3TfJlk.getColorFromResource(appCompatTextView4, R.color.title_color_regular), VI3TfJlk.getColorFromResource(this.expiryPointsText, R.color.title_color_dark), false, customAction2, false);
                        } else {
                            customAction2 = customAction;
                        }
                        if ((j13 & 257) != 0) {
                            if (VI3TfJlk.getBuildSdkInt() >= i25) {
                                this.viewTabImage.setContentDescription(str2);
                            }
                            this.viewTabImage.setVisibility(i11);
                        }
                        if ((j13 & 273) != 0) {
                            ClickableRVChildViewHolder.setImageUrl(this.viewTabImage, imageUrl, 0, false, true, 0, null, false, customAction2, false);
                            CommonColorBindings.setDarkForegroundWithUrlAction(this.viewTabImage, str12, customAction2);
                        }
                    }
                    zIsEmpty3 = false;
                    if ((j13 & 18014398509481984L) != 0) {
                        z17 = !TextUtils.isEmpty(str10);
                    } else {
                        z17 = false;
                    }
                    j14 = j13 & 322;
                    if (j14 != 0) {
                        if (z12) {
                            z18 = zIsEmpty3;
                        } else {
                            z18 = false;
                        }
                        if (!z12) {
                            z16 = false;
                        }
                        if (j14 != 0) {
                            if (z18) {
                                j13 |= 4096;
                                j11 |= 1;
                            } else {
                                j13 |= -9223372036854773760L;
                            }
                        }
                        if ((j13 & 322) != 0) {
                            if (z16) {
                                j35 = 4672924418048L;
                            } else {
                                j35 = 2336462209024L;
                            }
                            j13 |= j35;
                        }
                        if (z16) {
                            i36 = 0;
                        } else {
                            i36 = 4;
                        }
                        i14 = i36;
                    } else {
                        z16 = false;
                        z18 = false;
                        i14 = 0;
                    }
                    j15 = j13 & 260;
                    if (j15 != 0) {
                        if (z13) {
                            z19 = z17;
                        } else {
                            z19 = false;
                        }
                        if (j15 != 0) {
                            if (z19) {
                                j34 = 1099528404992L;
                            } else {
                                j34 = 549764202496L;
                            }
                            j13 |= j34;
                        }
                        if (z19) {
                            i35 = 0;
                        } else {
                            i35 = 4;
                        }
                        i15 = i35;
                    } else {
                        i15 = 0;
                        z19 = false;
                    }
                    j16 = j13 & 388;
                    if (j16 != 0) {
                        if (!z13) {
                            zIsEmpty2 = false;
                        }
                        if (!z13) {
                            z15 = false;
                        }
                        if (j16 != 0) {
                            if (zIsEmpty2) {
                                j33 = 67109888;
                            } else {
                                j33 = 33554944;
                            }
                            j13 |= j33;
                        }
                        if ((j13 & 388) != 0) {
                            if (z15) {
                                j13 |= 4503599627370496L;
                                j32 = 4;
                            } else {
                                j13 |= 2251799813685248L;
                                j32 = 2;
                            }
                            j11 |= j32;
                        }
                        if (z15) {
                            i34 = 0;
                        } else {
                            i34 = 4;
                        }
                        j17 = j11;
                        i16 = i34;
                    } else {
                        j17 = j11;
                        i16 = 0;
                        zIsEmpty2 = false;
                        z15 = false;
                    }
                    j18 = j13 & 258;
                    if (j18 != 0) {
                        if (!z12) {
                            z14 = false;
                        }
                        if (j18 != 0) {
                            if (z14) {
                                j31 = 17592186109952L;
                            } else {
                                j31 = 8796093054976L;
                            }
                            j13 |= j31;
                        }
                        if (z14) {
                            i17 = 0;
                        } else {
                            i17 = 4;
                        }
                    } else {
                        i17 = 0;
                        z14 = false;
                    }
                    if ((j13 & 273) != 0) {
                        if (!z10) {
                            url = "";
                        }
                        str12 = url;
                    } else {
                        str12 = null;
                    }
                    if ((j13 & 260) != 0) {
                        if (z19) {
                            str20 = str10;
                        } else {
                            str20 = null;
                        }
                        str13 = str20;
                    } else {
                        str13 = null;
                    }
                    if ((j13 & 17609365917696L) == 0) {
                        if ((j13 & 17609365913600L) != 0) {
                            if (item != null) {
                                str5 = item.getmName();
                            }
                            if ((j13 & 17179869184L) != 0) {
                                zIsEmpty = TextUtils.isEmpty(str5);
                            }
                        }
                        j19 = j13 & 4096;
                        if (j19 == 0) {
                        }
                        if (item != null) {
                            cta = item.getCta();
                        }
                        if (j19 != 0) {
                            if (cta != null) {
                                label = cta.getLabel();
                            }
                            z20 = !TextUtils.isEmpty(label);
                        } else {
                            z20 = false;
                        }
                        if ((j17 & 1) != 0) {
                            if (cta != null) {
                                imageUrl2 = cta.getImageUrl();
                            }
                            z21 = !TextUtils.isEmpty(imageUrl2);
                            str14 = label;
                        } else {
                            str14 = label;
                            z21 = false;
                        }
                    } else {
                        if ((j13 & 17609365913600L) != 0) {
                            if (item != null) {
                                str5 = item.getmName();
                            }
                            if ((j13 & 17179869184L) != 0) {
                                zIsEmpty = TextUtils.isEmpty(str5);
                            }
                        }
                        j19 = j13 & 4096;
                        if (j19 == 0) {
                        }
                        if (item != null) {
                            cta = item.getCta();
                        }
                        if (j19 != 0) {
                            if (cta != null) {
                                label = cta.getLabel();
                            }
                            z20 = !TextUtils.isEmpty(label);
                        } else {
                            z20 = false;
                        }
                        if ((j17 & 1) != 0) {
                            if (cta != null) {
                                imageUrl2 = cta.getImageUrl();
                            }
                            z21 = !TextUtils.isEmpty(imageUrl2);
                            str14 = label;
                        } else {
                            str14 = label;
                            z21 = false;
                        }
                    }
                    if ((j13 & 322) != 0) {
                        str4 = null;
                    } else {
                        str4 = null;
                    }
                    j20 = j13 & 388;
                    if (j20 != 0) {
                        if (!z15) {
                            str9 = null;
                        }
                        str15 = str9;
                    } else {
                        str15 = null;
                    }
                    if ((j13 & 1024) != 0) {
                        z17 = !TextUtils.isEmpty(str10);
                    }
                    if ((j13 & 67108864) != 0) {
                        if (item2 != null) {
                            cta2 = item2.getCta();
                        }
                        if (cta2 != null) {
                            label2 = cta2.getLabel();
                        }
                        z22 = !TextUtils.isEmpty(label2);
                    } else {
                        z22 = false;
                    }
                    str16 = str4;
                    str17 = label2;
                    if (j20 != 0) {
                        if (!zIsEmpty2) {
                            z17 = false;
                        }
                        if (!zIsEmpty2) {
                            z22 = false;
                        }
                        if (j20 != 0) {
                            if (z22) {
                                j30 = 70368748371968L;
                            } else {
                                j30 = 35184374185984L;
                            }
                            j13 |= j30;
                        }
                        if (z17) {
                            i32 = 0;
                        } else {
                            i32 = 8;
                        }
                        if (z22) {
                            i33 = 0;
                        } else {
                            i33 = 8;
                        }
                        i18 = i32;
                        i19 = i33;
                    } else {
                        i18 = 0;
                        i19 = 0;
                        z22 = false;
                    }
                    j21 = j13 & 322;
                    if (j21 != 0) {
                        if (!z18) {
                            z20 = false;
                        }
                        if (z18) {
                            z24 = z21;
                        } else {
                            z24 = false;
                        }
                        if (j21 != 0) {
                            if (z20) {
                                j29 = 288230380446679040L;
                            } else {
                                j29 = 144115190223339520L;
                            }
                            j13 |= j29;
                        }
                        if ((j13 & 322) != 0) {
                            if (z24) {
                                j28 = 72057594037927936L;
                            } else {
                                j28 = 36028797018963968L;
                            }
                            j13 |= j28;
                        }
                        if (z20) {
                            i30 = 0;
                        } else {
                            i30 = 8;
                        }
                        if (z24) {
                            i31 = 0;
                        } else {
                            i31 = 8;
                        }
                        i21 = i31;
                        i20 = i30;
                    } else {
                        i20 = 0;
                        z20 = false;
                        i21 = 0;
                    }
                    if ((j13 & 134217728) != 0) {
                        zIsEmpty = false;
                    } else {
                        zIsEmpty = false;
                    }
                    if ((j13 & 258) != 0) {
                        if (!z14) {
                            str5 = null;
                        }
                        str18 = str5;
                    } else {
                        str18 = null;
                    }
                    j22 = j13 & 322;
                    if (j22 != 0) {
                        if (z11) {
                            zIsEmpty = true;
                        }
                        if (j22 != 0) {
                            if (zIsEmpty) {
                                j27 = 281474976710656L;
                            } else {
                                j27 = 140737488355328L;
                            }
                            j13 |= j27;
                        }
                        if (zIsEmpty) {
                            i29 = 4;
                        } else {
                            i29 = 0;
                        }
                        i22 = i29;
                    } else {
                        i22 = 0;
                    }
                    if ((j13 & 288230376151711744L) != 0) {
                        if (item != null) {
                            cta = item.getCta();
                        }
                        if (cta != null) {
                            imageUrl2 = cta.getImageUrl();
                        }
                        z21 = !TextUtils.isEmpty(imageUrl2);
                    }
                    if ((j13 & 4194304) != 0) {
                        if (item2 != null) {
                            cta2 = item2.getCta();
                        }
                        if (cta2 != null) {
                            imageUrl3 = cta2.getImageUrl();
                        }
                        z23 = !TextUtils.isEmpty(imageUrl3);
                    } else {
                        z23 = false;
                    }
                    j23 = j13 & 388;
                    if (j23 != 0) {
                        if (!z22) {
                            z23 = false;
                        }
                        if (j23 != 0) {
                            if (z23) {
                                j26 = 1125899906842624L;
                            } else {
                                j26 = 562949953421312L;
                            }
                            j13 |= j26;
                        }
                        if (z23) {
                            i28 = 0;
                        } else {
                            i28 = 8;
                        }
                        i23 = i28;
                    } else {
                        i23 = 0;
                    }
                    j24 = j13 & 322;
                    if (j24 != 0) {
                        if (!z20) {
                            z21 = false;
                        }
                        if (j24 != 0) {
                            if (z21) {
                                j25 = 262144;
                            } else {
                                j25 = 131072;
                            }
                            j13 |= j25;
                        }
                        if (z21) {
                            i27 = 0;
                        } else {
                            i27 = 8;
                        }
                        i24 = i27;
                    } else {
                        i24 = 0;
                    }
                    if ((j13 & 256) != 0) {
                        this.cashbackOverlay.setOnClickListener(this.mCallback21);
                        this.cashbackRefreshOverlay.setOnClickListener(this.mCallback22);
                        this.expiryOverlay.setOnClickListener(this.mCallback23);
                        this.expiryRefreshOverlay.setOnClickListener(this.mCallback24);
                    }
                    if ((j13 & 260) != 0) {
                        this.cashbackOverlay.setVisibility(i13);
                        cozkde5.XbU7b.osx7Pl0E(this.cashbackPointsRefresh, str17);
                        AppCompatTextView appCompatTextView5 = this.cashbackPointsRefresh;
                        RecoWidgetViewBindings.setSubtitleColor(appCompatTextView5, str11, VI3TfJlk.getColorFromResource(appCompatTextView5, R.color.blue), 0, false, null, false);
                        cozkde5.XbU7b.osx7Pl0E(this.cashbackPointsText, str13);
                        this.cashbackPointsText.setVisibility(i15);
                        i25 = 4;
                        if (VI3TfJlk.getBuildSdkInt() >= 4) {
                            this.cashbackRefreshOverlay.setContentDescription(str17);
                        }
                    } else {
                        i25 = 4;
                    }
                    if ((j13 & 388) != 0) {
                        CommonAccessibilityBindings.setAccessibilityItemContentDescription(this.cashbackOverlay, item2, str7, null);
                        this.cashbackPointsRefresh.setVisibility(i19);
                        this.cashbackPointsRefreshIcon.setVisibility(i23);
                        cozkde5.XbU7b.osx7Pl0E(this.cashbackPointsValue, str15);
                        this.cashbackPointsValue.setVisibility(i16);
                        this.cashbackRefreshOverlay.setVisibility(i18);
                    }
                    if ((j13 & 276) != 0) {
                        i26 = i12;
                        ClickableRVChildViewHolder.setImageUrl(this.cashbackPointsRefreshIcon, imageUrl3, 0, false, false, 0, null, false, customAction3, true);
                        AppCompatTextView appCompatTextView6 = this.cashbackPointsText;
                        customAction = customAction3;
                        RecoWidgetViewBindings.setSubtitleColor(appCompatTextView6, str8, VI3TfJlk.getColorFromResource(appCompatTextView6, R.color.title_color_regular), VI3TfJlk.getColorFromResource(this.cashbackPointsText, R.color.title_color_dark), false, customAction, false);
                    } else {
                        i26 = i12;
                        customAction = customAction3;
                    }
                    if ((j13 & 272) != 0) {
                        CommonTextBindings.setTitleTextThemeWithoutFontChange(this.cashbackPointsValue, customAction);
                        CommonTextBindings.setTitleTextThemeWithoutFontChange(this.expiryPointsValue, customAction);
                        CommonTextBindings.setTitleTextThemeWithoutFontChange(this.viewName, customAction);
                    }
                    if ((j13 & 289) != 0) {
                        CommonAccessibilityBindings.setAccessibilityTitleContentDescription(this.clParent, view, str);
                        this.emptyView.setVisibility(i10);
                        this.impressionLogic.setVisibility(i10);
                        cozkde5.XbU7b.osx7Pl0E(this.viewName, str);
                        this.viewName.setVisibility(i10);
                        CommonAccessibilityBindings.setTitleContentDescription(this.viewName, str);
                    }
                    if ((j13 & 322) != 0) {
                        this.divider.setVisibility(i22);
                        CommonAccessibilityBindings.setAccessibilityItemContentDescription(this.expiryOverlay, item, str3, null);
                        this.expiryPointsRefresh.setVisibility(i20);
                        this.expiryPointsRefreshIcon.setVisibility(i24);
                        cozkde5.XbU7b.osx7Pl0E(this.expiryPointsValue, str16);
                        this.expiryPointsValue.setVisibility(i14);
                        this.expiryRefreshOverlay.setVisibility(i21);
                    }
                    if ((j13 & 258) != 0) {
                        this.expiryOverlay.setVisibility(i26);
                        str19 = str14;
                        cozkde5.XbU7b.osx7Pl0E(this.expiryPointsRefresh, str19);
                        AppCompatTextView appCompatTextView7 = this.expiryPointsRefresh;
                        RecoWidgetViewBindings.setSubtitleColor(appCompatTextView7, labelTextColor, VI3TfJlk.getColorFromResource(appCompatTextView7, R.color.blue), 0, false, null, false);
                        cozkde5.XbU7b.osx7Pl0E(this.expiryPointsText, str18);
                        this.expiryPointsText.setVisibility(i17);
                        if (VI3TfJlk.getBuildSdkInt() >= i25) {
                            this.expiryRefreshOverlay.setContentDescription(str19);
                        }
                    }
                    if ((j13 & 274) != 0) {
                        customAction2 = customAction;
                        ClickableRVChildViewHolder.setImageUrl(this.expiryPointsRefreshIcon, imageUrl2, 0, false, false, 0, null, false, customAction2, true);
                        AppCompatTextView appCompatTextView8 = this.expiryPointsText;
                        RecoWidgetViewBindings.setSubtitleColor(appCompatTextView8, str6, VI3TfJlk.getColorFromResource(appCompatTextView8, R.color.title_color_regular), VI3TfJlk.getColorFromResource(this.expiryPointsText, R.color.title_color_dark), false, customAction2, false);
                    } else {
                        customAction2 = customAction;
                    }
                    if ((j13 & 257) != 0) {
                        if (VI3TfJlk.getBuildSdkInt() >= i25) {
                            this.viewTabImage.setContentDescription(str2);
                        }
                        this.viewTabImage.setVisibility(i11);
                    }
                    if ((j13 & 273) != 0) {
                        ClickableRVChildViewHolder.setImageUrl(this.viewTabImage, imageUrl, 0, false, true, 0, null, false, customAction2, false);
                        CommonColorBindings.setDarkForegroundWithUrlAction(this.viewTabImage, str12, customAction2);
                    }
                }
                zIsEmpty2 = false;
                if ((j13 & 1209008128) != 0) {
                    zIsEmpty3 = TextUtils.isEmpty(str4);
                    if ((j13 & 134217728) != 0) {
                        if (zIsEmpty3) {
                            j36 = 17179869184L;
                        } else {
                            j36 = 8589934592L;
                        }
                        j13 |= j36;
                    }
                    if ((j13 & 1073741824) != 0) {
                    }
                    if ((j13 & 18014398509481984L) != 0) {
                        z17 = !TextUtils.isEmpty(str10);
                    } else {
                        z17 = false;
                    }
                    j14 = j13 & 322;
                    if (j14 != 0) {
                        if (z12) {
                            z18 = zIsEmpty3;
                        } else {
                            z18 = false;
                        }
                        if (!z12) {
                            z16 = false;
                        }
                        if (j14 != 0) {
                            if (z18) {
                                j13 |= 4096;
                                j11 |= 1;
                            } else {
                                j13 |= -9223372036854773760L;
                            }
                        }
                        if ((j13 & 322) != 0) {
                            if (z16) {
                                j35 = 4672924418048L;
                            } else {
                                j35 = 2336462209024L;
                            }
                            j13 |= j35;
                        }
                        if (z16) {
                            i36 = 0;
                        } else {
                            i36 = 4;
                        }
                        i14 = i36;
                    } else {
                        z16 = false;
                        z18 = false;
                        i14 = 0;
                    }
                    j15 = j13 & 260;
                    if (j15 != 0) {
                        if (z13) {
                            z19 = z17;
                        } else {
                            z19 = false;
                        }
                        if (j15 != 0) {
                            if (z19) {
                                j34 = 1099528404992L;
                            } else {
                                j34 = 549764202496L;
                            }
                            j13 |= j34;
                        }
                        if (z19) {
                            i35 = 0;
                        } else {
                            i35 = 4;
                        }
                        i15 = i35;
                    } else {
                        i15 = 0;
                        z19 = false;
                    }
                    j16 = j13 & 388;
                    if (j16 != 0) {
                        if (!z13) {
                            zIsEmpty2 = false;
                        }
                        if (!z13) {
                            z15 = false;
                        }
                        if (j16 != 0) {
                            if (zIsEmpty2) {
                                j33 = 67109888;
                            } else {
                                j33 = 33554944;
                            }
                            j13 |= j33;
                        }
                        if ((j13 & 388) != 0) {
                            if (z15) {
                                j13 |= 4503599627370496L;
                                j32 = 4;
                            } else {
                                j13 |= 2251799813685248L;
                                j32 = 2;
                            }
                            j11 |= j32;
                        }
                        if (z15) {
                            i34 = 0;
                        } else {
                            i34 = 4;
                        }
                        j17 = j11;
                        i16 = i34;
                    } else {
                        j17 = j11;
                        i16 = 0;
                        zIsEmpty2 = false;
                        z15 = false;
                    }
                    j18 = j13 & 258;
                    if (j18 != 0) {
                        if (!z12) {
                            z14 = false;
                        }
                        if (j18 != 0) {
                            if (z14) {
                                j31 = 17592186109952L;
                            } else {
                                j31 = 8796093054976L;
                            }
                            j13 |= j31;
                        }
                        if (z14) {
                            i17 = 0;
                        } else {
                            i17 = 4;
                        }
                    } else {
                        i17 = 0;
                        z14 = false;
                    }
                    if ((j13 & 273) != 0) {
                        if (!z10) {
                            url = "";
                        }
                        str12 = url;
                    } else {
                        str12 = null;
                    }
                    if ((j13 & 260) != 0) {
                        if (z19) {
                            str20 = str10;
                        } else {
                            str20 = null;
                        }
                        str13 = str20;
                    } else {
                        str13 = null;
                    }
                    if ((j13 & 17609365917696L) == 0) {
                        if ((j13 & 17609365913600L) != 0) {
                            if (item != null) {
                                str5 = item.getmName();
                            }
                            if ((j13 & 17179869184L) != 0) {
                                zIsEmpty = TextUtils.isEmpty(str5);
                            }
                        }
                        j19 = j13 & 4096;
                        if (j19 == 0) {
                        }
                        if (item != null) {
                            cta = item.getCta();
                        }
                        if (j19 != 0) {
                            if (cta != null) {
                                label = cta.getLabel();
                            }
                            z20 = !TextUtils.isEmpty(label);
                        } else {
                            z20 = false;
                        }
                        if ((j17 & 1) != 0) {
                            if (cta != null) {
                                imageUrl2 = cta.getImageUrl();
                            }
                            z21 = !TextUtils.isEmpty(imageUrl2);
                            str14 = label;
                        } else {
                            str14 = label;
                            z21 = false;
                        }
                    } else {
                        if ((j13 & 17609365913600L) != 0) {
                            if (item != null) {
                                str5 = item.getmName();
                            }
                            if ((j13 & 17179869184L) != 0) {
                                zIsEmpty = TextUtils.isEmpty(str5);
                            }
                        }
                        j19 = j13 & 4096;
                        if (j19 == 0) {
                        }
                        if (item != null) {
                            cta = item.getCta();
                        }
                        if (j19 != 0) {
                            if (cta != null) {
                                label = cta.getLabel();
                            }
                            z20 = !TextUtils.isEmpty(label);
                        } else {
                            z20 = false;
                        }
                        if ((j17 & 1) != 0) {
                            if (cta != null) {
                                imageUrl2 = cta.getImageUrl();
                            }
                            z21 = !TextUtils.isEmpty(imageUrl2);
                            str14 = label;
                        } else {
                            str14 = label;
                            z21 = false;
                        }
                    }
                    if ((j13 & 322) != 0) {
                        str4 = null;
                    } else {
                        str4 = null;
                    }
                    j20 = j13 & 388;
                    if (j20 != 0) {
                        if (!z15) {
                            str9 = null;
                        }
                        str15 = str9;
                    } else {
                        str15 = null;
                    }
                    if ((j13 & 1024) != 0) {
                        z17 = !TextUtils.isEmpty(str10);
                    }
                    if ((j13 & 67108864) != 0) {
                        if (item2 != null) {
                            cta2 = item2.getCta();
                        }
                        if (cta2 != null) {
                            label2 = cta2.getLabel();
                        }
                        z22 = !TextUtils.isEmpty(label2);
                    } else {
                        z22 = false;
                    }
                    str16 = str4;
                    str17 = label2;
                    if (j20 != 0) {
                        if (!zIsEmpty2) {
                            z17 = false;
                        }
                        if (!zIsEmpty2) {
                            z22 = false;
                        }
                        if (j20 != 0) {
                            if (z22) {
                                j30 = 70368748371968L;
                            } else {
                                j30 = 35184374185984L;
                            }
                            j13 |= j30;
                        }
                        if (z17) {
                            i32 = 0;
                        } else {
                            i32 = 8;
                        }
                        if (z22) {
                            i33 = 0;
                        } else {
                            i33 = 8;
                        }
                        i18 = i32;
                        i19 = i33;
                    } else {
                        i18 = 0;
                        i19 = 0;
                        z22 = false;
                    }
                    j21 = j13 & 322;
                    if (j21 != 0) {
                        if (!z18) {
                            z20 = false;
                        }
                        if (z18) {
                            z24 = z21;
                        } else {
                            z24 = false;
                        }
                        if (j21 != 0) {
                            if (z20) {
                                j29 = 288230380446679040L;
                            } else {
                                j29 = 144115190223339520L;
                            }
                            j13 |= j29;
                        }
                        if ((j13 & 322) != 0) {
                            if (z24) {
                                j28 = 72057594037927936L;
                            } else {
                                j28 = 36028797018963968L;
                            }
                            j13 |= j28;
                        }
                        if (z20) {
                            i30 = 0;
                        } else {
                            i30 = 8;
                        }
                        if (z24) {
                            i31 = 0;
                        } else {
                            i31 = 8;
                        }
                        i21 = i31;
                        i20 = i30;
                    } else {
                        i20 = 0;
                        z20 = false;
                        i21 = 0;
                    }
                    if ((j13 & 134217728) != 0) {
                        zIsEmpty = false;
                    } else {
                        zIsEmpty = false;
                    }
                    if ((j13 & 258) != 0) {
                        if (!z14) {
                            str5 = null;
                        }
                        str18 = str5;
                    } else {
                        str18 = null;
                    }
                    j22 = j13 & 322;
                    if (j22 != 0) {
                        if (z11) {
                            zIsEmpty = true;
                        }
                        if (j22 != 0) {
                            if (zIsEmpty) {
                                j27 = 281474976710656L;
                            } else {
                                j27 = 140737488355328L;
                            }
                            j13 |= j27;
                        }
                        if (zIsEmpty) {
                            i29 = 4;
                        } else {
                            i29 = 0;
                        }
                        i22 = i29;
                    } else {
                        i22 = 0;
                    }
                    if ((j13 & 288230376151711744L) != 0) {
                        if (item != null) {
                            cta = item.getCta();
                        }
                        if (cta != null) {
                            imageUrl2 = cta.getImageUrl();
                        }
                        z21 = !TextUtils.isEmpty(imageUrl2);
                    }
                    if ((j13 & 4194304) != 0) {
                        if (item2 != null) {
                            cta2 = item2.getCta();
                        }
                        if (cta2 != null) {
                            imageUrl3 = cta2.getImageUrl();
                        }
                        z23 = !TextUtils.isEmpty(imageUrl3);
                    } else {
                        z23 = false;
                    }
                    j23 = j13 & 388;
                    if (j23 != 0) {
                        if (!z22) {
                            z23 = false;
                        }
                        if (j23 != 0) {
                            if (z23) {
                                j26 = 1125899906842624L;
                            } else {
                                j26 = 562949953421312L;
                            }
                            j13 |= j26;
                        }
                        if (z23) {
                            i28 = 0;
                        } else {
                            i28 = 8;
                        }
                        i23 = i28;
                    } else {
                        i23 = 0;
                    }
                    j24 = j13 & 322;
                    if (j24 != 0) {
                        if (!z20) {
                            z21 = false;
                        }
                        if (j24 != 0) {
                            if (z21) {
                                j25 = 262144;
                            } else {
                                j25 = 131072;
                            }
                            j13 |= j25;
                        }
                        if (z21) {
                            i27 = 0;
                        } else {
                            i27 = 8;
                        }
                        i24 = i27;
                    } else {
                        i24 = 0;
                    }
                    if ((j13 & 256) != 0) {
                        this.cashbackOverlay.setOnClickListener(this.mCallback21);
                        this.cashbackRefreshOverlay.setOnClickListener(this.mCallback22);
                        this.expiryOverlay.setOnClickListener(this.mCallback23);
                        this.expiryRefreshOverlay.setOnClickListener(this.mCallback24);
                    }
                    if ((j13 & 260) != 0) {
                        this.cashbackOverlay.setVisibility(i13);
                        cozkde5.XbU7b.osx7Pl0E(this.cashbackPointsRefresh, str17);
                        AppCompatTextView appCompatTextView9 = this.cashbackPointsRefresh;
                        RecoWidgetViewBindings.setSubtitleColor(appCompatTextView9, str11, VI3TfJlk.getColorFromResource(appCompatTextView9, R.color.blue), 0, false, null, false);
                        cozkde5.XbU7b.osx7Pl0E(this.cashbackPointsText, str13);
                        this.cashbackPointsText.setVisibility(i15);
                        i25 = 4;
                        if (VI3TfJlk.getBuildSdkInt() >= 4) {
                            this.cashbackRefreshOverlay.setContentDescription(str17);
                        }
                    } else {
                        i25 = 4;
                    }
                    if ((j13 & 388) != 0) {
                        CommonAccessibilityBindings.setAccessibilityItemContentDescription(this.cashbackOverlay, item2, str7, null);
                        this.cashbackPointsRefresh.setVisibility(i19);
                        this.cashbackPointsRefreshIcon.setVisibility(i23);
                        cozkde5.XbU7b.osx7Pl0E(this.cashbackPointsValue, str15);
                        this.cashbackPointsValue.setVisibility(i16);
                        this.cashbackRefreshOverlay.setVisibility(i18);
                    }
                    if ((j13 & 276) != 0) {
                        i26 = i12;
                        ClickableRVChildViewHolder.setImageUrl(this.cashbackPointsRefreshIcon, imageUrl3, 0, false, false, 0, null, false, customAction3, true);
                        AppCompatTextView appCompatTextView10 = this.cashbackPointsText;
                        customAction = customAction3;
                        RecoWidgetViewBindings.setSubtitleColor(appCompatTextView10, str8, VI3TfJlk.getColorFromResource(appCompatTextView10, R.color.title_color_regular), VI3TfJlk.getColorFromResource(this.cashbackPointsText, R.color.title_color_dark), false, customAction, false);
                    } else {
                        i26 = i12;
                        customAction = customAction3;
                    }
                    if ((j13 & 272) != 0) {
                        CommonTextBindings.setTitleTextThemeWithoutFontChange(this.cashbackPointsValue, customAction);
                        CommonTextBindings.setTitleTextThemeWithoutFontChange(this.expiryPointsValue, customAction);
                        CommonTextBindings.setTitleTextThemeWithoutFontChange(this.viewName, customAction);
                    }
                    if ((j13 & 289) != 0) {
                        CommonAccessibilityBindings.setAccessibilityTitleContentDescription(this.clParent, view, str);
                        this.emptyView.setVisibility(i10);
                        this.impressionLogic.setVisibility(i10);
                        cozkde5.XbU7b.osx7Pl0E(this.viewName, str);
                        this.viewName.setVisibility(i10);
                        CommonAccessibilityBindings.setTitleContentDescription(this.viewName, str);
                    }
                    if ((j13 & 322) != 0) {
                        this.divider.setVisibility(i22);
                        CommonAccessibilityBindings.setAccessibilityItemContentDescription(this.expiryOverlay, item, str3, null);
                        this.expiryPointsRefresh.setVisibility(i20);
                        this.expiryPointsRefreshIcon.setVisibility(i24);
                        cozkde5.XbU7b.osx7Pl0E(this.expiryPointsValue, str16);
                        this.expiryPointsValue.setVisibility(i14);
                        this.expiryRefreshOverlay.setVisibility(i21);
                    }
                    if ((j13 & 258) != 0) {
                        this.expiryOverlay.setVisibility(i26);
                        str19 = str14;
                        cozkde5.XbU7b.osx7Pl0E(this.expiryPointsRefresh, str19);
                        AppCompatTextView appCompatTextView11 = this.expiryPointsRefresh;
                        RecoWidgetViewBindings.setSubtitleColor(appCompatTextView11, labelTextColor, VI3TfJlk.getColorFromResource(appCompatTextView11, R.color.blue), 0, false, null, false);
                        cozkde5.XbU7b.osx7Pl0E(this.expiryPointsText, str18);
                        this.expiryPointsText.setVisibility(i17);
                        if (VI3TfJlk.getBuildSdkInt() >= i25) {
                            this.expiryRefreshOverlay.setContentDescription(str19);
                        }
                    }
                    if ((j13 & 274) != 0) {
                        customAction2 = customAction;
                        ClickableRVChildViewHolder.setImageUrl(this.expiryPointsRefreshIcon, imageUrl2, 0, false, false, 0, null, false, customAction2, true);
                        AppCompatTextView appCompatTextView12 = this.expiryPointsText;
                        RecoWidgetViewBindings.setSubtitleColor(appCompatTextView12, str6, VI3TfJlk.getColorFromResource(appCompatTextView12, R.color.title_color_regular), VI3TfJlk.getColorFromResource(this.expiryPointsText, R.color.title_color_dark), false, customAction2, false);
                    } else {
                        customAction2 = customAction;
                    }
                    if ((j13 & 257) != 0) {
                        if (VI3TfJlk.getBuildSdkInt() >= i25) {
                            this.viewTabImage.setContentDescription(str2);
                        }
                        this.viewTabImage.setVisibility(i11);
                    }
                    if ((j13 & 273) != 0) {
                        ClickableRVChildViewHolder.setImageUrl(this.viewTabImage, imageUrl, 0, false, true, 0, null, false, customAction2, false);
                        CommonColorBindings.setDarkForegroundWithUrlAction(this.viewTabImage, str12, customAction2);
                    }
                }
                zIsEmpty3 = false;
                if ((j13 & 18014398509481984L) != 0) {
                    z17 = !TextUtils.isEmpty(str10);
                } else {
                    z17 = false;
                }
                j14 = j13 & 322;
                if (j14 != 0) {
                    if (z12) {
                        z18 = zIsEmpty3;
                    } else {
                        z18 = false;
                    }
                    if (!z12) {
                        z16 = false;
                    }
                    if (j14 != 0) {
                        if (z18) {
                            j13 |= 4096;
                            j11 |= 1;
                        } else {
                            j13 |= -9223372036854773760L;
                        }
                    }
                    if ((j13 & 322) != 0) {
                        if (z16) {
                            j35 = 4672924418048L;
                        } else {
                            j35 = 2336462209024L;
                        }
                        j13 |= j35;
                    }
                    if (z16) {
                        i36 = 0;
                    } else {
                        i36 = 4;
                    }
                    i14 = i36;
                } else {
                    z16 = false;
                    z18 = false;
                    i14 = 0;
                }
                j15 = j13 & 260;
                if (j15 != 0) {
                    if (z13) {
                        z19 = z17;
                    } else {
                        z19 = false;
                    }
                    if (j15 != 0) {
                        if (z19) {
                            j34 = 1099528404992L;
                        } else {
                            j34 = 549764202496L;
                        }
                        j13 |= j34;
                    }
                    if (z19) {
                        i35 = 0;
                    } else {
                        i35 = 4;
                    }
                    i15 = i35;
                } else {
                    i15 = 0;
                    z19 = false;
                }
                j16 = j13 & 388;
                if (j16 != 0) {
                    if (!z13) {
                        zIsEmpty2 = false;
                    }
                    if (!z13) {
                        z15 = false;
                    }
                    if (j16 != 0) {
                        if (zIsEmpty2) {
                            j33 = 67109888;
                        } else {
                            j33 = 33554944;
                        }
                        j13 |= j33;
                    }
                    if ((j13 & 388) != 0) {
                        if (z15) {
                            j13 |= 4503599627370496L;
                            j32 = 4;
                        } else {
                            j13 |= 2251799813685248L;
                            j32 = 2;
                        }
                        j11 |= j32;
                    }
                    if (z15) {
                        i34 = 0;
                    } else {
                        i34 = 4;
                    }
                    j17 = j11;
                    i16 = i34;
                } else {
                    j17 = j11;
                    i16 = 0;
                    zIsEmpty2 = false;
                    z15 = false;
                }
                j18 = j13 & 258;
                if (j18 != 0) {
                    if (!z12) {
                        z14 = false;
                    }
                    if (j18 != 0) {
                        if (z14) {
                            j31 = 17592186109952L;
                        } else {
                            j31 = 8796093054976L;
                        }
                        j13 |= j31;
                    }
                    if (z14) {
                        i17 = 0;
                    } else {
                        i17 = 4;
                    }
                } else {
                    i17 = 0;
                    z14 = false;
                }
                if ((j13 & 273) != 0) {
                    if (!z10) {
                        url = "";
                    }
                    str12 = url;
                } else {
                    str12 = null;
                }
                if ((j13 & 260) != 0) {
                    if (z19) {
                        str20 = str10;
                    } else {
                        str20 = null;
                    }
                    str13 = str20;
                } else {
                    str13 = null;
                }
                if ((j13 & 17609365917696L) == 0) {
                    if ((j13 & 17609365913600L) != 0) {
                        if (item != null) {
                            str5 = item.getmName();
                        }
                        if ((j13 & 17179869184L) != 0) {
                            zIsEmpty = TextUtils.isEmpty(str5);
                        }
                    }
                    j19 = j13 & 4096;
                    if (j19 == 0) {
                    }
                    if (item != null) {
                        cta = item.getCta();
                    }
                    if (j19 != 0) {
                        if (cta != null) {
                            label = cta.getLabel();
                        }
                        z20 = !TextUtils.isEmpty(label);
                    } else {
                        z20 = false;
                    }
                    if ((j17 & 1) != 0) {
                        if (cta != null) {
                            imageUrl2 = cta.getImageUrl();
                        }
                        z21 = !TextUtils.isEmpty(imageUrl2);
                        str14 = label;
                    } else {
                        str14 = label;
                        z21 = false;
                    }
                } else {
                    if ((j13 & 17609365913600L) != 0) {
                        if (item != null) {
                            str5 = item.getmName();
                        }
                        if ((j13 & 17179869184L) != 0) {
                            zIsEmpty = TextUtils.isEmpty(str5);
                        }
                    }
                    j19 = j13 & 4096;
                    if (j19 == 0) {
                    }
                    if (item != null) {
                        cta = item.getCta();
                    }
                    if (j19 != 0) {
                        if (cta != null) {
                            label = cta.getLabel();
                        }
                        z20 = !TextUtils.isEmpty(label);
                    } else {
                        z20 = false;
                    }
                    if ((j17 & 1) != 0) {
                        if (cta != null) {
                            imageUrl2 = cta.getImageUrl();
                        }
                        z21 = !TextUtils.isEmpty(imageUrl2);
                        str14 = label;
                    } else {
                        str14 = label;
                        z21 = false;
                    }
                }
                if ((j13 & 322) != 0) {
                    str4 = null;
                } else {
                    str4 = null;
                }
                j20 = j13 & 388;
                if (j20 != 0) {
                    if (!z15) {
                        str9 = null;
                    }
                    str15 = str9;
                } else {
                    str15 = null;
                }
                if ((j13 & 1024) != 0) {
                    z17 = !TextUtils.isEmpty(str10);
                }
                if ((j13 & 67108864) != 0) {
                    if (item2 != null) {
                        cta2 = item2.getCta();
                    }
                    if (cta2 != null) {
                        label2 = cta2.getLabel();
                    }
                    z22 = !TextUtils.isEmpty(label2);
                } else {
                    z22 = false;
                }
                str16 = str4;
                str17 = label2;
                if (j20 != 0) {
                    if (!zIsEmpty2) {
                        z17 = false;
                    }
                    if (!zIsEmpty2) {
                        z22 = false;
                    }
                    if (j20 != 0) {
                        if (z22) {
                            j30 = 70368748371968L;
                        } else {
                            j30 = 35184374185984L;
                        }
                        j13 |= j30;
                    }
                    if (z17) {
                        i32 = 0;
                    } else {
                        i32 = 8;
                    }
                    if (z22) {
                        i33 = 0;
                    } else {
                        i33 = 8;
                    }
                    i18 = i32;
                    i19 = i33;
                } else {
                    i18 = 0;
                    i19 = 0;
                    z22 = false;
                }
                j21 = j13 & 322;
                if (j21 != 0) {
                    if (!z18) {
                        z20 = false;
                    }
                    if (z18) {
                        z24 = z21;
                    } else {
                        z24 = false;
                    }
                    if (j21 != 0) {
                        if (z20) {
                            j29 = 288230380446679040L;
                        } else {
                            j29 = 144115190223339520L;
                        }
                        j13 |= j29;
                    }
                    if ((j13 & 322) != 0) {
                        if (z24) {
                            j28 = 72057594037927936L;
                        } else {
                            j28 = 36028797018963968L;
                        }
                        j13 |= j28;
                    }
                    if (z20) {
                        i30 = 0;
                    } else {
                        i30 = 8;
                    }
                    if (z24) {
                        i31 = 0;
                    } else {
                        i31 = 8;
                    }
                    i21 = i31;
                    i20 = i30;
                } else {
                    i20 = 0;
                    z20 = false;
                    i21 = 0;
                }
                if ((j13 & 134217728) != 0) {
                    zIsEmpty = false;
                } else {
                    zIsEmpty = false;
                }
                if ((j13 & 258) != 0) {
                    if (!z14) {
                        str5 = null;
                    }
                    str18 = str5;
                } else {
                    str18 = null;
                }
                j22 = j13 & 322;
                if (j22 != 0) {
                    if (z11) {
                        zIsEmpty = true;
                    }
                    if (j22 != 0) {
                        if (zIsEmpty) {
                            j27 = 281474976710656L;
                        } else {
                            j27 = 140737488355328L;
                        }
                        j13 |= j27;
                    }
                    if (zIsEmpty) {
                        i29 = 4;
                    } else {
                        i29 = 0;
                    }
                    i22 = i29;
                } else {
                    i22 = 0;
                }
                if ((j13 & 288230376151711744L) != 0) {
                    if (item != null) {
                        cta = item.getCta();
                    }
                    if (cta != null) {
                        imageUrl2 = cta.getImageUrl();
                    }
                    z21 = !TextUtils.isEmpty(imageUrl2);
                }
                if ((j13 & 4194304) != 0) {
                    if (item2 != null) {
                        cta2 = item2.getCta();
                    }
                    if (cta2 != null) {
                        imageUrl3 = cta2.getImageUrl();
                    }
                    z23 = !TextUtils.isEmpty(imageUrl3);
                } else {
                    z23 = false;
                }
                j23 = j13 & 388;
                if (j23 != 0) {
                    if (!z22) {
                        z23 = false;
                    }
                    if (j23 != 0) {
                        if (z23) {
                            j26 = 1125899906842624L;
                        } else {
                            j26 = 562949953421312L;
                        }
                        j13 |= j26;
                    }
                    if (z23) {
                        i28 = 0;
                    } else {
                        i28 = 8;
                    }
                    i23 = i28;
                } else {
                    i23 = 0;
                }
                j24 = j13 & 322;
                if (j24 != 0) {
                    if (!z20) {
                        z21 = false;
                    }
                    if (j24 != 0) {
                        if (z21) {
                            j25 = 262144;
                        } else {
                            j25 = 131072;
                        }
                        j13 |= j25;
                    }
                    if (z21) {
                        i27 = 0;
                    } else {
                        i27 = 8;
                    }
                    i24 = i27;
                } else {
                    i24 = 0;
                }
                if ((j13 & 256) != 0) {
                    this.cashbackOverlay.setOnClickListener(this.mCallback21);
                    this.cashbackRefreshOverlay.setOnClickListener(this.mCallback22);
                    this.expiryOverlay.setOnClickListener(this.mCallback23);
                    this.expiryRefreshOverlay.setOnClickListener(this.mCallback24);
                }
                if ((j13 & 260) != 0) {
                    this.cashbackOverlay.setVisibility(i13);
                    cozkde5.XbU7b.osx7Pl0E(this.cashbackPointsRefresh, str17);
                    AppCompatTextView appCompatTextView13 = this.cashbackPointsRefresh;
                    RecoWidgetViewBindings.setSubtitleColor(appCompatTextView13, str11, VI3TfJlk.getColorFromResource(appCompatTextView13, R.color.blue), 0, false, null, false);
                    cozkde5.XbU7b.osx7Pl0E(this.cashbackPointsText, str13);
                    this.cashbackPointsText.setVisibility(i15);
                    i25 = 4;
                    if (VI3TfJlk.getBuildSdkInt() >= 4) {
                        this.cashbackRefreshOverlay.setContentDescription(str17);
                    }
                } else {
                    i25 = 4;
                }
                if ((j13 & 388) != 0) {
                    CommonAccessibilityBindings.setAccessibilityItemContentDescription(this.cashbackOverlay, item2, str7, null);
                    this.cashbackPointsRefresh.setVisibility(i19);
                    this.cashbackPointsRefreshIcon.setVisibility(i23);
                    cozkde5.XbU7b.osx7Pl0E(this.cashbackPointsValue, str15);
                    this.cashbackPointsValue.setVisibility(i16);
                    this.cashbackRefreshOverlay.setVisibility(i18);
                }
                if ((j13 & 276) != 0) {
                    i26 = i12;
                    ClickableRVChildViewHolder.setImageUrl(this.cashbackPointsRefreshIcon, imageUrl3, 0, false, false, 0, null, false, customAction3, true);
                    AppCompatTextView appCompatTextView14 = this.cashbackPointsText;
                    customAction = customAction3;
                    RecoWidgetViewBindings.setSubtitleColor(appCompatTextView14, str8, VI3TfJlk.getColorFromResource(appCompatTextView14, R.color.title_color_regular), VI3TfJlk.getColorFromResource(this.cashbackPointsText, R.color.title_color_dark), false, customAction, false);
                } else {
                    i26 = i12;
                    customAction = customAction3;
                }
                if ((j13 & 272) != 0) {
                    CommonTextBindings.setTitleTextThemeWithoutFontChange(this.cashbackPointsValue, customAction);
                    CommonTextBindings.setTitleTextThemeWithoutFontChange(this.expiryPointsValue, customAction);
                    CommonTextBindings.setTitleTextThemeWithoutFontChange(this.viewName, customAction);
                }
                if ((j13 & 289) != 0) {
                    CommonAccessibilityBindings.setAccessibilityTitleContentDescription(this.clParent, view, str);
                    this.emptyView.setVisibility(i10);
                    this.impressionLogic.setVisibility(i10);
                    cozkde5.XbU7b.osx7Pl0E(this.viewName, str);
                    this.viewName.setVisibility(i10);
                    CommonAccessibilityBindings.setTitleContentDescription(this.viewName, str);
                }
                if ((j13 & 322) != 0) {
                    this.divider.setVisibility(i22);
                    CommonAccessibilityBindings.setAccessibilityItemContentDescription(this.expiryOverlay, item, str3, null);
                    this.expiryPointsRefresh.setVisibility(i20);
                    this.expiryPointsRefreshIcon.setVisibility(i24);
                    cozkde5.XbU7b.osx7Pl0E(this.expiryPointsValue, str16);
                    this.expiryPointsValue.setVisibility(i14);
                    this.expiryRefreshOverlay.setVisibility(i21);
                }
                if ((j13 & 258) != 0) {
                    this.expiryOverlay.setVisibility(i26);
                    str19 = str14;
                    cozkde5.XbU7b.osx7Pl0E(this.expiryPointsRefresh, str19);
                    AppCompatTextView appCompatTextView15 = this.expiryPointsRefresh;
                    RecoWidgetViewBindings.setSubtitleColor(appCompatTextView15, labelTextColor, VI3TfJlk.getColorFromResource(appCompatTextView15, R.color.blue), 0, false, null, false);
                    cozkde5.XbU7b.osx7Pl0E(this.expiryPointsText, str18);
                    this.expiryPointsText.setVisibility(i17);
                    if (VI3TfJlk.getBuildSdkInt() >= i25) {
                        this.expiryRefreshOverlay.setContentDescription(str19);
                    }
                }
                if ((j13 & 274) != 0) {
                    customAction2 = customAction;
                    ClickableRVChildViewHolder.setImageUrl(this.expiryPointsRefreshIcon, imageUrl2, 0, false, false, 0, null, false, customAction2, true);
                    AppCompatTextView appCompatTextView16 = this.expiryPointsText;
                    RecoWidgetViewBindings.setSubtitleColor(appCompatTextView16, str6, VI3TfJlk.getColorFromResource(appCompatTextView16, R.color.title_color_regular), VI3TfJlk.getColorFromResource(this.expiryPointsText, R.color.title_color_dark), false, customAction2, false);
                } else {
                    customAction2 = customAction;
                }
                if ((j13 & 257) != 0) {
                    if (VI3TfJlk.getBuildSdkInt() >= i25) {
                        this.viewTabImage.setContentDescription(str2);
                    }
                    this.viewTabImage.setVisibility(i11);
                }
                if ((j13 & 273) != 0) {
                    ClickableRVChildViewHolder.setImageUrl(this.viewTabImage, imageUrl, 0, false, true, 0, null, false, customAction2, false);
                    CommonColorBindings.setDarkForegroundWithUrlAction(this.viewTabImage, str12, customAction2);
                }
            }
            j12 = 64;
            str3 = null;
            z11 = false;
            str4 = null;
            str5 = null;
            i12 = 0;
            str6 = null;
            z12 = false;
            cta = null;
            imageUrl2 = null;
            label = null;
            labelTextColor = null;
            if ((j10 & 404) != 0) {
                if ((j10 & 276) != 0) {
                    if (item2 != null) {
                        layout = item2.getLayout();
                        cta3 = item2.getCta();
                    } else {
                        layout = null;
                        cta3 = null;
                    }
                    if (layout != null) {
                        textColor = layout.getTextColor();
                    } else {
                        textColor = null;
                    }
                    if (cta3 != null) {
                        imageUrl4 = cta3.getImageUrl();
                    } else {
                        imageUrl4 = null;
                    }
                    if ((j10 & 260) == 0) {
                    }
                    if ((j10 & 388) != 0) {
                        if (item2 != null) {
                            String str211 = item2.getmTitle();
                            long j45 = j10;
                            str21 = item2.getmName();
                            j13 = j45;
                            str22 = str211;
                        } else {
                            j13 = j10;
                            str21 = null;
                            str22 = null;
                        }
                        if (item2 != null) {
                            z25 = true;
                        } else {
                            z25 = false;
                        }
                        if ((j13 & 260) != 0) {
                            if (z25) {
                                j13 |= 18014398509481984L;
                                j11 |= 4096;
                            } else {
                                j13 |= 9007199254740992L;
                                j11 |= 2048;
                            }
                        }
                        if ((j13 & 388) != 0) {
                            if (z25) {
                                j13 |= 1152921504606846976L;
                                j11 |= 256;
                            } else {
                                j13 |= 576460752303423488L;
                                j11 |= 128;
                            }
                        }
                        z13 = z25;
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append(str22);
                        j37 = j11;
                        sb4.append(" ");
                        str23 = sb4.toString() + str21;
                        if ((j13 & 260) != 0) {
                            if (z13) {
                                i37 = 0;
                            } else {
                                i37 = 8;
                            }
                            ItemCTA itemCTA3 = cta3;
                            str10 = str21;
                            str7 = str23;
                            str8 = textColor;
                            str9 = str22;
                            i13 = i37;
                            j11 = j37;
                            str11 = labelTextColor2;
                            imageUrl3 = imageUrl4;
                            cta2 = itemCTA3;
                        } else {
                            j11 = j37;
                            str11 = labelTextColor2;
                            imageUrl3 = imageUrl4;
                            cta2 = cta3;
                            str10 = str21;
                            str7 = str23;
                            str8 = textColor;
                            str9 = str22;
                            i13 = 0;
                        }
                    } else {
                        j13 = j10;
                        str8 = textColor;
                        str11 = labelTextColor2;
                        str7 = null;
                        i13 = 0;
                        str9 = null;
                        z13 = false;
                        imageUrl3 = imageUrl4;
                        cta2 = cta3;
                        str10 = null;
                    }
                } else {
                    textColor = null;
                    cta3 = null;
                    imageUrl4 = null;
                }
                label2 = null;
                labelTextColor2 = null;
                if ((j10 & 388) != 0) {
                    if (item2 != null) {
                        String str212 = item2.getmTitle();
                        long j46 = j10;
                        str21 = item2.getmName();
                        j13 = j46;
                        str22 = str212;
                    } else {
                        j13 = j10;
                        str21 = null;
                        str22 = null;
                    }
                    if (item2 != null) {
                        z25 = true;
                    } else {
                        z25 = false;
                    }
                    if ((j13 & 260) != 0) {
                        if (z25) {
                            j13 |= 18014398509481984L;
                            j11 |= 4096;
                        } else {
                            j13 |= 9007199254740992L;
                            j11 |= 2048;
                        }
                    }
                    if ((j13 & 388) != 0) {
                        if (z25) {
                            j13 |= 1152921504606846976L;
                            j11 |= 256;
                        } else {
                            j13 |= 576460752303423488L;
                            j11 |= 128;
                        }
                    }
                    z13 = z25;
                    StringBuilder sb5 = new StringBuilder();
                    sb5.append(str22);
                    j37 = j11;
                    sb5.append(" ");
                    str23 = sb5.toString() + str21;
                    if ((j13 & 260) != 0) {
                        if (z13) {
                            i37 = 0;
                        } else {
                            i37 = 8;
                        }
                        ItemCTA itemCTA4 = cta3;
                        str10 = str21;
                        str7 = str23;
                        str8 = textColor;
                        str9 = str22;
                        i13 = i37;
                        j11 = j37;
                        str11 = labelTextColor2;
                        imageUrl3 = imageUrl4;
                        cta2 = itemCTA4;
                    } else {
                        j11 = j37;
                        str11 = labelTextColor2;
                        imageUrl3 = imageUrl4;
                        cta2 = cta3;
                        str10 = str21;
                        str7 = str23;
                        str8 = textColor;
                        str9 = str22;
                        i13 = 0;
                    }
                } else {
                    j13 = j10;
                    str8 = textColor;
                    str11 = labelTextColor2;
                    str7 = null;
                    i13 = 0;
                    str9 = null;
                    z13 = false;
                    imageUrl3 = imageUrl4;
                    cta2 = cta3;
                    str10 = null;
                }
            } else {
                j13 = j10;
                str7 = null;
                str8 = null;
                i13 = 0;
                str9 = null;
                str10 = null;
                cta2 = null;
                label2 = null;
                imageUrl3 = null;
                z13 = false;
                str11 = null;
            }
            if ((j11 & 16) != 0) {
                if (item != null) {
                    str5 = item.getmName();
                }
                zIsEmpty = TextUtils.isEmpty(str5);
                z14 = !zIsEmpty;
            } else {
                zIsEmpty = false;
                z14 = false;
            }
            if ((j11 & j12) != 0) {
                url = null;
            } else {
                url = null;
            }
            if ((j13 & 1152921504606846976L) == 0) {
                zIsEmpty2 = TextUtils.isEmpty(str9);
                if ((j11 & 256) != 0) {
                }
            } else {
                zIsEmpty2 = TextUtils.isEmpty(str9);
                if ((j11 & 256) != 0) {
                }
            }
            if ((j13 & 1209008128) != 0) {
                zIsEmpty3 = TextUtils.isEmpty(str4);
                if ((j13 & 134217728) != 0) {
                    if (zIsEmpty3) {
                        j36 = 17179869184L;
                    } else {
                        j36 = 8589934592L;
                    }
                    j13 |= j36;
                }
                if ((j13 & 1073741824) != 0) {
                }
                if ((j13 & 18014398509481984L) != 0) {
                    z17 = !TextUtils.isEmpty(str10);
                } else {
                    z17 = false;
                }
                j14 = j13 & 322;
                if (j14 != 0) {
                    if (z12) {
                        z18 = zIsEmpty3;
                    } else {
                        z18 = false;
                    }
                    if (!z12) {
                        z16 = false;
                    }
                    if (j14 != 0) {
                        if (z18) {
                            j13 |= 4096;
                            j11 |= 1;
                        } else {
                            j13 |= -9223372036854773760L;
                        }
                    }
                    if ((j13 & 322) != 0) {
                        if (z16) {
                            j35 = 4672924418048L;
                        } else {
                            j35 = 2336462209024L;
                        }
                        j13 |= j35;
                    }
                    if (z16) {
                        i36 = 0;
                    } else {
                        i36 = 4;
                    }
                    i14 = i36;
                } else {
                    z16 = false;
                    z18 = false;
                    i14 = 0;
                }
                j15 = j13 & 260;
                if (j15 != 0) {
                    if (z13) {
                        z19 = z17;
                    } else {
                        z19 = false;
                    }
                    if (j15 != 0) {
                        if (z19) {
                            j34 = 1099528404992L;
                        } else {
                            j34 = 549764202496L;
                        }
                        j13 |= j34;
                    }
                    if (z19) {
                        i35 = 0;
                    } else {
                        i35 = 4;
                    }
                    i15 = i35;
                } else {
                    i15 = 0;
                    z19 = false;
                }
                j16 = j13 & 388;
                if (j16 != 0) {
                    if (!z13) {
                        zIsEmpty2 = false;
                    }
                    if (!z13) {
                        z15 = false;
                    }
                    if (j16 != 0) {
                        if (zIsEmpty2) {
                            j33 = 67109888;
                        } else {
                            j33 = 33554944;
                        }
                        j13 |= j33;
                    }
                    if ((j13 & 388) != 0) {
                        if (z15) {
                            j13 |= 4503599627370496L;
                            j32 = 4;
                        } else {
                            j13 |= 2251799813685248L;
                            j32 = 2;
                        }
                        j11 |= j32;
                    }
                    if (z15) {
                        i34 = 0;
                    } else {
                        i34 = 4;
                    }
                    j17 = j11;
                    i16 = i34;
                } else {
                    j17 = j11;
                    i16 = 0;
                    zIsEmpty2 = false;
                    z15 = false;
                }
                j18 = j13 & 258;
                if (j18 != 0) {
                    if (!z12) {
                        z14 = false;
                    }
                    if (j18 != 0) {
                        if (z14) {
                            j31 = 17592186109952L;
                        } else {
                            j31 = 8796093054976L;
                        }
                        j13 |= j31;
                    }
                    if (z14) {
                        i17 = 0;
                    } else {
                        i17 = 4;
                    }
                } else {
                    i17 = 0;
                    z14 = false;
                }
                if ((j13 & 273) != 0) {
                    if (!z10) {
                        url = "";
                    }
                    str12 = url;
                } else {
                    str12 = null;
                }
                if ((j13 & 260) != 0) {
                    if (z19) {
                        str20 = str10;
                    } else {
                        str20 = null;
                    }
                    str13 = str20;
                } else {
                    str13 = null;
                }
                if ((j13 & 17609365917696L) == 0) {
                    if ((j13 & 17609365913600L) != 0) {
                        if (item != null) {
                            str5 = item.getmName();
                        }
                        if ((j13 & 17179869184L) != 0) {
                            zIsEmpty = TextUtils.isEmpty(str5);
                        }
                    }
                    j19 = j13 & 4096;
                    if (j19 == 0) {
                    }
                    if (item != null) {
                        cta = item.getCta();
                    }
                    if (j19 != 0) {
                        if (cta != null) {
                            label = cta.getLabel();
                        }
                        z20 = !TextUtils.isEmpty(label);
                    } else {
                        z20 = false;
                    }
                    if ((j17 & 1) != 0) {
                        if (cta != null) {
                            imageUrl2 = cta.getImageUrl();
                        }
                        z21 = !TextUtils.isEmpty(imageUrl2);
                        str14 = label;
                    } else {
                        str14 = label;
                        z21 = false;
                    }
                } else {
                    if ((j13 & 17609365913600L) != 0) {
                        if (item != null) {
                            str5 = item.getmName();
                        }
                        if ((j13 & 17179869184L) != 0) {
                            zIsEmpty = TextUtils.isEmpty(str5);
                        }
                    }
                    j19 = j13 & 4096;
                    if (j19 == 0) {
                    }
                    if (item != null) {
                        cta = item.getCta();
                    }
                    if (j19 != 0) {
                        if (cta != null) {
                            label = cta.getLabel();
                        }
                        z20 = !TextUtils.isEmpty(label);
                    } else {
                        z20 = false;
                    }
                    if ((j17 & 1) != 0) {
                        if (cta != null) {
                            imageUrl2 = cta.getImageUrl();
                        }
                        z21 = !TextUtils.isEmpty(imageUrl2);
                        str14 = label;
                    } else {
                        str14 = label;
                        z21 = false;
                    }
                }
                if ((j13 & 322) != 0) {
                    str4 = null;
                } else {
                    str4 = null;
                }
                j20 = j13 & 388;
                if (j20 != 0) {
                    if (!z15) {
                        str9 = null;
                    }
                    str15 = str9;
                } else {
                    str15 = null;
                }
                if ((j13 & 1024) != 0) {
                    z17 = !TextUtils.isEmpty(str10);
                }
                if ((j13 & 67108864) != 0) {
                    if (item2 != null) {
                        cta2 = item2.getCta();
                    }
                    if (cta2 != null) {
                        label2 = cta2.getLabel();
                    }
                    z22 = !TextUtils.isEmpty(label2);
                } else {
                    z22 = false;
                }
                str16 = str4;
                str17 = label2;
                if (j20 != 0) {
                    if (!zIsEmpty2) {
                        z17 = false;
                    }
                    if (!zIsEmpty2) {
                        z22 = false;
                    }
                    if (j20 != 0) {
                        if (z22) {
                            j30 = 70368748371968L;
                        } else {
                            j30 = 35184374185984L;
                        }
                        j13 |= j30;
                    }
                    if (z17) {
                        i32 = 0;
                    } else {
                        i32 = 8;
                    }
                    if (z22) {
                        i33 = 0;
                    } else {
                        i33 = 8;
                    }
                    i18 = i32;
                    i19 = i33;
                } else {
                    i18 = 0;
                    i19 = 0;
                    z22 = false;
                }
                j21 = j13 & 322;
                if (j21 != 0) {
                    if (!z18) {
                        z20 = false;
                    }
                    if (z18) {
                        z24 = z21;
                    } else {
                        z24 = false;
                    }
                    if (j21 != 0) {
                        if (z20) {
                            j29 = 288230380446679040L;
                        } else {
                            j29 = 144115190223339520L;
                        }
                        j13 |= j29;
                    }
                    if ((j13 & 322) != 0) {
                        if (z24) {
                            j28 = 72057594037927936L;
                        } else {
                            j28 = 36028797018963968L;
                        }
                        j13 |= j28;
                    }
                    if (z20) {
                        i30 = 0;
                    } else {
                        i30 = 8;
                    }
                    if (z24) {
                        i31 = 0;
                    } else {
                        i31 = 8;
                    }
                    i21 = i31;
                    i20 = i30;
                } else {
                    i20 = 0;
                    z20 = false;
                    i21 = 0;
                }
                if ((j13 & 134217728) != 0) {
                    zIsEmpty = false;
                } else {
                    zIsEmpty = false;
                }
                if ((j13 & 258) != 0) {
                    if (!z14) {
                        str5 = null;
                    }
                    str18 = str5;
                } else {
                    str18 = null;
                }
                j22 = j13 & 322;
                if (j22 != 0) {
                    if (z11) {
                        zIsEmpty = true;
                    }
                    if (j22 != 0) {
                        if (zIsEmpty) {
                            j27 = 281474976710656L;
                        } else {
                            j27 = 140737488355328L;
                        }
                        j13 |= j27;
                    }
                    if (zIsEmpty) {
                        i29 = 4;
                    } else {
                        i29 = 0;
                    }
                    i22 = i29;
                } else {
                    i22 = 0;
                }
                if ((j13 & 288230376151711744L) != 0) {
                    if (item != null) {
                        cta = item.getCta();
                    }
                    if (cta != null) {
                        imageUrl2 = cta.getImageUrl();
                    }
                    z21 = !TextUtils.isEmpty(imageUrl2);
                }
                if ((j13 & 4194304) != 0) {
                    if (item2 != null) {
                        cta2 = item2.getCta();
                    }
                    if (cta2 != null) {
                        imageUrl3 = cta2.getImageUrl();
                    }
                    z23 = !TextUtils.isEmpty(imageUrl3);
                } else {
                    z23 = false;
                }
                j23 = j13 & 388;
                if (j23 != 0) {
                    if (!z22) {
                        z23 = false;
                    }
                    if (j23 != 0) {
                        if (z23) {
                            j26 = 1125899906842624L;
                        } else {
                            j26 = 562949953421312L;
                        }
                        j13 |= j26;
                    }
                    if (z23) {
                        i28 = 0;
                    } else {
                        i28 = 8;
                    }
                    i23 = i28;
                } else {
                    i23 = 0;
                }
                j24 = j13 & 322;
                if (j24 != 0) {
                    if (!z20) {
                        z21 = false;
                    }
                    if (j24 != 0) {
                        if (z21) {
                            j25 = 262144;
                        } else {
                            j25 = 131072;
                        }
                        j13 |= j25;
                    }
                    if (z21) {
                        i27 = 0;
                    } else {
                        i27 = 8;
                    }
                    i24 = i27;
                } else {
                    i24 = 0;
                }
                if ((j13 & 256) != 0) {
                    this.cashbackOverlay.setOnClickListener(this.mCallback21);
                    this.cashbackRefreshOverlay.setOnClickListener(this.mCallback22);
                    this.expiryOverlay.setOnClickListener(this.mCallback23);
                    this.expiryRefreshOverlay.setOnClickListener(this.mCallback24);
                }
                if ((j13 & 260) != 0) {
                    this.cashbackOverlay.setVisibility(i13);
                    cozkde5.XbU7b.osx7Pl0E(this.cashbackPointsRefresh, str17);
                    AppCompatTextView appCompatTextView17 = this.cashbackPointsRefresh;
                    RecoWidgetViewBindings.setSubtitleColor(appCompatTextView17, str11, VI3TfJlk.getColorFromResource(appCompatTextView17, R.color.blue), 0, false, null, false);
                    cozkde5.XbU7b.osx7Pl0E(this.cashbackPointsText, str13);
                    this.cashbackPointsText.setVisibility(i15);
                    i25 = 4;
                    if (VI3TfJlk.getBuildSdkInt() >= 4) {
                        this.cashbackRefreshOverlay.setContentDescription(str17);
                    }
                } else {
                    i25 = 4;
                }
                if ((j13 & 388) != 0) {
                    CommonAccessibilityBindings.setAccessibilityItemContentDescription(this.cashbackOverlay, item2, str7, null);
                    this.cashbackPointsRefresh.setVisibility(i19);
                    this.cashbackPointsRefreshIcon.setVisibility(i23);
                    cozkde5.XbU7b.osx7Pl0E(this.cashbackPointsValue, str15);
                    this.cashbackPointsValue.setVisibility(i16);
                    this.cashbackRefreshOverlay.setVisibility(i18);
                }
                if ((j13 & 276) != 0) {
                    i26 = i12;
                    ClickableRVChildViewHolder.setImageUrl(this.cashbackPointsRefreshIcon, imageUrl3, 0, false, false, 0, null, false, customAction3, true);
                    AppCompatTextView appCompatTextView18 = this.cashbackPointsText;
                    customAction = customAction3;
                    RecoWidgetViewBindings.setSubtitleColor(appCompatTextView18, str8, VI3TfJlk.getColorFromResource(appCompatTextView18, R.color.title_color_regular), VI3TfJlk.getColorFromResource(this.cashbackPointsText, R.color.title_color_dark), false, customAction, false);
                } else {
                    i26 = i12;
                    customAction = customAction3;
                }
                if ((j13 & 272) != 0) {
                    CommonTextBindings.setTitleTextThemeWithoutFontChange(this.cashbackPointsValue, customAction);
                    CommonTextBindings.setTitleTextThemeWithoutFontChange(this.expiryPointsValue, customAction);
                    CommonTextBindings.setTitleTextThemeWithoutFontChange(this.viewName, customAction);
                }
                if ((j13 & 289) != 0) {
                    CommonAccessibilityBindings.setAccessibilityTitleContentDescription(this.clParent, view, str);
                    this.emptyView.setVisibility(i10);
                    this.impressionLogic.setVisibility(i10);
                    cozkde5.XbU7b.osx7Pl0E(this.viewName, str);
                    this.viewName.setVisibility(i10);
                    CommonAccessibilityBindings.setTitleContentDescription(this.viewName, str);
                }
                if ((j13 & 322) != 0) {
                    this.divider.setVisibility(i22);
                    CommonAccessibilityBindings.setAccessibilityItemContentDescription(this.expiryOverlay, item, str3, null);
                    this.expiryPointsRefresh.setVisibility(i20);
                    this.expiryPointsRefreshIcon.setVisibility(i24);
                    cozkde5.XbU7b.osx7Pl0E(this.expiryPointsValue, str16);
                    this.expiryPointsValue.setVisibility(i14);
                    this.expiryRefreshOverlay.setVisibility(i21);
                }
                if ((j13 & 258) != 0) {
                    this.expiryOverlay.setVisibility(i26);
                    str19 = str14;
                    cozkde5.XbU7b.osx7Pl0E(this.expiryPointsRefresh, str19);
                    AppCompatTextView appCompatTextView19 = this.expiryPointsRefresh;
                    RecoWidgetViewBindings.setSubtitleColor(appCompatTextView19, labelTextColor, VI3TfJlk.getColorFromResource(appCompatTextView19, R.color.blue), 0, false, null, false);
                    cozkde5.XbU7b.osx7Pl0E(this.expiryPointsText, str18);
                    this.expiryPointsText.setVisibility(i17);
                    if (VI3TfJlk.getBuildSdkInt() >= i25) {
                        this.expiryRefreshOverlay.setContentDescription(str19);
                    }
                }
                if ((j13 & 274) != 0) {
                    customAction2 = customAction;
                    ClickableRVChildViewHolder.setImageUrl(this.expiryPointsRefreshIcon, imageUrl2, 0, false, false, 0, null, false, customAction2, true);
                    AppCompatTextView appCompatTextView110 = this.expiryPointsText;
                    RecoWidgetViewBindings.setSubtitleColor(appCompatTextView110, str6, VI3TfJlk.getColorFromResource(appCompatTextView110, R.color.title_color_regular), VI3TfJlk.getColorFromResource(this.expiryPointsText, R.color.title_color_dark), false, customAction2, false);
                } else {
                    customAction2 = customAction;
                }
                if ((j13 & 257) != 0) {
                    if (VI3TfJlk.getBuildSdkInt() >= i25) {
                        this.viewTabImage.setContentDescription(str2);
                    }
                    this.viewTabImage.setVisibility(i11);
                }
                if ((j13 & 273) != 0) {
                    ClickableRVChildViewHolder.setImageUrl(this.viewTabImage, imageUrl, 0, false, true, 0, null, false, customAction2, false);
                    CommonColorBindings.setDarkForegroundWithUrlAction(this.viewTabImage, str12, customAction2);
                }
            }
            zIsEmpty3 = false;
            if ((j13 & 18014398509481984L) != 0) {
                z17 = !TextUtils.isEmpty(str10);
            } else {
                z17 = false;
            }
            j14 = j13 & 322;
            if (j14 != 0) {
                if (z12) {
                    z18 = zIsEmpty3;
                } else {
                    z18 = false;
                }
                if (!z12) {
                    z16 = false;
                }
                if (j14 != 0) {
                    if (z18) {
                        j13 |= 4096;
                        j11 |= 1;
                    } else {
                        j13 |= -9223372036854773760L;
                    }
                }
                if ((j13 & 322) != 0) {
                    if (z16) {
                        j35 = 4672924418048L;
                    } else {
                        j35 = 2336462209024L;
                    }
                    j13 |= j35;
                }
                if (z16) {
                    i36 = 0;
                } else {
                    i36 = 4;
                }
                i14 = i36;
            } else {
                z16 = false;
                z18 = false;
                i14 = 0;
            }
            j15 = j13 & 260;
            if (j15 != 0) {
                if (z13) {
                    z19 = z17;
                } else {
                    z19 = false;
                }
                if (j15 != 0) {
                    if (z19) {
                        j34 = 1099528404992L;
                    } else {
                        j34 = 549764202496L;
                    }
                    j13 |= j34;
                }
                if (z19) {
                    i35 = 0;
                } else {
                    i35 = 4;
                }
                i15 = i35;
            } else {
                i15 = 0;
                z19 = false;
            }
            j16 = j13 & 388;
            if (j16 != 0) {
                if (!z13) {
                    zIsEmpty2 = false;
                }
                if (!z13) {
                    z15 = false;
                }
                if (j16 != 0) {
                    if (zIsEmpty2) {
                        j33 = 67109888;
                    } else {
                        j33 = 33554944;
                    }
                    j13 |= j33;
                }
                if ((j13 & 388) != 0) {
                    if (z15) {
                        j13 |= 4503599627370496L;
                        j32 = 4;
                    } else {
                        j13 |= 2251799813685248L;
                        j32 = 2;
                    }
                    j11 |= j32;
                }
                if (z15) {
                    i34 = 0;
                } else {
                    i34 = 4;
                }
                j17 = j11;
                i16 = i34;
            } else {
                j17 = j11;
                i16 = 0;
                zIsEmpty2 = false;
                z15 = false;
            }
            j18 = j13 & 258;
            if (j18 != 0) {
                if (!z12) {
                    z14 = false;
                }
                if (j18 != 0) {
                    if (z14) {
                        j31 = 17592186109952L;
                    } else {
                        j31 = 8796093054976L;
                    }
                    j13 |= j31;
                }
                if (z14) {
                    i17 = 0;
                } else {
                    i17 = 4;
                }
            } else {
                i17 = 0;
                z14 = false;
            }
            if ((j13 & 273) != 0) {
                if (!z10) {
                    url = "";
                }
                str12 = url;
            } else {
                str12 = null;
            }
            if ((j13 & 260) != 0) {
                if (z19) {
                    str20 = str10;
                } else {
                    str20 = null;
                }
                str13 = str20;
            } else {
                str13 = null;
            }
            if ((j13 & 17609365917696L) == 0) {
                if ((j13 & 17609365913600L) != 0) {
                    if (item != null) {
                        str5 = item.getmName();
                    }
                    if ((j13 & 17179869184L) != 0) {
                        zIsEmpty = TextUtils.isEmpty(str5);
                    }
                }
                j19 = j13 & 4096;
                if (j19 == 0) {
                }
                if (item != null) {
                    cta = item.getCta();
                }
                if (j19 != 0) {
                    if (cta != null) {
                        label = cta.getLabel();
                    }
                    z20 = !TextUtils.isEmpty(label);
                } else {
                    z20 = false;
                }
                if ((j17 & 1) != 0) {
                    if (cta != null) {
                        imageUrl2 = cta.getImageUrl();
                    }
                    z21 = !TextUtils.isEmpty(imageUrl2);
                    str14 = label;
                } else {
                    str14 = label;
                    z21 = false;
                }
            } else {
                if ((j13 & 17609365913600L) != 0) {
                    if (item != null) {
                        str5 = item.getmName();
                    }
                    if ((j13 & 17179869184L) != 0) {
                        zIsEmpty = TextUtils.isEmpty(str5);
                    }
                }
                j19 = j13 & 4096;
                if (j19 == 0) {
                }
                if (item != null) {
                    cta = item.getCta();
                }
                if (j19 != 0) {
                    if (cta != null) {
                        label = cta.getLabel();
                    }
                    z20 = !TextUtils.isEmpty(label);
                } else {
                    z20 = false;
                }
                if ((j17 & 1) != 0) {
                    if (cta != null) {
                        imageUrl2 = cta.getImageUrl();
                    }
                    z21 = !TextUtils.isEmpty(imageUrl2);
                    str14 = label;
                } else {
                    str14 = label;
                    z21 = false;
                }
            }
            if ((j13 & 322) != 0) {
                str4 = null;
            } else {
                str4 = null;
            }
            j20 = j13 & 388;
            if (j20 != 0) {
                if (!z15) {
                    str9 = null;
                }
                str15 = str9;
            } else {
                str15 = null;
            }
            if ((j13 & 1024) != 0) {
                z17 = !TextUtils.isEmpty(str10);
            }
            if ((j13 & 67108864) != 0) {
                if (item2 != null) {
                    cta2 = item2.getCta();
                }
                if (cta2 != null) {
                    label2 = cta2.getLabel();
                }
                z22 = !TextUtils.isEmpty(label2);
            } else {
                z22 = false;
            }
            str16 = str4;
            str17 = label2;
            if (j20 != 0) {
                if (!zIsEmpty2) {
                    z17 = false;
                }
                if (!zIsEmpty2) {
                    z22 = false;
                }
                if (j20 != 0) {
                    if (z22) {
                        j30 = 70368748371968L;
                    } else {
                        j30 = 35184374185984L;
                    }
                    j13 |= j30;
                }
                if (z17) {
                    i32 = 0;
                } else {
                    i32 = 8;
                }
                if (z22) {
                    i33 = 0;
                } else {
                    i33 = 8;
                }
                i18 = i32;
                i19 = i33;
            } else {
                i18 = 0;
                i19 = 0;
                z22 = false;
            }
            j21 = j13 & 322;
            if (j21 != 0) {
                if (!z18) {
                    z20 = false;
                }
                if (z18) {
                    z24 = z21;
                } else {
                    z24 = false;
                }
                if (j21 != 0) {
                    if (z20) {
                        j29 = 288230380446679040L;
                    } else {
                        j29 = 144115190223339520L;
                    }
                    j13 |= j29;
                }
                if ((j13 & 322) != 0) {
                    if (z24) {
                        j28 = 72057594037927936L;
                    } else {
                        j28 = 36028797018963968L;
                    }
                    j13 |= j28;
                }
                if (z20) {
                    i30 = 0;
                } else {
                    i30 = 8;
                }
                if (z24) {
                    i31 = 0;
                } else {
                    i31 = 8;
                }
                i21 = i31;
                i20 = i30;
            } else {
                i20 = 0;
                z20 = false;
                i21 = 0;
            }
            if ((j13 & 134217728) != 0) {
                zIsEmpty = false;
            } else {
                zIsEmpty = false;
            }
            if ((j13 & 258) != 0) {
                if (!z14) {
                    str5 = null;
                }
                str18 = str5;
            } else {
                str18 = null;
            }
            j22 = j13 & 322;
            if (j22 != 0) {
                if (z11) {
                    zIsEmpty = true;
                }
                if (j22 != 0) {
                    if (zIsEmpty) {
                        j27 = 281474976710656L;
                    } else {
                        j27 = 140737488355328L;
                    }
                    j13 |= j27;
                }
                if (zIsEmpty) {
                    i29 = 4;
                } else {
                    i29 = 0;
                }
                i22 = i29;
            } else {
                i22 = 0;
            }
            if ((j13 & 288230376151711744L) != 0) {
                if (item != null) {
                    cta = item.getCta();
                }
                if (cta != null) {
                    imageUrl2 = cta.getImageUrl();
                }
                z21 = !TextUtils.isEmpty(imageUrl2);
            }
            if ((j13 & 4194304) != 0) {
                if (item2 != null) {
                    cta2 = item2.getCta();
                }
                if (cta2 != null) {
                    imageUrl3 = cta2.getImageUrl();
                }
                z23 = !TextUtils.isEmpty(imageUrl3);
            } else {
                z23 = false;
            }
            j23 = j13 & 388;
            if (j23 != 0) {
                if (!z22) {
                    z23 = false;
                }
                if (j23 != 0) {
                    if (z23) {
                        j26 = 1125899906842624L;
                    } else {
                        j26 = 562949953421312L;
                    }
                    j13 |= j26;
                }
                if (z23) {
                    i28 = 0;
                } else {
                    i28 = 8;
                }
                i23 = i28;
            } else {
                i23 = 0;
            }
            j24 = j13 & 322;
            if (j24 != 0) {
                if (!z20) {
                    z21 = false;
                }
                if (j24 != 0) {
                    if (z21) {
                        j25 = 262144;
                    } else {
                        j25 = 131072;
                    }
                    j13 |= j25;
                }
                if (z21) {
                    i27 = 0;
                } else {
                    i27 = 8;
                }
                i24 = i27;
            } else {
                i24 = 0;
            }
            if ((j13 & 256) != 0) {
                this.cashbackOverlay.setOnClickListener(this.mCallback21);
                this.cashbackRefreshOverlay.setOnClickListener(this.mCallback22);
                this.expiryOverlay.setOnClickListener(this.mCallback23);
                this.expiryRefreshOverlay.setOnClickListener(this.mCallback24);
            }
            if ((j13 & 260) != 0) {
                this.cashbackOverlay.setVisibility(i13);
                cozkde5.XbU7b.osx7Pl0E(this.cashbackPointsRefresh, str17);
                AppCompatTextView appCompatTextView111 = this.cashbackPointsRefresh;
                RecoWidgetViewBindings.setSubtitleColor(appCompatTextView111, str11, VI3TfJlk.getColorFromResource(appCompatTextView111, R.color.blue), 0, false, null, false);
                cozkde5.XbU7b.osx7Pl0E(this.cashbackPointsText, str13);
                this.cashbackPointsText.setVisibility(i15);
                i25 = 4;
                if (VI3TfJlk.getBuildSdkInt() >= 4) {
                    this.cashbackRefreshOverlay.setContentDescription(str17);
                }
            } else {
                i25 = 4;
            }
            if ((j13 & 388) != 0) {
                CommonAccessibilityBindings.setAccessibilityItemContentDescription(this.cashbackOverlay, item2, str7, null);
                this.cashbackPointsRefresh.setVisibility(i19);
                this.cashbackPointsRefreshIcon.setVisibility(i23);
                cozkde5.XbU7b.osx7Pl0E(this.cashbackPointsValue, str15);
                this.cashbackPointsValue.setVisibility(i16);
                this.cashbackRefreshOverlay.setVisibility(i18);
            }
            if ((j13 & 276) != 0) {
                i26 = i12;
                ClickableRVChildViewHolder.setImageUrl(this.cashbackPointsRefreshIcon, imageUrl3, 0, false, false, 0, null, false, customAction3, true);
                AppCompatTextView appCompatTextView112 = this.cashbackPointsText;
                customAction = customAction3;
                RecoWidgetViewBindings.setSubtitleColor(appCompatTextView112, str8, VI3TfJlk.getColorFromResource(appCompatTextView112, R.color.title_color_regular), VI3TfJlk.getColorFromResource(this.cashbackPointsText, R.color.title_color_dark), false, customAction, false);
            } else {
                i26 = i12;
                customAction = customAction3;
            }
            if ((j13 & 272) != 0) {
                CommonTextBindings.setTitleTextThemeWithoutFontChange(this.cashbackPointsValue, customAction);
                CommonTextBindings.setTitleTextThemeWithoutFontChange(this.expiryPointsValue, customAction);
                CommonTextBindings.setTitleTextThemeWithoutFontChange(this.viewName, customAction);
            }
            if ((j13 & 289) != 0) {
                CommonAccessibilityBindings.setAccessibilityTitleContentDescription(this.clParent, view, str);
                this.emptyView.setVisibility(i10);
                this.impressionLogic.setVisibility(i10);
                cozkde5.XbU7b.osx7Pl0E(this.viewName, str);
                this.viewName.setVisibility(i10);
                CommonAccessibilityBindings.setTitleContentDescription(this.viewName, str);
            }
            if ((j13 & 322) != 0) {
                this.divider.setVisibility(i22);
                CommonAccessibilityBindings.setAccessibilityItemContentDescription(this.expiryOverlay, item, str3, null);
                this.expiryPointsRefresh.setVisibility(i20);
                this.expiryPointsRefreshIcon.setVisibility(i24);
                cozkde5.XbU7b.osx7Pl0E(this.expiryPointsValue, str16);
                this.expiryPointsValue.setVisibility(i14);
                this.expiryRefreshOverlay.setVisibility(i21);
            }
            if ((j13 & 258) != 0) {
                this.expiryOverlay.setVisibility(i26);
                str19 = str14;
                cozkde5.XbU7b.osx7Pl0E(this.expiryPointsRefresh, str19);
                AppCompatTextView appCompatTextView113 = this.expiryPointsRefresh;
                RecoWidgetViewBindings.setSubtitleColor(appCompatTextView113, labelTextColor, VI3TfJlk.getColorFromResource(appCompatTextView113, R.color.blue), 0, false, null, false);
                cozkde5.XbU7b.osx7Pl0E(this.expiryPointsText, str18);
                this.expiryPointsText.setVisibility(i17);
                if (VI3TfJlk.getBuildSdkInt() >= i25) {
                    this.expiryRefreshOverlay.setContentDescription(str19);
                }
            }
            if ((j13 & 274) != 0) {
                customAction2 = customAction;
                ClickableRVChildViewHolder.setImageUrl(this.expiryPointsRefreshIcon, imageUrl2, 0, false, false, 0, null, false, customAction2, true);
                AppCompatTextView appCompatTextView114 = this.expiryPointsText;
                RecoWidgetViewBindings.setSubtitleColor(appCompatTextView114, str6, VI3TfJlk.getColorFromResource(appCompatTextView114, R.color.title_color_regular), VI3TfJlk.getColorFromResource(this.expiryPointsText, R.color.title_color_dark), false, customAction2, false);
            } else {
                customAction2 = customAction;
            }
            if ((j13 & 257) != 0) {
                if (VI3TfJlk.getBuildSdkInt() >= i25) {
                    this.viewTabImage.setContentDescription(str2);
                }
                this.viewTabImage.setVisibility(i11);
            }
            if ((j13 & 273) != 0) {
                ClickableRVChildViewHolder.setImageUrl(this.viewTabImage, imageUrl, 0, false, true, 0, null, false, customAction2, false);
                CommonColorBindings.setDarkForegroundWithUrlAction(this.viewTabImage, str12, customAction2);
            }
        }
        str = null;
        i10 = 0;
        viewTab = null;
        imageUrl = null;
        z10 = false;
        i11 = 0;
        str2 = null;
        if ((j10 & 338) != 0) {
            j38 = j10 & 322;
            if (j38 != 0) {
                if (item == null) {
                    z26 = true;
                } else {
                    z26 = false;
                }
                if (item != null) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (j38 != 0) {
                    if (z26) {
                        j10 |= 268435456;
                    } else {
                        j10 |= 134217728;
                    }
                }
                if ((j10 & 322) != 0) {
                    if (z12) {
                        j39 = 1074790400;
                    } else {
                        j39 = 537395200;
                    }
                    j10 |= j39;
                }
                if ((j10 & 258) != 0) {
                    if (z12) {
                        j10 |= 68719476736L;
                        j11 |= 16;
                    } else {
                        j10 |= 34359738368L;
                        j11 |= 8;
                    }
                }
                if (item != null) {
                    String str213 = item.getmTitle();
                    str25 = item.getmName();
                    j12 = 64;
                    str24 = str213;
                } else {
                    j12 = 64;
                    str24 = null;
                    str25 = null;
                }
                if ((j10 & 258) != 0) {
                    i12 = 0;
                } else {
                    i12 = 0;
                }
                str3 = (str24 + " ") + str25;
            } else {
                j12 = 64;
                str3 = null;
                str24 = null;
                str25 = null;
                i12 = 0;
                z26 = false;
                z12 = false;
            }
            if ((j10 & 274) != 0) {
                if (item != null) {
                    layout2 = item.getLayout();
                    cta = item.getCta();
                } else {
                    layout2 = null;
                    cta = null;
                }
                if (layout2 != null) {
                    textColor2 = layout2.getTextColor();
                } else {
                    textColor2 = null;
                }
                if (cta != null) {
                    imageUrl2 = cta.getImageUrl();
                } else {
                    imageUrl2 = null;
                }
                if ((j10 & 258) != 0) {
                }
                String str214 = str25;
                str4 = str24;
                z11 = z26;
                str6 = textColor2;
                str5 = str214;
            } else {
                str5 = str25;
                cta = null;
                imageUrl2 = null;
                label = null;
                labelTextColor = null;
                str4 = str24;
                z11 = z26;
                str6 = null;
            }
            if ((j10 & 404) != 0) {
                if ((j10 & 276) != 0) {
                    if (item2 != null) {
                        layout = item2.getLayout();
                        cta3 = item2.getCta();
                    } else {
                        layout = null;
                        cta3 = null;
                    }
                    if (layout != null) {
                        textColor = layout.getTextColor();
                    } else {
                        textColor = null;
                    }
                    if (cta3 != null) {
                        imageUrl4 = cta3.getImageUrl();
                    } else {
                        imageUrl4 = null;
                    }
                    if ((j10 & 260) == 0) {
                    }
                    if ((j10 & 388) != 0) {
                        if (item2 != null) {
                            String str215 = item2.getmTitle();
                            long j47 = j10;
                            str21 = item2.getmName();
                            j13 = j47;
                            str22 = str215;
                        } else {
                            j13 = j10;
                            str21 = null;
                            str22 = null;
                        }
                        if (item2 != null) {
                            z25 = true;
                        } else {
                            z25 = false;
                        }
                        if ((j13 & 260) != 0) {
                            if (z25) {
                                j13 |= 18014398509481984L;
                                j11 |= 4096;
                            } else {
                                j13 |= 9007199254740992L;
                                j11 |= 2048;
                            }
                        }
                        if ((j13 & 388) != 0) {
                            if (z25) {
                                j13 |= 1152921504606846976L;
                                j11 |= 256;
                            } else {
                                j13 |= 576460752303423488L;
                                j11 |= 128;
                            }
                        }
                        z13 = z25;
                        StringBuilder sb6 = new StringBuilder();
                        sb6.append(str22);
                        j37 = j11;
                        sb6.append(" ");
                        str23 = sb6.toString() + str21;
                        if ((j13 & 260) != 0) {
                            if (z13) {
                                i37 = 0;
                            } else {
                                i37 = 8;
                            }
                            ItemCTA itemCTA5 = cta3;
                            str10 = str21;
                            str7 = str23;
                            str8 = textColor;
                            str9 = str22;
                            i13 = i37;
                            j11 = j37;
                            str11 = labelTextColor2;
                            imageUrl3 = imageUrl4;
                            cta2 = itemCTA5;
                        } else {
                            j11 = j37;
                            str11 = labelTextColor2;
                            imageUrl3 = imageUrl4;
                            cta2 = cta3;
                            str10 = str21;
                            str7 = str23;
                            str8 = textColor;
                            str9 = str22;
                            i13 = 0;
                        }
                    } else {
                        j13 = j10;
                        str8 = textColor;
                        str11 = labelTextColor2;
                        str7 = null;
                        i13 = 0;
                        str9 = null;
                        z13 = false;
                        imageUrl3 = imageUrl4;
                        cta2 = cta3;
                        str10 = null;
                    }
                } else {
                    textColor = null;
                    cta3 = null;
                    imageUrl4 = null;
                }
                label2 = null;
                labelTextColor2 = null;
                if ((j10 & 388) != 0) {
                    if (item2 != null) {
                        String str216 = item2.getmTitle();
                        long j48 = j10;
                        str21 = item2.getmName();
                        j13 = j48;
                        str22 = str216;
                    } else {
                        j13 = j10;
                        str21 = null;
                        str22 = null;
                    }
                    if (item2 != null) {
                        z25 = true;
                    } else {
                        z25 = false;
                    }
                    if ((j13 & 260) != 0) {
                        if (z25) {
                            j13 |= 18014398509481984L;
                            j11 |= 4096;
                        } else {
                            j13 |= 9007199254740992L;
                            j11 |= 2048;
                        }
                    }
                    if ((j13 & 388) != 0) {
                        if (z25) {
                            j13 |= 1152921504606846976L;
                            j11 |= 256;
                        } else {
                            j13 |= 576460752303423488L;
                            j11 |= 128;
                        }
                    }
                    z13 = z25;
                    StringBuilder sb7 = new StringBuilder();
                    sb7.append(str22);
                    j37 = j11;
                    sb7.append(" ");
                    str23 = sb7.toString() + str21;
                    if ((j13 & 260) != 0) {
                        if (z13) {
                            i37 = 0;
                        } else {
                            i37 = 8;
                        }
                        ItemCTA itemCTA6 = cta3;
                        str10 = str21;
                        str7 = str23;
                        str8 = textColor;
                        str9 = str22;
                        i13 = i37;
                        j11 = j37;
                        str11 = labelTextColor2;
                        imageUrl3 = imageUrl4;
                        cta2 = itemCTA6;
                    } else {
                        j11 = j37;
                        str11 = labelTextColor2;
                        imageUrl3 = imageUrl4;
                        cta2 = cta3;
                        str10 = str21;
                        str7 = str23;
                        str8 = textColor;
                        str9 = str22;
                        i13 = 0;
                    }
                } else {
                    j13 = j10;
                    str8 = textColor;
                    str11 = labelTextColor2;
                    str7 = null;
                    i13 = 0;
                    str9 = null;
                    z13 = false;
                    imageUrl3 = imageUrl4;
                    cta2 = cta3;
                    str10 = null;
                }
            } else {
                j13 = j10;
                str7 = null;
                str8 = null;
                i13 = 0;
                str9 = null;
                str10 = null;
                cta2 = null;
                label2 = null;
                imageUrl3 = null;
                z13 = false;
                str11 = null;
            }
            if ((j11 & 16) != 0) {
                if (item != null) {
                    str5 = item.getmName();
                }
                zIsEmpty = TextUtils.isEmpty(str5);
                z14 = !zIsEmpty;
            } else {
                zIsEmpty = false;
                z14 = false;
            }
            if ((j11 & j12) != 0) {
                url = null;
            } else {
                url = null;
            }
            if ((j13 & 1152921504606846976L) == 0) {
                zIsEmpty2 = TextUtils.isEmpty(str9);
                if ((j11 & 256) != 0) {
                }
            } else {
                zIsEmpty2 = TextUtils.isEmpty(str9);
                if ((j11 & 256) != 0) {
                }
            }
            if ((j13 & 1209008128) != 0) {
                zIsEmpty3 = TextUtils.isEmpty(str4);
                if ((j13 & 134217728) != 0) {
                    if (zIsEmpty3) {
                        j36 = 17179869184L;
                    } else {
                        j36 = 8589934592L;
                    }
                    j13 |= j36;
                }
                if ((j13 & 1073741824) != 0) {
                }
                if ((j13 & 18014398509481984L) != 0) {
                    z17 = !TextUtils.isEmpty(str10);
                } else {
                    z17 = false;
                }
                j14 = j13 & 322;
                if (j14 != 0) {
                    if (z12) {
                        z18 = zIsEmpty3;
                    } else {
                        z18 = false;
                    }
                    if (!z12) {
                        z16 = false;
                    }
                    if (j14 != 0) {
                        if (z18) {
                            j13 |= 4096;
                            j11 |= 1;
                        } else {
                            j13 |= -9223372036854773760L;
                        }
                    }
                    if ((j13 & 322) != 0) {
                        if (z16) {
                            j35 = 4672924418048L;
                        } else {
                            j35 = 2336462209024L;
                        }
                        j13 |= j35;
                    }
                    if (z16) {
                        i36 = 0;
                    } else {
                        i36 = 4;
                    }
                    i14 = i36;
                } else {
                    z16 = false;
                    z18 = false;
                    i14 = 0;
                }
                j15 = j13 & 260;
                if (j15 != 0) {
                    if (z13) {
                        z19 = z17;
                    } else {
                        z19 = false;
                    }
                    if (j15 != 0) {
                        if (z19) {
                            j34 = 1099528404992L;
                        } else {
                            j34 = 549764202496L;
                        }
                        j13 |= j34;
                    }
                    if (z19) {
                        i35 = 0;
                    } else {
                        i35 = 4;
                    }
                    i15 = i35;
                } else {
                    i15 = 0;
                    z19 = false;
                }
                j16 = j13 & 388;
                if (j16 != 0) {
                    if (!z13) {
                        zIsEmpty2 = false;
                    }
                    if (!z13) {
                        z15 = false;
                    }
                    if (j16 != 0) {
                        if (zIsEmpty2) {
                            j33 = 67109888;
                        } else {
                            j33 = 33554944;
                        }
                        j13 |= j33;
                    }
                    if ((j13 & 388) != 0) {
                        if (z15) {
                            j13 |= 4503599627370496L;
                            j32 = 4;
                        } else {
                            j13 |= 2251799813685248L;
                            j32 = 2;
                        }
                        j11 |= j32;
                    }
                    if (z15) {
                        i34 = 0;
                    } else {
                        i34 = 4;
                    }
                    j17 = j11;
                    i16 = i34;
                } else {
                    j17 = j11;
                    i16 = 0;
                    zIsEmpty2 = false;
                    z15 = false;
                }
                j18 = j13 & 258;
                if (j18 != 0) {
                    if (!z12) {
                        z14 = false;
                    }
                    if (j18 != 0) {
                        if (z14) {
                            j31 = 17592186109952L;
                        } else {
                            j31 = 8796093054976L;
                        }
                        j13 |= j31;
                    }
                    if (z14) {
                        i17 = 0;
                    } else {
                        i17 = 4;
                    }
                } else {
                    i17 = 0;
                    z14 = false;
                }
                if ((j13 & 273) != 0) {
                    if (!z10) {
                        url = "";
                    }
                    str12 = url;
                } else {
                    str12 = null;
                }
                if ((j13 & 260) != 0) {
                    if (z19) {
                        str20 = str10;
                    } else {
                        str20 = null;
                    }
                    str13 = str20;
                } else {
                    str13 = null;
                }
                if ((j13 & 17609365917696L) == 0) {
                    if ((j13 & 17609365913600L) != 0) {
                        if (item != null) {
                            str5 = item.getmName();
                        }
                        if ((j13 & 17179869184L) != 0) {
                            zIsEmpty = TextUtils.isEmpty(str5);
                        }
                    }
                    j19 = j13 & 4096;
                    if (j19 == 0) {
                    }
                    if (item != null) {
                        cta = item.getCta();
                    }
                    if (j19 != 0) {
                        if (cta != null) {
                            label = cta.getLabel();
                        }
                        z20 = !TextUtils.isEmpty(label);
                    } else {
                        z20 = false;
                    }
                    if ((j17 & 1) != 0) {
                        if (cta != null) {
                            imageUrl2 = cta.getImageUrl();
                        }
                        z21 = !TextUtils.isEmpty(imageUrl2);
                        str14 = label;
                    } else {
                        str14 = label;
                        z21 = false;
                    }
                } else {
                    if ((j13 & 17609365913600L) != 0) {
                        if (item != null) {
                            str5 = item.getmName();
                        }
                        if ((j13 & 17179869184L) != 0) {
                            zIsEmpty = TextUtils.isEmpty(str5);
                        }
                    }
                    j19 = j13 & 4096;
                    if (j19 == 0) {
                    }
                    if (item != null) {
                        cta = item.getCta();
                    }
                    if (j19 != 0) {
                        if (cta != null) {
                            label = cta.getLabel();
                        }
                        z20 = !TextUtils.isEmpty(label);
                    } else {
                        z20 = false;
                    }
                    if ((j17 & 1) != 0) {
                        if (cta != null) {
                            imageUrl2 = cta.getImageUrl();
                        }
                        z21 = !TextUtils.isEmpty(imageUrl2);
                        str14 = label;
                    } else {
                        str14 = label;
                        z21 = false;
                    }
                }
                if ((j13 & 322) != 0) {
                    str4 = null;
                } else {
                    str4 = null;
                }
                j20 = j13 & 388;
                if (j20 != 0) {
                    if (!z15) {
                        str9 = null;
                    }
                    str15 = str9;
                } else {
                    str15 = null;
                }
                if ((j13 & 1024) != 0) {
                    z17 = !TextUtils.isEmpty(str10);
                }
                if ((j13 & 67108864) != 0) {
                    if (item2 != null) {
                        cta2 = item2.getCta();
                    }
                    if (cta2 != null) {
                        label2 = cta2.getLabel();
                    }
                    z22 = !TextUtils.isEmpty(label2);
                } else {
                    z22 = false;
                }
                str16 = str4;
                str17 = label2;
                if (j20 != 0) {
                    if (!zIsEmpty2) {
                        z17 = false;
                    }
                    if (!zIsEmpty2) {
                        z22 = false;
                    }
                    if (j20 != 0) {
                        if (z22) {
                            j30 = 70368748371968L;
                        } else {
                            j30 = 35184374185984L;
                        }
                        j13 |= j30;
                    }
                    if (z17) {
                        i32 = 0;
                    } else {
                        i32 = 8;
                    }
                    if (z22) {
                        i33 = 0;
                    } else {
                        i33 = 8;
                    }
                    i18 = i32;
                    i19 = i33;
                } else {
                    i18 = 0;
                    i19 = 0;
                    z22 = false;
                }
                j21 = j13 & 322;
                if (j21 != 0) {
                    if (!z18) {
                        z20 = false;
                    }
                    if (z18) {
                        z24 = z21;
                    } else {
                        z24 = false;
                    }
                    if (j21 != 0) {
                        if (z20) {
                            j29 = 288230380446679040L;
                        } else {
                            j29 = 144115190223339520L;
                        }
                        j13 |= j29;
                    }
                    if ((j13 & 322) != 0) {
                        if (z24) {
                            j28 = 72057594037927936L;
                        } else {
                            j28 = 36028797018963968L;
                        }
                        j13 |= j28;
                    }
                    if (z20) {
                        i30 = 0;
                    } else {
                        i30 = 8;
                    }
                    if (z24) {
                        i31 = 0;
                    } else {
                        i31 = 8;
                    }
                    i21 = i31;
                    i20 = i30;
                } else {
                    i20 = 0;
                    z20 = false;
                    i21 = 0;
                }
                if ((j13 & 134217728) != 0) {
                    zIsEmpty = false;
                } else {
                    zIsEmpty = false;
                }
                if ((j13 & 258) != 0) {
                    if (!z14) {
                        str5 = null;
                    }
                    str18 = str5;
                } else {
                    str18 = null;
                }
                j22 = j13 & 322;
                if (j22 != 0) {
                    if (z11) {
                        zIsEmpty = true;
                    }
                    if (j22 != 0) {
                        if (zIsEmpty) {
                            j27 = 281474976710656L;
                        } else {
                            j27 = 140737488355328L;
                        }
                        j13 |= j27;
                    }
                    if (zIsEmpty) {
                        i29 = 4;
                    } else {
                        i29 = 0;
                    }
                    i22 = i29;
                } else {
                    i22 = 0;
                }
                if ((j13 & 288230376151711744L) != 0) {
                    if (item != null) {
                        cta = item.getCta();
                    }
                    if (cta != null) {
                        imageUrl2 = cta.getImageUrl();
                    }
                    z21 = !TextUtils.isEmpty(imageUrl2);
                }
                if ((j13 & 4194304) != 0) {
                    if (item2 != null) {
                        cta2 = item2.getCta();
                    }
                    if (cta2 != null) {
                        imageUrl3 = cta2.getImageUrl();
                    }
                    z23 = !TextUtils.isEmpty(imageUrl3);
                } else {
                    z23 = false;
                }
                j23 = j13 & 388;
                if (j23 != 0) {
                    if (!z22) {
                        z23 = false;
                    }
                    if (j23 != 0) {
                        if (z23) {
                            j26 = 1125899906842624L;
                        } else {
                            j26 = 562949953421312L;
                        }
                        j13 |= j26;
                    }
                    if (z23) {
                        i28 = 0;
                    } else {
                        i28 = 8;
                    }
                    i23 = i28;
                } else {
                    i23 = 0;
                }
                j24 = j13 & 322;
                if (j24 != 0) {
                    if (!z20) {
                        z21 = false;
                    }
                    if (j24 != 0) {
                        if (z21) {
                            j25 = 262144;
                        } else {
                            j25 = 131072;
                        }
                        j13 |= j25;
                    }
                    if (z21) {
                        i27 = 0;
                    } else {
                        i27 = 8;
                    }
                    i24 = i27;
                } else {
                    i24 = 0;
                }
                if ((j13 & 256) != 0) {
                    this.cashbackOverlay.setOnClickListener(this.mCallback21);
                    this.cashbackRefreshOverlay.setOnClickListener(this.mCallback22);
                    this.expiryOverlay.setOnClickListener(this.mCallback23);
                    this.expiryRefreshOverlay.setOnClickListener(this.mCallback24);
                }
                if ((j13 & 260) != 0) {
                    this.cashbackOverlay.setVisibility(i13);
                    cozkde5.XbU7b.osx7Pl0E(this.cashbackPointsRefresh, str17);
                    AppCompatTextView appCompatTextView115 = this.cashbackPointsRefresh;
                    RecoWidgetViewBindings.setSubtitleColor(appCompatTextView115, str11, VI3TfJlk.getColorFromResource(appCompatTextView115, R.color.blue), 0, false, null, false);
                    cozkde5.XbU7b.osx7Pl0E(this.cashbackPointsText, str13);
                    this.cashbackPointsText.setVisibility(i15);
                    i25 = 4;
                    if (VI3TfJlk.getBuildSdkInt() >= 4) {
                        this.cashbackRefreshOverlay.setContentDescription(str17);
                    }
                } else {
                    i25 = 4;
                }
                if ((j13 & 388) != 0) {
                    CommonAccessibilityBindings.setAccessibilityItemContentDescription(this.cashbackOverlay, item2, str7, null);
                    this.cashbackPointsRefresh.setVisibility(i19);
                    this.cashbackPointsRefreshIcon.setVisibility(i23);
                    cozkde5.XbU7b.osx7Pl0E(this.cashbackPointsValue, str15);
                    this.cashbackPointsValue.setVisibility(i16);
                    this.cashbackRefreshOverlay.setVisibility(i18);
                }
                if ((j13 & 276) != 0) {
                    i26 = i12;
                    ClickableRVChildViewHolder.setImageUrl(this.cashbackPointsRefreshIcon, imageUrl3, 0, false, false, 0, null, false, customAction3, true);
                    AppCompatTextView appCompatTextView116 = this.cashbackPointsText;
                    customAction = customAction3;
                    RecoWidgetViewBindings.setSubtitleColor(appCompatTextView116, str8, VI3TfJlk.getColorFromResource(appCompatTextView116, R.color.title_color_regular), VI3TfJlk.getColorFromResource(this.cashbackPointsText, R.color.title_color_dark), false, customAction, false);
                } else {
                    i26 = i12;
                    customAction = customAction3;
                }
                if ((j13 & 272) != 0) {
                    CommonTextBindings.setTitleTextThemeWithoutFontChange(this.cashbackPointsValue, customAction);
                    CommonTextBindings.setTitleTextThemeWithoutFontChange(this.expiryPointsValue, customAction);
                    CommonTextBindings.setTitleTextThemeWithoutFontChange(this.viewName, customAction);
                }
                if ((j13 & 289) != 0) {
                    CommonAccessibilityBindings.setAccessibilityTitleContentDescription(this.clParent, view, str);
                    this.emptyView.setVisibility(i10);
                    this.impressionLogic.setVisibility(i10);
                    cozkde5.XbU7b.osx7Pl0E(this.viewName, str);
                    this.viewName.setVisibility(i10);
                    CommonAccessibilityBindings.setTitleContentDescription(this.viewName, str);
                }
                if ((j13 & 322) != 0) {
                    this.divider.setVisibility(i22);
                    CommonAccessibilityBindings.setAccessibilityItemContentDescription(this.expiryOverlay, item, str3, null);
                    this.expiryPointsRefresh.setVisibility(i20);
                    this.expiryPointsRefreshIcon.setVisibility(i24);
                    cozkde5.XbU7b.osx7Pl0E(this.expiryPointsValue, str16);
                    this.expiryPointsValue.setVisibility(i14);
                    this.expiryRefreshOverlay.setVisibility(i21);
                }
                if ((j13 & 258) != 0) {
                    this.expiryOverlay.setVisibility(i26);
                    str19 = str14;
                    cozkde5.XbU7b.osx7Pl0E(this.expiryPointsRefresh, str19);
                    AppCompatTextView appCompatTextView117 = this.expiryPointsRefresh;
                    RecoWidgetViewBindings.setSubtitleColor(appCompatTextView117, labelTextColor, VI3TfJlk.getColorFromResource(appCompatTextView117, R.color.blue), 0, false, null, false);
                    cozkde5.XbU7b.osx7Pl0E(this.expiryPointsText, str18);
                    this.expiryPointsText.setVisibility(i17);
                    if (VI3TfJlk.getBuildSdkInt() >= i25) {
                        this.expiryRefreshOverlay.setContentDescription(str19);
                    }
                }
                if ((j13 & 274) != 0) {
                    customAction2 = customAction;
                    ClickableRVChildViewHolder.setImageUrl(this.expiryPointsRefreshIcon, imageUrl2, 0, false, false, 0, null, false, customAction2, true);
                    AppCompatTextView appCompatTextView118 = this.expiryPointsText;
                    RecoWidgetViewBindings.setSubtitleColor(appCompatTextView118, str6, VI3TfJlk.getColorFromResource(appCompatTextView118, R.color.title_color_regular), VI3TfJlk.getColorFromResource(this.expiryPointsText, R.color.title_color_dark), false, customAction2, false);
                } else {
                    customAction2 = customAction;
                }
                if ((j13 & 257) != 0) {
                    if (VI3TfJlk.getBuildSdkInt() >= i25) {
                        this.viewTabImage.setContentDescription(str2);
                    }
                    this.viewTabImage.setVisibility(i11);
                }
                if ((j13 & 273) != 0) {
                    ClickableRVChildViewHolder.setImageUrl(this.viewTabImage, imageUrl, 0, false, true, 0, null, false, customAction2, false);
                    CommonColorBindings.setDarkForegroundWithUrlAction(this.viewTabImage, str12, customAction2);
                }
            }
            zIsEmpty3 = false;
            if ((j13 & 18014398509481984L) != 0) {
                z17 = !TextUtils.isEmpty(str10);
            } else {
                z17 = false;
            }
            j14 = j13 & 322;
            if (j14 != 0) {
                if (z12) {
                    z18 = zIsEmpty3;
                } else {
                    z18 = false;
                }
                if (!z12) {
                    z16 = false;
                }
                if (j14 != 0) {
                    if (z18) {
                        j13 |= 4096;
                        j11 |= 1;
                    } else {
                        j13 |= -9223372036854773760L;
                    }
                }
                if ((j13 & 322) != 0) {
                    if (z16) {
                        j35 = 4672924418048L;
                    } else {
                        j35 = 2336462209024L;
                    }
                    j13 |= j35;
                }
                if (z16) {
                    i36 = 0;
                } else {
                    i36 = 4;
                }
                i14 = i36;
            } else {
                z16 = false;
                z18 = false;
                i14 = 0;
            }
            j15 = j13 & 260;
            if (j15 != 0) {
                if (z13) {
                    z19 = z17;
                } else {
                    z19 = false;
                }
                if (j15 != 0) {
                    if (z19) {
                        j34 = 1099528404992L;
                    } else {
                        j34 = 549764202496L;
                    }
                    j13 |= j34;
                }
                if (z19) {
                    i35 = 0;
                } else {
                    i35 = 4;
                }
                i15 = i35;
            } else {
                i15 = 0;
                z19 = false;
            }
            j16 = j13 & 388;
            if (j16 != 0) {
                if (!z13) {
                    zIsEmpty2 = false;
                }
                if (!z13) {
                    z15 = false;
                }
                if (j16 != 0) {
                    if (zIsEmpty2) {
                        j33 = 67109888;
                    } else {
                        j33 = 33554944;
                    }
                    j13 |= j33;
                }
                if ((j13 & 388) != 0) {
                    if (z15) {
                        j13 |= 4503599627370496L;
                        j32 = 4;
                    } else {
                        j13 |= 2251799813685248L;
                        j32 = 2;
                    }
                    j11 |= j32;
                }
                if (z15) {
                    i34 = 0;
                } else {
                    i34 = 4;
                }
                j17 = j11;
                i16 = i34;
            } else {
                j17 = j11;
                i16 = 0;
                zIsEmpty2 = false;
                z15 = false;
            }
            j18 = j13 & 258;
            if (j18 != 0) {
                if (!z12) {
                    z14 = false;
                }
                if (j18 != 0) {
                    if (z14) {
                        j31 = 17592186109952L;
                    } else {
                        j31 = 8796093054976L;
                    }
                    j13 |= j31;
                }
                if (z14) {
                    i17 = 0;
                } else {
                    i17 = 4;
                }
            } else {
                i17 = 0;
                z14 = false;
            }
            if ((j13 & 273) != 0) {
                if (!z10) {
                    url = "";
                }
                str12 = url;
            } else {
                str12 = null;
            }
            if ((j13 & 260) != 0) {
                if (z19) {
                    str20 = str10;
                } else {
                    str20 = null;
                }
                str13 = str20;
            } else {
                str13 = null;
            }
            if ((j13 & 17609365917696L) == 0) {
                if ((j13 & 17609365913600L) != 0) {
                    if (item != null) {
                        str5 = item.getmName();
                    }
                    if ((j13 & 17179869184L) != 0) {
                        zIsEmpty = TextUtils.isEmpty(str5);
                    }
                }
                j19 = j13 & 4096;
                if (j19 == 0) {
                }
                if (item != null) {
                    cta = item.getCta();
                }
                if (j19 != 0) {
                    if (cta != null) {
                        label = cta.getLabel();
                    }
                    z20 = !TextUtils.isEmpty(label);
                } else {
                    z20 = false;
                }
                if ((j17 & 1) != 0) {
                    if (cta != null) {
                        imageUrl2 = cta.getImageUrl();
                    }
                    z21 = !TextUtils.isEmpty(imageUrl2);
                    str14 = label;
                } else {
                    str14 = label;
                    z21 = false;
                }
            } else {
                if ((j13 & 17609365913600L) != 0) {
                    if (item != null) {
                        str5 = item.getmName();
                    }
                    if ((j13 & 17179869184L) != 0) {
                        zIsEmpty = TextUtils.isEmpty(str5);
                    }
                }
                j19 = j13 & 4096;
                if (j19 == 0) {
                }
                if (item != null) {
                    cta = item.getCta();
                }
                if (j19 != 0) {
                    if (cta != null) {
                        label = cta.getLabel();
                    }
                    z20 = !TextUtils.isEmpty(label);
                } else {
                    z20 = false;
                }
                if ((j17 & 1) != 0) {
                    if (cta != null) {
                        imageUrl2 = cta.getImageUrl();
                    }
                    z21 = !TextUtils.isEmpty(imageUrl2);
                    str14 = label;
                } else {
                    str14 = label;
                    z21 = false;
                }
            }
            if ((j13 & 322) != 0) {
                str4 = null;
            } else {
                str4 = null;
            }
            j20 = j13 & 388;
            if (j20 != 0) {
                if (!z15) {
                    str9 = null;
                }
                str15 = str9;
            } else {
                str15 = null;
            }
            if ((j13 & 1024) != 0) {
                z17 = !TextUtils.isEmpty(str10);
            }
            if ((j13 & 67108864) != 0) {
                if (item2 != null) {
                    cta2 = item2.getCta();
                }
                if (cta2 != null) {
                    label2 = cta2.getLabel();
                }
                z22 = !TextUtils.isEmpty(label2);
            } else {
                z22 = false;
            }
            str16 = str4;
            str17 = label2;
            if (j20 != 0) {
                if (!zIsEmpty2) {
                    z17 = false;
                }
                if (!zIsEmpty2) {
                    z22 = false;
                }
                if (j20 != 0) {
                    if (z22) {
                        j30 = 70368748371968L;
                    } else {
                        j30 = 35184374185984L;
                    }
                    j13 |= j30;
                }
                if (z17) {
                    i32 = 0;
                } else {
                    i32 = 8;
                }
                if (z22) {
                    i33 = 0;
                } else {
                    i33 = 8;
                }
                i18 = i32;
                i19 = i33;
            } else {
                i18 = 0;
                i19 = 0;
                z22 = false;
            }
            j21 = j13 & 322;
            if (j21 != 0) {
                if (!z18) {
                    z20 = false;
                }
                if (z18) {
                    z24 = z21;
                } else {
                    z24 = false;
                }
                if (j21 != 0) {
                    if (z20) {
                        j29 = 288230380446679040L;
                    } else {
                        j29 = 144115190223339520L;
                    }
                    j13 |= j29;
                }
                if ((j13 & 322) != 0) {
                    if (z24) {
                        j28 = 72057594037927936L;
                    } else {
                        j28 = 36028797018963968L;
                    }
                    j13 |= j28;
                }
                if (z20) {
                    i30 = 0;
                } else {
                    i30 = 8;
                }
                if (z24) {
                    i31 = 0;
                } else {
                    i31 = 8;
                }
                i21 = i31;
                i20 = i30;
            } else {
                i20 = 0;
                z20 = false;
                i21 = 0;
            }
            if ((j13 & 134217728) != 0) {
                zIsEmpty = false;
            } else {
                zIsEmpty = false;
            }
            if ((j13 & 258) != 0) {
                if (!z14) {
                    str5 = null;
                }
                str18 = str5;
            } else {
                str18 = null;
            }
            j22 = j13 & 322;
            if (j22 != 0) {
                if (z11) {
                    zIsEmpty = true;
                }
                if (j22 != 0) {
                    if (zIsEmpty) {
                        j27 = 281474976710656L;
                    } else {
                        j27 = 140737488355328L;
                    }
                    j13 |= j27;
                }
                if (zIsEmpty) {
                    i29 = 4;
                } else {
                    i29 = 0;
                }
                i22 = i29;
            } else {
                i22 = 0;
            }
            if ((j13 & 288230376151711744L) != 0) {
                if (item != null) {
                    cta = item.getCta();
                }
                if (cta != null) {
                    imageUrl2 = cta.getImageUrl();
                }
                z21 = !TextUtils.isEmpty(imageUrl2);
            }
            if ((j13 & 4194304) != 0) {
                if (item2 != null) {
                    cta2 = item2.getCta();
                }
                if (cta2 != null) {
                    imageUrl3 = cta2.getImageUrl();
                }
                z23 = !TextUtils.isEmpty(imageUrl3);
            } else {
                z23 = false;
            }
            j23 = j13 & 388;
            if (j23 != 0) {
                if (!z22) {
                    z23 = false;
                }
                if (j23 != 0) {
                    if (z23) {
                        j26 = 1125899906842624L;
                    } else {
                        j26 = 562949953421312L;
                    }
                    j13 |= j26;
                }
                if (z23) {
                    i28 = 0;
                } else {
                    i28 = 8;
                }
                i23 = i28;
            } else {
                i23 = 0;
            }
            j24 = j13 & 322;
            if (j24 != 0) {
                if (!z20) {
                    z21 = false;
                }
                if (j24 != 0) {
                    if (z21) {
                        j25 = 262144;
                    } else {
                        j25 = 131072;
                    }
                    j13 |= j25;
                }
                if (z21) {
                    i27 = 0;
                } else {
                    i27 = 8;
                }
                i24 = i27;
            } else {
                i24 = 0;
            }
            if ((j13 & 256) != 0) {
                this.cashbackOverlay.setOnClickListener(this.mCallback21);
                this.cashbackRefreshOverlay.setOnClickListener(this.mCallback22);
                this.expiryOverlay.setOnClickListener(this.mCallback23);
                this.expiryRefreshOverlay.setOnClickListener(this.mCallback24);
            }
            if ((j13 & 260) != 0) {
                this.cashbackOverlay.setVisibility(i13);
                cozkde5.XbU7b.osx7Pl0E(this.cashbackPointsRefresh, str17);
                AppCompatTextView appCompatTextView119 = this.cashbackPointsRefresh;
                RecoWidgetViewBindings.setSubtitleColor(appCompatTextView119, str11, VI3TfJlk.getColorFromResource(appCompatTextView119, R.color.blue), 0, false, null, false);
                cozkde5.XbU7b.osx7Pl0E(this.cashbackPointsText, str13);
                this.cashbackPointsText.setVisibility(i15);
                i25 = 4;
                if (VI3TfJlk.getBuildSdkInt() >= 4) {
                    this.cashbackRefreshOverlay.setContentDescription(str17);
                }
            } else {
                i25 = 4;
            }
            if ((j13 & 388) != 0) {
                CommonAccessibilityBindings.setAccessibilityItemContentDescription(this.cashbackOverlay, item2, str7, null);
                this.cashbackPointsRefresh.setVisibility(i19);
                this.cashbackPointsRefreshIcon.setVisibility(i23);
                cozkde5.XbU7b.osx7Pl0E(this.cashbackPointsValue, str15);
                this.cashbackPointsValue.setVisibility(i16);
                this.cashbackRefreshOverlay.setVisibility(i18);
            }
            if ((j13 & 276) != 0) {
                i26 = i12;
                ClickableRVChildViewHolder.setImageUrl(this.cashbackPointsRefreshIcon, imageUrl3, 0, false, false, 0, null, false, customAction3, true);
                AppCompatTextView appCompatTextView1110 = this.cashbackPointsText;
                customAction = customAction3;
                RecoWidgetViewBindings.setSubtitleColor(appCompatTextView1110, str8, VI3TfJlk.getColorFromResource(appCompatTextView1110, R.color.title_color_regular), VI3TfJlk.getColorFromResource(this.cashbackPointsText, R.color.title_color_dark), false, customAction, false);
            } else {
                i26 = i12;
                customAction = customAction3;
            }
            if ((j13 & 272) != 0) {
                CommonTextBindings.setTitleTextThemeWithoutFontChange(this.cashbackPointsValue, customAction);
                CommonTextBindings.setTitleTextThemeWithoutFontChange(this.expiryPointsValue, customAction);
                CommonTextBindings.setTitleTextThemeWithoutFontChange(this.viewName, customAction);
            }
            if ((j13 & 289) != 0) {
                CommonAccessibilityBindings.setAccessibilityTitleContentDescription(this.clParent, view, str);
                this.emptyView.setVisibility(i10);
                this.impressionLogic.setVisibility(i10);
                cozkde5.XbU7b.osx7Pl0E(this.viewName, str);
                this.viewName.setVisibility(i10);
                CommonAccessibilityBindings.setTitleContentDescription(this.viewName, str);
            }
            if ((j13 & 322) != 0) {
                this.divider.setVisibility(i22);
                CommonAccessibilityBindings.setAccessibilityItemContentDescription(this.expiryOverlay, item, str3, null);
                this.expiryPointsRefresh.setVisibility(i20);
                this.expiryPointsRefreshIcon.setVisibility(i24);
                cozkde5.XbU7b.osx7Pl0E(this.expiryPointsValue, str16);
                this.expiryPointsValue.setVisibility(i14);
                this.expiryRefreshOverlay.setVisibility(i21);
            }
            if ((j13 & 258) != 0) {
                this.expiryOverlay.setVisibility(i26);
                str19 = str14;
                cozkde5.XbU7b.osx7Pl0E(this.expiryPointsRefresh, str19);
                AppCompatTextView appCompatTextView1111 = this.expiryPointsRefresh;
                RecoWidgetViewBindings.setSubtitleColor(appCompatTextView1111, labelTextColor, VI3TfJlk.getColorFromResource(appCompatTextView1111, R.color.blue), 0, false, null, false);
                cozkde5.XbU7b.osx7Pl0E(this.expiryPointsText, str18);
                this.expiryPointsText.setVisibility(i17);
                if (VI3TfJlk.getBuildSdkInt() >= i25) {
                    this.expiryRefreshOverlay.setContentDescription(str19);
                }
            }
            if ((j13 & 274) != 0) {
                customAction2 = customAction;
                ClickableRVChildViewHolder.setImageUrl(this.expiryPointsRefreshIcon, imageUrl2, 0, false, false, 0, null, false, customAction2, true);
                AppCompatTextView appCompatTextView1112 = this.expiryPointsText;
                RecoWidgetViewBindings.setSubtitleColor(appCompatTextView1112, str6, VI3TfJlk.getColorFromResource(appCompatTextView1112, R.color.title_color_regular), VI3TfJlk.getColorFromResource(this.expiryPointsText, R.color.title_color_dark), false, customAction2, false);
            } else {
                customAction2 = customAction;
            }
            if ((j13 & 257) != 0) {
                if (VI3TfJlk.getBuildSdkInt() >= i25) {
                    this.viewTabImage.setContentDescription(str2);
                }
                this.viewTabImage.setVisibility(i11);
            }
            if ((j13 & 273) != 0) {
                ClickableRVChildViewHolder.setImageUrl(this.viewTabImage, imageUrl, 0, false, true, 0, null, false, customAction2, false);
                CommonColorBindings.setDarkForegroundWithUrlAction(this.viewTabImage, str12, customAction2);
            }
        }
        j12 = 64;
        str3 = null;
        z11 = false;
        str4 = null;
        str5 = null;
        i12 = 0;
        str6 = null;
        z12 = false;
        cta = null;
        imageUrl2 = null;
        label = null;
        labelTextColor = null;
        if ((j10 & 404) != 0) {
            if ((j10 & 276) != 0) {
                if (item2 != null) {
                    layout = item2.getLayout();
                    cta3 = item2.getCta();
                } else {
                    layout = null;
                    cta3 = null;
                }
                if (layout != null) {
                    textColor = layout.getTextColor();
                } else {
                    textColor = null;
                }
                if (cta3 != null) {
                    imageUrl4 = cta3.getImageUrl();
                } else {
                    imageUrl4 = null;
                }
                if ((j10 & 260) == 0) {
                }
                if ((j10 & 388) != 0) {
                    if (item2 != null) {
                        String str217 = item2.getmTitle();
                        long j49 = j10;
                        str21 = item2.getmName();
                        j13 = j49;
                        str22 = str217;
                    } else {
                        j13 = j10;
                        str21 = null;
                        str22 = null;
                    }
                    if (item2 != null) {
                        z25 = true;
                    } else {
                        z25 = false;
                    }
                    if ((j13 & 260) != 0) {
                        if (z25) {
                            j13 |= 18014398509481984L;
                            j11 |= 4096;
                        } else {
                            j13 |= 9007199254740992L;
                            j11 |= 2048;
                        }
                    }
                    if ((j13 & 388) != 0) {
                        if (z25) {
                            j13 |= 1152921504606846976L;
                            j11 |= 256;
                        } else {
                            j13 |= 576460752303423488L;
                            j11 |= 128;
                        }
                    }
                    z13 = z25;
                    StringBuilder sb8 = new StringBuilder();
                    sb8.append(str22);
                    j37 = j11;
                    sb8.append(" ");
                    str23 = sb8.toString() + str21;
                    if ((j13 & 260) != 0) {
                        if (z13) {
                            i37 = 0;
                        } else {
                            i37 = 8;
                        }
                        ItemCTA itemCTA7 = cta3;
                        str10 = str21;
                        str7 = str23;
                        str8 = textColor;
                        str9 = str22;
                        i13 = i37;
                        j11 = j37;
                        str11 = labelTextColor2;
                        imageUrl3 = imageUrl4;
                        cta2 = itemCTA7;
                    } else {
                        j11 = j37;
                        str11 = labelTextColor2;
                        imageUrl3 = imageUrl4;
                        cta2 = cta3;
                        str10 = str21;
                        str7 = str23;
                        str8 = textColor;
                        str9 = str22;
                        i13 = 0;
                    }
                } else {
                    j13 = j10;
                    str8 = textColor;
                    str11 = labelTextColor2;
                    str7 = null;
                    i13 = 0;
                    str9 = null;
                    z13 = false;
                    imageUrl3 = imageUrl4;
                    cta2 = cta3;
                    str10 = null;
                }
            } else {
                textColor = null;
                cta3 = null;
                imageUrl4 = null;
            }
            label2 = null;
            labelTextColor2 = null;
            if ((j10 & 388) != 0) {
                if (item2 != null) {
                    String str218 = item2.getmTitle();
                    long j410 = j10;
                    str21 = item2.getmName();
                    j13 = j410;
                    str22 = str218;
                } else {
                    j13 = j10;
                    str21 = null;
                    str22 = null;
                }
                if (item2 != null) {
                    z25 = true;
                } else {
                    z25 = false;
                }
                if ((j13 & 260) != 0) {
                    if (z25) {
                        j13 |= 18014398509481984L;
                        j11 |= 4096;
                    } else {
                        j13 |= 9007199254740992L;
                        j11 |= 2048;
                    }
                }
                if ((j13 & 388) != 0) {
                    if (z25) {
                        j13 |= 1152921504606846976L;
                        j11 |= 256;
                    } else {
                        j13 |= 576460752303423488L;
                        j11 |= 128;
                    }
                }
                z13 = z25;
                StringBuilder sb9 = new StringBuilder();
                sb9.append(str22);
                j37 = j11;
                sb9.append(" ");
                str23 = sb9.toString() + str21;
                if ((j13 & 260) != 0) {
                    if (z13) {
                        i37 = 0;
                    } else {
                        i37 = 8;
                    }
                    ItemCTA itemCTA8 = cta3;
                    str10 = str21;
                    str7 = str23;
                    str8 = textColor;
                    str9 = str22;
                    i13 = i37;
                    j11 = j37;
                    str11 = labelTextColor2;
                    imageUrl3 = imageUrl4;
                    cta2 = itemCTA8;
                } else {
                    j11 = j37;
                    str11 = labelTextColor2;
                    imageUrl3 = imageUrl4;
                    cta2 = cta3;
                    str10 = str21;
                    str7 = str23;
                    str8 = textColor;
                    str9 = str22;
                    i13 = 0;
                }
            } else {
                j13 = j10;
                str8 = textColor;
                str11 = labelTextColor2;
                str7 = null;
                i13 = 0;
                str9 = null;
                z13 = false;
                imageUrl3 = imageUrl4;
                cta2 = cta3;
                str10 = null;
            }
        } else {
            j13 = j10;
            str7 = null;
            str8 = null;
            i13 = 0;
            str9 = null;
            str10 = null;
            cta2 = null;
            label2 = null;
            imageUrl3 = null;
            z13 = false;
            str11 = null;
        }
        if ((j11 & 16) != 0) {
            if (item != null) {
                str5 = item.getmName();
            }
            zIsEmpty = TextUtils.isEmpty(str5);
            z14 = !zIsEmpty;
        } else {
            zIsEmpty = false;
            z14 = false;
        }
        if ((j11 & j12) != 0) {
            url = null;
        } else {
            url = null;
        }
        if ((j13 & 1152921504606846976L) == 0) {
            zIsEmpty2 = TextUtils.isEmpty(str9);
            if ((j11 & 256) != 0) {
            }
        } else {
            zIsEmpty2 = TextUtils.isEmpty(str9);
            if ((j11 & 256) != 0) {
            }
        }
        if ((j13 & 1209008128) != 0) {
            zIsEmpty3 = TextUtils.isEmpty(str4);
            if ((j13 & 134217728) != 0) {
                if (zIsEmpty3) {
                    j36 = 17179869184L;
                } else {
                    j36 = 8589934592L;
                }
                j13 |= j36;
            }
            if ((j13 & 1073741824) != 0) {
            }
            if ((j13 & 18014398509481984L) != 0) {
                z17 = !TextUtils.isEmpty(str10);
            } else {
                z17 = false;
            }
            j14 = j13 & 322;
            if (j14 != 0) {
                if (z12) {
                    z18 = zIsEmpty3;
                } else {
                    z18 = false;
                }
                if (!z12) {
                    z16 = false;
                }
                if (j14 != 0) {
                    if (z18) {
                        j13 |= 4096;
                        j11 |= 1;
                    } else {
                        j13 |= -9223372036854773760L;
                    }
                }
                if ((j13 & 322) != 0) {
                    if (z16) {
                        j35 = 4672924418048L;
                    } else {
                        j35 = 2336462209024L;
                    }
                    j13 |= j35;
                }
                if (z16) {
                    i36 = 0;
                } else {
                    i36 = 4;
                }
                i14 = i36;
            } else {
                z16 = false;
                z18 = false;
                i14 = 0;
            }
            j15 = j13 & 260;
            if (j15 != 0) {
                if (z13) {
                    z19 = z17;
                } else {
                    z19 = false;
                }
                if (j15 != 0) {
                    if (z19) {
                        j34 = 1099528404992L;
                    } else {
                        j34 = 549764202496L;
                    }
                    j13 |= j34;
                }
                if (z19) {
                    i35 = 0;
                } else {
                    i35 = 4;
                }
                i15 = i35;
            } else {
                i15 = 0;
                z19 = false;
            }
            j16 = j13 & 388;
            if (j16 != 0) {
                if (!z13) {
                    zIsEmpty2 = false;
                }
                if (!z13) {
                    z15 = false;
                }
                if (j16 != 0) {
                    if (zIsEmpty2) {
                        j33 = 67109888;
                    } else {
                        j33 = 33554944;
                    }
                    j13 |= j33;
                }
                if ((j13 & 388) != 0) {
                    if (z15) {
                        j13 |= 4503599627370496L;
                        j32 = 4;
                    } else {
                        j13 |= 2251799813685248L;
                        j32 = 2;
                    }
                    j11 |= j32;
                }
                if (z15) {
                    i34 = 0;
                } else {
                    i34 = 4;
                }
                j17 = j11;
                i16 = i34;
            } else {
                j17 = j11;
                i16 = 0;
                zIsEmpty2 = false;
                z15 = false;
            }
            j18 = j13 & 258;
            if (j18 != 0) {
                if (!z12) {
                    z14 = false;
                }
                if (j18 != 0) {
                    if (z14) {
                        j31 = 17592186109952L;
                    } else {
                        j31 = 8796093054976L;
                    }
                    j13 |= j31;
                }
                if (z14) {
                    i17 = 0;
                } else {
                    i17 = 4;
                }
            } else {
                i17 = 0;
                z14 = false;
            }
            if ((j13 & 273) != 0) {
                if (!z10) {
                    url = "";
                }
                str12 = url;
            } else {
                str12 = null;
            }
            if ((j13 & 260) != 0) {
                if (z19) {
                    str20 = str10;
                } else {
                    str20 = null;
                }
                str13 = str20;
            } else {
                str13 = null;
            }
            if ((j13 & 17609365917696L) == 0) {
                if ((j13 & 17609365913600L) != 0) {
                    if (item != null) {
                        str5 = item.getmName();
                    }
                    if ((j13 & 17179869184L) != 0) {
                        zIsEmpty = TextUtils.isEmpty(str5);
                    }
                }
                j19 = j13 & 4096;
                if (j19 == 0) {
                }
                if (item != null) {
                    cta = item.getCta();
                }
                if (j19 != 0) {
                    if (cta != null) {
                        label = cta.getLabel();
                    }
                    z20 = !TextUtils.isEmpty(label);
                } else {
                    z20 = false;
                }
                if ((j17 & 1) != 0) {
                    if (cta != null) {
                        imageUrl2 = cta.getImageUrl();
                    }
                    z21 = !TextUtils.isEmpty(imageUrl2);
                    str14 = label;
                } else {
                    str14 = label;
                    z21 = false;
                }
            } else {
                if ((j13 & 17609365913600L) != 0) {
                    if (item != null) {
                        str5 = item.getmName();
                    }
                    if ((j13 & 17179869184L) != 0) {
                        zIsEmpty = TextUtils.isEmpty(str5);
                    }
                }
                j19 = j13 & 4096;
                if (j19 == 0) {
                }
                if (item != null) {
                    cta = item.getCta();
                }
                if (j19 != 0) {
                    if (cta != null) {
                        label = cta.getLabel();
                    }
                    z20 = !TextUtils.isEmpty(label);
                } else {
                    z20 = false;
                }
                if ((j17 & 1) != 0) {
                    if (cta != null) {
                        imageUrl2 = cta.getImageUrl();
                    }
                    z21 = !TextUtils.isEmpty(imageUrl2);
                    str14 = label;
                } else {
                    str14 = label;
                    z21 = false;
                }
            }
            if ((j13 & 322) != 0) {
                str4 = null;
            } else {
                str4 = null;
            }
            j20 = j13 & 388;
            if (j20 != 0) {
                if (!z15) {
                    str9 = null;
                }
                str15 = str9;
            } else {
                str15 = null;
            }
            if ((j13 & 1024) != 0) {
                z17 = !TextUtils.isEmpty(str10);
            }
            if ((j13 & 67108864) != 0) {
                if (item2 != null) {
                    cta2 = item2.getCta();
                }
                if (cta2 != null) {
                    label2 = cta2.getLabel();
                }
                z22 = !TextUtils.isEmpty(label2);
            } else {
                z22 = false;
            }
            str16 = str4;
            str17 = label2;
            if (j20 != 0) {
                if (!zIsEmpty2) {
                    z17 = false;
                }
                if (!zIsEmpty2) {
                    z22 = false;
                }
                if (j20 != 0) {
                    if (z22) {
                        j30 = 70368748371968L;
                    } else {
                        j30 = 35184374185984L;
                    }
                    j13 |= j30;
                }
                if (z17) {
                    i32 = 0;
                } else {
                    i32 = 8;
                }
                if (z22) {
                    i33 = 0;
                } else {
                    i33 = 8;
                }
                i18 = i32;
                i19 = i33;
            } else {
                i18 = 0;
                i19 = 0;
                z22 = false;
            }
            j21 = j13 & 322;
            if (j21 != 0) {
                if (!z18) {
                    z20 = false;
                }
                if (z18) {
                    z24 = z21;
                } else {
                    z24 = false;
                }
                if (j21 != 0) {
                    if (z20) {
                        j29 = 288230380446679040L;
                    } else {
                        j29 = 144115190223339520L;
                    }
                    j13 |= j29;
                }
                if ((j13 & 322) != 0) {
                    if (z24) {
                        j28 = 72057594037927936L;
                    } else {
                        j28 = 36028797018963968L;
                    }
                    j13 |= j28;
                }
                if (z20) {
                    i30 = 0;
                } else {
                    i30 = 8;
                }
                if (z24) {
                    i31 = 0;
                } else {
                    i31 = 8;
                }
                i21 = i31;
                i20 = i30;
            } else {
                i20 = 0;
                z20 = false;
                i21 = 0;
            }
            if ((j13 & 134217728) != 0) {
                zIsEmpty = false;
            } else {
                zIsEmpty = false;
            }
            if ((j13 & 258) != 0) {
                if (!z14) {
                    str5 = null;
                }
                str18 = str5;
            } else {
                str18 = null;
            }
            j22 = j13 & 322;
            if (j22 != 0) {
                if (z11) {
                    zIsEmpty = true;
                }
                if (j22 != 0) {
                    if (zIsEmpty) {
                        j27 = 281474976710656L;
                    } else {
                        j27 = 140737488355328L;
                    }
                    j13 |= j27;
                }
                if (zIsEmpty) {
                    i29 = 4;
                } else {
                    i29 = 0;
                }
                i22 = i29;
            } else {
                i22 = 0;
            }
            if ((j13 & 288230376151711744L) != 0) {
                if (item != null) {
                    cta = item.getCta();
                }
                if (cta != null) {
                    imageUrl2 = cta.getImageUrl();
                }
                z21 = !TextUtils.isEmpty(imageUrl2);
            }
            if ((j13 & 4194304) != 0) {
                if (item2 != null) {
                    cta2 = item2.getCta();
                }
                if (cta2 != null) {
                    imageUrl3 = cta2.getImageUrl();
                }
                z23 = !TextUtils.isEmpty(imageUrl3);
            } else {
                z23 = false;
            }
            j23 = j13 & 388;
            if (j23 != 0) {
                if (!z22) {
                    z23 = false;
                }
                if (j23 != 0) {
                    if (z23) {
                        j26 = 1125899906842624L;
                    } else {
                        j26 = 562949953421312L;
                    }
                    j13 |= j26;
                }
                if (z23) {
                    i28 = 0;
                } else {
                    i28 = 8;
                }
                i23 = i28;
            } else {
                i23 = 0;
            }
            j24 = j13 & 322;
            if (j24 != 0) {
                if (!z20) {
                    z21 = false;
                }
                if (j24 != 0) {
                    if (z21) {
                        j25 = 262144;
                    } else {
                        j25 = 131072;
                    }
                    j13 |= j25;
                }
                if (z21) {
                    i27 = 0;
                } else {
                    i27 = 8;
                }
                i24 = i27;
            } else {
                i24 = 0;
            }
            if ((j13 & 256) != 0) {
                this.cashbackOverlay.setOnClickListener(this.mCallback21);
                this.cashbackRefreshOverlay.setOnClickListener(this.mCallback22);
                this.expiryOverlay.setOnClickListener(this.mCallback23);
                this.expiryRefreshOverlay.setOnClickListener(this.mCallback24);
            }
            if ((j13 & 260) != 0) {
                this.cashbackOverlay.setVisibility(i13);
                cozkde5.XbU7b.osx7Pl0E(this.cashbackPointsRefresh, str17);
                AppCompatTextView appCompatTextView1113 = this.cashbackPointsRefresh;
                RecoWidgetViewBindings.setSubtitleColor(appCompatTextView1113, str11, VI3TfJlk.getColorFromResource(appCompatTextView1113, R.color.blue), 0, false, null, false);
                cozkde5.XbU7b.osx7Pl0E(this.cashbackPointsText, str13);
                this.cashbackPointsText.setVisibility(i15);
                i25 = 4;
                if (VI3TfJlk.getBuildSdkInt() >= 4) {
                    this.cashbackRefreshOverlay.setContentDescription(str17);
                }
            } else {
                i25 = 4;
            }
            if ((j13 & 388) != 0) {
                CommonAccessibilityBindings.setAccessibilityItemContentDescription(this.cashbackOverlay, item2, str7, null);
                this.cashbackPointsRefresh.setVisibility(i19);
                this.cashbackPointsRefreshIcon.setVisibility(i23);
                cozkde5.XbU7b.osx7Pl0E(this.cashbackPointsValue, str15);
                this.cashbackPointsValue.setVisibility(i16);
                this.cashbackRefreshOverlay.setVisibility(i18);
            }
            if ((j13 & 276) != 0) {
                i26 = i12;
                ClickableRVChildViewHolder.setImageUrl(this.cashbackPointsRefreshIcon, imageUrl3, 0, false, false, 0, null, false, customAction3, true);
                AppCompatTextView appCompatTextView1114 = this.cashbackPointsText;
                customAction = customAction3;
                RecoWidgetViewBindings.setSubtitleColor(appCompatTextView1114, str8, VI3TfJlk.getColorFromResource(appCompatTextView1114, R.color.title_color_regular), VI3TfJlk.getColorFromResource(this.cashbackPointsText, R.color.title_color_dark), false, customAction, false);
            } else {
                i26 = i12;
                customAction = customAction3;
            }
            if ((j13 & 272) != 0) {
                CommonTextBindings.setTitleTextThemeWithoutFontChange(this.cashbackPointsValue, customAction);
                CommonTextBindings.setTitleTextThemeWithoutFontChange(this.expiryPointsValue, customAction);
                CommonTextBindings.setTitleTextThemeWithoutFontChange(this.viewName, customAction);
            }
            if ((j13 & 289) != 0) {
                CommonAccessibilityBindings.setAccessibilityTitleContentDescription(this.clParent, view, str);
                this.emptyView.setVisibility(i10);
                this.impressionLogic.setVisibility(i10);
                cozkde5.XbU7b.osx7Pl0E(this.viewName, str);
                this.viewName.setVisibility(i10);
                CommonAccessibilityBindings.setTitleContentDescription(this.viewName, str);
            }
            if ((j13 & 322) != 0) {
                this.divider.setVisibility(i22);
                CommonAccessibilityBindings.setAccessibilityItemContentDescription(this.expiryOverlay, item, str3, null);
                this.expiryPointsRefresh.setVisibility(i20);
                this.expiryPointsRefreshIcon.setVisibility(i24);
                cozkde5.XbU7b.osx7Pl0E(this.expiryPointsValue, str16);
                this.expiryPointsValue.setVisibility(i14);
                this.expiryRefreshOverlay.setVisibility(i21);
            }
            if ((j13 & 258) != 0) {
                this.expiryOverlay.setVisibility(i26);
                str19 = str14;
                cozkde5.XbU7b.osx7Pl0E(this.expiryPointsRefresh, str19);
                AppCompatTextView appCompatTextView1115 = this.expiryPointsRefresh;
                RecoWidgetViewBindings.setSubtitleColor(appCompatTextView1115, labelTextColor, VI3TfJlk.getColorFromResource(appCompatTextView1115, R.color.blue), 0, false, null, false);
                cozkde5.XbU7b.osx7Pl0E(this.expiryPointsText, str18);
                this.expiryPointsText.setVisibility(i17);
                if (VI3TfJlk.getBuildSdkInt() >= i25) {
                    this.expiryRefreshOverlay.setContentDescription(str19);
                }
            }
            if ((j13 & 274) != 0) {
                customAction2 = customAction;
                ClickableRVChildViewHolder.setImageUrl(this.expiryPointsRefreshIcon, imageUrl2, 0, false, false, 0, null, false, customAction2, true);
                AppCompatTextView appCompatTextView1116 = this.expiryPointsText;
                RecoWidgetViewBindings.setSubtitleColor(appCompatTextView1116, str6, VI3TfJlk.getColorFromResource(appCompatTextView1116, R.color.title_color_regular), VI3TfJlk.getColorFromResource(this.expiryPointsText, R.color.title_color_dark), false, customAction2, false);
            } else {
                customAction2 = customAction;
            }
            if ((j13 & 257) != 0) {
                if (VI3TfJlk.getBuildSdkInt() >= i25) {
                    this.viewTabImage.setContentDescription(str2);
                }
                this.viewTabImage.setVisibility(i11);
            }
            if ((j13 & 273) != 0) {
                ClickableRVChildViewHolder.setImageUrl(this.viewTabImage, imageUrl, 0, false, true, 0, null, false, customAction2, false);
                CommonColorBindings.setDarkForegroundWithUrlAction(this.viewTabImage, str12, customAction2);
            }
        }
        zIsEmpty3 = false;
        if ((j13 & 18014398509481984L) != 0) {
            z17 = !TextUtils.isEmpty(str10);
        } else {
            z17 = false;
        }
        j14 = j13 & 322;
        if (j14 != 0) {
            if (z12) {
                z18 = zIsEmpty3;
            } else {
                z18 = false;
            }
            if (!z12) {
                z16 = false;
            }
            if (j14 != 0) {
                if (z18) {
                    j13 |= 4096;
                    j11 |= 1;
                } else {
                    j13 |= -9223372036854773760L;
                }
            }
            if ((j13 & 322) != 0) {
                if (z16) {
                    j35 = 4672924418048L;
                } else {
                    j35 = 2336462209024L;
                }
                j13 |= j35;
            }
            if (z16) {
                i36 = 0;
            } else {
                i36 = 4;
            }
            i14 = i36;
        } else {
            z16 = false;
            z18 = false;
            i14 = 0;
        }
        j15 = j13 & 260;
        if (j15 != 0) {
            if (z13) {
                z19 = z17;
            } else {
                z19 = false;
            }
            if (j15 != 0) {
                if (z19) {
                    j34 = 1099528404992L;
                } else {
                    j34 = 549764202496L;
                }
                j13 |= j34;
            }
            if (z19) {
                i35 = 0;
            } else {
                i35 = 4;
            }
            i15 = i35;
        } else {
            i15 = 0;
            z19 = false;
        }
        j16 = j13 & 388;
        if (j16 != 0) {
            if (!z13) {
                zIsEmpty2 = false;
            }
            if (!z13) {
                z15 = false;
            }
            if (j16 != 0) {
                if (zIsEmpty2) {
                    j33 = 67109888;
                } else {
                    j33 = 33554944;
                }
                j13 |= j33;
            }
            if ((j13 & 388) != 0) {
                if (z15) {
                    j13 |= 4503599627370496L;
                    j32 = 4;
                } else {
                    j13 |= 2251799813685248L;
                    j32 = 2;
                }
                j11 |= j32;
            }
            if (z15) {
                i34 = 0;
            } else {
                i34 = 4;
            }
            j17 = j11;
            i16 = i34;
        } else {
            j17 = j11;
            i16 = 0;
            zIsEmpty2 = false;
            z15 = false;
        }
        j18 = j13 & 258;
        if (j18 != 0) {
            if (!z12) {
                z14 = false;
            }
            if (j18 != 0) {
                if (z14) {
                    j31 = 17592186109952L;
                } else {
                    j31 = 8796093054976L;
                }
                j13 |= j31;
            }
            if (z14) {
                i17 = 0;
            } else {
                i17 = 4;
            }
        } else {
            i17 = 0;
            z14 = false;
        }
        if ((j13 & 273) != 0) {
            if (!z10) {
                url = "";
            }
            str12 = url;
        } else {
            str12 = null;
        }
        if ((j13 & 260) != 0) {
            if (z19) {
                str20 = str10;
            } else {
                str20 = null;
            }
            str13 = str20;
        } else {
            str13 = null;
        }
        if ((j13 & 17609365917696L) == 0) {
            if ((j13 & 17609365913600L) != 0) {
                if (item != null) {
                    str5 = item.getmName();
                }
                if ((j13 & 17179869184L) != 0) {
                    zIsEmpty = TextUtils.isEmpty(str5);
                }
            }
            j19 = j13 & 4096;
            if (j19 == 0) {
            }
            if (item != null) {
                cta = item.getCta();
            }
            if (j19 != 0) {
                if (cta != null) {
                    label = cta.getLabel();
                }
                z20 = !TextUtils.isEmpty(label);
            } else {
                z20 = false;
            }
            if ((j17 & 1) != 0) {
                if (cta != null) {
                    imageUrl2 = cta.getImageUrl();
                }
                z21 = !TextUtils.isEmpty(imageUrl2);
                str14 = label;
            } else {
                str14 = label;
                z21 = false;
            }
        } else {
            if ((j13 & 17609365913600L) != 0) {
                if (item != null) {
                    str5 = item.getmName();
                }
                if ((j13 & 17179869184L) != 0) {
                    zIsEmpty = TextUtils.isEmpty(str5);
                }
            }
            j19 = j13 & 4096;
            if (j19 == 0) {
            }
            if (item != null) {
                cta = item.getCta();
            }
            if (j19 != 0) {
                if (cta != null) {
                    label = cta.getLabel();
                }
                z20 = !TextUtils.isEmpty(label);
            } else {
                z20 = false;
            }
            if ((j17 & 1) != 0) {
                if (cta != null) {
                    imageUrl2 = cta.getImageUrl();
                }
                z21 = !TextUtils.isEmpty(imageUrl2);
                str14 = label;
            } else {
                str14 = label;
                z21 = false;
            }
        }
        if ((j13 & 322) != 0) {
            str4 = null;
        } else {
            str4 = null;
        }
        j20 = j13 & 388;
        if (j20 != 0) {
            if (!z15) {
                str9 = null;
            }
            str15 = str9;
        } else {
            str15 = null;
        }
        if ((j13 & 1024) != 0) {
            z17 = !TextUtils.isEmpty(str10);
        }
        if ((j13 & 67108864) != 0) {
            if (item2 != null) {
                cta2 = item2.getCta();
            }
            if (cta2 != null) {
                label2 = cta2.getLabel();
            }
            z22 = !TextUtils.isEmpty(label2);
        } else {
            z22 = false;
        }
        str16 = str4;
        str17 = label2;
        if (j20 != 0) {
            if (!zIsEmpty2) {
                z17 = false;
            }
            if (!zIsEmpty2) {
                z22 = false;
            }
            if (j20 != 0) {
                if (z22) {
                    j30 = 70368748371968L;
                } else {
                    j30 = 35184374185984L;
                }
                j13 |= j30;
            }
            if (z17) {
                i32 = 0;
            } else {
                i32 = 8;
            }
            if (z22) {
                i33 = 0;
            } else {
                i33 = 8;
            }
            i18 = i32;
            i19 = i33;
        } else {
            i18 = 0;
            i19 = 0;
            z22 = false;
        }
        j21 = j13 & 322;
        if (j21 != 0) {
            if (!z18) {
                z20 = false;
            }
            if (z18) {
                z24 = z21;
            } else {
                z24 = false;
            }
            if (j21 != 0) {
                if (z20) {
                    j29 = 288230380446679040L;
                } else {
                    j29 = 144115190223339520L;
                }
                j13 |= j29;
            }
            if ((j13 & 322) != 0) {
                if (z24) {
                    j28 = 72057594037927936L;
                } else {
                    j28 = 36028797018963968L;
                }
                j13 |= j28;
            }
            if (z20) {
                i30 = 0;
            } else {
                i30 = 8;
            }
            if (z24) {
                i31 = 0;
            } else {
                i31 = 8;
            }
            i21 = i31;
            i20 = i30;
        } else {
            i20 = 0;
            z20 = false;
            i21 = 0;
        }
        if ((j13 & 134217728) != 0) {
            zIsEmpty = false;
        } else {
            zIsEmpty = false;
        }
        if ((j13 & 258) != 0) {
            if (!z14) {
                str5 = null;
            }
            str18 = str5;
        } else {
            str18 = null;
        }
        j22 = j13 & 322;
        if (j22 != 0) {
            if (z11) {
                zIsEmpty = true;
            }
            if (j22 != 0) {
                if (zIsEmpty) {
                    j27 = 281474976710656L;
                } else {
                    j27 = 140737488355328L;
                }
                j13 |= j27;
            }
            if (zIsEmpty) {
                i29 = 4;
            } else {
                i29 = 0;
            }
            i22 = i29;
        } else {
            i22 = 0;
        }
        if ((j13 & 288230376151711744L) != 0) {
            if (item != null) {
                cta = item.getCta();
            }
            if (cta != null) {
                imageUrl2 = cta.getImageUrl();
            }
            z21 = !TextUtils.isEmpty(imageUrl2);
        }
        if ((j13 & 4194304) != 0) {
            if (item2 != null) {
                cta2 = item2.getCta();
            }
            if (cta2 != null) {
                imageUrl3 = cta2.getImageUrl();
            }
            z23 = !TextUtils.isEmpty(imageUrl3);
        } else {
            z23 = false;
        }
        j23 = j13 & 388;
        if (j23 != 0) {
            if (!z22) {
                z23 = false;
            }
            if (j23 != 0) {
                if (z23) {
                    j26 = 1125899906842624L;
                } else {
                    j26 = 562949953421312L;
                }
                j13 |= j26;
            }
            if (z23) {
                i28 = 0;
            } else {
                i28 = 8;
            }
            i23 = i28;
        } else {
            i23 = 0;
        }
        j24 = j13 & 322;
        if (j24 != 0) {
            if (!z20) {
                z21 = false;
            }
            if (j24 != 0) {
                if (z21) {
                    j25 = 262144;
                } else {
                    j25 = 131072;
                }
                j13 |= j25;
            }
            if (z21) {
                i27 = 0;
            } else {
                i27 = 8;
            }
            i24 = i27;
        } else {
            i24 = 0;
        }
        if ((j13 & 256) != 0) {
            this.cashbackOverlay.setOnClickListener(this.mCallback21);
            this.cashbackRefreshOverlay.setOnClickListener(this.mCallback22);
            this.expiryOverlay.setOnClickListener(this.mCallback23);
            this.expiryRefreshOverlay.setOnClickListener(this.mCallback24);
        }
        if ((j13 & 260) != 0) {
            this.cashbackOverlay.setVisibility(i13);
            cozkde5.XbU7b.osx7Pl0E(this.cashbackPointsRefresh, str17);
            AppCompatTextView appCompatTextView1117 = this.cashbackPointsRefresh;
            RecoWidgetViewBindings.setSubtitleColor(appCompatTextView1117, str11, VI3TfJlk.getColorFromResource(appCompatTextView1117, R.color.blue), 0, false, null, false);
            cozkde5.XbU7b.osx7Pl0E(this.cashbackPointsText, str13);
            this.cashbackPointsText.setVisibility(i15);
            i25 = 4;
            if (VI3TfJlk.getBuildSdkInt() >= 4) {
                this.cashbackRefreshOverlay.setContentDescription(str17);
            }
        } else {
            i25 = 4;
        }
        if ((j13 & 388) != 0) {
            CommonAccessibilityBindings.setAccessibilityItemContentDescription(this.cashbackOverlay, item2, str7, null);
            this.cashbackPointsRefresh.setVisibility(i19);
            this.cashbackPointsRefreshIcon.setVisibility(i23);
            cozkde5.XbU7b.osx7Pl0E(this.cashbackPointsValue, str15);
            this.cashbackPointsValue.setVisibility(i16);
            this.cashbackRefreshOverlay.setVisibility(i18);
        }
        if ((j13 & 276) != 0) {
            i26 = i12;
            ClickableRVChildViewHolder.setImageUrl(this.cashbackPointsRefreshIcon, imageUrl3, 0, false, false, 0, null, false, customAction3, true);
            AppCompatTextView appCompatTextView1118 = this.cashbackPointsText;
            customAction = customAction3;
            RecoWidgetViewBindings.setSubtitleColor(appCompatTextView1118, str8, VI3TfJlk.getColorFromResource(appCompatTextView1118, R.color.title_color_regular), VI3TfJlk.getColorFromResource(this.cashbackPointsText, R.color.title_color_dark), false, customAction, false);
        } else {
            i26 = i12;
            customAction = customAction3;
        }
        if ((j13 & 272) != 0) {
            CommonTextBindings.setTitleTextThemeWithoutFontChange(this.cashbackPointsValue, customAction);
            CommonTextBindings.setTitleTextThemeWithoutFontChange(this.expiryPointsValue, customAction);
            CommonTextBindings.setTitleTextThemeWithoutFontChange(this.viewName, customAction);
        }
        if ((j13 & 289) != 0) {
            CommonAccessibilityBindings.setAccessibilityTitleContentDescription(this.clParent, view, str);
            this.emptyView.setVisibility(i10);
            this.impressionLogic.setVisibility(i10);
            cozkde5.XbU7b.osx7Pl0E(this.viewName, str);
            this.viewName.setVisibility(i10);
            CommonAccessibilityBindings.setTitleContentDescription(this.viewName, str);
        }
        if ((j13 & 322) != 0) {
            this.divider.setVisibility(i22);
            CommonAccessibilityBindings.setAccessibilityItemContentDescription(this.expiryOverlay, item, str3, null);
            this.expiryPointsRefresh.setVisibility(i20);
            this.expiryPointsRefreshIcon.setVisibility(i24);
            cozkde5.XbU7b.osx7Pl0E(this.expiryPointsValue, str16);
            this.expiryPointsValue.setVisibility(i14);
            this.expiryRefreshOverlay.setVisibility(i21);
        }
        if ((j13 & 258) != 0) {
            this.expiryOverlay.setVisibility(i26);
            str19 = str14;
            cozkde5.XbU7b.osx7Pl0E(this.expiryPointsRefresh, str19);
            AppCompatTextView appCompatTextView1119 = this.expiryPointsRefresh;
            RecoWidgetViewBindings.setSubtitleColor(appCompatTextView1119, labelTextColor, VI3TfJlk.getColorFromResource(appCompatTextView1119, R.color.blue), 0, false, null, false);
            cozkde5.XbU7b.osx7Pl0E(this.expiryPointsText, str18);
            this.expiryPointsText.setVisibility(i17);
            if (VI3TfJlk.getBuildSdkInt() >= i25) {
                this.expiryRefreshOverlay.setContentDescription(str19);
            }
        }
        if ((j13 & 274) != 0) {
            customAction2 = customAction;
            ClickableRVChildViewHolder.setImageUrl(this.expiryPointsRefreshIcon, imageUrl2, 0, false, false, 0, null, false, customAction2, true);
            AppCompatTextView appCompatTextView11110 = this.expiryPointsText;
            RecoWidgetViewBindings.setSubtitleColor(appCompatTextView11110, str6, VI3TfJlk.getColorFromResource(appCompatTextView11110, R.color.title_color_regular), VI3TfJlk.getColorFromResource(this.expiryPointsText, R.color.title_color_dark), false, customAction2, false);
        } else {
            customAction2 = customAction;
        }
        if ((j13 & 257) != 0) {
            if (VI3TfJlk.getBuildSdkInt() >= i25) {
                this.viewTabImage.setContentDescription(str2);
            }
            this.viewTabImage.setVisibility(i11);
        }
        if ((j13 & 273) != 0) {
            ClickableRVChildViewHolder.setImageUrl(this.viewTabImage, imageUrl, 0, false, true, 0, null, false, customAction2, false);
            CommonColorBindings.setDarkForegroundWithUrlAction(this.viewTabImage, str12, customAction2);
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                if (this.mDirtyFlags == 0 && this.mDirtyFlags_1 == 0) {
                    return false;
                }
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void invalidateAll() {
        synchronized (this) {
            this.mDirtyFlags = 256L;
            this.mDirtyFlags_1 = 0L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        if (i10 == 0) {
            return onChangeView((net.one97.storefront.modal.sfcommon.View) obj, i11);
        }
        if (i10 == 1) {
            return onChangeItem2Model((Item) obj, i11);
        }
        if (i10 != 2) {
            return false;
        }
        return onChangeItem1Model((Item) obj, i11);
    }

    @Override // net.one97.storefront.databinding.LytButton2xBinding
    public void setCustomAction(CustomAction customAction) {
        this.mCustomAction = customAction;
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        notifyPropertyChanged(BR.customAction);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.LytButton2xBinding
    public void setHandler(ClickableRVChildViewHolder clickableRVChildViewHolder) {
        this.mHandler = clickableRVChildViewHolder;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.LytButton2xBinding
    public void setItem1Model(Item item) {
        updateRegistration(2, item);
        this.mItem1Model = item;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.item1Model);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.LytButton2xBinding
    public void setItem2Model(Item item) {
        updateRegistration(1, item);
        this.mItem2Model = item;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.item2Model);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.view == i10) {
            setView((net.one97.storefront.modal.sfcommon.View) obj);
            return true;
        }
        if (BR.item2Model == i10) {
            setItem2Model((Item) obj);
            return true;
        }
        if (BR.handler == i10) {
            setHandler((ClickableRVChildViewHolder) obj);
            return true;
        }
        if (BR.customAction == i10) {
            setCustomAction((CustomAction) obj);
            return true;
        }
        if (BR.item1Model != i10) {
            return false;
        }
        setItem1Model((Item) obj);
        return true;
    }

    @Override // net.one97.storefront.databinding.LytButton2xBinding
    public void setView(net.one97.storefront.modal.sfcommon.View view) {
        updateRegistration(0, view);
        this.mView = view;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.view);
        super.requestRebind();
    }

    private LytButton2xBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 3, (Group) objArr[24], (View) objArr[4], (AppCompatTextView) objArr[6], (SFBaseImageView) objArr[7], (AppCompatTextView) objArr[8], (AppCompatTextView) objArr[5], (View) objArr[9], (ConstraintLayout) objArr[0], (View) objArr[10], (View) objArr[2], (Barrier) objArr[22], (View) objArr[11], (AppCompatTextView) objArr[13], (SFBaseImageView) objArr[14], (AppCompatTextView) objArr[15], (AppCompatTextView) objArr[12], (View) objArr[16], (Guideline) objArr[21], (Guideline) objArr[19], (Guideline) objArr[18], (Guideline) objArr[20], (SFBaseImageView) objArr[23], (View) objArr[3], (ShimmerFrameLayout) objArr[25], (LinearLayout) objArr[26], (AppCompatTextView) objArr[1], (SFBaseImageView) objArr[17]);
        this.mDirtyFlags = -1L;
        this.mDirtyFlags_1 = -1L;
        this.cashbackOverlay.setTag(null);
        this.cashbackPointsRefresh.setTag(null);
        this.cashbackPointsRefreshIcon.setTag(null);
        this.cashbackPointsText.setTag(null);
        this.cashbackPointsValue.setTag(null);
        this.cashbackRefreshOverlay.setTag(null);
        this.clParent.setTag(null);
        this.divider.setTag(null);
        this.emptyView.setTag(null);
        this.expiryOverlay.setTag(null);
        this.expiryPointsRefresh.setTag(null);
        this.expiryPointsRefreshIcon.setTag(null);
        this.expiryPointsText.setTag(null);
        this.expiryPointsValue.setTag(null);
        this.expiryRefreshOverlay.setTag(null);
        this.impressionLogic.setTag(null);
        this.viewName.setTag(null);
        this.viewTabImage.setTag(null);
        setRootTag(view);
        this.mCallback23 = new OnClickListener(this, 3);
        this.mCallback24 = new OnClickListener(this, 4);
        this.mCallback21 = new OnClickListener(this, 1);
        this.mCallback22 = new OnClickListener(this, 2);
        invalidateAll();
    }
}
