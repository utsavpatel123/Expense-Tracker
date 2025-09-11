/** @type {import('tailwindcss').Config} */
module.exports = {
  content: [
    "./src/**/*.{html,ts,scss}",
    "./projects/**/*.{html,ts}"
  ],
  theme: {
    extend: {
      colors: {
        primary: '#667eea', // You can change this to any color you like
      },
      animation: {
        float: "float 8s ease-in-out infinite",
        fadeIn: "fadeIn 1s ease-out both",
        slideUp: "slideUp 1s ease-out both",
        chart: "chart 1s ease-out both",
      },
      keyframes: {
        float: {
          "0%, 100%": { transform: "translateY(0)" },
          "50%": { transform: "translateY(-20px)" },
        },
        fadeIn: {
          from: { opacity: 0, transform: "translateY(30px)" },
          to: { opacity: 1, transform: "translateY(0)" },
        },
        slideUp: {
          from: { opacity: 0, transform: "translateY(50px)" },
          to: { opacity: 1, transform: "translateY(0)" },
        },
        chart: {
          from: { transform: "scaleY(0)" },
          to: { transform: "scaleY(1)" },
        },
      },
    },
  },
  plugins: [],
}
