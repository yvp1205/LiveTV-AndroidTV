.class public final LK1/P;
.super LK1/O;
.source "SourceFile"


# instance fields
.field public final n:LK1/T;

.field public final o:LK1/Q;

.field public final p:LK1/i;

.field public final q:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LK1/T;LK1/Q;LK1/i;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LP1/l;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LK1/P;->n:LK1/T;

    .line 5
    .line 6
    iput-object p2, p0, LK1/P;->o:LK1/Q;

    .line 7
    .line 8
    iput-object p3, p0, LK1/P;->p:LK1/i;

    .line 9
    .line 10
    iput-object p4, p0, LK1/P;->q:Ljava/lang/Object;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final bridge synthetic b(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LK1/P;->o(Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Lu1/g;->a:Lu1/g;

    .line 7
    .line 8
    return-object p1
.end method

.method public final o(Ljava/lang/Throwable;)V
    .locals 6

    .line 1
    iget-object p1, p0, LK1/P;->p:LK1/i;

    .line 2
    .line 3
    invoke-static {p1}, LK1/T;->B(LP1/l;)LK1/i;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object v0, p0, LK1/P;->n:LK1/T;

    .line 8
    .line 9
    iget-object v1, p0, LK1/P;->o:LK1/Q;

    .line 10
    .line 11
    iget-object v2, p0, LK1/P;->q:Ljava/lang/Object;

    .line 12
    .line 13
    if-eqz p1, :cond_2

    .line 14
    .line 15
    :cond_0
    iget-object v3, p1, LK1/i;->n:LK1/T;

    .line 16
    .line 17
    new-instance v4, LK1/P;

    .line 18
    .line 19
    invoke-direct {v4, v0, v1, p1, v2}, LK1/P;-><init>(LK1/T;LK1/Q;LK1/i;Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    const/4 v5, 0x1

    .line 23
    invoke-static {v3, v4, v5}, LK1/t;->d(LK1/K;LK1/O;I)LK1/z;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    sget-object v4, LK1/V;->j:LK1/V;

    .line 28
    .line 29
    if-eq v3, v4, :cond_1

    .line 30
    .line 31
    return-void

    .line 32
    :cond_1
    invoke-static {p1}, LK1/T;->B(LP1/l;)LK1/i;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    if-nez p1, :cond_0

    .line 37
    .line 38
    :cond_2
    invoke-virtual {v0, v1, v2}, LK1/T;->s(LK1/Q;Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-virtual {v0, p1}, LK1/T;->k(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    return-void
.end method
