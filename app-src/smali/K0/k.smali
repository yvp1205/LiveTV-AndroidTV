.class public final LK0/k;
.super Ly1/f;
.source "SourceFile"

# interfaces
.implements LD1/p;


# instance fields
.field public n:I

.field public synthetic o:Ljava/lang/Object;

.field public final synthetic p:LK0/b;

.field public final synthetic q:Landroid/app/Activity;


# direct methods
.method public constructor <init>(LK0/b;Landroid/app/Activity;Lw1/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, LK0/k;->p:LK0/b;

    .line 2
    .line 3
    iput-object p2, p0, LK0/k;->q:Landroid/app/Activity;

    .line 4
    .line 5
    invoke-direct {p0, p3}, Ly1/f;-><init>(Lw1/d;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;Lw1/d;)Lw1/d;
    .locals 3

    .line 1
    new-instance v0, LK0/k;

    .line 2
    .line 3
    iget-object v1, p0, LK0/k;->p:LK0/b;

    .line 4
    .line 5
    iget-object v2, p0, LK0/k;->q:Landroid/app/Activity;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2, p2}, LK0/k;-><init>(LK0/b;Landroid/app/Activity;Lw1/d;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, LK0/k;->o:Ljava/lang/Object;

    .line 11
    .line 12
    return-object v0
.end method

.method public final d(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    iget v0, p0, LK0/k;->n:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_1

    .line 5
    .line 6
    if-ne v0, v1, :cond_0

    .line 7
    .line 8
    invoke-static {p1}, Le1/d;->K(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 13
    .line 14
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 15
    .line 16
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    throw p1

    .line 20
    :cond_1
    invoke-static {p1}, Le1/d;->K(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    iget-object p1, p0, LK0/k;->o:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast p1, LM1/r;

    .line 26
    .line 27
    new-instance v0, LK0/i;

    .line 28
    .line 29
    const/4 v2, 0x0

    .line 30
    invoke-direct {v0, p1, v2}, LK0/i;-><init>(Ljava/lang/Object;I)V

    .line 31
    .line 32
    .line 33
    iget-object v2, p0, LK0/k;->p:LK0/b;

    .line 34
    .line 35
    iget-object v3, v2, LK0/b;->k:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast v3, LL0/a;

    .line 38
    .line 39
    new-instance v4, LC0/d;

    .line 40
    .line 41
    const/4 v5, 0x0

    .line 42
    invoke-direct {v4, v5}, LC0/d;-><init>(I)V

    .line 43
    .line 44
    .line 45
    iget-object v5, p0, LK0/k;->q:Landroid/app/Activity;

    .line 46
    .line 47
    invoke-interface {v3, v5, v4, v0}, LL0/a;->a(Landroid/content/Context;LC0/d;LK0/i;)V

    .line 48
    .line 49
    .line 50
    new-instance v3, LK0/j;

    .line 51
    .line 52
    invoke-direct {v3, v2, v0}, LK0/j;-><init>(LK0/b;LK0/i;)V

    .line 53
    .line 54
    .line 55
    iput v1, p0, LK0/k;->n:I

    .line 56
    .line 57
    invoke-static {p1, v3, p0}, LM1/j;->a(LM1/r;LK0/j;Ly1/b;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    sget-object v0, Lx1/a;->j:Lx1/a;

    .line 62
    .line 63
    if-ne p1, v0, :cond_2

    .line 64
    .line 65
    return-object v0

    .line 66
    :cond_2
    :goto_0
    sget-object p1, Lu1/g;->a:Lu1/g;

    .line 67
    .line 68
    return-object p1
.end method

.method public final g(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LM1/r;

    .line 2
    .line 3
    check-cast p2, Lw1/d;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LK0/k;->a(Ljava/lang/Object;Lw1/d;)Lw1/d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, LK0/k;

    .line 10
    .line 11
    sget-object p2, Lu1/g;->a:Lu1/g;

    .line 12
    .line 13
    invoke-virtual {p1, p2}, LK0/k;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method
