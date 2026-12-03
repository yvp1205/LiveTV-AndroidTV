.class public final LH/c;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:I

.field public final c:Ljava/lang/String;

.field public final d:I

.field public final e:I

.field public final f:Ljava/lang/String;

.field public final g:Ljava/lang/String;

.field public final h:Ljava/lang/String;

.field public final i:LS0/e0;

.field public final j:LH/b;


# direct methods
.method public constructor <init>(LH/a;LS0/e0;LH/b;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p1, LH/a;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object v0, p0, LH/c;->a:Ljava/lang/String;

    .line 7
    .line 8
    iget v0, p1, LH/a;->b:I

    .line 9
    .line 10
    iput v0, p0, LH/c;->b:I

    .line 11
    .line 12
    iget-object v0, p1, LH/a;->c:Ljava/lang/String;

    .line 13
    .line 14
    iput-object v0, p0, LH/c;->c:Ljava/lang/String;

    .line 15
    .line 16
    iget v0, p1, LH/a;->d:I

    .line 17
    .line 18
    iput v0, p0, LH/c;->d:I

    .line 19
    .line 20
    iget-object v0, p1, LH/a;->g:Ljava/lang/String;

    .line 21
    .line 22
    iput-object v0, p0, LH/c;->f:Ljava/lang/String;

    .line 23
    .line 24
    iget-object v0, p1, LH/a;->h:Ljava/lang/String;

    .line 25
    .line 26
    iput-object v0, p0, LH/c;->g:Ljava/lang/String;

    .line 27
    .line 28
    iget v0, p1, LH/a;->f:I

    .line 29
    .line 30
    iput v0, p0, LH/c;->e:I

    .line 31
    .line 32
    iget-object p1, p1, LH/a;->i:Ljava/lang/String;

    .line 33
    .line 34
    iput-object p1, p0, LH/c;->h:Ljava/lang/String;

    .line 35
    .line 36
    iput-object p2, p0, LH/c;->i:LS0/e0;

    .line 37
    .line 38
    iput-object p3, p0, LH/c;->j:LH/b;

    .line 39
    .line 40
    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    const/4 v1, 0x0

    .line 6
    if-eqz p1, :cond_2

    .line 7
    .line 8
    const-class v2, LH/c;

    .line 9
    .line 10
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    move-result-object v3

    .line 14
    if-eq v2, v3, :cond_1

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_1
    check-cast p1, LH/c;

    .line 18
    .line 19
    iget-object v2, p0, LH/c;->a:Ljava/lang/String;

    .line 20
    .line 21
    iget-object v3, p1, LH/c;->a:Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-eqz v2, :cond_2

    .line 28
    .line 29
    iget v2, p0, LH/c;->b:I

    .line 30
    .line 31
    iget v3, p1, LH/c;->b:I

    .line 32
    .line 33
    if-ne v2, v3, :cond_2

    .line 34
    .line 35
    iget-object v2, p0, LH/c;->c:Ljava/lang/String;

    .line 36
    .line 37
    iget-object v3, p1, LH/c;->c:Ljava/lang/String;

    .line 38
    .line 39
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    if-eqz v2, :cond_2

    .line 44
    .line 45
    iget v2, p0, LH/c;->d:I

    .line 46
    .line 47
    iget v3, p1, LH/c;->d:I

    .line 48
    .line 49
    if-ne v2, v3, :cond_2

    .line 50
    .line 51
    iget v2, p0, LH/c;->e:I

    .line 52
    .line 53
    iget v3, p1, LH/c;->e:I

    .line 54
    .line 55
    if-ne v2, v3, :cond_2

    .line 56
    .line 57
    iget-object v2, p1, LH/c;->i:LS0/e0;

    .line 58
    .line 59
    iget-object v3, p0, LH/c;->i:LS0/e0;

    .line 60
    .line 61
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 62
    .line 63
    .line 64
    invoke-static {v3, v2}, LS0/r;->f(Ljava/util/Map;Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v2

    .line 68
    if-eqz v2, :cond_2

    .line 69
    .line 70
    iget-object v2, p0, LH/c;->j:LH/b;

    .line 71
    .line 72
    iget-object v3, p1, LH/c;->j:LH/b;

    .line 73
    .line 74
    invoke-virtual {v2, v3}, LH/b;->equals(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v2

    .line 78
    if-eqz v2, :cond_2

    .line 79
    .line 80
    iget-object v2, p1, LH/c;->f:Ljava/lang/String;

    .line 81
    .line 82
    sget v3, Lr/w;->a:I

    .line 83
    .line 84
    iget-object v3, p0, LH/c;->f:Ljava/lang/String;

    .line 85
    .line 86
    invoke-static {v3, v2}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v2

    .line 90
    if-eqz v2, :cond_2

    .line 91
    .line 92
    iget-object v2, p0, LH/c;->g:Ljava/lang/String;

    .line 93
    .line 94
    iget-object v3, p1, LH/c;->g:Ljava/lang/String;

    .line 95
    .line 96
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    move-result v2

    .line 100
    if-eqz v2, :cond_2

    .line 101
    .line 102
    iget-object v2, p0, LH/c;->h:Ljava/lang/String;

    .line 103
    .line 104
    iget-object p1, p1, LH/c;->h:Ljava/lang/String;

    .line 105
    .line 106
    invoke-static {v2, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 107
    .line 108
    .line 109
    move-result p1

    .line 110
    if-eqz p1, :cond_2

    .line 111
    .line 112
    return v0

    .line 113
    :cond_2
    :goto_0
    return v1
.end method

.method public final hashCode()I
    .locals 3

    .line 1
    iget-object v0, p0, LH/c;->a:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    add-int/lit16 v0, v0, 0xd9

    .line 8
    .line 9
    mul-int/lit8 v0, v0, 0x1f

    .line 10
    .line 11
    iget v1, p0, LH/c;->b:I

    .line 12
    .line 13
    add-int/2addr v0, v1

    .line 14
    mul-int/lit8 v0, v0, 0x1f

    .line 15
    .line 16
    iget-object v1, p0, LH/c;->c:Ljava/lang/String;

    .line 17
    .line 18
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    add-int/2addr v1, v0

    .line 23
    mul-int/lit8 v1, v1, 0x1f

    .line 24
    .line 25
    iget v0, p0, LH/c;->d:I

    .line 26
    .line 27
    add-int/2addr v1, v0

    .line 28
    mul-int/lit8 v1, v1, 0x1f

    .line 29
    .line 30
    iget v0, p0, LH/c;->e:I

    .line 31
    .line 32
    add-int/2addr v1, v0

    .line 33
    mul-int/lit8 v1, v1, 0x1f

    .line 34
    .line 35
    iget-object v0, p0, LH/c;->i:LS0/e0;

    .line 36
    .line 37
    invoke-virtual {v0}, LS0/e0;->hashCode()I

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    add-int/2addr v0, v1

    .line 42
    mul-int/lit8 v0, v0, 0x1f

    .line 43
    .line 44
    iget-object v1, p0, LH/c;->j:LH/b;

    .line 45
    .line 46
    invoke-virtual {v1}, LH/b;->hashCode()I

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    add-int/2addr v1, v0

    .line 51
    mul-int/lit8 v1, v1, 0x1f

    .line 52
    .line 53
    const/4 v0, 0x0

    .line 54
    iget-object v2, p0, LH/c;->f:Ljava/lang/String;

    .line 55
    .line 56
    if-nez v2, :cond_0

    .line 57
    .line 58
    move v2, v0

    .line 59
    goto :goto_0

    .line 60
    :cond_0
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 61
    .line 62
    .line 63
    move-result v2

    .line 64
    :goto_0
    add-int/2addr v1, v2

    .line 65
    mul-int/lit8 v1, v1, 0x1f

    .line 66
    .line 67
    iget-object v2, p0, LH/c;->g:Ljava/lang/String;

    .line 68
    .line 69
    if-nez v2, :cond_1

    .line 70
    .line 71
    move v2, v0

    .line 72
    goto :goto_1

    .line 73
    :cond_1
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 74
    .line 75
    .line 76
    move-result v2

    .line 77
    :goto_1
    add-int/2addr v1, v2

    .line 78
    mul-int/lit8 v1, v1, 0x1f

    .line 79
    .line 80
    iget-object v2, p0, LH/c;->h:Ljava/lang/String;

    .line 81
    .line 82
    if-nez v2, :cond_2

    .line 83
    .line 84
    goto :goto_2

    .line 85
    :cond_2
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 86
    .line 87
    .line 88
    move-result v0

    .line 89
    :goto_2
    add-int/2addr v1, v0

    .line 90
    return v1
.end method
