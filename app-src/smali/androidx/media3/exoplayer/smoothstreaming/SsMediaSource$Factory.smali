.class public final Landroidx/media3/exoplayer/smoothstreaming/SsMediaSource$Factory;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LL/B;


# instance fields
.field public final a:LB/f;

.field public final b:Lt/g;

.field public final c:LB/k;

.field public final d:LA/c;

.field public final e:LB/k;

.field public final f:J


# direct methods
.method public constructor <init>(Lt/g;)V
    .locals 3

    .line 1
    new-instance v0, LB/f;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, v0, LB/f;->b:Ljava/lang/Object;

    .line 7
    .line 8
    new-instance v1, Lk1/c;

    .line 9
    .line 10
    const/4 v2, 0x5

    .line 11
    invoke-direct {v1, v2}, Lk1/c;-><init>(I)V

    .line 12
    .line 13
    .line 14
    iput-object v1, v0, LB/f;->c:Ljava/lang/Object;

    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, Landroidx/media3/exoplayer/smoothstreaming/SsMediaSource$Factory;->a:LB/f;

    .line 20
    .line 21
    iput-object p1, p0, Landroidx/media3/exoplayer/smoothstreaming/SsMediaSource$Factory;->b:Lt/g;

    .line 22
    .line 23
    new-instance p1, LA/c;

    .line 24
    .line 25
    const/4 v1, 0x0

    .line 26
    invoke-direct {p1, v1}, LA/c;-><init>(I)V

    .line 27
    .line 28
    .line 29
    iput-object p1, p0, Landroidx/media3/exoplayer/smoothstreaming/SsMediaSource$Factory;->d:LA/c;

    .line 30
    .line 31
    new-instance p1, LB/k;

    .line 32
    .line 33
    const/16 v1, 0xd

    .line 34
    .line 35
    invoke-direct {p1, v1}, LB/k;-><init>(I)V

    .line 36
    .line 37
    .line 38
    iput-object p1, p0, Landroidx/media3/exoplayer/smoothstreaming/SsMediaSource$Factory;->e:LB/k;

    .line 39
    .line 40
    const-wide/16 v1, 0x7530

    .line 41
    .line 42
    iput-wide v1, p0, Landroidx/media3/exoplayer/smoothstreaming/SsMediaSource$Factory;->f:J

    .line 43
    .line 44
    new-instance p1, LB/k;

    .line 45
    .line 46
    const/16 v1, 0xa

    .line 47
    .line 48
    invoke-direct {p1, v1}, LB/k;-><init>(I)V

    .line 49
    .line 50
    .line 51
    iput-object p1, p0, Landroidx/media3/exoplayer/smoothstreaming/SsMediaSource$Factory;->c:LB/k;

    .line 52
    .line 53
    const/4 p1, 0x1

    .line 54
    iput-boolean p1, v0, LB/f;->a:Z

    .line 55
    .line 56
    return-void
.end method


# virtual methods
.method public final a(Lk1/c;)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/smoothstreaming/SsMediaSource$Factory;->a:LB/f;

    .line 2
    .line 3
    iput-object p1, v0, LB/f;->c:Ljava/lang/Object;

    .line 4
    .line 5
    return-void
.end method

.method public final b(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/smoothstreaming/SsMediaSource$Factory;->a:LB/f;

    .line 2
    .line 3
    iput-boolean p1, v0, LB/f;->a:Z

    .line 4
    .line 5
    return-void
.end method

.method public final c(Lo/w;)LL/a;
    .locals 14

    .line 1
    iget-object v0, p1, Lo/w;->b:Lo/t;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    new-instance v0, LA/c;

    .line 7
    .line 8
    const/16 v1, 0xe

    .line 9
    .line 10
    invoke-direct {v0, v1}, LA/c;-><init>(I)V

    .line 11
    .line 12
    .line 13
    iget-object v1, p1, Lo/w;->b:Lo/t;

    .line 14
    .line 15
    iget-object v1, v1, Lo/t;->c:Ljava/util/List;

    .line 16
    .line 17
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    if-nez v2, :cond_0

    .line 22
    .line 23
    new-instance v2, LC/d;

    .line 24
    .line 25
    const/4 v3, 0x3

    .line 26
    invoke-direct {v2, v3, v0, v1}, LC/d;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    move-object v7, v2

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    move-object v7, v0

    .line 32
    :goto_0
    new-instance v4, LJ/d;

    .line 33
    .line 34
    iget-object v0, p0, Landroidx/media3/exoplayer/smoothstreaming/SsMediaSource$Factory;->d:LA/c;

    .line 35
    .line 36
    invoke-virtual {v0, p1}, LA/c;->y(Lo/w;)LA/j;

    .line 37
    .line 38
    .line 39
    move-result-object v10

    .line 40
    iget-object v11, p0, Landroidx/media3/exoplayer/smoothstreaming/SsMediaSource$Factory;->e:LB/k;

    .line 41
    .line 42
    iget-wide v12, p0, Landroidx/media3/exoplayer/smoothstreaming/SsMediaSource$Factory;->f:J

    .line 43
    .line 44
    iget-object v6, p0, Landroidx/media3/exoplayer/smoothstreaming/SsMediaSource$Factory;->b:Lt/g;

    .line 45
    .line 46
    iget-object v8, p0, Landroidx/media3/exoplayer/smoothstreaming/SsMediaSource$Factory;->a:LB/f;

    .line 47
    .line 48
    iget-object v9, p0, Landroidx/media3/exoplayer/smoothstreaming/SsMediaSource$Factory;->c:LB/k;

    .line 49
    .line 50
    move-object v5, p1

    .line 51
    invoke-direct/range {v4 .. v13}, LJ/d;-><init>(Lo/w;Lt/g;LP/r;LB/f;LB/k;LA/j;LB/k;J)V

    .line 52
    .line 53
    .line 54
    return-object v4
.end method
