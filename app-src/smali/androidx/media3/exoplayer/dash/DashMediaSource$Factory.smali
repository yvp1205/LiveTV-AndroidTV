.class public final Landroidx/media3/exoplayer/dash/DashMediaSource$Factory;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LL/B;


# instance fields
.field public final a:LH/p;

.field public final b:Lt/g;

.field public final c:LA/c;

.field public final d:LB/k;

.field public final e:LB/k;

.field public final f:J

.field public final g:J


# direct methods
.method public constructor <init>(Lt/g;)V
    .locals 3

    .line 1
    new-instance v0, LH/p;

    .line 2
    .line 3
    sget-object v1, LM/e;->s:LM/d;

    .line 4
    .line 5
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    iput-object v1, v0, LH/p;->l:Ljava/lang/Object;

    .line 9
    .line 10
    iput-object p1, v0, LH/p;->k:Ljava/lang/Object;

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    iput v1, v0, LH/p;->j:I

    .line 14
    .line 15
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Landroidx/media3/exoplayer/dash/DashMediaSource$Factory;->a:LH/p;

    .line 19
    .line 20
    iput-object p1, p0, Landroidx/media3/exoplayer/dash/DashMediaSource$Factory;->b:Lt/g;

    .line 21
    .line 22
    new-instance p1, LA/c;

    .line 23
    .line 24
    const/4 v1, 0x0

    .line 25
    invoke-direct {p1, v1}, LA/c;-><init>(I)V

    .line 26
    .line 27
    .line 28
    iput-object p1, p0, Landroidx/media3/exoplayer/dash/DashMediaSource$Factory;->c:LA/c;

    .line 29
    .line 30
    new-instance p1, LB/k;

    .line 31
    .line 32
    const/16 v1, 0xd

    .line 33
    .line 34
    invoke-direct {p1, v1}, LB/k;-><init>(I)V

    .line 35
    .line 36
    .line 37
    iput-object p1, p0, Landroidx/media3/exoplayer/dash/DashMediaSource$Factory;->e:LB/k;

    .line 38
    .line 39
    const-wide/16 v1, 0x7530

    .line 40
    .line 41
    iput-wide v1, p0, Landroidx/media3/exoplayer/dash/DashMediaSource$Factory;->f:J

    .line 42
    .line 43
    const-wide/32 v1, 0x4c4b40

    .line 44
    .line 45
    .line 46
    iput-wide v1, p0, Landroidx/media3/exoplayer/dash/DashMediaSource$Factory;->g:J

    .line 47
    .line 48
    new-instance p1, LB/k;

    .line 49
    .line 50
    const/16 v1, 0xa

    .line 51
    .line 52
    invoke-direct {p1, v1}, LB/k;-><init>(I)V

    .line 53
    .line 54
    .line 55
    iput-object p1, p0, Landroidx/media3/exoplayer/dash/DashMediaSource$Factory;->d:LB/k;

    .line 56
    .line 57
    iget-object p1, v0, LH/p;->l:Ljava/lang/Object;

    .line 58
    .line 59
    check-cast p1, LM/d;

    .line 60
    .line 61
    const/4 v0, 0x1

    .line 62
    iput-boolean v0, p1, LM/d;->a:Z

    .line 63
    .line 64
    return-void
.end method


# virtual methods
.method public final a(Lk1/c;)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/dash/DashMediaSource$Factory;->a:LH/p;

    .line 2
    .line 3
    iget-object v0, v0, LH/p;->l:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, LM/d;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, LM/d;->b:Ljava/lang/Object;

    .line 11
    .line 12
    return-void
.end method

.method public final b(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/dash/DashMediaSource$Factory;->a:LH/p;

    .line 2
    .line 3
    iget-object v0, v0, LH/p;->l:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, LM/d;

    .line 6
    .line 7
    iput-boolean p1, v0, LM/d;->a:Z

    .line 8
    .line 9
    return-void
.end method

.method public final c(Lo/w;)LL/a;
    .locals 12

    .line 1
    iget-object v0, p1, Lo/w;->b:Lo/t;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lz/e;

    .line 7
    .line 8
    invoke-direct {v0}, Lz/e;-><init>()V

    .line 9
    .line 10
    .line 11
    iget-object v2, p1, Lo/w;->b:Lo/t;

    .line 12
    .line 13
    iget-object v2, v2, Lo/t;->c:Ljava/util/List;

    .line 14
    .line 15
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    if-nez v3, :cond_0

    .line 20
    .line 21
    new-instance v3, LC/d;

    .line 22
    .line 23
    const/4 v4, 0x3

    .line 24
    invoke-direct {v3, v4, v0, v2}, LC/d;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    move-object v3, v0

    .line 29
    :goto_0
    new-instance v0, Ly/g;

    .line 30
    .line 31
    iget-object v2, p0, Landroidx/media3/exoplayer/dash/DashMediaSource$Factory;->c:LA/c;

    .line 32
    .line 33
    invoke-virtual {v2, p1}, LA/c;->y(Lo/w;)LA/j;

    .line 34
    .line 35
    .line 36
    move-result-object v6

    .line 37
    iget-wide v8, p0, Landroidx/media3/exoplayer/dash/DashMediaSource$Factory;->f:J

    .line 38
    .line 39
    iget-wide v10, p0, Landroidx/media3/exoplayer/dash/DashMediaSource$Factory;->g:J

    .line 40
    .line 41
    iget-object v2, p0, Landroidx/media3/exoplayer/dash/DashMediaSource$Factory;->b:Lt/g;

    .line 42
    .line 43
    iget-object v4, p0, Landroidx/media3/exoplayer/dash/DashMediaSource$Factory;->a:LH/p;

    .line 44
    .line 45
    iget-object v5, p0, Landroidx/media3/exoplayer/dash/DashMediaSource$Factory;->d:LB/k;

    .line 46
    .line 47
    iget-object v7, p0, Landroidx/media3/exoplayer/dash/DashMediaSource$Factory;->e:LB/k;

    .line 48
    .line 49
    move-object v1, p1

    .line 50
    invoke-direct/range {v0 .. v11}, Ly/g;-><init>(Lo/w;Lt/g;LP/r;LH/p;LB/k;LA/j;LB/k;JJ)V

    .line 51
    .line 52
    .line 53
    return-object v0
.end method
