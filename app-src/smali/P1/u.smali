.class public LP1/u;
.super LK1/a;
.source "SourceFile"

# interfaces
.implements Ly1/c;


# instance fields
.field public final m:Ly1/f;


# direct methods
.method public constructor <init>(Lw1/i;Ly1/f;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, p1, v0}, LK1/a;-><init>(Lw1/i;Z)V

    .line 3
    .line 4
    .line 5
    iput-object p2, p0, LP1/u;->m:Ly1/f;

    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final f()Ly1/c;
    .locals 1

    .line 1
    iget-object v0, p0, LP1/u;->m:Ly1/f;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    const/4 v0, 0x0

    .line 7
    return-object v0
.end method

.method public final k(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget-object v0, p0, LP1/u;->m:Ly1/f;

    .line 2
    .line 3
    invoke-static {v0}, Le1/d;->p(Lw1/d;)Lw1/d;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    instance-of v1, p1, LK1/k;

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    check-cast p1, LK1/k;

    .line 12
    .line 13
    iget-object p1, p1, LK1/k;->a:Ljava/lang/Throwable;

    .line 14
    .line 15
    invoke-static {p1}, Le1/d;->k(Ljava/lang/Throwable;)Lu1/c;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    :cond_0
    invoke-static {p1, v0}, LP1/a;->g(Ljava/lang/Object;Lw1/d;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final l(Ljava/lang/Object;)V
    .locals 1

    .line 1
    instance-of v0, p1, LK1/k;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, LK1/k;

    .line 6
    .line 7
    iget-object p1, p1, LK1/k;->a:Ljava/lang/Throwable;

    .line 8
    .line 9
    invoke-static {p1}, Le1/d;->k(Ljava/lang/Throwable;)Lu1/c;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    :cond_0
    iget-object v0, p0, LP1/u;->m:Ly1/f;

    .line 14
    .line 15
    invoke-virtual {v0, p1}, Ly1/b;->resumeWith(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method
