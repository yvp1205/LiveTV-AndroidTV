.class public final Lo/w;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Lo/t;

.field public final c:Lo/s;

.field public final d:Lo/z;

.field public final e:Lo/q;

.field public final f:Lo/u;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, LT/s;

    .line 2
    .line 3
    invoke-direct {v0}, LT/s;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, LS0/I;->k:LS0/G;

    .line 7
    .line 8
    sget-object v1, LS0/Z;->n:LS0/Z;

    .line 9
    .line 10
    sget-object v1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 11
    .line 12
    sget-object v1, LS0/Z;->n:LS0/Z;

    .line 13
    .line 14
    new-instance v1, Lo/r;

    .line 15
    .line 16
    invoke-direct {v1}, Lo/r;-><init>()V

    .line 17
    .line 18
    .line 19
    sget-object v2, Lo/u;->a:Lo/u;

    .line 20
    .line 21
    invoke-virtual {v0}, LT/s;->a()Lo/q;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1}, Lo/r;->a()Lo/s;

    .line 25
    .line 26
    .line 27
    sget-object v0, Lo/z;->B:Lo/z;

    .line 28
    .line 29
    const/4 v0, 0x3

    .line 30
    const/4 v1, 0x4

    .line 31
    const/4 v2, 0x0

    .line 32
    const/4 v3, 0x1

    .line 33
    const/4 v4, 0x2

    .line 34
    invoke-static {v2, v3, v4, v0, v1}, LB/z;->j(IIIII)V

    .line 35
    .line 36
    .line 37
    const/4 v0, 0x5

    .line 38
    invoke-static {v0}, Lr/w;->E(I)V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Lo/q;Lo/t;Lo/s;Lo/z;Lo/u;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lo/w;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p3, p0, Lo/w;->b:Lo/t;

    .line 7
    .line 8
    iput-object p4, p0, Lo/w;->c:Lo/s;

    .line 9
    .line 10
    iput-object p5, p0, Lo/w;->d:Lo/z;

    .line 11
    .line 12
    iput-object p2, p0, Lo/w;->e:Lo/q;

    .line 13
    .line 14
    iput-object p6, p0, Lo/w;->f:Lo/u;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    instance-of v0, p1, Lo/w;

    .line 5
    .line 6
    if-nez v0, :cond_1

    .line 7
    .line 8
    goto :goto_1

    .line 9
    :cond_1
    check-cast p1, Lo/w;

    .line 10
    .line 11
    iget-object v0, p1, Lo/w;->a:Ljava/lang/String;

    .line 12
    .line 13
    sget v1, Lr/w;->a:I

    .line 14
    .line 15
    iget-object v1, p0, Lo/w;->a:Ljava/lang/String;

    .line 16
    .line 17
    invoke-static {v1, v0}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_2

    .line 22
    .line 23
    iget-object v0, p0, Lo/w;->e:Lo/q;

    .line 24
    .line 25
    iget-object v1, p1, Lo/w;->e:Lo/q;

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Lo/p;->equals(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_2

    .line 32
    .line 33
    iget-object v0, p0, Lo/w;->b:Lo/t;

    .line 34
    .line 35
    iget-object v1, p1, Lo/w;->b:Lo/t;

    .line 36
    .line 37
    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-eqz v0, :cond_2

    .line 42
    .line 43
    iget-object v0, p0, Lo/w;->c:Lo/s;

    .line 44
    .line 45
    iget-object v1, p1, Lo/w;->c:Lo/s;

    .line 46
    .line 47
    invoke-virtual {v0, v1}, Lo/s;->equals(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    if-eqz v0, :cond_2

    .line 52
    .line 53
    iget-object v0, p0, Lo/w;->d:Lo/z;

    .line 54
    .line 55
    iget-object v1, p1, Lo/w;->d:Lo/z;

    .line 56
    .line 57
    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    if-eqz v0, :cond_2

    .line 62
    .line 63
    iget-object v0, p0, Lo/w;->f:Lo/u;

    .line 64
    .line 65
    iget-object p1, p1, Lo/w;->f:Lo/u;

    .line 66
    .line 67
    invoke-static {v0, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result p1

    .line 71
    if-eqz p1, :cond_2

    .line 72
    .line 73
    :goto_0
    const/4 p1, 0x1

    .line 74
    return p1

    .line 75
    :cond_2
    :goto_1
    const/4 p1, 0x0

    .line 76
    return p1
.end method

.method public final hashCode()I
    .locals 2

    .line 1
    iget-object v0, p0, Lo/w;->a:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x1f

    .line 8
    .line 9
    iget-object v1, p0, Lo/w;->b:Lo/t;

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {v1}, Lo/t;->hashCode()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v1, 0x0

    .line 19
    :goto_0
    add-int/2addr v0, v1

    .line 20
    mul-int/lit8 v0, v0, 0x1f

    .line 21
    .line 22
    iget-object v1, p0, Lo/w;->c:Lo/s;

    .line 23
    .line 24
    invoke-virtual {v1}, Lo/s;->hashCode()I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    add-int/2addr v1, v0

    .line 29
    mul-int/lit8 v1, v1, 0x1f

    .line 30
    .line 31
    iget-object v0, p0, Lo/w;->e:Lo/q;

    .line 32
    .line 33
    invoke-virtual {v0}, Lo/p;->hashCode()I

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    add-int/2addr v0, v1

    .line 38
    mul-int/lit8 v0, v0, 0x1f

    .line 39
    .line 40
    iget-object v1, p0, Lo/w;->d:Lo/z;

    .line 41
    .line 42
    invoke-virtual {v1}, Lo/z;->hashCode()I

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    add-int/2addr v1, v0

    .line 47
    mul-int/lit8 v1, v1, 0x1f

    .line 48
    .line 49
    iget-object v0, p0, Lo/w;->f:Lo/u;

    .line 50
    .line 51
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 52
    .line 53
    .line 54
    return v1
.end method
