package com.google.common.collect;

import java.util.Collection;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;
import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.ToIntFunction;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AjKBk {
    public static final Collector eszJ2B0a = Collector.of(new Supplier() { // from class: com.google.common.collect.Gyx10a
        @Override // java.util.function.Supplier
        public final Object get() {
            return UhFXwfhx.builder();
        }
    }, new BiConsumer() { // from class: com.google.common.collect.ZQB7k
        @Override // java.util.function.BiConsumer
        public final void accept(Object obj, Object obj2) {
            ((UhFXwfhx.MY3jR) obj).eszJ2B0a(obj2);
        }
    }, new BinaryOperator() { // from class: com.google.common.collect.D4KLUvX
        @Override // java.util.function.BiFunction
        public final Object apply(Object obj, Object obj2) {
            return ((UhFXwfhx.MY3jR) obj).mTWLV((UhFXwfhx.MY3jR) obj2);
        }
    }, new Function() { // from class: com.google.common.collect.PNhZ1c
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return ((UhFXwfhx.MY3jR) obj).ivfTYNl();
        }
    }, new Collector.Characteristics[0]);
    public static final Collector aXYSYCVY = Collector.of(new Supplier() { // from class: com.google.common.collect.VaiTyLF
        @Override // java.util.function.Supplier
        public final Object get() {
            return GAJbYy.builder();
        }
    }, new BiConsumer() { // from class: com.google.common.collect.ROakya
        @Override // java.util.function.BiConsumer
        public final void accept(Object obj, Object obj2) {
            ((GAJbYy.MY3jR) obj).eszJ2B0a(obj2);
        }
    }, new BinaryOperator() { // from class: com.google.common.collect.CPitRVD
        @Override // java.util.function.BiFunction
        public final Object apply(Object obj, Object obj2) {
            return ((GAJbYy.MY3jR) obj).mTWLV((GAJbYy.MY3jR) obj2);
        }
    }, new Function() { // from class: com.google.common.collect.BcXKTU
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return ((GAJbYy.MY3jR) obj).ivfTYNl();
        }
    }, new Collector.Characteristics[0]);
    public static final Collector eLbhX59K = Collector.of(new Supplier() { // from class: com.google.common.collect.NUIvmoc
        @Override // java.util.function.Supplier
        public final Object get() {
            return LV4CzgpJ.builder();
        }
    }, new BiConsumer() { // from class: com.google.common.collect.O5Z56VT6
        @Override // java.util.function.BiConsumer
        public final void accept(Object obj, Object obj2) {
            ((LV4CzgpJ.LNd998w) obj).eszJ2B0a((SUkpKn2) obj2);
        }
    }, new BinaryOperator() { // from class: com.google.common.collect.PGzD6265
        @Override // java.util.function.BiFunction
        public final Object apply(Object obj, Object obj2) {
            return ((LV4CzgpJ.LNd998w) obj).zDWsfFRp((LV4CzgpJ.LNd998w) obj2);
        }
    }, new Function() { // from class: com.google.common.collect.QChIE25g
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return ((LV4CzgpJ.LNd998w) obj).eLbhX59K();
        }
    }, new Collector.Characteristics[0]);

    public static Collector bsO5Vo(final Function function, final Function function2) {
        com.google.common.base.O5Z56VT6.uYRSwDm(function);
        com.google.common.base.O5Z56VT6.uYRSwDm(function2);
        return Collector.of(new Supplier() { // from class: com.google.common.collect.EY5bX
            @Override // java.util.function.Supplier
            public final Object get() {
                return new QeEV5ji.AAnYcst();
            }
        }, new BiConsumer() { // from class: com.google.common.collect.Qq2TyU2J
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                ((QeEV5ji.AAnYcst) obj).oZ7qYn(function.apply(obj2), function2.apply(obj2));
            }
        }, new BinaryOperator() { // from class: com.google.common.collect.AfGFIA
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return ((QeEV5ji.AAnYcst) obj).ivfTYNl((QeEV5ji.AAnYcst) obj2);
            }
        }, new Function() { // from class: com.google.common.collect.RNKsLmd
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((QeEV5ji.AAnYcst) obj).zDWsfFRp();
            }
        }, new Collector.Characteristics[0]);
    }

    public static Collector c1pvtY(final Function function, final ToIntFunction toIntFunction) {
        com.google.common.base.O5Z56VT6.uYRSwDm(function);
        com.google.common.base.O5Z56VT6.uYRSwDm(toIntFunction);
        return Collector.of(new Supplier() { // from class: com.google.common.collect.H8UuVVi
            @Override // java.util.function.Supplier
            public final Object get() {
                return A1EmNsWL.create();
            }
        }, new BiConsumer() { // from class: com.google.common.collect.LksRT6
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                ((QwG7ExJ) obj).add(com.google.common.base.O5Z56VT6.uYRSwDm(function.apply(obj2)), toIntFunction.applyAsInt(obj2));
            }
        }, new BinaryOperator() { // from class: com.google.common.collect.RkdvoZ
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return AjKBk.qLLw0g((QwG7ExJ) obj, (QwG7ExJ) obj2);
            }
        }, new Function() { // from class: com.google.common.collect.IMpOqqn
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ANdw3bYe.copyFromEntries(((QwG7ExJ) obj).entrySet());
            }
        }, new Collector.Characteristics[0]);
    }

    public static Collector eImdmIyv() {
        return eLbhX59K;
    }

    public static /* synthetic */ KeEzd6Yp.MY3jR eLbhX59K(Comparator comparator) {
        return new KeEzd6Yp.MY3jR(comparator);
    }

    public static Collector eTQUrp(final Function function, final Function function2) {
        com.google.common.base.O5Z56VT6.yxejkub(function, "keyFunction");
        com.google.common.base.O5Z56VT6.yxejkub(function2, "valueFunction");
        return Collector.of(new Supplier() { // from class: com.google.common.collect.FsJiNjAN
            @Override // java.util.function.Supplier
            public final Object get() {
                return PxxW8Q1.builder();
            }
        }, new BiConsumer() { // from class: com.google.common.collect.Kuh1mAB7
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                ((PxxW8Q1.MY3jR) obj).osx7Pl0E(function.apply(obj2), function2.apply(obj2));
            }
        }, new BinaryOperator() { // from class: com.google.common.collect.ECK8f
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return ((PxxW8Q1.MY3jR) obj).qLLw0g((PxxW8Q1.MY3jR) obj2);
            }
        }, new Function() { // from class: com.google.common.collect.ZTkvew3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((PxxW8Q1.MY3jR) obj).zPJpxWz();
            }
        }, new Collector.Characteristics[0]);
    }

    public static /* synthetic */ TreeMap eszJ2B0a(Comparator comparator) {
        return new TreeMap(comparator);
    }

    public static Collector jAM6dcNA(final Function function, final Function function2) {
        com.google.common.base.O5Z56VT6.uYRSwDm(function);
        com.google.common.base.O5Z56VT6.uYRSwDm(function2);
        Function function3 = new Function() { // from class: com.google.common.collect.AliKj1I
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return com.google.common.base.O5Z56VT6.uYRSwDm(function.apply(obj));
            }
        };
        Function function4 = new Function() { // from class: com.google.common.collect.ItX6BnZf
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((Stream) function2.apply(obj)).peek(new KpPYc30());
            }
        };
        final CkUmZ9.GU39Hcg gU39HcgZDWsfFRp = CkUmZ9.eLbhX59K().zDWsfFRp();
        Objects.requireNonNull(gU39HcgZDWsfFRp);
        return Collectors.collectingAndThen(rtsRj(function3, function4, new Supplier() { // from class: com.google.common.collect.GMtmhHQ
            @Override // java.util.function.Supplier
            public final Object get() {
                return gU39HcgZDWsfFRp.dUI84();
            }
        }), new Function() { // from class: com.google.common.collect.ZKBAd
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return PxxW8Q1.copyOf((Ncz6mJ) obj);
            }
        });
    }

    public static Collector jdF33N(final Comparator comparator) {
        com.google.common.base.O5Z56VT6.uYRSwDm(comparator);
        return Collector.of(new Supplier() { // from class: com.google.common.collect.I1KGSb0S
            @Override // java.util.function.Supplier
            public final Object get() {
                return AjKBk.eLbhX59K(comparator);
            }
        }, new BiConsumer() { // from class: com.google.common.collect.UjGBKKw
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                ((KeEzd6Yp.MY3jR) obj).eszJ2B0a(obj2);
            }
        }, new BinaryOperator() { // from class: com.google.common.collect.UvR31Td
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return ((KeEzd6Yp.MY3jR) obj).mTWLV((KeEzd6Yp.MY3jR) obj2);
            }
        }, new Function() { // from class: com.google.common.collect.O0DWnU
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((KeEzd6Yp.MY3jR) obj).ivfTYNl();
            }
        }, new Collector.Characteristics[0]);
    }

    public static Collector mK94T() {
        return aXYSYCVY;
    }

    public static Collector n84TFkA9(final Function function, final Function function2) {
        com.google.common.base.O5Z56VT6.yxejkub(function, "keyFunction");
        com.google.common.base.O5Z56VT6.yxejkub(function2, "valueFunction");
        return Collector.of(new Supplier() { // from class: com.google.common.collect.QLaNltKD
            @Override // java.util.function.Supplier
            public final Object get() {
                return OTtpwH.builder();
            }
        }, new BiConsumer() { // from class: com.google.common.collect.YcaGN
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                ((OTtpwH.MY3jR) obj).osx7Pl0E(function.apply(obj2), function2.apply(obj2));
            }
        }, new BinaryOperator() { // from class: com.google.common.collect.CWlPQz9u
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return ((OTtpwH.MY3jR) obj).qLLw0g((OTtpwH.MY3jR) obj2);
            }
        }, new Function() { // from class: com.google.common.collect.BgOcqi
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((OTtpwH.MY3jR) obj).zPJpxWz();
            }
        }, new Collector.Characteristics[0]);
    }

    public static Collector nyeBEo(final Comparator comparator, final Function function, final Function function2) {
        com.google.common.base.O5Z56VT6.uYRSwDm(comparator);
        com.google.common.base.O5Z56VT6.uYRSwDm(function);
        com.google.common.base.O5Z56VT6.uYRSwDm(function2);
        return Collector.of(new Supplier() { // from class: com.google.common.collect.ZnYtB8l
            @Override // java.util.function.Supplier
            public final Object get() {
                return AjKBk.osx7Pl0E(comparator);
            }
        }, new BiConsumer() { // from class: com.google.common.collect.DrXCNOo9
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                ((S9Hj6Bxi.AAnYcst) obj).oZ7qYn(function.apply(obj2), function2.apply(obj2));
            }
        }, new BinaryOperator() { // from class: com.google.common.collect.B7egvu
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return ((S9Hj6Bxi.AAnYcst) obj).mTWLV((S9Hj6Bxi.AAnYcst) obj2);
            }
        }, new Function() { // from class: com.google.common.collect.Db8eU7XV
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((S9Hj6Bxi.AAnYcst) obj).zDWsfFRp();
            }
        }, Collector.Characteristics.UNORDERED);
    }

    public static /* synthetic */ S9Hj6Bxi.AAnYcst osx7Pl0E(Comparator comparator) {
        return new S9Hj6Bxi.AAnYcst(comparator);
    }

    public static Collector oyaOvpOs() {
        return eszJ2B0a;
    }

    public static /* synthetic */ QwG7ExJ qLLw0g(QwG7ExJ qwG7ExJ, QwG7ExJ qwG7ExJ2) {
        qwG7ExJ.addAll(qwG7ExJ2);
        return qwG7ExJ;
    }

    public static Collector rJCQt16(final Function function, final Function function2) {
        com.google.common.base.O5Z56VT6.uYRSwDm(function);
        com.google.common.base.O5Z56VT6.uYRSwDm(function2);
        Function function3 = new Function() { // from class: com.google.common.collect.AXWzg4r
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return com.google.common.base.O5Z56VT6.uYRSwDm(function.apply(obj));
            }
        };
        Function function4 = new Function() { // from class: com.google.common.collect.JmXmcSi
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((Stream) function2.apply(obj)).peek(new KpPYc30());
            }
        };
        final CkUmZ9.XbU7b xbU7bEszJ2B0a = CkUmZ9.eLbhX59K().eszJ2B0a();
        Objects.requireNonNull(xbU7bEszJ2B0a);
        return Collectors.collectingAndThen(rtsRj(function3, function4, new Supplier() { // from class: com.google.common.collect.Jg4Z0Io9
            @Override // java.util.function.Supplier
            public final Object get() {
                return xbU7bEszJ2B0a.dUI84();
            }
        }), new Function() { // from class: com.google.common.collect.XR9Xco
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return OTtpwH.copyOf((Ncz6mJ) obj);
            }
        });
    }

    public static Collector rtsRj(final Function function, final Function function2, Supplier supplier) {
        com.google.common.base.O5Z56VT6.uYRSwDm(function);
        com.google.common.base.O5Z56VT6.uYRSwDm(function2);
        com.google.common.base.O5Z56VT6.uYRSwDm(supplier);
        return Collector.of(supplier, new BiConsumer() { // from class: com.google.common.collect.TPlO3
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                AjKBk.zDWsfFRp(function, function2, (Ncz6mJ) obj, obj2);
            }
        }, new BinaryOperator() { // from class: com.google.common.collect.Q5YIo
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return AjKBk.yxejkub((Ncz6mJ) obj, (Ncz6mJ) obj2);
            }
        }, new Collector.Characteristics[0]);
    }

    public static Collector sMxPLer(Function function, Function function2, BinaryOperator binaryOperator) {
        com.google.common.base.O5Z56VT6.uYRSwDm(function);
        com.google.common.base.O5Z56VT6.uYRSwDm(function2);
        com.google.common.base.O5Z56VT6.uYRSwDm(binaryOperator);
        return Collectors.collectingAndThen(Collectors.toMap(function, function2, binaryOperator, new Supplier() { // from class: com.google.common.collect.AL02fFI
            @Override // java.util.function.Supplier
            public final Object get() {
                return new LinkedHashMap();
            }
        }), new Function() { // from class: com.google.common.collect.VX4rr
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return QeEV5ji.copyOf((Map) obj);
            }
        });
    }

    public static Collector wtGiK9b(final Comparator comparator, Function function, Function function2, BinaryOperator binaryOperator) {
        com.google.common.base.O5Z56VT6.uYRSwDm(comparator);
        com.google.common.base.O5Z56VT6.uYRSwDm(function);
        com.google.common.base.O5Z56VT6.uYRSwDm(function2);
        com.google.common.base.O5Z56VT6.uYRSwDm(binaryOperator);
        return Collectors.collectingAndThen(Collectors.toMap(function, function2, binaryOperator, new Supplier() { // from class: com.google.common.collect.CuakH3s9
            @Override // java.util.function.Supplier
            public final Object get() {
                return AjKBk.eszJ2B0a(comparator);
            }
        }), new Function() { // from class: com.google.common.collect.IJQvNt
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return S9Hj6Bxi.copyOfSorted((TreeMap) obj);
            }
        });
    }

    public static /* synthetic */ Ncz6mJ yxejkub(Ncz6mJ ncz6mJ, Ncz6mJ ncz6mJ2) {
        ncz6mJ.putAll(ncz6mJ2);
        return ncz6mJ;
    }

    public static /* synthetic */ void zDWsfFRp(Function function, Function function2, Ncz6mJ ncz6mJ, Object obj) {
        final Collection collection = ncz6mJ.get(function.apply(obj));
        Stream stream = (Stream) function2.apply(obj);
        Objects.requireNonNull(collection);
        stream.forEachOrdered(new Consumer() { // from class: com.google.common.collect.FtRxP0tp
            @Override // java.util.function.Consumer
            public final void accept(Object obj2) {
                collection.add(obj2);
            }
        });
    }
}
