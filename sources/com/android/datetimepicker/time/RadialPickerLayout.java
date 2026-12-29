package com.android.datetimepicker.time;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.text.format.DateUtils;
import android.text.format.Time;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public class RadialPickerLayout extends FrameLayout implements View.OnTouchListener {
    private int[] A;
    private boolean B;
    private int C;
    private boolean D;
    private int E;
    private float F;
    private float G;
    private AccessibilityManager H;
    private Handler I;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f3017f;
    private final int g;
    private int h;
    private int i;
    private int j;
    private int k;
    private int l;
    private com.android.datetimepicker.a m;
    private a n;
    private int o;
    private int p;
    private boolean q;
    private boolean r;
    private int s;
    private b t;
    private com.android.datetimepicker.time.a u;
    private d v;
    private d w;
    private c x;
    private c y;
    private View z;

    public interface a {
        void a(int i, int i2, boolean z);
    }

    public RadialPickerLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.C = -1;
        this.I = new Handler();
        setOnTouchListener(this);
        this.f3017f = ViewConfiguration.get(context).getScaledTouchSlop();
        this.g = ViewConfiguration.getTapTimeout();
        this.D = false;
        b bVar = new b(context);
        this.t = bVar;
        addView(bVar);
        com.android.datetimepicker.time.a aVar = new com.android.datetimepicker.time.a(context);
        this.u = aVar;
        addView(aVar);
        d dVar = new d(context);
        this.v = dVar;
        addView(dVar);
        d dVar2 = new d(context);
        this.w = dVar2;
        addView(dVar2);
        c cVar = new c(context);
        this.x = cVar;
        addView(cVar);
        c cVar2 = new c(context);
        this.y = cVar2;
        addView(cVar2);
        c();
        this.h = -1;
        this.B = true;
        View view = new View(context);
        this.z = view;
        view.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.z.setBackgroundColor(getResources().getColor(com.android.datetimepicker.b.f3011c));
        this.z.setVisibility(4);
        addView(this.z);
        this.H = (AccessibilityManager) context.getSystemService("accessibility");
    }

    private int a(float f2, float f3, boolean z, Boolean[] boolArr) {
        int currentItemShowing = getCurrentItemShowing();
        if (currentItemShowing == 0) {
            return this.x.c(f2, f3, z, boolArr);
        }
        if (currentItemShowing == 1) {
            return this.y.c(f2, f3, z, boolArr);
        }
        return -1;
    }

    private boolean b(int i) {
        return this.q && i <= 12 && i != 0;
    }

    private void c() {
        this.A = new int[361];
        int i = 0;
        int i2 = 8;
        int i3 = 1;
        for (int i4 = 0; i4 < 361; i4++) {
            this.A[i4] = i;
            if (i3 == i2) {
                i += 6;
                i2 = i == 360 ? 7 : i % 30 == 0 ? 14 : 4;
                i3 = 1;
            } else {
                i3++;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0040  */
    /* JADX WARN: Code duplicated, block: B:31:0x0048  */
    private int d(int i, boolean z, boolean z2, boolean z3) {
        c cVar;
        int i2;
        if (i == -1) {
            return -1;
        }
        int currentItemShowing = getCurrentItemShowing();
        int i3 = 0;
        int iH = !z2 && currentItemShowing == 1 ? h(i) : g(i, 0);
        if (currentItemShowing == 0) {
            cVar = this.x;
            i2 = 30;
        } else {
            cVar = this.y;
            i2 = 6;
        }
        cVar.f(iH, z, z3);
        cVar.invalidate();
        if (currentItemShowing == 0) {
            if (this.q) {
                if (iH == 0 && z) {
                    i3 = 360;
                } else if (iH != 360 || z) {
                    i3 = iH;
                }
            } else if (iH == 0) {
                i3 = 360;
            } else {
                i3 = iH;
            }
        } else if (iH != 360 || currentItemShowing != 1) {
            i3 = iH;
        }
        int i4 = i3 / i2;
        return (currentItemShowing != 0 || !this.q || z || i3 == 0) ? i4 : i4 + 12;
    }

    private void e(int i, int i2) {
        if (i == 0) {
            f(0, i2);
            this.x.f((i2 % 12) * 30, b(i2), false);
            this.x.invalidate();
            return;
        }
        if (i == 1) {
            f(1, i2);
            this.y.f(i2 * 6, false, false);
            this.y.invalidate();
        }
    }

    private void f(int i, int i2) {
        if (i == 0) {
            if (this.i > i2 || i2 > this.j) {
                return;
            }
            this.o = i2;
            this.y.setSelectedHour(i2);
            this.y.invalidate();
            this.w.setSelectedHour(this.o);
            this.w.invalidate();
            return;
        }
        boolean z = true;
        if (i != 1) {
            if (i == 2) {
                if (i2 == 0) {
                    this.o %= 12;
                    return;
                } else {
                    if (i2 == 1) {
                        this.o = (this.o % 12) + 12;
                        return;
                    }
                    return;
                }
            }
            return;
        }
        int i3 = this.o;
        boolean z2 = i3 != this.i || i2 >= this.k;
        if (i3 == this.j && i2 > this.l) {
            z = false;
        }
        if (z2 && z) {
            this.p = i2;
        }
    }

    private static int g(int i, int i2) {
        int i3 = (i / 30) * 30;
        int i4 = i3 + 30;
        if (i2 != 1) {
            if (i2 == -1) {
                return i == i3 ? i3 - 30 : i3;
            }
            if (i - i3 < i4 - i) {
                return i3;
            }
        }
        return i4;
    }

    private int getCurrentlyShowingValue() {
        int currentItemShowing = getCurrentItemShowing();
        if (currentItemShowing == 0) {
            return this.o;
        }
        if (currentItemShowing == 1) {
            return this.p;
        }
        return -1;
    }

    private int h(int i) {
        int[] iArr = this.A;
        if (iArr == null) {
            return -1;
        }
        return iArr[i];
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        if (accessibilityEvent.getEventType() != 32) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        accessibilityEvent.getText().clear();
        Time time = new Time();
        time.hour = getHours();
        time.minute = getMinutes();
        accessibilityEvent.getText().add(DateUtils.formatDateTime(getContext(), time.normalize(true), this.q ? 129 : 1));
        return true;
    }

    public int getCurrentItemShowing() {
        int i = this.s;
        if (i == 0 || i == 1) {
            return i;
        }
        Log.e("RadialPickerLayout", "Current item showing was unfortunately set to " + this.s);
        return -1;
    }

    public int getHours() {
        return this.o;
    }

    public int getIsCurrentlyAmOrPm() {
        int i = this.o;
        if (i < 12) {
            return 0;
        }
        return i < 24 ? 1 : -1;
    }

    public int getMinutes() {
        return this.p;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.addAction(RecyclerView.l.FLAG_APPEARED_IN_PRE_LAYOUT);
        accessibilityNodeInfo.addAction(8192);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i2);
        int iMin = Math.min(size, size2);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(iMin, mode), View.MeasureSpec.makeMeasureSpec(iMin, mode2));
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004d  */
    /* JADX WARN: Code duplicated, block: B:34:0x007d  */
    /* JADX WARN: Code duplicated, block: B:36:0x008c  */
    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int iA;
        int i;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        Boolean[] boolArr = {Boolean.FALSE};
        int action = motionEvent.getAction();
        if (action == 0) {
            if (!this.B) {
                return true;
            }
            this.F = x;
            this.G = y;
            this.h = -1;
            this.D = false;
            if (this.r) {
                this.C = -1;
            } else {
                this.C = this.u.a(x, y);
            }
            int i2 = this.C;
            if (i2 == 0 || i2 == 1) {
                this.m.a();
                throw null;
            }
            int iA2 = a(x, y, this.H.isTouchExplorationEnabled(), boolArr);
            this.E = iA2;
            if (iA2 == -1) {
                return true;
            }
            this.m.a();
            throw null;
        }
        if (action != 1) {
            if (action == 2) {
                if (!this.B) {
                    Log.e("RadialPickerLayout", "Input was disabled, but received ACTION_MOVE.");
                    return true;
                }
                float fAbs = Math.abs(y - this.G);
                float fAbs2 = Math.abs(x - this.F);
                if (this.D) {
                    i = this.C;
                    if (i != 0) {
                        this.I.removeCallbacksAndMessages(null);
                        if (this.u.a(x, y) != this.C) {
                            this.u.setAmOrPmPressed(-1);
                            this.u.invalidate();
                            this.C = -1;
                        }
                    } else {
                        this.I.removeCallbacksAndMessages(null);
                        if (this.u.a(x, y) != this.C) {
                            this.u.setAmOrPmPressed(-1);
                            this.u.invalidate();
                            this.C = -1;
                        }
                    }
                } else {
                    int i3 = this.f3017f;
                    if (fAbs2 > i3 || fAbs > i3) {
                        i = this.C;
                        if (i != 0 || i == 1) {
                            this.I.removeCallbacksAndMessages(null);
                            if (this.u.a(x, y) != this.C) {
                                this.u.setAmOrPmPressed(-1);
                                this.u.invalidate();
                                this.C = -1;
                            }
                        } else if (this.E != -1) {
                            this.D = true;
                            this.I.removeCallbacksAndMessages(null);
                            int iA3 = a(x, y, true, boolArr);
                            if (iA3 == -1 || d(iA3, boolArr[0].booleanValue(), false, true) == this.h) {
                                return true;
                            }
                            this.m.a();
                            throw null;
                        }
                    }
                }
            }
        } else {
            if (!this.B) {
                Log.d("RadialPickerLayout", "Input was disabled, but received ACTION_UP.");
                this.n.a(3, 1, false);
                return true;
            }
            this.I.removeCallbacksAndMessages(null);
            int i4 = this.C;
            if (i4 != 0 && i4 != 1) {
                if (this.E != -1 && (iA = a(x, y, this.D, boolArr)) != -1) {
                    int iD = d(iA, boolArr[0].booleanValue(), !this.D, false);
                    if (getCurrentItemShowing() == 0 && !this.q) {
                        int isCurrentlyAmOrPm = getIsCurrentlyAmOrPm();
                        if (isCurrentlyAmOrPm == 0 && iD == 12) {
                            iD = 0;
                        } else if (isCurrentlyAmOrPm == 1 && iD != 12) {
                            iD += 12;
                        }
                    }
                    f(getCurrentItemShowing(), iD);
                    this.n.a(getCurrentItemShowing(), iD, true);
                }
                this.D = false;
                return true;
            }
            int iA4 = this.u.a(x, y);
            this.u.setAmOrPmPressed(-1);
            this.u.invalidate();
            if (iA4 == this.C) {
                this.u.setAmOrPm(iA4);
                if (getIsCurrentlyAmOrPm() != iA4) {
                    this.n.a(2, this.C, false);
                    f(2, iA4);
                }
            }
            this.C = -1;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0045  */
    /* JADX WARN: Code duplicated, block: B:29:0x0047 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0049  */
    @Override // android.view.View
    @SuppressLint({"NewApi"})
    public boolean performAccessibilityAction(int i, Bundle bundle) {
        int i2;
        int i3;
        int i4;
        int i5;
        if (super.performAccessibilityAction(i, bundle)) {
            return true;
        }
        if (i == 4096) {
            i2 = 1;
        } else {
            i2 = i == 8192 ? -1 : 0;
        }
        if (i2 == 0) {
            return false;
        }
        int currentlyShowingValue = getCurrentlyShowingValue();
        int currentItemShowing = getCurrentItemShowing();
        if (currentItemShowing == 0) {
            i3 = 30;
            currentlyShowingValue %= 12;
        } else {
            i3 = currentItemShowing == 1 ? 6 : 0;
        }
        int iG = g(currentlyShowingValue * i3, i2) / i3;
        if (currentItemShowing == 0) {
            if (this.q) {
                i4 = 23;
            } else {
                i4 = 12;
                i5 = 1;
            }
            if (iG > i4) {
                iG = i5;
            } else if (iG < i5) {
                iG = i4;
            }
            e(currentItemShowing, iG);
            this.n.a(currentItemShowing, iG, false);
            return true;
        }
        i4 = 55;
        i5 = 0;
        if (iG > i4) {
            iG = i5;
        } else if (iG < i5) {
            iG = i4;
        }
        e(currentItemShowing, iG);
        this.n.a(currentItemShowing, iG, false);
        return true;
    }

    public void setAmOrPm(int i) {
        this.u.setAmOrPm(i);
        this.u.invalidate();
        f(2, i);
    }

    public void setOnValueSelectedListener(a aVar) {
        this.n = aVar;
    }
}
