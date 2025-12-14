<template>
    <div>
        <div style="border-radius: 5px;padding: 20px 0 60px 0;width: 100%;background-color: #fafafa;">
            <div style="height: 100px;line-height: 100px;text-align: center;font-size: 24px;">
                健康生活，快乐人生，从此刻开始！
            </div>
            <div style="height: 50px;line-height: 50px;text-align: center;font-size: 30px;font-weight: bolder;">
                每一点改变，都值得被记录。
                <span @click="toRecord"
                    style="cursor: pointer;;padding: 5px 10px;background-color: #000;border-radius: 5px;color: #fff;">
                    前去记录
                    <i class="el-icon-right"></i>
                </span>
            </div>
        </div>
        <!--
        <div style="padding: 30px 0;">
            <div style="padding: 30px 0; background-color: #ffffff; border-radius: 10px; margin: 20px 0;">
                <div style="position: relative; width: 20%; height: 200px; background-color: #f5f5f5; border-radius: 10px; cursor: pointer;"
                    @click="handleClick">                    
                    <div style="position: absolute; top: 20px; left: 20px; font-size: 30px; font-weight: bold;">
                        体重
                    </div>      
                    <div style="position: absolute; bottom: 0; left: 0; font-size: 20px; font-weight: bold;">
                        65kg
                    </div>
                    <svg t="1743433819607" class="icon" viewBox="0 0 1238 1024" version="1.1"
                        xmlns="http://www.w3.org/2000/svg" p-id="7075"
                        style="position: absolute; bottom: 0; right: 15px; width: 100px; height: 100px;">
                        <path
                            d="M359.72740734 527.02704605c0 224.45487331 181.96993365 406.42480583 406.42480583 406.42480583 224.45487331 0 406.42480583-181.96993365 406.42480697-406.42480583a406.42480583 406.42480583 0 1 0-812.8496128 0z"
                            fill="#2db391" fill-opacity=".4" p-id="7076"></path>
                        <path
                            d="M1055.148651 974.72893h-709.417674c-90.35014-0.095256-163.60186-71.370419-163.673303-159.315349v-132.786604h54.62921v132.76279c0.047628 58.629953 48.890047 106.162605 109.139349 106.210233h709.322418c60.249302-0.047628 109.067907-47.580279 109.139349-106.210233v-132.76279h54.605395v132.76279c-0.071442 87.992558-73.346977 159.291535-163.744744 159.339163z"
                            fill="#515151" p-id="7077"></path>
                        <path
                            d="M1056.506047 841.96614H344.397395c-89.611907-0.11907-162.244465-70.798884-162.339721-158.005582V163.458977c0.095256-87.206698 72.727814-157.886512 162.339721-158.005582h712.108652c89.611907 0.095256 162.244465 70.77507 162.33972 158.005582V683.936744c-0.095256 87.206698-72.727814 157.886512-162.33972 158.005582zM344.397395 58.558512c-59.51107 0.071442-107.710512 46.98493-107.781953 104.900465V683.936744c0.071442 57.891721 48.270884 104.829023 107.781953 104.900465h712.108652c59.487256-0.071442 107.686698-47.008744 107.781953-104.900465V163.458977c-0.095256-57.915535-48.294698-104.829023-107.781953-104.900465H344.397395z"
                            fill="#515151" p-id="7078"></path>
                        <path
                            d="M525.335814 457.632744l-177.009116-151.290046 15.812465-19.765582c36.62586-45.627535 85.253953-83.467907 140.573767-109.44893A440.177116 440.177116 0 0 1 690.604651 136.263442c62.487814-0.23814 124.237395 12.930977 180.890791 38.554791 54.010047 24.480744 102.018977 60.320744 138.882977 103.614511l16.907907 19.860837-175.199256 149.837396-17.241303-25.528558a161.244279 161.244279 0 0 0-59.773023-52.390698 184.486698 184.486698 0 0 0-84.420465-20.122791c-62.511628 0-119.474605 30.48186-148.646698 79.586233l-16.669767 27.957581z m-101.49507-157.434046l89.540465 76.490418c41.698233-49.842605 106.948465-79.776744 177.199628-79.776744 38.340465-0.095256 76.109395 8.954047 110.020465 26.338233a219.945674 219.945674 0 0 1 60.77321 46.127628l89.254697-76.228466a349.565023 349.565023 0 0 0-102.138046-70.132093 379.522977 379.522977 0 0 0-157.838884-33.577674 384.023814 384.023814 0 0 0-162.196837 35.60186 346.850233 346.850233 0 0 0-104.614698 75.156838z"
                            fill="#2db391" p-id="7079"></path>
                        <path
                            d="M690.652279 221.279256c16.574512 0 30.029395 13.097674 30.029395 29.219721v58.344186c0 16.14586-13.454884 29.219721-30.029395 29.219721s-30.005581-13.097674-30.005581-29.219721v-58.344186c0-16.14586 13.43107-29.219721 30.005581-29.219721z"
                            fill="#2db391" p-id="7080"></path>
                    </svg>
                </div>
            </div>
        </div>
        -->
        <div style="padding: 30px 0;">
            <div style="padding: 30px 0; background-color: #ffffff; border-radius: 10px; margin: 20px 0;">
                <div style="display: flex; justify-content: space-between;">
                    <div style="position: relative; width: calc(20% - 6px); height: 200px; background-color: #f5f5f5; border-radius: 10px; cursor: pointer;"
                        onclick="handleClick()" role="button" tabindex="0">
                        <div style="position: absolute; top: 20px; left: 20px; font-size: 30px; font-weight: bold;">
                            体重
                        </div>
                        <div style="position: absolute; bottom: 20px; left: 20px; font-size: 30px; font-weight: bold;">
                            65kg
                        </div>
                        <svg t="1743433819607" class="icon" viewBox="0 0 1238 1024" version="1.1"
                            xmlns="http://www.w3.org/2000/svg" p-id="7075"
                            style="position: absolute; bottom: 0; right: 15px; width: 100px; height: 100px;">
                            <path
                                d="M359.72740734 527.02704605c0 224.45487331 181.96993365 406.42480583 406.42480583 406.42480583 224.45487331 0 406.42480583-181.96993365 406.42480697-406.42480583a406.42480583 406.42480583 0 1 0-812.8496128 0z"
                                fill="#2db391" fill-opacity=".4" p-id="7076"></path>
                            <path
                                d="M1055.148651 974.72893h-709.417674c-90.35014-0.095256-163.60186-71.370419-163.673303-159.315349v-132.786604h54.62921v132.76279c0.047628 58.629953 48.890047 106.162605 109.139349 106.210233h709.322418c60.249302-0.047628 109.067907-47.580279 109.139349-106.210233v-132.76279h54.605395v132.76279c-0.071442 87.992558-73.346977 159.291535-163.744744 159.339163z"
                                fill="#515151" p-id="7077"></path>
                            <path
                                d="M1056.506047 841.96614H344.397395c-89.611907-0.11907-162.244465-70.798884-162.339721-158.005582V163.458977c0.095256-87.206698 72.727814-157.886512 162.339721-158.005582h712.108652c89.611907 0.095256 162.244465 70.77507 162.33972 158.005582V683.936744c-0.095256 87.206698-72.727814 157.886512-162.33972 158.005582zM344.397395 58.558512c-59.51107 0.071442-107.710512 46.98493-107.781953 104.900465V683.936744c0.071442 57.891721 48.270884 104.829023 107.781953 104.900465h712.108652c59.487256-0.071442 107.686698-47.008744 107.781953-104.900465V163.458977c-0.095256-57.915535-48.294698-104.829023-107.781953-104.900465H344.397395z"
                                fill="#515151" p-id="7078"></path>
                            <path
                                d="M525.335814 457.632744l-177.009116-151.290046 15.812465-19.765582c36.62586-45.627535 85.253953-83.467907 140.573767-109.44893A440.177116 440.177116 0 0 1 690.604651 136.263442c62.487814-0.23814 124.237395 12.930977 180.890791 38.554791 54.010047 24.480744 102.018977 60.320744 138.882977 103.614511l16.907907 19.860837-175.199256 149.837396-17.241303-25.528558a161.244279 161.244279 0 0 0-59.773023-52.390698 184.486698 184.486698 0 0 0-84.420465-20.122791c-62.511628 0-119.474605 30.48186-148.646698 79.586233l-16.669767 27.957581z m-101.49507-157.434046l89.540465 76.490418c41.698233-49.842605 106.948465-79.776744 177.199628-79.776744 38.340465-0.095256 76.109395 8.954047 110.020465 26.338233a219.945674 219.945674 0 0 1 60.77321 46.127628l89.254697-76.228466a349.565023 349.565023 0 0 0-102.138046-70.132093 379.522977 379.522977 0 0 0-157.838884-33.577674 384.023814 384.023814 0 0 0-162.196837 35.60186 346.850233 346.850233 0 0 0-104.614698 75.156838z"
                                fill="#2db391" p-id="7079"></path>
                            <path
                                d="M690.652279 221.279256c16.574512 0 30.029395 13.097674 30.029395 29.219721v58.344186c0 16.14586-13.454884 29.219721-30.029395 29.219721s-30.005581-13.097674-30.005581-29.219721v-58.344186c0-16.14586 13.43107-29.219721 30.005581-29.219721z"
                                fill="#2db391" p-id="7080"></path>
                        </svg>
                    </div>
                    <div style="position: relative; width: calc(20% - 6px); height: 200px; background-color: #f5f5f5; border-radius: 10px; cursor: pointer;"
                        onclick="handleClick()" role="button" tabindex="0">
                        <div style="position: absolute; top: 20px; left: 20px; font-size: 30px; font-weight: bold;">
                            吃药
                        </div>
                        <div style="position: absolute; bottom: 20px; left: 20px; font-size: 30px; font-weight: bold;">
                            65kg
                        </div>
                        <svg t="1743467063337" class="icon" viewBox="0 0 1024 1024" version="1.1"
                            xmlns="http://www.w3.org/2000/svg" p-id="5854"
                            style="position: absolute; bottom: 0; right: 15px; width: 100px; height: 100px;">
                            <path
                                d="M384.99328 394.09152l242.77504 242.80576-232.86272 232.86272c-33.536 33.50528-77.46048 50.28864-121.38496 50.28864s-87.84896-16.78336-121.38496-50.28864c-67.072-67.04128-67.072-175.76448 0-242.80576l232.8576-232.86272z"
                                fill="#5FCEFF" p-id="5855"></path>
                            <path
                                d="M846.848 175.0016c58.2144 58.2144 58.2144 152.9344 0 211.1488l-219.0848 219.0848-211.1488-211.1488 219.0848-219.0848c28.16-28.2112 65.6896-43.7248 105.5744-43.7248 39.8848 0 77.3632 15.5136 105.5744 43.7248z m-53.76 42.7008c3.9936-11.6736-2.2528-24.4224-13.9264-28.416a133.248 133.248 0 0 0-78.7456-2.4064 22.38976 22.38976 0 0 0-16.4864 21.5552c0 1.9456 0.256 3.9424 0.8192 5.9392 3.2256 11.9296 15.5648 18.944 27.4944 15.6672 17.3568-4.7616 35.4816-4.1984 52.3776 1.5872 2.4064 0.8192 4.864 1.2288 7.2704 1.2288 9.5744 0 18.0736-6.0928 21.1968-15.1552z m-151.6544 66.816a22.34368 22.34368 0 0 0 0-31.6416c-8.704-8.704-22.8864-8.704-31.6416 0l-94.1056 94.1056a22.41024 22.41024 0 0 0 15.8208 38.2464c5.9392 0 11.6224-2.3552 15.8208-6.5536l94.1056-94.1568z"
                                fill="#FFFFFF" p-id="5856"></path>
                            <path
                                d="M878.4896 143.36c75.6736 75.6736 75.6736 198.8096 0 274.432l-467.7632 467.8144c-36.7104 36.608-85.4016 56.832-137.216 56.832-51.7632 0-100.5056-20.1728-137.216-56.832-36.6592-36.6592-56.832-85.4016-56.832-137.2672 0-51.8144 20.1728-100.5568 56.832-137.216L604.0576 143.36c36.608-36.6592 85.3504-56.832 137.216-56.832s100.5568 20.1728 137.216 56.832z m-31.6416 242.7904c58.2144-58.2144 58.2144-152.9344 0-211.1488-28.2112-28.2112-65.6896-43.7248-105.5744-43.7248-39.8848 0-77.4144 15.5136-105.5744 43.7248L416.6144 394.0864l211.1488 211.1488 219.0848-219.0848z m-467.7632 467.7632l217.0368-217.0368-211.1488-211.1488-217.0368 217.0368c-28.2112 28.2112-43.7248 65.6896-43.7248 105.5744 0 39.8848 15.5136 77.4144 43.7248 105.5744 28.2624 28.2112 65.7408 43.776 105.5744 43.776s77.3632-15.5648 105.5744-43.776z"
                                fill="#4F46A3" p-id="5857"></path>
                            <path
                                d="M779.1616 189.2864c11.6736 3.9936 17.92 16.7424 13.9264 28.416a22.43072 22.43072 0 0 1-21.1968 15.1552c-2.4064 0-4.864-0.4096-7.2704-1.2288-16.896-5.7856-35.0208-6.3488-52.3776-1.5872-11.9296 3.2768-24.2688-3.7376-27.4944-15.6672-0.5632-1.9968-0.8192-3.9936-0.8192-5.9392 0-9.8304 6.5536-18.8416 16.4864-21.5552 26.0608-7.168 53.248-6.2976 78.7456 2.4064zM641.4336 252.8768a22.34368 22.34368 0 0 1 0 31.6416L547.328 378.6752c-4.1984 4.1984-9.8816 6.5536-15.8208 6.5536a22.41024 22.41024 0 0 1-15.8208-38.2464l94.1056-94.1056c8.7552-8.704 22.9376-8.704 31.6416 0z"
                                fill="#4F46A3" p-id="5858"></path>
                        </svg>
                    </div>
                    <div style="position: relative; width: calc(20% - 6px); height: 200px; background-color: #f5f5f5; border-radius: 10px; cursor: pointer;"
                        onclick="handleClick()" role="button" tabindex="0">
                        <div style="position: absolute; top: 20px; left: 20px; font-size: 30px; font-weight: bold;">
                            科学健身
                        </div>
                        <div style="position: absolute; bottom: 20px; left: 20px; font-size: 30px; font-weight: bold;">
                            还剩--卡
                        </div>
                        <svg t="1743467063337" class="icon" viewBox="0 0 1024 1024" version="1.1"
                            xmlns="http://www.w3.org/2000/svg" p-id="5854"
                            style="position: absolute; bottom: 0; right: 15px; width: 100px; height: 100px;">
                            <path
                                d="M444.97 885.03c77.42 77.42 202.95 77.42 280.37 0 77.42-77.42 77.42-202.95 0-280.37-77.42-77.42-202.94-77.42-280.37 0-77.42 77.42-77.43 202.95 0 280.37z m0 0"
                                fill="#68B56D" p-id="20481"></path>
                            <path
                                d="M369.95 627.84l-25.89-25.89c-4.67-4.67-4.67-12.3 0-16.97l246.22-246.22c4.67-4.67 12.3-4.67 16.97 0l25.89 25.89c4.67 4.67 4.67 12.3 0 16.97L386.92 627.84c-4.67 4.67-12.31 4.67-16.97 0zM466.5 724.4l-25.89-25.89c-4.67-4.67-4.67-12.3 0-16.97l246.22-246.22c4.67-4.67 12.3-4.67 16.97 0l25.89 25.89c4.67 4.67 4.67 12.3 0 16.97L483.47 724.4c-4.67 4.67-12.3 4.67-16.97 0z"
                                fill="#666666" p-id="20482"></path>
                            <path
                                d="M465.56 940.04c-30.37 0-58.85-11.76-80.21-33.12l38.18-38.18c11.16 11.16 26.08 17.3 42.02 17.3s30.87-6.15 42.02-17.3c23.17-23.17 23.17-60.88 0-84.05L283.76 560.87c-23.17-23.17-60.88-23.17-84.05 0-11.16 11.16-17.3 26.08-17.3 42.02s6.15 30.87 17.3 42.02l-38.18 38.18c-21.36-21.36-33.12-49.84-33.12-80.21s11.76-58.85 33.12-80.21c44.23-44.23 116.19-44.23 160.42 0L545.77 746.5c21.36 21.36 33.12 49.84 33.12 80.21s-11.76 58.85-33.12 80.21c-21.36 21.36-49.84 33.12-80.21 33.12zM832.01 573.59c-30.37 0-58.85-11.76-80.21-33.12L527.98 316.65c-44.23-44.23-44.23-116.19 0-160.42 44.23-44.23 116.19-44.23 160.42 0l-38.18 38.18c-11.16-11.16-26.08-17.3-42.02-17.3s-30.87 6.14-42.02 17.3c-23.17 23.17-23.17 60.88 0 84.05L790 502.28c11.16 11.16 26.08 17.3 42.02 17.3s30.87-6.14 42.02-17.3 17.3-26.08 17.3-42.02-6.15-30.87-17.3-42.02l38.18-38.18c21.36 21.36 33.12 49.84 33.12 80.21s-11.76 58.85-33.12 80.21c-21.36 21.35-49.84 33.11-80.21 33.11z"
                                fill="#666666" p-id="20483"></path>
                            <path
                                d="M342.4 943.59c-26.24 0-50.86-10.17-69.32-28.63L153.5 795.38c-38.22-38.23-38.22-100.42 0-138.65 18.46-18.46 43.08-28.63 69.32-28.63s50.86 10.17 69.32 28.63l119.58 119.58c38.22 38.23 38.22 100.42 0 138.65-18.46 18.46-43.08 28.63-69.32 28.63zM222.82 682.1c-11.82 0-22.88 4.55-31.14 12.81-17.17 17.17-17.17 45.11 0 62.28l119.58 119.58c8.26 8.26 19.32 12.81 31.14 12.81s22.88-4.55 31.14-12.81c17.17-17.17 17.17-45.11 0-62.28L253.96 694.92c-8.26-8.27-19.32-12.82-31.14-12.82z"
                                fill="#666666" p-id="20484"></path>
                            <path
                                d="M858 428.02c-25.11 0-50.21-9.56-69.32-28.67L669.1 279.78c-18.46-18.46-28.63-43.08-28.63-69.32 0-26.24 10.17-50.86 28.63-69.32 18.46-18.46 43.08-28.63 69.32-28.63s50.86 10.17 69.32 28.63l119.58 119.58c18.46 18.46 28.63 43.08 28.63 69.32 0 26.24-10.17 50.86-28.63 69.32-19.11 19.11-44.21 28.66-69.32 28.66zM738.42 166.5c-11.82 0-22.88 4.55-31.14 12.81-8.26 8.26-12.81 19.32-12.81 31.14s4.55 22.88 12.81 31.14l119.58 119.58c17.17 17.17 45.11 17.17 62.28 0 8.26-8.26 12.81-19.32 12.81-31.14s-4.55-22.88-12.81-31.14L769.56 179.31c-8.26-8.26-19.32-12.81-31.14-12.81z"
                                fill="#666666" p-id="20485"></path>
                        </svg>
                    </div>
                    <div style="position: relative; width: calc(20% - 6px); height: 200px; background-color: #f5f5f5; border-radius: 10px; cursor: pointer;"
                        onclick="handleClick()" role="button" tabindex="0">
                        <div style="position: absolute; top: 20px; left: 20px; font-size: 30px; font-weight: bold;">
                            健康饮食
                        </div>
                        <div style="position: absolute; bottom: 20px; left: 20px; font-size: 30px; font-weight: bold;">
                            可吃--卡
                        </div>
                        <svg t="1743467063337" class="icon" viewBox="0 0 1024 1024" version="1.1"
                            xmlns="http://www.w3.org/2000/svg" p-id="5854"
                            style="position: absolute; bottom: 0; right: 15px; width: 100px; height: 100px;">
                            <path
                                d="M882.02 849.69H199.99c-22.03 0-39.88-17.86-39.88-39.88V192.88c0-22.03 17.86-39.88 39.88-39.88h682.04c22.03 0 39.88 17.86 39.88 39.88V809.8c0 22.03-17.86 39.89-39.89 39.89z"
                                fill="#B1F1A8" p-id="31213"></path>
                            <path d="M160.1 276.42h761.8v419.66H160.1z" fill="#F5F5FF" p-id="31214"></path>
                            <path d="M751.04 375.75a21.45 21.98 0 1 0 42.9 0 21.45 21.98 0 1 0-42.9 0Z" fill="#B7B3FF"
                                p-id="31215"></path>
                            <path d="M824.37 375.75a21.45 21.98 0 1 0 42.9 0 21.45 21.98 0 1 0-42.9 0Z" fill="#B7B3FF"
                                p-id="31216"></path>
                            <path d="M677.71 452.08a21.45 21.98 0 1 0 42.9 0 21.45 21.98 0 1 0-42.9 0Z" fill="#B7B3FF"
                                p-id="31217"></path>
                            <path d="M751.04 452.08a21.45 21.98 0 1 0 42.9 0 21.45 21.98 0 1 0-42.9 0Z" fill="#B7B3FF"
                                p-id="31218"></path>
                            <path d="M604.38 452.08a21.45 21.98 0 1 0 42.9 0 21.45 21.98 0 1 0-42.9 0Z" fill="#B7B3FF"
                                p-id="31219"></path>
                            <path d="M677.71 375.75a21.45 21.98 0 1 0 42.9 0 21.45 21.98 0 1 0-42.9 0Z" fill="#B7B3FF"
                                p-id="31220"></path>
                            <path d="M604.38 375.75a21.45 21.98 0 1 0 42.9 0 21.45 21.98 0 1 0-42.9 0Z" fill="#B7B3FF"
                                p-id="31221"></path>
                            <path d="M534.13 375.75a21.45 21.98 0 1 0 42.9 0 21.45 21.98 0 1 0-42.9 0Z" fill="#B7B3FF"
                                p-id="31222"></path>
                            <path d="M460.79 375.75a21.45 21.98 0 1 0 42.9 0 21.45 21.98 0 1 0-42.9 0Z" fill="#B7B3FF"
                                p-id="31223"></path>
                            <path d="M824.37 452.08a21.45 21.98 0 1 0 42.9 0 21.45 21.98 0 1 0-42.9 0Z" fill="#B7B3FF"
                                p-id="31224"></path>
                            <path d="M677.71 528.56a21.45 21.98 0 1 0 42.9 0 21.45 21.98 0 1 0-42.9 0Z" fill="#B7B3FF"
                                p-id="31225"></path>
                            <path d="M751.04 528.56a21.45 21.98 0 1 0 42.9 0 21.45 21.98 0 1 0-42.9 0Z" fill="#B7B3FF"
                                p-id="31226"></path>
                            <path d="M604.38 528.56a21.45 21.98 0 1 0 42.9 0 21.45 21.98 0 1 0-42.9 0Z" fill="#B7B3FF"
                                p-id="31227"></path>
                            <path d="M824.37 528.56a21.45 21.98 0 1 0 42.9 0 21.45 21.98 0 1 0-42.9 0Z" fill="#B7B3FF"
                                p-id="31228"></path>
                            <path d="M677.71 604.89a21.45 21.98 0 1 0 42.9 0 21.45 21.98 0 1 0-42.9 0Z" fill="#B7B3FF"
                                p-id="31229"></path>
                            <path d="M751.04 604.89a21.45 21.98 0 1 0 42.9 0 21.45 21.98 0 1 0-42.9 0Z" fill="#B7B3FF"
                                p-id="31230"></path>
                            <path d="M604.38 604.89a21.45 21.98 0 1 0 42.9 0 21.45 21.98 0 1 0-42.9 0Z" fill="#B7B3FF"
                                p-id="31231"></path>
                            <path d="M534.13 452.08a21.45 21.98 0 1 0 42.9 0 21.45 21.98 0 1 0-42.9 0Z" fill="#B7B3FF"
                                p-id="31232"></path>
                            <path d="M460.79 450.17a21.45 21.98 0 1 0 42.9 0 21.45 21.98 0 1 0-42.9 0Z" fill="#B7B3FF"
                                p-id="31233"></path>
                            <path d="M534.13 528.63a21.45 21.98 0 1 0 42.9 0 21.45 21.98 0 1 0-42.9 0Z" fill="#B7B3FF"
                                p-id="31234"></path>
                            <path d="M534.13 604.89a21.45 21.98 0 1 0 42.9 0 21.45 21.98 0 1 0-42.9 0Z" fill="#B7B3FF"
                                p-id="31235"></path>
                            <path
                                d="M293.05 203.28h-13.74c-14.68 0-26.59-11.9-26.59-26.59v-47.4c0-14.68 11.9-26.59 26.59-26.59h13.74c14.68 0 26.59 11.9 26.59 26.59v47.4c-0.01 14.69-11.91 26.59-26.59 26.59zM420.46 203.28h-13.74c-14.68 0-26.59-11.9-26.59-26.59v-47.4c0-14.68 11.9-26.59 26.59-26.59h13.74c14.68 0 26.59 11.9 26.59 26.59v47.4c0 14.69-11.91 26.59-26.59 26.59zM547.87 203.28h-13.74c-14.68 0-26.59-11.9-26.59-26.59v-47.4c0-14.68 11.9-26.59 26.59-26.59h13.74c14.68 0 26.59 11.9 26.59 26.59v47.4c0 14.69-11.9 26.59-26.59 26.59zM675.29 203.28h-13.74c-14.68 0-26.59-11.9-26.59-26.59v-47.4c0-14.68 11.9-26.59 26.59-26.59h13.74c14.68 0 26.59 11.9 26.59 26.59v47.4c0 14.69-11.91 26.59-26.59 26.59zM802.7 203.28h-13.74c-14.68 0-26.59-11.9-26.59-26.59v-47.4c0-14.68 11.9-26.59 26.59-26.59h13.74c14.68 0 26.59 11.9 26.59 26.59v47.4c0 14.69-11.9 26.59-26.59 26.59z"
                                fill="#F5F5FF" p-id="31236"></path>
                            <path
                                d="M114.03 408.8c15.07 18.2 89.17 99.46 183.68 62.7a2.739 2.739 0 0 0 1.68-3.07c-2.88-14.87-26.12-97.3-183.89-64.07-1.9 0.4-2.76 2.89-1.47 4.44z"
                                fill="#67A9A7" p-id="31237"></path>
                            <path
                                d="M305.14 560.52c-2.26 0-4.39-1.35-5.28-3.58-0.4-1-9.75-24.87-8.75-56.74 0.93-29.59 11.34-71.79 55.71-104.79a5.682 5.682 0 0 1 6.78 9.12c-32.57 24.23-49.77 56.39-51.12 95.61-1.02 29.6 7.85 52.38 7.94 52.61 1.15 2.92-0.27 6.22-3.19 7.37-0.68 0.27-1.39 0.4-2.09 0.4z"
                                fill="#D6B5B0" p-id="31238"></path>
                            <path
                                d="M247.01 545.05c29.36 10.55 61.08 9.74 90.99 1.11 64.94-18.74 164.85-20.35 138.11 161.89 0 0-16.5 221.57-141.52 170.76-31.31-12.73-65.78-10.07-97.69 0.86-43.6 14.93-104.01 3.12-129-153.75-31.95-200.52 75.37-203.77 139.11-180.87z"
                                fill="#E95A6B" p-id="31239"></path>
                            <path d="M147.51 626.87a52.79 42.13 0 1 0 105.58 0 52.79 42.13 0 1 0-105.58 0Z"
                                fill="#ED8A96" p-id="31240"></path>
                            <path d="M343.56 621.98a43.11 39.06 0 1 0 86.22 0 43.11 39.06 0 1 0-86.22 0Z" fill="#ED8A96"
                                p-id="31241"></path>
                            <path
                                d="M230.79 759.17c-8.59 0-15.18 8.08-14.17 17.18 8.99 81.61 74.03 144.94 153.02 144.94 78.99 0 144.03-63.33 153.02-144.94 1-9.1-5.58-17.18-14.17-17.18h-277.7zM336.62 769.71l-25.24 39.88"
                                fill="#F8E1D3" p-id="31242"></path>
                            <path
                                d="M311.38 815.27a5.682 5.682 0 0 1-4.79-8.72l25.24-39.88a5.682 5.682 0 0 1 9.6 6.08l-25.24 39.88a5.691 5.691 0 0 1-4.81 2.64z"
                                fill="#D6B5B0" p-id="31243"></path>
                            <path d="M400.81 768.96l29.87 36.07" fill="#F8E1D3" p-id="31244"></path>
                            <path
                                d="M430.68 810.71c-1.63 0-3.26-0.7-4.38-2.06l-29.87-36.07c-2-2.42-1.66-6 0.75-8 2.42-2 6-1.67 8 0.75l29.87 36.07c2 2.42 1.66 6-0.75 8a5.642 5.642 0 0 1-3.62 1.31z"
                                fill="#D6B5B0" p-id="31245"></path>
                            <path d="M369.32 775.57l0.32 48.11" fill="#F8E1D3" p-id="31246"></path>
                            <path
                                d="M369.64 829.36a5.68 5.68 0 0 1-5.68-5.64l-0.32-48.11a5.683 5.683 0 0 1 5.64-5.72h0.04a5.68 5.68 0 0 1 5.68 5.64l0.32 48.11c0.02 3.14-2.51 5.7-5.64 5.72h-0.04z"
                                fill="#D6B5B0" p-id="31247"></path>
                            <path
                                d="M921.91 797.21H623.66c-12.43 0-22.5-10.07-22.5-22.5v-2.7c0-12.43 10.07-22.5 22.5-22.5H921.9v47.7z"
                                fill="#F5F5FF" p-id="31248"></path>
                        </svg>
                    </div>
                    <div style="position: relative; width: calc(20% - 6px); height: 200px; background-color: #f5f5f5; border-radius: 10px; cursor: pointer;"
                        onclick="handleClick()" role="button" tabindex="0">
                        <div style="position: absolute; top: 20px; left: 20px; font-size: 30px; font-weight: bold;">
                            AI问诊
                        </div>
                        <div style="position: absolute; bottom: 20px; left: 20px; font-size: 30px; font-weight: bold;">
                            kg
                        </div>
                        <svg t="1743467063337" class="icon" viewBox="0 0 1024 1024" version="1.1"
                            xmlns="http://www.w3.org/2000/svg" p-id="5854"
                            style="position: absolute; bottom: 0; right: 15px; width: 100px; height: 100px;">

                            <path
                                d="M129.024 761.856c-8.704-24.064 68.096-94.72 156.16-104.448 40.96-4.608 62.464-5.632 116.224 5.632 16.896 3.584 31.744 7.68 44.032 11.264 17.408 5.12 25.6 8.192 45.568 15.36 12.8 4.608 32.256 10.752 55.808 17.92 9.728 2.56 24.064 4.608 40.448 1.536 29.184-5.632 44.544-23.552 68.608-45.568 40.448-36.352 75.264-68.096 119.296-69.632 27.136-0.512 55.296 8.192 69.12 15.872 7.68 4.096 16.896 11.264 18.432 12.8 3.584 3.072 9.216 8.192 15.36 15.36 0 0 1.024 1.024 1.536 2.048 5.12 6.656 19.968 27.648 20.992 49.152 1.024 40.448-37.376 76.8-69.632 91.648-75.776 35.328-120.32-35.84-221.696-19.456-99.328 15.872-153.6 99.84-192.512 74.752-20.48-13.312-11.264-39.424-37.376-57.856-25.088-17.408-52.224-7.68-98.816-2.56-6.656 0.512-141.312 14.848-151.552-13.824z"
                                fill="#DDD2FF" p-id="36802"></path>
                            <path
                                d="M856.576 68.096c36.352 0 66.56 28.672 68.096 65.024v635.904c0 36.352-28.672 66.56-65.024 68.096h-276.992l-159.744 121.856c-22.016 16.384-52.736 2.048-54.784-24.576v-97.28H167.424c-36.352 0-66.56-28.672-68.096-65.024V136.704c0-36.352 28.672-66.56 65.024-68.096h692.224z m-20.48 680.448V146.944H187.904v601.6h215.04c17.92 0 32.768 24.064 34.304 41.984v52.224l114.176-87.04c5.12-4.096 11.264-6.144 17.408-6.656h3.072l264.192-0.512z"
                                fill="#46444B" p-id="36803"></path>
                            <path
                                d="M546.304 286.72v108.544c0 7.68 6.144 13.824 13.824 13.824h108.544c7.68 0 13.824 6.144 13.824 13.824v40.448c0 7.68-6.144 13.824-13.824 13.824h-108.544c-7.68 0-13.824 6.144-13.824 13.824v108.544c0 7.68-6.144 13.824-13.824 13.824h-40.96c-7.68 0-13.824-6.144-13.824-13.824V491.52c0-7.68-6.144-13.824-13.824-13.824H355.328c-7.68 0-13.824-6.144-13.824-13.824v-40.448c0-7.68 6.144-13.824 13.824-13.824h108.544c7.68 0 13.824-6.144 13.824-13.824V286.72c0-7.68 6.144-13.824 13.824-13.824h40.448c8.192 0 14.336 6.144 14.336 13.824z"
                                fill="#663FA9" p-id="36804"></path>
                        </svg>
                    </div>
                </div>
            </div>
        </div>
        <div style="padding: 30px 0;">
            <div style="margin: 20px 0;">
                <!-- 选择具体的指标模型 -->
                <el-select size="small" @change="modelChange" v-model="userHealthQueryDto.healthModelConfigId"
                    placeholder="请选择">
                    <el-option v-for="model in usersHealthModelConfig" :key="model.id" :label="model.name"
                        :value="model.id">
                    </el-option>
                </el-select>
            </div>
            <div>
                <LineChart @on-selected="onSelectedTime" height="500px" tag="" :values="values" :date="dates" />
            </div>
        </div>
        <div>
            <h2 style="padding-left: 20px;border-left: 2px solid rgb(43, 121, 203);">健康指标数据</h2>
            <el-row style="padding: 10px;margin-left: 10px;">
                <el-row style="display: flex;justify-content: left;align-items: center;gap: 10px;">
                    <el-select size="small" @change="fetchFreshData" v-model="healthModelConfigId" placeholder="请选择模型项">
                        <el-option :key="null" label="全部" :value="null">
                        </el-option>
                        <el-option v-for="model in usersHealthModelConfig" :key="model.id" :label="model.name"
                            :value="model.id">
                        </el-option>
                    </el-select>
                    <el-date-picker size="small" @change="timeChange" style="width: 220px;" v-model="searchTime"
                        type="daterange" range-separator="至" start-placeholder="记录开始" end-placeholder="记录结束">
                    </el-date-picker>
                    <el-button class="Analysis-button" size="small" @click="handleButtonClick">
                        指标数据智能分析
                    </el-button>
                </el-row>
            </el-row>
            <el-row style="margin: 0 20px;border-top: 1px solid rgb(245,245,245);">
                <el-table row-key="id" @selection-change="handleSelectionChange" :data="tableData">
                    <el-table-column prop="name" label="指标项">
                        <template slot-scope="scope">
                            <span><i class="el-icon-paperclip" style="margin-right: 3px;"></i>{{ scope.row.name
                            }}</span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="value" width="148" label="数值" sortable>
                        <template slot-scope="scope">
                            <span style="font-weight: 800;">{{ scope.row.value }}&nbsp;{{ scope.row.unit }}</span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="symbol" width="108" label="模型符号"></el-table-column>
                    <!-- <el-table-column prop="valueRange" width="128" label="阈值"></el-table-column> -->
                    <el-table-column prop="name" width="88" label="状态">
                        <template slot-scope="scope">
                            <i v-if="!statusCheck(scope.row)" style="margin-right: 5px;" class="el-icon-warning"></i>
                            <i v-else style="margin-right: 5px;color: rgb(253, 199, 50);" class="el-icon-success"></i>
                            <el-tooltip v-if="!statusCheck(scope.row)" class="item" effect="dark"
                                content="异常指标，提醒用户及时处理" placement="bottom-end">
                                <span style="text-decoration: underline;text-decoration-style: dashed;">异常</span>
                            </el-tooltip>
                            <span v-else>正常</span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="createTime" width="178" label="记录时间" sortable></el-table-column>
                    <el-table-column label="操作" width="80">
                        <template slot-scope="scope">
                            <span class="text-button" @click="handleDelete(scope.row)">删除</span>
                        </template>
                    </el-table-column>
                </el-table>
                <el-pagination style="margin: 20px 0;" @size-change="handleSizeChange"
                    @current-change="handleCurrentChange" :current-page="currentPage" :page-sizes="[10, 20]"
                    :page-size="pageSize" layout="total, sizes, prev, pager, next, jumper"
                    :total="totalItems"></el-pagination>
            </el-row>
            <el-dialog title="" :visible.sync="showCanvas" width="800px" :before-close="closeCanvas"
                custom-class="custom-dialog" :show-close="false">
                <!-- 自定义加载动画 -->
                <div v-if="isLoading" class="loading-container">
                    <span>AI分析中</span>
                    <i class="el-icon-loading"></i>
                </div>
                <div class="analysis-content">
                    <pre>{{ analysisData }}</pre>
                    <div style="text-align: center; margin-top: auto; padding-bottom: 20px;">
                        <el-button class="Analysis-button" @click="closeCanvas" size="medium">关闭</el-button>
                    </div>
                </div>
            </el-dialog>
        </div>
    </div>
</template>
<script>
import LineChart from '@/components/LineChart.vue';
export default {
    components: { LineChart },
    data() {
        return {
            userId: null,
            usersHealthModelConfig: [],
            modelConfigList: [],
            userHealthQueryDto: {}, // 查询的参数
            values: [],
            dates: [],
            tableData: [],
            selectedRows: [],
            currentPage: 1,
            pageSize: 20,
            totalItems: 0,
            searchTime: [],
            healthModelConfigId: null,
            showCanvas: false,// 控制画布显示
            eventSource: null,  // 新增事件源引用
            analysisData: '',   // 新增分析数据存储
            isLoading: false // 新增加载状态
        }
    },
    beforeDestroy() {
        // 组件销毁时关闭连接
        if (this.eventSource) {
            this.eventSource.close();
        }
    },

    created() {
        const userInfo = sessionStorage.getItem('userInfo');
        this.userId = userInfo.id;
        this.loadHealthModelConfig();
        this.fetchFreshData();
    },
    methods: {
        timeChange() {
            this.current = 1;
            this.fetchFreshData();
        },
        handleDelete(row) {
            this.selectedRows.push(row);
            this.batchDelete();
        },
        // 处理用户输入的值，是正常的还是异常的，给个状态
        statusCheck(data) {
            // 用户输入的值
            const inputValue = data.value;
            // 正常值范围
            const valueRange = data.valueRange;
            if (valueRange !== null && inputValue !== null) {
                const aryValueRange = valueRange.split(',');
                const minValue = aryValueRange[0];
                const maxValue = aryValueRange[1];
                return (Number(inputValue) > Number(minValue) && Number(inputValue) < Number(maxValue))
            }
        },
        async handleButtonClick() {
            try {
                if (!this.searchTime || this.searchTime.length !== 2) {
                    this.$message.warning('请选择日期范围'); // 弹出警告提示
                    return; // 终止后续逻辑
                }
                this.analysisData = '';
                this.isLoading = true;
                this.showCanvas = true
                // 准备请求参数
                const params = {
                    startTime: new Date(this.searchTime[0]).toISOString(), // 转换为 ISO 字符串
                    endTime: new Date(this.searchTime[1]).toISOString(),   // 转换为 ISO 字符串
                    healthModelConfigId: this.healthModelConfigId,
                    userId: JSON.parse(sessionStorage.getItem('userInfo')).id
                };
                const response = await this.$axios.get('/health-analysis/batch-analysis', {
                    params,
                    timeout: 120000 // 将超时时间设置为 60 秒
                });
                if (response.data.code === 200) {
                    // 关键修复：解析 msg 字段
                    let msg;
                    try {
                        // 如果 msg 是字符串，解析为对象；如果已经是对象，直接使用
                        msg = typeof response.data.msg === 'string'
                            ? JSON.parse(response.data.msg)
                            : response.data.msg;
                    } catch (e) {
                        console.error('解析 msg 失败:', e);
                        throw new Error('数据分析结果格式异常');
                    }

                    // 安全提取字段
                    const analysis = msg.analysis || '暂无分析结果';
                    const adviceList = msg.advice || [];
                    const advice = adviceList.join('\n• '); // 用符号列表更清晰

                    // 拼接为可读文本
                    const textContent = `分析结果：\n${analysis}\n\n健康建议：\n• ${advice}`;
                    this.analysisData = textContent;
                }
            } catch (error) {
                console.error('健康数据智能分析请求异常:', error);
                this.$message.error('请求发生错误，请稍后再试');
            } finally {
                this.isLoading = false;
            }
        },
        closeCanvas() {
            this.showCanvas = false;
        },
        // 批量删除数据
        async batchDelete() {
            if (!this.selectedRows.length) {
                this.$message(`未选中任何数据`);
                return;
            }
            const confirmed = await this.$swalConfirm({
                title: '删除健康记录数据',
                text: `删除后不可恢复，是否继续？`,
                icon: 'warning',
            });
            if (confirmed) {
                try {
                    let ids = this.selectedRows.map(entity => entity.id);
                    const response = await this.$axios.post(`/user-health/batchDelete`, ids);
                    if (response.data.code === 200) {
                        this.$swal.fire({
                            title: '删除提示',
                            text: response.data.msg,
                            icon: 'success',
                            showConfirmButton: false,
                            timer: 2000,
                        });
                        this.fetchFreshData();
                        return;
                    }
                } catch (e) {
                    this.$swal.fire({
                        title: '错误提示',
                        text: e,
                        icon: 'error',
                        showConfirmButton: false,
                        timer: 2000,
                    });
                    console.error(`用户健康记录信息删除异常：`, e);
                }
            }
        },
        // 点击查询之后，执行的一个函数
        handleFilter() {
            this.currentPage = 1;
            this.fetchFreshData();
        },
        // 加载用户自己的健康记录数据
        async fetchFreshData() {
            try {
                let startTime = null;
                let endTime = null;
                if (this.searchTime != null && this.searchTime.length === 2) {
                    const [startDate, endDate] = await Promise.all(this.searchTime.map(date => date.toISOString()));
                    startTime = `${startDate.split('T')[0]}T00:00:00`;
                    endTime = `${endDate.split('T')[0]}T23:59:59`;
                }
                const userInfo = sessionStorage.getItem('userInfo');
                const userEntitySave = JSON.parse(userInfo);
                // 请求参数
                const params = {
                    current: this.currentPage,
                    size: this.pageSize,
                    startTime: startTime,
                    endTime: endTime,
                    healthModelConfigId: this.healthModelConfigId,
                    userId: userEntitySave.id
                };
                const response = await this.$axios.post('/user-health/query', params);
                const { data } = response;
                this.tableData = data.data;
                this.totalItems = data.total;
            } catch (error) {
                console.error('查询用户健康记录信息异常:', error);
            }
        },
        // 点击输入框里面的清除按钮
        handleFilterClear() {
            this.filterText = '';
            this.handleFilter();
        },
        // 多选框选中
        handleSelectionChange(selection) {
            this.selectedRows = selection;
        },
        // 条件重置
        resetQueryCondition() {
            this.searchTime = [];
            this.healthModelConfigId = null;
            this.fetchFreshData();
        },
        // 当前页切换
        handleSizeChange(val) {
            this.pageSize = val;
            this.currentPage = 1;
            this.fetchFreshData();
        },
        // 当前页跳转
        handleCurrentChange(val) {
            this.currentPage = val;
            this.fetchFreshData();
        },
        // 查询用户具体记录的值，指定时间范围内
        loadUserModelHavaRecord() {
            // 往后端什么？
            this.$axios.get(`/user-health/timeQuery/${this.userHealthQueryDto.healthModelConfigId}/${this.userHealthQueryDto.time}`).then(response => {
                const { data } = response;
                if (data.code === 200) {
                    // 拿到的数据，要做可视化处理
                    this.values = data.data.map(entity => entity.value).reverse();
                    this.dates = data.data.map(entity => entity.createTime).reverse();
                }
            })
        },
        // 模型选中方法
        modelChange(day) {
            this.loadUserModelHavaRecord();
        },
        // 表格里面的具体模型选中
        modelUserChange() {
            // 如果想用户直接选中，数据直接回来，就要用到这一个方法
            this.fetchFreshData();
        },
        // 查询用户自己配置的模型以及全局模型
        loadHealthModelConfig() {
            this.$axios.post("/health-model-config/modelList").then(response => {
                const { data } = response;
                if (data.code === 200) {
                    this.usersHealthModelConfig = data.data;
                    this.modelConfigList = data.data;
                    this.defaultLoad();
                }
            })
        },
        // 默认加载
        defaultLoad() {
            this.userHealthQueryDto.healthModelConfigId = this.usersHealthModelConfig[0].id;
            this.userHealthQueryDto.time = 365;
            this.loadUserModelHavaRecord();
        },
        // 折线图选择指定事件范围之后，返回的一个回调
        onSelectedTime(time) {
            this.userHealthQueryDto.time = time;
            this.loadUserModelHavaRecord();
        },
        // 组件里面返回的数据
        timeSelected() {

        },
        toRecord() {
            this.$router.push('/record');
        },
    }
};
</script>
<style scoped lang="scss">
@import '@/assets/css/button.scss';

.status-success {
    display: inline-block;
    padding: 1px 5px;
    border-radius: 2px;
    background-color: rgb(201, 237, 249);
    color: rgb(111, 106, 196);
    font-size: 12px;
}

.status-error {
    display: inline-block;
    padding: 1px 5px;
    border-radius: 2px;
    background-color: rgb(233, 226, 134);
    color: rgb(131, 138, 142);
    color: rgb(111, 106, 196);
    font-size: 12px;
}

.custom-dialog {
    border-radius: 12px;
    /* 弹窗圆角 */
    background-color: #fff;
    /* 统一背景颜色为白色 */
}

.custom-dialog .el-dialog__header {
    display: none;
    /* 隐藏标题栏 */
}

.custom-dialog .el-dialog__body {
    padding: 0;
    /* 去除默认内边距 */
    position: relative;
    /* 确保加载动画定位正确 */
}

.custom-dialog .el-dialog__footer {
    padding: 16px;
    /* 调整底部内边距 */
    background-color: #fff;
    /* 统一背景颜色为白色 */
}

.loading-container {
    position: absolute;
    /* 绝对定位 */
    top: 50%;
    /* 垂直居中 */
    left: 50%;
    /* 水平居中 */
    transform: translate(-50%, -50%);
    /* 确保居中 */
    display: flex;
    align-items: center;
    justify-content: center;
    gap: 8px;
    font-size: 16px;
    color: rgb(56, 183, 129);
    /* 与 AI 分析按钮颜色一致 */
    z-index: 1;
    /* 确保加载动画在内容之上 */
}

.loading-container .el-icon-loading {
    font-size: 20px;
    color: rgb(56, 183, 129);
    /* 与 AI 分析按钮颜色一致 */
}

.analysis-content {
    white-space: pre-wrap;
    /* 保留换行符 */
    font-family: Arial, sans-serif;
    font-size: 18px;
    /* 增大字体大小 */
    line-height: 1.8;
    /* 增加行高 */
    padding: 20px;
    background-color: #fff;
    /* 统一背景颜色为白色 */
    border-radius: 8px;
    /* 内容区域圆角 */
    height: 400px;
    /* 固定高度 */
    width: 100%;
    /* 占满宽度 */
    overflow-y: auto;
    /* 上下滚动 */
    display: flex;
    flex-direction: column;
    /* 上下布局 */
    gap: 16px;
    /* 增加间距 */
    color: #000;
    /* 字体颜色为黑色 */
}

.analysis-content pre {
    margin: 0;
    color: #000;
    /* 字体颜色为黑色 */
    white-space: pre-wrap;
    /* 保留换行符 */
}
</style>