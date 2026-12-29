package a.h.j;

import android.annotation.SuppressLint;
import android.os.Build;
import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.MetricAffectingSpan;

/* JADX INFO: compiled from: PrecomputedTextCompat.java */
/* JADX INFO: loaded from: classes.dex */
public class c implements Spannable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Spannable f400f;
    private final a g;
    private final PrecomputedText h;

    public a a() {
        return this.g;
    }

    public PrecomputedText b() {
        Spannable spannable = this.f400f;
        if (spannable instanceof PrecomputedText) {
            return (PrecomputedText) spannable;
        }
        return null;
    }

    @Override // java.lang.CharSequence
    public char charAt(int i) {
        return this.f400f.charAt(i);
    }

    @Override // android.text.Spanned
    public int getSpanEnd(Object obj) {
        return this.f400f.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public int getSpanFlags(Object obj) {
        return this.f400f.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public int getSpanStart(Object obj) {
        return this.f400f.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    @SuppressLint({"NewApi"})
    public <T> T[] getSpans(int i, int i2, Class<T> cls) {
        return Build.VERSION.SDK_INT >= 29 ? (T[]) this.h.getSpans(i, i2, cls) : (T[]) this.f400f.getSpans(i, i2, cls);
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.f400f.length();
    }

    @Override // android.text.Spanned
    public int nextSpanTransition(int i, int i2, Class cls) {
        return this.f400f.nextSpanTransition(i, i2, cls);
    }

    @Override // android.text.Spannable
    @SuppressLint({"NewApi"})
    public void removeSpan(Object obj) {
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be removed from PrecomputedText.");
        }
        if (Build.VERSION.SDK_INT >= 29) {
            this.h.removeSpan(obj);
        } else {
            this.f400f.removeSpan(obj);
        }
    }

    @Override // android.text.Spannable
    @SuppressLint({"NewApi"})
    public void setSpan(Object obj, int i, int i2, int i3) {
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be set to PrecomputedText.");
        }
        if (Build.VERSION.SDK_INT >= 29) {
            this.h.setSpan(obj, i, i2, i3);
        } else {
            this.f400f.setSpan(obj, i, i2, i3);
        }
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i, int i2) {
        return this.f400f.subSequence(i, i2);
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return this.f400f.toString();
    }

    /* JADX INFO: compiled from: PrecomputedTextCompat.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final TextPaint f401a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final TextDirectionHeuristic f402b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f403c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f404d;

        /* JADX INFO: renamed from: a.h.j.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: PrecomputedTextCompat.java */
        public static class C0011a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final TextPaint f405a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private TextDirectionHeuristic f406b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private int f407c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f408d;

            public C0011a(TextPaint textPaint) {
                this.f405a = textPaint;
                int i = Build.VERSION.SDK_INT;
                if (i >= 23) {
                    this.f407c = 1;
                    this.f408d = 1;
                } else {
                    this.f408d = 0;
                    this.f407c = 0;
                }
                if (i >= 18) {
                    this.f406b = TextDirectionHeuristics.FIRSTSTRONG_LTR;
                } else {
                    this.f406b = null;
                }
            }

            public a a() {
                return new a(this.f405a, this.f406b, this.f407c, this.f408d);
            }

            public C0011a b(int i) {
                this.f407c = i;
                return this;
            }

            public C0011a c(int i) {
                this.f408d = i;
                return this;
            }

            public C0011a d(TextDirectionHeuristic textDirectionHeuristic) {
                this.f406b = textDirectionHeuristic;
                return this;
            }
        }

        @SuppressLint({"NewApi"})
        a(TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic, int i, int i2) {
            if (Build.VERSION.SDK_INT >= 29) {
                new PrecomputedText.Params.Builder(textPaint).setBreakStrategy(i).setHyphenationFrequency(i2).setTextDirection(textDirectionHeuristic).build();
            }
            this.f401a = textPaint;
            this.f402b = textDirectionHeuristic;
            this.f403c = i;
            this.f404d = i2;
        }

        public boolean a(a aVar) {
            int i = Build.VERSION.SDK_INT;
            if ((i >= 23 && (this.f403c != aVar.b() || this.f404d != aVar.c())) || this.f401a.getTextSize() != aVar.e().getTextSize() || this.f401a.getTextScaleX() != aVar.e().getTextScaleX() || this.f401a.getTextSkewX() != aVar.e().getTextSkewX()) {
                return false;
            }
            if ((i >= 21 && (this.f401a.getLetterSpacing() != aVar.e().getLetterSpacing() || !TextUtils.equals(this.f401a.getFontFeatureSettings(), aVar.e().getFontFeatureSettings()))) || this.f401a.getFlags() != aVar.e().getFlags()) {
                return false;
            }
            if (i >= 24) {
                if (!this.f401a.getTextLocales().equals(aVar.e().getTextLocales())) {
                    return false;
                }
            } else if (i >= 17 && !this.f401a.getTextLocale().equals(aVar.e().getTextLocale())) {
                return false;
            }
            if (this.f401a.getTypeface() == null) {
                return aVar.e().getTypeface() == null;
            }
            return this.f401a.getTypeface().equals(aVar.e().getTypeface());
        }

        public int b() {
            return this.f403c;
        }

        public int c() {
            return this.f404d;
        }

        public TextDirectionHeuristic d() {
            return this.f402b;
        }

        public TextPaint e() {
            return this.f401a;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (a(aVar)) {
                return Build.VERSION.SDK_INT < 18 || this.f402b == aVar.d();
            }
            return false;
        }

        public int hashCode() {
            int i = Build.VERSION.SDK_INT;
            if (i >= 24) {
                return a.h.k.c.b(Float.valueOf(this.f401a.getTextSize()), Float.valueOf(this.f401a.getTextScaleX()), Float.valueOf(this.f401a.getTextSkewX()), Float.valueOf(this.f401a.getLetterSpacing()), Integer.valueOf(this.f401a.getFlags()), this.f401a.getTextLocales(), this.f401a.getTypeface(), Boolean.valueOf(this.f401a.isElegantTextHeight()), this.f402b, Integer.valueOf(this.f403c), Integer.valueOf(this.f404d));
            }
            if (i >= 21) {
                return a.h.k.c.b(Float.valueOf(this.f401a.getTextSize()), Float.valueOf(this.f401a.getTextScaleX()), Float.valueOf(this.f401a.getTextSkewX()), Float.valueOf(this.f401a.getLetterSpacing()), Integer.valueOf(this.f401a.getFlags()), this.f401a.getTextLocale(), this.f401a.getTypeface(), Boolean.valueOf(this.f401a.isElegantTextHeight()), this.f402b, Integer.valueOf(this.f403c), Integer.valueOf(this.f404d));
            }
            if (i >= 18) {
                return a.h.k.c.b(Float.valueOf(this.f401a.getTextSize()), Float.valueOf(this.f401a.getTextScaleX()), Float.valueOf(this.f401a.getTextSkewX()), Integer.valueOf(this.f401a.getFlags()), this.f401a.getTextLocale(), this.f401a.getTypeface(), this.f402b, Integer.valueOf(this.f403c), Integer.valueOf(this.f404d));
            }
            return i >= 17 ? a.h.k.c.b(Float.valueOf(this.f401a.getTextSize()), Float.valueOf(this.f401a.getTextScaleX()), Float.valueOf(this.f401a.getTextSkewX()), Integer.valueOf(this.f401a.getFlags()), this.f401a.getTextLocale(), this.f401a.getTypeface(), this.f402b, Integer.valueOf(this.f403c), Integer.valueOf(this.f404d)) : a.h.k.c.b(Float.valueOf(this.f401a.getTextSize()), Float.valueOf(this.f401a.getTextScaleX()), Float.valueOf(this.f401a.getTextSkewX()), Integer.valueOf(this.f401a.getFlags()), this.f401a.getTypeface(), this.f402b, Integer.valueOf(this.f403c), Integer.valueOf(this.f404d));
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("{");
            sb.append("textSize=" + this.f401a.getTextSize());
            sb.append(", textScaleX=" + this.f401a.getTextScaleX());
            sb.append(", textSkewX=" + this.f401a.getTextSkewX());
            int i = Build.VERSION.SDK_INT;
            if (i >= 21) {
                sb.append(", letterSpacing=" + this.f401a.getLetterSpacing());
                sb.append(", elegantTextHeight=" + this.f401a.isElegantTextHeight());
            }
            if (i >= 24) {
                sb.append(", textLocale=" + this.f401a.getTextLocales());
            } else if (i >= 17) {
                sb.append(", textLocale=" + this.f401a.getTextLocale());
            }
            sb.append(", typeface=" + this.f401a.getTypeface());
            if (i >= 26) {
                sb.append(", variationSettings=" + this.f401a.getFontVariationSettings());
            }
            sb.append(", textDir=" + this.f402b);
            sb.append(", breakStrategy=" + this.f403c);
            sb.append(", hyphenationFrequency=" + this.f404d);
            sb.append("}");
            return sb.toString();
        }

        public a(PrecomputedText.Params params) {
            this.f401a = params.getTextPaint();
            this.f402b = params.getTextDirection();
            this.f403c = params.getBreakStrategy();
            this.f404d = params.getHyphenationFrequency();
            int i = Build.VERSION.SDK_INT;
        }
    }
}
