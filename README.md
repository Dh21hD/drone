# 无人机信息管理系统 - 前后端分离版本

## 项目结构

```
无人机项目/
├── frontend/              # Vue3前端项目（独立）
│   ├── src/
│   │   ├── App.vue       # 主应用组件
│   │   ├── main.js       # 入口文件
│   │   └── style.css     # 全局样式
│   ├── index.html        # HTML模板
│   ├── package.json      # 依赖配置
│   └── vite.config.js    # Vite配置（包含API代理）
├── src/main/             # Spring Boot后端项目
│   ├── java/com/example/drone/
│   │   ├── controller/   # 控制层
│   │   ├── service/      # 服务层
│   │   ├── mapper/       # 数据访问层
│   │   ├── entity/       # 实体层
│   │   ├── dto/          # 数据传输层
│   │   ├── config/       # 配置层
│   │   └── interceptor/  # 拦截器层
│   └── resources/
│       ├── mapper/       # MyBatis映射文件
│       └── application.yml
└── pom.xml               # Maven配置
```

## 启动步骤

### 1. 启动后端（Spring Boot）

```bash
# 在项目根目录执行
mvn spring-boot:run
```

后端将启动在：http://localhost:8081

### 2. 启动前端（Vue3）

由于PowerShell执行策略限制，请按以下步骤操作：

#### 方式一：使用CMD命令提示符

```cmd
cd c:\Users\admin\Desktop\无人机项目\frontend
npm install
npm run dev
```

#### 方式二：临时修改PowerShell执行策略

```powershell
# 临时允许脚本执行（仅当前会话）
Set-ExecutionPolicy -Scope Process -ExecutionPolicy Bypass

# 进入前端目录
cd c:\Users\admin\Desktop\无人机项目\frontend

# 安装依赖
npm install

# 启动开发服务器
npm run dev
```

前端将启动在：http://localhost:5173

## 技术栈

### 后端
- Spring Boot 2.2.x
- Spring Framework 5.2.x
- Apache Shiro 1.7
- MyBatis 3.5.x
- Hibernate Validation 6.0.x
- Alibaba Druid 1.2.x

### 前端
- Vue 3.3.x
- Vite 5.0.x
- Axios 1.6.x
- Bootstrap 4.6.x

## API接口

| 方法 | 接口 | 功能 |
|------|------|------|
| GET | `/api/drones` | 获取所有无人机 |
| GET | `/api/drones/{id}` | 根据ID获取无人机 |
| GET | `/api/drones/search` | 搜索无人机 |
| POST | `/api/drones` | 添加无人机 |
| PUT | `/api/drones/{id}` | 更新无人机 |
| DELETE | `/api/drones/{id}` | 删除无人机 |
| POST | `/api/drones/generate` | AI生成无人机 |

## 跨域配置

后端已配置跨域支持，允许前端应用（http://localhost:5173）访问后端API。

前端Vite配置了API代理，将`/api`请求代理到`http://localhost:8081`。

## 数据库

默认使用SQLite数据库，数据库文件位于项目根目录。

如需切换到MySQL，修改`application.yml`中的`spring.profiles.active`为`mysql`。