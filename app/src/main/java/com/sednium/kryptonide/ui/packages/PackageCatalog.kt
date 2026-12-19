package com.sednium.kryptonide.ui.packages

enum class PackageEcosystem(val label: String, val installPrefix: String) {
    NPM("NPM", "npm install"),
    PYTHON("Python", "pip install"),
    RUST("Rust", "cargo add"),
    GO("Go", "go get"),
    CPP("C/C++", "pkg install"),
    PHP("PHP", "composer require"),
    TERMUX("Termux / CLI", "pkg install")
}

enum class PackageCategory(val label: String) {
    ALL("All"),
    VIDEO_MEDIA("Video & Remotion"),
    FRAMEWORKS("Frameworks"),
    WEB_UI("UI & CSS"),
    ANIMATION_3D("Animation & 3D"),
    STATE_DATA("State & Data"),
    BACKEND("Backend & API"),
    TESTING_BUILD("Build & Test"),
    AI_ML("AI & LLM"),
    PYTHON_WEB("Python Web"),
    PYTHON_DATA("Python Data"),
    TERMUX_CLI("Termux & CLI"),
    RUST_CRATES("Rust"),
    GO_MODULES("Go"),
    CPP_LIBS("C / C++"),
    PHP_COMPOSER("PHP")
}

data class CatalogPackage(
    val id: String,
    val name: String,
    val ecosystem: PackageEcosystem,
    val category: PackageCategory,
    val description: String,
    val defaultVersion: String,
    val tags: List<String> = emptyList(),
    val homepage: String = "",
    val requiresNativeRuntime: Boolean = false,
    val runtimeNote: String? = null
)

data class InstalledPackageInfo(
    val id: String,
    val name: String,
    val ecosystem: PackageEcosystem,
    val installedVersion: String,
    val latestVersion: String? = null,
    val hasUpdate: Boolean = false,
    val installPath: String = ""
)

object PackageCatalog {

    val allPackages: List<CatalogPackage> = listOf(
        // ── Video & Remotion ──────────────────────────────────────────────────
        CatalogPackage(
            id = "npm:remotion",
            name = "remotion",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.VIDEO_MEDIA,
            description = "Make videos programmatically with React",
            defaultVersion = "4.0.280",
            tags = listOf("video", "react", "render", "mp4", "motion"),
            homepage = "https://www.remotion.dev",
            requiresNativeRuntime = true,
            runtimeNote = "Full video rendering requires Node.js, FFmpeg, and Chromium (via Termux)."
        ),
        CatalogPackage(
            id = "npm:@remotion/cli",
            name = "@remotion/cli",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.VIDEO_MEDIA,
            description = "CLI tools for previewing and rendering Remotion videos",
            defaultVersion = "4.0.280",
            tags = listOf("remotion", "cli", "video", "render"),
            homepage = "https://www.remotion.dev/docs/cli",
            requiresNativeRuntime = true,
            runtimeNote = "Requires Node.js + FFmpeg + Chromium to execute renders."
        ),
        CatalogPackage(
            id = "npm:@remotion/player",
            name = "@remotion/player",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.VIDEO_MEDIA,
            description = "Embed Remotion video compositions directly in React apps",
            defaultVersion = "4.0.280",
            tags = listOf("remotion", "player", "video", "react"),
            homepage = "https://www.remotion.dev/docs/player"
        ),
        CatalogPackage(
            id = "npm:@remotion/renderer",
            name = "@remotion/renderer",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.VIDEO_MEDIA,
            description = "Server-side rendering API for Remotion videos",
            defaultVersion = "4.0.280",
            tags = listOf("remotion", "renderer", "node", "video"),
            requiresNativeRuntime = true,
            runtimeNote = "Requires Node.js, headless Chromium, and FFmpeg."
        ),
        CatalogPackage(
            id = "npm:@remotion/bundler",
            name = "@remotion/bundler",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.VIDEO_MEDIA,
            description = "Webpack bundler integration for Remotion projects",
            defaultVersion = "4.0.280",
            tags = listOf("remotion", "bundler", "webpack")
        ),
        CatalogPackage(
            id = "npm:@remotion/transitions",
            name = "@remotion/transitions",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.VIDEO_MEDIA,
            description = "Scene transitions (fade, slide, wipe, flip) for Remotion",
            defaultVersion = "4.0.280",
            tags = listOf("remotion", "transitions", "animation")
        ),
        CatalogPackage(
            id = "npm:@remotion/google-fonts",
            name = "@remotion/google-fonts",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.VIDEO_MEDIA,
            description = "Type-safe Google Fonts loader for Remotion videos",
            defaultVersion = "4.0.280",
            tags = listOf("remotion", "fonts", "google")
        ),
        CatalogPackage(
            id = "npm:@remotion/media-utils",
            name = "@remotion/media-utils",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.VIDEO_MEDIA,
            description = "Audio/video metadata and waveform visualization utilities",
            defaultVersion = "4.0.280",
            tags = listOf("remotion", "audio", "waveform", "media")
        ),
        CatalogPackage(
            id = "npm:@remotion/shapes",
            name = "@remotion/shapes",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.VIDEO_MEDIA,
            description = "Parametric SVG shapes for Remotion compositions",
            defaultVersion = "4.0.280",
            tags = listOf("remotion", "svg", "shapes")
        ),
        CatalogPackage(
            id = "npm:@remotion/paths",
            name = "@remotion/paths",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.VIDEO_MEDIA,
            description = "SVG path interpolation and evolution utilities for Remotion",
            defaultVersion = "4.0.280",
            tags = listOf("remotion", "svg", "paths", "animation")
        ),
        CatalogPackage(
            id = "npm:@remotion/captions",
            name = "@remotion/captions",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.VIDEO_MEDIA,
            description = "Subtitle and TikTok-style caption utilities for Remotion",
            defaultVersion = "4.0.280",
            tags = listOf("remotion", "captions", "subtitles", "srt")
        ),
        CatalogPackage(
            id = "npm:@remotion/lottie",
            name = "@remotion/lottie",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.VIDEO_MEDIA,
            description = "Render Lottie JSON animations inside Remotion videos",
            defaultVersion = "4.0.280",
            tags = listOf("remotion", "lottie", "animation")
        ),
        CatalogPackage(
            id = "npm:@remotion/motion-blur",
            name = "@remotion/motion-blur",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.VIDEO_MEDIA,
            description = "Realistic camera and trail motion blur for Remotion",
            defaultVersion = "4.0.280",
            tags = listOf("remotion", "blur", "vfx")
        ),
        CatalogPackage(
            id = "npm:fluent-ffmpeg",
            name = "fluent-ffmpeg",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.VIDEO_MEDIA,
            description = "Fluent Node.js API wrapper for FFmpeg media processing",
            defaultVersion = "2.1.3",
            tags = listOf("ffmpeg", "video", "audio", "transcode"),
            requiresNativeRuntime = true,
            runtimeNote = "Requires ffmpeg binary installed in Termux."
        ),
        CatalogPackage(
            id = "npm:ffmpeg-static",
            name = "ffmpeg-static",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.VIDEO_MEDIA,
            description = "Static FFmpeg binary installer for Node.js",
            defaultVersion = "5.2.0",
            tags = listOf("ffmpeg", "binary", "video"),
            requiresNativeRuntime = true,
            runtimeNote = "Android ARM64 should use Termux: pkg install ffmpeg."
        ),

        // ── Frameworks ────────────────────────────────────────────────────────
        CatalogPackage(
            id = "npm:react",
            name = "react",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.FRAMEWORKS,
            description = "Library for building web and native user interfaces",
            defaultVersion = "19.1.0",
            tags = listOf("ui", "frontend", "hooks", "jsx")
        ),
        CatalogPackage(
            id = "npm:react-dom",
            name = "react-dom",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.FRAMEWORKS,
            description = "DOM and server renderer for React applications",
            defaultVersion = "19.1.0",
            tags = listOf("react", "dom", "web")
        ),
        CatalogPackage(
            id = "npm:next",
            name = "next",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.FRAMEWORKS,
            description = "The React Framework for full-stack web apps",
            defaultVersion = "15.3.0",
            tags = listOf("react", "ssr", "fullstack", "vercel")
        ),
        CatalogPackage(
            id = "npm:vite",
            name = "vite",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.FRAMEWORKS,
            description = "Next-generation frontend build tool and dev server",
            defaultVersion = "6.3.0",
            tags = listOf("bundler", "hmr", "dev-server")
        ),
        CatalogPackage(
            id = "npm:@vitejs/plugin-react",
            name = "@vitejs/plugin-react",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.FRAMEWORKS,
            description = "Official Vite plugin for React with Fast Refresh",
            defaultVersion = "4.4.0",
            tags = listOf("vite", "react", "plugin")
        ),
        CatalogPackage(
            id = "npm:vue",
            name = "vue",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.FRAMEWORKS,
            description = "Progressive JavaScript framework for building UIs",
            defaultVersion = "3.5.13",
            tags = listOf("frontend", "sfc", "composition")
        ),
        CatalogPackage(
            id = "npm:nuxt",
            name = "nuxt",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.FRAMEWORKS,
            description = "Intuitive Vue framework for full-stack web apps",
            defaultVersion = "3.16.0",
            tags = listOf("vue", "ssr", "fullstack")
        ),
        CatalogPackage(
            id = "npm:svelte",
            name = "svelte",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.FRAMEWORKS,
            description = "Cybernetically enhanced web apps with zero runtime overhead",
            defaultVersion = "5.25.0",
            tags = listOf("compiler", "frontend", "runes")
        ),
        CatalogPackage(
            id = "npm:@sveltejs/kit",
            name = "@sveltejs/kit",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.FRAMEWORKS,
            description = "Full-stack application framework powered by Svelte",
            defaultVersion = "2.20.0",
            tags = listOf("svelte", "ssr", "routing")
        ),
        CatalogPackage(
            id = "npm:solid-js",
            name = "solid-js",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.FRAMEWORKS,
            description = "Fine-grained reactive JavaScript UI library",
            defaultVersion = "1.9.5",
            tags = listOf("reactive", "frontend", "signals")
        ),
        CatalogPackage(
            id = "npm:astro",
            name = "astro",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.FRAMEWORKS,
            description = "Content-driven web framework with Islands architecture",
            defaultVersion = "5.6.0",
            tags = listOf("ssg", "content", "islands")
        ),
        CatalogPackage(
            id = "npm:@angular/core",
            name = "@angular/core",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.FRAMEWORKS,
            description = "Enterprise TypeScript web application platform",
            defaultVersion = "19.2.0",
            tags = listOf("angular", "typescript", "spa")
        ),

        // ── UI & CSS ──────────────────────────────────────────────────────────
        CatalogPackage(
            id = "npm:tailwindcss",
            name = "tailwindcss",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.WEB_UI,
            description = "Utility-first CSS framework for rapid UI development",
            defaultVersion = "4.1.0",
            tags = listOf("css", "utility", "styling", "design")
        ),
        CatalogPackage(
            id = "npm:@tailwindcss/vite",
            name = "@tailwindcss/vite",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.WEB_UI,
            description = "Official Tailwind CSS v4 Vite integration plugin",
            defaultVersion = "4.1.0",
            tags = listOf("tailwind", "vite", "css")
        ),
        CatalogPackage(
            id = "npm:postcss",
            name = "postcss",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.WEB_UI,
            description = "Tool for transforming CSS with JavaScript plugins",
            defaultVersion = "8.5.3",
            tags = listOf("css", "build", "plugins")
        ),
        CatalogPackage(
            id = "npm:autoprefixer",
            name = "autoprefixer",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.WEB_UI,
            description = "Automatically add vendor prefixes to CSS rules",
            defaultVersion = "10.4.21",
            tags = listOf("css", "postcss")
        ),
        CatalogPackage(
            id = "npm:lucide-react",
            name = "lucide-react",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.WEB_UI,
            description = "Beautiful & consistent open-source icon toolkit for React",
            defaultVersion = "0.487.0",
            tags = listOf("icons", "svg", "react")
        ),
        CatalogPackage(
            id = "npm:clsx",
            name = "clsx",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.WEB_UI,
            description = "Tiny utility for constructing className strings conditionally",
            defaultVersion = "2.1.1",
            tags = listOf("css", "classname", "utility")
        ),
        CatalogPackage(
            id = "npm:tailwind-merge",
            name = "tailwind-merge",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.WEB_UI,
            description = "Merge Tailwind CSS classes in JS without style conflicts",
            defaultVersion = "3.2.0",
            tags = listOf("tailwind", "css", "utility")
        ),
        CatalogPackage(
            id = "npm:class-variance-authority",
            name = "class-variance-authority",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.WEB_UI,
            description = "Type-safe component variants for Tailwind & CSS",
            defaultVersion = "0.7.1",
            tags = listOf("cva", "shadcn", "variants")
        ),
        CatalogPackage(
            id = "npm:@radix-ui/react-dialog",
            name = "@radix-ui/react-dialog",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.WEB_UI,
            description = "Unstyled, accessible dialog primitive for React",
            defaultVersion = "1.1.6",
            tags = listOf("radix", "a11y", "dialog", "shadcn")
        ),
        CatalogPackage(
            id = "npm:@mui/material",
            name = "@mui/material",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.WEB_UI,
            description = "Material Design component library for React",
            defaultVersion = "7.0.0",
            tags = listOf("mui", "material", "components")
        ),
        CatalogPackage(
            id = "npm:sass",
            name = "sass",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.WEB_UI,
            description = "Pure JavaScript Dart Sass CSS preprocessor",
            defaultVersion = "1.86.0",
            tags = listOf("scss", "css", "preprocessor")
        ),
        CatalogPackage(
            id = "npm:daisyui",
            name = "daisyui",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.WEB_UI,
            description = "Popular component library plugin for Tailwind CSS",
            defaultVersion = "5.0.0",
            tags = listOf("tailwind", "components", "themes")
        ),

        // ── Animation & 3D ────────────────────────────────────────────────────
        CatalogPackage(
            id = "npm:framer-motion",
            name = "framer-motion",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.ANIMATION_3D,
            description = "Production-ready motion and gesture library for React",
            defaultVersion = "12.6.0",
            tags = listOf("animation", "motion", "react", "spring")
        ),
        CatalogPackage(
            id = "npm:gsap",
            name = "gsap",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.ANIMATION_3D,
            description = "GreenSock high-performance JavaScript animation engine",
            defaultVersion = "3.12.7",
            tags = listOf("animation", "timeline", "scroll")
        ),
        CatalogPackage(
            id = "npm:three",
            name = "three",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.ANIMATION_3D,
            description = "JavaScript 3D WebGL / WebGPU rendering library",
            defaultVersion = "0.175.0",
            tags = listOf("3d", "webgl", "shaders", "canvas")
        ),
        CatalogPackage(
            id = "npm:@react-three/fiber",
            name = "@react-three/fiber",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.ANIMATION_3D,
            description = "React renderer for Three.js 3D scenes",
            defaultVersion = "9.1.0",
            tags = listOf("three", "3d", "react", "webgl")
        ),
        CatalogPackage(
            id = "npm:@react-three/drei",
            name = "@react-three/drei",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.ANIMATION_3D,
            description = "Useful helpers and abstractions for React Three Fiber",
            defaultVersion = "10.0.0",
            tags = listOf("three", "r3f", "3d", "helpers")
        ),
        CatalogPackage(
            id = "npm:lottie-web",
            name = "lottie-web",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.ANIMATION_3D,
            description = "Render After Effects animations natively on web",
            defaultVersion = "5.12.2",
            tags = listOf("lottie", "animation", "svg")
        ),
        CatalogPackage(
            id = "npm:chart.js",
            name = "chart.js",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.ANIMATION_3D,
            description = "Simple, flexible HTML5 Canvas charting library",
            defaultVersion = "4.4.8",
            tags = listOf("charts", "graphs", "data-viz")
        ),
        CatalogPackage(
            id = "npm:recharts",
            name = "recharts",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.ANIMATION_3D,
            description = "Composable charting library built on React & D3",
            defaultVersion = "2.15.2",
            tags = listOf("charts", "react", "d3")
        ),
        CatalogPackage(
            id = "npm:d3",
            name = "d3",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.ANIMATION_3D,
            description = "Data-driven documents and bespoke SVG visualizations",
            defaultVersion = "7.9.0",
            tags = listOf("visualization", "svg", "data")
        ),
        CatalogPackage(
            id = "npm:canvas-confetti",
            name = "canvas-confetti",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.ANIMATION_3D,
            description = "Performant confetti animation in the browser",
            defaultVersion = "1.9.3",
            tags = listOf("confetti", "canvas", "animation")
        ),

        // ── State, Routing & Data ─────────────────────────────────────────────
        CatalogPackage(
            id = "npm:zustand",
            name = "zustand",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.STATE_DATA,
            description = "Bear necessities for small, fast React state management",
            defaultVersion = "5.0.3",
            tags = listOf("state", "react", "store")
        ),
        CatalogPackage(
            id = "npm:@reduxjs/toolkit",
            name = "@reduxjs/toolkit",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.STATE_DATA,
            description = "Official opinionated toolset for efficient Redux development",
            defaultVersion = "2.6.1",
            tags = listOf("redux", "state", "store")
        ),
        CatalogPackage(
            id = "npm:jotai",
            name = "jotai",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.STATE_DATA,
            description = "Primitive and flexible atomic state management for React",
            defaultVersion = "2.12.2",
            tags = listOf("state", "atoms", "react")
        ),
        CatalogPackage(
            id = "npm:@tanstack/react-query",
            name = "@tanstack/react-query",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.STATE_DATA,
            description = "Powerful asynchronous state and caching for React",
            defaultVersion = "5.71.0",
            tags = listOf("data", "cache", "fetch", "react")
        ),
        CatalogPackage(
            id = "npm:axios",
            name = "axios",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.STATE_DATA,
            description = "Promise-based HTTP client for browser and Node.js",
            defaultVersion = "1.8.4",
            tags = listOf("http", "api", "fetch")
        ),
        CatalogPackage(
            id = "npm:react-router-dom",
            name = "react-router-dom",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.STATE_DATA,
            description = "Declarative client-side routing for React web apps",
            defaultVersion = "7.4.1",
            tags = listOf("router", "navigation", "react")
        ),
        CatalogPackage(
            id = "npm:zod",
            name = "zod",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.STATE_DATA,
            description = "TypeScript-first schema validation with static type inference",
            defaultVersion = "3.24.2",
            tags = listOf("validation", "schema", "typescript")
        ),
        CatalogPackage(
            id = "npm:react-hook-form",
            name = "react-hook-form",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.STATE_DATA,
            description = "Performant, flexible, extensible forms with easy validation",
            defaultVersion = "7.55.0",
            tags = listOf("forms", "validation", "react")
        ),
        CatalogPackage(
            id = "npm:lodash",
            name = "lodash",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.STATE_DATA,
            description = "Modern JavaScript utility library delivering modularity",
            defaultVersion = "4.17.21",
            tags = listOf("utility", "arrays", "objects")
        ),
        CatalogPackage(
            id = "npm:dayjs",
            name = "dayjs",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.STATE_DATA,
            description = "Fast 2kB immutable date-time library alternative to Moment.js",
            defaultVersion = "1.11.13",
            tags = listOf("date", "time", "format")
        ),
        CatalogPackage(
            id = "npm:date-fns",
            name = "date-fns",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.STATE_DATA,
            description = "Modern JavaScript date utility library",
            defaultVersion = "4.1.0",
            tags = listOf("date", "time", "functional")
        ),
        CatalogPackage(
            id = "npm:uuid",
            name = "uuid",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.STATE_DATA,
            description = "RFC9562 UUID generator for JavaScript and TypeScript",
            defaultVersion = "11.1.0",
            tags = listOf("id", "crypto", "utility")
        ),

        // ── Backend & API (Node.js) ───────────────────────────────────────────
        CatalogPackage(
            id = "npm:express",
            name = "express",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.BACKEND,
            description = "Fast, unopinionated, minimalist web framework for Node.js",
            defaultVersion = "5.1.0",
            tags = listOf("server", "api", "rest", "node")
        ),
        CatalogPackage(
            id = "npm:hono",
            name = "hono",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.BACKEND,
            description = "Ultrafast web framework for Edge, Node, Deno, and Bun",
            defaultVersion = "4.7.5",
            tags = listOf("api", "edge", "server", "fast")
        ),
        CatalogPackage(
            id = "npm:fastify",
            name = "fastify",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.BACKEND,
            description = "Fast and low-overhead web framework for Node.js",
            defaultVersion = "5.2.2",
            tags = listOf("api", "server", "node")
        ),
        CatalogPackage(
            id = "npm:@nestjs/core",
            name = "@nestjs/core",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.BACKEND,
            description = "Progressive TypeScript framework for scalable server apps",
            defaultVersion = "11.0.12",
            tags = listOf("nestjs", "backend", "typescript")
        ),
        CatalogPackage(
            id = "npm:socket.io",
            name = "socket.io",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.BACKEND,
            description = "Real-time bidirectional event-based communication",
            defaultVersion = "4.8.1",
            tags = listOf("websocket", "realtime", "chat")
        ),
        CatalogPackage(
            id = "npm:drizzle-orm",
            name = "drizzle-orm",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.BACKEND,
            description = "Lightweight, type-safe headless ORM for SQL databases",
            defaultVersion = "0.41.0",
            tags = listOf("sql", "orm", "database", "typescript")
        ),
        CatalogPackage(
            id = "npm:@prisma/client",
            name = "@prisma/client",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.BACKEND,
            description = "Next-generation auto-generated type-safe database client",
            defaultVersion = "6.5.0",
            tags = listOf("prisma", "orm", "database")
        ),
        CatalogPackage(
            id = "npm:mongoose",
            name = "mongoose",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.BACKEND,
            description = "MongoDB object modeling designed to work asynchronously",
            defaultVersion = "8.13.1",
            tags = listOf("mongodb", "nosql", "orm")
        ),
        CatalogPackage(
            id = "npm:@supabase/supabase-js",
            name = "@supabase/supabase-js",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.BACKEND,
            description = "Official JavaScript client for Supabase Auth, DB, and Storage",
            defaultVersion = "2.49.4",
            tags = listOf("supabase", "postgres", "auth")
        ),
        CatalogPackage(
            id = "npm:firebase",
            name = "firebase",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.BACKEND,
            description = "Google Firebase Web SDK (Auth, Firestore, Storage, Functions)",
            defaultVersion = "11.5.0",
            tags = listOf("firebase", "firestore", "auth")
        ),
        CatalogPackage(
            id = "npm:dotenv",
            name = "dotenv",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.BACKEND,
            description = "Loads environment variables from a .env file",
            defaultVersion = "16.4.7",
            tags = listOf("env", "config", "node")
        ),

        // ── Build, Tooling & Testing ──────────────────────────────────────────
        CatalogPackage(
            id = "npm:typescript",
            name = "typescript",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.TESTING_BUILD,
            description = "Typed superset of JavaScript that compiles to plain JS",
            defaultVersion = "5.8.2",
            tags = listOf("ts", "types", "compiler")
        ),
        CatalogPackage(
            id = "npm:tsx",
            name = "tsx",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.TESTING_BUILD,
            description = "Run TypeScript files directly in Node.js with zero config",
            defaultVersion = "4.19.3",
            tags = listOf("typescript", "runner", "esbuild")
        ),
        CatalogPackage(
            id = "npm:esbuild",
            name = "esbuild",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.TESTING_BUILD,
            description = "Extremely fast bundler and minifier for JS & TS",
            defaultVersion = "0.25.2",
            tags = listOf("bundler", "fast", "compiler")
        ),
        CatalogPackage(
            id = "npm:prettier",
            name = "prettier",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.TESTING_BUILD,
            description = "Opinionated code formatter for JS, TS, CSS, HTML, JSON",
            defaultVersion = "3.5.3",
            tags = listOf("formatter", "style", "lint")
        ),
        CatalogPackage(
            id = "npm:eslint",
            name = "eslint",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.TESTING_BUILD,
            description = "Pluggable linting utility for JavaScript and TypeScript",
            defaultVersion = "9.23.0",
            tags = listOf("linter", "quality", "static-analysis")
        ),
        CatalogPackage(
            id = "npm:vitest",
            name = "vitest",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.TESTING_BUILD,
            description = "Blazing fast Vite-native unit testing framework",
            defaultVersion = "3.1.1",
            tags = listOf("test", "unit", "vite")
        ),
        CatalogPackage(
            id = "npm:jest",
            name = "jest",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.TESTING_BUILD,
            description = "Delightful JavaScript testing framework with mocking",
            defaultVersion = "29.7.0",
            tags = listOf("test", "unit", "snapshot")
        ),
        CatalogPackage(
            id = "npm:playwright",
            name = "playwright",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.TESTING_BUILD,
            description = "Cross-browser end-to-end testing & automation",
            defaultVersion = "1.51.1",
            tags = listOf("e2e", "browser", "automation"),
            requiresNativeRuntime = true,
            runtimeNote = "Requires headless browser binaries (Chromium/Firefox)."
        ),

        // ── AI & LLM (JS/TS) ──────────────────────────────────────────────────
        CatalogPackage(
            id = "npm:openai",
            name = "openai",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.AI_ML,
            description = "Official TypeScript/Node.js SDK for the OpenAI API",
            defaultVersion = "4.91.1",
            tags = listOf("ai", "llm", "gpt", "sdk")
        ),
        CatalogPackage(
            id = "npm:@anthropic-ai/sdk",
            name = "@anthropic-ai/sdk",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.AI_ML,
            description = "Official TypeScript SDK for Anthropic Claude models",
            defaultVersion = "0.39.0",
            tags = listOf("ai", "claude", "anthropic", "llm")
        ),
        CatalogPackage(
            id = "npm:@google/genai",
            name = "@google/genai",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.AI_ML,
            description = "Official Google Gen AI SDK for Gemini models",
            defaultVersion = "0.7.0",
            tags = listOf("ai", "gemini", "google", "llm")
        ),
        CatalogPackage(
            id = "npm:ai",
            name = "ai",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.AI_ML,
            description = "Vercel AI SDK for building streaming AI applications",
            defaultVersion = "4.3.0",
            tags = listOf("ai", "streaming", "vercel", "llm")
        ),
        CatalogPackage(
            id = "npm:langchain",
            name = "langchain",
            ecosystem = PackageEcosystem.NPM,
            category = PackageCategory.AI_ML,
            description = "Framework for developing applications powered by LLMs",
            defaultVersion = "0.3.19",
            tags = listOf("ai", "agents", "rag", "llm")
        ),

        // ── Python Web ────────────────────────────────────────────────────────
        CatalogPackage(
            id = "py:fastapi",
            name = "fastapi",
            ecosystem = PackageEcosystem.PYTHON,
            category = PackageCategory.PYTHON_WEB,
            description = "Modern, fast Python web framework for building APIs",
            defaultVersion = "0.115.12",
            tags = listOf("python", "api", "async", "rest")
        ),
        CatalogPackage(
            id = "py:uvicorn",
            name = "uvicorn",
            ecosystem = PackageEcosystem.PYTHON,
            category = PackageCategory.PYTHON_WEB,
            description = "Lightning-fast ASGI web server implementation for Python",
            defaultVersion = "0.34.0",
            tags = listOf("python", "asgi", "server")
        ),
        CatalogPackage(
            id = "py:pydantic",
            name = "pydantic",
            ecosystem = PackageEcosystem.PYTHON,
            category = PackageCategory.PYTHON_WEB,
            description = "Data validation and settings management using type hints",
            defaultVersion = "2.11.1",
            tags = listOf("python", "validation", "schema")
        ),
        CatalogPackage(
            id = "py:flask",
            name = "flask",
            ecosystem = PackageEcosystem.PYTHON,
            category = PackageCategory.PYTHON_WEB,
            description = "Lightweight WSGI web application micro-framework",
            defaultVersion = "3.1.0",
            tags = listOf("python", "web", "microframework")
        ),
        CatalogPackage(
            id = "py:django",
            name = "django",
            ecosystem = PackageEcosystem.PYTHON,
            category = PackageCategory.PYTHON_WEB,
            description = "High-level Python web framework with batteries included",
            defaultVersion = "5.2",
            tags = listOf("python", "web", "orm", "fullstack")
        ),
        CatalogPackage(
            id = "py:requests",
            name = "requests",
            ecosystem = PackageEcosystem.PYTHON,
            category = PackageCategory.PYTHON_WEB,
            description = "Simple, elegant HTTP library for Python",
            defaultVersion = "2.32.3",
            tags = listOf("python", "http", "api")
        ),
        CatalogPackage(
            id = "py:httpx",
            name = "httpx",
            ecosystem = PackageEcosystem.PYTHON,
            category = PackageCategory.PYTHON_WEB,
            description = "Next-generation sync/async HTTP client for Python",
            defaultVersion = "0.28.1",
            tags = listOf("python", "http", "async")
        ),
        CatalogPackage(
            id = "py:sqlalchemy",
            name = "sqlalchemy",
            ecosystem = PackageEcosystem.PYTHON,
            category = PackageCategory.PYTHON_WEB,
            description = "SQL Toolkit and Object Relational Mapper for Python",
            defaultVersion = "2.0.40",
            tags = listOf("python", "sql", "orm")
        ),
        CatalogPackage(
            id = "py:python-dotenv",
            name = "python-dotenv",
            ecosystem = PackageEcosystem.PYTHON,
            category = PackageCategory.PYTHON_WEB,
            description = "Read key-value pairs from a .env file into env vars",
            defaultVersion = "1.1.0",
            tags = listOf("python", "env", "config")
        ),

        // ── Python Data, AI & Media ───────────────────────────────────────────
        CatalogPackage(
            id = "py:numpy",
            name = "numpy",
            ecosystem = PackageEcosystem.PYTHON,
            category = PackageCategory.PYTHON_DATA,
            description = "Fundamental package for scientific computing with arrays",
            defaultVersion = "2.2.4",
            tags = listOf("python", "math", "ml", "arrays"),
            requiresNativeRuntime = true,
            runtimeNote = "Contains C/Fortran extensions; use Termux for native wheel."
        ),
        CatalogPackage(
            id = "py:pandas",
            name = "pandas",
            ecosystem = PackageEcosystem.PYTHON,
            category = PackageCategory.PYTHON_DATA,
            description = "Fast, powerful data analysis and manipulation tool",
            defaultVersion = "2.2.3",
            tags = listOf("python", "data", "dataframe", "csv"),
            requiresNativeRuntime = true,
            runtimeNote = "Depends on numpy C extensions."
        ),
        CatalogPackage(
            id = "py:matplotlib",
            name = "matplotlib",
            ecosystem = PackageEcosystem.PYTHON,
            category = PackageCategory.PYTHON_DATA,
            description = "Comprehensive 2D plotting and visualization library",
            defaultVersion = "3.10.1",
            tags = listOf("python", "charts", "plotting")
        ),
        CatalogPackage(
            id = "py:scikit-learn",
            name = "scikit-learn",
            ecosystem = PackageEcosystem.PYTHON,
            category = PackageCategory.PYTHON_DATA,
            description = "Machine learning algorithms for Python",
            defaultVersion = "1.6.1",
            tags = listOf("python", "ml", "ai"),
            requiresNativeRuntime = true,
            runtimeNote = "Contains compiled Cython extensions."
        ),
        CatalogPackage(
            id = "py:openai",
            name = "openai",
            ecosystem = PackageEcosystem.PYTHON,
            category = PackageCategory.PYTHON_DATA,
            description = "Official Python SDK for OpenAI API",
            defaultVersion = "1.70.0",
            tags = listOf("python", "ai", "llm")
        ),
        CatalogPackage(
            id = "py:anthropic",
            name = "anthropic",
            ecosystem = PackageEcosystem.PYTHON,
            category = PackageCategory.PYTHON_DATA,
            description = "Official Python SDK for Anthropic Claude",
            defaultVersion = "0.49.0",
            tags = listOf("python", "ai", "claude")
        ),
        CatalogPackage(
            id = "py:google-genai",
            name = "google-genai",
            ecosystem = PackageEcosystem.PYTHON,
            category = PackageCategory.PYTHON_DATA,
            description = "Official Python SDK for Google Gemini models",
            defaultVersion = "1.9.0",
            tags = listOf("python", "ai", "gemini")
        ),
        CatalogPackage(
            id = "py:pillow",
            name = "pillow",
            ecosystem = PackageEcosystem.PYTHON,
            category = PackageCategory.PYTHON_DATA,
            description = "Python Imaging Library (PIL Fork) for image processing",
            defaultVersion = "11.1.0",
            tags = listOf("python", "image", "graphics")
        ),
        CatalogPackage(
            id = "py:moviepy",
            name = "moviepy",
            ecosystem = PackageEcosystem.PYTHON,
            category = PackageCategory.PYTHON_DATA,
            description = "Video editing with Python (cuts, effects, compositing)",
            defaultVersion = "2.1.2",
            tags = listOf("python", "video", "ffmpeg"),
            requiresNativeRuntime = true,
            runtimeNote = "Requires ffmpeg for video encoding."
        ),
        CatalogPackage(
            id = "py:beautifulsoup4",
            name = "beautifulsoup4",
            ecosystem = PackageEcosystem.PYTHON,
            category = PackageCategory.PYTHON_DATA,
            description = "HTML and XML parsing for web scraping",
            defaultVersion = "4.13.3",
            tags = listOf("python", "html", "scraping")
        ),
        CatalogPackage(
            id = "py:pytest",
            name = "pytest",
            ecosystem = PackageEcosystem.PYTHON,
            category = PackageCategory.PYTHON_DATA,
            description = "Mature full-featured Python testing tool",
            defaultVersion = "8.3.5",
            tags = listOf("python", "test", "unit")
        ),
        CatalogPackage(
            id = "py:ruff",
            name = "ruff",
            ecosystem = PackageEcosystem.PYTHON,
            category = PackageCategory.PYTHON_DATA,
            description = "Extremely fast Python linter and formatter written in Rust",
            defaultVersion = "0.11.2",
            tags = listOf("python", "linter", "formatter")
        ),
        CatalogPackage(
            id = "py:rich",
            name = "rich",
            ecosystem = PackageEcosystem.PYTHON,
            category = PackageCategory.PYTHON_DATA,
            description = "Rich text, tables, progress bars, and formatting in terminal",
            defaultVersion = "14.0.0",
            tags = listOf("python", "terminal", "cli", "ui")
        ),
        CatalogPackage(
            id = "py:streamlit",
            name = "streamlit",
            ecosystem = PackageEcosystem.PYTHON,
            category = PackageCategory.PYTHON_DATA,
            description = "Turn Python data scripts into shareable web apps",
            defaultVersion = "1.44.0",
            tags = listOf("python", "dashboard", "web", "ml")
        ),
        CatalogPackage(
            id = "py:yt-dlp",
            name = "yt-dlp",
            ecosystem = PackageEcosystem.PYTHON,
            category = PackageCategory.PYTHON_DATA,
            description = "Feature-rich command-line audio/video downloader",
            defaultVersion = "2025.03.31",
            tags = listOf("python", "video", "media", "cli")
        ),

        // ── Termux & Android IDE CLI Packages ─────────────────────────────────
        CatalogPackage(
            id = "termux:nodejs-lts",
            name = "nodejs-lts",
            ecosystem = PackageEcosystem.TERMUX,
            category = PackageCategory.TERMUX_CLI,
            description = "Node.js LTS runtime & npm for real JS/TS execution on Android",
            defaultVersion = "22.14.0",
            tags = listOf("termux", "node", "npm", "runtime"),
            requiresNativeRuntime = true,
            runtimeNote = "Install via Termux: pkg install nodejs-lts"
        ),
        CatalogPackage(
            id = "termux:python",
            name = "python",
            ecosystem = PackageEcosystem.TERMUX,
            category = PackageCategory.TERMUX_CLI,
            description = "Full native CPython runtime & pip on Android",
            defaultVersion = "3.12.9",
            tags = listOf("termux", "python", "pip", "runtime"),
            requiresNativeRuntime = true,
            runtimeNote = "Install via Termux: pkg install python"
        ),
        CatalogPackage(
            id = "termux:ffmpeg",
            name = "ffmpeg",
            ecosystem = PackageEcosystem.TERMUX,
            category = PackageCategory.TERMUX_CLI,
            description = "Complete cross-platform video/audio encoder (needed for Remotion)",
            defaultVersion = "7.1.1",
            tags = listOf("termux", "ffmpeg", "video", "audio", "remotion"),
            requiresNativeRuntime = true,
            runtimeNote = "Install via Termux: pkg install ffmpeg"
        ),
        CatalogPackage(
            id = "termux:chromium",
            name = "chromium",
            ecosystem = PackageEcosystem.TERMUX,
            category = PackageCategory.TERMUX_CLI,
            description = "Headless Chromium browser (required for Remotion/Playwright renders)",
            defaultVersion = "134.0",
            tags = listOf("termux", "browser", "remotion", "headless"),
            requiresNativeRuntime = true,
            runtimeNote = "Install via Termux X11 repo: pkg install x11-repo && pkg install chromium"
        ),
        CatalogPackage(
            id = "termux:git",
            name = "git",
            ecosystem = PackageEcosystem.TERMUX,
            category = PackageCategory.TERMUX_CLI,
            description = "Distributed version control system",
            defaultVersion = "2.49.0",
            tags = listOf("termux", "vcs", "github")
        ),
        CatalogPackage(
            id = "termux:clang",
            name = "clang",
            ecosystem = PackageEcosystem.TERMUX,
            category = PackageCategory.TERMUX_CLI,
            description = "LLVM C/C++/Objective-C compiler toolchain",
            defaultVersion = "19.1.7",
            tags = listOf("termux", "c", "cpp", "compiler")
        ),
        CatalogPackage(
            id = "termux:cmake",
            name = "cmake",
            ecosystem = PackageEcosystem.TERMUX,
            category = PackageCategory.TERMUX_CLI,
            description = "Cross-platform build system generator for C/C++",
            defaultVersion = "3.31.6",
            tags = listOf("termux", "cpp", "build")
        ),
        CatalogPackage(
            id = "termux:rust",
            name = "rust",
            ecosystem = PackageEcosystem.TERMUX,
            category = PackageCategory.TERMUX_CLI,
            description = "Rust compiler (rustc) and Cargo package manager",
            defaultVersion = "1.85.1",
            tags = listOf("termux", "rust", "cargo")
        ),
        CatalogPackage(
            id = "termux:golang",
            name = "golang",
            ecosystem = PackageEcosystem.TERMUX,
            category = PackageCategory.TERMUX_CLI,
            description = "Go programming language compiler and tools",
            defaultVersion = "1.24.1",
            tags = listOf("termux", "go", "compiler")
        ),
        CatalogPackage(
            id = "termux:openjdk-17",
            name = "openjdk-17",
            ecosystem = PackageEcosystem.TERMUX,
            category = PackageCategory.TERMUX_CLI,
            description = "OpenJDK 17 Java runtime and compiler (javac)",
            defaultVersion = "17.0.14",
            tags = listOf("termux", "java", "jdk", "android")
        ),
        CatalogPackage(
            id = "termux:kotlin",
            name = "kotlin",
            ecosystem = PackageEcosystem.TERMUX,
            category = PackageCategory.TERMUX_CLI,
            description = "Kotlin command-line compiler (kotlinc)",
            defaultVersion = "2.1.20",
            tags = listOf("termux", "kotlin", "jvm", "android")
        ),
        CatalogPackage(
            id = "termux:gradle",
            name = "gradle",
            ecosystem = PackageEcosystem.TERMUX,
            category = PackageCategory.TERMUX_CLI,
            description = "JVM and Android build automation tool",
            defaultVersion = "8.13",
            tags = listOf("termux", "gradle", "java", "android")
        ),
        CatalogPackage(
            id = "termux:php",
            name = "php",
            ecosystem = PackageEcosystem.TERMUX,
            category = PackageCategory.TERMUX_CLI,
            description = "PHP scripting language runtime and CLI",
            defaultVersion = "8.4.5",
            tags = listOf("termux", "php", "web")
        ),
        CatalogPackage(
            id = "termux:ruby",
            name = "ruby",
            ecosystem = PackageEcosystem.TERMUX,
            category = PackageCategory.TERMUX_CLI,
            description = "Ruby programming language interpreter",
            defaultVersion = "3.4.2",
            tags = listOf("termux", "ruby", "gems")
        ),
        CatalogPackage(
            id = "termux:sqlite",
            name = "sqlite",
            ecosystem = PackageEcosystem.TERMUX,
            category = PackageCategory.TERMUX_CLI,
            description = "Embedded relational SQL database engine CLI",
            defaultVersion = "3.49.1",
            tags = listOf("termux", "db", "sql")
        ),
        CatalogPackage(
            id = "termux:openssh",
            name = "openssh",
            ecosystem = PackageEcosystem.TERMUX,
            category = PackageCategory.TERMUX_CLI,
            description = "SSH client and server for secure remote dev",
            defaultVersion = "9.9p2",
            tags = listOf("termux", "ssh", "network")
        ),
        CatalogPackage(
            id = "termux:ripgrep",
            name = "ripgrep",
            ecosystem = PackageEcosystem.TERMUX,
            category = PackageCategory.TERMUX_CLI,
            description = "Ultra-fast recursive regex search tool (rg)",
            defaultVersion = "14.1.1",
            tags = listOf("termux", "search", "cli")
        ),
        CatalogPackage(
            id = "termux:neovim",
            name = "neovim",
            ecosystem = PackageEcosystem.TERMUX,
            category = PackageCategory.TERMUX_CLI,
            description = "Hyperextensible Vim-based terminal code editor",
            defaultVersion = "0.10.4",
            tags = listOf("termux", "editor", "vim")
        ),
        CatalogPackage(
            id = "termux:jq",
            name = "jq",
            ecosystem = PackageEcosystem.TERMUX,
            category = PackageCategory.TERMUX_CLI,
            description = "Lightweight command-line JSON processor",
            defaultVersion = "1.7.1",
            tags = listOf("termux", "json", "cli")
        ),
        CatalogPackage(
            id = "termux:tmux",
            name = "tmux",
            ecosystem = PackageEcosystem.TERMUX,
            category = PackageCategory.TERMUX_CLI,
            description = "Terminal multiplexer for persistent dev sessions",
            defaultVersion = "3.5a",
            tags = listOf("termux", "terminal", "shell")
        ),
        CatalogPackage(
            id = "termux:curl",
            name = "curl",
            ecosystem = PackageEcosystem.TERMUX,
            category = PackageCategory.TERMUX_CLI,
            description = "Command line tool for transferring data with URLs",
            defaultVersion = "8.12.1",
            tags = listOf("termux", "http", "network")
        ),
        CatalogPackage(
            id = "termux:wget",
            name = "wget",
            ecosystem = PackageEcosystem.TERMUX,
            category = PackageCategory.TERMUX_CLI,
            description = "Non-interactive network file downloader",
            defaultVersion = "1.25.0",
            tags = listOf("termux", "download", "network")
        ),
        CatalogPackage(
            id = "termux:imagemagick",
            name = "imagemagick",
            ecosystem = PackageEcosystem.TERMUX,
            category = PackageCategory.TERMUX_CLI,
            description = "Create, edit, compose, and convert bitmap images via CLI",
            defaultVersion = "7.1.1",
            tags = listOf("termux", "image", "cli")
        ),
        CatalogPackage(
            id = "termux:proot-distro",
            name = "proot-distro",
            ecosystem = PackageEcosystem.TERMUX,
            category = PackageCategory.TERMUX_CLI,
            description = "Run full Ubuntu/Debian/Alpine Linux userspaces inside Termux",
            defaultVersion = "4.18.0",
            tags = listOf("termux", "linux", "ubuntu", "debian")
        ),

        // ── Rust Crates ───────────────────────────────────────────────────────
        CatalogPackage(
            id = "rs:serde",
            name = "serde",
            ecosystem = PackageEcosystem.RUST,
            category = PackageCategory.RUST_CRATES,
            description = "Generic serialization/deserialization framework for Rust",
            defaultVersion = "1.0.219",
            tags = listOf("rust", "json", "serialization")
        ),
        CatalogPackage(
            id = "rs:serde_json",
            name = "serde_json",
            ecosystem = PackageEcosystem.RUST,
            category = PackageCategory.RUST_CRATES,
            description = "Strongly typed JSON serialization for Rust",
            defaultVersion = "1.0.140",
            tags = listOf("rust", "json")
        ),
        CatalogPackage(
            id = "rs:tokio",
            name = "tokio",
            ecosystem = PackageEcosystem.RUST,
            category = PackageCategory.RUST_CRATES,
            description = "Event-driven, non-blocking I/O async runtime for Rust",
            defaultVersion = "1.44.1",
            tags = listOf("rust", "async", "runtime")
        ),
        CatalogPackage(
            id = "rs:axum",
            name = "axum",
            ecosystem = PackageEcosystem.RUST,
            category = PackageCategory.RUST_CRATES,
            description = "Ergonomic and modular web framework built with Tokio",
            defaultVersion = "0.8.3",
            tags = listOf("rust", "web", "api")
        ),
        CatalogPackage(
            id = "rs:reqwest",
            name = "reqwest",
            ecosystem = PackageEcosystem.RUST,
            category = PackageCategory.RUST_CRATES,
            description = "Higher-level HTTP client library for Rust",
            defaultVersion = "0.12.15",
            tags = listOf("rust", "http", "client")
        ),
        CatalogPackage(
            id = "rs:clap",
            name = "clap",
            ecosystem = PackageEcosystem.RUST,
            category = PackageCategory.RUST_CRATES,
            description = "Full-featured command line argument parser for Rust",
            defaultVersion = "4.5.32",
            tags = listOf("rust", "cli", "args")
        ),
        CatalogPackage(
            id = "rs:anyhow",
            name = "anyhow",
            ecosystem = PackageEcosystem.RUST,
            category = PackageCategory.RUST_CRATES,
            description = "Flexible concrete Error type for idiomatic error handling",
            defaultVersion = "1.0.97",
            tags = listOf("rust", "error")
        ),

        // ── Go Modules ────────────────────────────────────────────────────────
        CatalogPackage(
            id = "go:github.com/gin-gonic/gin",
            name = "github.com/gin-gonic/gin",
            ecosystem = PackageEcosystem.GO,
            category = PackageCategory.GO_MODULES,
            description = "High-performance HTTP web framework written in Go",
            defaultVersion = "v1.10.0",
            tags = listOf("go", "web", "api", "rest")
        ),
        CatalogPackage(
            id = "go:github.com/gofiber/fiber/v2",
            name = "github.com/gofiber/fiber/v2",
            ecosystem = PackageEcosystem.GO,
            category = PackageCategory.GO_MODULES,
            description = "Express-inspired web framework built on Fasthttp",
            defaultVersion = "v2.52.6",
            tags = listOf("go", "web", "fast")
        ),
        CatalogPackage(
            id = "go:gorm.io/gorm",
            name = "gorm.io/gorm",
            ecosystem = PackageEcosystem.GO,
            category = PackageCategory.GO_MODULES,
            description = "Fantastic ORM library for Golang",
            defaultVersion = "v1.25.12",
            tags = listOf("go", "orm", "sql", "db")
        ),
        CatalogPackage(
            id = "go:github.com/spf13/cobra",
            name = "github.com/spf13/cobra",
            ecosystem = PackageEcosystem.GO,
            category = PackageCategory.GO_MODULES,
            description = "Library for creating powerful modern CLI applications in Go",
            defaultVersion = "v1.9.1",
            tags = listOf("go", "cli")
        ),

        // ── C / C++ Libraries ─────────────────────────────────────────────────
        CatalogPackage(
            id = "cpp:nlohmann-json",
            name = "nlohmann-json",
            ecosystem = PackageEcosystem.CPP,
            category = PackageCategory.CPP_LIBS,
            description = "Header-only modern C++ JSON library",
            defaultVersion = "3.11.3",
            tags = listOf("cpp", "json", "header-only")
        ),
        CatalogPackage(
            id = "cpp:fmt",
            name = "fmt",
            ecosystem = PackageEcosystem.CPP,
            category = PackageCategory.CPP_LIBS,
            description = "Open-source formatting library providing a fast alternative to iostream",
            defaultVersion = "11.1.4",
            tags = listOf("cpp", "format", "string")
        ),
        CatalogPackage(
            id = "cpp:spdlog",
            name = "spdlog",
            ecosystem = PackageEcosystem.CPP,
            category = PackageCategory.CPP_LIBS,
            description = "Very fast, header-only/compiled C++ logging library",
            defaultVersion = "1.15.2",
            tags = listOf("cpp", "logging")
        ),
        CatalogPackage(
            id = "cpp:sdl2",
            name = "sdl2",
            ecosystem = PackageEcosystem.CPP,
            category = PackageCategory.CPP_LIBS,
            description = "Simple DirectMedia Layer for cross-platform 2D/3D games",
            defaultVersion = "2.32.2",
            tags = listOf("cpp", "game", "graphics", "audio")
        ),

        // ── PHP Composer ──────────────────────────────────────────────────────
        CatalogPackage(
            id = "php:laravel/framework",
            name = "laravel/framework",
            ecosystem = PackageEcosystem.PHP,
            category = PackageCategory.PHP_COMPOSER,
            description = "The PHP framework for web artisans",
            defaultVersion = "12.0.0",
            tags = listOf("php", "laravel", "web")
        ),
        CatalogPackage(
            id = "php:guzzlehttp/guzzle",
            name = "guzzlehttp/guzzle",
            ecosystem = PackageEcosystem.PHP,
            category = PackageCategory.PHP_COMPOSER,
            description = "PHP HTTP client library for sending API requests",
            defaultVersion = "7.9.3",
            tags = listOf("php", "http", "client")
        ),
        CatalogPackage(
            id = "php:vlucas/phpdotenv",
            name = "vlucas/phpdotenv",
            ecosystem = PackageEcosystem.PHP,
            category = PackageCategory.PHP_COMPOSER,
            description = "Loads environment variables from .env to getenv()/\$_ENV",
            defaultVersion = "5.6.1",
            tags = listOf("php", "env", "config")
        )
    )

    fun search(
        query: String,
        category: PackageCategory = PackageCategory.ALL
    ): List<CatalogPackage> {
        val q = query.trim().lowercase()
        return allPackages.filter { pkg ->
            val catMatch = category == PackageCategory.ALL || pkg.category == category
            val qMatch = q.isEmpty() ||
                pkg.name.lowercase().contains(q) ||
                pkg.description.lowercase().contains(q) ||
                pkg.ecosystem.label.lowercase().contains(q) ||
                pkg.tags.any { it.lowercase().contains(q) }
            catMatch && qMatch
        }
    }

    fun findByName(name: String, ecosystem: PackageEcosystem? = null): CatalogPackage? {
        val normalized = name.trim().lowercase()
        return allPackages.firstOrNull {
            it.name.lowercase() == normalized && (ecosystem == null || it.ecosystem == ecosystem)
        }
    }
}
