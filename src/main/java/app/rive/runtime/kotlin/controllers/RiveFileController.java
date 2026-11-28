package app.rive.runtime.kotlin.controllers;

import android.graphics.PointF;
import android.graphics.RectF;
import app.rive.runtime.kotlin.ChangedInput;
import app.rive.runtime.kotlin.Observable;
import app.rive.runtime.kotlin.RiveAnimationView;
import app.rive.runtime.kotlin.core.AdvanceResult;
import app.rive.runtime.kotlin.core.Alignment;
import app.rive.runtime.kotlin.core.Artboard;
import app.rive.runtime.kotlin.core.Direction;
import app.rive.runtime.kotlin.core.File;
import app.rive.runtime.kotlin.core.Fit;
import app.rive.runtime.kotlin.core.Helpers;
import app.rive.runtime.kotlin.core.LayerState;
import app.rive.runtime.kotlin.core.LinearAnimationInstance;
import app.rive.runtime.kotlin.core.Loop;
import app.rive.runtime.kotlin.core.PlayableInstance;
import app.rive.runtime.kotlin.core.RefCount;
import app.rive.runtime.kotlin.core.RiveEvent;
import app.rive.runtime.kotlin.core.SMIBoolean;
import app.rive.runtime.kotlin.core.SMIInput;
import app.rive.runtime.kotlin.core.SMINumber;
import app.rive.runtime.kotlin.core.SMITrigger;
import app.rive.runtime.kotlin.core.StateMachineInstance;
import app.rive.runtime.kotlin.core.ViewModelInstance;
import app.rive.runtime.kotlin.core.errors.StateMachineException;
import app.rive.runtime.kotlin.core.errors.StateMachineInputException;
import app.rive.runtime.kotlin.core.errors.TextValueRunException;
import app.rive.runtime.kotlin.core.errors.ViewModelException;
import app.rive.runtime.kotlin.renderers.PointerEvents;
import com.paytmbank.walletnew.provider.AddMoneyDeepLinkConstant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0096\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0019\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u001e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 ß\u00012\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0006ß\u0001à\u0001á\u0001BK\b\u0016\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rj\u0004\u0018\u0001`\u000f¢\u0006\u0002\u0010\u0010B[\b\u0000\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rj\u0004\u0018\u0001`\u000f\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\u0002\u0010\u0014J\u0010\u0010\u0088\u0001\u001a\u00020\u000e2\u0007\u0010\u0089\u0001\u001a\u00020\u0017J\u0012\u0010\u008a\u0001\u001a\u00020\u000e2\u0007\u0010\u008b\u0001\u001a\u00020JH\u0007J\u0018\u0010)\u001a\b\u0012\u0004\u0012\u00020&0(2\b\u0010\u008c\u0001\u001a\u00030\u008d\u0001H\u0002J\u001f\u0010)\u001a\b\u0012\u0004\u0012\u00020&0(2\u000f\u0010\u008e\u0001\u001a\n\u0012\u0005\u0012\u00030\u008d\u00010\u008f\u0001H\u0002J\u0006\u0010\u0006\u001a\u00020\u000eJ)\u0010\u0090\u0001\u001a\u00020\u000e2\b\u0010\u0091\u0001\u001a\u00030\u008d\u00012\b\u0010\u0092\u0001\u001a\u00030\u008d\u00012\f\b\u0002\u0010\u0093\u0001\u001a\u0005\u0018\u00010\u008d\u0001J\u001b\u0010\u0094\u0001\u001a\u00020\u000e2\b\u0010\u0092\u0001\u001a\u00030\u008d\u00012\b\u0010\u0093\u0001\u001a\u00030\u008d\u0001J\u0019\u0010\u0095\u0001\u001a\b\u0012\u0004\u0012\u00020h0(2\b\u0010\u008c\u0001\u001a\u00030\u008d\u0001H\u0002J\u0014\u0010\u0096\u0001\u001a\u0005\u0018\u00010\u008d\u00012\b\u0010\u0097\u0001\u001a\u00030\u008d\u0001J\u001e\u0010\u0096\u0001\u001a\u0005\u0018\u00010\u008d\u00012\b\u0010\u0097\u0001\u001a\u00030\u008d\u00012\b\u0010\u0093\u0001\u001a\u00030\u008d\u0001J\u000e\u0010\u0098\u0001\u001a\u0004\u0018\u00010J¢\u0006\u0002\u0010MJ\u0012\u0010\u0099\u0001\u001a\u00020\u000e2\u0007\u0010\u008b\u0001\u001a\u00020JH\u0003J\u0013\u0010\u009a\u0001\u001a\u00020\u000e2\b\u0010\u009b\u0001\u001a\u00030\u009c\u0001H\u0002J\u0013\u0010\u009d\u0001\u001a\u00020\u000e2\b\u0010\u009e\u0001\u001a\u00030\u009f\u0001H\u0002J\u0013\u0010 \u0001\u001a\u00020\u000e2\b\u0010\u009e\u0001\u001a\u00030\u009f\u0001H\u0002J\u0013\u0010¡\u0001\u001a\u00020\u000e2\b\u0010\u009e\u0001\u001a\u00030\u009f\u0001H\u0002J\u001c\u0010¢\u0001\u001a\u00020\u000e2\u0007\u0010£\u0001\u001a\u00020h2\b\u0010¤\u0001\u001a\u00030¥\u0001H\u0002J\u0013\u0010¦\u0001\u001a\u00020\u000e2\b\u0010\u009e\u0001\u001a\u00030\u009f\u0001H\u0002J\u0007\u0010§\u0001\u001a\u00020\u000eJ\u0012\u0010§\u0001\u001a\u00020\u000e2\u0007\u0010¨\u0001\u001a\u00020&H\u0002J\u0012\u0010§\u0001\u001a\u00020\u000e2\u0007\u0010£\u0001\u001a\u00020hH\u0002J\u001c\u0010§\u0001\u001a\u00020\u000e2\b\u0010\u008c\u0001\u001a\u00030\u008d\u00012\t\b\u0002\u0010©\u0001\u001a\u00020\u0007J\"\u0010§\u0001\u001a\u00020\u000e2\u000e\u0010\u008e\u0001\u001a\t\u0012\u0005\u0012\u00030\u008d\u00010(2\t\b\u0002\u0010ª\u0001\u001a\u00020\u0007J*\u0010«\u0001\u001a\u00020\u000e2\u0007\u0010¬\u0001\u001a\u00020&2\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u00ad\u0001\u001a\u00030®\u0001H\u0000¢\u0006\u0003\b¯\u0001J(\u0010«\u0001\u001a\u00020\u000e2\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u00ad\u0001\u001a\u00030®\u00012\t\b\u0002\u0010°\u0001\u001a\u00020\u0007J#\u0010«\u0001\u001a\u00020\u000e2\u0007\u0010±\u0001\u001a\u00020h2\t\b\u0002\u0010²\u0001\u001a\u00020\u0007H\u0000¢\u0006\u0003\b¯\u0001J=\u0010«\u0001\u001a\u00020\u000e2\b\u0010\u008c\u0001\u001a\u00030\u008d\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u00ad\u0001\u001a\u00030®\u00012\t\b\u0002\u0010©\u0001\u001a\u00020\u00072\t\b\u0002\u0010°\u0001\u001a\u00020\u0007JC\u0010«\u0001\u001a\u00020\u000e2\u000e\u0010\u008e\u0001\u001a\t\u0012\u0005\u0012\u00030\u008d\u00010(2\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u00ad\u0001\u001a\u00030®\u00012\t\b\u0002\u0010ª\u0001\u001a\u00020\u00072\t\b\u0002\u0010°\u0001\u001a\u00020\u0007J?\u0010³\u0001\u001a\u00020\u000e2\b\u0010\u008c\u0001\u001a\u00030\u008d\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u00ad\u0001\u001a\u00030®\u00012\t\b\u0002\u0010©\u0001\u001a\u00020\u00072\t\b\u0002\u0010°\u0001\u001a\u00020\u0007H\u0002J#\u0010´\u0001\u001a\u00020\u000e2\b\u0010µ\u0001\u001a\u00030¶\u00012\u0007\u0010·\u0001\u001a\u00020J2\u0007\u0010¸\u0001\u001a\u00020JJ\t\u0010¹\u0001\u001a\u00020\u000eH\u0003J8\u0010º\u0001\u001a\u00020\u000e2\b\u0010\u0091\u0001\u001a\u00030\u008d\u00012\b\u0010\u0092\u0001\u001a\u00030\u008d\u00012\u000b\b\u0002\u0010\u0019\u001a\u0005\u0018\u00010»\u00012\f\b\u0002\u0010\u0093\u0001\u001a\u0005\u0018\u00010\u008d\u0001H\u0002J(\u0010¼\u0001\u001a\u00020\u000e2\u0014\u0010½\u0001\u001a\u000b\u0012\u0006\b\u0001\u0012\u00020\u00130¾\u0001\"\u00020\u0013H\u0000¢\u0006\u0006\b¿\u0001\u0010À\u0001J\u0012\u0010Á\u0001\u001a\u00020\u000e2\u0007\u0010\u0089\u0001\u001a\u00020\u0002H\u0016J\n\u0010Â\u0001\u001a\u00030Ã\u0001H\u0016J\u0010\u0010Ä\u0001\u001a\u00020\u000e2\u0007\u0010\u0089\u0001\u001a\u00020\u0017J\u000f\u0010Å\u0001\u001a\u00020\u000eH\u0000¢\u0006\u0003\bÆ\u0001J\u001b\u0010Ç\u0001\u001a\u00020\u00072\u0007\u0010±\u0001\u001a\u00020h2\u0007\u0010\u008b\u0001\u001a\u00020JH\u0002J\u0013\u0010È\u0001\u001a\u00020\u000e2\b\u0010¤\u0001\u001a\u00030É\u0001H\u0007J\f\u0010Ê\u0001\u001a\u0005\u0018\u00010É\u0001H\u0007J\u0015\u0010Ë\u0001\u001a\u00020\u000e2\f\b\u0002\u0010Ì\u0001\u001a\u0005\u0018\u00010\u008d\u0001J\u0012\u0010Í\u0001\u001a\u00020\u000e2\u0007\u0010Î\u0001\u001a\u00020\u000bH\u0002J1\u0010Ï\u0001\u001a\u00020\u000e2\b\u0010\u0091\u0001\u001a\u00030\u008d\u00012\b\u0010\u0092\u0001\u001a\u00030\u008d\u00012\u0006\u0010\u0019\u001a\u00020\u00072\f\b\u0002\u0010\u0093\u0001\u001a\u0005\u0018\u00010\u008d\u0001J#\u0010Ð\u0001\u001a\u00020\u000e2\b\u0010\u0092\u0001\u001a\u00030\u008d\u00012\u0006\u0010\u0019\u001a\u00020\u00072\b\u0010\u0093\u0001\u001a\u00030\u008d\u0001J1\u0010Ñ\u0001\u001a\u00020\u000e2\b\u0010\u0091\u0001\u001a\u00030\u008d\u00012\b\u0010\u0092\u0001\u001a\u00030\u008d\u00012\u0006\u0010\u0019\u001a\u00020J2\f\b\u0002\u0010\u0093\u0001\u001a\u0005\u0018\u00010\u008d\u0001J#\u0010Ò\u0001\u001a\u00020\u000e2\b\u0010\u0092\u0001\u001a\u00030\u008d\u00012\u0006\u0010\u0019\u001a\u00020J2\b\u0010\u0093\u0001\u001a\u00030\u008d\u0001J\u001d\u0010Ó\u0001\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\t2\f\b\u0002\u0010Ô\u0001\u001a\u0005\u0018\u00010\u008d\u0001J\u001b\u0010Õ\u0001\u001a\u00020\u000e2\b\u0010\u0097\u0001\u001a\u00030\u008d\u00012\b\u0010Ö\u0001\u001a\u00030\u008d\u0001J%\u0010Õ\u0001\u001a\u00020\u000e2\b\u0010\u0097\u0001\u001a\u00030\u008d\u00012\b\u0010Ö\u0001\u001a\u00030\u008d\u00012\b\u0010\u0093\u0001\u001a\u00030\u008d\u0001J\u000f\u0010×\u0001\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020JJ\u0019\u0010Ø\u0001\u001a\u00020\u000e2\b\u0010Ù\u0001\u001a\u00030Ú\u0001H\u0000¢\u0006\u0003\bÛ\u0001J\u0019\u0010\u0081\u0001\u001a\b\u0012\u0004\u0012\u00020h0(2\b\u0010\u008c\u0001\u001a\u00030\u008d\u0001H\u0002J \u0010\u0081\u0001\u001a\b\u0012\u0004\u0012\u00020h0(2\u000f\u0010\u008e\u0001\u001a\n\u0012\u0005\u0012\u00030\u008d\u00010\u008f\u0001H\u0002J\u0012\u0010Ü\u0001\u001a\u00020\u000e2\u0007\u0010¨\u0001\u001a\u00020&H\u0002J\u0012\u0010Ü\u0001\u001a\u00020\u000e2\u0007\u0010£\u0001\u001a\u00020hH\u0002J\u0007\u0010Ý\u0001\u001a\u00020\u000eJ\u001c\u0010Ý\u0001\u001a\u00020\u000e2\b\u0010\u008c\u0001\u001a\u00030\u008d\u00012\t\b\u0002\u0010©\u0001\u001a\u00020\u0007J\"\u0010Ý\u0001\u001a\u00020\u000e2\u000e\u0010\u008e\u0001\u001a\t\u0012\u0005\u0012\u00030\u008d\u00010(2\t\b\u0002\u0010ª\u0001\u001a\u00020\u0007J\u0012\u0010Þ\u0001\u001a\u00020\u000e2\u0007\u0010\u0089\u0001\u001a\u00020\u0002H\u0016R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u000b@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR$\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0019\u001a\u00020\u001e@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R2\u0010$\u001a&\u0012\f\u0012\n '*\u0004\u0018\u00010&0& '*\u0012\u0012\f\u0012\n '*\u0004\u0018\u00010&0&\u0018\u00010(0%X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010)\u001a\b\u0012\u0004\u0012\u00020&0(8F¢\u0006\u0006\u001a\u0004\b*\u0010+R\u0011\u0010,\u001a\u00020-8F¢\u0006\u0006\u001a\u0004\b.\u0010/R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001c\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R*\u00106\u001a\u0012\u0012\u0004\u0012\u00020\u001707j\b\u0012\u0004\u0012\u00020\u0017`88FX\u0087\u0004¢\u0006\f\u0012\u0004\b9\u0010:\u001a\u0004\b;\u0010<R(\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\u0019\u001a\u0004\u0018\u00010\t@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R$\u0010B\u001a\u00020A2\u0006\u0010\u0019\u001a\u00020A@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u001a\u0010G\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u00101\"\u0004\bH\u00103R\u0011\u0010I\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\bI\u00101R*\u0010K\u001a\u0004\u0018\u00010J2\b\u0010\u0019\u001a\u0004\u0018\u00010J@FX\u0086\u000e¢\u0006\u0010\n\u0002\u0010P\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\u0014\u0010Q\u001a\u00020J8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bR\u0010SR$\u0010T\u001a\u00020J2\u0006\u0010\u0019\u001a\u00020J@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bU\u0010S\"\u0004\bV\u0010WR*\u0010X\u001a\u0012\u0012\u0004\u0012\u00020\u000207j\b\u0012\u0004\u0012\u00020\u0002`88FX\u0087\u0004¢\u0006\f\u0012\u0004\bY\u0010:\u001a\u0004\bZ\u0010<R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R(\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rj\u0004\u0018\u0001`\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR\u0017\u0010c\u001a\b\u0012\u0004\u0012\u00020&0d8F¢\u0006\u0006\u001a\u0004\be\u0010fR\u0017\u0010g\u001a\b\u0012\u0004\u0012\u00020h0d8F¢\u0006\u0006\u001a\u0004\bi\u0010fR2\u0010j\u001a&\u0012\f\u0012\n '*\u0004\u0018\u00010&0& '*\u0012\u0012\f\u0012\n '*\u0004\u0018\u00010&0&\u0018\u00010d0\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R!\u0010k\u001a\u0012\u0012\u0004\u0012\u00020&07j\b\u0012\u0004\u0012\u00020&`88F¢\u0006\u0006\u001a\u0004\bl\u0010<R2\u0010m\u001a&\u0012\f\u0012\n '*\u0004\u0018\u00010h0h '*\u0012\u0012\f\u0012\n '*\u0004\u0018\u00010h0h\u0018\u00010d0\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R!\u0010n\u001a\u0012\u0012\u0004\u0012\u00020h07j\b\u0012\u0004\u0012\u00020h`88F¢\u0006\u0006\u001a\u0004\bo\u0010<R\u001a\u0010p\u001a\u00020qX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\br\u0010s\"\u0004\bt\u0010uR\u001a\u0010v\u001a\u00020wX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bx\u0010y\"\u0004\bz\u0010{R\u0014\u0010|\u001a\u00020}X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b~\u0010\u007fR3\u0010\u0080\u0001\u001a&\u0012\f\u0012\n '*\u0004\u0018\u00010h0h '*\u0012\u0012\f\u0012\n '*\u0004\u0018\u00010h0h\u0018\u00010(0%X\u0082\u000e¢\u0006\u0002\n\u0000R\u0019\u0010\u0081\u0001\u001a\b\u0012\u0004\u0012\u00020h0(8F¢\u0006\u0007\u001a\u0005\b\u0082\u0001\u0010+R\u001e\u0010\u0083\u0001\u001a\u00020-X\u0086\u000e¢\u0006\u0011\n\u0000\u001a\u0005\b\u0084\u0001\u0010/\"\u0006\b\u0085\u0001\u0010\u0086\u0001R\u0013\u0010\u0087\u0001\u001a\u0004\u0018\u00010JX\u0082\u000e¢\u0006\u0004\n\u0002\u0010P¨\u0006â\u0001"}, d2 = {"Lapp/rive/runtime/kotlin/controllers/RiveFileController;", "Lapp/rive/runtime/kotlin/Observable;", "Lapp/rive/runtime/kotlin/controllers/RiveFileController$Listener;", "Lapp/rive/runtime/kotlin/core/RefCount;", SFConstants.LOOP, "Lapp/rive/runtime/kotlin/core/Loop;", SFConstants.AUTO_PLAY, "", "file", "Lapp/rive/runtime/kotlin/core/File;", "activeArtboard", "Lapp/rive/runtime/kotlin/core/Artboard;", "onStart", "Lkotlin/Function0;", "", "Lapp/rive/runtime/kotlin/controllers/OnStartCallback;", "(Lapp/rive/runtime/kotlin/core/Loop;ZLapp/rive/runtime/kotlin/core/File;Lapp/rive/runtime/kotlin/core/Artboard;Lkotlin/jvm/functions/Function0;)V", "changedInputs", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "Lapp/rive/runtime/kotlin/ChangedInput;", "(Lapp/rive/runtime/kotlin/core/Loop;ZLapp/rive/runtime/kotlin/core/File;Lapp/rive/runtime/kotlin/core/Artboard;Lkotlin/jvm/functions/Function0;Ljava/util/concurrent/ConcurrentLinkedQueue;)V", "_eventListeners", "", "Lapp/rive/runtime/kotlin/controllers/RiveFileController$RiveEventListener;", "_listeners", "value", "getActiveArtboard", "()Lapp/rive/runtime/kotlin/core/Artboard;", "setActiveArtboard", "(Lapp/rive/runtime/kotlin/core/Artboard;)V", "Lapp/rive/runtime/kotlin/core/Alignment;", "alignment", "getAlignment", "()Lapp/rive/runtime/kotlin/core/Alignment;", "setAlignment", "(Lapp/rive/runtime/kotlin/core/Alignment;)V", "animationList", "", "Lapp/rive/runtime/kotlin/core/LinearAnimationInstance;", "kotlin.jvm.PlatformType", "", "animations", "getAnimations", "()Ljava/util/List;", "artboardBounds", "Landroid/graphics/RectF;", "getArtboardBounds", "()Landroid/graphics/RectF;", "getAutoplay", "()Z", "setAutoplay", "(Z)V", "getChangedInputs$kotlin_release", "()Ljava/util/concurrent/ConcurrentLinkedQueue;", "eventListeners", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "getEventListeners$annotations", "()V", "getEventListeners", "()Ljava/util/HashSet;", "getFile", "()Lapp/rive/runtime/kotlin/core/File;", "setFile", "(Lapp/rive/runtime/kotlin/core/File;)V", "Lapp/rive/runtime/kotlin/core/Fit;", "fit", "getFit", "()Lapp/rive/runtime/kotlin/core/Fit;", "setFit", "(Lapp/rive/runtime/kotlin/core/Fit;)V", "isActive", "setActive", "isAdvancing", "", "layoutScaleFactor", "getLayoutScaleFactor", "()Ljava/lang/Float;", "setLayoutScaleFactor", "(Ljava/lang/Float;)V", "Ljava/lang/Float;", "layoutScaleFactorActive", "getLayoutScaleFactorActive$kotlin_release", "()F", "layoutScaleFactorAutomatic", "getLayoutScaleFactorAutomatic", "setLayoutScaleFactorAutomatic$kotlin_release", "(F)V", "listeners", "getListeners$annotations", "getListeners", "getLoop", "()Lapp/rive/runtime/kotlin/core/Loop;", "setLoop", "(Lapp/rive/runtime/kotlin/core/Loop;)V", "getOnStart", "()Lkotlin/jvm/functions/Function0;", "setOnStart", "(Lkotlin/jvm/functions/Function0;)V", "pausedAnimations", "", "getPausedAnimations", "()Ljava/util/Set;", "pausedStateMachines", "Lapp/rive/runtime/kotlin/core/StateMachineInstance;", "getPausedStateMachines", "playingAnimationSet", "playingAnimations", "getPlayingAnimations", "playingStateMachineSet", "playingStateMachines", "getPlayingStateMachines", "refs", "Ljava/util/concurrent/atomic/AtomicInteger;", "getRefs", "()Ljava/util/concurrent/atomic/AtomicInteger;", "setRefs", "(Ljava/util/concurrent/atomic/AtomicInteger;)V", "requireArtboardResize", "Ljava/util/concurrent/atomic/AtomicBoolean;", "getRequireArtboardResize$kotlin_release", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "setRequireArtboardResize$kotlin_release", "(Ljava/util/concurrent/atomic/AtomicBoolean;)V", "startStopLock", "Ljava/util/concurrent/locks/ReentrantLock;", "getStartStopLock$kotlin_release", "()Ljava/util/concurrent/locks/ReentrantLock;", "stateMachineList", "stateMachines", "getStateMachines", "targetBounds", "getTargetBounds", "setTargetBounds", "(Landroid/graphics/RectF;)V", "userSetVolume", "addEventListener", "listener", "advance", "elapsed", "animationName", "", "animationNames", "", "fireState", "stateMachineName", "inputName", "path", "fireStateAtPath", "getOrCreateStateMachines", "getTextRunValue", "textRunName", "getVolume", "notifyAdvance", "notifyEvent", GAUtil.EVENT, "Lapp/rive/runtime/kotlin/core/RiveEvent;", "notifyLoop", "playableInstance", "Lapp/rive/runtime/kotlin/core/PlayableInstance;", "notifyPause", "notifyPlay", "notifyStateChanged", "stateMachine", "state", "Lapp/rive/runtime/kotlin/core/LayerState;", "notifyStop", "pause", "animation", "isStateMachine", "areStateMachines", "play", "animationInstance", "direction", "Lapp/rive/runtime/kotlin/core/Direction;", "play$kotlin_release", "settleInitialState", "stateMachineInstance", "settleStateMachineState", "playAnimation", "pointerEvent", "eventType", "Lapp/rive/runtime/kotlin/renderers/PointerEvents;", "x", "y", "processAllInputs", "queueInput", "", "queueInputs", "inputs", "", "queueInputs$kotlin_release", "([Lapp/rive/runtime/kotlin/ChangedInput;)V", "registerListener", "release", "", "removeEventListener", AddMoneyDeepLinkConstant.FEATURE_TYPE_RESET, "reset$kotlin_release", "resolveStateMachineAdvance", "restoreControllerState", "Lapp/rive/runtime/kotlin/controllers/ControllerState;", "saveControllerState", "selectArtboard", "name", "setArtboard", "ab", "setBooleanState", "setBooleanStateAtPath", "setNumberState", "setNumberStateAtPath", "setRiveFile", "artboardName", "setTextRunValue", "textValue", "setVolume", "setupScene", "rendererAttributes", "Lapp/rive/runtime/kotlin/RiveAnimationView$RendererAttributes;", "setupScene$kotlin_release", "stop", "stopAnimations", "unregisterListener", "Companion", "Listener", "RiveEventListener", "kotlin_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class RiveFileController implements Observable<Listener>, RefCount {
    public static final String TAG = "RiveFileController";
    private Set<RiveEventListener> _eventListeners;
    private Set<Listener> _listeners;
    private Artboard activeArtboard;
    private Alignment alignment;
    private List<LinearAnimationInstance> animationList;
    private boolean autoplay;
    private final ConcurrentLinkedQueue<ChangedInput> changedInputs;
    private File file;
    private Fit fit;
    private boolean isActive;
    private Float layoutScaleFactor;
    private float layoutScaleFactorAutomatic;
    private Loop loop;
    private Function0<Unit> onStart;
    private Set<LinearAnimationInstance> playingAnimationSet;
    private Set<StateMachineInstance> playingStateMachineSet;
    private AtomicInteger refs;
    private AtomicBoolean requireArtboardResize;
    private final ReentrantLock startStopLock;
    private List<StateMachineInstance> stateMachineList;
    private RectF targetBounds;
    private Float userSetVolume;
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lapp/rive/runtime/kotlin/controllers/RiveFileController$RiveEventListener;", "", "notifyEvent", "", GAUtil.EVENT, "Lapp/rive/runtime/kotlin/core/RiveEvent;", "kotlin_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface RiveEventListener {
        void notifyEvent(RiveEvent event);
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[AdvanceResult.values().length];
            try {
                iArr[AdvanceResult.ONESHOT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AdvanceResult.LOOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AdvanceResult.PINGPONG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AdvanceResult.ADVANCED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AdvanceResult.NONE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[PointerEvents.values().length];
            try {
                iArr2[PointerEvents.POINTER_DOWN.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[PointerEvents.POINTER_UP.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[PointerEvents.POINTER_MOVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public RiveFileController() {
        this(null, false, null, null, null, null, 63, null);
    }

    private final List<LinearAnimationInstance> animations(String animationName) {
        return animations(CollectionsKt.listOf(animationName));
    }

    public static /* synthetic */ void fireState$default(RiveFileController riveFileController, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str3 = null;
        }
        riveFileController.fireState(str, str2, str3);
    }

    private final List<StateMachineInstance> getOrCreateStateMachines(String animationName) throws StateMachineException {
        Artboard artboard;
        List<StateMachineInstance> listStateMachines = stateMachines(animationName);
        if (!listStateMachines.isEmpty() || (artboard = this.activeArtboard) == null) {
            return listStateMachines;
        }
        StateMachineInstance stateMachineInstanceStateMachine = artboard.stateMachine(animationName);
        this.stateMachineList.add(stateMachineInstanceStateMachine);
        return CollectionsKt.listOf(stateMachineInstanceStateMachine);
    }

    private final void notifyAdvance(float elapsed) {
        Iterator it2 = CollectionsKt.toList(getListeners()).iterator();
        while (it2.hasNext()) {
            ((Listener) it2.next()).notifyAdvance(elapsed);
        }
    }

    private final void notifyEvent(RiveEvent event) {
        Iterator it2 = CollectionsKt.toList(getEventListeners()).iterator();
        while (it2.hasNext()) {
            ((RiveEventListener) it2.next()).notifyEvent(event);
        }
    }

    private final void notifyLoop(PlayableInstance playableInstance) {
        Iterator it2 = CollectionsKt.toList(getListeners()).iterator();
        while (it2.hasNext()) {
            ((Listener) it2.next()).notifyLoop(playableInstance);
        }
    }

    private final void notifyPause(PlayableInstance playableInstance) {
        Iterator it2 = CollectionsKt.toList(getListeners()).iterator();
        while (it2.hasNext()) {
            ((Listener) it2.next()).notifyPause(playableInstance);
        }
    }

    private final void notifyPlay(PlayableInstance playableInstance) {
        Iterator it2 = CollectionsKt.toList(getListeners()).iterator();
        while (it2.hasNext()) {
            ((Listener) it2.next()).notifyPlay(playableInstance);
        }
    }

    private final void notifyStateChanged(StateMachineInstance stateMachine, LayerState state) {
        Iterator it2 = CollectionsKt.toList(getListeners()).iterator();
        while (it2.hasNext()) {
            ((Listener) it2.next()).notifyStateChanged(stateMachine.getName(), state.toString());
        }
    }

    private final void notifyStop(PlayableInstance playableInstance) {
        Iterator it2 = CollectionsKt.toList(getListeners()).iterator();
        while (it2.hasNext()) {
            ((Listener) it2.next()).notifyStop(playableInstance);
        }
    }

    public static /* synthetic */ void pause$default(RiveFileController riveFileController, List list, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        riveFileController.pause((List<String>) list, z10);
    }

    public static /* synthetic */ void play$default(RiveFileController riveFileController, List list, Loop loop, Direction direction, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            loop = Loop.AUTO;
        }
        Loop loop2 = loop;
        if ((i10 & 4) != 0) {
            direction = Direction.AUTO;
        }
        Direction direction2 = direction;
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        boolean z12 = z10;
        if ((i10 & 16) != 0) {
            z11 = true;
        }
        riveFileController.play((List<String>) list, loop2, direction2, z12, z11);
    }

    public static /* synthetic */ void play$kotlin_release$default(RiveFileController riveFileController, StateMachineInstance stateMachineInstance, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        riveFileController.play$kotlin_release(stateMachineInstance, z10);
    }

    private final void playAnimation(String animationName, Loop loop, Direction direction, boolean isStateMachine, boolean settleInitialState) {
        Artboard artboard;
        if (isStateMachine) {
            Iterator<T> it2 = getOrCreateStateMachines(animationName).iterator();
            while (it2.hasNext()) {
                play$kotlin_release((StateMachineInstance) it2.next(), settleInitialState);
            }
            return;
        }
        List<LinearAnimationInstance> listAnimations = animations(animationName);
        Iterator<T> it3 = listAnimations.iterator();
        while (it3.hasNext()) {
            play$kotlin_release((LinearAnimationInstance) it3.next(), loop, direction);
        }
        if (!listAnimations.isEmpty() || (artboard = this.activeArtboard) == null) {
            return;
        }
        play$kotlin_release(artboard.animation(animationName), loop, direction);
    }

    public static /* synthetic */ void playAnimation$default(RiveFileController riveFileController, String str, Loop loop, Direction direction, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            loop = Loop.AUTO;
        }
        Loop loop2 = loop;
        if ((i10 & 4) != 0) {
            direction = Direction.AUTO;
        }
        Direction direction2 = direction;
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        boolean z12 = z10;
        if ((i10 & 16) != 0) {
            z11 = true;
        }
        riveFileController.playAnimation(str, loop2, direction2, z12, z11);
    }

    private final void processAllInputs() throws StateMachineInputException {
        ChangedInput changedInputPoll;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        while (!this.changedInputs.isEmpty() && (changedInputPoll = this.changedInputs.poll()) != null) {
            if (changedInputPoll.getNestedArtboardPath() == null) {
                for (StateMachineInstance stateMachineInstance : getOrCreateStateMachines(changedInputPoll.getStateMachineName())) {
                    linkedHashSet.add(stateMachineInstance);
                    SMIInput sMIInputInput = stateMachineInstance.input(changedInputPoll.getName());
                    if (sMIInputInput instanceof SMITrigger) {
                        ((SMITrigger) sMIInputInput).fire$kotlin_release();
                    } else if (sMIInputInput instanceof SMIBoolean) {
                        Object value = changedInputPoll.getValue();
                        Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.Boolean");
                        ((SMIBoolean) sMIInputInput).setValue$kotlin_release(((Boolean) value).booleanValue());
                    } else if (sMIInputInput instanceof SMINumber) {
                        Object value2 = changedInputPoll.getValue();
                        Intrinsics.checkNotNull(value2, "null cannot be cast to non-null type kotlin.Float");
                        ((SMINumber) sMIInputInput).setValue$kotlin_release(((Float) value2).floatValue());
                    }
                }
            } else {
                Artboard artboard = this.activeArtboard;
                SMIInput sMIInputInput2 = artboard != null ? artboard.input(changedInputPoll.getName(), changedInputPoll.getNestedArtboardPath()) : null;
                if (sMIInputInput2 instanceof SMITrigger) {
                    ((SMITrigger) sMIInputInput2).fire$kotlin_release();
                } else if (sMIInputInput2 instanceof SMIBoolean) {
                    Object value3 = changedInputPoll.getValue();
                    Intrinsics.checkNotNull(value3, "null cannot be cast to non-null type kotlin.Boolean");
                    ((SMIBoolean) sMIInputInput2).setValue$kotlin_release(((Boolean) value3).booleanValue());
                } else if (sMIInputInput2 instanceof SMINumber) {
                    Object value4 = changedInputPoll.getValue();
                    Intrinsics.checkNotNull(value4, "null cannot be cast to non-null type kotlin.Float");
                    ((SMINumber) sMIInputInput2).setValue$kotlin_release(((Float) value4).floatValue());
                }
            }
        }
        Iterator it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            play$kotlin_release((StateMachineInstance) it2.next(), false);
        }
    }

    private final void queueInput(String stateMachineName, String inputName, Object value, String path) {
        queueInputs$kotlin_release(new ChangedInput(stateMachineName, inputName, value, path));
    }

    public static /* synthetic */ void queueInput$default(RiveFileController riveFileController, String str, String str2, Object obj, String str3, int i10, Object obj2) {
        if ((i10 & 4) != 0) {
            obj = null;
        }
        if ((i10 & 8) != 0) {
            str3 = null;
        }
        riveFileController.queueInput(str, str2, obj, str3);
    }

    private final boolean resolveStateMachineAdvance(StateMachineInstance stateMachineInstance, float elapsed) {
        if (!getEventListeners().isEmpty()) {
            Iterator<T> it2 = stateMachineInstance.getEventsReported().iterator();
            while (it2.hasNext()) {
                notifyEvent((RiveEvent) it2.next());
            }
        }
        boolean zAdvance = stateMachineInstance.advance(elapsed);
        if (!getListeners().isEmpty()) {
            Iterator<T> it3 = stateMachineInstance.getStatesChanged().iterator();
            while (it3.hasNext()) {
                notifyStateChanged(stateMachineInstance, (LayerState) it3.next());
            }
        }
        return zAdvance;
    }

    public static /* synthetic */ void selectArtboard$default(RiveFileController riveFileController, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        riveFileController.selectArtboard(str);
    }

    private final void setArtboard(Artboard ab2) {
        if (Intrinsics.areEqual(ab2, this.activeArtboard)) {
            return;
        }
        stopAnimations();
        setActiveArtboard(ab2);
        autoplay();
    }

    public static /* synthetic */ void setBooleanState$default(RiveFileController riveFileController, String str, String str2, boolean z10, String str3, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            str3 = null;
        }
        riveFileController.setBooleanState(str, str2, z10, str3);
    }

    public static /* synthetic */ void setNumberState$default(RiveFileController riveFileController, String str, String str2, float f10, String str3, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            str3 = null;
        }
        riveFileController.setNumberState(str, str2, f10, str3);
    }

    public static /* synthetic */ void setRiveFile$default(RiveFileController riveFileController, File file, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        riveFileController.setRiveFile(file, str);
    }

    private final List<StateMachineInstance> stateMachines(String animationName) {
        return stateMachines(CollectionsKt.listOf(animationName));
    }

    private final void stop(LinearAnimationInstance animation) {
        this.playingAnimationSet.remove(animation);
        if (this.animationList.remove(animation)) {
            notifyStop(animation);
        }
    }

    public static /* synthetic */ void stopAnimations$default(RiveFileController riveFileController, List list, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        riveFileController.stopAnimations((List<String>) list, z10);
    }

    @Override // app.rive.runtime.kotlin.core.RefCount
    public int acquire() {
        return RefCount.DefaultImpls.acquire(this);
    }

    public final void addEventListener(RiveEventListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        synchronized (this.startStopLock) {
            this._eventListeners.add(listener);
        }
    }

    public final void advance(float elapsed) {
        ReentrantLock lock;
        File file = this.file;
        if (file == null || (lock = file.getLock()) == null) {
            return;
        }
        synchronized (lock) {
            try {
                Artboard artboard = this.activeArtboard;
                if (artboard != null) {
                    processAllInputs();
                    boolean zIsEmpty = false;
                    for (LinearAnimationInstance linearAnimationInstance : getAnimations()) {
                        if (getPlayingAnimations().contains(linearAnimationInstance)) {
                            AdvanceResult advanceResultAdvanceAndGetResult = linearAnimationInstance.advanceAndGetResult(elapsed);
                            linearAnimationInstance.apply();
                            int i10 = WhenMappings.$EnumSwitchMapping$0[advanceResultAdvanceAndGetResult.ordinal()];
                            if (i10 == 1) {
                                stop(linearAnimationInstance);
                            } else if (i10 == 2 || i10 == 3) {
                                notifyLoop(linearAnimationInstance);
                            } else if (i10 == 4) {
                                zIsEmpty = getPlayingStateMachines().isEmpty();
                            }
                        }
                    }
                    if (zIsEmpty) {
                        artboard.advance(elapsed);
                    }
                    ArrayList arrayList = new ArrayList();
                    for (StateMachineInstance stateMachineInstance : getStateMachines()) {
                        if (getPlayingStateMachines().contains(stateMachineInstance) && !resolveStateMachineAdvance(stateMachineInstance, elapsed)) {
                            arrayList.add(stateMachineInstance);
                        }
                    }
                    if (elapsed > 0.0d) {
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            pause((StateMachineInstance) it2.next());
                        }
                    }
                    HashSet<StateMachineInstance> playingStateMachines = getPlayingStateMachines();
                    ArrayList arrayList2 = new ArrayList();
                    Iterator<T> it3 = playingStateMachines.iterator();
                    while (it3.hasNext()) {
                        ViewModelInstance viewModelInstance = ((StateMachineInstance) it3.next()).getViewModelInstance();
                        if (viewModelInstance != null) {
                            arrayList2.add(viewModelInstance);
                        }
                    }
                    Iterator it4 = arrayList2.iterator();
                    while (it4.hasNext()) {
                        ((ViewModelInstance) it4.next()).pollChanges$kotlin_release();
                    }
                    notifyAdvance(elapsed);
                    Unit unit = Unit.INSTANCE;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void autoplay() {
        if (this.autoplay) {
            play$default(this, null, null, true, 3, null);
            return;
        }
        Artboard artboard = this.activeArtboard;
        if (artboard != null) {
            artboard.advance(0.0f);
        }
        synchronized (this.startStopLock) {
            Function0<Unit> function0 = this.onStart;
            if (function0 != null) {
                function0.invoke();
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    public final void fireState(String stateMachineName, String inputName, String path) {
        Intrinsics.checkNotNullParameter(stateMachineName, "stateMachineName");
        Intrinsics.checkNotNullParameter(inputName, "inputName");
        queueInput$default(this, stateMachineName, inputName, null, path, 4, null);
    }

    public final void fireStateAtPath(String inputName, String path) {
        Intrinsics.checkNotNullParameter(inputName, "inputName");
        Intrinsics.checkNotNullParameter(path, "path");
        queueInput$default(this, "", inputName, null, path, 4, null);
    }

    public final Artboard getActiveArtboard() {
        return this.activeArtboard;
    }

    public final Alignment getAlignment() {
        return this.alignment;
    }

    public final List<LinearAnimationInstance> getAnimations() {
        List<LinearAnimationInstance> list;
        List<LinearAnimationInstance> animationList = this.animationList;
        Intrinsics.checkNotNullExpressionValue(animationList, "animationList");
        synchronized (animationList) {
            List<LinearAnimationInstance> animationList2 = this.animationList;
            Intrinsics.checkNotNullExpressionValue(animationList2, "animationList");
            list = CollectionsKt.toList(animationList2);
        }
        return list;
    }

    public final RectF getArtboardBounds() {
        RectF bounds;
        Artboard artboard = this.activeArtboard;
        return (artboard == null || (bounds = artboard.getBounds()) == null) ? new RectF() : bounds;
    }

    public final boolean getAutoplay() {
        return this.autoplay;
    }

    public final ConcurrentLinkedQueue<ChangedInput> getChangedInputs$kotlin_release() {
        return this.changedInputs;
    }

    public final HashSet<RiveEventListener> getEventListeners() {
        HashSet<RiveEventListener> hashSet;
        synchronized (this._eventListeners) {
            hashSet = CollectionsKt.toHashSet(this._eventListeners);
        }
        return hashSet;
    }

    public final File getFile() {
        return this.file;
    }

    public final Fit getFit() {
        return this.fit;
    }

    public final Float getLayoutScaleFactor() {
        return this.layoutScaleFactor;
    }

    public final float getLayoutScaleFactorActive$kotlin_release() {
        Float f10 = this.layoutScaleFactor;
        return f10 != null ? f10.floatValue() : this.layoutScaleFactorAutomatic;
    }

    public final float getLayoutScaleFactorAutomatic() {
        return this.layoutScaleFactorAutomatic;
    }

    public final HashSet<Listener> getListeners() {
        HashSet<Listener> hashSet;
        synchronized (this._listeners) {
            hashSet = CollectionsKt.toHashSet(this._listeners);
        }
        return hashSet;
    }

    public final Loop getLoop() {
        return this.loop;
    }

    public final Function0<Unit> getOnStart() {
        return this.onStart;
    }

    public final Set<LinearAnimationInstance> getPausedAnimations() {
        return CollectionsKt.subtract(getAnimations(), getPlayingAnimations());
    }

    public final Set<StateMachineInstance> getPausedStateMachines() {
        return CollectionsKt.subtract(getStateMachines(), getPlayingStateMachines());
    }

    public final HashSet<LinearAnimationInstance> getPlayingAnimations() {
        HashSet<LinearAnimationInstance> hashSet;
        Set<LinearAnimationInstance> playingAnimationSet = this.playingAnimationSet;
        Intrinsics.checkNotNullExpressionValue(playingAnimationSet, "playingAnimationSet");
        synchronized (playingAnimationSet) {
            Set<LinearAnimationInstance> playingAnimationSet2 = this.playingAnimationSet;
            Intrinsics.checkNotNullExpressionValue(playingAnimationSet2, "playingAnimationSet");
            hashSet = CollectionsKt.toHashSet(playingAnimationSet2);
        }
        return hashSet;
    }

    public final HashSet<StateMachineInstance> getPlayingStateMachines() {
        HashSet<StateMachineInstance> hashSet;
        Set<StateMachineInstance> playingStateMachineSet = this.playingStateMachineSet;
        Intrinsics.checkNotNullExpressionValue(playingStateMachineSet, "playingStateMachineSet");
        synchronized (playingStateMachineSet) {
            Set<StateMachineInstance> playingStateMachineSet2 = this.playingStateMachineSet;
            Intrinsics.checkNotNullExpressionValue(playingStateMachineSet2, "playingStateMachineSet");
            hashSet = CollectionsKt.toHashSet(playingStateMachineSet2);
        }
        return hashSet;
    }

    @Override // app.rive.runtime.kotlin.core.RefCount
    public int getRefCount() {
        return RefCount.DefaultImpls.getRefCount(this);
    }

    @Override // app.rive.runtime.kotlin.core.RefCount
    public AtomicInteger getRefs() {
        return this.refs;
    }

    /* JADX INFO: renamed from: getRequireArtboardResize$kotlin_release, reason: from getter */
    public final AtomicBoolean getRequireArtboardResize() {
        return this.requireArtboardResize;
    }

    /* JADX INFO: renamed from: getStartStopLock$kotlin_release, reason: from getter */
    public final ReentrantLock getStartStopLock() {
        return this.startStopLock;
    }

    public final List<StateMachineInstance> getStateMachines() {
        List<StateMachineInstance> list;
        List<StateMachineInstance> stateMachineList = this.stateMachineList;
        Intrinsics.checkNotNullExpressionValue(stateMachineList, "stateMachineList");
        synchronized (stateMachineList) {
            List<StateMachineInstance> stateMachineList2 = this.stateMachineList;
            Intrinsics.checkNotNullExpressionValue(stateMachineList2, "stateMachineList");
            list = CollectionsKt.toList(stateMachineList2);
        }
        return list;
    }

    public final RectF getTargetBounds() {
        return this.targetBounds;
    }

    public final String getTextRunValue(String textRunName) {
        Intrinsics.checkNotNullParameter(textRunName, "textRunName");
        Artboard artboard = this.activeArtboard;
        if (artboard != null) {
            return artboard.getTextRunValue(textRunName);
        }
        return null;
    }

    public final Float getVolume() {
        Artboard artboard = this.activeArtboard;
        if (artboard != null) {
            return Float.valueOf(artboard.getVolume());
        }
        return null;
    }

    /* JADX INFO: renamed from: isActive, reason: from getter */
    public final boolean getIsActive() {
        return this.isActive;
    }

    public final boolean isAdvancing() {
        Set<LinearAnimationInstance> playingAnimationSet = this.playingAnimationSet;
        Intrinsics.checkNotNullExpressionValue(playingAnimationSet, "playingAnimationSet");
        if (!playingAnimationSet.isEmpty()) {
            return true;
        }
        Set<StateMachineInstance> playingStateMachineSet = this.playingStateMachineSet;
        Intrinsics.checkNotNullExpressionValue(playingStateMachineSet, "playingStateMachineSet");
        return (playingStateMachineSet.isEmpty() && this.changedInputs.isEmpty()) ? false : true;
    }

    public final void pause() {
        Iterator<T> it2 = getPlayingAnimations().iterator();
        while (it2.hasNext()) {
            pause((LinearAnimationInstance) it2.next());
        }
        Iterator<T> it3 = getPlayingStateMachines().iterator();
        while (it3.hasNext()) {
            pause((StateMachineInstance) it3.next());
        }
    }

    public final void play(List<String> animationNames, Loop loop, Direction direction, boolean areStateMachines, boolean settleInitialState) {
        Intrinsics.checkNotNullParameter(animationNames, "animationNames");
        Intrinsics.checkNotNullParameter(loop, "loop");
        Intrinsics.checkNotNullParameter(direction, "direction");
        Iterator<T> it2 = animationNames.iterator();
        while (it2.hasNext()) {
            playAnimation((String) it2.next(), loop, direction, areStateMachines, settleInitialState);
        }
    }

    public final void play$kotlin_release(StateMachineInstance stateMachineInstance, boolean settleStateMachineState) {
        Intrinsics.checkNotNullParameter(stateMachineInstance, "stateMachineInstance");
        if (!this.stateMachineList.contains(stateMachineInstance)) {
            this.stateMachineList.add(stateMachineInstance);
        }
        if (settleStateMachineState) {
            resolveStateMachineAdvance(stateMachineInstance, 0.0f);
        }
        synchronized (this.startStopLock) {
            this.playingStateMachineSet.add(stateMachineInstance);
            Function0<Unit> function0 = this.onStart;
            if (function0 != null) {
                function0.invoke();
                Unit unit = Unit.INSTANCE;
            }
        }
        notifyPlay(stateMachineInstance);
    }

    public final void pointerEvent(PointerEvents eventType, float x10, float y10) {
        RectF rectF;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Helpers helpers = Helpers.INSTANCE;
        RectF rectF2 = this.targetBounds;
        PointF pointF = new PointF(x10, y10);
        Fit fit = this.fit;
        Alignment alignment = this.alignment;
        Artboard artboard = this.activeArtboard;
        if (artboard == null || (rectF = artboard.getBounds()) == null) {
            rectF = new RectF();
        }
        PointF pointFConvertToArtboardSpace = helpers.convertToArtboardSpace(rectF2, pointF, fit, alignment, rectF, getLayoutScaleFactorActive$kotlin_release());
        for (StateMachineInstance stateMachineInstance : getStateMachines()) {
            int i10 = WhenMappings.$EnumSwitchMapping$1[eventType.ordinal()];
            if (i10 == 1) {
                stateMachineInstance.pointerDown(pointFConvertToArtboardSpace.x, pointFConvertToArtboardSpace.y);
            } else if (i10 == 2) {
                stateMachineInstance.pointerUp(pointFConvertToArtboardSpace.x, pointFConvertToArtboardSpace.y);
            } else if (i10 == 3) {
                stateMachineInstance.pointerMove(pointFConvertToArtboardSpace.x, pointFConvertToArtboardSpace.y);
            }
            play$kotlin_release(stateMachineInstance, false);
        }
    }

    public final void queueInputs$kotlin_release(ChangedInput... inputs) {
        Intrinsics.checkNotNullParameter(inputs, "inputs");
        synchronized (this.startStopLock) {
            CollectionsKt.addAll(this.changedInputs, inputs);
            Function0<Unit> function0 = this.onStart;
            if (function0 != null) {
                function0.invoke();
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    @Override // app.rive.runtime.kotlin.core.RefCount
    public int release() throws IllegalStateException {
        int iRelease = RefCount.DefaultImpls.release(this);
        if (iRelease < 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (iRelease != 0) {
            return iRelease;
        }
        if (this.isActive) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        setFile(null);
        return iRelease;
    }

    public final void removeEventListener(RiveEventListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        synchronized (this.startStopLock) {
            this._eventListeners.remove(listener);
        }
    }

    public final void reset$kotlin_release() {
        this.playingAnimationSet.clear();
        this.animationList.clear();
        this.playingStateMachineSet.clear();
        this.stateMachineList.clear();
        this.changedInputs.clear();
        setActiveArtboard(null);
    }

    public final void restoreControllerState(ControllerState state) {
        Object lock;
        Intrinsics.checkNotNullParameter(state, "state");
        File file = this.file;
        if (file == null || (lock = file.getLock()) == null) {
            lock = this;
        }
        synchronized (lock) {
            try {
                reset$kotlin_release();
                setFile(state.getFile());
                setActiveArtboard(state.getActiveArtboard());
                Iterator<T> it2 = state.getAnimations().iterator();
                while (it2.hasNext()) {
                    this.animationList.add((LinearAnimationInstance) it2.next());
                }
                Iterator<T> it3 = state.getStateMachines().iterator();
                while (it3.hasNext()) {
                    this.stateMachineList.add((StateMachineInstance) it3.next());
                }
                for (LinearAnimationInstance linearAnimationInstance : state.getPlayingAnimations()) {
                    play$kotlin_release(linearAnimationInstance, linearAnimationInstance.getLoop(), linearAnimationInstance.getDirection());
                }
                Iterator<T> it4 = state.getPlayingStateMachines().iterator();
                while (it4.hasNext()) {
                    play$kotlin_release$default(this, (StateMachineInstance) it4.next(), false, 2, null);
                }
                this.isActive = state.getIsActive();
                state.dispose();
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final ControllerState saveControllerState() {
        Artboard artboard;
        File file = this.file;
        if (file == null || (artboard = this.activeArtboard) == null) {
            return null;
        }
        synchronized (file.getLock()) {
            if (!file.getHasCppObject()) {
                return null;
            }
            file.acquire();
            artboard.acquire();
            List<LinearAnimationInstance> animationList = this.animationList;
            Intrinsics.checkNotNullExpressionValue(animationList, "animationList");
            List list = CollectionsKt.toList(animationList);
            HashSet hashSet = CollectionsKt.toHashSet(getPlayingAnimations());
            List<StateMachineInstance> stateMachineList = this.stateMachineList;
            Intrinsics.checkNotNullExpressionValue(stateMachineList, "stateMachineList");
            return new ControllerState(file, artboard, list, hashSet, CollectionsKt.toList(stateMachineList), CollectionsKt.toHashSet(getPlayingStateMachines()), this.isActive);
        }
    }

    public final void selectArtboard(String name) {
        File file = this.file;
        if (file != null) {
            setArtboard(name != null ? file.artboard(name) : file.getFirstArtboard());
        }
    }

    public final void setActive(boolean z10) {
        this.isActive = z10;
    }

    public final void setActiveArtboard(Artboard artboard) {
        Object lock;
        if (Intrinsics.areEqual(artboard, this.activeArtboard)) {
            return;
        }
        File file = this.file;
        if (file == null || (lock = file.getLock()) == null) {
            lock = this;
        }
        synchronized (lock) {
            try {
                Artboard artboard2 = this.activeArtboard;
                if (artboard2 != null) {
                    artboard2.release();
                }
                this.activeArtboard = artboard;
                if (artboard != null) {
                    artboard.acquire();
                }
                Float f10 = this.userSetVolume;
                if (f10 != null) {
                    float fFloatValue = f10.floatValue();
                    Artboard artboard3 = this.activeArtboard;
                    if (artboard3 != null) {
                        artboard3.setVolume$kotlin_release(fFloatValue);
                    }
                    Unit unit = Unit.INSTANCE;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void setAlignment(Alignment value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.alignment = value;
        synchronized (this.startStopLock) {
            Function0<Unit> function0 = this.onStart;
            if (function0 != null) {
                function0.invoke();
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    public final void setAutoplay(boolean z10) {
        this.autoplay = z10;
    }

    public final void setBooleanState(String stateMachineName, String inputName, boolean value, String path) {
        Intrinsics.checkNotNullParameter(stateMachineName, "stateMachineName");
        Intrinsics.checkNotNullParameter(inputName, "inputName");
        queueInput(stateMachineName, inputName, Boolean.valueOf(value), path);
    }

    public final void setBooleanStateAtPath(String inputName, boolean value, String path) {
        Intrinsics.checkNotNullParameter(inputName, "inputName");
        Intrinsics.checkNotNullParameter(path, "path");
        queueInput("", inputName, Boolean.valueOf(value), path);
    }

    public final void setFile(File file) {
        Object lock;
        if (Intrinsics.areEqual(file, this.file)) {
            return;
        }
        File file2 = this.file;
        if (file2 == null || (lock = file2.getLock()) == null) {
            lock = this;
        }
        synchronized (lock) {
            try {
                File file3 = this.file;
                if (file3 != null) {
                    reset$kotlin_release();
                    file3.release();
                }
                this.file = file;
                if (file != null) {
                    file.acquire();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void setFit(Fit value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.fit = value;
        this.requireArtboardResize.set(true);
        synchronized (this.startStopLock) {
            Function0<Unit> function0 = this.onStart;
            if (function0 != null) {
                function0.invoke();
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    public final void setLayoutScaleFactor(Float f10) {
        this.layoutScaleFactor = f10;
        this.requireArtboardResize.set(true);
        synchronized (this.startStopLock) {
            Function0<Unit> function0 = this.onStart;
            if (function0 != null) {
                function0.invoke();
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    public final void setLayoutScaleFactorAutomatic$kotlin_release(float f10) {
        this.layoutScaleFactorAutomatic = f10;
        this.requireArtboardResize.set(true);
        synchronized (this.startStopLock) {
            Function0<Unit> function0 = this.onStart;
            if (function0 != null) {
                function0.invoke();
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    public final void setLoop(Loop loop) {
        Intrinsics.checkNotNullParameter(loop, "<set-?>");
        this.loop = loop;
    }

    public final void setNumberState(String stateMachineName, String inputName, float value, String path) {
        Intrinsics.checkNotNullParameter(stateMachineName, "stateMachineName");
        Intrinsics.checkNotNullParameter(inputName, "inputName");
        queueInput(stateMachineName, inputName, Float.valueOf(value), path);
    }

    public final void setNumberStateAtPath(String inputName, float value, String path) {
        Intrinsics.checkNotNullParameter(inputName, "inputName");
        Intrinsics.checkNotNullParameter(path, "path");
        queueInput("", inputName, Float.valueOf(value), path);
    }

    public final void setOnStart(Function0<Unit> function0) {
        this.onStart = function0;
    }

    @Override // app.rive.runtime.kotlin.core.RefCount
    public void setRefs(AtomicInteger atomicInteger) {
        Intrinsics.checkNotNullParameter(atomicInteger, "<set-?>");
        this.refs = atomicInteger;
    }

    public final void setRequireArtboardResize$kotlin_release(AtomicBoolean atomicBoolean) {
        Intrinsics.checkNotNullParameter(atomicBoolean, "<set-?>");
        this.requireArtboardResize = atomicBoolean;
    }

    public final void setRiveFile(File file, String artboardName) {
        Intrinsics.checkNotNullParameter(file, "file");
        if (Intrinsics.areEqual(file, this.file)) {
            return;
        }
        setFile(file);
        selectArtboard(artboardName);
    }

    public final void setTargetBounds(RectF rectF) {
        Intrinsics.checkNotNullParameter(rectF, "<set-?>");
        this.targetBounds = rectF;
    }

    public final void setTextRunValue(String textRunName, String textValue) throws TextValueRunException {
        Intrinsics.checkNotNullParameter(textRunName, "textRunName");
        Intrinsics.checkNotNullParameter(textValue, "textValue");
        Artboard artboard = this.activeArtboard;
        if (artboard != null) {
            artboard.setTextRunValue(textRunName, textValue);
        }
        Iterator<T> it2 = getStateMachines().iterator();
        while (it2.hasNext()) {
            play$kotlin_release((StateMachineInstance) it2.next(), false);
        }
    }

    public final void setVolume(float value) {
        this.userSetVolume = Float.valueOf(value);
        Artboard artboard = this.activeArtboard;
        if (artboard == null) {
            return;
        }
        artboard.setVolume$kotlin_release(value);
    }

    public final void setupScene$kotlin_release(RiveAnimationView.RendererAttributes rendererAttributes) throws ViewModelException, StateMachineException {
        Artboard artboard;
        Intrinsics.checkNotNullParameter(rendererAttributes, "rendererAttributes");
        File file = this.file;
        if (file == null) {
            return;
        }
        reset$kotlin_release();
        this.autoplay = rendererAttributes.getAutoplay();
        setAlignment(rendererAttributes.getAlignment());
        setFit(rendererAttributes.getFit());
        this.loop = rendererAttributes.getLoop();
        String artboardName = rendererAttributes.getArtboardName();
        setActiveArtboard(artboardName != null ? file.artboard(artboardName) : file.getFirstArtboard());
        if (rendererAttributes.getAutoBind() && (artboard = this.activeArtboard) != null) {
            Intrinsics.checkNotNull(artboard);
            ViewModelInstance viewModelInstanceCreateDefaultInstance = file.defaultViewModelForArtboard(artboard).createDefaultInstance();
            artboard.setViewModelInstance(viewModelInstanceCreateDefaultInstance);
            String stateMachineName = rendererAttributes.getStateMachineName();
            if (stateMachineName == null) {
                stateMachineName = (String) CollectionsKt.firstOrNull((List) artboard.getStateMachineNames());
            }
            if (stateMachineName != null) {
                getOrCreateStateMachines(stateMachineName);
            }
            Iterator<T> it2 = getStateMachines().iterator();
            while (it2.hasNext()) {
                ((StateMachineInstance) it2.next()).setViewModelInstance(viewModelInstanceCreateDefaultInstance);
            }
        }
        if (!this.autoplay) {
            Artboard artboard2 = this.activeArtboard;
            if (artboard2 != null) {
                artboard2.advance(0.0f);
            }
            synchronized (this.startStopLock) {
                Function0<Unit> function0 = this.onStart;
                if (function0 != null) {
                    function0.invoke();
                    Unit unit = Unit.INSTANCE;
                }
            }
            return;
        }
        String animationName = rendererAttributes.getAnimationName();
        String stateMachineName2 = rendererAttributes.getStateMachineName();
        if (animationName != null) {
            play$default(this, animationName, (Loop) null, (Direction) null, false, false, 30, (Object) null);
        } else if (stateMachineName2 != null) {
            play$default(this, stateMachineName2, (Loop) null, (Direction) null, true, true, 6, (Object) null);
        } else {
            play$default(this, null, null, true, 3, null);
        }
    }

    public final void stopAnimations() {
        List<LinearAnimationInstance> animationList = this.animationList;
        Intrinsics.checkNotNullExpressionValue(animationList, "animationList");
        if (!animationList.isEmpty()) {
            Iterator<T> it2 = getAnimations().iterator();
            while (it2.hasNext()) {
                stop((LinearAnimationInstance) it2.next());
            }
        }
        List<StateMachineInstance> stateMachineList = this.stateMachineList;
        Intrinsics.checkNotNullExpressionValue(stateMachineList, "stateMachineList");
        if (stateMachineList.isEmpty()) {
            return;
        }
        Iterator<T> it3 = getStateMachines().iterator();
        while (it3.hasNext()) {
            stop((StateMachineInstance) it3.next());
        }
    }

    public RiveFileController(Loop loop, boolean z10, File file, Artboard artboard, Function0<Unit> function0, ConcurrentLinkedQueue<ChangedInput> changedInputs) {
        Intrinsics.checkNotNullParameter(loop, "loop");
        Intrinsics.checkNotNullParameter(changedInputs, "changedInputs");
        this.loop = loop;
        this.autoplay = z10;
        this.onStart = function0;
        this.changedInputs = changedInputs;
        this.refs = new AtomicInteger(1);
        this.requireArtboardResize = new AtomicBoolean(false);
        this.fit = Fit.CONTAIN;
        this.alignment = Alignment.CENTER;
        this.layoutScaleFactorAutomatic = 1.0f;
        this.file = file;
        this.activeArtboard = artboard;
        this.animationList = Collections.synchronizedList(new ArrayList());
        this.stateMachineList = Collections.synchronizedList(new ArrayList());
        this.playingAnimationSet = Collections.synchronizedSet(new HashSet());
        this.playingStateMachineSet = Collections.synchronizedSet(new HashSet());
        this.startStopLock = new ReentrantLock();
        this.targetBounds = new RectF();
        Set<Listener> setSynchronizedSet = Collections.synchronizedSet(new HashSet());
        Intrinsics.checkNotNullExpressionValue(setSynchronizedSet, "synchronizedSet(...)");
        this._listeners = setSynchronizedSet;
        Set<RiveEventListener> setSynchronizedSet2 = Collections.synchronizedSet(new HashSet());
        Intrinsics.checkNotNullExpressionValue(setSynchronizedSet2, "synchronizedSet(...)");
        this._eventListeners = setSynchronizedSet2;
    }

    private final List<LinearAnimationInstance> animations(Collection<String> animationNames) {
        List<LinearAnimationInstance> animations = getAnimations();
        ArrayList arrayList = new ArrayList();
        for (Object obj : animations) {
            if (animationNames.contains(((LinearAnimationInstance) obj).getName())) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static /* synthetic */ void pause$default(RiveFileController riveFileController, String str, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        riveFileController.pause(str, z10);
    }

    private final List<StateMachineInstance> stateMachines(Collection<String> animationNames) {
        List<StateMachineInstance> stateMachines = getStateMachines();
        ArrayList arrayList = new ArrayList();
        for (Object obj : stateMachines) {
            if (animationNames.contains(((StateMachineInstance) obj).getName())) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static /* synthetic */ void stopAnimations$default(RiveFileController riveFileController, String str, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        riveFileController.stopAnimations(str, z10);
    }

    public final String getTextRunValue(String textRunName, String path) {
        Intrinsics.checkNotNullParameter(textRunName, "textRunName");
        Intrinsics.checkNotNullParameter(path, "path");
        Artboard artboard = this.activeArtboard;
        if (artboard != null) {
            return artboard.getTextRunValue(textRunName, path);
        }
        return null;
    }

    @Override // app.rive.runtime.kotlin.Observable
    public void registerListener(Listener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        synchronized (this.startStopLock) {
            this._listeners.add(listener);
        }
    }

    @Override // app.rive.runtime.kotlin.Observable
    public void unregisterListener(Listener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        synchronized (this.startStopLock) {
            this._listeners.remove(listener);
        }
    }

    public static /* synthetic */ void play$default(RiveFileController riveFileController, String str, Loop loop, Direction direction, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            loop = Loop.AUTO;
        }
        Loop loop2 = loop;
        if ((i10 & 4) != 0) {
            direction = Direction.AUTO;
        }
        Direction direction2 = direction;
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        boolean z12 = z10;
        if ((i10 & 16) != 0) {
            z11 = true;
        }
        riveFileController.play(str, loop2, direction2, z12, z11);
    }

    private final void stop(StateMachineInstance stateMachine) {
        this.playingStateMachineSet.remove(stateMachine);
        if (this.stateMachineList.remove(stateMachine)) {
            notifyStop(stateMachine);
        }
    }

    public final void play(String animationName, Loop loop, Direction direction, boolean isStateMachine, boolean settleInitialState) {
        Intrinsics.checkNotNullParameter(animationName, "animationName");
        Intrinsics.checkNotNullParameter(loop, "loop");
        Intrinsics.checkNotNullParameter(direction, "direction");
        playAnimation(animationName, loop, direction, isStateMachine, settleInitialState);
    }

    public final void play(Loop loop, Direction direction, boolean settleInitialState) {
        Intrinsics.checkNotNullParameter(loop, "loop");
        Intrinsics.checkNotNullParameter(direction, "direction");
        Artboard artboard = this.activeArtboard;
        if (artboard != null) {
            if (getPausedAnimations().isEmpty() && getPausedStateMachines().isEmpty()) {
                List<String> animationNames = artboard.getAnimationNames();
                if (!animationNames.isEmpty()) {
                    playAnimation$default(this, (String) CollectionsKt.first((List) animationNames), loop, direction, false, false, 24, null);
                }
                List<String> stateMachineNames = artboard.getStateMachineNames();
                if (stateMachineNames.isEmpty()) {
                    return;
                }
                playAnimation((String) CollectionsKt.first((List) stateMachineNames), loop, direction, true, settleInitialState);
                return;
            }
            Iterator<T> it2 = getAnimations().iterator();
            while (it2.hasNext()) {
                play$kotlin_release((LinearAnimationInstance) it2.next(), loop, direction);
            }
            Iterator<T> it3 = getStateMachines().iterator();
            while (it3.hasNext()) {
                play$kotlin_release((StateMachineInstance) it3.next(), settleInitialState);
            }
        }
    }

    public final void setTextRunValue(String textRunName, String textValue, String path) throws TextValueRunException {
        Intrinsics.checkNotNullParameter(textRunName, "textRunName");
        Intrinsics.checkNotNullParameter(textValue, "textValue");
        Intrinsics.checkNotNullParameter(path, "path");
        Artboard artboard = this.activeArtboard;
        if (artboard != null) {
            artboard.setTextRunValue(textRunName, textValue, path);
        }
        Iterator<T> it2 = getStateMachines().iterator();
        while (it2.hasNext()) {
            play$kotlin_release((StateMachineInstance) it2.next(), false);
        }
    }

    public static /* synthetic */ void play$default(RiveFileController riveFileController, Loop loop, Direction direction, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            loop = Loop.AUTO;
        }
        if ((i10 & 2) != 0) {
            direction = Direction.AUTO;
        }
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        riveFileController.play(loop, direction, z10);
    }

    public final void pause(List<String> animationNames, boolean areStateMachines) {
        Intrinsics.checkNotNullParameter(animationNames, "animationNames");
        if (areStateMachines) {
            Iterator<T> it2 = stateMachines(animationNames).iterator();
            while (it2.hasNext()) {
                pause((StateMachineInstance) it2.next());
            }
        } else {
            Iterator<T> it3 = animations(animationNames).iterator();
            while (it3.hasNext()) {
                pause((LinearAnimationInstance) it3.next());
            }
        }
    }

    public final void stopAnimations(List<String> animationNames, boolean areStateMachines) {
        Intrinsics.checkNotNullParameter(animationNames, "animationNames");
        if (areStateMachines) {
            Iterator<T> it2 = stateMachines(animationNames).iterator();
            while (it2.hasNext()) {
                stop((StateMachineInstance) it2.next());
            }
        } else {
            Iterator<T> it3 = animations(animationNames).iterator();
            while (it3.hasNext()) {
                stop((LinearAnimationInstance) it3.next());
            }
        }
    }

    public final void play$kotlin_release(LinearAnimationInstance animationInstance, Loop loop, Direction direction) {
        Intrinsics.checkNotNullParameter(animationInstance, "animationInstance");
        Intrinsics.checkNotNullParameter(loop, "loop");
        Intrinsics.checkNotNullParameter(direction, "direction");
        Loop loop2 = Loop.AUTO;
        if (loop == loop2) {
            loop = this.loop;
        }
        if (loop != loop2) {
            animationInstance.setLoop(loop);
        }
        if (!this.animationList.contains(animationInstance)) {
            if (direction == Direction.BACKWARDS) {
                animationInstance.time(animationInstance.getEndTime());
            }
            this.animationList.add(animationInstance);
        }
        if (direction != Direction.AUTO) {
            animationInstance.setDirection(direction);
        }
        synchronized (this.startStopLock) {
            this.playingAnimationSet.add(animationInstance);
            Function0<Unit> function0 = this.onStart;
            if (function0 != null) {
                function0.invoke();
                Unit unit = Unit.INSTANCE;
            }
        }
        notifyPlay(animationInstance);
    }

    public final void pause(String animationName, boolean isStateMachine) {
        Intrinsics.checkNotNullParameter(animationName, "animationName");
        if (isStateMachine) {
            Iterator<T> it2 = stateMachines(animationName).iterator();
            while (it2.hasNext()) {
                pause((StateMachineInstance) it2.next());
            }
        } else {
            Iterator<T> it3 = animations(animationName).iterator();
            while (it3.hasNext()) {
                pause((LinearAnimationInstance) it3.next());
            }
        }
    }

    public final void stopAnimations(String animationName, boolean isStateMachine) {
        Intrinsics.checkNotNullParameter(animationName, "animationName");
        if (isStateMachine) {
            Iterator<T> it2 = stateMachines(animationName).iterator();
            while (it2.hasNext()) {
                stop((StateMachineInstance) it2.next());
            }
        } else {
            Iterator<T> it3 = animations(animationName).iterator();
            while (it3.hasNext()) {
                stop((LinearAnimationInstance) it3.next());
            }
        }
    }

    public static /* synthetic */ void getEventListeners$annotations() {
    }

    public static /* synthetic */ void getListeners$annotations() {
    }

    private final void pause(LinearAnimationInstance animation) {
        if (this.playingAnimationSet.remove(animation)) {
            notifyPause(animation);
        }
    }

    private final void pause(StateMachineInstance stateMachine) {
        if (this.playingStateMachineSet.remove(stateMachine)) {
            notifyPause(stateMachine);
        }
    }

    public /* synthetic */ RiveFileController(Loop loop, boolean z10, File file, Artboard artboard, Function0 function0, ConcurrentLinkedQueue concurrentLinkedQueue, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? Loop.AUTO : loop, (i10 & 2) != 0 ? true : z10, (i10 & 4) != 0 ? null : file, (i10 & 8) != 0 ? null : artboard, (i10 & 16) != 0 ? null : function0, (i10 & 32) != 0 ? new ConcurrentLinkedQueue() : concurrentLinkedQueue);
    }

    public /* synthetic */ RiveFileController(Loop loop, boolean z10, File file, Artboard artboard, Function0 function0, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? Loop.AUTO : loop, (i10 & 2) != 0 ? true : z10, (i10 & 4) != 0 ? null : file, (i10 & 8) != 0 ? null : artboard, (i10 & 16) != 0 ? null : function0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RiveFileController(Loop loop, boolean z10, File file, Artboard artboard, Function0<Unit> function0) {
        this(loop, z10, file, artboard, function0, new ConcurrentLinkedQueue());
        Intrinsics.checkNotNullParameter(loop, "loop");
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u0018\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH&J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\u0010"}, d2 = {"Lapp/rive/runtime/kotlin/controllers/RiveFileController$Listener;", "", "notifyAdvance", "", "elapsed", "", "notifyLoop", "animation", "Lapp/rive/runtime/kotlin/core/PlayableInstance;", "notifyPause", "notifyPlay", "notifyStateChanged", "stateMachineName", "", "stateName", "notifyStop", "kotlin_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface Listener {
        void notifyAdvance(float elapsed);

        void notifyLoop(PlayableInstance animation);

        void notifyPause(PlayableInstance animation);

        void notifyPlay(PlayableInstance animation);

        void notifyStateChanged(String stateMachineName, String stateName);

        void notifyStop(PlayableInstance animation);

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
        public static final class DefaultImpls {
            public static void notifyAdvance(Listener listener, float f10) {
            }
        }
    }
}
