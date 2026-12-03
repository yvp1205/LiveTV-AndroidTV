.class public abstract LL/l0;
.super LL/k;
.source "SourceFile"


# instance fields
.field public final t:LL/a;


# direct methods
.method public constructor <init>(LL/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LL/k;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LL/l0;->t:LL/a;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public B(LL/C;)LL/C;
    .locals 0

    .line 1
    return-object p1
.end method

.method public abstract C(Lo/O;)V
.end method

.method public final D()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, LL/l0;->t:LL/a;

    .line 3
    .line 4
    invoke-virtual {p0, v0, v1}, LL/k;->A(Ljava/lang/Object;LL/a;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public E()V
    .locals 0

    .line 1
    invoke-virtual {p0}, LL/l0;->D()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final h()Lo/O;
    .locals 1

    .line 1
    iget-object v0, p0, LL/l0;->t:LL/a;

    .line 2
    .line 3
    invoke-virtual {v0}, LL/a;->h()Lo/O;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final i()Lo/w;
    .locals 1

    .line 1
    iget-object v0, p0, LL/l0;->t:LL/a;

    .line 2
    .line 3
    invoke-virtual {v0}, LL/a;->i()Lo/w;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final j()Z
    .locals 1

    .line 1
    iget-object v0, p0, LL/l0;->t:LL/a;

    .line 2
    .line 3
    invoke-virtual {v0}, LL/a;->j()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final o(Lt/z;)V
    .locals 0

    .line 1
    iput-object p1, p0, LL/k;->s:Lt/z;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-static {p1}, Lr/w;->m(Landroid/os/Handler$Callback;)Landroid/os/Handler;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    iput-object p1, p0, LL/k;->r:Landroid/os/Handler;

    .line 9
    .line 10
    invoke-virtual {p0}, LL/l0;->E()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public v(Lo/w;)V
    .locals 1

    .line 1
    iget-object v0, p0, LL/l0;->t:LL/a;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LL/a;->v(Lo/w;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final w(Ljava/lang/Object;LL/C;)LL/C;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Void;

    .line 2
    .line 3
    invoke-virtual {p0, p2}, LL/l0;->B(LL/C;)LL/C;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final x(JLjava/lang/Object;)J
    .locals 0

    .line 1
    check-cast p3, Ljava/lang/Void;

    .line 2
    .line 3
    return-wide p1
.end method

.method public final y(ILjava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p2, Ljava/lang/Void;

    .line 2
    .line 3
    return p1
.end method

.method public final z(Ljava/lang/Object;LL/a;Lo/O;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Void;

    .line 2
    .line 3
    invoke-virtual {p0, p3}, LL/l0;->C(Lo/O;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
